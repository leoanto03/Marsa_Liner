'use strict';
app.controller('remittanceRcptListCtrl', function($scope, $rootScope, $http, $location, 
        logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$controller,$timeout,$interval,$injector) {
    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];
    $scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
    if(window.localStorage.getItem('receipt_list')==$scope.currentURL){
         //alert('window ' + $scope.currentURL + ' is already opened');
         //window.focus();
         //window.open($rootScope.currentURL,'_self').close();
         setTimeout(window.close(),5000);
         localStorage.removeItem('receipt');
     }else{
         window.localStorage.setItem('receipt', $scope.currentURL);
         localStorage.removeItem('receipt');
     }
    console.log("INJECTOR"+$injector);
   
    $scope.offsetCount = 0;
    $scope.limitCount = 50;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.pushCBReceiptListUtildraft = [];
    $scope.itemsByPage = 150;
    $scope.initial = {}; 
    //$scope.receiptCode = 0;
    $scope.receipt = '';
    $scope.receiptno = '';
    $scope.vouchercode = '';
        
    
    
    //pono
    $('#receipt').selectivity({
        ajax : {
            url : 'app/remittanceRcpt/getVoucherno',
            dataType : 'json',
            minimumInputLength : 3,
            maximumInputLength : 10,
            quietMillis : 250,

            params : function(term, offset) {
                if (!isNaN(Number(term)) || term.length <= 20) {
                    return {
                        receipt : term,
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

    $('#receipt').on('selectivity-selected', function(obj) {
        $scope.receipt = obj.id;
    });
    $('#receipt').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.receipt = '';
        }
    });
    
    
    $('#receiptno').selectivity({
        ajax : {
            url : 'app/remittanceRcpt/getVoucno',
            dataType : 'json',
            minimumInputLength : 3,
            maximumInputLength : 10,
            quietMillis : 250,

            params : function(term, offset) {
                if (!isNaN(Number(term)) || term.length <= 20) {
                    return {
                        receiptno : term,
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

    $('#receiptno').on('selectivity-selected', function(obj) {
        $scope.receipt = obj.id;
    });
    $('#receiptno').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.receipt = '';
        }
    });
    $scope.getCBRcptList = function(limit, offset) {
        var start = new Date().getTime(); 
        
        console.log("form code 1")
        console.log($('#form_code_id').val())
        
        var url = 'app/remittanceRcpt/cbrList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
            console.log("data:::::::::::::::::cbrList:::::::::::");
            console.log(data);
            if (data.success == true) {
                $scope.pushCBReceiptListUtil(data);
                $scope.dataLoopCount++;
                //forloop...time to ms
                for(var i =0;i<data.lCashbankReceiptListBean.length;i++){
                    var dateSplitted = data.lCashbankReceiptListBean[i].cbReceiptDate.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lCashbankReceiptListBean[i].cbReceiptDate1=ms;
                     }
                debugger;
//                $interval(function(){
//                    $('#loading-bar-spinner').hide();
//                 debugger;
//                    var url = 'app/cashbankreceipt/cbrList?limit=' + $scope.limitCount + '&offset=' + ($scope.offsetCount +10) + '&formCode='+$('#form_code_id').val();
//                    $http.get(url).success(function(data) {
//                        console.log("data:::::::::::::::::cbrList:::::::::::");
//                        console.log(data);
//                        if (data.success == true) {
//                            $scope.pushCBReceiptListUtil(data);
//                            $scope.dataLoopCount++;
//                        } else {
//                            if ($scope.dataLoopCount == 0) {
//                                $scope.showEmptyLabel = true;
//                            }
//                            logger.logError("Error Please Try Again");
//                        }
//                        var end = new Date().getTime();
//                        var time = end - start;
//                        console.log('Execution time: ' + time);
//                    }).error(function(data) {
//                        logger.logError("Error Please Try Again");
//                    });
//                }, 3000)
                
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
        debugger;
       
    };
    
    $scope.search = function() {
        var start = new Date().getTime(); 
        var code=$scope.receipt;
        if(code==""){
            var code=$scope.receiptno;
        }
        console.log("form code 1")
        console.log($('#form_code_id').val())
        
        var url = 'app/remittanceRcpt/search?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val()+'&vouchercode='+code;
        $http.get(url).success(function(data) {
            console.log("data:::::::::::::::::cbrList:::::::::::");
            console.log(data);
            if (data.success == true) {
                $scope.rowCollection =data.lCashbankReceiptListBean;
                $scope.dataLoopCount++;
                //forloop...time to ms
            /*    for(var i =0;i<data.lCashbankReceiptListBean.length;i++){
                    var dateSplitted = data.lCashbankReceiptListBean[i].cbReceiptDate.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lCashbankReceiptListBean[i].cbReceiptDate1=ms;
                     }*/
                debugger;
//                $interval(function(){
//                    $('#loading-bar-spinner').hide();
//                 debugger;
//                    var url = 'app/cashbankreceipt/cbrList?limit=' + $scope.limitCount + '&offset=' + ($scope.offsetCount +10) + '&formCode='+$('#form_code_id').val();
//                    $http.get(url).success(function(data) {
//                        console.log("data:::::::::::::::::cbrList:::::::::::");
//                        console.log(data);
//                        if (data.success == true) {
//                            $scope.pushCBReceiptListUtil(data);
//                            $scope.dataLoopCount++;
//                        } else {
//                            if ($scope.dataLoopCount == 0) {
//                                $scope.showEmptyLabel = true;
//                            }
//                            logger.logError("Error Please Try Again");
//                        }
//                        var end = new Date().getTime();
//                        var time = end - start;
//                        console.log('Execution time: ' + time);
//                    }).error(function(data) {
//                        logger.logError("Error Please Try Again");
//                    });
//                }, 3000)
                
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
        debugger;
       
    };
    
    
    
    
    
    $scope.getCBRAll = function(limit, offset) {
        var start = new Date().getTime(); 
        
        console.log("form code 1")
        console.log($('#form_code_id').val())
        $('#loading-bar-spinner').hide();
        var url = 'app/remittanceRcpt/cbrAllList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
            console.log("data:::::::::::::::::cbrList:::::::::::");
            console.log(data);
            if (data.success == true) {
                $scope.rowCollection = data.lCashbankReceiptListAllBean;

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
        debugger;
       
    };
/*    $scope.search = function() {
        var start = new Date().getTime(); 
        
        console.log("form code 1")
        console.log($('#form_code_id').val())
        $('#loading-bar-spinner').hide();
        var url = 'app/remittanceRcpt/search?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
            console.log("data:::::::::::::::::cbrList:::::::::::");
            console.log(data);
            if (data.success == true) {
                $scope.rowCollection = data.lCashbankReceiptListAllBean;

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
        debugger;
       
    };*/
    $scope.pushCBReceiptListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lCashbankReceiptListBean)) {
            $scope.showEmptyLabel = true;
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lCashbankReceiptListBean);
           // $scope.offsetCount = $scope.offsetCount + 10;
          
        }
        
    }; 

    $scope.pushCBReceiptListUtilAlldata = function(data) {
        if (utilsService.isUndefinedOrNull(data.lCashbankReceiptListAllBean)) {
            $scope.showEmptyLabel = true;
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lCashbankReceiptListAllBean);
           // $scope.offsetCount = $scope.offsetCount + 10;
          
        }
        
    }; 
    $scope.getCBRcptListdraft = function(limit, offset) {
        console.log("hello")
        $state.go('app.finance.transaction.remittancercpt-draft');
    };
   

    $scope.getCBRcptList();
    $scope.add = function() {
        $state.go('app.finance.transaction.remittancercpt-add');
     };
     
     $scope.invoiceAllocation = function() {
         $state.go('app.finance.transaction.cashbankreceipt-invoiceAllocation');
      };
      
      $scope.proformaInvoiceAllocation = function() {
          $state.go('app.finance.transaction.cashbankreceipt-proformaInvoiceAllocation');
       };      
      
     $scope.deleteCBRcptRow = function(voucherNo) {
         ngDialog.close();
         ngDialog.open({
             template : 'cbReceiptDeleteModal',
             scope :$scope,
             controller: $controller('cashBankReceiptDeleteCtrl', {
                 $scope: $scope,
                 sVoucherNo: voucherNo
             })
         });      
    };
    
    $scope.editRowBtn= function(voucherNo) {
        $location.path("/transaction/remittancercpt/edit/"+voucherNo);
    };
    
    $scope.viewRowBtn= function(voucherNo) {
        $location.path("/transaction/remittancercpt/view/"+voucherNo);
    };
    
    $scope.copyReceipt =function(voucherNo){
        voucherNo=$("#receiptCode .selectivity-single-select-input").val();
        console.log("receiptCode")
        console.log(receiptCode)
        if(voucherNo =="" || voucherNo ==undefined){
            logger.logError("Please select receipt");
        }else{
            $location.path("/transaction/cashbankreceipt/copy/"+voucherNo);  
        }
        
    }
    
    $scope.print = function(voucherNo){
        console.log("print")
        console.log(voucherNo)
        var url = 'app/remittanceRcpt/print?voucherNo=' + voucherNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
   
     }
    $('#receiptCode').selectivity({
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
                console.log("lcbrBean")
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
                return (
                '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'
                        );
            }
        }
    });
    

    $scope.reverseReceipt = function() {
        //$scope.receipt=$("#voucherNo .selectivity-single-select-input").val();
        if($scope.receipt =="" || $scope.receipt ==undefined){
            logger.logError("Please select receipt");
        }else{         
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/transaction/transactionReverseDialog',
                controller : $controller('cashBankReceiptReverseCtrl', {
                    $scope : $scope,
                    sVoucherNo: $scope.receipt,
                    screenName: 'RemittanceReceipt'
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
        }
          
    };
     
    
    
    $scope.downloadZip = function(salesRpt) {

        console.log("Check 0 ");
        //alert(salesRpt);

        $http.post('app/cashbankreceipt/exportToExcel',salesRpt).success(function(data) {
            if (data) {

                $scope.fileName = data.fileName + '.zip';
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
        /*
         * }else{ if(($scope.salesRpt.toDate =='' || $scope.salesRpt.fromDate ==
         * '') && $scope.salesRpt.companyCode =='') logger.logError("Please
         * select Company and valid date range"); else
         * if($scope.salesRpt.companyCode =='') logger.logError("Please select
         * Company"); else if($scope.salesRpt.toDate =='' &&
         * $scope.salesRpt.fromDate == '') logger.logError("Please select valid
         * date range"); }
         */
        $scope.defaultvesselist = [];
        $scope.defaultvoyageList = [];
        $scope.getVesselList();
        $scope.getDefaultPort();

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
    
    
    
    
    
});
app.controller('remittanceRcptDraftCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$controller) {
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
    var url = 'app/remittanceRcpt/cbrListdraft?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+ $scope.formcode;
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
        if (utilsService.isUndefinedOrNull(data.lCashbankReceiptListBean)) {
            $scope.showEmptyLabel = true;
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lCashbankReceiptListBean);
        }
    };
    
    $scope.editRowBtn= function(voucherNo) {
        $location.path("/transaction/remittancercpt/editTemp/"+voucherNo);
    };
    $scope.backToList = function() {
        $location.path("/transaction/remittancercpt/list");
    };
    $scope.deleteCBRcptRow = function(voucherNo) {
        debugger;
        $http.get('app/remittanceRcpt/delete?cbRcptVoucherNo='+voucherNo).success(function(data) {
            if (data == true) {
                logger.logSuccess("Deleted successfully!");
                $scope.rowCollection = $scope.rowCollection.filter(function(obj) {
                    return obj.voucherNo !== sVoucherNo;
                });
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

app.controller('agencyReceiptListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$controller) {
    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {}; 
    $scope.receiptCode = 0;
    $scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
    if(window.localStorage.getItem('receipt_list')==$scope.currentURL){
         //alert('window ' + $scope.currentURL + ' is already opened');
         //window.focus();
         //window.open($rootScope.currentURL,'_self').close();
         setTimeout(window.close(),5000);
         localStorage.removeItem('receipt');
     }else{
         window.localStorage.setItem('receipt', $scope.currentURL);
         localStorage.removeItem('receipt');
     }
    $scope.getCBRcptList = function(limit, offset) {
        var start = new Date().getTime(); 
        
        var url = 'app/remittanceRcpt/cbrAgencyList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
            console.log("data:::::::::::::::::cbrList:::::::::::");
            console.log(data);
            if (data.success == true) {
                $scope.pushCBReceiptListUtil(data);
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
    $scope.pushCBReceiptListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lCashbankReceiptListBean)) {
            $scope.showEmptyLabel = true;
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lCashbankReceiptListBean);
        }
    };    
    $scope.getCBRcptList();
    $scope.add = function() {
        $state.go('app.finance.transaction.agencyreceipt-add');
     };
     
     $scope.invoiceAllocation = function() {
         $state.go('app.finance.transaction.cashbankreceipt-invoiceAllocation');
      };
      $scope.invoiceAllocationAgent = function() {
          $state.go('app.finance.transaction.agentreceipt-invoiceAllocation');
       };
       $scope.proformainvoiceAllocationAgent = function() {
           $state.go('app.finance.transaction.agentreceipt-proformainvoiceAllocation');
        };
       
     $scope.deleteCBRcptRow = function(voucherNo) {
         ngDialog.close();
         ngDialog.open({
             template : 'cbReceiptDeleteModal',
             scope :$scope,
             controller: $controller('cashBankReceiptDeleteCtrl', {
                 $scope: $scope,
                 sVoucherNo: voucherNo
             })
         });      
    };
    
    $scope.editRowBtn= function(voucherNo) {
        $location.path("/transaction/cashbankreceipt/editTemp/"+voucherNo);
    };
    
    $scope.viewRowBtn= function(voucherNo) {
        $location.path("/transaction/agencyreceipt/view/"+voucherNo);
    };
    
    $scope.copyReceipt =function(){
        if($scope.receiptCode =="" || $scope.receiptCode ==undefined){
            logger.logError("Please select receipt");
        }else{
            $location.path("/transaction/cashbankreceipt/copy/"+$scope.receiptCode);  
        }
        
    }
    
      $scope.cbrcptReverseObj = {voucherNo:''};
        $scope.reverseReceipt =function(){
           if($scope.receiptCode =="" || $scope.receiptCode ==undefined){
               logger.logError("Please select receipt");
           }else{
               debugger;
               $scope.cbrcptReverseObj.voucherNo=$scope.receiptCode;
               $http.post('app/cashbankreceipt/reverseReceipt',$scope.cbrcptReverseObj).success(function(datas) {
                   if(datas.success == true){
                       logger.logSuccess(datas.sErrorMessage);
                   }else{
                       logger.logError(datas.sErrorMessage);
                   }
                   }).error(function(datas) {
               });
           }
       }
       
        $scope.reverseReceipt = function() {
            if($scope.receiptCode =="" || $scope.receiptCode ==undefined){
                logger.logError("Please select receipt");
            }else{         
                ngDialog.open({
                    scope : $scope,
                    template : 'views/finance/transaction/transactionReverseDialog',
                    controller : $controller('cashBankReceiptReverseCtrl', {
                        $scope : $scope,
                        sVoucherNo: $scope.receiptCode,
                        screenName: 'receipt'
                    }),
                    className : 'ngdialog-theme-plain',
                    showClose : false,
                    closeByDocument : false,
                    closeByEscape : false,
                    preCloseCallback : $scope.getList
                });
            }
              
        };
});

app.controller('cashBankReceiptReverseCtrl', function($scope, $http,ngDialog,logger,$location,sVoucherNo,screenName,$timeout) {
    $scope.cbrcptReverseObj = {cbReceiptDate:'', voucherNo:''};
    $scope.screenNames = screenName;
    
        /*$timeout(function() {
            $("#cbRcptReverse_Date").datetimepicker({
                format : 'DD/MM/YYYY',
                pickTime: false
            });
         }, 1000);
        
        $("#cbRcptReverse_Date").on("dp.change", function(e) {
            $scope.cbrcptReverseObj.cbReceiptDate = $('#txtcbRcptReverseDate').val();
        });*/
        
        $timeout(function() {
            $("#txtcbRcptReverseDate").datetimepicker({
                minDate: "01/01/2016",
                format : 'DD/MM/YYYY',
                pickTime: false
            });
         }, 1000);
        
        $("#txtcbRcptReverseDate").on("dp.change", function(e) {
            $scope.cbrcptReverseObj.cbReceiptDate = $('#txtcbRcptReverseDate').val();
        });
    
    $scope.getCurrentDate = function(){
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1;

        var yyyy = today.getFullYear();
        if (dd < 10) { dd = '0' + dd }
        if (mm < 10) { mm = '0' + mm }
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.cbrcptReverseObj.cbReceiptDate = today;
    }
    $scope.getCurrentDate();
    
    $scope.cbrcptReverseObj.voucherNo = sVoucherNo;
   
    $scope.reverseConfirm = function(){
        if($scope.screenNames=="RemittanceReceipt"){
            if($scope.cbrcptReverseObj.cbReceiptDate!=""){
                $http.post('app/remittanceRcpt/reverseReceipt',$scope.cbrcptReverseObj).success(function(datas) {
                    if(datas.success == true && datas.sErrorMessage.includes('Receipt reversed sucessfully')){
                        logger.logSuccess(datas.sErrorMessage);
                        ngDialog.close();
                    }
                    else if(datas.sErrorMessage.startsWith('System will not allow to post future year of entry')){
                        logger.logError(datas.sErrorMessage);
                        //ngDialog.close();
                }
                else if(datas.sErrorMessage.startsWith('Account Closed')){
                        logger.logError(datas.sErrorMessage);
                        //ngDialog.close();
                }
                    else{
                        logger.logError(datas.sErrorMessage);
                    }
                    }).error(function(datas) {
                });
            }else{
                logger.logError("Please Select Receipt Date!");
            }
        }
    }
    $scope.closeLPOReverseDialog = function() {
        ngDialog.close();
     };
});


app.controller('cashBankReceiptDeleteCtrl', function($scope, $http,ngDialog,logger,$location,sVoucherNo) {
    console.log(sVoucherNo);
    $scope.DeleteConfirm = function(){
        $http.get('app/cashbankreceipt/delete?cbRcptVoucherNo='+sVoucherNo).success(function(data) {
            if (data == true) {
                logger.logSuccess("Deleted successfully!");
                $scope.rowCollection = $scope.rowCollection.filter(function(obj) {
                    return obj.voucherNo !== sVoucherNo;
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
    
    $scope.closeCBRcptDialog = function() {
        ngDialog.close();
     };
});
