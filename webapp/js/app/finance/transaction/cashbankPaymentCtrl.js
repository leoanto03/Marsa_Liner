/**
 * list page
 */
app.controller('cashbankPaymentCtrl', function($scope, $controller,$window, $rootScope, $location, $http, logger, $log, SHAREDOBJECT,
        ngDialog, $modal, utilsService,$state,$timeout) {

    // --- Cash/Bank module awareness. Driven by ui-router state data; empty string => the
    //     original combined Cash Bank Payment module, so behaviour is unchanged there. ---
    var cbpPmtType = ($state.current.data && $state.current.data.paymentType) ? $state.current.data.paymentType : '';
    var cbpHdrTok  = cbpPmtType === 'C' ? 'cashpaymenthdr' : (cbpPmtType === 'B' ? 'bankpaymenthdr' : 'cashbankpaymenthdr');
    var cbpPmtTok  = cbpPmtType === 'C' ? 'cashpayment'    : (cbpPmtType === 'B' ? 'bankpayment'    : 'cashbankpayment');
    $scope.cbpHdrTok = cbpHdrTok;   // exposed for module-aware links in the list template
    // Account-name column header: "Cash A/C Name" / "Bank A/C Name" per module (combined keeps the generic label)
    $scope.cbpAcctLabel = cbpPmtType === 'C' ? 'Cash A/C Name' : (cbpPmtType === 'B' ? 'Bank A/C Name' : 'Bank Account Name');

    /* =====================================================================
     * Approval shortcuts on the list toolbar.
     *
     * One call to the existing draftList endpoint gives both the levels this
     * user may approve (resolved server-side from cbp_approval_config) and the
     * rows themselves, so the counts are a filter rather than a second query.
     * Each button renders only for its own approver, so a level 1 approver
     * never sees the final-approval button.
     * ===================================================================== */
    $scope.canApproveLevel1 = false;
    $scope.canApproveLevel2 = false;
    $scope.pendingLevel1    = 0;
    $scope.pendingLevel2    = 0;


    
    $scope.loadApprovalShortcuts = function() {
        // Approval applies to the Cash and Bank modules only.
        if (cbpPmtType !== 'C' && cbpPmtType !== 'B') {
            return;
        }
        $http.get('app/cashbankPayment/draftList?limit=1000&offset=0&formCode=F0197&paymentType=' + cbpPmtType)
            .success(function(data) {
                var levels = (data && data.approverLevels) ? data.approverLevels : [];
                var rows   = (data && data.lCashbankpaymentBean) ? data.lCashbankpaymentBean : [];

                $scope.canApproveLevel1 = levels.indexOf(1) > -1;
                $scope.canApproveLevel2 = levels.indexOf(2) > -1;

                // Server already stamped each row with what this user may act on.
                $scope.pendingLevel1 = rows.filter(function(r) { return r.canApproveLevel1; }).length;
                $scope.pendingLevel2 = rows.filter(function(r) { return r.canApproveLevel2; }).length;
            }).error(function() {
                // Shortcut buttons are a convenience; stay hidden rather than error.
                $scope.canApproveLevel1 = false;
                $scope.canApproveLevel2 = false;
            });
    };
    $scope.loadApprovalShortcuts();

    /** Petra Sync is its own full screen (cashBankPaymentPetraSyncCtrl, below). */
    $scope.openPetraSync = function() {
        $location.path('/transaction/' + cbpPmtTok + '/petrasync');
    };
    /** Opens the draft list already filtered to the level being approved. */
    $scope.goToApprovalList = function(level) {
        $location.path('/transaction/' + cbpPmtTok + '/draft').search({ level : level });
    };

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.paymentCode='';

    // Payment Type Filter Options
    $scope.paymentTypeFilter = '';
    $scope.paymentTypeOptions = [
        { value: '', text: 'All' },
        { value: 'TT', text: 'TT' },
        { value: 'CHEQUE', text: 'Cheque' }, 
        { value: 'CD', text: 'Card' }
    ];

    $scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
    //alert( $scope.currentURL);
    if(window.localStorage.getItem('payment_list')==$scope.currentURL){
         alert('window ' + $scope.currentURL + ' is already opened');
        // window.focus();
        
         //window.open($rootScope.currentURL,'_self').close();
     
         setTimeout(window.close(),1000);
        
     }else{
         window.localStorage.setItem('payment', $scope.currentURL);
         localStorage.removeItem('payment');
     }
    $scope.getCBPaymentListUtil = function(limit, offset) {
      var start = new Date().getTime();

        var url = 'app/cashbankPayment/cbplist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val() + '&paymentType=' + cbpPmtType;
        $http.get(url).success(function(data) {
           
            if (data.success == true) {
               
                //forloop...time to ms
                for(var i =0;i<data.lCashbankpaymentBean.length;i++){
                    var dateSplitted = data.lCashbankpaymentBean[i].cashbankPmtDate.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lCashbankpaymentBean[i].cashbankPmtDate1=ms;
                     }
                
                $scope.pushCBPaymentListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };
    
    
    $scope.getCBSearch = function() {
        var start = new Date().getTime(); 
        var code=  $scope.paymentCodeno;
        debugger;
        console.log("form code 1")
        console.log($('#form_code_id').val())
        $scope.GeneralInvoiceList = [];
        var url = 'app/cashbankPayment/cbpsearch?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val() + '&paymentCode=' +  code + '&paymentType=' + cbpPmtType;
            $http.get(url).success(function(data) {
            debugger;
           /* console.log("data:::::::::::::::::CBPListAll:::::::::::");
            $('#loading-bar-spinner').show();*/
            if (data.success == true) {
                debugger
           $scope.rowCollection = data.lCashbankpaymentBean;
          /* console.log("full list");
            console.log($scope.rowCollection);*/
           }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
       
    };
    
    
    $('#paymentCode').selectivity({
        ajax : {
            url : 'app/cashbankPayment/getcashbankvoucher',
            dataType : 'json',
            minimumInputLength : 3,
            maximumInputLength : 10,
            quietMillis : 250,

            params : function(term, offset) {
                if (!isNaN(Number(term)) || term.length <= 20) {
                    return {
                        paymentCode : term,
                        paymentType : cbpPmtType,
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

    $('#paymentCode').on('selectivity-selected', function(obj) {
        $scope.paymentCode = obj.id;
    });
    $('#paymentCode').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.paymentCode = '';
        }
    });
    
    
    
    
    $('#paymentCodeno').selectivity({
        ajax : {
            url : 'app/cashbankPayment/getcashbankvoucherno',
            dataType : 'json',
            minimumInputLength : 3,
            maximumInputLength : 10,
            quietMillis : 250,

            params : function(term, offset) {
                if (!isNaN(Number(term)) || term.length <= 20) {
                    return {
                        paymentCodeno : term,
                        paymentType : cbpPmtType,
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

    $('#paymentCodeno').on('selectivity-selected', function(obj) {
        $scope.paymentCodeno = obj.id;
    });
    $('#paymentCodeno').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.paymentCodeno = '';
        }
    });
    
    $scope.getCBPListAll = function() {
        var start = new Date().getTime(); 
        debugger;
        console.log("form code 1")
        console.log($('#form_code_id').val())
        $scope.GeneralInvoiceList = [];
        var url = 'app/cashbankPayment/cbplistall?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val() + '&paymentType=' + cbpPmtType;
            $http.get(url).success(function(data) {
            debugger;
            console.log("data:::::::::::::::::CBPListAll:::::::::::");
            $('#loading-bar-spinner').show();
            if (data.success == true) {
                debugger
           $scope.rowCollection = $scope.rowCollection.concat(data.lCashbankpaymentBean);
           console.log("full list");
            console.log($scope.rowCollection);
           }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
       
    };
    
    
    
    $scope.pushCBPaymentListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lCashbankpaymentBean)) {
            console.log("data.lCashbankpaymentBean::::::::::::::ragsthala::::::::::::::::::::::::::::::::");
            console.log(data.lCashbankpaymentBean);
            $scope.showEmptyLabel = true;

        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lCashbankpaymentBean);
        }
    };
    $scope.getCBPaymentListUtil();

    // code added for prepaid expense
    $scope.prepaidExpenseAutoJV = function(){
        $http.post('app/cashbankPayment/prepaidExpenseAutoJV').success(function(result) {
            if(result.success) {
                logger.logSuccess(result.message);
                $location.path('/transaction/'+cbpHdrTok+'/list');
            } else {
                logger.logError(result.message);
            }
        }).error(function(result) {
            console.log("data" + result);
        });
    }
    
    $scope.add = function(){
        $state.go('app.finance.transaction.'+cbpHdrTok+'.add');
    };

    $scope.editRowBtn = function(voucherNo){
        $location.path("/transaction/"+cbpPmtTok+"/edit/"+voucherNo);
    };
    
    $scope.deleteRow = function(voucherNo) {
        ngDialog.close();
        ngDialog.open({
            template : 'cbpaymentDeleteModal',
            scope :$scope,
            controller: $controller('cashBankPaymentDeleteCtrl', {
                $scope: $scope,
                sVoucherNo: voucherNo
            })
        });      
   };
   
   $scope.copyPayment =function(){
       debugger;
       if($scope.paymentCode =="" || $scope.paymentCode ==undefined){
           logger.logError("Please select payment");
       }else{
           $location.path("/transaction/"+cbpPmtTok+"/copy/"+$scope.paymentCode);
       }
       
   }
   
    
    $scope.reversePayment = function() {
       if($scope.paymentCode =="" || $scope.paymentCode ==undefined){
           logger.logError("Please select payment");
       }else{         
           var url = 'app/cashbankPayment/checkReverseExistOrNot?cbVoucherNo=' + $scope.paymentCode;
           $http.post(url).success(function(datas) {
               debugger;
               if(datas.success == true){
           ngDialog.open({
               scope : $scope,
               template : 'views/finance/transaction/transactionReverseDialog',
               controller : $controller('cashBankPaymentReverseCtrl', {
                   $scope : $scope,
                   sVoucherNo: $scope.paymentCode,
                   screenName: 'payment'
               }),
               className : 'ngdialog-theme-plain',
               showClose : false,
               closeByDocument : false,
               closeByEscape : false,
               preCloseCallback : $scope.getList
           });
               }   else{
                   logger.logError(datas.message);
           }
         
       })
       }
    };
   
   //View Functionality
   $scope.view = function(voucherNo){
       $location.path("/transaction/"+cbpPmtTok+"/view/"+voucherNo);
   };

   $scope.getCBRcptListdraft = function(limit, offset) {
       $state.go('app.finance.transaction.'+cbpPmtTok+'-draft');
   };
   $scope.unallocatedAdvance=function(){
       //$state.go('app.finance.transaction.cashbankpayment.unallocated');
       $location.path("/transaction/"+cbpHdrTok+"/unallocated");
   }
   $scope.manualAllocation=function(){
       SHAREDOBJECT.setObj(new Object());
   }

   // Open the voucher print view for the selected row (Action column print icon)
   $scope.printVoucher = function(voucherNo){
       var url = 'app/cashbankPayment/print?cbVoucherNo=' + voucherNo;
       var wnd = window.open(url, 'Simatech', 'height=700,width=800,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
       wnd.print();
   }
   
   
   $scope.downloadZip = function(salesRpt) {
       console.log("Check 0 ");
       $http.post('app/cashbankreceipt/exportToExcel',salesRpt).success(function(data) {
           if (data) {
               $scope.fileName = data.fileName + '.zip';
            $scope.fileName1 = "/MARSALINER/quotationfilePath/"+data.fileName + '.zip';
               $timeout(function() {
                   $("#RPTExport").bind('click', function() {
                   });
                   $('#RPTExport').simulateClick('click');
               }, 200);

               logger.logSuccess("Exported successfully!");


           } else {
               logger.logSuccess("Failed to export");
           }

       }).error(function(data) {
           logger.logError("Error Please Try Again");
       });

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

   // Export Payment List to Excel
   $scope.exportPaymentListExcel = function() {
       var exportData = {
           paymentType: $scope.paymentTypeFilter || '',
           pmtType: cbpPmtType,
           formCode: $('#form_code_id').val()
       };

       $http.post('app/cashbankPayment/exportPaymentListExcel', JSON.stringify(exportData), {
           headers: { 'Content-Type': 'application/json' }
       }).success(function(response) {
           if (response && response.fileName) {
               $scope.exportFileName = '/MARSALINER/' + response.fileName;
               logger.logSuccess("Exported successfully!");
               $timeout(function() {
                   $("#CBPaymentExportLink").bind('click', function() {
                   });
                   $('#CBPaymentExportLink').simulateClick('click');
               }, 200);
           } else {
               logger.logError("Failed to export");
           }
       }).error(function(data) {
           logger.logError("Error during export");
       });
   };

});
app.controller('cashBankPaymentReverseCtrl', function($scope, $http,ngDialog,logger,$location,sVoucherNo,screenName,$timeout,$state) {
    $scope.cbReverseObj = {cashbankPmtDate:'', cbVoucherNo:'',narration:''};
    
    $scope.screenNames = screenName;
    
        $timeout(function() {
            $("#txtcbPmtReverseDate").datetimepicker({
                minDate: "01/01/2016",
                format : 'DD/MM/YYYY',
                pickTime: false
            });
         }, 1000);
        
        $("#txtcbPmtReverseDate").on("dp.change", function(e) {
            $scope.cbReverseObj.cashbankPmtDate = $('#txtcbPmtReverseDate').val();
        });
    
    $scope.getCurrentDate = function(){
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1;

        var yyyy = today.getFullYear();
        if (dd < 10) { dd = '0' + dd }
        if (mm < 10) { mm = '0' + mm }
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.cbReverseObj.cashbankPmtDate = today;
    }
        $scope.getCurrentDate();
    $scope.cbReverseObj.cbVoucherNo = sVoucherNo;
    
   
    $scope.reverseConfirm = function(){
        if($scope.screenNames=="payment"){
            if($scope.cbReverseObj.cashbankPmtDate!="" && $scope.cbReverseObj.narration!=""){
                $http.post('app/cashbankPayment/reversePayment',$scope.cbReverseObj).success(function(datas) {
                    debugger;
                    if(datas.success == true){
                        if(datas.message =='Payment is already reversed !..'){
                            logger.logError(datas.message);
                            ngDialog.close();
                        }
                        else if(datas.message.startsWith('System will not allow to post future year of entry')){
                            logger.logError(datas.message);
                        //ngDialog.close();
                    }
                    else if(datas.message.startsWith('Account Closed')){
                            logger.logError(datas.message);
                        //ngDialog.close();
                    }
                        else{
                            logger.logSuccess(datas.message);
                            ngDialog.close();
                            $state.reload();
                        }
                    }else{
                        logger.logError(datas.message);
                    }
                    }).error(function(datas) {
                });
            }else{
                logger.logError("Please Select Payment Date and Remarks!");
            }
        }
    }
    $scope.closeLPOReverseDialog = function() {
        ngDialog.close();
     };
});

app.controller('cashBankPaymentDeleteCtrl', function($scope, $http,ngDialog,logger,$location,sVoucherNo) {
    console.log(sVoucherNo);
    $scope.DeleteConfirm = function(){
        $http.get('app/cashbankPayment/deleteCB?VoucherNo='+sVoucherNo).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Deleted successfully!");
                $scope.rowCollection = $scope.rowCollection.filter(function(obj) {
                    return obj.cbVoucherNo !== sVoucherNo;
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
    
    $scope.closeCBPDialog = function() {
        ngDialog.close();
     };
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
/**
 * new form page
 */
app.controller('cashbankPaymentAddCtrl', function($scope,$controller,$window,$filter, $rootScope, $location, $http, logger, $log, ngDialog, $modal,
        utilsService,sharedProperties,$state,$injector,ListService,$timeout,$stateParams,validationService,toaster,LocalCurrencyExRate) {
    sharedProperties.getObject();
    $scope.viewDisable=true;

    // --- Cash/Bank module awareness. Driven by ui-router state data; empty string => the
    //     original combined Cash Bank Payment module, so behaviour is unchanged there. ---
    var cbpPmtType = ($state.current.data && $state.current.data.paymentType) ? $state.current.data.paymentType : '';
    var cbpHdrTok  = cbpPmtType === 'C' ? 'cashpaymenthdr' : (cbpPmtType === 'B' ? 'bankpaymenthdr' : 'cashbankpaymenthdr');
    var cbpPmtTok  = cbpPmtType === 'C' ? 'cashpayment'    : (cbpPmtType === 'B' ? 'bankpayment'    : 'cashbankpayment');

    // Cash Payment and Bank Payment save as drafts only - the voucher is written to the
    // accounts when level 2 approves it, so the direct Save button is hidden on those two
    // modules. The combined Cash Bank Payment module is untouched.
    $scope.hideDirectSave = (cbpPmtType === 'C' || cbpPmtType === 'B');

    $http.post('app/dashboard/getUserObj').success(function(datas) { 
    	console.log(datas);
        $scope.userDetails=datas;
        let userId = $scope.userDetails.userId;
        let username = $scope.userDetails.username;
        $scope.user = userId + '-' + username;
    }).error(function(datas) {
    });
    /**
     * A trade transaction on Cash Payment / Bank Payment is exempt from the approval
     * chain - it posts straight to the accounts on Save.
     *
     * The exemption is direct-Save only, so "Save as Draft" is withdrawn alongside it. On
     * these two modules a draft IS the approval queue - cashbank_pay_hdr_temp carries the
     * level and status - so a trade draft would go back to needing the approval the box
     * just exempted it from. Save or nothing keeps it honest.
     */
    $scope.isTradeDirect = function() {
        return $scope.hideDirectSave && !!($scope.cashbankpaymentModelData
                && $scope.cashbankpaymentModelData.tradeflag);
    };

    /**
     * Whether this voucher has to go through the approval chain.
     *
     * Everything the chain drives - the Save button, the Approval Type dropdown, the draft
     * button's label - reads this rather than hideDirectSave, so ticking the box moves all
     * of them together. Evaluated per digest rather than watched, so it follows the
     * checkbox live. Defaults to requiring approval if the model is not up yet.
     */
    $scope.needsApproval = function() {
        return $scope.hideDirectSave && !$scope.isTradeDirect();
    };

    /*
     * Approval Type: who this draft's first-level approval is routed to. Options come from
     * view_cbp_level1_approver, so adding or removing an approver is a change to that view
     * rather than to this code.
     */
    $scope.level1ApproverList = [];

    if (cbpPmtType === 'C' || cbpPmtType === 'B') {
        $http.get('app/cashbankPayment/getLevel1ApproverList').success(function(data) {
            $scope.level1ApproverList = (data && data.lPaymentList) ? data.lPaymentList : [];
        }).error(function() {
            $scope.level1ApproverList = [];
        });
    }

    /**
     * Where to go after saving a draft. Under approval the voucher list only holds posted
     * vouchers, so the maker would land on a page their new draft is not on; send them to
     * the draft list instead.
     */
    function cbpDraftLandingPath() {
        return $scope.hideDirectSave ? "/transaction/" + cbpPmtTok + "/draft"
                                     : "/transaction/" + cbpHdrTok + "/list";
    }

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
            cbVoucherNo:'',cashbankPmtDate :'', cbpmtDate : '', pmtType:'bank', companyName : '', accountName : '',bankMode: 'TT', currencyCode : '',fromCurrency:0.0,toCurrency:0.0,exchangeRate : 0.0,
            paidTo :'',chequeNo:'',chequeDate :'', chequeDt:'', bcAmountHdr : 0.0, narration:'',localAmount:0.0, tcAmountHdr :0.0, cbptables: [],lBankList :[] , payOrderNo:'',receivedAmountUSD :0.0,receivedAmount :0.0,invoiceNo:'',
            files : [],userId : '',addblock : false, fileList: [],tradeflag:false,lockedvoyages:false };

    // For the separate Cash/Bank modules, default the Payment Type and restrict the
    // dropdown to that single type so the module stays pure. Combined module unchanged.
    if (cbpPmtType === 'C') {
        $scope.pmtTypeList = [{id:'cash', text:'Cash'}];
        $scope.cashbankpaymentModelData.pmtType = 'cash';
    } else if (cbpPmtType === 'B') {
        $scope.pmtTypeList = [{id:'bank', text:'Bank'}];
        $scope.cashbankpaymentModelData.pmtType = 'bank';
    }
    // Module-aware breadcrumb + read-only Payment Type for the separate modules.
    $scope.cbpModuleTitle = cbpPmtType === 'C' ? 'Cash Payment' : (cbpPmtType === 'B' ? 'Bank Payment' : 'Cash Bank Payment');
    $scope.cbpPmtLocked   = (cbpPmtType === 'C' || cbpPmtType === 'B');
    $scope.cbpPmtLabel    = cbpPmtType === 'C' ? 'Cash' : (cbpPmtType === 'B' ? 'Bank' : '');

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
                // Trade Creditors detail rows can mix currencies (e.g. AED + USD),
                // so the header Local Amount is the SUM of each detail row's own
                // local amount (set by patchHeaderFromTradeCreditorsDetail), not the
                // single BC*3.6725/TC-passthrough formula used for a plain entry.
                if (!$scope.hasTradeCreditorsDetail()) {
                    $scope.cashbankpaymentModelData.localAmount = $scope.cbpLocalAmtAed(
                        $scope.cashbankpaymentModelData.tcAmountHdr,
                        newValue,
                        $scope.cashbankpaymentModelData.currencyCode,
                        $scope.cashbankpaymentModelData.exchangeRate);
                }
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
        if ($scope.isEdit1) return;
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
              $scope.cashbankpaymentModelData.bcAmountHdr=0.0;
            $scope.cashbankpaymentModelData.tcAmountHdr=0.0;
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
           $scope.cashbankpaymentModelData.bcAmountHdr=0.0;
            $scope.cashbankpaymentModelData.tcAmountHdr=0.0;

     }
      }
     
   });
    
    
    $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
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
            $scope.pmtTypeGroup.show = false;
            $scope.pmtTypeGroup.hide = true;
            $scope.getCashAccountList(newValue);
            $scope.bankAccountList = [];
            if(!$scope.isEdit1){
                $scope.cashbankpaymentModelData.chequeNo = '';
                $scope.cashbankpaymentModelData.chequeDate = '';
                $scope.cashbankpaymentModelData.bcAmountHdr = 0.0;
                $scope.cashbankpaymentModelData.tcAmountHdr = 0.0;
                $scope.isCurrency = false;
            }
        } else if(newValue == "bank"){
            $scope.pmtTypeGroup.show = true;
            $scope.pmtTypeGroup.hide = false;
            $scope.getBankAccountList(newValue);
            $scope.cashAccountList = [];
            if(!$scope.isEdit1){
                $scope.cashbankpaymentModelData.accountName = '';
                $scope.cashbankpaymentModelData.bcAmountHdr = 0.0;
                $scope.cashbankpaymentModelData.tcAmountHdr = 0.0;
                $scope.isCurrency = true;   // ← this fires and locks currency field
            }
        }
    });
    
    
    
    $scope.$watch('cashbankpaymentModelData.bankMode', function(newValue, oldValue) {
        if (newValue === 'CHEQUE' || newValue === 'TT') {
            if (!$scope.cashbankpaymentModelData.chequeDate) {
                var today = new Date();
                var dd = today.getDate();
                var mm = today.getMonth() + 1;
                var yyyy = today.getFullYear();
                if (dd < 10) { dd = '0' + dd; }
                if (mm < 10) { mm = '0' + mm; }
                $scope.cashbankpaymentModelData.chequeDate = dd + '/' + mm + '/' + yyyy;
            }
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
        // Skip the one fire from patching currencyCode in on edit/copy load, so this
        // today's-date refetch doesn't clobber the historical rate we just set.
        if ($scope.skipCurrencyWatchOnce) { $scope.skipCurrencyWatchOnce = false; return; }
        if(newValue!=''&&newValue!=undefined){
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data){
                if(data.success){
                    
                    $scope.cashbankpaymentModelData.fromCurrency=data.fromCurrency;
                    $scope.cashbankpaymentModelData.toCurrency=data.toCurrency;
                   
                    $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+newValue+'&invoicedate='+$scope.cashbankpaymentModelData.cashbankPmtDate).success(function(data) {
                    	 // Ignore 0/empty -- this endpoint returns that for a date with no rate row.
                    	 if(data!=undefined && data!=null && data!=='' && parseFloat(data) > 0){
                    	     $scope.cashbankpaymentModelData.exchangeRate=$scope.resolveExgRate(newValue, data);
                    	 }
                }).error(function(data) {
                });
                }else{
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate='';
                }                
            }).error(function(data) {
            });
            
        }
    });
    
    // Available balance of the selected account, in that account's currency; stays null for
    // accounts that show none. Only a convenience - the server re-checks on submit and approval.
    $scope.availableBalance = null;
    $scope.$watch('cashbankpaymentModelData.accountName', function(accountCode) {
        $scope.availableBalance = null;
        if (!accountCode) return;
        $http.get('app/cashbankPayment/getAvailableBalance', {params: {accountCode: accountCode}}).success(function(data) {
            if (data.currency && accountCode === $scope.cashbankpaymentModelData.accountName) {
                $scope.availableBalance = data.balance;
                $scope.availableBalanceUsd = data.usd_balance;
                $scope.balanceCurrency = data.currency;
                $scope.balanceRestricted = data.restricted;
                $scope.overdraftLimit = data.overdraft_limit;
                $scope.payableAmount = Math.round((data.balance + data.overdraft_limit) * 100) / 100;
            }
        });
    });

    $scope.hasInsufficientFunds = function() {
        if ($scope.availableBalance === null || !$scope.balanceRestricted) return false;
        if ($scope.payableAmount < 0) return true;
        // TC is compared only when the voucher is in the account currency; otherwise the server converts.
        if ($scope.cashbankpaymentModelData.currencyCode !== $scope.balanceCurrency) return false;
        var amount = parseFloat($scope.cashbankpaymentModelData.tcAmountHdr) || 0;
        return amount > $scope.payableAmount;
    };


    $scope.accountNameWatchSkipCount = 0;

    $scope.$watch('cashbankpaymentModelData.accountName', function(newValue, oldValue, accountList) {
        debugger;
        
        if(newValue=='') return;
        if ($scope.isEdit1 && $scope.accountNameWatchSkipCount < 1) {
            $scope.accountNameWatchSkipCount++;
            console.log('🛑 accountName watch SKIPPED (' + $scope.accountNameWatchSkipCount + '/2) | value:', newValue);
            return;
        }
        
        console.log('👁️ accountName watch ACTIVE | value:', newValue, '| isEdit1:', $scope.isEdit1);
        
        if ($scope.isEdit1) return;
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
                            $scope.cashbankpaymentModelData.exchangeRate=$scope.resolveExgRate($scope.cashbankpaymentModelData.currencyCode, data);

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
                            $scope.cashbankpaymentModelData.exchangeRate=$scope.resolveExgRate($scope.cashbankpaymentModelData.currencyCode, data);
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
            // Preserve the currency-master exchange rate (e.g. AED 3.6725). Do NOT
            // back-calculate it from TC/BC -- that overwrote it with a 3dp value (3.673).
            if($scope.cashbankpaymentModelData.exchangeRate!=undefined && $scope.cashbankpaymentModelData.exchangeRate!=0 && $scope.cashbankpaymentModelData.exchangeRate!=""){
                var tcAmt = Number((parseFloat(bcamount) * $scope.cashbankpaymentModelData.exchangeRate));
                $scope.cashbankpaymentModelData.tcAmountHdr = parseFloat($scope.checkIsNaN(tcAmt)).toFixed(2);
            }else{
                $scope.cashbankpaymentModelData.exchangeRate=1;
                var bcAmt =Number((parseFloat(bcamount) * $scope.cashbankpaymentModelData.exchangeRate));
                $scope.cashbankpaymentModelData.tcAmountHdr = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
            // BC is the entered source -> set Local AED from it (3.6725).
            $scope.cashbankpaymentModelData.localAmount = $scope.cbpLocalAmtAed(
                $scope.cashbankpaymentModelData.tcAmountHdr, bcamount,
                $scope.cashbankpaymentModelData.currencyCode,
                $scope.cashbankpaymentModelData.exchangeRate);
        }

    }
    /**
     * tc to bc Amount Calculation on header
     */
    $scope.tcToBcHdrAmtCalculation= function(tcAmount){
        debugger;
        if(tcAmount!=undefined && tcAmount!=0 && tcAmount!=''){
            // Cap TC to 2 decimals (covers paste of a 3+ decimal value). Typing up to
            // 2 decimals is left untouched so this doesn't fight the cursor on keyup.
            var tcStr = String(tcAmount);
            var dotIdx = tcStr.indexOf('.');
            if (dotIdx >= 0 && tcStr.length - dotIdx - 1 > 2) {
                tcAmount = parseFloat(tcAmount).toFixed(2);
                $scope.cashbankpaymentModelData.tcAmountHdr = tcAmount;
            }
            if($scope.cashbankpaymentModelData.exchangeRate!=undefined
                    && $scope.cashbankpaymentModelData.exchangeRate!=0 && $scope.cashbankpaymentModelData.exchangeRate!=""){
                var bcAmt = Number((parseFloat(tcAmount) / $scope.cashbankpaymentModelData.exchangeRate));
                $scope.cashbankpaymentModelData.bcAmountHdr = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }else{
                $scope.cashbankpaymentModelData.exchangeRate=1;
                var bcAmt = Number((parseFloat(tcAmount) / $scope.cashbankpaymentModelData.exchangeRate));
                $scope.cashbankpaymentModelData.bcAmountHdr = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
            // TC is the entered source -> set Local AED from it directly (3.6725).
            $scope.cashbankpaymentModelData.localAmount = $scope.cbpLocalAmtAed(
                $scope.cashbankpaymentModelData.tcAmountHdr, $scope.cashbankpaymentModelData.bcAmountHdr,
                $scope.cashbankpaymentModelData.currencyCode,
                $scope.cashbankpaymentModelData.exchangeRate);
        }

    }
    $scope.checkIsNaN = function(value){
        if(isNaN(value))
            value = 0

        return value;
    }

    /**
     * AED local amount for CBP (header or a detail row), for ANY transaction currency.
     *  - When the transaction currency IS AED, local == TC exactly (TC is already the AED
     *    amount), so the TC and Local-AED columns always agree.
     *  - Otherwise local AED = BC(USD) amount x the fixed AED peg 3.6725.
     * Uses the literal 3.6725 (NOT $scope.localCurrencyExRate, which the server can return
     * as ~3.6738 and caused the header/detail Local-Amount mismatch).
     */
    $scope.cbpLocalAmtAed = function(tcVal, bcVal, currency, exgRateVal){
        // Local Amount(AED) is always BC * 3.6725, the fixed AED reporting peg -- not TC.
        // Prefer TC * 3.6725 / exgRate over BC * 3.6725 when exgRate is known: BC is
        // already rounded to 2dp for display, so multiplying that rounded value back
        // out re-introduces drift (e.g. TC 150000 -> BC 40844.11 -> *3.6725 = 149999.99,
        // not 150000). Deriving straight from TC avoids that double-rounding.
        var tc = parseFloat(tcVal);
        var exgRate = parseFloat(exgRateVal);
        if (!isNaN(tc) && !isNaN(exgRate) && exgRate > 0) {
            return parseFloat((tc * 3.6725 / exgRate).toFixed(2));
        }
        var bc = parseFloat(bcVal);
        var amount = (isNaN(bc) ? 0 : bc) * 3.6725;
        return parseFloat(amount.toFixed(2));
    };

    /**
     * AED is pegged -- always 3.6725, never a fetched/default/averaged rate.
     * Every place that sets an exchange rate (header or detail row, from a server
     * lookup, an invoice's own rate, or an average across invoices) routes the
     * result through this so AED can't end up at whatever the day's default happens
     * to be.
     */
    $scope.resolveExgRate = function(currencyCode, fallbackRate) {
        if (String(currencyCode).toUpperCase().indexOf('AED') >= 0) {
            return 3.6725;
        }
        return fallbackRate;
    };

    $scope.hasTradeCreditorsDetail = function(){
        var hasTradeCreditor = false;
        angular.forEach($scope.cashbankpaymentModelData.cbptables, function(row){
            if(row.cbpdtlAccountHead == '20010001'){
                hasTradeCreditor = true;
            }
        });
        return hasTradeCreditor;
    };

    /**
     * Trade Creditors (20010001) detail rows already carry the correct,
     * deliberately-cropped BC/TC figures pulled straight from the invoice -
     * no further 3.6725/rounding should be re-applied on top of them. When any
     * detail row is on account head 20010001, patch the header BC/TC/Local
     * straight from the detail totals as-is instead of letting the normal
     * equality check/rounding reject it.
     */
    /**
     * Push the detail totals up into the header.
     *
     * BC and Local are base/company-currency figures on every line, so their detail totals
     * transfer straight up.
     *
     * TC is different. Each detail row's TC is stated in that row's own currency, so summing
     * them is only correct when every row is already in the header currency. With a USD
     * header and AED rows the old code patched an AED total into a USD field, overstating
     * the header TC by roughly the exchange rate. Derive it from BC instead, using the same
     * TC = BC x rate relation exchageratehdr applies when the rate is edited.
     *
     * With no header rate to convert with, the header TC is left alone rather than filled
     * with a figure in the wrong currency; entering the rate recalculates it.
     */
    $scope.patchHeaderFromTradeCreditorsDetail = function(){
        var bcTotal    = parseFloat($scope.cbpmtDtlTotalAmt.totalBCAmount) || 0;
        var tcTotal    = parseFloat($scope.cbpmtDtlTotalAmt.totalTCAmount) || 0;
        var localTotal = parseFloat($scope.cbpmtDtlTotalAmt.totallocalAmount) || 0;
        var rate       = parseFloat($scope.cashbankpaymentModelData.exchangeRate) || 0;

        $scope.cashbankpaymentModelData.bcAmountHdr = $scope.cbpmtDtlTotalAmt.totalBCAmount;
        $scope.cashbankpaymentModelData.localAmount = $scope.cbpmtDtlTotalAmt.totallocalAmount;

        // The header rate converts BC into the header account's currency (TC = BC x rate).
        // It is normally filled by the account lookup from getDefaultExchangeRate, but that
        // returns nothing for some accounts, leaving it 0 - which is how drafts ended up
        // posting with a zero rate. Derive it from the detail totals when that happens.
        // Never overwrite a rate that is already set.
        if (!(rate > 0) && bcTotal > 0) {
            if (cbpAllRowsMatchHeaderCurrency() && tcTotal > 0) {
                // Rows already in the header currency, so TC/BC is the rate outright.
                rate = Math.round((tcTotal / bcTotal) * 10000) / 10000;
            } else if (localTotal > 0 && $scope.cashbankpaymentModelData.currencyCode === 'AED') {
                // Local Amount is BC x the fixed AED peg (see cbpLocalAmtAed), so this
                // ratio is that peg - the correct rate when the account is held in AED.
                rate = Math.round((localTotal / bcTotal) * 10000) / 10000;
            }
            if (rate > 0) {
                $scope.cashbankpaymentModelData.exchangeRate = rate;
            }
        }

        if (cbpAllRowsMatchHeaderCurrency()) {
            // Every row already in the header currency - use the exact sum, no rounding drift.
            $scope.cashbankpaymentModelData.tcAmountHdr = $scope.cbpmtDtlTotalAmt.totalTCAmount;
        } else if (rate > 0) {
            $scope.cashbankpaymentModelData.tcAmountHdr = (Math.round(bcTotal * rate * 100) / 100).toFixed(2);
        }
    };

    /**
     * True when the header currency and every detail row's currency are the same.
     *
     * Declared (not assigned to $scope) so it hoists - patchHeaderFromTradeCreditorsDetail
     * sits above shouldValidateTCAmount in this file and must not depend on assignment order.
     */
    function cbpAllRowsMatchHeaderCurrency() {
        var headerCurrency = $scope.cashbankpaymentModelData.currencyCode;
        var allCurrenciesMatch = true;
        if ($scope.cashbankpaymentModelData.cbptables && $scope.cashbankpaymentModelData.cbptables.length > 0) {
            angular.forEach($scope.cashbankpaymentModelData.cbptables, function(detail) {
                if (detail.cbpdtlCurrencyCode && detail.cbpdtlCurrencyCode != headerCurrency) {
                    allCurrenciesMatch = false;
                }
            });
        }
        return allCurrenciesMatch;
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
                if(isNaN(parseFloat( $scope.cashbankpaymentModelData.tcAmountHdr, 10))){
                    debugger;
                    if(isNaN(parseFloat($scope.cashbankpaymentModelData.bcAmountHdr, 10))){
                        var bcAmt = Math.floor(((isNaN(parseFloat( $scope.cashbankpaymentModelData.tcAmountHdr, 10))?0: $scope.cashbankpaymentModelData.tcAmountHdr) / parseFloat(excahgerate))*100)/100;
                        var tcAmt = Math.floor(((isNaN(parseFloat($scope.cashbankpaymentModelData.bcAmountHdr, 10))?0:$scope.cashbankpaymentModelData.bcAmountHdr) * parseFloat(excahgerate))*100)/100;
                        
                        $scope.cashbankpaymentModelData.tcAmountHdr = parseFloat(tcAmt).toFixed(2);
                        $scope.cashbankpaymentModelData.bcAmountHdr = parseFloat(bcAmt).toFixed(2);
                    }else{
                        var tcAmt = Math.floor(((isNaN(parseFloat($scope.cashbankpaymentModelData.bcAmountHdr, 10))?0:$scope.cashbankpaymentModelData.bcAmountHdr) * parseFloat(excahgerate))*100)/100;
                        $scope.cashbankpaymentModelData.tcAmountHdr = parseFloat(tcAmt).toFixed(2);
                    }
                }
                else {
                    var bcAmt = Math.floor(((isNaN(parseFloat( $scope.cashbankpaymentModelData.tcAmountHdr, 10))?0: $scope.cashbankpaymentModelData.tcAmountHdr) / parseFloat(excahgerate))*100)/100;
                    $scope.cashbankpaymentModelData.bcAmountHdr = parseFloat(bcAmt).toFixed(2);
                } 
            }
        }else{
            $scope.cashbankpaymentModelData.bcAmountHdr = parseFloat(0).toFixed(2);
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
            // Preserve the row's currency-master rate (e.g. AED 3.6725); do NOT
            // back-calculate it from TC/BC (that rounded it to 3dp -> 3.672).
            if(row.cbpdtlExgRate!=undefined && row.cbpdtlExgRate!=0 && row.cbpdtlExgRate!=""){
                var cbpDtlTcAmount = Number((parseFloat(bcAmount) * row.cbpdtlExgRate));
                row.cbpDtlTcAmount = parseFloat($scope.checkIsNaN(cbpDtlTcAmount)).toFixed(2);
                $scope.totalAmountCalculation();
            }else{
                $scope.cashbankpaymentModelData.cbpdtlExgRate=1;
                var bcAmt = Number((parseFloat(bcAmount) * row.cbpdtlExgRate));
                row.cbpDtlTcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                $scope.totalAmountCalculation();
            }
            // BC is the entered source -> set Local AED from it (3.6725).
            row.localAmount = $scope.cbpLocalAmtAed(row.cbpDtlTcAmount, bcAmount, row.cbpdtlCurrencyCode, row.cbpdtlExgRate);
            $scope.totalAmountCalculation();
        }

    }
    
    /**
     * tc to bc Amount Calculation on Detail Table
     */
    
    $scope.tcToBcAmountCalculation = function(tcAmount,trIndex,row){
        //row.cbpDtlTcAmount =parseFloat(tcAmount);
        // Cap TC to 2 decimals (covers paste of a 3+ decimal value). Typing up to
        // 2 decimals is left untouched so this doesn't fight the cursor on keyup.
        var tcStr = String(tcAmount);
        var dotIdx = tcStr.indexOf('.');
        if (dotIdx >= 0 && tcStr.length - dotIdx - 1 > 2) {
            tcAmount = parseFloat(tcAmount).toFixed(2);
            row.cbpDtlTcAmount = tcAmount;
        }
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
        // TC is the entered source -> set Local AED from it directly (3.6725).
        row.localAmount = $scope.cbpLocalAmtAed(row.cbpDtlTcAmount, row.cbpDtlBcAmount, row.cbpdtlCurrencyCode, row.cbpdtlExgRate);
        $scope.totalAmountCalculation();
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

        $scope.patchHeaderFromTradeCreditorsDetail();
    }

    // TC amount must match header-vs-detail only when header currency and every
    // detail row's currency are all the same. If any detail row is in a different
    // currency than the header, TC amounts naturally won't tie up, so skip that check.
    $scope.shouldValidateTCAmount = function() {
        return cbpAllRowsMatchHeaderCurrency();
    }


    // Edit -For fetching the details
    $scope.isEdit1 = false;
    var voucherNo=$stateParams.voucherNo;
    if(voucherNo == undefined || voucherNo == null || voucherNo ==""){
        $scope.draft = false;
    }else{
        var locationurl =$location.url();
        if(locationurl.indexOf("copy") > -1){
            //$scope.draft = false;
            // A copy is a new voucher, not an edit of the one it was copied from.
            $scope.isCbpCopy = true;
        }else  if(locationurl.indexOf("view") > -1){
            $scope.isView = true;
        } else{
            //$scope.draft = true;
        }
//        alert()
        $http.get('app/cashbankPayment/getPaymentVoucherDetailforEdit?voucherNo='+voucherNo+'&_='+new Date().getTime()).success(function(data) {
            debugger;
            $scope.isEdit1 = true;
            $scope.cashbankpaymentModelData =data;

            // The source bean carries its own draftNo, and savePaymentDraft routes to
            // updateCashBankPaymentDraft whenever draftNo is present. On a copy that
            // targets the already-posted voucher this was copied from, which is no
            // longer a live draft, so the save came back "This draft is no longer
            // available for editing." Clearing it sends the save down the insert path,
            // which generates a fresh draft number and overwrites cbVoucherNo with it.
            if($scope.isCbpCopy){
                $scope.cashbankpaymentModelData.draftNo = null;
                $scope.cashbankpaymentModelData.cbVoucherNo = null;
            }
            console.log($scope.cashbankpaymentModelData);

            if($scope.cashbankpaymentModelData.pmtType == "B"){
                $scope.cashbankpaymentModelData.pmtType = "bank";
                $scope.cashAccountList =[];
                $scope.bankAccountList =data.lBankList;
                $scope.cashbankpaymentModelData.accountName=data.accountName;
                $scope.cashbankpaymentModelData.files=data.files;
            }
            else{
                $scope.cashbankpaymentModelData.pmtType = "cash";
                $scope.bankAccountList =[];
                $scope.cashAccountList =data.lBankList;
                $scope.cashbankpaymentModelData.accountName=data.accountName;
                $scope.cashbankpaymentModelData.tcAmountHdr=data.tcAmountHdr;
                $scope.cashbankpaymentModelData.bcAmountHdr=data.bcAmountHdr;
                $scope.cashbankpaymentModelData.files=data.files;
            }

            // Header currencyCode has no source column -- it's the currency of the
            // selected bank/cash account (a header field), not any detail row.
            var acctList = $scope.cashbankpaymentModelData.pmtType == "bank" ? $scope.bankAccountList : $scope.cashAccountList;
            var acct = acctList.find(function(x) { return x.acctHeadCode == data.accountName; });
            if(acct && acct.currencyCode){
                $scope.skipCurrencyWatchOnce = true;
                $scope.cashbankpaymentModelData.currencyCode = acct.currencyCode;
            }
            $http.get('app/cashbankPayment/getPaymentVoucherHeaderExchangeRate?voucherNo='+voucherNo).success(function(rate) {
                $scope.cashbankpaymentModelData.exchangeRate = rate;
            }).error(function(data) {
            });

            $scope.totalAmountCalculation();
            $scope.draft = true;
        }).error(function(data) {
        });
    }
    
    //Draft Edit
    
    $scope.isEdit1 = false;
    var voucherNo1=$stateParams.voucherNo1;
    if(voucherNo1 == undefined || voucherNo1 == null || voucherNo1 ==""){
        $scope.draft = false;
    }else{
    	   $scope.isEdit1 = true;
        $http.get('app/cashbankPayment/getPaymentVoucherDraftforEdit?voucherNo='+voucherNo1+'&_='+new Date().getTime()).success(function(data) {
            debugger;
            console.log('-Draft Edit',data)
            $scope.localCurrencyExRate = 3.6725;
            
            var savedCurrencyCode  = data.currencyCode;
            var savedExchangeRate  = data.exchangeRate;
            var savedTcAmount      = data.tcAmountHdr;
            var savedBcAmount      = data.bcAmountHdr;
            var savedFromCurrency  = data.fromCurrency;
            var savedToCurrency    = data.toCurrency;

            console.log('💾 Saved values - currencyCode:', savedCurrencyCode, '| exchangeRate:', savedExchangeRate);

            // A rejected draft comes back to the maker with the approver's reason, shown
            // above the buttons so the correction to make is visible while editing.
            if (data.approvalStatus === 'REJECTED') {
                $scope.rejectedBy      = data.rejectedBy;
                $scope.rejectedLevel   = data.rejectedLevel;
                $scope.rejectedRemarks = data.rejectRemarks;
            } else {
                $scope.rejectedRemarks = '';
            }

            $scope.cashbankpaymentModelData = data;

            if($scope.cashbankpaymentModelData.pmtType == "B") {
                $scope.cashbankpaymentModelData.pmtType = "bank";
                $scope.cashAccountList = [];
                $scope.bankAccountList = data.lBankList;
                $scope.cashbankpaymentModelData.accountName = data.accountName;
                $scope.cashbankpaymentModelData.files = data.files;

                // ← get currency from bank account list, fallback to saved API value
                var bankAcct = $scope.bankAccountList.find(function(x) { 
                    return x.acctHeadCode == data.accountName; 
                });
                if(bankAcct && bankAcct.currencyCode) {
                    savedCurrencyCode = bankAcct.currencyCode;
                    console.log('🏦 Currency from bankAccountList:', savedCurrencyCode);
                } else {
                    console.log('⚠️ Bank account not found in list, using API currencyCode:', savedCurrencyCode);
                }

            } else {
                $scope.cashbankpaymentModelData.pmtType = "cash";
                $scope.bankAccountList = [];
                $scope.cashAccountList = data.lBankList;
                $scope.cashbankpaymentModelData.accountName = data.accountName;
                $scope.cashbankpaymentModelData.files = data.files;

                // ← get currency from cash account list, fallback to saved API value
                var cashAcct = $scope.cashAccountList.find(function(x) { 
                    return x.acctHeadCode == data.accountName; 
                });
                if(cashAcct && cashAcct.currencyCode) {
                    savedCurrencyCode = cashAcct.currencyCode;
                    console.log('💵 Currency from cashAccountList:', savedCurrencyCode);
                } else {
                    console.log('⚠️ Cash account not found in list, using API currencyCode:', savedCurrencyCode);
                }
            }

            $timeout(function() {
                console.log('⏱️ Before $timeout patch - currencyCode:', $scope.cashbankpaymentModelData.currencyCode, '| exchangeRate:', $scope.cashbankpaymentModelData.exchangeRate);

                $scope.cashbankpaymentModelData.currencyCode  = savedCurrencyCode;
                $scope.cashbankpaymentModelData.exchangeRate  = savedExchangeRate;
                $scope.cashbankpaymentModelData.tcAmountHdr   = savedTcAmount;
                $scope.cashbankpaymentModelData.bcAmountHdr   = savedBcAmount;
                $scope.cashbankpaymentModelData.fromCurrency  = savedFromCurrency;
                $scope.cashbankpaymentModelData.toCurrency    = savedToCurrency;

                $scope.isEdit1 = false;
                $scope.accountNameWatchSkipCount = 0;

                console.log('✅ After $timeout patch - currencyCode:', $scope.cashbankpaymentModelData.currencyCode, '| exchangeRate:', $scope.cashbankpaymentModelData.exchangeRate, '| isCurrency:', $scope.isCurrency);

                // Recompute against the corrected currencyCode/TC/BC -- don't rely on the
                // bcAmountHdr $watch to catch this, since it may have already fired (and
                // computed against the pre-patch, not-yet-corrected currencyCode) before
                // this $timeout ran.
                $scope.cashbankpaymentModelData.localAmount = $scope.cbpLocalAmtAed(
                    savedTcAmount, savedBcAmount, savedCurrencyCode, savedExchangeRate);

                $scope.totalAmountCalculation();
            }, 900);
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
        if(($scope.cashbankpaymentModelData.bankMode=='CHEQUE' || $scope.cashbankpaymentModelData.bankMode=='TT' ) && $scope.cashbankpaymentModelData.pmtType=='bank'){

        	if (!$scope.cashbankpaymentModelData.chequeNo) {
            logger.logError("Payment Reference Number is Required");
            return;
           }
        if (!$scope.cashbankpaymentModelData.chequeDate) {
            logger.logError("Payment Date is Required");
            return;
        }

        }
          
        
        
        
    	if($scope.cashbankpaymentModelData.lockedvoyages==true && parseFloat($scope.cbpmtDtlTotalAmt.totalBCAmount)>500){
    		locakedclosevoyage=true;
    	}
        $scope.patchHeaderFromTradeCreditorsDetail();
        var isExgRateValid = $scope.validateExchangeRate($scope.cashbankpaymentModelData);
        if(!locakedclosevoyage){
        if (parseFloat($scope.cbpmtDtlTotalAmt.totalBCAmount) !=0 && parseFloat($scope.cashbankpaymentModelData.bcAmountHdr) !=0){
        if(isExgRateValid){
//            if(($scope.cbpmtDtlTotalAmt.totalBCAmount==$scope.cashbankpaymentModelData.bcAmountHdr)){
//          if( parseFloat($scope.objCBReceipt.bcAmountHdr) == parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount)){
          
            if( parseFloat($scope.cbpmtDtlTotalAmt.totalBCAmount) == parseFloat($scope.cashbankpaymentModelData.bcAmountHdr)){
            var tcCheckNeeded = $scope.shouldValidateTCAmount();
            if (!tcCheckNeeded || parseFloat($scope.cbpmtDtlTotalAmt.totalTCAmount) == parseFloat($scope.cashbankpaymentModelData.tcAmountHdr)){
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
                                        $location.path("/transaction/"+cbpHdrTok+"/list");
                                    }
                                });
                            });

                        }
                        
                        logger.logSuccess("Saved successfully!");
                        $location.path('/transaction/'+cbpHdrTok+'/list');
                        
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
                        $location.path('/transaction/'+cbpHdrTok+'/list');
                    } else {
                        logger.logError("Unable to Update.Please try again!..");
                    }
                }).error(function(result) {
                    console.log("data" + result);
                });
            }
            }else{
                logger.logError("TC Amount doesn't match!..");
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
        $state.go('app.finance.transaction.'+cbpHdrTok+'.list');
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
         // Every draft must name its first-level approver, or it would be submitted with
         // nobody routed to review it and would sit unseen.
         // hideDirectSave, not needsApproval(): every draft on these modules enters the
         // approval queue, so one without a routed approver would sit unseen. The draft
         // button is withdrawn for a trade transaction, so this is a backstop against a
         // saveDraft that reaches here some other way.
         if ($scope.hideDirectSave && !$scope.cashbankpaymentModelData.level1Approver) {
             logger.logError("Please select an Approval Type before submitting for approval.");
             return;
         }
    	 var locakedclosevoyage=false;
    	  if(($scope.cashbankpaymentModelData.bankMode=='CHEQUE' || $scope.cashbankpaymentModelData.bankMode=='TT') && $scope.cashbankpaymentModelData.pmtType=='bank'){

          	if (!$scope.cashbankpaymentModelData.chequeNo) {
              logger.logError("Payment Reference Number is Required");
              return;
             }
          if (!$scope.cashbankpaymentModelData.chequeDate) {
              logger.logError("Payment Date is Required");
              return;
          }

          }
     	if($scope.cashbankpaymentModelData.lockedvoyages==true && parseFloat($scope.cbpmtDtlTotalAmt.totalBCAmount)>500){
     		locakedclosevoyage=true;
     	}
        $scope.patchHeaderFromTradeCreditorsDetail();

        // A zero voucher must not be submitted. save() has always guarded this, but
        // saveDraft() did not - and since Cash/Bank Payment now goes through saveDraft
        // only, vouchers with nothing on them were getting through: the BC match below
        // is satisfied by 0 == 0.
        if (parseFloat($scope.cbpmtDtlTotalAmt.totalBCAmount) === 0
                || parseFloat($scope.cashbankpaymentModelData.bcAmountHdr) === 0
                || isNaN(parseFloat($scope.cbpmtDtlTotalAmt.totalBCAmount))
                || isNaN(parseFloat($scope.cashbankpaymentModelData.bcAmountHdr))) {
            logger.logError("BC Amount cannot be zero in the header or the detail lines.");
            return;
        }

        /*if(!$scope.edit){*/
     	if(!locakedclosevoyage){
        if( parseFloat($scope.cbpmtDtlTotalAmt.totalBCAmount) == parseFloat($scope.cashbankpaymentModelData.bcAmountHdr)){
        var tcCheckNeeded = $scope.shouldValidateTCAmount();
        if (!tcCheckNeeded || parseFloat($scope.cbpmtDtlTotalAmt.totalTCAmount) == parseFloat($scope.cashbankpaymentModelData.tcAmountHdr)){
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
                                    $location.path(cbpDraftLandingPath());
                                }
                            });
                        });

                    }

                    logger.logSuccess($scope.needsApproval() ? "Submitted for approval" : "Cash Bank Payment draft successfully");
                    $location.path(cbpDraftLandingPath());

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
            logger.logError("TC Amount doesn't match!..");
        }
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
                    $location.path("/transaction/"+cbpHdrTok+"/list");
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

app.controller('cashbankPaymentInvoiceDtlAddCtrl', function($scope,$http, $filter,logger,ngDialog,rowData,selectedRowId){
    $scope.totalBCAmount=0.0;
    $scope.totalTCAmount=0.0;
    debugger;
    if(rowData.cbdtlsubAccountCode == "" || rowData.cbdtlsubAccountCode ==undefined){
        logger.logError("please select Sub account code"); 
    }else{
    	console.log(rowData);
        $scope.paymentInformation = {
                piFromDate : '',
                piToDate : '',
                supplierCode : rowData.cbdtlsubAccountCode,
                companyCode:rowData.companyCode
            };
        
        // Pending INVOICES, the same source the Payment Information screen lists from.
        // This was switched to showPendingPORs on 21/02/2026 when the grid was changed to
        // PO columns; the grid is back to the invoice view, so the source moves with it.
        // showPendingPORs only returns invoices that already carry a payment order, which
        // is why the popup came up empty for invoices not yet put through Payment Info.
        $http.post('app/cashbankPayment/showPendingPaymentInformationList', $scope.paymentInformation).success(function(data) {
            if (data.success == true) {
            	console.log('---------',data);
                $scope.rowCollection = data.lPaymentInformationList;
                angular.forEach($scope.rowCollection, function(item) {
                    item.originalTcAmount = parseFloat(item.tcAmount) || 0;
                    item.originalBcAmount = parseFloat(item.bcAmount) || 0;
                });
                if (rowData.cbInvoiceDtl.length > 0) {
                    angular.forEach(rowData.cbInvoiceDtl, function(row, index) {
                        var foundItemVen = $filter('filter')($scope.rowCollection, {
                            invoiceNo : row.invoiceNo
                        })[0];
                        var indexVen = $scope.rowCollection.indexOf(foundItemVen);
                        if (indexVen > -1) {
                            $scope.rowCollection[indexVen].select = true;
                            $scope.rowCollection[indexVen].tcAmount = rowData.cbInvoiceDtl[index].tcAmount;
                            $scope.rowCollection[indexVen].bcAmount = rowData.cbInvoiceDtl[index].bcAmount;
                            // Carry the payment order back so re-saving this draft does not
                            // look like a fresh allocation and raise a second POR.
                            $scope.rowCollection[indexVen].paymentOrderNo = rowData.cbInvoiceDtl[index].paymentOrderNo;
                        }
                    });
                    $scope.calculateTotalAmountForIA();
                }
            }else{
                logger.logError("Unable to fetch the data.Please try again later");
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }
   



    $scope.calculateBCAmountForIA = function(rowData) {

        var tc = parseFloat(rowData.tcAmount) || 0;
        var rate = parseFloat(rowData.exchangeRate) || 1;
        var maxTc = parseFloat(rowData.originalTcAmount) || 0;

        if (tc > maxTc) {
            logger.logError("TC Amount cannot exceed Remaining TC (" + maxTc.toFixed(2) + ")");
            rowData.tcAmount = maxTc;
            tc = maxTc;
        }

        if (tc < 0) {
            rowData.tcAmount = 0;
            rowData.bcAmount = 0;
            rowData.localAmountAed = 0;
            return;
        }

        // BC = TC / Rate
        var bc = tc / rate;
        rowData.bcAmount = Math.round(bc * 100) / 100;

        // Local AED = BC × 3.6725
        var local = rowData.bcAmount * 3.6725;
        rowData.localAmountAed = Math.round(local * 100) / 100;

        $scope.calculateTotalAmountForIA();
    };
    
    $scope.calculateTCAmountForIA = function(rowData) {

        var bc = parseFloat(rowData.bcAmount) || 0;
        var rate = parseFloat(rowData.exchangeRate) || 1;
        var maxBc = parseFloat(rowData.originalBcAmount) || 0;

        if (bc > maxBc) {
            logger.logError("BC Amount cannot exceed Remaining BC (" + maxBc.toFixed(2) + ")");
            rowData.bcAmount = maxBc;
            bc = maxBc;
        }

        if (bc < 0) {
            rowData.tcAmount = 0;
            rowData.localAmountAed = 0;
            return;
        }

        // TC = BC × Rate
        var tc = bc * rate;
        rowData.tcAmount = Math.round(tc * 100) / 100;

        // Local AED = BC × 3.6725
        var local = bc * 3.6725;
        rowData.localAmountAed = Math.round(local * 100) / 100;

        $scope.calculateTotalAmountForIA();
    };
    
    $scope.cancelng = function(){
        ngDialog.close();
    }
    
/*    $scope.calculateBCAmountForIA =function(rowData){
        debugger;
        rowData.bcAmount=(parseFloat(rowData.tcAmount)/parseFloat(rowData.exchangeRate)).toFixed(2);
        $scope.calculateTotalAmountForIA();
    }
    
    $scope.calculateTCAmountForIA =function(rowData){
        debugger;
       rowData.tcAmount =(parseFloat(rowData.bcAmount)*parseFloat(rowData.exchangeRate)).toFixed(2);
       $scope.calculateTotalAmountForIA();
    }*/
    
    $scope.calculateTotalAmountForIA = function () {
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

        angular.forEach($scope.rowCollection, function (row, index) {
            var check = row.select;
            if (check == true) {
                console.log(row);

                if (iCounter == 0) {
                    iCounter++;
                    $scope.currencyCode = row.currency;
                    exgRateSum += parseFloat(row.exchangeRate);

                    $scope.totalBCAmount += parseFloat(row.bcAmount);
                    $scope.totalTCAmount += parseFloat(row.tcAmount);

                } else {
                    if ($scope.currencyCode == row.currency) {
                        iCounter++;
                        exgRateSum += parseFloat(row.exchangeRate);

                        $scope.totalBCAmount += parseFloat(row.bcAmount);
                        $scope.totalTCAmount += parseFloat(row.tcAmount);

                    } else {
                        row.select = false;
                        logger.logError("System doesn't allow Multicurrency option");
                    }
                }
            }
        });

        if (iCounter > 0) {
            // AED is pegged -- always 3.6725, not an average of whatever the selected
            // invoices happen to carry.
            $scope.exchangerate = String($scope.currencyCode).toUpperCase().indexOf('AED') >= 0 ?
                3.6725 : (exgRateSum / iCounter).toFixed(4);
        }

        $scope.totalBCAmount = $scope.totalBCAmount.toFixed(2);
        $scope.totalTCAmount = $scope.totalTCAmount.toFixed(2);
    };
   
    $scope.saveInvoiceDtl = function(displayedCollection){
        var isFlag =true;
        rowData.cbInvoiceDtl=[];
        angular.forEach(displayedCollection, function(row, index) {
            if(isFlag){
            var check =row.select;
            if (check ==true) {
                if(row.bcAmount == 0 || row.bcAmount == null){
                    isFlag =false;
                    logger.logError("Amount should be greater than 0 for selected row ");
                }else{
                    isFlag =true;
                    rowData.cbInvoiceDtl.push(row);
                }
            }
            }
           
        });
        
        if(rowData.cbInvoiceDtl.length>0 && isFlag ){
            var sInvoiceNo='';
            var paymentOrders = {};
            var sPaymentOrders = '';
            angular.forEach(rowData.cbInvoiceDtl, function(row, index) {
                if (row.paymentOrderNo) {
                    paymentOrders[row.paymentOrderNo] = true;
                }
                if(index ==0)
                    sInvoiceNo =sInvoiceNo + row.invoiceNo
                else
                    sInvoiceNo = sInvoiceNo +','+row.invoiceNo;
            });
            sPaymentOrders = Object.keys(paymentOrders).join(' | ');

            rowData.cbpDtlBcAmount = $scope.totalBCAmount;
            rowData.cbpDtlTcAmount = $scope.totalTCAmount;
            rowData.cbpdtlCurrencyCode = $scope.currencyCode;
            rowData.cbpdtlExgRate  = $scope.exchangerate;
            rowData.invoiceAmount  = $scope.originalBcAmount;
            rowData.cbpdtlPmtOrderNo = sPaymentOrders;
            rowData.isTCDisable = true;
            rowData.isBCDisable = true;
           // rowData.shortDetail=sInvoiceNo;
            // Header Exchange Rate is fetched from today's default rate when the currency
            // is first picked, so it goes stale once invoices are allocated at their own
            // (averaged) rate. Sync it to the allocated invoices' rate so the header
            // doesn't show a rate that disagrees with what was actually allocated.
            if ($scope.cashbankpaymentModelData && $scope.currencyCode &&
                String($scope.cashbankpaymentModelData.currencyCode).toUpperCase().indexOf(String($scope.currencyCode).toUpperCase()) >= 0) {
                $scope.cashbankpaymentModelData.exchangeRate = $scope.exchangerate;
            }
            $scope.totalAmountCalculation();
            ngDialog.close();
        }
    }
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
            var row = $scope.cashbankpaymentModelData.cbptables[$scope.$index];
            row.localAmount = $scope.cbpLocalAmtAed(row.cbpDtlTcAmount, newValue, row.cbpdtlCurrencyCode, row.cbpdtlExgRate);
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
        // Don't auto-fill (and clobber the saved) vessel/sector while an existing
        // voucher/draft is loading (isEdit1 = load in progress). On a genuine user
        // voyage re-selection isEdit1 is false, so vessel + default service still auto-fill
        // exactly as in Add mode.
        if ($scope.isEdit1) return;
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
//    if ($scope.isEdit1) return; 
    if (newValue != '' && newValue != undefined) {
       /* var isFlag=true;
        var foundItemDest = $filter('filter')($scope.cashbankpaymentModelData.cbptables, { cbpdtlAccountHead:  newValue });
        if(foundItemDest.length>=2){
            isFlag = false;
        }
        if(isFlag){*/
        var subAcct = $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbdtlsubAccountCode;
        $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCurrencyBlocked=false;
        if(!$scope.isEdit1) {   // ← guard — only clear on new entry, not on edit load
            $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbdtlsubAccountCode = '';
            $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlTcAmount = 0;
            $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlBcAmount = 0;
        }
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
            // Don't wipe voyage/vessel/sector while an existing voucher/draft is loading
            // (isEdit1 = load in progress); only clear them on a genuine user account change.
            if((!$scope.edit || $scope.isOnChange) && !$scope.isEdit1){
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
                    // Range lookup (fromCurrency/toCurrency) and rate must both be for the
                    // row's actual currency -- which on edit/copy load is the saved
                    // cbpdtlCurrencyCode (e.g. AED), not the account's default currency
                    // (value.currency, e.g. USD). Using value.currency here validated a
                    // saved AED rate against a USD range (1 to 1) and rejected it.
                    var rowCurrency = $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlCurrencyCode;
                    // get exchange rate for currency
                    $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+rowCurrency).success(function(data) {
                        /*$http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+$scope.objCBReceipt.cshBankDetail[$scope.$index].currency).success(function(data) {*/
                            //$scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate=data;
                            if(data.success){
                                $scope.cashbankpaymentModelData.cbptables[$scope.$index].fromCurrency=data.fromCurrency;
                                $scope.cashbankpaymentModelData.cbptables[$scope.$index].toCurrency=data.toCurrency;

                                // On edit/copy load (isEdit1) keep the rate that was saved on the
                                // voucher -- re-deriving it overwrites the stored CONVERSION_RATE
                                // (e.g. 3.672 -> 1).
                                if(!$scope.isEdit1){
                                $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+rowCurrency+'&invoicedate='+$scope.cashbankpaymentModelData.cashbankPmtDate).success(function(data) {
                                	 $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate=data;
                           }).error(function(data) {
                           });
                                }

                            }else{
                                $scope.cashbankpaymentModelData.cbptables[$scope.$index].fromCurrency='';
                                $scope.cashbankpaymentModelData.cbptables[$scope.$index].toCurrency='';
                                if(!$scope.isEdit1){
                                $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate='';
                                }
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
        if ($scope.isEdit1) return; 
        if (newValue != '' && newValue != undefined) {
            // get exchange rate for currency
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data){
            /*$http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+newValue).success(function(data) {*/
                debugger;
                //$scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate=data;
                if(data.success){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].fromCurrency=data.fromCurrency;
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].toCurrency=data.toCurrency;
                    // AED is pegged -- always 3.6725, regardless of what was set before.
                    if (String(newValue).toUpperCase().indexOf('AED') >= 0) {
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate = 3.6725;
                        return;
                    }
                    // Preserve an already-set rate (e.g. the average rate set by invoice
                    // allocation, which sets currency and TC/BC amounts together) -- don't
                    // overwrite it, or the BC amount derived from it, with today's default
                    // rate just because the currency field changed.
                    var alreadyHasExgRate = $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate != undefined &&
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate != 0 &&
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate != '';
                    if (alreadyHasExgRate) {
                        return;
                    }
                    if(($scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlTcAmount !=0 || $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlTcAmount != '') && ($scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlBcAmount !=0 || $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlBcAmount != '')){
                        $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+newValue+'&invoicedate='+$scope.cashbankpaymentModelData.cashbankPmtDate).success(function(data) {
                       	 $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate=data;
                        var dtlAmount  = (($scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlTcAmount) /  ($scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate));
                        //console.log("BC Amout" +BcAmount );
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlBcAmount  = parseFloat(dtlAmount ).toFixed(2);
                        $scope.totalAmountCalculation();
                  }).error(function(data) {
                  });
                    }else{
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
app.controller('cashbankPaymentViewCtrl', function($scope,$controller,$window,$filter, $rootScope, $location, $http, logger, $log, ngDialog, $modal,
        utilsService,sharedProperties,$state,$injector,ListService,$timeout,$stateParams,validationService,toaster,LocalCurrencyExRate) {
    sharedProperties.getObject();
    $scope.viewDisable=true;

    // --- Cash/Bank module awareness. Driven by ui-router state data; empty string => the
    //     original combined Cash Bank Payment module, so behaviour is unchanged there. ---
    var cbpPmtType = ($state.current.data && $state.current.data.paymentType) ? $state.current.data.paymentType : '';
    var cbpHdrTok  = cbpPmtType === 'C' ? 'cashpaymenthdr' : (cbpPmtType === 'B' ? 'bankpaymenthdr' : 'cashbankpaymenthdr');
    var cbpPmtTok  = cbpPmtType === 'C' ? 'cashpayment'    : (cbpPmtType === 'B' ? 'bankpayment'    : 'cashbankpayment');
    $scope.cbpModuleTitle = cbpPmtType === 'C' ? 'Cash Payment' : (cbpPmtType === 'B' ? 'Bank Payment' : 'Cash Bank Payment');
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

    $scope.validated = false;
    $scope.edit =false;
    $scope.isCurrency=true;
    $scope.cashbankpaymentModelData = {
            cbVoucherNo:'',cashbankPmtDate :'', cbpmtDate : '', pmtType:'bank', companyName : '', accountName : '', currencyCode : '',exchangeRate : 0.0,
            paidTo :'',chequeNo:'',chequeDate :'', chequeDt:'', bcAmountHdr : 0.0, narration:'', tcAmountHdr :0.0, cbptables: [],lBankList :[],cbpInvoiceDtl: []
    };

    $scope.cbpmtDtlTotalAmt ={
        totalBCAmount : '',
        totalTCAmount : ''
    }
    
    $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#tbnewExport" + id).simulateClick('click');
    }
    
    
    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    
    
    
    $scope.showInvoiceDetails = false;  

    $scope.toggleInvoiceDetails = function () {
        $scope.showInvoiceDetails = !$scope.showInvoiceDetails;
    };

    
    
    
    /*$scope.downloadZip = function(salesRpt) {
    	         console.log("Check 0 ");
    	         $http.post('app/cashbankPayment/exportToExcel',salesRpt).success(function(data) {
    	             if (data) {
    	                 $scope.fileName = data.fileName + '.zip';
    	                 $scope.fileName1 = "/MARSALINER/quotationfilePath/"+data.fileName + '.zip';
    	                 $timeout(function() {
    	                     $("#RPTExport").bind('click', function() {
    	                     });
    	                     $('#RPTExport').simulateClick('click');
    	                 }, 200);



    	                 logger.logSuccess("Exported successfully!");





    	             } else {
    	                 logger.logSuccess("Failed to export");
    	             }



    	         }).error(function(data) {
    	             logger.logError("Error Please Try Again");
    	         });



    	     }*/
    
    $scope.downloadZip = function(salesRpt) {
        console.log("Check 0 ");
        
        $http.post('app/cashbankPayment/exportToExcel', salesRpt)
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



    
    
    
    $scope.loadCbpTable = function() {
        debugger;                
        var cbptable = {};
        cbptable = {
              select : '', cbpdtlSubgroupCode:'', cbpdtlAccountHead : '', cbdtlsubAccountCode:'',
              cbpdtlPmtOrderNo : '',  cbpdtlCurrencyCode :'', cbpdtlExgRate: '',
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
                  :'',cbpdtlPmtOrderNo : '',  cbpdtlCurrencyCode :'', cbpdtlExgRate: '',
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
          
          tables.push(table);
          debugger;
        };

        $scope.loadCbpTable();
       
    /**
     * tc to bc Amount Calculation on Detail Table
     */
    $scope.paymentTable = false;    
 //   $scope.pmtTypeGroup.show = false;    
    var voucherNo=$stateParams.voucherNo;
    if(voucherNo == undefined || voucherNo == null || voucherNo ==""){
        $scope.edit=false;
    }else{
        var locationurl =$location.url();
       if(locationurl.indexOf("view") > -1){
            $scope.isView = true;
        }
        $http.get('app/cashbankPayment/viewCashBank?cbVoucherNo='+voucherNo).success(function(data) {
            console.log("dentall");
            console.log(data)
       LocalCurrencyExRate.getLoggedCompany(data.cashbankPmtDate).success(function(datas) {
		    $scope.localCurrencyExRate = datas
		});
            $scope.cashbankpaymentModelData =data;
            console.log($scope.cashbankpaymentModelData);
            if($scope.cashbankpaymentModelData.pmtType == "B"){
                $scope.cashbankpaymentModelData.pmtType = "bank";
               // $scope.pmtTypeGroup.show = true;
                $scope.cashAccountList =[];
                $scope.bankAccountList =data.lBankList;
                $scope.cashbankpaymentModelData.accountName=data.accountName;
                $scope.cashbankpaymentModelData.files=data.files;
            }
            else{
                $scope.cashbankpaymentModelData.pmtType = "cash";
                $scope.bankAccountList =[];
                $scope.cashAccountList =data.lBankList;
                $scope.cashbankpaymentModelData.accountName=data.accountName;
                $scope.cashbankpaymentModelData.tcAmountHdr=data.tcAmountHdr;
                $scope.cashbankpaymentModelData.bcAmountHdr=data.bcAmountHdr;
                $scope.cashbankpaymentModelData.files=data.files;
            }
            
        }).error(function(data) {
        });
    }
    
    var voucherNo1=$stateParams.voucherNo1;
    if(voucherNo1 == undefined || voucherNo1 == null || voucherNo1 ==""){
        $scope.edit=false;
    }else{
        $scope.paymentTable = true;
        var locationurl =$location.url();
       if(locationurl.indexOf("view") > -1){
            $scope.isView = true;
        }
       $scope.isEdit1 = true;
        $http.get('app/cashbankPayment/viewCashBank?cbVoucherNo='+voucherNo1).success(function(data) {
            console.log("data"+data);
            $scope.cashbankpaymentModelData =data;
            console.log($scope.cashbankpaymentModelData);
            if($scope.cashbankpaymentModelData.pmtType == "B"){
                $scope.cashbankpaymentModelData.pmtType = "bank";
                $scope.cashAccountList =[];
                $scope.bankAccountList =data.lBankList;
                $scope.cashbankpaymentModelData.accountName=data.accountName;
                $scope.cashbankpaymentModelData.files=data.files;
            }
            else{
                $scope.cashbankpaymentModelData.pmtType = "cash";
                $scope.bankAccountList =[];
                $scope.cashAccountList =data.lBankList;
                $scope.cashbankpaymentModelData.accountName=data.accountName;
                $scope.cashbankpaymentModelData.tcAmountHdr=data.tcAmountHdr;
                $scope.cashbankpaymentModelData.bcAmountHdr=data.bcAmountHdr;
                $scope.cashbankpaymentModelData.files=data.files;
            }
            
        }).error(function(data) {
        });
    }
        
    /**
     * print payment voucher 
     */
    $scope.printPaymentVoucherDiv = function(voucherNo){
        var url = 'app/cashbankPayment/print?cbVoucherNo=' + voucherNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
    $scope.cancel = function() {
        $state.go('app.finance.transaction.'+cbpHdrTok+'.list');
    };
    
    $scope.cancel1 = function() {
        $state.go('app.reports.finance.invoiceInformation');
    };
    
    $scope.cashbankpaymentModelDataTemp = {
            cbVoucherNo:'',cashbankPmtDate :'', cbpmtDate : '', pmtType:'bank', companyName : '', accountName : '', currencyCode : '',exchangeRate : 0.0,
            paidTo :'',chequeNo:'',chequeDate :'', chequeDt:'', bcAmountHdr : 0.0, narration:'', tcAmountHdr :0.0, cbptables: [],lBankList :[],addblock:false
    };
    
    $rootScope.uploadFile = function (element) {
        const maxSizeBytes = 12 * 1024 * 1024;
        if (element.files[0].size > maxSizeBytes) {
            logger.logError("File size exceeds 12MB. Please upload a smaller file.");
            return;
        }
        $timeout(function () {
            $scope.cashbankpaymentModelDataTemp.addblock = false;
        }, 100);
        $scope.excelfile = element.files[0];
        var blob = $scope.excelfile.slice(0, $scope.excelfile.size, '');
        $scope.excelfile = new File([blob], $scope.excelfile.name.replaceAll("#", "_"), { type: '' });
    }
    $scope.files = [];
    $scope.adduploadfiles = function () {
        var obj = []
        $scope.cashbankpaymentModelDataTemp.addblock = true;
        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            if ($scope.cashbankpaymentModelDataTemp.fileList == null) {
                $scope.cashbankpaymentModelDataTemp.fileList = [];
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
        $scope.cashbankpaymentModelDataTemp.filename = filename;
        angular.forEach($scope.files, function (row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }
        });
        $timeout(function () {
            $scope.cashbankpaymentModelDataTemp.addblock = false;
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
                            $scope.cashbankpaymentModelDataTemp.fileList.push({
                                filename: files.filename,
                                filepath: '',
                                invoiceno: invoiceNo
                            });
                            logger.logSuccess("File Uploaded successfully!");
                            $scope.cancel();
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
    
    
    
});


app.controller('cashBankPaymentListDraftCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$controller) {

    // --- Cash/Bank module awareness. Driven by ui-router state data; empty string => the
    //     original combined Cash Bank Payment module, so behaviour is unchanged there. ---
    var cbpPmtType = ($state.current.data && $state.current.data.paymentType) ? $state.current.data.paymentType : '';
    var cbpPmtTok  = cbpPmtType === 'C' ? 'cashpayment'    : (cbpPmtType === 'B' ? 'bankpayment'    : 'cashbankpayment');

    // Two-level approval applies to the Cash Payment and Bank Payment modules only. The
    // combined Cash Bank Payment module keeps its plain draft list.
    $scope.approvalEnabled = (cbpPmtType === 'C' || cbpPmtType === 'B');

    // Unfiltered copy of what the server returned. rowCollection is what smart-table
    // renders, so filtering rebuilds that from here rather than refetching.
    $scope.allDraftRows = [];

    // Arrived from a "First / Final Level Approval Pending" button, so land on that
    // level's list rather than making the approver pick the filter again.
    var requestedLevel = $location.search().level;
    $scope.approvalFilter = requestedLevel == 1 ? 'LEVEL1'
                          : (requestedLevel == 2 ? 'LEVEL2' : 'ALL');

    $scope.approvalFilterOptions = [
        { value : 'ALL',      label : 'All' },
        { value : 'LEVEL1',   label : 'Awaiting Approval 1' },
        { value : 'LEVEL2',   label : 'Awaiting Approval 2' },
        { value : 'REJECTED', label : 'Rejected' },
        { value : 'MINE',     label : 'Awaiting My Approval' }
    ];

    /** Rebuilds rowCollection from allDraftRows for the selected approval status. */
    $scope.applyApprovalFilter = function() {
        var filter = $scope.approvalFilter;

        if (!$scope.approvalEnabled || filter === 'ALL') {
            $scope.rowCollection = $scope.allDraftRows.slice();
            return;
        }

        $scope.rowCollection = $scope.allDraftRows.filter(function(row) {
            var rejected = row.approvalStatus === 'REJECTED';
            switch (filter) {
                case 'LEVEL1'   : return !rejected && row.approvalLevel === 0;
                case 'LEVEL2'   : return !rejected && row.approvalLevel === 1;
                case 'REJECTED' : return rejected;
                // Everything this user can actually action right now.
                case 'MINE'     : return row.canApproveLevel1 || row.canApproveLevel2;
                default         : return true;
            }
        });
    };

    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.pushCBReceiptListUtildraft = [];
    $scope.itemsByPage = 150;
    $scope.initial = {}; 
    $scope.receiptCode = 0;
        var start = new Date().getTime(); 
        console.log("form code 2")
        console.log($('#form_code_id').val())
    $scope.getCBRcptListdraft = function(){
            $scope.formcode = 'F0197';
    var url = 'app/cashbankPayment/draftList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+ $scope.formcode + '&paymentType=' + cbpPmtType;
    $http.get(url).success(function(data) {
        console.log("data:::::::::::::::::cbrList---draft:::::::::::");
        console.log(data);
        if (data.success == true) {
            $scope.pushCBReceiptListUtildraft(data);
            $scope.dataLoopCount++;
        } else {
            if ($scope.dataLoopCount == 0) {
                $scope.showEmptyLabel = true;
            }
            logger.logError("Error Please Try Again");
        }
        var end = new Date().getTime();
        var time = end - start;
        console.log('Execution time: ' + time);
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    }
    $scope.getCBRcptListdraft();
    $scope.pushCBReceiptListUtildraft = function(data) {
        if (utilsService.isUndefinedOrNull(data.lCashbankpaymentBean)) {
            $scope.showEmptyLabel = true;
        } else {
            // Keep the unfiltered set so the approval-status filter can work off it.
            $scope.allDraftRows = $scope.allDraftRows.concat(data.lCashbankpaymentBean);
            $scope.applyApprovalFilter();
            openDraftFromNotification();
        }
    };

    /**
     * Arrived here from a notification: ?openDraftNo=DCBP0006 means open that draft's
     * approval popup straight away, so the approver does not have to find the row.
     *
     * Opens in whichever mode the user is entitled to - approve if it is theirs to sign,
     * read-only otherwise - and clears the parameter so a refresh does not reopen it.
     */
    function openDraftFromNotification() {
        var requested = $location.search().openDraftNo;
        if (!requested) {
            return;
        }

        var row = $scope.allDraftRows.filter(function(r) { return r.draftNo === requested; })[0];
        $location.search('openDraftNo', null);

        if (!row) {
            // Already approved or rejected away - the draft is no longer on this list.
            logger.logError("Draft " + requested + " is no longer awaiting approval.");
            return;
        }

        $scope.openDraftRow(row);
    }
    
    $scope.editRowBtn= function(voucherNo) {
        $location.path("/transaction/"+cbpPmtTok+"/editTemp/"+voucherNo);
    };

    /* =====================================================================
     * Two-level draft approval (Cash Payment / Bank Payment)
     *
     * canApproveLevel1 / canApproveLevel2 arrive per row from the server, already
     * resolved against cbp_approval_config for the logged-in user - the level 1
     * approver sees only the level 1 action and the level 2 approver only the
     * level 2 action. Nothing here is an access check: every approve and reject
     * is re-validated server side before it takes effect.
     * ===================================================================== */

    /**
     * Edit and delete are the maker's, not the approver's. canEdit is decided server-side
     * (maker, and only while un-approved) rather than inferred here, so an approver
     * reviewing someone else's draft cannot alter or remove it.
     */
    $scope.canEditRow = function(row) {
        if (!$scope.approvalEnabled) {
            return true;
        }
        return row.canEdit === true;
    };

    $scope.approvalTooltip = function(row) {
        if (row.approvalStatus === 'REJECTED') {
            return 'Rejected by ' + (row.rejectedBy || '') + ' at level ' + (row.rejectedLevel || '') +
                   (row.rejectRemarks ? ' : ' + row.rejectRemarks : '');
        }
        if (row.approvalLevel === 1) {
            return 'Level 1 approved by ' + (row.level1ApprovedBy || '') + ' on ' + (row.level1ApprovedDt || '');
        }
        return 'Awaiting level 1 approval';
    };

    $scope.approvalDialog = {};

    /**
     * Opens the draft as a read-only voucher document. mode 'VIEW' just shows it;
     * 'APPROVE' and 'REJECT' add the confirm button, so an approver always sees the whole
     * voucher - header, attachments and every detail line - before signing.
     *
     * $scope.v holds the voucher the template renders. It comes from viewDraftVoucher,
     * which resolves the same master-table names a posted voucher shows (account head,
     * sub account, company, vessel, sector) rather than raw codes.
     */
    $scope.v = {};

    function round2(n) {
        return Math.round((parseFloat(n) || 0) * 100) / 100;
    }

    $scope.openApprovalDialog = function(row, level, mode) {
        $scope.approvalDialog = {
            draftNo : row.draftNo,
            level   : level,
            mode    : mode,
            row     : row,
            remarks : '',
            totalBc : 0,
            totalTc : 0,
            loading : true,
            saving  : false
        };
        $scope.v = {};

        ngDialog.open({
            scope          : $scope,
            template       : 'cbpApprovalModal',
            className      : 'ngdialog-theme-plain cbp-approval-ngdialog',
            showClose      : false,
            closeByDocument: false,
            closeByEscape  : false
        });

        $http.get('app/cashbankPayment/viewDraftVoucher?draftNo=' + row.draftNo + '&_=' + new Date().getTime())
            .success(function(data) {
                if (!data || !data.cbVoucherNo) {
                    $scope.approvalDialog.loading = false;
                    logger.logError("Unable to load the draft voucher.");
                    return;
                }

                $scope.v = data;
                if (!$scope.v.cbptables) {
                    $scope.v.cbptables = [];
                }
                if (!$scope.v.cbpInvoiceDtl) {
                    $scope.v.cbpInvoiceDtl = [];
                }

                // Totals let the approver confirm the lines add up to the header amount
                // they are signing for, without leaving the dialog.
                var totalBc = 0, totalTc = 0, totalLocal = 0;
                angular.forEach($scope.v.cbptables, function(dtl) {
                    totalBc    += parseFloat(dtl.cbpDtlBcAmount) || 0;
                    totalTc    += parseFloat(dtl.cbpDtlTcAmount) || 0;
                    totalLocal += parseFloat(dtl.localAmount) || 0;
                });
                $scope.approvalDialog.totalBc    = round2(totalBc);
                $scope.approvalDialog.totalTc    = round2(totalTc);
                $scope.approvalDialog.totalLocal = round2(totalLocal);

                var allocTc = 0, allocBc = 0;
                angular.forEach($scope.v.cbpInvoiceDtl, function(inv) {
                    allocTc += parseFloat(inv.receivedAmount) || 0;
                    allocBc += parseFloat(inv.receivedAmountUSD) || 0;
                });
                $scope.approvalDialog.allocTc = round2(allocTc);
                $scope.approvalDialog.allocBc = round2(allocBc);

                $scope.approvalDialog.loading = false;
            }).error(function() {
                $scope.approvalDialog.loading = false;
                logger.logError("Unable to load the draft voucher.");
            });
    };

    $scope.viewDraftRow = function(row) {
        $scope.openApprovalDialog(row, row.approvalLevel + 1, 'VIEW');
    };

    /**
     * Opens a row in whichever mode the user is entitled to: approve at the level it is
     * waiting on if it is theirs to sign, read-only otherwise.
     *
     * Shared by the voucher-number link, the eye icon and the jump from a notification,
     * so all three behave identically.
     */
    $scope.openDraftRow = function(row) {
        if (row.canApproveLevel1) {
            $scope.openApprovalDialog(row, 1, 'APPROVE');
        } else if (row.canApproveLevel2) {
            $scope.openApprovalDialog(row, 2, 'APPROVE');
        } else {
            $scope.viewDraftRow(row);
        }
    };

    $scope.closeApprovalDialog = function() {
        ngDialog.close();
    };

    $scope.confirmApproval = function() {
        $scope.approvalDialog.saving = true;
        $http.post('app/cashbankPayment/approveDraft', {
            draftNo     : $scope.approvalDialog.draftNo,
            level       : $scope.approvalDialog.level,
            remarks     : $scope.approvalDialog.remarks,
            paymentType : cbpPmtType
        }).success(function(result) {
            $scope.approvalDialog.saving = false;
            if (result.success) {
                logger.logSuccess(result.message);
                ngDialog.close();
                $scope.reloadDraftList();
            } else {
                logger.logError(result.message || "Unable to approve. Please try again.");
            }
        }).error(function() {
            $scope.approvalDialog.saving = false;
            logger.logError("Unable to approve. Please try again.");
        });
    };

    $scope.confirmRejection = function() {
        if (!$scope.approvalDialog.remarks || $scope.approvalDialog.remarks.trim() === '') {
            logger.logError("Please enter a reason for rejection.");
            return;
        }
        $scope.approvalDialog.saving = true;
        $http.post('app/cashbankPayment/rejectDraft', {
            draftNo     : $scope.approvalDialog.draftNo,
            level       : $scope.approvalDialog.level,
            remarks     : $scope.approvalDialog.remarks,
            paymentType : cbpPmtType
        }).success(function(result) {
            $scope.approvalDialog.saving = false;
            if (result.success) {
                logger.logSuccess(result.message);
                ngDialog.close();
                $scope.reloadDraftList();
            } else {
                logger.logError(result.message || "Unable to reject. Please try again.");
            }
        }).error(function() {
            $scope.approvalDialog.saving = false;
            logger.logError("Unable to reject. Please try again.");
        });
    };

    /** getCBRcptListdraft appends, so clear both collections before refetching. */
    $scope.reloadDraftList = function() {
        $scope.allDraftRows = [];
        $scope.rowCollection = [];
        $scope.displayedCollection = [];
        $scope.getCBRcptListdraft();
    };

    /**
     * Deletes a draft outright - header, detail lines, allocations and file records. The
     * uploaded files themselves are archived server-side rather than removed, so an
     * accidental delete is still recoverable from disk.
     *
     * Only offered while the draft is un-approved; the server refuses it once level 1 has
     * signed, and the icon is hidden in that state too.
     */
    $scope.confirmDeleteDraft = function(row) {
        if (!window.confirm('Delete draft ' + row.draftNo + '?\n\n'
                + 'Its detail lines, invoice allocations and attachments will be removed. '
                + 'This cannot be undone from the application.')) {
            return;
        }

        $http.get('app/cashbankPayment/deleteDraft?draftNo=' + row.draftNo).success(function(result) {
            if (result && result.success) {
                logger.logSuccess(result.message || 'Draft deleted.');
                $scope.reloadDraftList();
            } else {
                logger.logError((result && result.message) || 'Unable to delete the draft.');
            }
        }).error(function() {
            logger.logError('Unable to delete the draft.');
        });
    };

    $scope.deleteCBRcptRow = function(voucherNo) {
        $http.get('app/cashbankPayment/deleteCB?VoucherNo='+voucherNo).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Deleted successfully!");
                /*$scope.rowCollection = $scope.rowCollection.filter(function(obj) {
                    return obj.voucherNo !== sVoucherNo;
                });*/
                $scope.getCBRcptListdraft();
                ngDialog.close();
            }else{
                logger.logError("Unable to Delete");
                ngDialog.close();
            }
        }).error(function(data) {
            console.log("data" + data);
        });
       
   };
    

});
//app.controller('cashBankpaymentManualAllocationCtrl', function($scope, $rootScope, SHAREDOBJECT,
//        $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,
//        $state,sharedProperties,$stateParams,validationService,toaster) {
//    $scope.manualAllocation={
//            companyCode:'',
//            receiptCode:'',
//            supplierCode:'',
//            allotDate:'',
//            balanceAmount:'',
//    };
//    $scope.totalBCAmount=0.0;
//    $scope.totalTCAmount=0.0;
//    $scope.pendingInvoices =[];
//    $scope.rowCollection =[];
//    
//    var objOfUnAllocated=SHAREDOBJECT.getObj();
//    console.log(objOfUnAllocated)
//    $scope.getDropdownValues = function(){
//        $http.get('app/usermaster/getCompanyList?formCode='+'F0197').success(function(datas) {
//            $scope.companyList = datas;
//            var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
//            $scope.manualAllocation.companyCode=foundItemDest.id;
//            $scope.getSupplierList();
//            if(!$scope.isEmpty(objOfUnAllocated)){
//                $scope.manualAllocation.companyCode=objOfUnAllocated.companyCode;
//                
//            }
//            }).error(function(datas) {
//        });
//    };
//    $scope.getDropdownValues();
//    $scope.getSupplierList=function(){
//        $http.get('app/commonUtility/getAccountCodeListSupplier').success(function(datas) {
//            $scope.supllierList = datas;
//            if(!$scope.isEmpty(objOfUnAllocated)){
//                $scope.manualAllocation.supplierCode=objOfUnAllocated.acctHeadCode;
//            }
//            }).error(function(datas) {
//        });
//
//    }
//    $scope.isEmpty=function(obj) {
//        for(var key in obj) {
//            if(obj.hasOwnProperty(key))
//                return false;
//        }
//        return true;
//    }
//    $scope.getCurrentDate=function(){
//        var today = new Date();
//        var dd = today.getDate();
//        var mm = today.getMonth() + 1;
//
//        var yyyy = today.getFullYear();
//        if (dd < 10) {
//            dd = '0' + dd;
//        }
//        if (mm < 10) {
//            mm = '0' + mm;
//        }
//        var today = dd + '/' + mm + '/' + yyyy;
//        $scope.manualAllocation.allotDate = today;
//       
//}
//   
//    $scope.getCurrentDate();
//    $scope.$watch('manualAllocation.companyCode', function(newValue, oldValue) {
//            $scope.manualAllocation.balanceAmount =0.0;
//            $scope.balanceAmountTC=0.0;
//            $scope.manualAllocation.receiptCode='';
//             $scope.manualAllocation.supplierCode='';
//    });
//    
//    $scope.$watch('manualAllocation.supplierCode', function(newValue, oldValue) {
//        $scope.manualAllocation.balanceAmount =0.0;
//        $scope.balanceAmountTC=0.0;
//        $scope.manualAllocation.receiptCode='';
//        if (newValue != '' && newValue != undefined) {
//        if($scope.manualAllocation.companyCode != '' && $scope.manualAllocation.companyCode != undefined){
//            $http.get('app/cashbankPayment/supplierPaymentListWithCompany?supplierCode='+newValue+'&companyCode='+$scope.manualAllocation.companyCode).success(function(datas) {
//                $scope.receiptList = datas.lPaymentList;
//                $scope.pendingInvoices = datas.lpendingPaymentInvoiceList;
//                $scope.rowCollection = datas.lpendingPaymentInvoiceList;
//                if(!$scope.isEmpty(objOfUnAllocated)){
//                    $scope.manualAllocation.receiptCode=objOfUnAllocated.paymentNo;
//                }
//                }).error(function(datas) {
//            });
//        }else{
//            $scope.invoiceAllocation.customerCode =''
//            logger.logError("Please select Company first!..");
//        }
//        }
//    });
//    
//    
//    $scope.$watch('manualAllocation.receiptCode', function(newValue, oldValue) {
//        if (newValue != '' && newValue != undefined) {
//        $http.get('app/cashbankPayment/getAdvanceAmount?receiptCode='+newValue+'&customerCode='+$scope.manualAllocation.supplierCode+'&companyCode='+$scope.manualAllocation.companyCode).success(function(datas) {
//            $scope.manualAllocation.balanceAmount = datas.balanceAmount;
//            $scope.balanceAmountTC = datas.balanceAmountTC;
//            $scope.currencyCode = datas.currencyCode;
//            }).error(function(datas) {
//        });
//        }
//        });
//       
//    
//    $scope.cancel = function() {
//        $scope.manualAllocation.companyCode='';
//        $scope.pendingInvoices=[];
//        $scope.rowCollection =[];
//        $state.go("app.finance.transaction."+cbpHdrTok+".list");
//    }
//    
//    $scope.calculateTotalAmountForIA =function(rowIndex){
//        /*angular.forEach($scope.displayedCollection, function(row, index) {
//            var check =row.select;
//            if (check && (rowIndex === index)) {
//                row.payTCAmount =row.tcAmount;
//                row.payAmount =row.bcAmount;
//                $scope.totalTCAmount= parseFloat($scope.totalTCAmount)+parseFloat(row.payTCAmount);
//                $scope.totalBCAmount =parseFloat($scope.totalBCAmount)+parseFloat(row.payAmount);
//            }else if (!check && (rowIndex === index)){
//                row.payTCAmount =row.tcAmount;
//                row.payAmount =row.bcAmount;
//                $scope.totalTCAmount= parseFloat($scope.totalTCAmount)-parseFloat(row.payTCAmount);
//                $scope.totalBCAmount =parseFloat($scope.totalBCAmount)-parseFloat(row.payAmount);
//            }
//        });*/
//        var rowObject=$scope.displayedCollection[rowIndex];
//            var check =rowObject.select;
//            if (check) {
//                rowObject.payTCAmount =rowObject.tcAmount;
//                rowObject.payAmount =rowObject.bcAmount;
//                $scope.totalTCAmount= parseFloat($scope.totalTCAmount)+parseFloat(rowObject.payTCAmount);
//                $scope.totalBCAmount =parseFloat($scope.totalBCAmount)+parseFloat(rowObject.payAmount);
//            }else if (!check){
//                rowObject.payTCAmount =rowObject.tcAmount;
//                rowObject.payAmount =rowObject.bcAmount;
//                $scope.totalTCAmount= parseFloat($scope.totalTCAmount)-parseFloat(rowObject.payTCAmount);
//                $scope.totalBCAmount =parseFloat($scope.totalBCAmount)-parseFloat(rowObject.payAmount);
//                rowObject.payTCAmount =0;
//                rowObject.payAmount =0;
//            }
//        
//        $scope.totalBCAmount =parseFloat((($scope.totalBCAmount)*100)/100).toFixed(2);
//        $scope.totalTCAmount =parseFloat((($scope.totalTCAmount)*100)/100).toFixed(2);
//    };
//    
//    
//    $scope.calculateTCAmount= function(rowdata){
//            rowdata.select=true;
//            rowdata.payTCAmount = (rowdata.exchangeRate *((isNaN(parseFloat(rowdata.payAmount, 10))?0:rowdata.payAmount))).toFixed(2);
//            if(rowdata.payTCAmount == 0){
//                rowdata.select=false;
//            }
//            $scope.calculateTotalAmount();
//    };
//
//    $scope.calculateBCAmount= function(rowdata){
//        rowdata.select=true;
//        rowdata.payAmount=  Math.floor(((isNaN(parseFloat(rowdata.payTCAmount, 10))?0:rowdata.payTCAmount) / parseFloat(rowdata.exchangeRate))*100)/100;
//        if(rowdata.payAmount == 0){
//            rowdata.select=false;
//        }
//        $scope.calculateTotalAmount();
//    };
//    $scope.calculateTotalAmount = function(rowdata){
//        var pendigInvDtlRowDatas = $scope.pendingInvoices;
//        var bcAmt = 0, tcAmt = 0;
//        angular.forEach(pendigInvDtlRowDatas, function(item, key) {
//            bcAmt += parseFloat(pendigInvDtlRowDatas[key].payAmount);
//            tcAmt += parseFloat(pendigInvDtlRowDatas[key].payTCAmount);
//            $scope.totalTCAmount = parseFloat(tcAmt);
//            $scope.totalBCAmount = parseFloat(bcAmt);
//        });
//
//        $scope.totalBCAmount =parseFloat((($scope.totalBCAmount)*100)/100).toFixed(2);
//        $scope.totalTCAmount =parseFloat((($scope.totalTCAmount)*100)/100).toFixed(2);
//    };
//    
//
//        $scope.allocateInvoice = function(tableList) {
//            
//        if (new validationService().checkFormValidity($scope.cbpManualAllocationForm)) {
//            var objArray=[];
//            objArray=$filter('filter')(tableList,{
//                select : true
//            },true);
//            if(objArray.length > 0){
//                var isFlag = false;
//                $scope.tablerow = [];
//                angular.forEach(tableList, function(row, index) {
//                    if (row.select) {
//                        if (Number(row.payAmount) == 0 || row.payAmount == null) {
//                            isFlag = false;
//                            logger.logError("Amount should be greater than 0 for selected row ");
//                        } else if ($scope.totalBCAmount != $scope.manualAllocation.balanceAmount) {
//                            isFlag = false;
//                            logger.logError("Allocation amount exceeding balance amount..");
//                        } else {
//                            isFlag = true;
//                            $scope.tablerow.push(row);
//                        }
//                    }
//                });
//                if ($scope.tablerow.length > 0 && isFlag) {
//                    $scope.manualAllocation = {
//                        lPendingInvoice : $scope.tablerow,
//                        payemntReceiptCode : $scope.manualAllocation.receiptCode,
//                        companyCode : $scope.manualAllocation.companyCode,
//                        supplierCode : $scope.manualAllocation.supplierCode,
//                        balanceAmt : $scope.manualAllocation.balanceAmount,
//                        allocationAmt : $scope.totalBCAmount,
//                        allotDate: $scope.manualAllocation.allotDate,
//                    }
//                    $http.post('app/cashbankPayment/cbpallocateInvoice', $scope.manualAllocation).success(function(datas) {
//                        if (datas.success) {
//                            logger.logSuccess("Manual Invoice allocated successfully");
//                            logger.logSuccess("Journal Voucher Ref No -" + datas.voucherNo);
//                            $state.go("app.finance.transaction."+cbpHdrTok+".list");
//
//                        } else {
//                            logger.logError("Unable to allocate.Please try again ");
//                        }
//                    }).error(function(datas) {
//                    });
//                }
//                
//            }else{
//                logger.logError("Please select atleast 1 invoice to allocate!..");
//            }
//            
//        } else {
//            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.cbpManualAllocationForm.$validationSummary), 5500, 'trustedHtml');
//        }
//    }
//});
app.controller('cashBankpaymentManualAllocationCtrl', function($scope, $rootScope, SHAREDOBJECT,
        $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,
        $state,sharedProperties,$stateParams,validationService,toaster) {

    // --- Cash/Bank module awareness (empty => combined module, unchanged) ---
    var cbpPmtType = ($state.current.data && $state.current.data.paymentType) ? $state.current.data.paymentType : '';
    var cbpHdrTok  = cbpPmtType === 'C' ? 'cashpaymenthdr' : (cbpPmtType === 'B' ? 'bankpaymenthdr' : 'cashbankpaymenthdr');

    $scope.manualAllocation={
            companyCode:'',
            receiptCode:'',
            supplierCode:'',
            allotDate:'',
            balanceAmount:'',
            exchangeLoss:0,
            voucherDate:''
    };
    $scope.totalBCAmount=0.0;
    $scope.totalTCAmount=0.0;
    $scope.pendingInvoices =[];
    $scope.rowCollection =[];
    $scope.exchangeLoss = 0;

    var objOfUnAllocated=SHAREDOBJECT.getObj();
    console.log(objOfUnAllocated)
    $scope.getDropdownValues = function(){
        $http.get('app/usermaster/getCompanyList?formCode='+'F0197').success(function(datas) {
            $scope.companyList = datas;
            var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
            $scope.manualAllocation.companyCode=foundItemDest.id;
            $scope.getSupplierList();
            if(!$scope.isEmpty(objOfUnAllocated)){
                $scope.manualAllocation.companyCode=objOfUnAllocated.companyCode;
                
            }
            }).error(function(datas) {
        });
    };
    $scope.getDropdownValues();
    $scope.getSupplierList=function(){
        $http.get('app/commonUtility/getAccountCodeListSupplier').success(function(datas) {
            $scope.supllierList = datas;
            if(!$scope.isEmpty(objOfUnAllocated)){
                $scope.manualAllocation.supplierCode=objOfUnAllocated.acctHeadCode;
            }
            }).error(function(datas) {
        });

    }
    $scope.isEmpty=function(obj) {
        for(var key in obj) {
            if(obj.hasOwnProperty(key))
                return false;
        }
        return true;
    }
    $scope.getCurrentDate=function(){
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
        $scope.manualAllocation.allotDate = today;
       
}
   
    $scope.getCurrentDate();
    
    $scope.$watch('manualAllocation.allotDate', function(value, oldValue) {
        if (value != '' && value != undefined) {
            var res = value.split("/");
             if($scope.manualAllocation.companyCode!=null && $scope.manualAllocation.companyCode!='' && $scope.manualAllocation.companyCode!=undefined){
                    $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+ $scope.manualAllocation.allotDate+"&company="+$scope.manualAllocation.companyCode).success(function(datas) {
                        if(datas){
                            var res =$scope.manualAllocation.allotDate.split("/");
                            logger.logError("Account closed for year"+'\n'+ res[2]);
                            $scope.manualAllocation.allotDate = '';
                        }else{
                            
                            /*let today = new Date();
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
                            
                              var date1 = stringToDate($scope.manualAllocation.allotDate, "dd/MM/yyyy", "/");
                              var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");
                              
                              
                            
                       if(date1<date2 || date1>date2){
                           logger.logError("System will not allow backdated entry.");
                           $scope.manualAllocation.allotDate='';
                       }  */
                            
                            
                            
                            
                            
                            var resd =$scope.manualAllocation.allotDate;
                            var res =$scope.manualAllocation.allotDate.split("/");
                            var year = (new Date).getFullYear();
                            if(res[2]>year){
                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                $scope.manualAllocation.allotDate = oldValue;
                            }
                        }
                    })
                }else{
                    $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                        if(datas){
							var res = $scope.manualAllocation.allotDate.split("/");
                            logger.logError("Account closed for year"+'\n'+ res[2]);
                            $scope.manualAllocation.allotDate = '';
                        }
                    })
                } 
            }
     });
     
     
    $scope.$watch('manualAllocation.companyCode', function(newValue, oldValue) {
            $scope.manualAllocation.balanceAmount =0.0;
            $scope.balanceAmountTC=0.0;
            $scope.manualAllocation.receiptCode='';
             $scope.manualAllocation.supplierCode='';
    });
    
    $scope.$watch('manualAllocation.supplierCode', function(newValue, oldValue) {
        $scope.manualAllocation.balanceAmount =0.0;
        $scope.balanceAmountTC=0.0;
        $scope.manualAllocation.receiptCode='';
        if (newValue != '' && newValue != undefined) {
        if($scope.manualAllocation.companyCode != '' && $scope.manualAllocation.companyCode != undefined){
            $http.get('app/cashbankPayment/supplierPaymentListWithCompany?supplierCode='+newValue+'&companyCode='+$scope.manualAllocation.companyCode+'&voucherdt='+$scope.manualAllocation.voucherDate+'&paymentType='+cbpPmtType).success(function(datas) {
                $scope.receiptList = datas.lPaymentList;
                $scope.pendingInvoices = datas.lpendingPaymentInvoiceList;
                $scope.rowCollection = datas.lpendingPaymentInvoiceList;
                if(!$scope.isEmpty(objOfUnAllocated)){
                    $scope.manualAllocation.receiptCode=objOfUnAllocated.paymentNo;
                }
                }).error(function(datas) {
            });
        }else{
            $scope.invoiceAllocation.customerCode =''
            logger.logError("Please select Company first!..");
        }
        }
    });
    
    
    $scope.$watch('manualAllocation.receiptCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
        $http.get('app/cashbankPayment/getAdvanceAmount?receiptCode='+newValue+'&customerCode='+$scope.manualAllocation.supplierCode+'&companyCode='+$scope.manualAllocation.companyCode).success(function(datas) {
            $scope.manualAllocation.balanceAmount = datas.balanceAmount;
            $scope.balanceAmountTC = datas.balanceAmountTC;
            $scope.currencyCode = datas.currencyCode;
            $scope.voucherDate= datas.voucherDate;
            
            if($scope.manualAllocation.companyCode != '' && $scope.manualAllocation.companyCode != undefined){
                $http.get('app/cashbankPayment/supplierPaymentListWithCompany?supplierCode='+$scope.manualAllocation.supplierCode+'&companyCode='+$scope.manualAllocation.companyCode+'&voucherdt='+$scope.manualAllocation.voucherDate+'&paymentType='+cbpPmtType).success(function(datas) {
                    $scope.receiptList = datas.lPaymentList;
                    $scope.pendingInvoices = datas.lpendingPaymentInvoiceList;
                    $scope.rowCollection = datas.lpendingPaymentInvoiceList;

                    }).error(function(datas) {
                });
            }else{
                $scope.invoiceAllocation.customerCode =''
                logger.logError("Please select Company first!..");
            }
            }).error(function(datas) {
        });
        }
        });
       
    
    $scope.cancel = function() {
        $scope.manualAllocation.companyCode='';
        $scope.pendingInvoices=[];
        $scope.rowCollection =[];
        $state.go("app.finance.transaction."+cbpHdrTok+".list");
    }
    
    $scope.calculateTotalAmountForIA =function(rowIndex){
        /*angular.forEach($scope.displayedCollection, function(row, index) {
            var check =row.select;
            if (check && (rowIndex === index)) {
                row.payTCAmount =row.tcAmount;
                row.payAmount =row.bcAmount;
                $scope.totalTCAmount= parseFloat($scope.totalTCAmount)+parseFloat(row.payTCAmount);
                $scope.totalBCAmount =parseFloat($scope.totalBCAmount)+parseFloat(row.payAmount);
            }else if (!check && (rowIndex === index)){
                row.payTCAmount =row.tcAmount;
                row.payAmount =row.bcAmount;
                $scope.totalTCAmount= parseFloat($scope.totalTCAmount)-parseFloat(row.payTCAmount);
                $scope.totalBCAmount =parseFloat($scope.totalBCAmount)-parseFloat(row.payAmount);
            }
        });*/
        var rowObject=$scope.displayedCollection[rowIndex];
            var check =rowObject.select;
            if (check) {
                rowObject.payTCAmount =rowObject.tcAmount;
                rowObject.payAmount =rowObject.bcAmount;
                $scope.totalTCAmount= parseFloat($scope.totalTCAmount)+parseFloat(rowObject.payTCAmount);
                $scope.totalBCAmount =parseFloat($scope.totalBCAmount)+parseFloat(rowObject.payAmount);
            }else if (!check){
                rowObject.payTCAmount =rowObject.tcAmount;
                rowObject.payAmount =rowObject.bcAmount;
                $scope.totalTCAmount= parseFloat($scope.totalTCAmount)-parseFloat(rowObject.payTCAmount);
                $scope.totalBCAmount =parseFloat($scope.totalBCAmount)-parseFloat(rowObject.payAmount);
                rowObject.payTCAmount =0;
                rowObject.payAmount =0;
            }
        
        $scope.totalBCAmount =parseFloat((($scope.totalBCAmount)*100)/100).toFixed(3);
        $scope.totalTCAmount =parseFloat((($scope.totalTCAmount)*100)/100).toFixed(3);
    };
    
    $scope.$watch('exchangeLoss', function(newValue, oldValue) {
        debugger;
        $scope.calculateTotalAmount();
    });

    $scope.calculateTCAmount= function(rowdata){
            rowdata.select=true;
            rowdata.payTCAmount = (rowdata.exchangeRate *((isNaN(parseFloat(rowdata.payAmount, 10))?0:rowdata.payAmount))).toFixed(2);
            if(rowdata.payTCAmount == 0){
                rowdata.select=false;
            }
            $scope.calculateTotalAmount();
    };

    $scope.calculateBCAmount= function(rowdata){
        rowdata.select=true;
        rowdata.payAmount=  Math.floor(((isNaN(parseFloat(rowdata.payTCAmount, 10))?0:rowdata.payTCAmount) / parseFloat(rowdata.exchangeRate))*100)/100;
        if(rowdata.payAmount == 0){
            rowdata.select=false;
        }
        $scope.calculateTotalAmount();
    };
    $scope.calculateTotalAmount = function(rowdata){
        var pendigInvDtlRowDatas = $scope.pendingInvoices;
//        $scope.exchangeLoss=0.0;
        var bcAmt = 0, tcAmt = 0;
        angular.forEach(pendigInvDtlRowDatas, function(item, key) {
            bcAmt += parseFloat(pendigInvDtlRowDatas[key].payAmount);
            tcAmt += parseFloat(pendigInvDtlRowDatas[key].payTCAmount);
            $scope.totalTCAmount = parseFloat(tcAmt);
            $scope.totalBCAmount = parseFloat(bcAmt);
        });

//        $scope.totalBCAmount =parseFloat((($scope.totalBCAmount)*100)/100).toFixed(2);
//        $scope.totalTCAmount =parseFloat((($scope.totalTCAmount)*100)/100).toFixed(2);
        $scope.totalBCAmount = ($scope.totalBCAmount + parseFloat($scope.exchangeLoss)).toFixed(2);
        $scope.totalTCAmount = ($scope.totalTCAmount + parseFloat($scope.exchangeLoss)).toFixed(2);
        console.log("changed bc amount")
        console.log($scope.totalBCAmount)
    };
    

        $scope.allocateInvoice = function(tableList) {
            
        if (new validationService().checkFormValidity($scope.cbpManualAllocationForm)) {
            var objArray=[];
            objArray=$filter('filter')(tableList,{
                select : true
            },true);
            if(objArray.length > 0){
                var isFlag = false;
                $scope.tablerow = [];
                angular.forEach(tableList, function(row, index) {
                    if (row.select) {
                        if (Number(row.payAmount) == 0 || row.payAmount == null) {
                            isFlag = false;
                            logger.logError("Amount should be greater than 0 for selected row ");
                        } else if ($scope.totalBCAmount > ( $scope.manualAllocation.balanceAmount + $scope.exchangeLoss)) {
                            isFlag = false;
                            logger.logError("Allocation amount exceeding balance amount..");
                        } else {
                            isFlag = true;
                            $scope.tablerow.push(row);
                        }
                    }
                });
                if ($scope.tablerow.length > 0 && isFlag) {
                    $scope.manualAllocation = {
                        lPendingInvoice : $scope.tablerow,
                        payemntReceiptCode : $scope.manualAllocation.receiptCode,
                        companyCode : $scope.manualAllocation.companyCode,
                        supplierCode : $scope.manualAllocation.supplierCode,
                        balanceAmt : $scope.manualAllocation.balanceAmount,
                        exchangeLoss : $scope.exchangeLoss,
                        allocationAmt : $scope.totalBCAmount,
                        allotDate: $scope.manualAllocation.allotDate,
                    }
                    $http.post('app/cashbankPayment/cbpallocateInvoice', $scope.manualAllocation).success(function(datas) {
                        if (datas.success) {
                            logger.logSuccess("Manual Invoice allocated successfully");
                            logger.logSuccess("Journal Voucher Ref No -" + datas.voucherNo);
                            $state.go("app.finance.transaction."+cbpHdrTok+".list");

                        } else {
                            logger.logError("Unable to allocate.Please try again ");
                        }
                    }).error(function(datas) {
                    });
                }
                
            }else{
                logger.logError("Please select atleast 1 invoice to allocate!..");
            }
            
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.cbpManualAllocationForm.$validationSummary), 5500, 'trustedHtml');
        }
    }
});
app.service('SHAREDOBJECT',function(){
    var obj={};
    return{
        getObj:function(){
            return obj;
        },
        setObj:function(newObj){
            obj=newObj;
        }
    }
})

app.controller('cbpUnAllocatedCtrl', function($scope, $rootScope,
        $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,
        $state,sharedProperties,$stateParams,validationService,toaster,SHAREDOBJECT) {

   // --- Cash/Bank module awareness (empty => combined module, unchanged) ---
   var cbpPmtType = ($state.current.data && $state.current.data.paymentType) ? $state.current.data.paymentType : '';
   var cbpHdrTok  = cbpPmtType === 'C' ? 'cashpaymenthdr' : (cbpPmtType === 'B' ? 'bankpaymenthdr' : 'cashbankpaymenthdr');

   $scope.unAllocObj={
           companyCode:''
   };
    $scope.rowCollection =[];
   
    $scope.getDropdownValues = function(){
        $http.get('app/usermaster/getCompanyList?formCode='+'F0197').success(function(datas) {
            $scope.companyList = datas;
            var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
            $scope.unAllocObj.companyCode=foundItemDest.id;
            }).error(function(datas) {
        });
    };
    
    $scope.getDropdownValues();
    
   $rootScope.searchUnAllocatedList=function(){
       $rootScope.getUnAllocatedList();
   }
    
   $rootScope.getUnAllocatedList=function(){
        $http.get('app/cashbankPayment/getUnAllocatedList?companyCode='+$scope.unAllocObj.companyCode+'&paymentType='+cbpPmtType).success(function(datas) {
            console.log(datas)
            $scope.rowCollection = datas.unAllocatedList;;
            }).error(function(datas) {
        });
    }
   $rootScope.getUnAllocatedList();
    $scope.cancel = function() {
        $state.go("app.finance.transaction."+cbpHdrTok+".list");
    }
    $rootScope.viewCBP=function(objUnAllocated){
        SHAREDOBJECT.setObj(objUnAllocated);
        $location.path('/transaction/'+cbpHdrTok+'/manualAllocation');
    }
    
    
});

/**
 * Petra Sync - full screen (Cash Payment and Bank Payment share it).
 *
 * Lists every voucher eligible for Petra (posted, Neptune C0002, not reversed) with its
 * status - Not Synced / Synced / Changed / Failed - and pushes the ones the user picks.
 * The ui-router state data supplies paymentType ('C' / 'B') so each module sees only its
 * own vouchers. State sits under $scope.petra (one object) so nothing is shadowed.
 */
app.controller('cashBankPaymentPetraSyncCtrl', function($scope, $http, $state, $location, logger) {

    var pmtType  = ($state.current.data && $state.current.data.paymentType) ? $state.current.data.paymentType : '';
    var listPath = '/transaction/' + (pmtType === 'C' ? 'cashpaymenthdr' : (pmtType === 'B' ? 'bankpaymenthdr' : 'cashbankpaymenthdr')) + '/list';
    var url      = 'app/cashbankPaymentPetraSync/';

    $scope.moduleLabel = pmtType === 'C' ? 'Cash Payment' : (pmtType === 'B' ? 'Bank Payment' : 'Cash / Bank Payment');
    $scope.petra = { rows : [], ticked : {}, filter : '', search : '', loading : false, busy : false, allTicked : false };

    $scope.backToList = function() {
        $location.path(listPath);
    };

    $scope.petraLoad = function() {
        $scope.petra.loading = true;
        $http.get(url + 'list?paymentType=' + pmtType).success(function(data) {
            $scope.petra.loading = false;
            $scope.petra.rows = (data && data.list) ? data.list : [];
            $scope.petra.ticked = {};
            $scope.petra.allTicked = false;
        }).error(function() {
            $scope.petra.loading = false;
            logger.logError("Could not load the Petra Sync list. Please try again.");
        });
    };

    /** Rows after the status chip and the free-text search. */
    $scope.petraVisibleRows = function() {
        var f = $scope.petra.filter;
        var q = ($scope.petra.search || '').toLowerCase();
        return $scope.petra.rows.filter(function(r) {
            if (f && r.syncStatus !== f) {
                return false;
            }
            if (!q) {
                return true;
            }
            return [r.voucherNo, r.petraVoucherNo, r.accountName, r.narration, r.message]
                .join(' ').toLowerCase().indexOf(q) > -1;
        });
    };

    $scope.petraCount = function(status) {
        return $scope.petra.rows.filter(function(r) { return r.syncStatus === status; }).length;
    };

    /** Ticked vouchers that are on screen (a filter hides rows, so hidden ticks are ignored). */
    $scope.petraTickedNos = function() {
        return $scope.petraVisibleRows()
            .filter(function(r) { return $scope.petra.ticked[r.voucherNo]; })
            .map(function(r) { return r.voucherNo; });
    };

    /** Everything that still needs sending: never sent, changed since, or failed last time. */
    $scope.petraPendingNos = function() {
        return $scope.petra.rows
            .filter(function(r) { return r.syncStatus !== 'Synced'; })
            .map(function(r) { return r.voucherNo; });
    };

    $scope.petraToggleAll = function() {
        angular.forEach($scope.petraVisibleRows(), function(r) {
            $scope.petra.ticked[r.voucherNo] = $scope.petra.allTicked;
        });
    };

    $scope.petraSyncSelected = function() {
        $scope.petraRunSync($scope.petraTickedNos());
    };

    $scope.petraSyncPending = function() {
        $scope.petraRunSync($scope.petraPendingNos());
    };

    $scope.petraRunSync = function(voucherNos) {
        if (!voucherNos || voucherNos.length === 0) {
            logger.logError("Nothing to sync.");
            return;
        }
        $scope.petra.busy = true;
        $http.post(url + 'sync', { voucherNos : voucherNos }).success(function(data) {
            $scope.petra.busy = false;

            // Fold each attempted voucher's new status back into the list in place.
            var byNo = {};
            angular.forEach($scope.petra.rows, function(r, i) { byNo[r.voucherNo] = i; });
            angular.forEach((data && data.list) ? data.list : [], function(updated) {
                if (byNo.hasOwnProperty(updated.voucherNo)) {
                    $scope.petra.rows[byNo[updated.voucherNo]] = updated;
                }
                $scope.petra.ticked[updated.voucherNo] = false;
            });
            $scope.petra.allTicked = false;

            var fileNote = data.filesSentCount > 0 ? " " + data.filesSentCount + " file(s) sent." : "";
            if (data.failedCount > 0) {
                logger.logError(data.syncedCount + " synced, " + data.failedCount
                    + " failed. See the Message column for the reason." + fileNote);
            } else if (data.filesFailedCount > 0) {
                // the vouchers are in Petra; only some attachments did not go
                logger.logError(data.syncedCount + " voucher(s) synced, but " + data.filesFailedCount
                    + " file(s) failed to upload. Use Send Files to retry." + fileNote);
            } else {
                logger.logSuccess(data.syncedCount + " voucher(s) synced to Petra." + fileNote);
            }
        }).error(function() {
            $scope.petra.busy = false;
            logger.logError("Petra sync failed. Please try again.");
        });
    };

    /** Retry only the attachments Petra does not have yet, for vouchers that are already Synced. */
    $scope.petraSyncFilesSelected = function() {
        var nos = $scope.petraTickedNos();
        if (nos.length === 0) {
            logger.logError("Nothing selected.");
            return;
        }
        $scope.petra.busy = true;
        $http.post(url + 'syncFiles', { voucherNos : nos }).success(function(data) {
            $scope.petra.busy = false;
            var byNo = {};
            angular.forEach($scope.petra.rows, function(r, i) { byNo[r.voucherNo] = i; });
            angular.forEach((data && data.list) ? data.list : [], function(updated) {
                if (byNo.hasOwnProperty(updated.voucherNo)) {
                    $scope.petra.rows[byNo[updated.voucherNo]] = updated;
                }
                $scope.petra.ticked[updated.voucherNo] = false;
            });
            $scope.petra.allTicked = false;

            if (data.filesFailedCount > 0 || data.failedCount > 0) {
                logger.logError(data.filesSentCount + " file(s) sent, " + data.filesFailedCount
                    + " failed. See the Message column.");
            } else if (data.filesSentCount === 0) {
                logger.logSuccess("No files were waiting to be sent.");
            } else {
                logger.logSuccess(data.filesSentCount + " file(s) sent to Petra.");
            }
        }).error(function() {
            $scope.petra.busy = false;
            logger.logError("Sending files failed. Please try again.");
        });
    };

    /** Label colour for the Files column: all sent / some missing / none to send. */
    $scope.petraFilesClass = function(row) {
        if (!row.fileCount) { return 'label-default'; }
        if (row.fileSentCount >= row.fileCount) { return 'label-success'; }
        return row.fileMessage ? 'label-danger' : 'label-warning';
    };

    $scope.petraLoad();
});

/**
 * Attachment preview for Cash / Bank Payment: <a cbp-preview="folder/{{invoiceno}}/{{filename}}">.
 *
 * The file is fetched and shown from a blob URL, so nothing is saved to disk and the
 * server's frame-blocking headers do not apply. Only PDF, image and plain text types are
 * previewable: a blob URL runs in this site's origin, so an uploaded HTML or SVG file
 * must never be rendered. Other types keep the icon hidden and are download only.
 */
app.directive('cbpPreview', function($http, $document, $window, $rootScope, logger) {
    var TYPES = {
        pdf : 'application/pdf',
        png : 'image/png', jpg : 'image/jpeg', jpeg : 'image/jpeg', gif : 'image/gif',
        bmp : 'image/bmp', webp : 'image/webp',
        txt : 'text/plain', csv : 'text/plain'
    };
    var overlay = null, blobUrl = null;

    function typeOf(path) {
        var name = String(path || '');
        var ext = name.substring(name.lastIndexOf('.') + 1).toLowerCase();
        return TYPES.hasOwnProperty(ext) ? TYPES[ext] : null;
    }

    function close() {
        if (overlay) {
            overlay.remove();
            overlay = null;
        }
        if (blobUrl) {
            $window.URL.revokeObjectURL(blobUrl);
            blobUrl = null;
        }
        $document.off('keydown.cbpPreview');
    }

    function show(data, type, name) {
        close();
        blobUrl = $window.URL.createObjectURL(new Blob([data], { type : type }));

        overlay = angular.element('<div style="position:fixed;top:0;left:0;right:0;bottom:0;'
            + 'background:rgba(0,0,0,.65);z-index:20000;padding:3vh 4vw;"></div>');
        var box = angular.element('<div style="background:#fff;height:94vh;display:flex;'
            + 'flex-direction:column;border-radius:3px;"></div>');
        var bar = angular.element('<div style="padding:6px 10px;border-bottom:1px solid #ddd;'
            + 'display:flex;align-items:center;"></div>');
        var title = angular.element('<strong style="flex:1;overflow:hidden;white-space:nowrap;'
            + 'text-overflow:ellipsis;"></strong>').text(name);
        var download = angular.element('<a class="btn btn-default btn-sm" style="margin-right:6px;">'
            + '<i class="fa fa-download"></i> Download</a>').attr({ href : blobUrl, download : name });
        var closeBtn = angular.element('<button type="button" class="btn btn-default btn-sm">Close</button>')
            .on('click', close);
        var body = angular.element('<div style="flex:1;overflow:auto;text-align:center;"></div>');

        if (type.indexOf('image/') === 0) {
            body.append(angular.element('<img style="max-width:100%;">').attr('src', blobUrl));
        } else {
            body.append(angular.element('<iframe style="width:100%;height:100%;border:0;"></iframe>')
                .attr('src', blobUrl));
        }

        bar.append(title).append(download).append(closeBtn);
        box.append(bar).append(body);
        overlay.append(box);
        $document.find('body').append(overlay);

        $document.on('keydown.cbpPreview', function(e) {
            if (e.which === 27) {
                close();
            }
        });
    }

    $rootScope.$on('$locationChangeStart', close);

    return {
        restrict : 'A',
        link : function(scope, element, attrs) {
            element.attr('title', 'Preview').css({ cursor : 'pointer', marginLeft : '6px' });
            element.html('<i class="fa fa-eye"></i>');

            attrs.$observe('cbpPreview', function(path) {
                element.css('display', typeOf(path) ? '' : 'none');
            });

            element.on('click', function(e) {
                e.preventDefault();
                var path = attrs.cbpPreview;
                var type = typeOf(path);
                if (!type) {
                    return;
                }
                var name = path.substring(path.lastIndexOf('/') + 1);
                var url = encodeURI(path).replace(/#/g, '%23').replace(/\?/g, '%3F');

                $http.get(url, { responseType : 'arraybuffer' }).success(function(data, status, headers) {
                    // An expired session answers 200 with the login page instead of the file.
                    if (String(headers('content-type') || '').indexOf('text/html') === 0) {
                        logger.logError("Unable to preview the file. Please log in again.");
                        return;
                    }
                    show(data, type, name);
                }).error(function() {
                    logger.logError("Unable to preview the file.");
                });
            });
        }
    };
});
