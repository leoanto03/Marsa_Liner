'use strict';

app.controller('setOffCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state) {

    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {};
    $scope.isAdd = true;
    $scope.setcode='';
    $scope.objContraBean = {
        contraNo : '',
        contraDate : '',
        payerName : '',
        payerCode : ''
    };
    $scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
    if(window.localStorage.getItem('setoff_list')==$scope.currentURL){
         alert('window ' + $scope.currentURL + ' is already opened');
         //window.focus();
         //window.open($rootScope.currentURL,'_self').close();
         setTimeout(window.close(),1000);
         //localStorage.removeItem('receipt');
     }else{
         window.localStorage.setItem('setoff', $scope.currentURL);
         window.localStorage.removeItem('setoff');
     }
    
  $scope.viewInvoiceHeader = {
            
            files : [] 
 
    };
    $scope.getContraEntryList = function() {
        var bcnetvalue;
        $http.get('app/cashbankreceipt/getsetOffList').success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lSetOffList)) {
                //forloop
                for(var i =0;i<data.lSetOffList.length;i++){
                    var dateSplitted = data.lSetOffList[i].setOffDate.split("-").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lSetOffList[i].setOffDate1=ms;
                }
                debugger;
                var i = 0;
                var voucherNo;
                $scope.rowCollection = $scope.rowCollection.concat(data.lSetOffList);
                angular.forEach($scope.rowCollection, function(value, key) {
                    voucherNo = value.setOffNo;
                    $http.get('app/cashbankreceipt/getSetOffView?setOff=' + voucherNo).success(function(datas) {

                        debugger;
                        $scope.pendingSupplierInvoices.setOffNo = voucherNo;
                        $scope.viewInvoiceHeader.files = datas.fileuploadlist;
                        $scope.pendingSupplierInvoices = datas.lSetOffList;
                        $scope.pendingPayerInvoices = datas.lContraList;
                        $scope.supplierName = datas.supplierCode;
                        $scope.payerName = datas.payerCode;
                        $scope.payerDisputedRevenue = datas.payerDisputedRevenue;
                        $scope.supplierDisputedRevenue = datas.supplierDisputedRevenue;
                        $scope.accountCode = datas.accountCode;
                        $scope.totalPayerBCAmount = 0.0;
                        $scope.totalPayerTCAmount = 0.0;
                        $scope.totalSupplierBCAmount = 0.0;
                        $scope.totalSupplierTCAmount = 0.0;

                        angular.forEach($scope.pendingPayerInvoices, function(row, index) {
                            $scope.totalPayerBCAmount = parseFloat($scope.totalPayerBCAmount) + parseFloat(row.bcAmount);
                            $scope.totalPayerTCAmount = (parseFloat($scope.totalPayerTCAmount) + parseFloat(row.tcAmount));
                        });
                        bcnetvalue = ($scope.totalPayerBCAmount - parseFloat($scope.payerDisputedRevenue)).toFixed(2);

                       // $scope.rowCollection[key].bcAmt = bcnetvalue;
                        console.log("$scope.rowCollection[key].bcAmt")
                        console.log($scope.rowCollection[key].bcAmt)
                        console.log($scope.rowCollection)

                        
                        /*
                         * angular.forEach($scope.pendingSupplierInvoices,
                         * function(row, index) {
                         * $scope.totalSupplierBCAmount=parseFloat($scope.totalSupplierBCAmount)+parseFloat(row.bcAmount);
                         * $scope.totalSupplierTCAmount=(parseFloat($scope.totalSupplierTCAmount)+parseFloat(row.tcAmount));
                         * }); $scope.totalSupplierBCAmount =
                         * ($scope.totalSupplierBCAmount +
                         * parseFloat($scope.supplierDisputedRevenue)).toFixed(2);
                         */
                    }).error(function(datas) {
                    });
                });
            } else {
                logger.logError("No Data found");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    
    $scope.getContraEntryList();
    


    
    $scope.exportExcelBean = {
            frmDate : '',
            toDate : ''
        }
    
    
    
    $scope.viewall = function() {
        var bcnetvalue;
        $http.get('app/cashbankreceipt/getsetOffAllList').success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lSetOffList)) {
                //forloop
                for(var i =0;i<data.lSetOffList.length;i++){
                    var dateSplitted = data.lSetOffList[i].setOffDate.split("-").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lSetOffList[i].setOffDate1=ms;
                }
                debugger;
                var i = 0;
                var voucherNo;
                $scope.rowCollection = data.lSetOffList
          /*      angular.forEach($scope.rowCollection, function(value, key) {
                    voucherNo = value.setOffNo;
                    $http.get('app/cashbankreceipt/getSetOffView?setOff=' + voucherNo).success(function(datas) {

                        debugger;
                        $scope.pendingSupplierInvoices.setOffNo = voucherNo;
                        $scope.viewInvoiceHeader.files = datas.fileuploadlist;
                        $scope.pendingSupplierInvoices = datas.lSetOffList;
                        $scope.pendingPayerInvoices = datas.lContraList;
                        $scope.supplierName = datas.supplierCode;
                        $scope.payerName = datas.payerCode;
                        $scope.payerDisputedRevenue = datas.payerDisputedRevenue;
                        $scope.supplierDisputedRevenue = datas.supplierDisputedRevenue;
                        $scope.accountCode = datas.accountCode;
                        $scope.totalPayerBCAmount = 0.0;
                        $scope.totalPayerTCAmount = 0.0;
                        $scope.totalSupplierBCAmount = 0.0;
                        $scope.totalSupplierTCAmount = 0.0;

                        angular.forEach($scope.pendingPayerInvoices, function(row, index) {
                            $scope.totalPayerBCAmount = parseFloat($scope.totalPayerBCAmount) + parseFloat(row.bcAmount);
                            $scope.totalPayerTCAmount = (parseFloat($scope.totalPayerTCAmount) + parseFloat(row.tcAmount));
                        });
                        bcnetvalue = ($scope.totalPayerBCAmount - parseFloat($scope.payerDisputedRevenue)).toFixed(2);

                       // $scope.rowCollection[key].bcAmt = bcnetvalue;
                        console.log("$scope.rowCollection[key].bcAmt")
                        console.log($scope.rowCollection[key].bcAmt)
                        console.log($scope.rowCollection)

                        
                        
                         * angular.forEach($scope.pendingSupplierInvoices,
                         * function(row, index) {
                         * $scope.totalSupplierBCAmount=parseFloat($scope.totalSupplierBCAmount)+parseFloat(row.bcAmount);
                         * $scope.totalSupplierTCAmount=(parseFloat($scope.totalSupplierTCAmount)+parseFloat(row.tcAmount));
                         * }); $scope.totalSupplierBCAmount =
                         * ($scope.totalSupplierBCAmount +
                         * parseFloat($scope.supplierDisputedRevenue)).toFixed(2);
                         
                    }).error(function(datas) {
                    });
                });*/
            } else {
                logger.logError("No Data found");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    
    
    $('#setcode').selectivity({
        ajax : {
            url : 'app/cashbankreceipt/getSetCode',
            dataType : 'json',
            minimumInputLength : 3,
            maximumInputLength : 10,
            quietMillis : 250,

            params : function(term, offset) {
                if (!isNaN(Number(term)) || term.length <= 20) {
                    return {
                        setcode : term,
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

    $('#setcode').on('selectivity-selected', function(obj) {
        $scope.setcode = obj.id;
    });
    $('#setcode').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.setcode = '';
        }
    });
    
    
    $scope.search = function() {
        var bcnetvalue;
        var code = $scope.setcode;
        
        if(code == undefined || code == ''){
	logger.logError("Please Select 	SetOff Code");
} else {
	
        $http.get('app/cashbankreceipt/getsetOffSearchList?setcode='+code).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lSetOffList)) {
                //forloop
               /* for(var i =0;i<data.lSetOffList.length;i++){
                    var dateSplitted = data.lSetOffList[i].setOffDate.split("-").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lSetOffList[i].setOffDate1=ms;
                }*/
                debugger;
                var i = 0;
                var voucherNo;
                $scope.rowCollection =data.lSetOffList;
    /*            angular.forEach($scope.rowCollection, function(value, key) {
                    voucherNo = value.setOffNo;
                    $http.get('app/cashbankreceipt/getSetOffView?setOff=' + voucherNo).success(function(datas) {

                        debugger;
                        $scope.pendingSupplierInvoices.setOffNo = voucherNo;
                        $scope.viewInvoiceHeader.files = datas.fileuploadlist;
                        $scope.pendingSupplierInvoices = datas.lSetOffList;
                        $scope.pendingPayerInvoices = datas.lContraList;
                        $scope.supplierName = datas.supplierCode;
                        $scope.payerName = datas.payerCode;
                        $scope.payerDisputedRevenue = datas.payerDisputedRevenue;
                        $scope.supplierDisputedRevenue = datas.supplierDisputedRevenue;
                        $scope.accountCode = datas.accountCode;
                        $scope.totalPayerBCAmount = 0.0;
                        $scope.totalPayerTCAmount = 0.0;
                        $scope.totalSupplierBCAmount = 0.0;
                        $scope.totalSupplierTCAmount = 0.0;

                        angular.forEach($scope.pendingPayerInvoices, function(row, index) {
                            $scope.totalPayerBCAmount = parseFloat($scope.totalPayerBCAmount) + parseFloat(row.bcAmount);
                            $scope.totalPayerTCAmount = (parseFloat($scope.totalPayerTCAmount) + parseFloat(row.tcAmount));
                        });
                        bcnetvalue = ($scope.totalPayerBCAmount - parseFloat($scope.payerDisputedRevenue)).toFixed(2);

                       // $scope.rowCollection[key].bcAmt = bcnetvalue;
                        console.log("$scope.rowCollection[key].bcAmt")
                        console.log($scope.rowCollection[key].bcAmt)
                        console.log($scope.rowCollection)

                        
                        
                         * angular.forEach($scope.pendingSupplierInvoices,
                         * function(row, index) {
                         * $scope.totalSupplierBCAmount=parseFloat($scope.totalSupplierBCAmount)+parseFloat(row.bcAmount);
                         * $scope.totalSupplierTCAmount=(parseFloat($scope.totalSupplierTCAmount)+parseFloat(row.tcAmount));
                         * }); $scope.totalSupplierBCAmount =
                         * ($scope.totalSupplierBCAmount +
                         * parseFloat($scope.supplierDisputedRevenue)).toFixed(2);
                         
                    }).error(function(datas) {
                    });
                });*/
            } else {
                logger.logError("No Data found");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }
    };

    $scope.excel=function(){
           console.log("rowCollection");
           console.log($scope.excelBean);
          
                 /*var objWholeData = {
                    'lSetOffList'  :  $scope.rowCollection              
                                   };  */
                                   
                                    if($scope.exportExcelBean.frmDate == undefined || $scope.exportExcelBean.frmDate == ''){
	logger.logError("Please Select From Date");
} else if($scope.exportExcelBean.toDate == undefined || $scope.exportExcelBean.toDate == ''){
	logger.logError("Please Select To Date");
}else{
	
                                 $http.post("app/cashbankreceipt/generateExcel", $scope.exportExcelBean).success(function(response) {
                                $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/SetOff.xls" download="SetOff.xls"></a>');
                                         $("#tbExcelExport").bind('click', function() {
                                         });
                                         $('#tbExcelExport').simulateClick('click');
                         
                                  }).error(function(result) {
                                      logger.logError("Error Please Try Again");
                                  });
                                                $.fn.simulateClick = function() {   return this.each(function() {
                                              if ('createEvent' in document) {
                                                  var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                                                  evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                                                   this.dispatchEvent(evt);
                                               } else {
                                                  this.click(); // IE
                                              }
                                          });
                                      }
                                      }

                                 
                 
             }
    // ** ********Add,Edit and Delete******** *//*
    $scope.add = function() {
        $scope.isAdd = true;
        $location.path("/transaction/setOff/setOffAdd");

    };

    // Redirecting Page For View Functionality
    $scope.view = function(setoffNo) {
        $scope.isAdd = false;
        $location.path("/transaction/setOff/setOffView/" + setoffNo);
    };
    
    $scope.printSetOff = function(setOffNo) {
        var url = 'app/cashbankreceipt/printSetOff?setOffNo=' + setOffNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    }
    
});

app.controller('setOffAddCtrl', function($stateParams,$scope, $rootScope, $http, $filter, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$timeout) {
    $scope.pendingSupplierInvoices = [];
    $scope.pendingPayerInvoices = [];

    $scope.objSetOff = {
        payerCode : '',
        supplierCode : '',
        companyCode : '',
        accountCode : '',
        setOffDate : '',
        payerInvoiceList : [],
        supplierInvoiceList : [],
        payerfilInvoiceList : [],
        payerfildisInvoiceList : [],
        payerfilfreInvoiceList : [],
        payerDisputedRevenue : 0.0,
        supplierDisputedRevenue : 0.0,
        sReceiptCode :'',
        files : [],
    addblock : false,
   paytopayflag :false,
   paytosupflag :false,
   paytopaydisputedflag :false,
   paytopayfrereceivedflag:false,
   payerCodefilfre:'',
   payerCodefil:'',
   payerCodefildis:''
    }
    $scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
    if(window.localStorage.getItem('setoff')==$scope.currentURL){
         alert('window ' + $scope.currentURL + ' is already opened');
         //window.focus();
         //window.open($rootScope.currentURL,'_self').close();
         setTimeout(window.close(),1000);
         //localStorage.removeItem('receipt');
     }else{
         window.localStorage.setItem('setoff', $scope.currentURL);
     }
   
    $(window).unload(function(){
       
         localStorage.removeItem('setoff');
       });
    
    
    
    $scope.$watch('objSetOff.paytopaydisputedflag', function(newValue, oldValue) {
    	$scope.objSetOff.paytopayflag=false;
    	$scope.objSetOff.paytosupflag=false;
    	$scope.objSetOff.paytopaydisputedflag=true;
    	$scope.objSetOff.paytopayfrereceivedflag=false;
        $scope.objSetOff.payerCode = '';
        $scope.objSetOff.supplierCode = '';
        $scope.objSetOff.payerCodefil = '';
        $scope.objSetOff.payerCodefildis = '';
        $scope.objSetOff.payerCodefilfre='';
        $scope.pendingPayerInvoices = [];
        $scope.pendingPayerInvoicesfil = [];
        $scope.pendingPayerInvoicesfildis = [];
        $scope.pendingSupplierInvoices = [];
        $scope.pendingPayerInvoicesfre = [];
    });
    
    $scope.$watch('objSetOff.paytopayflag', function(newValue, oldValue) {
    	$scope.objSetOff.paytosupflag=false;
    	$scope.objSetOff.paytopaydisputedflag=false;
    	$scope.objSetOff.paytopayflag=true;
    	$scope.objSetOff.paytopayfrereceivedflag=false;
        $scope.objSetOff.payerCode = '';
        $scope.objSetOff.supplierCode = '';
        $scope.objSetOff.payerCodefil = '';
        $scope.objSetOff.payerCodefildis = '';
        $scope.objSetOff.payerCodefilfre='';
        $scope.pendingPayerInvoices = [];
        $scope.pendingPayerInvoicesfil = [];
        $scope.pendingPayerInvoicesfildis = [];
        $scope.pendingSupplierInvoices = [];
        $scope.pendingPayerInvoicesfre = [];
    });
    
    $scope.$watch('objSetOff.paytopayfrereceivedflag', function(newValue, oldValue) {
    	$scope.objSetOff.paytopayflag=false;
    	$scope.objSetOff.paytopaydisputedflag=false;
    	$scope.objSetOff.paytosupflag=false;
    	$scope.objSetOff.paytopayfrereceivedflag=true;
        $scope.objSetOff.payerCode = '';
        $scope.objSetOff.supplierCode = '';
        $scope.objSetOff.payerCodefil = '';
        $scope.objSetOff.payerCodefildis = '';
        $scope.objSetOff.payerCodefilfre='';
        $scope.pendingPayerInvoices = [];
        $scope.pendingPayerInvoicesfil = [];
        $scope.pendingPayerInvoicesfildis = [];
        $scope.pendingSupplierInvoices = [];
        $scope.pendingPayerInvoicesfre = [];
    });
    
    $scope.$watch('objSetOff.paytosupflag', function(newValue, oldValue) {
    	$scope.objSetOff.paytopayflag=false;
    	$scope.objSetOff.paytopaydisputedflag=false;
    	$scope.objSetOff.paytosupflag=true;
    	$scope.objSetOff.paytopayfrereceivedflag=false;
        $scope.objSetOff.payerCode = '';
        $scope.objSetOff.supplierCode = '';
        $scope.objSetOff.payerCodefil = '';
        $scope.objSetOff.payerCodefildis = '';
        $scope.objSetOff.payerCodefilfre='';
        $scope.pendingPayerInvoices = [];
        $scope.pendingPayerInvoicesfil = [];
        $scope.pendingPayerInvoicesfildis = [];
        $scope.pendingSupplierInvoices = [];
        $scope.pendingPayerInvoicesfre = [];
    });
    
    
 
    
   
    
    $rootScope.uploadFile = function(element) {
	
	    const maxSizeBytes = 12 * 1024 * 1024;
    if(element.files[0].size > maxSizeBytes){
    logger.logError("File size exceeds 12MB. Please upload a smaller file.");
    return;
      }
        $scope.excelfile = element.files[0];
        
        $timeout(function() {
            $scope.objSetOff.addblock=false;
            }, 100);
        
    }
    $scope.files = [];
    $scope.adduploadfiles = function() {
        var obj = []
        $scope.objSetOff.addblock=true;
        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.objSetOff.files, {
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
							$scope.objSetOff.files.push({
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

    $http.get('app/usermaster/getCompanyList?formCode=' + $('#form_code_id').val()).success(function(datas) {
        debugger;
        $scope.companyList = datas;
        var foundItemDest = $filter('filter')($scope.companyList, {
            baseCompany : 1
        })[0];
        $scope.objSetOff.companyCode = foundItemDest.id;
    }).error(function(datas) {
    });
    
    
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.objSetOff.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        
        $timeout(function() {
            $scope.objSetOff.addblock=false;
            }, 100);
        
        $scope.files = $scope.tempfiles;
        $scope.objSetOff.files = $scope.tempfilename;

    }
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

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
        $scope.objSetOff.setOffDate = today;
       
   
    
}
    
    
   
    $scope.getCurrentDate();
    $scope.customerList = [];
    $scope.supplierList = [];
    $scope.customerListFilter = [];
    $scope.getDropdownValues = function() {
        debugger;
        $http.get('app/cashbankreceipt/getMappedPayerList').success(function(datas) {
            $scope.customerList = datas;

        }).error(function(datas) {
        });
        
       


    }

    $scope.getDropdownValues();
    
   /* if($scope.objSetOff.paytopayflag){
    $http.get('app/cashbankreceipt/getMappedPayerListFilter?payerCode='+$scope.objSetOff.payerCode).success(function(datas) { 
        $scope.customerListFilter = datas;

    }).error(function(datas) {
    });
    }*/
    
    $scope.$watch('objSetOff.payerCode', function(newValue, oldValue) {
    	  $http.get('app/cashbankreceipt/getMappedPayerListFilter?payerCode='+$scope.objSetOff.payerCode).success(function(datas) { 
    	        $scope.customerListFilter = datas;

    	    }).error(function(datas) {
    	    });
    });

    $scope.accountList = [];

    $scope.getAccountsList = function() {
        var data = {};
        data["id"] = "80000001";
        data["text"] = "80000001 - EXCHANGE LOSS";
        $scope.accountList.push(data);

        data = {};
        data["id"] = "70000002";
        data["text"] = "70000002 - EXCHANGE GAIN";
        $scope.accountList.push(data);

//        data = {};
//        data["id"] = "10070002";
//        data["text"] = "10070002 - ADVANCE TO SUPPLIERS";
//        $scope.accountList.push(data);
        
        data = {};
        data["id"] = "60170001";
        data["text"] = "60170001 - BANK CHARGES";
        $scope.accountList.push(data);
        
//        data = {};
//        data["id"] = "20040001";
//        data["text"] = "20040001 - ADVANCE FROM CUSTOMERS";
//        $scope.accountList.push(data);
//        
//        data = {};
//        data["id"] = "20010001";
//        data["text"] = "20010001 - TRADE CREDITORS";
//        $scope.accountList.push(data);
        
        data = {};
        data["id"] = "20020006";
        data["text"] = "20020006 - DISPUTED REVENUE";
        $scope.accountList.push(data);
        
//        data = {};
//        data["id"] = "10080001";
//        data["text"] = "10080001 - TRADE DEBTORS";
//        $scope.accountList.push(data);

    }

    $scope.getAccountsList();

    $scope.$watch('objSetOff.companyCode', function(newValue, oldValue) {
        $scope.objSetOff.payerCode = '';
        $scope.objSetOff.supplierCode = '';
        $scope.pendingPayerInvoices = [];
        $scope.pendingPayerInvoicesfil = [];
        $scope.pendingSupplierInvoices = [];
        $scope.pendingPayerInvoicesfildis = [];
        $scope.pendingPayerInvoicesfre = [];
    });
    
    
    
   // $scope.$watch('objSetOff.setOffDate',
            
         /*   $scope.$watch('objSetOff.setOffDate', function(value, oldValue) {
                
                var resd =$scope.objSetOff.setOffDate;
                var res =$scope.objSetOff.setOffDate.split("/");
                var year = (new Date).getFullYear();
                
                if(res[2]>year){
                    logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                    $scope.objSetOff.setOffDate = oldValue;
                }
                
            });*/
            
            $scope.$watch('objSetOff.setOffDate', function(value, oldValue) {
                if (value != '' && value != undefined) {
                    var res = value.split("/");
                     if($scope.objSetOff.companyCode!=null && $scope.objSetOff.companyCode!='' && $scope.objSetOff.companyCode!=undefined){
                            $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+$scope.objSetOff.setOffDate+"&company="+$scope.objSetOff.companyCode).success(function(datas) {
                                if(datas){
                                    var res =$scope.objSetOff.setOffDate.split("/");
                                    logger.logError("Account closed for year"+'\n'+ res[2]);
                                    $scope.objSetOff.setOffDate = oldValue;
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
                                    
                                      var date1 = stringToDate($scope.objCBReceipt.cbReceiptDate, "dd/MM/yyyy", "/");
                                      var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");
                                      
                                      
                                    
                               if(date1<date2 || date1>date2){
                                   logger.logError("System will not allow backdated entry.");
                                   $scope.objSetOff.setOffDate='';
                               }
                                    
                                    
                                    
                                    var resd =$scope.objSetOff.setOffDate;
                                    var res =$scope.objSetOff.setOffDate.split("/");
                                    var year = (new Date).getFullYear();
                                    if(res[2]>year){
                                        logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                        $scope.objSetOff.setOffDate = oldValue;
                                    }
                                }
                            })
                        }else{
                            $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                                if(datas){
                                    logger.logError("Account closed for year"+'\n'+res[2]);
                                    $scope.objSetOff.setOffDate = oldValue;
                                }else{
                                    var resd =$scope.objSetOff.setOffDate;
                                    var res =$scope.objSetOff.setOffDate.split("/");
                                    var year = (new Date).getFullYear();
                                    if(res[2]>year){
                                        logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                        $scope.objSetOff.setOffDate = oldValue;
                                    }
                                }
                            })
                        } 
                    }
            });

    $scope.$watch('objSetOff.payerCode', function(newValue, oldValue) {

        $http.get('app/cashbankreceipt/getMappedSupplierList?customerCode=' + $scope.objSetOff.payerCode).success(function(datas) {
            $scope.supplierList = datas;
        }).error(function(datas) {
        });

        if (newValue != '' && newValue != undefined) {
            // var foundItemDest = $filter('filter')($scope.customerList, {
            // id:newValue })[0];
            // $scope.objSetOff.supplierCode=foundItemDest.supplierAcctCode;
            if($scope.objSetOff.setOffDate == ''){
                logger.logError("please select Voucher Dt");
            }else{
            $http.get('app/cashbankreceipt/getIAReceiptListWithMultiCompany?customerCode=' + $scope.objSetOff.payerCode + '&companyCode=' + $scope.objSetOff.companyCode+ '&voucherdt=' + $scope.objSetOff.setOffDate ).success(function(datas) {
                $scope.pendingPayerInvoices = datas.lPendingInvoice;
                console.log($scope.pendingPayerInvoices);
            }).error(function(datas) {
            });
            }
        }
    });
    
    $scope.$watch('objSetOff.payerCodefil', function(newValue, oldValue) {

      

        if (newValue != '' && newValue != undefined) {
            // var foundItemDest = $filter('filter')($scope.customerList, {
            // id:newValue })[0];
            // $scope.objSetOff.supplierCode=foundItemDest.supplierAcctCode;
            if($scope.objSetOff.setOffDate == ''){
                logger.logError("please select Voucher Dt");
            }else{
            $http.get('app/cashbankreceipt/getIAReceiptListWithMultiCompany?customerCode=' + $scope.objSetOff.payerCodefil + '&companyCode=' + $scope.objSetOff.companyCode+ '&voucherdt=' + $scope.objSetOff.setOffDate ).success(function(datas) {
                $scope.pendingPayerInvoicesfil = datas.lPendingInvoiceSetoff;
                console.log($scope.pendingPayerInvoices);
            }).error(function(datas) {
            });
            }
        }
    });
    
    $scope.$watch('objSetOff.payerCodefildis', function(newValue, oldValue) {

        

        if (newValue != '' && newValue != undefined) {
            // var foundItemDest = $filter('filter')($scope.customerList, {
            // id:newValue })[0];
            // $scope.objSetOff.supplierCode=foundItemDest.supplierAcctCode;
            if($scope.objSetOff.setOffDate == ''){
                logger.logError("please select Voucher Dt");
            }else{
            $http.get('app/cashbankreceipt/getIAReceiptListWithCompanyDis?customerCode=' + $scope.objSetOff.payerCodefildis + '&companyCode=' + $scope.objSetOff.companyCode+ '&voucherdt=' + $scope.objSetOff.setOffDate ).success(function(datas) {
                $scope.pendingPayerInvoicesfildis = datas.lPendingInvoice;
                console.log($scope.pendingPayerInvoices);
            }).error(function(datas) {
            });
            }
        }
    });
    
    $scope.$watch('objSetOff.payerCodefilfre', function(newValue, oldValue) {

        

        if (newValue != '' && newValue != undefined) {
            // var foundItemDest = $filter('filter')($scope.customerList, {
            // id:newValue })[0];
            // $scope.objSetOff.supplierCode=foundItemDest.supplierAcctCode;
            if($scope.objSetOff.setOffDate == ''){
                logger.logError("please select Voucher Dt");
            }else{
            $http.get('app/cashbankreceipt/getIAReceiptListWithCompanyFre?customerCode=' + $scope.objSetOff.payerCodefilfre + '&companyCode=' + $scope.objSetOff.companyCode+ '&voucherdt=' + $scope.objSetOff.setOffDate ).success(function(datas) {
                $scope.pendingPayerInvoicesfre = datas.lPendingInvoice;
                console.log($scope.pendingPayerInvoices);
            }).error(function(datas) {
            });
            }
        }
    });

    $scope.$watch('objSetOff.supplierCode', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {
            // var foundItemDest = $filter('filter')($scope.supplierList, {
            // id:newValue })[0];
            // $scope.objSetOff.payerCode=foundItemDest.payerAcctCode;

            $scope.paymentInformation = {
                piFromDate : '',
                piToDate : '',
                companyCode : $scope.objSetOff.companyCode,
                supplierCode : $scope.objSetOff.supplierCode
            };

            $http.post('app/paymentInformation/showPendingPaymentSetOff', $scope.paymentInformation).success(function(data) {
                if (data.success == true) {
                    $scope.pendingSupplierInvoices = data.lPaymentInformationList;
                    console.log($scope.pendingSupplierInvoices);
                } else {
                    logger.logError("Unable to fetch the data..");
                }
            }).error(function(data) {
                console.log("data" + data);
            });

        }
    });

    /**
     * AED local amount for a Set Off row, for ANY transaction currency.
     *  - When the transaction currency IS AED, local == TC exactly (TC is already the AED
     *    amount), so the TC and Local-AED columns always agree.
     *  - Otherwise local AED = the BC amount being set off x the fixed AED peg 3.6725.
     * Uses the literal 3.6725 (NOT a server-fetched rate), matching every other money page.
     */
    $scope.soLocalAmtAed = function(tcVal, bcVal, currency) {
        var tc = parseFloat(tcVal);
        if (String(currency).toUpperCase().indexOf('AED') >= 0 && !isNaN(tc) && tc != 0) {
            return parseFloat(tc.toFixed(2));
        }
        var bc = parseFloat(bcVal);
        return parseFloat(((isNaN(bc) ? 0 : bc) * 3.6725).toFixed(2));
    };

    $scope.calculatePayerBCAmountForIA = function(rowData) {
        // Cap TC to 2 decimals (covers paste of a 3+ decimal value). Typing up to
        // 2 decimals is left untouched so this doesn't fight the cursor on keyup.
        var tcStr = String(rowData.paidTCAmount);
        var dotIdx = tcStr.indexOf('.');
        if (dotIdx >= 0 && tcStr.length - dotIdx - 1 > 2) {
            rowData.paidTCAmount = parseFloat(rowData.paidTCAmount).toFixed(2);
        }
        rowData.paidBCAmount = (parseFloat(rowData.paidTCAmount) / parseFloat(rowData.exchangeRate)).toFixed(2);
        // TC is the entered source -> set Local AED from it directly (3.6725).
        rowData.localAmount = $scope.soLocalAmtAed(rowData.paidTCAmount, rowData.paidBCAmount, rowData.currencyCode);
        $scope.calculatePayerTotalAmountForIA();
    }

    $scope.calculatePayerTCAmountForIA = function(rowData) {
        rowData.paidTCAmount = (parseFloat(rowData.paidBCAmount) * parseFloat(rowData.exchangeRate)).toFixed(2);
        // BC is the entered source -> set Local AED from it directly (3.6725).
        rowData.localAmount = $scope.soLocalAmtAed(rowData.paidTCAmount, rowData.paidBCAmount, rowData.currencyCode);
        $scope.calculatePayerTotalAmountForIA();
    }

    $scope.calculateSupplierBCAmountForIA = function(rowData) {
        // Cap TC to 2 decimals (covers paste of a 3+ decimal value). Typing up to
        // 2 decimals is left untouched so this doesn't fight the cursor on keyup.
        var tcStr = String(rowData.tcAmount);
        var dotIdx = tcStr.indexOf('.');
        if (dotIdx >= 0 && tcStr.length - dotIdx - 1 > 2) {
            rowData.tcAmount = parseFloat(rowData.tcAmount).toFixed(2);
        }
        rowData.bcAmount = (parseFloat(rowData.tcAmount) / parseFloat(rowData.exchangeRate)).toFixed(2);
        // TC is the entered source -> set Local AED from it directly (3.6725).
        rowData.localAmountAed = $scope.soLocalAmtAed(rowData.tcAmount, rowData.bcAmount, rowData.currency);
        $scope.calculateSupplierTotalAmountForIA();
    }

    $scope.calculateSupplierTCAmountForIA = function(rowData) {
        rowData.tcAmount = (parseFloat(rowData.bcAmount) * parseFloat(rowData.exchangeRate)).toFixed(2);
        // BC is the entered source -> set Local AED from it directly (3.6725).
        rowData.localAmountAed = $scope.soLocalAmtAed(rowData.tcAmount, rowData.bcAmount, rowData.currency);
        $scope.calculateSupplierTotalAmountForIA();
    }

    $scope.cancel = function() {
        $state.go("app.finance.transaction.setoffEntry");
    }

    $scope.calculatePayerTotalAmountForIA = function() {
        debugger;
        $scope.totalPayerBCAmount = 0.0;
        $scope.totalPayerfilBCAmount = 0.0;
        $scope.totalPayerfildisBCAmount = 0.0;
        $scope.totalPayerfilfreBCAmount = 0.0;
        $scope.totalPayerTCAmount = 0.0;
        angular.forEach($scope.pendingPayerInvoices, function(row, index) {
            var check = row.select;
            if (check == true) {
                $scope.totalPayerBCAmount = (parseFloat($scope.totalPayerBCAmount) + parseFloat(row.paidBCAmount)).toFixed(2);
                $scope.totalPayerTCAmount = (parseFloat($scope.totalPayerTCAmount) + parseFloat(row.paidTCAmount)).toFixed(2);
               // $scope.totalPayerfilBCAmount = parseFloat($scope.totalPayerfilBCAmount) + parseFloat(row.paidBCAmount);
               // $scope.totalPayerfildisBCAmount = parseFloat($scope.totalPayerfildisBCAmount) + parseFloat(row.paidBCAmount);
            } else {

            }
        });
        
        angular.forEach($scope.pendingPayerInvoicesfil, function(row, index) {
            var check = row.select;
            if (check == true) {
        
                $scope.totalPayerfilBCAmount = parseFloat($scope.totalPayerfilBCAmount) + parseFloat(row.paidBCAmount);
              //  $scope.totalPayerfildisBCAmount = parseFloat($scope.totalPayerfildisBCAmount) + parseFloat(row.paidBCAmount);
            } else {

            }
        });
        
        angular.forEach($scope.pendingPayerInvoicesfildis, function(row, index) {
            var check = row.select;
            if (check == true) {
        
              //  $scope.totalPayerfilBCAmount = parseFloat($scope.totalPayerfilBCAmount) + parseFloat(row.paidBCAmount);
                $scope.totalPayerfildisBCAmount = parseFloat($scope.totalPayerfildisBCAmount) + parseFloat(row.paidBCAmount);
            } else {

            }
        });
        
        angular.forEach($scope.pendingPayerInvoicesfre, function(row, index) {
            var check = row.select;
            if (check == true) {
        
              //  $scope.totalPayerfilBCAmount = parseFloat($scope.totalPayerfilBCAmount) + parseFloat(row.paidBCAmount);
                $scope.totalPayerfilfreBCAmount = parseFloat($scope.totalPayerfilfreBCAmount) + parseFloat(row.paidBCAmount);
            } else {

            }
        });

      //  $scope.totalPayerBCAmount = ($scope.totalPayerBCAmount - parseFloat($scope.objSetOff.payerDisputedRevenue)).toFixed(2);
        $scope.totalPayerfilBCAmount = ($scope.totalPayerfilBCAmount + parseFloat($scope.objSetOff.payerDisputedRevenue)).toFixed(2);
        $scope.totalPayerfildisBCAmount = ($scope.totalPayerfildisBCAmount - parseFloat($scope.objSetOff.payerDisputedRevenue)).toFixed(2);
        $scope.totalPayerfilfreBCAmount = ($scope.totalPayerfilfreBCAmount - parseFloat($scope.objSetOff.payerDisputedRevenue)).toFixed(2);


    }        

    $scope.calculateSupplierTotalAmountForIA = function() {
        debugger;
        $scope.totalSupplierBCAmount = 0.0;
        $scope.totalSupplierTCAmount = 0.0;
        angular.forEach($scope.pendingSupplierInvoices, function(row, index) {
            debugger;
            var check = row.select;
            if (check == true) {
                $scope.totalSupplierBCAmount = parseFloat($scope.totalSupplierBCAmount) + parseFloat(row.bcAmount);
                $scope.totalSupplierTCAmount = (parseFloat($scope.totalSupplierTCAmount) + parseFloat(row.tcAmount)).toFixed(2);
            } else {

            }
        });

        $scope.totalSupplierBCAmount = ($scope.totalSupplierBCAmount + parseFloat($scope.objSetOff.supplierDisputedRevenue)).toFixed(2);
    }
    var saveCnt =0;
    $scope.setOff = function(tableList) {
 saveCnt = saveCnt +1;
        
        if(saveCnt == 1){
        if ($scope.objSetOff.payerCode != '' && $scope.objSetOff.supplierCode != '') {
            if ($scope.totalSupplierBCAmount == $scope.totalPayerBCAmount) {
                var isFlag = true;
                $scope.tablePayerrow = [];
                $scope.tablePayerfilrow = [];
                $scope.tablePayerfildisrow = [];
                $scope.tablePayerfilfrerow = [];
                angular.forEach($scope.pendingPayerInvoices, function(row, index) {
                    if (isFlag) {
                        var check = row.select;
                        if (check == true) {
                            if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                                isFlag = false;
                                logger.logError("Amount should be greater than 0 for selected row ");
                            } else {
                                isFlag = true;
                                $scope.tablePayerrow.push(row);
                            }
                        }
                    }

                });
                
                angular.forEach($scope.pendingPayerInvoicesfil, function(row, index) {
                    if (isFlag) {
                        var check = row.select;
                        if (check == true) {
                            if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                                isFlag = false;
                                logger.logError("Amount should be greater than 0 for selected row ");
                            } else {
                                isFlag = true;
                                $scope.tablePayerfilrow.push(row);
                            }
                        }
                    }

                });
                
                angular.forEach($scope.pendingPayerInvoicesfildis, function(row, index) {
                    if (isFlag) {
                        var check = row.select;
                        if (check == true) {
                            if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                                isFlag = false;
                                logger.logError("Amount should be greater than 0 for selected row ");
                            } else {
                                isFlag = true;
                                $scope.tablePayerfildisrow.push(row);
                            }
                        }
                    }

                });
                
                angular.forEach($scope.pendingPayerInvoicesfre, function(row, index) {
                    if (isFlag) {
                        var check = row.select;
                        if (check == true) {
                            if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                                isFlag = false;
                                logger.logError("Amount should be greater than 0 for selected row ");
                            } else {
                                isFlag = true;
                                $scope.tablePayerfilfrerow.push(row);
                            }
                        }
                    }

                });

                var isSupplierFlag = true;
                $scope.tableSupplierrow = [];
                angular.forEach($scope.pendingSupplierInvoices, function(row, index) {
                    if (isSupplierFlag) {
                        var check = row.select;
                        if (check == true) {
                            if (row.bcAmount == 0 || row.bcAmount == null) {
                                isSupplierFlag = false;
                                logger.logError("Amount should be greater than 0 for selected row ");
                            } else {
                                isSupplierFlag = true;
                                $scope.tableSupplierrow.push(row);
                            }
                        }
                    }
                });

                if (isSupplierFlag && isFlag) {
                    $scope.objSetOff.payerInvoiceList = $scope.tablePayerrow;
                    $scope.objSetOff.supplierInvoiceList = $scope.tableSupplierrow;
                    $scope.objSetOff.payerfilInvoiceList = $scope.tablePayerfilrow;
                    $scope.objSetOff.payerfildisInvoiceList = $scope.tablePayerfildisrow;
                    $scope.objSetOff.payerfilfreInvoiceList = $scope.tablePayerfilfrerow;
                    console.log($scope.objSetOff);

                    if ($scope.objSetOff.supplierDisputedRevenue != 0) {
                        debugger;
                        if ($scope.objSetOff.supplierCode == '' && $scope.objSetOff.accountCode == '') {
                            logger.logError("Please select Account head");
                        } else {
                            if ($scope.objSetOff.payerInvoiceList.length > 0) {
                                $http.post('app/cashbankreceipt/setOffSupplierPayerInvoicesNew', $scope.objSetOff).success(function(datas) {
                                  
                                    
                                  
                                    
                                    if (datas.success == true) {
                                        var voucherNo = $stateParams.voucherNo;

                                        datas.code = datas.sReceiptCode;
                                        if ($scope.files.length > 0) {

                                            angular.forEach($scope.files, function(files, index) {
                                                var frmData = new FormData();
                                                frmData.append("file", files);
                                                frmData.append("quotation", datas.code);
                                                $.ajax({
                                                    type : "POST",
                                                    url : "app/Quotation/saveuploadfile",
                                                    data : frmData,
                                                    contentType : false,
                                                    processData : false,
                                                    success : function(result) {
                                                       // logger.logSuccess("Created successfully!");
                                                        $state.go("app.finance.transaction.setoffEntry");
                                                    }
                                                });
                                            });

                                        }
                                        logger.logSuccess("Saved successfully");
                                        $scope.objbtn=false;
                                        $state.go("app.finance.transaction.setoffEntry");
                                    } else if(datas.sErrorMessage!=''){
                                        logger.logError(datas.sErrorMessage);
                                    }else {
                                        logger.logError("Unable to save.Please try again ");
                                        $scope.objbtn=false;
                                    }
                                }).error(function(datas) {
                                });
                            } else {
                                $scope.objbtn=false;
                                logger.logError("Please select atleast one row from payer list!...");
                            }
                        }
                    } else {
                    	
                    
                    	
                    	
                        if ($scope.objSetOff.payerInvoiceList.length > 0 && $scope.objSetOff.supplierInvoiceList.length > 0) {
                            $http.post('app/cashbankreceipt/setOffSupplierPayerInvoicesNew', $scope.objSetOff).success(function(datas) {
                               
                                if (datas.success == true) {
                                    
                                    
                                    datas.code = datas.sReceiptCode;
                                    if ($scope.files.length > 0) {

                                        angular.forEach($scope.files, function(files, index) {
                                            var frmData = new FormData();
                                            frmData.append("file", files);
                                            frmData.append("quotation", datas.code);
                                            $.ajax({
                                                type : "POST",
                                                url : "app/Quotation/saveuploadfile",
                                                data : frmData,
                                                contentType : false,
                                                processData : false,
                                                success : function(result) {
                                                   // logger.logSuccess("Created successfully!");
                                                    $state.go("app.finance.transaction.setoffEntry");
                                                }
                                            });
                                        });

                                    }
                                    logger.logSuccess("Saved successfully");
                                    $state.go("app.finance.transaction.setoffEntry");
                                } else if(datas.sErrorMessage!=''){
                                    logger.logError(datas.sErrorMessage);
                                }else {
                                    logger.logError("Unable to save.Please try again ");
                                }
                            }).error(function(datas) {
                            });
                        } else {
                            logger.logError("Please select atleast one row from both list !...");
                        }
                    }

                }
            } else {
                logger.logError("Total amount should match !...");
            }
        } else if($scope.objSetOff.payerCodefil != '' && $scope.objSetOff.supplierCode == ''){
        	 if (($scope.totalPayerfilBCAmount == $scope.totalPayerBCAmount) || ($scope.totalSupplierBCAmount == $scope.totalPayerBCAmount) || ($scope.totalPayerfildisBCAmount == $scope.totalPayerBCAmount)) {
                 var isFlag = true;
                 $scope.tablePayerrow = [];
                 $scope.tablePayerfilrow = [];
                 $scope.tablePayerfildisrow= [];
                 $scope.tablePayerfilfrerow = [];
           	angular.forEach($scope.pendingPayerInvoices, function(row, index) {
                if (isFlag) {
                    var check = row.select;
                    if (check == true) {
                        if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                            isFlag = false;
                            logger.logError("Amount should be greater than 0 for selected row ");
                        } else {
                            isFlag = true;
                            $scope.tablePayerrow.push(row);
                        }
                    }
                }

            });
            
            angular.forEach($scope.pendingPayerInvoicesfil, function(row, index) {
                if (isFlag) {
                    var check = row.select;
                    if (check == true) {
                        if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                            isFlag = false;
                            logger.logError("Amount should be greater than 0 for selected row ");
                        } else {
                            isFlag = true;
                            $scope.tablePayerfilrow.push(row);
                        }
                    }
                }

            });
        	
            angular.forEach($scope.pendingPayerInvoicesfildis, function(row, index) {
                if (isFlag) {
                    var check = row.select;
                    if (check == true) {
                        if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                            isFlag = false;
                            logger.logError("Amount should be greater than 0 for selected row ");
                        } else {
                            isFlag = true;
                            $scope.tablePayerfildisrow.push(row);
                        }
                    }
                }

            });
        	
            angular.forEach($scope.pendingPayerInvoicesfre, function(row, index) {
                if (isFlag) {
                    var check = row.select;
                    if (check == true) {
                        if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                            isFlag = false;
                            logger.logError("Amount should be greater than 0 for selected row ");
                        } else {
                            isFlag = true;
                            $scope.tablePayerfilfrerow.push(row);
                        }
                    }
                }

            });
  
        	
        	
            $scope.objSetOff.payerInvoiceList = $scope.tablePayerrow;
			 $scope.objSetOff.payerfilInvoiceList = $scope.tablePayerfilrow;
			 $scope.objSetOff.payerfildisInvoiceList = $scope.tablePayerfildisrow;
			 $scope.objSetOff.payerfilfreInvoiceList = $scope.tablePayerfilfrerow;
			 

            if ($scope.objSetOff.payerInvoiceList.length > 0 && $scope.objSetOff.payerfilInvoiceList.length > 0) {
                $http.post('app/cashbankreceipt/setOffSupplierPayerInvoicesNew', $scope.objSetOff).success(function(datas) {
                  
                    
                  
                    
                    if (datas.success == true) {
                        var voucherNo = $stateParams.voucherNo;

                        datas.code = datas.sReceiptCode;
                        if ($scope.files.length > 0) {

                            angular.forEach($scope.files, function(files, index) {
                                var frmData = new FormData();
                                frmData.append("file", files);
                                frmData.append("quotation", datas.code);
                                $.ajax({
                                    type : "POST",
                                    url : "app/Quotation/saveuploadfile",
                                    data : frmData,
                                    contentType : false,
                                    processData : false,
                                    success : function(result) {
                                       // logger.logSuccess("Created successfully!");
                                        $state.go("app.finance.transaction.setoffEntry");
                                    }
                                });
                            });

                        }
                        logger.logSuccess("Saved successfully");
                        $scope.objbtn=false;
                        $state.go("app.finance.transaction.setoffEntry");
                    } else if(datas.sErrorMessage!=''){
                        logger.logError(datas.sErrorMessage);
                    }else {
                        logger.logError("Unable to save.Please try again ");
                        $scope.objbtn=false;
                    }
                }).error(function(datas) {
                });
            } else {
                $scope.objbtn=false;
                logger.logError("Please select atleast one row from payer list!...");
            }
       
        	 } else {
                 logger.logError("Total amount should match !...");
             }
        	
        }else if($scope.objSetOff.payerCode != '' && $scope.objSetOff.payerCodefildis != ''){
       	 if (($scope.totalPayerfilBCAmount == $scope.totalPayerBCAmount) || ($scope.totalSupplierBCAmount == $scope.totalPayerBCAmount) || ($scope.totalPayerfildisBCAmount == $scope.totalPayerBCAmount)) {

        	var isFlag = true;
        	$scope.tablePayerrow = [];
            $scope.tablePayerfilrow = [];
            $scope.tablePayerfildisrow= [];
      	angular.forEach($scope.pendingPayerInvoices, function(row, index) {
           if (isFlag) {
               var check = row.select;
               if (check == true) {
                   if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                       isFlag = false;
                       logger.logError("Amount should be greater than 0 for selected row ");
                   } else {
                       isFlag = true;
                       $scope.tablePayerrow.push(row);
                   }
               }
           }

       });
       
       angular.forEach($scope.pendingPayerInvoicesfil, function(row, index) {
           if (isFlag) {
               var check = row.select;
               if (check == true) {
                   if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                       isFlag = false;
                       logger.logError("Amount should be greater than 0 for selected row ");
                   } else {
                       isFlag = true;
                       $scope.tablePayerfilrow.push(row);
                   }
               }
           }

       });
   	
       angular.forEach($scope.pendingPayerInvoicesfildis, function(row, index) {
           if (isFlag) {
               var check = row.select;
               if (check == true) {
                   if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                       isFlag = false;
                       logger.logError("Amount should be greater than 0 for selected row ");
                   } else {
                       isFlag = true;
                       $scope.tablePayerfildisrow.push(row);
                   }
               }
           }

       });
   	

   	
   	
       $scope.objSetOff.payerInvoiceList = $scope.tablePayerrow;
		 $scope.objSetOff.payerfilInvoiceList = $scope.tablePayerfilrow;
		 $scope.objSetOff.payerfildisInvoiceList = $scope.tablePayerfildisrow;
		 

 
       if ($scope.objSetOff.payerInvoiceList.length > 0 && $scope.objSetOff.payerfildisInvoiceList.length > 0) {
           $http.post('app/cashbankreceipt/setOffSupplierPayerInvoicesNew', $scope.objSetOff).success(function(datas) {
             
               
             
               
               if (datas.success == true) {
                   var voucherNo = $stateParams.voucherNo;

                   datas.code = datas.sReceiptCode;
                   if ($scope.files.length > 0) {

                       angular.forEach($scope.files, function(files, index) {
                           var frmData = new FormData();
                           frmData.append("file", files);
                           frmData.append("quotation", datas.code);
                           $.ajax({
                               type : "POST",
                               url : "app/Quotation/saveuploadfile",
                               data : frmData,
                               contentType : false,
                               processData : false,
                               success : function(result) {
                                  // logger.logSuccess("Created successfully!");
                                   $state.go("app.finance.transaction.setoffEntry");
                               }
                           });
                       });

                   }
                   logger.logSuccess("Saved successfully");
                   $scope.objbtn=false;
                   $state.go("app.finance.transaction.setoffEntry");
               } else if(datas.sErrorMessage!=''){
                   logger.logError(datas.sErrorMessage);
               }else {
                   logger.logError("Unable to save.Please try again ");
                   $scope.objbtn=false;
               }
           }).error(function(datas) {
           });
       } else {
           $scope.objbtn=false;
           logger.logError("Please select atleast one row from payer list!...");
       }
       
       	 } else {
             logger.logError("Total amount should match !...");
         }
        	
        }
        else if($scope.objSetOff.payerCode != '' && $scope.objSetOff.payerCodefilfre != ''){
          	 if (($scope.totalPayerfilBCAmount == $scope.totalPayerBCAmount) || ($scope.totalSupplierBCAmount == $scope.totalPayerBCAmount) || ($scope.totalPayerfilfreBCAmount == $scope.totalPayerBCAmount)) {

           	var isFlag = true;
           	$scope.tablePayerrow = [];
               $scope.tablePayerfilrow = [];
               $scope.tablePayerfildisrow= [];
               $scope.tablePayerfilfrerow = [];

         	angular.forEach($scope.pendingPayerInvoices, function(row, index) {
              if (isFlag) {
                  var check = row.select;
                  if (check == true) {
                      if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                          isFlag = false;
                          logger.logError("Amount should be greater than 0 for selected row ");
                      } else {
                          isFlag = true;
                          $scope.tablePayerrow.push(row);
                      }
                  }
              }

          });
          
          angular.forEach($scope.pendingPayerInvoicesfil, function(row, index) {
              if (isFlag) {
                  var check = row.select;
                  if (check == true) {
                      if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                          isFlag = false;
                          logger.logError("Amount should be greater than 0 for selected row ");
                      } else {
                          isFlag = true;
                          $scope.tablePayerfilrow.push(row);
                      }
                  }
              }

          });
      	
          angular.forEach($scope.pendingPayerInvoicesfildis, function(row, index) {
              if (isFlag) {
                  var check = row.select;
                  if (check == true) {
                      if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                          isFlag = false;
                          logger.logError("Amount should be greater than 0 for selected row ");
                      } else {
                          isFlag = true;
                          $scope.tablePayerfildisrow.push(row);
                      }
                  }
              }

          });
      	
          angular.forEach($scope.pendingPayerInvoicesfre, function(row, index) {
              if (isFlag) {
                  var check = row.select;
                  if (check == true) {
                      if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                          isFlag = false;
                          logger.logError("Amount should be greater than 0 for selected row ");
                      } else {
                          isFlag = true;
                          $scope.tablePayerfilfrerow.push(row);
                      }
                  }
              }

          });
      	
      	
          $scope.objSetOff.payerInvoiceList = $scope.tablePayerrow;
   		 $scope.objSetOff.payerfilInvoiceList = $scope.tablePayerfilrow;
   		 $scope.objSetOff.payerfildisInvoiceList = $scope.tablePayerfildisrow;
		 $scope.objSetOff.payerfilfreInvoiceList = $scope.tablePayerfilfrerow;

    
          if ($scope.objSetOff.payerInvoiceList.length > 0 && $scope.objSetOff.payerfilfreInvoiceList.length > 0) {
              $http.post('app/cashbankreceipt/setOffSupplierPayerInvoicesNew', $scope.objSetOff).success(function(datas) {
                
                  
                
                  
                  if (datas.success == true) {
                      var voucherNo = $stateParams.voucherNo;

                      datas.code = datas.sReceiptCode;
                      if ($scope.files.length > 0) {

                          angular.forEach($scope.files, function(files, index) {
                              var frmData = new FormData();
                              frmData.append("file", files);
                              frmData.append("quotation", datas.code);
                              $.ajax({
                                  type : "POST",
                                  url : "app/Quotation/saveuploadfile",
                                  data : frmData,
                                  contentType : false,
                                  processData : false,
                                  success : function(result) {
                                     // logger.logSuccess("Created successfully!");
                                      $state.go("app.finance.transaction.setoffEntry");
                                  }
                              });
                          });

                      }
                      logger.logSuccess("Saved successfully");
                      $scope.objbtn=false;
                      $state.go("app.finance.transaction.setoffEntry");
                  } else if(datas.sErrorMessage!=''){
                      logger.logError(datas.sErrorMessage);
                  }else {
                      logger.logError("Unable to save.Please try again ");
                      $scope.objbtn=false;
                  }
              }).error(function(datas) {
              });
          } else {
              $scope.objbtn=false;
              logger.logError("Please select atleast one row from payer list!...");
          }
          
          	 } else {
                logger.logError("Total amount should match !...");
            }
           	
           }
        else {
            logger.logError("Please select both supplier and payer!..");
        } 
        
        } else{
            logger.logError("Please wait, Already save button has clicked.");
        }
        
    }

});

app.controller('setOffViewCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $stateParams,$timeout ) {

    var voucherNo = $stateParams.voucherNo;
  $scope.viewInvoiceHeader = {
            
            files : [] 
 
    };
    console.log(voucherNo);
    $http.get('app/cashbankreceipt/getSetOffView?setOff=' + voucherNo).success(function(datas) {
        debugger;
       
        $scope.viewInvoiceHeader.files = datas.fileuploadlist;
        $scope.pendingSupplierInvoices = datas.lSetOffList;
        $scope.pendingPayerInvoices = datas.lContraList1;
        $scope.pendingPayerInvoicesfil=datas.lContraList2;
        $scope.pendingSupplierInvoices.setOffNo = voucherNo;
        $scope.supplierName = datas.supplierCode;
        $scope.payerName = datas.payerCode;
        $scope.payerNameFil=datas.payerNameFil;
        $scope.paytopaydisputedflag=datas.paytopaydis;
        $scope.paytopayfreightflag=datas.paytopayfre;
        $scope.payerDisputedRevenue = datas.payerDisputedRevenue;
        $scope.supplierDisputedRevenue = datas.supplierDisputedRevenue;
        $scope.accountCode = datas.accountCode;
        $scope.totalPayerBCAmount = 0.0;
        $scope.totalPayerfilBCAmount = 0.0;
        $scope.totalPayerfildisBCAmount = 0.0;
        $scope.totalPayerTCAmount = 0.0;
        $scope.totalSupplierBCAmount = 0.0;
        $scope.totalSupplierTCAmount = 0.0;
        $scope.paytopayflag=true;
        $scope.paytosupflag=true;
        angular.forEach($scope.pendingPayerInvoices, function(row, index) {
            $scope.totalPayerBCAmount = parseFloat($scope.totalPayerBCAmount) + parseFloat(row.bcAmount);
            $scope.totalPayerTCAmount = (parseFloat($scope.totalPayerTCAmount) + parseFloat(row.tcAmount));
        });
        $scope.totalPayerBCAmount = ($scope.totalPayerBCAmount - parseFloat($scope.payerDisputedRevenue)).toFixed(2);
        
        angular.forEach($scope.pendingPayerInvoicesfil, function(row, index) {
            $scope.totalPayerfilBCAmount = parseFloat($scope.totalPayerfilBCAmount) + parseFloat(row.bcAmount);
            $scope.totalPayerTCAmount = (parseFloat($scope.totalPayerTCAmount) + parseFloat(row.tcAmount));
            $scope.totalPayerfildisBCAmount= parseFloat($scope.totalPayerfildisBCAmount) + parseFloat(row.bcAmount);
        });
        $scope.totalPayerfilBCAmount = ($scope.totalPayerfilBCAmount - parseFloat($scope.payerDisputedRevenue)).toFixed(2);
        $scope.totalPayerfildisBCAmount = ($scope.totalPayerfildisBCAmount - parseFloat($scope.payerDisputedRevenue)).toFixed(2);
        angular.forEach($scope.pendingSupplierInvoices, function(row, index) {
            $scope.totalSupplierBCAmount = parseFloat($scope.totalSupplierBCAmount) + parseFloat(row.bcAmount);
            $scope.totalSupplierTCAmount = (parseFloat($scope.totalSupplierTCAmount) + parseFloat(row.tcAmount));
        });

        $scope.totalSupplierBCAmount = ($scope.totalSupplierBCAmount + parseFloat($scope.supplierDisputedRevenue)).toFixed(2);
    }).error(function(datas) {
    });

    $scope.cancel = function() {
        $state.go("app.finance.transaction.setoffEntry");
    }
    
    $scope.downloadNewFile = function(id) {
        debugger
        
        
        $timeout(function(){ $("#tbnewExport"+id).simulateClick('click')},100);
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
    
    $scope.printSetOff = function(setOffNo) {
        var url = 'app/cashbankreceipt/printSetOff?setOffNo=' + setOffNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    }

});
