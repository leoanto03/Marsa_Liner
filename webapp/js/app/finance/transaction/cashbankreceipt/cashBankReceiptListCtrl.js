'use strict';
app.controller('cashBankReceiptListCtrl', function($scope, $rootScope, $http, $location,
        logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$controller,$timeout,$interval,$injector) {

	   // Cash/Bank module awareness. From ui-router state data; empty => the combined
	   // Cash Bank Receipt module, so behaviour is unchanged there.
	   var cbrPmtType = ($state.current.data && $state.current.data.paymentType) ? $state.current.data.paymentType : '';
	   var cbrTok     = cbrPmtType === 'C' ? 'cashreceipt' : (cbrPmtType === 'B' ? 'bankreceipt' : 'cashbankreceipt');
	   $scope.cbrTok  = cbrTok;   // exposed for module-aware links in the list template
	   // Account-name column header: "Cash A/C Name" / "Bank A/C Name" per module (combined keeps generic).
	   $scope.cbrAcctLabel = cbrPmtType === 'C' ? 'Cash A/C Name' : (cbrPmtType === 'B' ? 'Bank A/C Name' : 'Bank/Cash');

	   $('#cbr_fromDate').datetimepicker({
	        format : 'DD/MM/YYYY',
	        pickTime: false
	    });
	    
	    $('#cbr_toDate').datetimepicker({
	        format : 'DD/MM/YYYY',
	        pickTime: false
	    });
	    
	    $scope.cbrcptObj = { fromDate: '', toDate: '' };
	    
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
    $scope.receiptCode = ''
    $scope.receipt = '';
    $scope.receiptCodeno='';
    
    

    $scope.getCBRcptList = function(limit, offset) {
        var start = new Date().getTime(); 
        
        console.log("form code 1")
        console.log($('#form_code_id').val())
        
        var url = 'app/cashbankreceipt/cbrList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val() + '&paymentType=' + cbrPmtType;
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
    $scope.getCBRAll = function(limit, offset) {
        var start = new Date().getTime(); 
        
        console.log("form code 1")
        console.log($('#form_code_id').val())
        $('#loading-bar-spinner').hide();
        var url = 'app/cashbankreceipt/cbrAllList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val() + '&paymentType=' + cbrPmtType;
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
    $scope.pushCBReceiptListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lCashbankReceiptListBean)) {
            $scope.showEmptyLabel = true;
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lCashbankReceiptListBean);
           // $scope.offsetCount = $scope.offsetCount + 10;
          
        }
        
    }; 
    
    
    $scope.getCBRSearch = function() {
        var start = new Date().getTime(); 
        var code=$scope.receiptCode;
        if(code==""){
            var code=$scope.receiptCodeno;
        }
        console.log("form code 1")
        console.log($('#form_code_id').val())
        //$('#loading-bar-spinner').hide();
        var url = 'app/cashbankreceipt/cbrsearchList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val()+'&receiptCode='+code + '&paymentType=' + cbrPmtType;
        $http.get(url).success(function(data) {
          /*  console.log("data:::::::::::::::::cbrList:::::::::::");
            console.log(data);*/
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
        
       
    };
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
        $state.go('app.finance.transaction.'+cbrTok+'-draft');
    };


    $scope.getCBRcptList();
    $scope.add = function() {
        $state.go('app.finance.transaction.'+cbrTok+'-add');
     };

     $scope.invoiceAllocation = function() {
         $state.go('app.finance.transaction.'+cbrTok+'-invoiceAllocation');
      };

      $scope.proformaInvoiceAllocation = function() {
          $state.go('app.finance.transaction.'+cbrTok+'-proformaInvoiceAllocation');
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
        $location.path("/transaction/"+cbrTok+"/edit/"+voucherNo);
    };

    $scope.viewRowBtn= function(voucherNo) {
        $location.path("/transaction/"+cbrTok+"/view/"+voucherNo);
    };
    
    $scope.copyReceipt =function(voucherNo){
        voucherNo=$("#receiptCode .selectivity-single-select-input").val();
        console.log("receiptCode")
        console.log(receiptCode)
        if(voucherNo =="" || voucherNo ==undefined){
            logger.logError("Please select receipt");
        }else{
            $location.path("/transaction/"+cbrTok+"/copy/"+voucherNo);
        }

    }
    
    $scope.print = function(voucherNo){
        console.log("print")
        console.log(voucherNo)
        var url = 'app/cashbankreceipt/print?voucherNo=' + voucherNo;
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
                    paymentType : cbrPmtType,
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
    
    $('#receiptCode').on('selectivity-selected', function(obj) {
        $scope.receiptCode = obj.id;
    });
    $('#receiptCode').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.receiptCode = '';
        }
    });
    
    
    
    $('#receiptCodeno').selectivity({
        ajax : {
            url : 'app/cashbankreceipt/getVoucher',
            dataType : 'json',
            minimumInputLength : 5,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    receiptCodeno : term,
                    paymentType : cbrPmtType,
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
    
    $('#receiptCodeno').on('selectivity-selected', function(obj) {
        $scope.receiptCodeno = obj.id;
    });
    $('#receiptCodeno').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.receiptCodeno = '';
        }
    });
    

    $scope.reverseReceipt = function() {
        $scope.receipt=$("#receiptCode .selectivity-single-select-input").val();
        if($scope.receipt =="" || $scope.receipt ==undefined){
            logger.logError("Please select receipt");
        }else{         
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/transaction/transactionReverseDialog',
                controller : $controller('cashBankReceiptReverseCtrl', {
                    $scope : $scope,
                    sVoucherNo: $scope.receipt,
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
    
    
    $scope.downloadZip = function(salesRpt) {

        console.log("Check 0 ");
        //alert(salesRpt);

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
    
    
    $scope.cbrReportExcel = function(){
    	
    	 $scope.cbrcptObj.fromDate = $('#fromDate').val();
    	    $scope.cbrcptObj.toDate = $('#toDate').val();
    	
    	    if (!$scope.cbrcptObj.fromDate && !$scope.cbrcptObj.toDate) {
    	        logger.logError("Please select From Date and To Date");
    	        return;
    	    } else if (!$scope.cbrcptObj.fromDate) {
    	        logger.logError("Please select From Date");
    	        return;
    	    } else if (!$scope.cbrcptObj.toDate) {
    	        logger.logError("Please select To Date");
    	        return;
    	    }

            $http.post('app/cashbankreceipt/exportExcelCBRAgeWise', {
                fromDate: $scope.cbrcptObj.fromDate,
                toDate: $scope.cbrcptObj.toDate,
                paymentType: cbrPmtType
            }).success(function(data) {
                if(data){
                    debugger;
                    $("#CBRReport").bind('click', function() {
                    });
                    $('#CBRReport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logError("Failed to export");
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
    
    
});
app.controller('cashBankReceiptListDraftCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$controller) {
    // Cash/Bank module awareness (from ui-router state data; empty => combined).
    var cbrPmtType = ($state.current.data && $state.current.data.paymentType) ? $state.current.data.paymentType : '';
    var cbrTok     = cbrPmtType === 'C' ? 'cashreceipt' : (cbrPmtType === 'B' ? 'bankreceipt' : 'cashbankreceipt');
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
    var url = 'app/cashbankreceipt/cbrListdraft?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+ $scope.formcode + '&paymentType=' + cbrPmtType;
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
        $location.path("/transaction/"+cbrTok+"/editTemp/"+voucherNo);
    };
    $scope.backToList = function() {
        $location.path("/transaction/"+cbrTok+"/list");
    };
    $scope.deleteCBRcptRow = function(voucherNo) {
        debugger;
        $http.get('app/cashbankreceipt/delete?cbRcptVoucherNo='+voucherNo).success(function(data) {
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
    $scope.invoiceNo = '';
    $scope.agencyreceipt = {
                invoiceNo:''
        }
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
        
        var url = 'app/cashbankreceipt/cbrAgencyList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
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
    
    $('#receiptCode').selectivity({
        ajax : {
            url : 'app/cashbankreceipt/getAgencyno',
            dataType : 'json',
            minimumInputLength : 3,
            maximumInputLength : 10,
            quietMillis : 250,

            params : function(term, offset) {
                if (!isNaN(Number(term)) || term.length <= 20) {
                    return {
                        receiptCode : term,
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
                    results : data.lBea,
                    more :  (offset + data.lBea.length > data.total_count)
                   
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

    $('#receiptCode').on('selectivity-selected', function(obj) {
        $scope.receiptCode = obj.id;
    });
    $('#receiptCode').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.receiptCode = '';
        }
    });
    
    
    
    $('#receiptCodeno').selectivity({
        ajax : {
            url : 'app/cashbankreceipt/getAgency',
            dataType : 'json',
            minimumInputLength : 3,
            maximumInputLength : 10,
            quietMillis : 250,

            params : function(term, offset) {
                if (!isNaN(Number(term)) || term.length <= 20) {
                    return {
                        receiptCodeno : term,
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
                    results : data.lBea,
                    more :  (offset + data.lBea.length > data.total_count)
                   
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

    $('#receiptCodeno').on('selectivity-selected', function(obj) {
        $scope.receiptCodeno = obj.id;
    });
    $('#receiptCodeno').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.receiptCodeno = '';
        }
    });
    
    $scope.search = function() {
        var start = new Date().getTime(); 
        var code =$scope.receiptCode;
        if(code==""){
            var code=$scope.receiptCodeno;
        }
        var url = 'app/cashbankreceipt/searchAgencyList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val()+'&receiptCode='+code;
        $http.get(url).success(function(data) {
            console.log("data:::::::::::::::::cbrList:::::::::::");
            console.log(data);
            if (data.success == true) {
                $scope.rowCollection = data.lCashbankReceiptListBean;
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
    
    
    $scope.View = function() {
        var start = new Date().getTime(); 
        
        var url = 'app/cashbankreceipt/ViewallAgencyList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
            console.log("data:::::::::::::::::cbrList:::::::::::");
            console.log(data);
            if (data.success == true) {
                $scope.pushCBReceiptListUtil(data);
                $scope.rowCollection = data.lCashbankReceiptListBean;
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
        
        $scope.reverseReceiptar = function() {
            if($scope.receiptCode =="" || $scope.receiptCode ==undefined){
                logger.logError("Please select receipt");
            }else{         
                ngDialog.open({
                    scope : $scope,
                    template : 'views/finance/transaction/transactionReverseDialog',
                    controller : $controller('cashBankReceiptReversearCtrl', {
                        $scope : $scope,
                        sVoucherNo: $scope.receiptCode,
                        screenName: 'arreceipt'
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




app.controller('overduefreightListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$controller) {
    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {}; 
    $scope.receiptCode = 0;
    $scope.invoiceNo = '';
    $scope.agencyreceipt = {
                invoiceNo:''
        }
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
        
        var url = 'app/cashbankreceipt/overdueList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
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
    
    $('#receiptCode').selectivity({
        ajax : {
            url : 'app/cashbankreceipt/getODFNo',
            dataType : 'json',
            minimumInputLength : 3,
            maximumInputLength : 10,
            quietMillis : 250,

            params : function(term, offset) {
                if (!isNaN(Number(term)) || term.length <= 20) {
                    return {
                        receiptCode : term,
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
                    results : data.lBea,
                    more :  (offset + data.lBea.length > data.total_count)
                   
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

    $('#receiptCode').on('selectivity-selected', function(obj) {
        $scope.receiptCode = obj.id;
    });
    $('#receiptCode').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.receiptCode = '';
        }
    });
    
    
    
    $('#receiptCodeno').selectivity({
        ajax : {
            url : 'app/cashbankreceipt/getODF',
            dataType : 'json',
            minimumInputLength : 3,
            maximumInputLength : 10,
            quietMillis : 250,

            params : function(term, offset) {
                if (!isNaN(Number(term)) || term.length <= 20) {
                    return {
                        receiptCodeno : term,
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
                    results : data.lBea,
                    more :  (offset + data.lBea.length > data.total_count)
                   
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

    $('#receiptCodeno').on('selectivity-selected', function(obj) {
        $scope.receiptCodeno = obj.id;
    });
    $('#receiptCodeno').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.receiptCodeno = '';
        }
    });
    
    $scope.search = function() {
        var start = new Date().getTime(); 
        var code =$scope.receiptCode;
        if(code==""){
            var code=$scope.receiptCodeno;
        }
        var url = 'app/cashbankreceipt/searchODFList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val()+'&receiptCode='+code;
        $http.get(url).success(function(data) {
            console.log("data:::::::::::::::::cbrList:::::::::::");
            console.log(data);
            if (data.success == true) {
                $scope.rowCollection = data.lCashbankReceiptListBean;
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
    
    
    $scope.View = function() {
        var start = new Date().getTime(); 
        
        var url = 'app/cashbankreceipt/ViewallAgencyList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
            console.log("data:::::::::::::::::cbrList:::::::::::");
            console.log(data);
            if (data.success == true) {
                $scope.pushCBReceiptListUtil(data);
                $scope.rowCollection = data.lCashbankReceiptListBean;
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
   
    $scope.add = function() {
        $state.go('app.finance.transaction.overduefreight-add');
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
       
    /* $scope.deleteCBRcptRow = function(voucherNo) {
         ngDialog.close();
         ngDialog.open({
             template : 'cbReceiptDeleteModal',
             scope :$scope,
             controller: $controller('cashBankReceiptDeleteCtrl', {
                 $scope: $scope,
                 sVoucherNo: voucherNo
             })
         });      
    };*/
    
    $scope.editRowBtn= function(voucherNo) {
        $location.path("/transaction/cashbankreceipt/editTemp/"+voucherNo);
    };
    
    $scope.viewRowBtn= function(voucherNo) {
        $location.path("/transaction/overduefreight/view/"+voucherNo);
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
               $http.post('app/cashbankreceipt/reverseODF',$scope.cbrcptReverseObj).success(function(datas) {
                   if(datas.success == true&&!datas.sErrorMessage.startsWith('Overdue date is')){
                       logger.logSuccess(datas.sErrorMessage);
                   }
                   else if(datas.sErrorMessage.startsWith('Overdue date is')){
                       logger.logError(datas.sErrorMessage);
                       ngDialog.close();
               }
                   else{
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
                    controller : $controller('cashODFReverseCtrl', {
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

app.controller('cashBankReceiptReverseCtrl', function($scope, $http,ngDialog,logger,$location,sVoucherNo,screenName,$timeout,$filter,$rootScope) {
    $scope.cbrcptReverseObj = {cbReceiptDate:'', voucherNo:'',narration:'',files : [],addblock : false};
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
    
  /*  $scope.$watch('cbrcptReverseObj.cbReceiptDate', function(value, oldValue) {
        if (value != '' && value != undefined) {
            var res = value.split("/");
            $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                if(datas){
                    logger.logError("Account closed for year "+ res[2]);
                    $scope.cbrcptReverseObj.cbReceiptDate = '';
                }
            })
        }
    });   */
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
        
        $timeout(function() {
            $scope.cbrcptReverseObj.addblock=false;
            }, 100);
        
    }
    $scope.files = [];
    $scope.adduploadfiles = function() {
        $scope.cbrcptReverseObj.addblock=true;
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            if($scope.cbrcptReverseObj.files==null){
                $scope.cbrcptReverseObj.files = [];
            }
            obj = $filter('filter')($scope.cbrcptReverseObj.files, {
                filename : $scope.excelfile.name
            }, true);
        }
        
        var file= $scope.excelfile.name.split('.').pop();
        var ext='msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,eml,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG,EML';
        if(!ext.includes(file)){
            logger.logError("Please upload correct file extension name is irrelevant.File name -"+'\n'+ '\'' +$scope.excelfile.name + '\'');
            $scope.cbrcptReverseObj.files = [];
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
                            $scope.cbrcptReverseObj.files.push({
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

        angular.forEach($scope.cbrcptReverseObj.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        
        $timeout(function() {
            $scope.cbrcptReverseObj.addblock=false;
            }, 100);
        
        $scope.files = $scope.tempfiles;
        $scope.cbrcptReverseObj.files = $scope.tempfilename;

    }
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
   
    $scope.reverseConfirm = function(){
        if($scope.screenNames=="receipt"){
            if($scope.cbrcptReverseObj.cbReceiptDate!=""){
                $http.post('app/cashbankreceipt/reverseReceipt',$scope.cbrcptReverseObj).success(function(datas) {
                    if(datas.success == true && datas.sErrorMessage.includes('Receipt reversed sucessfully')){
                        
                        if ($scope.files.length > 0) {

                            angular.forEach($scope.files, function(files, index) {
                                var frmData = new FormData();
                                frmData.append("file", files);
                                frmData.append("quotation", datas.sReceiptCode);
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

                        }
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



app.controller('cashBankReceiptReversearCtrl', function($scope, $http,ngDialog,logger,$location,sVoucherNo,screenName,$timeout) {
    $scope.cbrcptReverseObj = {cbReceiptDatear:'', voucherNo:'',cbReceiptDate:''};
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
            $scope.cbrcptReverseObj.cbReceiptDatear = $('#txtcbRcptReverseDate').val();
        });
    
    $scope.getCurrentDate = function(){
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1;

        var yyyy = today.getFullYear();
        if (dd < 10) { dd = '0' + dd }
        if (mm < 10) { mm = '0' + mm }
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.cbrcptReverseObj.cbReceiptDatear = today;
    }
    $scope.getCurrentDate();
    
    $scope.cbrcptReverseObj.voucherNo = sVoucherNo;
    
  /*  $scope.$watch('cbrcptReverseObj.cbReceiptDate', function(value, oldValue) {
        if (value != '' && value != undefined) {
            var res = value.split("/");
            $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                if(datas){
                    logger.logError("Account closed for year "+ res[2]);
                    $scope.cbrcptReverseObj.cbReceiptDate = '';
                }
            })
        }
    });   */
    
   

    
    $scope.$watch('cbrcptReverseObj.cbReceiptDatear', function(value, oldValue) {
        if (value != '' && value != undefined) {
            var res = value.split("/");
            
            let today = new Date();
            let fiveDaysAgo = new Date(today);
            fiveDaysAgo.setDate(today.getDate() - 4);

            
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
            
              var date1 = stringToDate($scope.cbrcptReverseObj.cbReceiptDatear, "dd/MM/yyyy", "/");
              var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");
              
              
            
       if(date1<date2){
           logger.logError("System will not allow backdated entry.");
           $scope.cbrcptReverseObj.cbReceiptDatear='';
       }

        $scope.cbrcptReverseObj.cbReceiptDate=$scope.cbrcptReverseObj.cbReceiptDatear; 
          
            }
    });
   
    $scope.reverseConfirm = function(){
        if($scope.screenNames=="arreceipt"){
            if($scope.cbrcptReverseObj.cbReceiptDate!=""){
                $http.post('app/cashbankreceipt/reverseReceipt',$scope.cbrcptReverseObj).success(function(datas) {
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


app.controller('cashODFReverseCtrl', function($scope, $http,ngDialog,logger,$location,sVoucherNo,screenName,$timeout) {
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
    
    $scope.$watch('cbrcptReverseObj.cbReceiptDate', function(value, oldValue) {
        if (value != '' && value != undefined) {
            var res = value.split("/");
            $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                if(datas){
                    logger.logError("Account closed for year "+ res[2]);
                    $scope.cbrcptReverseObj.cbReceiptDate = '';
                }
            })
        }
    });   
   
    $scope.reverseConfirm = function(){
        if($scope.screenNames=="receipt"){
            if($scope.cbrcptReverseObj.cbReceiptDate!=""){
                $http.post('app/cashbankreceipt/reverseODF',$scope.cbrcptReverseObj).success(function(datas) {
                    if(datas.success == true&&!datas.sErrorMessage.startsWith('System will not allow to post future year of entry')){
                        logger.logSuccess(datas.sErrorMessage);
                        ngDialog.close();
                    }
                    else if(datas.sErrorMessage.startsWith('System will not allow to post future year of entry')){
                        logger.logError(datas.sErrorMessage);
                    ngDialog.close();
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
