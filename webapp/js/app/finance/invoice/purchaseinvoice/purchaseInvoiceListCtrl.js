'use strict';
app.controller('purchaseInvoiceListCtrl', function($scope, $rootScope, $http, $location, logger, $log,$filter, ngDialog, $modal, utilsService, sharedProperties, $state, $window, $controller,$timeout,$injector,toaster) {

    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.initial = {};
    $scope.isAdd = true;
    $scope.hideDownloadIcon = true;

    $scope.fromToPurInvList = [];
    $scope.bulkPurInvoice = {
        fromPurInvoiceNo : '',
        toPurInvoiceNo : '',
        fromDate : '',
        toDate : '',
        puchaseInvoiceNo :''

    }

    $scope.purchaseInvoiceData = {
        puchaseInvoiceNo : '',
        puchaseInvoiceDate : '',
        supplier : '',
        partyInvoiceNo : '',
        partyInvoiceDate : '',
        purchaseDraftNo : '',
        draftMode : '',
        purchaseNo : '',
        dueDate : '',
        currency : '',
        exgRate : '',
        amountLocal : '',
        amountUSD : '',
        company : '',
        description : '',
        type : '',
        purInvDetail : [],
        detailArr : [],
        edit : false,
        fromDate : '',
        toDate : ''
    };
    $scope.currentURL = $location.protocol() + '://' + $location.host() + ':' + $location.port() + "/#" + $location.path();


    $http.post('app/dashboard/getUserObj').success(function(datas) { 
        $scope.userDetails=datas;
    }).error(function(datas) {
    });
    
    if (window.localStorage.getItem('purchaseIv_list') == $scope.currentURL) {
        alert('window ' + $scope.currentURL + ' is already opened');
        // window.focus();
        // window.open($rootScope.currentURL,'_self').close();

        // window.close();
        // localStorage.removeItem('purchaseIv');
    } else {
        window.localStorage.setItem('purchaseIv', $scope.currentURL);
        window.localStorage.removeItem('purchaseIv');
        // window.localStorage.removeItem('purchaseIv');
    }


    $scope.verified = function(objPuInvHdrLstBean) {
        $http.post('app/purchaseinvoice/toVerify', objPuInvHdrLstBean).success(function(result) {
            if (result) {
                objPuInvHdrLstBean.verified = true;
                logger.logSuccess("Purchase Invoice verified successfully");
                // $scope.search();
            }
        });
    }

    $scope.binu = false;
    $scope.search = function() {
        $scope.rowCollection = [];
        $scope.purchaseInvoiceData.puchaseInvoiceNo =$scope.bulkPurInvoice.puchaseInvoiceNo;
        $scope.purchaseInvoiceData.fromDate = $scope.bulkPurInvoice.fromDate;
        $scope.purchaseInvoiceData.toDate = $scope.bulkPurInvoice.toDate;
        if (($scope.purchaseInvoiceData.fromDate == "" || $scope.purchaseInvoiceData.fromDate == undefined) && ($scope.purchaseInvoiceData.toDate == "" || $scope.purchaseInvoiceData.toDate == undefined) && ($scope.purchaseInvoiceData.puchaseInvoiceNo ==''|| $scope.purchaseInvoiceData.puchaseInvoiceNo == undefined)) {
            $scope.getPurchaseInvoiceList();
        } else {
            $http.post('app/purchaseinvoice/getListByDate', $scope.purchaseInvoiceData).success(function(data) {
                if (data.success) {
                    console.log("from date")
                    console.log(data)
                    $scope.rowCollection = $scope.rowCollection.concat(data.objPuInvHdrLstBean);
                    if ($scope.rowCollection[0].loginId == 'E108')
                        $scope.binu = true;
                }
            })
        }
    }

    $scope.exportExcel = function() {
        var fromDate = $scope.bulkPurInvoice.fromDate || '';
        var toDate = $scope.bulkPurInvoice.toDate || '';
        if (!fromDate || !toDate) {
            alert('Please select both From Date and To Date to export.');
            return;
        }
        $window.open('app/purchaseinvoice/exportExcel?fromDate=' + encodeURIComponent(fromDate) + '&toDate=' + encodeURIComponent(toDate));
    };

    console.log("form code")
    console.log($('#form_code_id').val())
    $scope.getPurchaseInvoiceList = function() {
        $scope.rowCollection = [];
        $('#loading-bar-spinner').show();
        $http.get('app/purchaseinvoice/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + $('#form_code_id').val()).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.objPuInvHdrLstBean)) {
                console.log("&&&&&&&&&&&&&&&&&&&&")
                console.log(data.objPuInvHdrLstBean)
                $scope.rowCollection = $scope.rowCollection.concat(data.objPuInvHdrLstBean);
                if ($scope.rowCollection[0].loginId == 'E108')
                    $scope.binu = true;
                $('#loading-bar-spinner').hide();
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getPurchaseInvoiceList();

    $scope.getPINListAll = function() {
        var start = new Date().getTime();
        debugger;
        console.log("form code 1")
        console.log($('#form_code_id').val())
        $('#loading-bar-spinner').show();
        $http.get('app/purchaseinvoice/getPINListAll?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + $('#form_code_id').val()).success(function(data) {

            if (data.success == true && !utilsService.isUndefinedOrNull(data.objPuInvHdrLstBeanAll)) {
                debugger;
                console.log("data:::::::::::::::::PINListAll:::::::::::");
                $('#loading-bar-spinner').show();
                console.log(data.objPuInvHdrLstBean)
                $scope.rowCollection = data.objPuInvHdrLstBeanAll;

                if ($scope.rowCollection[0].loginId == 'E108')
                    $scope.binu = true;
                $('#loading-bar-spinner').hide();
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };

    $('#puchaseInvoiceNo').selectivity({
        ajax : {
            url : 'app/purchaseinvoice/getVoucherCode',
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
                return ('<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>');
            }
        }
    });
    
    $('#puchaseInvoiceNo').on('selectivity-selected', function(obj) {
        $scope.bulkPurInvoice.puchaseInvoiceNo = obj.id;
    });
    $('#puchaseInvoiceNo').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.jvcode = '';
        }
    });
    $scope.getPurInvoiceDropdownList = function() {
        $http.get('app/purchaseinvoice/getPINListAll?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + $('#form_code_id').val()).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.objPuInvHdrLstBean)) {
                var arr = [];
                angular.forEach(data.objPuInvHdrLstBean, function(row, index) {
                    var obj = new Object();
                    obj.id = row.puchaseInvoiceNo;
                    obj.text = row.puchaseInvoiceNo;

                    arr.push(obj);
                });
                $scope.fromToPurInvList = arr;
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.getPurInvoiceDropdownList();

    $('#jvCode1').selectivity({
        ajax : {
            url : 'app/purchaseinvoice/getVoucherCode',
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
    $('#jvCode2').selectivity({
        ajax : {
            url : 'app/purchaseinvoice/getVoucherCode',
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

    $scope.bulkPrint = function(fromPurInvoiceNo, toPurInvoiceNo) {
        // bulkPurInvoice.fromPurInvoiceNo,bulkPurInvoice.toPurInvoiceNo
        var fromPurInvoiceNo = $("#jvCode1 .selectivity-single-select-input").val();
        var toPurInvoiceNo = $("#jvCode2 .selectivity-single-select-input").val();
        var url = 'app/purchaseinvoice/bulkPrint?fromPurInvoiceNo=' + fromPurInvoiceNo + "&toPurInvoiceNo=" + toPurInvoiceNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    }

    // ** ********Add,Edit and Delete******** *//*
    $scope.add = function() {
        $scope.isAdd = true;
        $location.path("/invoice/purchaseinvoice/PurchaseInvoiceAdd");

    };

    $scope.fileUpload = function() {
        ngDialog.open({
            template : 'fileModal',
            scope : $scope
        });

    }

    $scope.viewDraft = function(limit, offset) {
        $state.go('app.finance.invoice.purchaseinvoice-draft');
    };
    $rootScope.uploadPIFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }

    $rootScope.uploadPIStatement = function() {
        ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        console.log(fName);
        for (var i = 0; i < fName.length; i++) {
            if (fName[i] == "xls" || fName[i] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);  
                $.ajax({
                    type : "POST",
                    url : "app/purchaseinvoice/bulkUpload",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log(result);
                        if (result.success) {
                            logger.logSuccess("Purchase Invoices generated sucessfully");
                            $state.reload();
                        } else {
                            logger.logError(result.message);
                            $state.reload();
                        }
                    }

                });
            }

        }
    }

    $scope.fileDownload = function() {
        var url = "assets/excelDocument/PURCHASE_INV_BULK.xlsx"
        $window.location.href = url;

    }

    $scope.deletePIN = function(disbursementNo, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/purchaseinvoice/deletePIN';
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

    // remove to the real data holder
    $scope.deleteRow = function(puchaseInvoiceNo, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/purchaseinvoice/delete';
            $http({
                method : 'post',
                url : myURL,
                data : puchaseInvoiceNo,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Purchase Invoice deleted successfully");
                } else {
                    logger.logError("Error in deleting Purchase Invoice master!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Purchase Invoice Master!");
            });
            console.log('Modal promise resolved. Value: ');
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    // Redirecting Page For View Functionality
    $scope.view = function(purchaseInvoiceNo, index) {
        debugger;
        $scope.isAdd = false;
        $location.path("/invoice/purchaseinvoice/PurchaseInvoiceView/" + purchaseInvoiceNo);
    };


    $scope.reversePIN = function(puchaseInvoiceNo) {
        $scope.pin = $("#puchaseInvoiceNo .selectivity-single-select-input").val();

        if ($scope.pin == "" || $scope.pin == undefined) {
            logger.logError("Please select invoice");
        } else {
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/transaction/transactionReverseDialog',
                controller : $controller('purchaseInvoiceReverseCtrl', {
                    $scope : $scope,
                    invoiceNo : $scope.pin,
                    screenName : 'purchaseinvoice'
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
        }
    };
    
    $scope.reversePIN = function(puchaseInvoiceNo) {
        $scope.pin=$("#puchaseInvoiceNo .selectivity-single-select-input").val();

        if($scope.pin =="" ||$scope.pin ==undefined){
            logger.logError("Please select invoice");
        }else{         
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/transaction/transactionReverseDialog',
                controller : $controller('purchaseInvoiceReverseCtrl', {
                    $scope : $scope,
                    invoiceNo: $scope.pin,
                    screenName:'purchaseinvoice'
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
        }
    };

    $scope.copyInvoice = function(puchaseInvoiceNo) {
        puchaseInvoiceNo = $("#puchaseInvoiceNo .selectivity-single-select-input").val();
        console.log("puchaseInvoiceNo")
        console.log(puchaseInvoiceNo)
        
        if (puchaseInvoiceNo == "" || puchaseInvoiceNo == undefined) {
            logger.logError("Please select invoice");
        } else {
            $location.path("/invoice/purchaseinvoice/PurchaseInvoiceCopy/" + puchaseInvoiceNo);
        }

    }

    $scope.getPendingApprovalList = function(formCodeId) {
        $location.url('/invoice/purchaseinvoice/PurchaseInvoicePendingList?formCode=' + formCodeId);
       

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
    
    // ADDED BY SUNDAR FOR CLAIM FILE DOWNLOADS
    
    $scope.downloadZip1 = function(agentCorrectionId) {
        console.log("Check 0 ");
        $http.post('app/cashbankreceipt/exportToExcelForClaim',agentCorrectionId).success(function(data) {
            if (data) {

                $scope.fileName = data.fileName + '.zip';
                $scope.fileName1 = "filePath/"+data.fileName + '.zip';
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
    
    $scope.recurringPIN = function(PinNum) {
 	    PinNum = $("#puchaseInvoiceNo .selectivity-single-select-input").val();

 	    console.log("PIN Number");
 	    console.log(PinNum);

 	    if (PinNum === "" || PinNum === undefined) {
 	        logger.logError("Please select PIN No.");
 	    } else {
 	        $rootScope.puchaseInvoiceNo = PinNum;

 	        ngDialog.open({
 	            scope: $scope,
 	            template: 'views/finance/transaction/purchaseInvoiceRecurrPopUp',
 	            controller: $controller('recurringPINCntrl', {
 	                $scope: $scope,
 	                $http: $http,
 	                ngDialog: ngDialog,
 	                logger: logger,
 	                $injector: $injector,
 	                sharedProperties: sharedProperties,
 	                toaster: toaster,
 	                $rootScope: $rootScope
 	            }),
 	            className: 'ngdialog-theme-plain',
 	            showClose: false,
 	            closeByDocument: false,
 	            closeByEscape: false,
 	            preCloseCallback: $scope.getList
 	        });
 	    }
 	};
});
// draft
app.controller('purchaseInvoiceListDraftCtrl', function($scope,$filter, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $window, $controller) {

    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {};
    $scope.isAdd = true;
    $scope.hideDownloadIcon = true;

    $scope.fromToPurInvList = [];
    $scope.bulkPurInvoice = {
        fromPurInvoiceNo : '',
        toPurInvoiceNo : ''
    }

    $scope.purchaseInvoiceData = {
        puchaseInvoiceNo : '',
        puchaseInvoiceDate : '',
        supplier : '',
        partyInvoiceNo : '',
        partyInvoiceDate : '',
        purchaseNo : '',
        dueDate : '',
        currency : '',
        exgRate : '',
        amountLocal : '',
        amountUSD : '',
        company : '',
        description : '',
        type : '',
        purInvDetail : [],
        detailArr : [],
        edit : false
    };

    $scope.getPurchaseInvoiceList = function() {
        console.log("call list")
        $http.get('app/purchaseinvoice/Draftlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + 'F0186').success(function(data) {
            console.log("data")
            console.log(data)
            if (data.success == true && !utilsService.isUndefinedOrNull(data.objPuInvHdrLstBean)) {

                console.log("hello")
                console.log(data.objPuInvHdrLstBean)
                $scope.rowCollection = $scope.rowCollection.concat(data.objPuInvHdrLstBean);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getPurchaseInvoiceList();

    $scope.getPurInvoiceDropdownList = function() {
        $http.get('app/purchaseinvoice/Draftlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + 'F0186').success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.objPuInvHdrLstBean)) {
                var arr = [];
                angular.forEach(data.objPuInvHdrLstBean, function(row, index) {
                    var obj = new Object();
                    obj.id = row.puchaseInvoiceNo;
                    obj.text = row.puchaseInvoiceNo;

                    arr.push(obj);
                });
                $scope.fromToPurInvList = arr;
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.getPurInvoiceDropdownList();

    // Redirecting Page For Edit Functionality
    $scope.editRow = function(purchaseInvoiceNo, index) {
        // alert(5)
        debugger;
        $scope.isAdd = false;
        $location.path("/invoice/purchaseinvoice/PurchaseInvoiceEditTemp/" + purchaseInvoiceNo);
    };
   
    // remove to the real data holder
    $scope.deleteRow = function(purchaseInvoiceNo, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/purchaseinvoice/delete';
            $http({
                method : 'post',
                url : myURL,
                data : purchaseInvoiceNo,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Purchase Invoice deleted successfully");
                } else {
                    logger.logError("Error in deleting Purchase Invoice master!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Purchase Invoice Master!");
            });
            console.log('Modal promise resolved. Value: ');
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    // Redirecting Page For View Functionality
    $scope.view = function(purchaseInvoiceNo, index) {
        $scope.isAdd = false;
        $location.path("/invoice/purchaseinvoice/PurchaseInvoiceView/" + purchaseInvoiceNo);
    };

});

app.controller('purchaseInvoicePending1ListCtrl', function($scope,$filter, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $window, $controller,$timeout) 
		{

    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {};
    $scope.isAdd = true;
    $scope.hideDownloadIcon = true;

    $scope.fromToPurInvList = [];
    $scope.bulkPurInvoice = {
        fromPurInvoiceNo : '',
        toPurInvoiceNo : ''
    }

    $scope.purchaseInvoiceData = {
        puchaseInvoiceNo : '',
        puchaseInvoiceDate : '',
        supplier : '',
        partyInvoiceNo : '',
        partyInvoiceDate : '',
        purchaseNo : '',
        dueDate : '',
        currency : '',
        exgRate : '',
        amountLocal : '',
        amountUSD : '',
        company : '',
        description : '',
        type : '',
        purInvDetail : [],
        detailArr : [],
        edit : false,
        msaFlag : false
    };
    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.username = '';
    $scope.companyList = [];
    $scope.purchaseInvoiceData = {
        puchaseInvoiceNo : '',
        puchaseInvoiceDate : '',
        partyInvoiceNo : '',
        currency : '',
        description : '',
        supplier : '',
        partyInvoiceDate : '',
        exchangeRate : '',
        bcAmount : '',
        purchaseOrderNo : '',
        dueDate : '',
        isDueDate : false,
        company : '',
        tcAmount : '',
        select : '',
        purchaseInvoiceDetail : [],
        purInvDueDateDtls : [],
        pOList : [],
        subAccountCodeList : [],
        files : []
    };
    
    
    $http.post('app/dashboard/getUserObj').success(function(datas) { 
        $scope.userDetails=datas;
    }).error(function(datas) {
    });
    
    
    
    var formCodeID = $location.search().formCode;
    $scope.creditnotePendingAcctData = {
        companyCode : ''
    }
    $scope.getDropdownList = function() {
        $http.get('app/usermaster/getCompanyList?formCode=' + formCodeID).success(function(datas) {
            $scope.companyList = datas;
            var foundItemDest = $filter('filter')($scope.companyList, {
                baseCompany : 1
            })[0];
            $scope.creditnotePendingAcctData.companyCode = "C0001";
            if ($scope.creditnotePendingAcctData.companyCode != "") {
                $scope.getCreditNoteListUtil($scope.creditnotePendingAcctData.companyCode);
            }
        }).error(function(datas) {
        });
    }
    $scope.backToList = function() {
        $location.path('invoice/purchaseinvoice/PurchaseInvoiceList');
    }
    $scope.getCreditNoteListUtil = function() {
        $scope.rowCollection = [];
        $scope.totalPendingBCAmount = 0.0;
        var start = new Date().getTime();
        if ($scope.creditnotePendingAcctData.companyCode != "") {
            var url = 'app/purchaseinvoice/PendingList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + formCodeID + '&companyCode=' + $scope.creditnotePendingAcctData.companyCode;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    $scope.pushPurchaseInvoiceListUtil(data);
                    $scope.dataLoopCount++;
                } else {
                    if ($scope.dataLoopCount == 0) {
                        $scope.showEmptyLabel = true;
                    }
                    logger.logError("Error Please Try Again");
                }
                var end = new Date().getTime();
                var time = end - start;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {
            logger.logError("Please select company code");
        }

    };
    
    $scope.PendingView = function(purchaseInvoiceNo, index) {
        $scope.isAdd = false;
        $location.path("/invoice/purchaseinvoice/purchaseinvoicePendingView/" + purchaseInvoiceNo);
    };
    
    $scope.pushPurchaseInvoiceListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lPurchaseInovicependingBean)) {
            $scope.showEmptyLabel = true;
        } else {
            $scope.rowCollection = data.lPurchaseInovicependingBean;
            
            var bcAmt = 0.0, tcAmt = 0.0;
            debugger;
            angular.forEach($scope.rowCollection, function(row, index) {
//                if (row.approvestatus == "N") {
                    bcAmt = bcAmt + row.bcTotal;
                    tcAmt = tcAmt + row.tcTotal;
                    $scope.totalPendingBCAmount = bcAmt.toFixed(2);
                    $scope.totalPendingTCAmount = tcAmt.toFixed(2);
//                }
            });
        }
    };

    $scope.getDropdownList();
    
 // Redirecting Page For Edit Functionality

    $scope.editRow = function(purchaseInvoiceNo, index) {
        // alert(5)
         debugger;
         $scope.isAdd = false;
         $location.path("/invoice/purchaseinvoice/PurchaseInvoiceEdit/" + purchaseInvoiceNo);
         
     };

    $scope.getPurchaseInvoiceList = function() {
        console.log("call list")
        $http.get('app/purchaseinvoice/Draftlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + 'F0186').success(function(data) {
            console.log("data")
            console.log(data)
            if (data.success == true && !utilsService.isUndefinedOrNull(data.objPuInvHdrLstBean)) {
                console.log("hello")
                console.log(data.objPuInvHdrLstBean)
                $scope.rowCollection = data.objPuInvHdrLstBean;
                $scope.displayedCollection = $scope.displayedCollection.concat(data.objPuInvHdrLstBean);

            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getPurchaseInvoiceList();

//    $scope.checkAll = function(rowCollection, checkBox) {
//        $scope.chkAll = false;
//        if (checkBox) {
//            $scope.chkAll = true;
//        } else {
//            $scope.chkAll = false;
//        }
//        var i = 0;
//        angular.forEach($scope.rowCollection, function(value, key) {
//            value.select = $scope.chkAll;
//        });
//    };
    
//    $scope.selectOne = function(){
//        $(document).ready(function(){
//            $('input:checkbox').click(function() {
//                $('input:checkbox').not(this).prop('checked', false);
//            });
//        });
//    }
    
    $scope.selectOne = function(position, displayedCollection) {
        angular.forEach(displayedCollection, function(row, index) {
            if (position != index) {
                row.select = false;
            } else {
                row.select = true;
            }
        });
    }
    
    $scope.validateDataforApproveRecord = function(selectedrow) {
        angular.forEach(selectedrow, function(row, index) {
            $scope.isBreak = true;
            if ($scope.isBreak) {
                if (row.purchaseDraftNo != "" && row.purchaseDraftNo != null) {
                    $scope.isValidateSucess = true;
                } else {
                    $scope.isValidateSucess = false;
                    $scope.isBreak = false;
                }
            }
        });
    }
    $scope.closeDialogOK = function() {
        $scope.getPurchaseInvoiceList();
        ngDialog.close();
    }
    
    $scope.pendingApprove = function(displayedCollection) {
        ngDialog.close();
        ngDialog.open({
            template : 'PurchaseapprovalPendingListPg',
            scope : $scope,
            rootScope :$rootScope,
            displayedCollection: displayedCollection
        });
        
        
        $scope.getCurrentDate = function(){
            var today = new Date();
            var dd = today.getDate();
            var mm = today.getMonth() + 1;

            var yyyy = today.getFullYear();
            if (dd < 10) { dd = '0' + dd }
            if (mm < 10) { mm = '0' + mm }
            var today = dd + '/' + mm + '/' + yyyy;
          $scope.purchaseInvoiceData.Date  = today;
            
        }
            $scope.getCurrentDate();
            
            $timeout(function() {
                $('#approveDate').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false
                });
            }, 500);
            
            
            $rootScope.displayedCollection=displayedCollection;
    
            console.log("FINAL"+$rootScope.displayedCollection);
            $rootScope.approvedate = $scope.purchaseInvoiceData.approveDate;
            
    };
    
    $scope.$watch('purchaseInvoiceData.approveDate', function(value, oldValue) {
        $scope.selectedrow = [];
        var invdate,approvadate,check1;
        angular.forEach($rootScope.displayedCollection, function(row, index) {
            var check = row.select;
            if (check == true) {
              //  invdate=row.puchaseInvoiceDate;
                check1 = row.select;
                // alert("hiiiiii");
             //   delete row['select'];
                $scope.selectedrow.push(row);
               
            } else {

            }
           // break;
        });
        
       
        var year = (new Date).getFullYear();
        approvadate=$scope.purchaseInvoiceData.approveDate
      /*  var resd =invdate;
        var res =invdate.split("/");*/
        var apr=approvadate.split("/");
        
        if(year<apr[2]){
           
            
           // logger.logError("Pin draft date is"+'\n'+invdate+". Please select" +'\n'+res[2]+ " year date to approve.");
            
            logger.logError("System will not allow to post future year of entry"+'\n'+approvadate+". Please select current year's date.");
            $scope.purchaseInvoiceData.approveDate='';
      
            
          
            
        }
    });
   
    
    $scope.pendingApproveOK = function() {
        $scope.selectedrow = [];
        debugger;
        angular.forEach($rootScope.displayedCollection, function(row, index) {
          /*  var invdate,approvadate;
            invdate=row.puchaseInvoiceDate;
            approvadate=$scope.purchaseInvoiceData.approveDate
            var resd =invdate;
            var res =invdate.split("/");
            var apr=approvadate.split("/");
            if(res[2]<apr[2]){
                logger.logError("Pin draft date is"+'\n'+invdate+". Please select" +'\n'+res[2]+ "year date to approve.");
                row.select = false;
            }*/
            var check = row.select;
            if (check == true) {
                // alert("hiiiiii");
                delete row['select'];
                $scope.selectedrow.push(row);
              
               
            } else {

            }
        });
        if ($scope.selectedrow.length > 0) {
            $scope.isValidateSucess = false;
            $scope.validateDataforApproveRecord($scope.selectedrow);
            debugger;
            if ($scope.isValidateSucess) {
                
                $http.get('app/purchaseinvoice/fileUploadCheck?purchaseDraftNo=' + $scope.selectedrow[0].purchaseDraftNo).success(function(result) {

                    if (result.success == true) {
                        
                        var purchaseInvCodes = "";
                        $scope.lPurchaseInvoiceBean = $scope.selectedrow;
                     //   $scope.purchaseInvoiceData = $scope.lPurchaseInvoiceBean;
        debugger;
                        for (var iRowCtr = 0; iRowCtr < $scope.lPurchaseInvoiceBean.length; iRowCtr++) {
                            if ($scope.lPurchaseInvoiceBean[iRowCtr].approveStatus != "Y") {
                                if (purchaseInvCodes == "") {
                                    purchaseInvCodes = $scope.lPurchaseInvoiceBean[iRowCtr].purchaseDraftNo; // creditNoteCode
                                } else {
                                    purchaseInvCodes += "," + $scope.lPurchaseInvoiceBean[iRowCtr].purchaseDraftNo;// creditNoteCode
                                }
                            }
                        }
                        console.log("$scope.lCreditNoteBean::::::::::::creditnoteCodes:::::::::::::");
                        //alert($scope.purchaseInvoiceData.approveDate);
                        if (purchaseInvCodes != "") {
                            $http.get('app/purchaseinvoice/approveInvoiceMain?purchaseInvoiceNo=' + purchaseInvCodes + '&approveDate=' + $scope.purchaseInvoiceData.approveDate).success(function(result) {

//                   $http.post('app/purchaseinvoice/approveInvoiceMain', purchaseInvCodes).success(function(result) {
                            
                          //  $http.post('app/purchaseinvoice/savePurInv', $scope.purchaseInvoiceData).success(function(result){

								if (result.success) {
									logger.logSuccess("Approve Record Successfully!");
									ngDialog.close();
									$scope.getCreditNoteListUtil();
									//                                    $scope.getCreditNoteListUtil();
								} else if (result.message.includes('Account Closed') || result.message.includes('voyage')) {
									logger.logError(result.message);
									$scope.purchaseInvoiceData.approveDate = '';
								} else {
									logger.logError("Approve Record Un Successfull");
									ngDialog.close();
									// $location.path("/transaction/creditnotehdr/pendingApprovalList");
									$scope.getCreditNoteListUtil();
								}
                            }).error(function(data) {
                                console.log("data" + data);
                            });
                        } else {
                            logger.logError("Record is Already Approved...");
                        }
                        
                     } else {
                          logger.logError("The Supporting file is not uploaded.");
                          ngDialog.close();
                          $scope.getCreditNoteListUtil();
                      }

                }).error(function(data){
                    
                });
                
                

            } else {
                logger.logError("Some of the selected row(s) not entered properly...");
            }

        } else {
            logger.logError("Please Select Atleast one row!...");
        }

    }

    // remove to the real data holder
    $scope.deleteRow = function(purchaseInvoiceNo, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/purchaseinvoice/delete';
            $http({
                method : 'post',
                url : myURL,
                data : purchaseInvoiceNo,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Purchase Invoice deleted successfully");
                } else {
                    logger.logError("Error in deleting Purchase Invoice master!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Purchase Invoice Master!");
            });
            console.log('Modal promise resolved. Value: ');
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    // Redirecting Page For View Functionality
    $scope.view = function(purchaseInvoiceNo, index) {
        $scope.isAdd = false;
        $location.path("/invoice/purchaseinvoice/PurchaseInvoiceView/" + purchaseInvoiceNo);
    };

});
// draft
app.controller('purchaseInvoiceReverseCtrl', function($scope, $http, ngDialog, logger, $location, invoiceNo, screenName, $timeout) {
    $scope.pinReverseObj = {
        puchaseInvoiceDate : '',
        puchaseInvoiceNo : ''
    };

    $scope.screenNames = screenName;

    /*
     * $timeout(function() { $("#pinReverse_Date").datetimepicker({ format :
     * 'DD/MM/YYYY', pickTime: false }); }, 1000);
     * 
     * 
     * 
     * $("#pinReverse_Date").on("dp.change", function(e) {
     * $scope.pinReverseObj.puchaseInvoiceDate = $('#txtPinReverseDate').val();
     * });
     */

    $timeout(function() {
        $("#txtPinReverseDate").datetimepicker({
            minDate : "01/01/2016",
            format : 'DD/MM/YYYY',
            pickTime : false
        });
    }, 1000);

    $("#txtPinReverseDate").on("dp.change", function(e) {
        $scope.pinReverseObj.puchaseInvoiceDate = $('#txtPinReverseDate').val();
    });

    $scope.getCurrentDate = function() {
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
        $scope.pinReverseObj.puchaseInvoiceDate = today;
    }
    $scope.getCurrentDate();

    $scope.pinReverseObj.puchaseInvoiceNo = invoiceNo;

    $scope.reverseConfirm = function() {
        if ($scope.screenNames == "purchaseinvoice") {
            if ($scope.pinReverseObj.puchaseInvoiceDate != "") {
                $http.post('app/purchaseinvoice/reversePIN', $scope.pinReverseObj).success(function(datas) {
                    debugger;
                    if (datas.success == true) {                       
                            logger.logSuccess(datas.message);
                            ngDialog.close();                        
                    } else {
                        logger.logError(datas.message);
                       $scope.pinReverseObj.puchaseInvoiceDate = '';
                    }
                }).error(function(datas) {
                });
            } else {
                logger.logError("Please Select Invoice Date!");
            }
        }
    }
    $scope.closeLPOReverseDialog = function() {
        ngDialog.close();
    };
});

app.controller('purchaseInvoiceReverseCtrl', function($scope, $http,ngDialog,logger,$location,invoiceNo,screenName,$timeout) {
    $scope.pinReverseObj = {puchaseInvoiceDate:'', puchaseInvoiceNo:''};
    
    $scope.screenNames = screenName;
    
        /*$timeout(function() {
            $("#pinReverse_Date").datetimepicker({
                format : 'DD/MM/YYYY',
                pickTime: false
            });
         }, 1000);
    
       
        
        $("#pinReverse_Date").on("dp.change", function(e) {
            $scope.pinReverseObj.puchaseInvoiceDate = $('#txtPinReverseDate').val();
        });*/
    
    $timeout(function() {
        $("#txtPinReverseDate").datetimepicker({
            minDate: "01/01/2016",
            format : 'DD/MM/YYYY',
            pickTime: false
        });
     }, 1000);
    
    $("#txtPinReverseDate").on("dp.change", function(e) {
        $scope.pinReverseObj.puchaseInvoiceDate = $('#txtPinReverseDate').val();
    });
    
        
    
    $scope.getCurrentDate = function(){
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1;

        var yyyy = today.getFullYear();
        if (dd < 10) { dd = '0' + dd }
        if (mm < 10) { mm = '0' + mm }
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.pinReverseObj.puchaseInvoiceDate = today;
    }
    $scope.getCurrentDate();
        
    $scope.pinReverseObj.puchaseInvoiceNo = invoiceNo;
   
    $scope.reverseConfirm = function(){
        if($scope.screenNames=="purchaseinvoice"){
            if($scope.pinReverseObj.puchaseInvoiceDate!=""){
                $http.post('app/purchaseinvoice/reversePIN',$scope.pinReverseObj).success(function(datas) {
                    debugger;
                    if(datas.success == true){
                        if(datas.message =='Invoice is already reversed !..'){
                            logger.logError(datas.message);
                            ngDialog.close();
                        }
                        else if(datas.message.startsWith('System will not allow to post future year of entry')){
                            logger.logError(datas.message);
                        ngDialog.close();
                    }
                        else{
                            logger.logSuccess(datas.message);
                            ngDialog.close();
                        }
                    }else{
                        logger.logError(datas.message);
                    }
                    }).error(function(datas) {
                });
            }else{
                logger.logError("Please Select Invoice Date!");
            }
        }
    }
    $scope.closeLPOReverseDialog = function() {
        ngDialog.close();
     };
});


/* Recurring PIN */

app.controller('recurringPINCntrl', function($scope, $timeout, $stateParams, sharedProperties, toaster,$filter, $rootScope, $http, $location, logger, $state,ngDialog, $controller, $injector, validationService) {
    $scope.purchaseInvoice = {
        puchaseInvoiceNo: '',
        monthCount: '',
        datetables: [],
        dateList: []
    };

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

    today = dd + '/' + mm + '/' + yyyy;

    $scope.rowCollection1 = [];

    $scope.monthList = [
        { id: '1', text: '1' },
        { id: '2', text: '2' },
        { id: '3', text: '3' },
        { id: '4', text: '4' },
        { id: '5', text: '5' },
        { id: '6', text: '6' },
        { id: '7', text: '7' },
        { id: '8', text: '8' },
        { id: '9', text: '9' },
        { id: '10', text: '10' },
        { id: '11', text: '11' },
        { id: '12', text: '12' }
    ];

    $scope.$watch('purchaseInvoice.datetables', function(newValue, oldValue) {
        angular.forEach($scope.purchaseInvoice.datetables, function(item, trIndex) {
            if (item.puchaseInvoiceDate && item.puchaseInvoiceDate != '') {
                var today = new Date();
                today.setHours(0, 0, 0, 0);
                var toDateParts = item.puchaseInvoiceDate.split("/");
                var toDate = new Date(
                    toDateParts[2],
                    toDateParts[1] - 1,
                    toDateParts[0]
                );
                if (toDate < today) {
                    logger.logError("The date should be the current date or a future date.");
                    $scope.purchaseInvoice.datetables[trIndex].puchaseInvoiceDate = "";
                }
            }
        });
    }, true);

    $scope.purchaseInvoice.puchaseInvoiceNo = $rootScope.puchaseInvoiceNo;

    $scope.closeUpload1 = function() {
        $scope.purchaseInvoice.datetables = [];
        ngDialog.close();
    };

    $scope.$watch('purchaseInvoice.monthCount', function(newValue, oldValue) {
        if (newValue && newValue > 0) {
            $scope.purchaseInvoice.datetables = [];
            for (let i = 0; i < newValue; i++) {
                $scope.purchaseInvoice.datetables.push({
                    puchaseInvoiceDate: ''
                });
            }
        }
    });

    $scope.updateDataPopup = function() {
        $scope.tempList = [];
        var isValid = true;
        var messages = [];

        if ($scope.purchaseInvoice.datetables.length === 0) {
            logger.logError('Date entries are required.');
            return;
        }

        angular.forEach($scope.purchaseInvoice.datetables, function(entry, index) {
            if (!entry.puchaseInvoiceDate) {
                isValid = false;
                messages.push('Date is required for row ' + (index + 1) + '.');
            }
        });

        if (!isValid) {
            logger.logError(messages.join('\n'));
            return;
        }

        $scope.purchaseInvoice.dateList = $scope.purchaseInvoice.datetables;
//            $stateParams.tenantid + '/app/journalVoucher/addRecurringJV',
        $http.post('app/purchaseinvoice/addRecurringPIN',$scope.purchaseInvoice).success(function(result) {
            if (result.success) {
                logger.logSuccess("Purchase Invoice added successfully..!");
                $location.path(
//                    $stateParams.tenantid + '/transaction/journalvoucher/list'
                    '/invoice/purchaseinvoice/PurchaseInvoiceList'
                );
                $scope.getPurchaseInvoiceList();
                $scope.closeUpload1();
            } else {
                if (result.message != null)
                    logger.logError(result.message);
                else
                    logger.logError("Purchase Invoice unable to add..!");
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    };

});

