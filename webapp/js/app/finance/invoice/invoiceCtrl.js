'use strict';
app.controller('invoiceController', function($scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog, $modal, $controller) {

    $scope.offsetCount = 0;
    $scope.limitCount = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.vesselList = [];
    $scope.customerList = [];
    $scope.voyageList = [];
    $scope.portList = [];
    $scope.itemsByPage = 150;
    $scope.showEmptyLabel = false;
    $scope.FusrId = $("#userId").val();
    $scope.invView={
            selAll : false
    }
    $scope.invoiceViewHeader = {
        vesselid : '',
        vessel : '',
        voyageCode : '',
        pol : '',
        pod : '',
        quationNo : '',
        mloCode : '',
        invoiceNo : '',
        invoiceDate:'',
        sectorId :'',
        bargeVoyage :'',
        fromDate: '', 
        toDate: ''
    };

    
    $('#invoice_date').datetimepicker({
        format : 'DD/MM/YYYY'
    });
  
    
    $scope.formreset = function() {

        $scope.invoiceViewHeader = {
            vesselid : '',
            vessel : '',
            voyageCode : '',
            pol : '',
            pod : '',
            quationNo : '',
            mloCode : '',
            invoiceNo : '',
            payerCode : '',
            invoiceDate:'',
            containerNo :'',
            bargeVoyage :'',
            fromDate: '', 
            toDate: ''
        };
        $scope.searchInvoiceDtl();
    }; 

    $scope.vesselObj = new Object();
    $scope.fileName="";
    $scope.add = function() {
//        $state.go('app.finance.invoice.invoiceadd');
    }

    $scope.view = function(invoiceNo) {
        $state.go('app.finance.invoice.viewinvoice', ({
            'invoiceNo' : invoiceNo
        }));
    }

    $http.get('app/commonUtility/getVesselList').success(function(datas) {
        $scope.vesselList = datas;
    }).error(function(datas) {
    });
    
    $http.get('app/commonUtility/getBargeVoyageList').success(function(datas) {
        $scope.bargeVoyageList = datas;
    }).error(function(datas) {
    });
    
    
    
    $scope.exportExcel=function(){
//        debugger;
        //$scope.invoiceViewHeader.invoiceDate = $('#invoice_date').val();
     
      
        //if($scope.invoiceViewHeader.invoiceDate !=''){
//		if (($scope.invoiceViewHeader.voyageCode != null && $scope.invoiceViewHeader.voyageCode != '' && $scope.invoiceViewHeader.voyageCode != undefined) || 
//			($scope.invoiceViewHeader.mloCode != null && $scope.invoiceViewHeader.mloCode != '' && $scope.invoiceViewHeader.mloCode != undefined) || 
//			($scope.invoiceViewHeader.invoiceNo != null && $scope.invoiceViewHeader.invoiceNo != '' && $scope.invoiceViewHeader.invoiceNo != undefined) || 
//			($scope.invoiceViewHeader.payerCode != null && $scope.invoiceViewHeader.payerCode != '' && $scope.invoiceViewHeader.payerCode != undefined) || 
//			($scope.invoiceViewHeader.fromDate != null && $scope.invoiceViewHeader.fromDate != '') || // ADDED
//	        ($scope.invoiceViewHeader.toDate != null && $scope.invoiceViewHeader.toDate != '') || 
//			($scope.invoiceViewHeader.invoiceDate != null && $scope.invoiceViewHeader.invoiceDate != '' && $scope.invoiceViewHeader.invoiceDate != undefined)) {
            $http.post('app/invoice/exportExcel', $scope.invoiceViewHeader).success(function(data) {
                if(data){
//                    debugger;
                    $("#TBExport").bind('click', function() {
                    });
                    $('#TBExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
//		} else {
//             logger.logError("Please fill any one Mandatory (*) field");
//		}
      /*  }else{
           if($scope.invoiceViewHeader.invoiceDate =='')
                logger.logError("Please select valid date range");
        }*/
    
    }
        
//  $scope.downloadInvoice = function (invoiceNo, selection) {
//	    fetch('app/invoice/download'+'?invoiceno=' +invoiceNo+ '&selectedDropDown=' + selection)
//	    .then(res => res.text())        // Get HTML content (not binary PDF!)
//	    .then(html => {
//	        const div = document.createElement('div');
//	        div.innerHTML = html;
//	        document.body.appendChild(div);
//
//	        const options = {
//	            margin: 10,
//	            filename: 'invoice.pdf',
//	            image: { type: 'jpeg', quality: 0.98 },
//	            html2canvas: { scale: 2, useCORS: true },
//	            jsPDF: { unit: 'mm', format: 'a3', orientation: 'portrait' }
//	        };
//
//	        html2pdf().set(options).from(div).save();
//	        document.body.removeChild(div);
//	    });
//	};
    
    $scope.downloadInvoice = function (invoiceNo, selection) {
        fetch('app/invoice/download' + '?invoiceno=' + invoiceNo + '&selectedDropDown=' + selection)
        .then(res => res.text())
        .then(html => {
            const div = document.createElement('div');
            div.innerHTML = html;
            div.style.padding = '0';            
            div.style.margin = '0';             
            document.body.appendChild(div);

            const options = {
                      
                filename: invoiceNo +"_" + selection +'_.pdf',
                image: { type: 'jpeg', quality: 0.98 },
                html2canvas: { scale: 1, useCORS: true },
                jsPDF: {
                    unit: 'mm',
                    format: 'a3',
                    orientation: 'portrait'
                },
                pagebreak: { mode: ['css', 'legacy'] } 
            };

            html2pdf().set(options).from(div).save().then(() => {
                document.body.removeChild(div);
            });
        });
    };


    
    
    $scope.exportExcel_jsn=function(){
//      debugger;
      //$scope.invoiceViewHeader.invoiceDate = $('#invoice_date').val();
   
    
      //if($scope.invoiceViewHeader.invoiceDate !=''){
	if (($scope.invoiceViewHeader.voyageCode != null && $scope.invoiceViewHeader.voyageCode != '' && $scope.invoiceViewHeader.voyageCode != undefined) || 
			($scope.invoiceViewHeader.mloCode != null && $scope.invoiceViewHeader.mloCode != '' && $scope.invoiceViewHeader.mloCode != undefined) || 
			($scope.invoiceViewHeader.invoiceNo != null && $scope.invoiceViewHeader.invoiceNo != '' && $scope.invoiceViewHeader.invoiceNo != undefined) || 
			($scope.invoiceViewHeader.payerCode != null && $scope.invoiceViewHeader.payerCode != '' && $scope.invoiceViewHeader.payerCode != undefined) || 
			($scope.invoiceViewHeader.invoiceDate != null && $scope.invoiceViewHeader.invoiceDate != '' && $scope.invoiceViewHeader.invoiceDate != undefined)) {
          $http.post('app/invoice/exportExcel685', $scope.invoiceViewHeader).success(function(data) {
              if(data){
//                  debugger;
                  $("#TBExport").bind('click', function() {
                  });
                  $('#TBExport').simulateClick('click');
                  logger.logSuccess("Exported successfully!");
              }else{
                  logger.logSuccess("Failed to export");
              }
              
          }).error(function(data) {
              logger.logError("Error Please Try Again");
          });
		} else {
             logger.logError("Please fill any one Mandatory (*) field");
		}
    /*  }else{
         if($scope.invoiceViewHeader.invoiceDate =='')
              logger.logError("Please select valid date range");
      }*/
  
  }
    
    
    
    $scope.getTranslationListUtil = function() {
        var url = 'app/invoice/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            console.log($scope.payerList);
            $scope.vesselList = data.vesselList;
            $scope.payerList = data.payerList;

            console.log("$scope.payerList");
            console.log($scope.payerList);
            $scope.customerList = data.customerList;
            console.log("data loaded")
            console.log(data.invoiceBean)
 
            if (data.success == true && !utilsService.isUndefinedOrNull(data.invoiceBean)) {
                console.log("load record")
                console.log(data.invoiceBean)
                angular.forEach(data.invoiceBean, function(row, index) {
                    data.invoiceBean[index].printList = "both";
                    if(data.invoiceBean[index].otherbl != null && data.invoiceBean[index].otherbl != ''){
                    data.invoiceBean[index].blno = data.invoiceBean[index].blno+','+data.invoiceBean[index].otherbl;
                    }
                });

                $scope.rowCollection = $scope.rowCollection.concat(data.invoiceBean);
            } else {
                logger.logError("No Records Found");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getTranslationListUtil();

    $scope.$watch('invoiceViewHeader.vesselid', function(newValue, oldValue) {
        $scope.invoiceViewHeader.voyageCode = '';
        if ($scope.invoiceViewHeader.vesselid != '') {
            $scope.invoiceViewHeader.vessel = $scope.vesselObj.text;
            $http.get('app/commonUtility/voyageList?vesselCode='+$scope.invoiceViewHeader.vesselid).success(function(data) {
                $scope.voyageList = data;
            });
        } else {
            $scope.invoiceViewHeader.vessel = '';
        }
    })

    $scope.$watch('invoiceViewHeader.voyageCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/PHCInvoice/getPort?voyageCode=' + newValue).success(function(datas) {
                if (datas.length > 0) {
                    $scope.portList = datas;
                }
            }).error(function(data) {
            });
        } else {
            //$scope.voyageList = [];
        }
    });

    /**
     * Print Invoice On Entering Number
     */

    $scope.printInvoice = function(printinvoicevalue, selection, index) {
        if (utilsService.isUndefinedOrNull(selection)) {
            logger.logError("Please select Drop down");
        } else if (utilsService.isUndefinedOrNull(printinvoicevalue)) {
            logger.logError("Please Enter Invoice Number");
        } else {
            var url = 'app/invoice/print?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();

        }

    };  
    
    $scope.printInvoicewithReference = function(printinvoicevalue, selection, index) {
        if (utilsService.isUndefinedOrNull(selection)) {
            logger.logError("Please select Drop down");
        } else if (utilsService.isUndefinedOrNull(printinvoicevalue)) {
            logger.logError("Please Enter Invoice Number");
        } else {
            console.log("Invoice view Print");
            var url = 'app/invoice/printwithReference?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }

    };

    /**
     * Print Invoice On Action
     */
    $scope.clickInvoiceFunction = function(printinvoicevalue, selection, index) {
        $scope.printInvoice(printinvoicevalue, selection, index);
    }
    
    $scope.clickInvoiceFunctionwithReference = function(printinvoicevalue, selection, index) {
        $scope.printInvoicewithReference(printinvoicevalue, selection, index);
    }

    /* E-mail */
    $scope.exchangeRate = 3.67;

    $scope.clickInvoiceMail = function(invoiceNo, selection) {

        // ngDialog.close();
        ngDialog.open({
            template : 'invoiceMail',
            scope : $scope,
            controller : $controller('invoiceMailCtrl', {
                $scope : $scope,
                data : {
                    "invoice" : invoiceNo,
                    "selection" : selection
                }
            /* selectedDropDown:selection */
            })
        });
    };

    /* Delete Invoice */

    $scope.deleteInvoice = function(invoiceNo) {
        // ngDialog.close();
        ngDialog.open({
            template : 'invoiceDeleteModal',
            scope : $scope,
            controller : $controller('invoiceDeleteCtrl', {
                $scope : $scope,
                sInvoiceNo : invoiceNo
            })
        });
    };

    /* Reverse Invoice */

    $scope.reverseInvoiceView = function(invoiceNo) {
        $location.path("/invoice/invoiceReverseView/" + invoiceNo);
    };

    /**
     * If needs only one value use this method in checkbox
     */
    $scope.selection = "";
    $scope.clickInvoice = function clickInvoice(printinvoicevalue) {
        var idx = $scope.selection.indexOf(printinvoicevalue);
        if (idx > -1) {
            $scope.selection = "";
        } else {
            $scope.selection = printinvoicevalue;
        }
        $scope.getFullinvoiveNo = $scope.selection;
    };

    $scope.printInvoiceAll = function printInvoiceAll() {

        var checking = $scope.getFullinvoiveNo;
        if (utilsService.isUndefinedOrNull(checking)) {
            logger.logError("Please Check Invoice ");
        } else {
            var url = 'app/invoice/print?invoiceno=' + checking + '&';
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }
    };

    $scope.searchInvoiceDtl = function() {
        console.log(" $scope.invoiceViewHeader")
        console.log($scope.invoiceViewHeader)
//		if (($scope.invoiceViewHeader.voyageCode != null && $scope.invoiceViewHeader.voyageCode != '' && $scope.invoiceViewHeader.voyageCode != undefined) || 
//			($scope.invoiceViewHeader.mloCode != null && $scope.invoiceViewHeader.mloCode != '' && $scope.invoiceViewHeader.mloCode != undefined) || 
//			($scope.invoiceViewHeader.invoiceNo != null && $scope.invoiceViewHeader.invoiceNo != '' && $scope.invoiceViewHeader.invoiceNo != undefined) || 
//			($scope.invoiceViewHeader.payerCode != null && $scope.invoiceViewHeader.payerCode != '' && $scope.invoiceViewHeader.payerCode != undefined) || 
//			($scope.invoiceViewHeader.invoiceDate != null && $scope.invoiceViewHeader.invoiceDate != '' && $scope.invoiceViewHeader.invoiceDate != undefined) ||
//			($scope.invoiceViewHeader.fromDate != null && $scope.invoiceViewHeader.fromDate != '') || 
//	        ($scope.invoiceViewHeader.toDate != null && $scope.invoiceViewHeader.toDate != '') ||
//			($scope.invoiceViewHeader.bargeVoyage != null && $scope.invoiceViewHeader.bargeVoyage != '' && $scope.invoiceViewHeader.bargeVoyage != undefined) ) {
        		$scope.rowCollection = [];        		
				$http.post('app/invoice/searchInvoiceDtl', $scope.invoiceViewHeader).success(function(data) {
            		if (data.success == true) {
						angular.forEach(data.invoiceBean, function(row, index) {
							data.invoiceBean[index].printList = "both";
							if (data.invoiceBean[index].otherbl != null && data.invoiceBean[index].otherbl != '') {
								data.invoiceBean[index].blno = data.invoiceBean[index].blno + ',' + data.invoiceBean[index].otherbl;
							}
						});
                	$scope.rowCollection = $scope.rowCollection.concat(data.invoiceBean);
                	console.log($scope.rowCollection)
            		} else {
                		logger.logError("Error Please Try Again");
            		}
        	}).error(function(data) {
            	logger.logError("Error Please Try Again");
        	});
//		} else {
//             logger.logError("Please fill any one Mandatory (*) field");
//		}
    }

    var bulPrint = [];
    $scope.bulkPrint = function(data) {
        
        var invoice = '';
        var len = data.length;
        bulPrint =[];
        for ( var i = 0; i < len; i++) {
            var selBn ={
                    id  : '',
                    text : '',
                }
            var rowData = data[i];
            if (typeof rowData.check == "undefined") {
                rowData["check"] = false;
            }
            if (rowData.check == true) {
                invoice += rowData.invoiceNo + ',';
                selBn.text = rowData.invoiceNo
                bulPrint.push(selBn);
            }
        }
        
        var rsltBean ={
            'invoiceNoList' : bulPrint
        }
//        var url = 'app/invoice/bulkPrint?rsltBean=' + rsltBean + '&selectedDropDown=both';
//        $http.post('app/invoice/bulkPrint?rsltBean=' + rsltBean + '&selectedDropDown=both').success(function(data) {
//            var wnd = window.open(data, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
//            wnd.print();
//        }).error(function(data) {
//            logger.logError("Error Please Try Again");
//        });
        
        var url = 'app/invoice/bulkPrint?invoiceno=' + invoice + '&selectedDropDown=both';
        var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
        // logger.logError("Again");
        // console.log(data);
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
    
    
    
    $scope.sendEDI = function(invoiceNo){
        $("#ediExport"+invoiceNo).attr('href',"");
        $http.get('app/invoice/invoiceHMMEDI?invoiceNo='+invoiceNo).success(function(departureReportResultBean) {
            if (departureReportResultBean.success == true) {
                console.log(departureReportResultBean.fullPath);
              $("#ediExport"+invoiceNo).attr('href',"hmmedi/"+departureReportResultBean.fullPath)
                $("#ediExport"+invoiceNo).bind('click', function() {
                });
                $('#ediExport'+invoiceNo).simulateClick('click');
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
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

//    $scope.viewSelectAll = function(){
//        for(var i =0;i<$scope.rowCollection.length;i++){
//            $scope.rowCollection[i].check =angular.copy(  $scope.invView.selAll);
//        }
//    }
    
    
    
    
    $scope.selectCheckAll=false;
    $scope.right=false;
    $scope.wrong=false;
    
    $scope.viewSelectAll = function () {
        
        if ($scope.invView.selAll) { //add check box
            
            $scope.getpageNum = $rootScope.pagenum;
            
            if($scope.itemsByPage != null){
                $scope.getpageNumCount = $scope.itemsByPage;
            }else{
                $scope.getpageNumCount = 10;
            } 
                
          
            
            if($scope.getpageNum == null  && $scope.getpageNum == undefined){ //add first for 10 rows
                $scope.one = 1-1;
                $scope.ten = (0+$scope.getpageNumCount);
                $scope.wrong=false;
                $scope.right=true;
            }else if($scope.getpageNum == 0){
                $scope.one = 1-1;
                $scope.ten = (0+$scope.getpageNumCount);
                $scope.wrong=false;
                $scope.right=true;
            }else if($scope.getpageNum == 1){
                $scope.one = 1-1;
                $scope.ten = (0+$scope.getpageNumCount);
                $scope.wrong=false;
                $scope.right=true;
            }else{
                $scope.one = ($scope.getpageNum*$scope.getpageNumCount)-$scope.getpageNumCount;
                $scope.ten = $scope.getpageNum*$scope.getpageNumCount;
                $scope.wrong=false;
                $scope.right=true;
            }
            
        }else{  //delete check box
            
            $scope.getpageNum = $rootScope.pagenum;
            if($scope.getpageNum == null  && $scope.getpageNum == undefined){ //delete first for 10 rows
                $scope.one = 1-1;
                $scope.ten = (0+$scope.getpageNumCount);
                $scope.right=false;
                $scope.wrong=true;
            }else if($scope.getpageNum == 0){
                $scope.one = 1-1;
                $scope.ten = (0+$scope.getpageNumCount);
                $scope.right=false;
                $scope.wrong=true;
            }else if($scope.getpageNum == 1){
                $scope.one = 1-1;
                $scope.ten = (0+$scope.getpageNumCount);
                $scope.right=false;
                $scope.wrong=true;
            }else{
                $scope.one = ($scope.getpageNum*$scope.getpageNumCount)-$scope.getpageNumCount;
                $scope.ten = $scope.getpageNum*$scope.getpageNumCount;
                $scope.right=false;
                $scope.wrong=true;
                
            }
        }
        
        if($scope.right==true){  //add Check box
            var len = $scope.rowCollection.length;        
            var fruits = $scope.rowCollection;        
            $scope.citrus = fruits.slice($scope.one, $scope.ten);         
            var citrusLen = $scope.citrus.length;
            for (var k = 0; k < citrusLen; k++) {
                $scope.citrus[k].check = true;
            } 
        }
        
        if($scope.wrong==true){ //delete Check box
            var len = $scope.rowCollection.length;        
            var fruits = $scope.rowCollection;        
            $scope.citrus = fruits.slice($scope.one, $scope.ten);         
            var citrusLen = $scope.citrus.length;
            for (var k = 0; k < citrusLen; k++) {
                $scope.citrus[k].check = false;
            }
        }
        

        }
    
    
});

app.controller('invoiceMailCtrl', function($scope, $http, ngDialog, logger, data) {
    console.log(data.invoice);
    $scope.SendConfirm = function() {
        $http.get('app/invoice/sendMail?invoiceno=' + data.invoice + '&selectedDropDown=' + data.selection).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Mail Sent Successfully!");
                /*
                 * $scope.rowCollection =
                 * $scope.rowCollection.filter(function(obj) { return
                 * obj.voucherNo !== sInvoiceNo; });
                 */
                ngDialog.close();
            } else {
                logger.logError("Mail Not Sent!");
                ngDialog.close();
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }

    $scope.closeDialog = function() {
        ngDialog.close();
    };
});

app.controller('invoiceDeleteCtrl', function($scope, $http, ngDialog, logger, sInvoiceNo) {
    console.log(sInvoiceNo);
    $scope.DeleteConfirm = function() {
        $http.get('app/invoice/delete?invoiceNo=' + sInvoiceNo).success(function(data) {
            console.log(data.success);
            if (data.success == true) {
                logger.logSuccess("Deleted successfully!");
                $scope.rowCollection = $scope.rowCollection.filter(function(obj) {
                    console.log("GH");
                    console.log(obj);
                    return obj.invoiceNo !== sInvoiceNo;
                });
                ngDialog.close();
            } else {
                logger.logError("Unable to Delete");
                logger.logError(data.message);
                ngDialog.close();
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }

    $scope.closeDialog = function() {
        ngDialog.close();
    };
});

app.controller('invoiceReverseCtrl', function($scope, $http, ngDialog, logger, sInvoiceNo, $location) {
    $scope.ReverseConfirm = function() {
        $http.get('app/invoice/reverse?invoiceNo=' + sInvoiceNo).success(function(data) {
            console.log(data.success);
            if (data.success == true) {
                logger.logSuccess("Reversed successfully!");
                ngDialog.close();
                $location.path("/transaction/creditnotehdr/list");
            } else {
                logger.logError("Unable to Reverse");
                ngDialog.close();
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }

    $scope.closeDialog = function() {
        ngDialog.close();
    };
});

app.controller('invoiceViewController', function($stateParams, $scope, $rootScope, $http, $location, logger, utilsService, $state, $window) {

    $scope.viewInvoiceHeader = {
        accountHead : '',
        address1 : '',
        address2 : '',
        aedwords : '',
        agent : '',
        amountaed : '',
        amountusd : '',
        amttotal : '',
        blno : '',
        coBean : '',
        coBeanFlag : '',
        comapnyName : '',
        currency : '',
        customer : '',
        exchangeRate : '',
        faxno : '',
        footeraddr : '',
        footerfaxno : '',
        footermail : '',
        footerphno : '',
        invoiceDate : '',
        invoiceId : '',
        invoiceno : '',
        locationId : '',
        locationName : '',
        lpo : '',
        lpoFlag : '',
        officeName : '',
        officeTelephone : '',
        paymentCenter : '',
        phoneNo : '',
        pod : '',
        pol : '',
        portSeq : '',
        sailingdate : '',
        slNo : '',
        strTotalAED : '',
        strTotalUSD : '',
        surid : '',
        title : '',
        total : '',

    };

    $scope.invoiceViewObj = $stateParams;

    var invoiceNo = $scope.invoiceViewObj.invoiceNo;

    $http.get('app/invoice/view?invoiceNo=' + invoiceNo).success(function(data) {
        if (data.errors.length == 0) {

            $scope.viewInvoiceHeader = data.invoice;

        } else {
            logger.logError("Error Please Try Again");
        }
    });

});

app.controller('singleInvoiceViewController', function($stateParams, $scope, $rootScope, $http, $location, logger, utilsService, $state, $window) {
    $scope.viewInvoiceHeaderDtl = [ {
        slNo : '',
        accountHead : '',
        amountaed : '',
        amountusd : '',
    } ];

    $scope.viewDisable =true;
    $scope.invoiceTable = false;
    $scope.FusrId = $("#userId").val();
    
    $scope.exchangeRate = 3.67;

    var invoiceNo = $stateParams.invoiceNo;    
    if(invoiceNo == undefined && invoiceNo == ''){
        $scope.viewDisable=false;
    }
   else{           
    $http.get('app/invoice/singleInvoiceViewNew?invoiceNo=' + invoiceNo).success(function(data) {
        console.log(data);
        if (data.errors.length == 0) {
            $scope.viewInvoiceHeader = data.invoice;
            $scope.viewInvoiceHeaderDtl = data.searchList;
            $scope.viewInvoiceHeaderDtl[0].slNo = 0;
            angular.forEach($scope.viewInvoiceHeaderDtl, function(row, index) {
                console.log("HI = " + index);
                $scope.viewInvoiceHeaderDtl[index].slNo = index + 1;
            });
			if ($scope.viewInvoiceHeader.otherbl != null && $scope.viewInvoiceHeader.otherbl != '') {
				$scope.viewInvoiceHeader.blno = $scope.viewInvoiceHeader.blno + ',' + $scope.viewInvoiceHeader.otherbl;
			}

        } else {
            logger.logError("Error Please Try Again");
        }
    });
    }

    
    var invoiceNo1 = $stateParams.invoiceNo1;
    if(invoiceNo1 != undefined && invoiceNo1 != ''){
    /*{
            $scope.viewDisable=false;
        }
        else{*/
    $http.get('app/invoice/singleInvoiceViewNew?invoiceNo=' + invoiceNo1).success(function(data) {
        $scope.invoiceTable = true;
        if (data.errors.length == 0) {
            $scope.viewInvoiceHeader = data.invoice;
            $scope.viewInvoiceHeaderDtl = data.searchList;
            $scope.viewInvoiceHeaderDtl[0].slNo = 0;
            angular.forEach($scope.viewInvoiceHeaderDtl, function(row, index) {
                console.log("HI = " + index);
                $scope.viewInvoiceHeaderDtl[index].slNo = index + 1;
            });
			if ($scope.viewInvoiceHeader.otherbl != null && $scope.viewInvoiceHeader.otherbl != '') {
				$scope.viewInvoiceHeader.blno = $scope.viewInvoiceHeader.blno + ',' + $scope.viewInvoiceHeader.otherbl;
			}
        } else {
            logger.logError("Error Please Try Again");
        }
    });
    }
    
    
    $scope.cancel = function() {
        $location.path("/invoice/invoiceview");
    };
    
    $scope.cancel1 = function() {
        $state.go('app.reports.finance.invoiceInformation');
    };

    $scope.printInvoice = function(printinvoicevalue, selection, index) {
        if (utilsService.isUndefinedOrNull(selection)) {
            logger.logError("Please select Drop down");
        } else if (utilsService.isUndefinedOrNull(printinvoicevalue)) {
            logger.logError("Please Enter Invoice Number");
        } else {
            console.log("Invoice view Print");
            var url = 'app/invoice/print?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }

    };

//    $scope.downloadInvoice = function (invoiceNo, selection) {
//    	var url = 'app/invoice/download'
//            + '?invoiceno=' + encodeURIComponent(invoiceNo)
//            + '&selectedDropDown=' + encodeURIComponent(selection);
//
//        // ✅ CORRECT way to trigger file download
//        var link = document.createElement('a');
//        link.href = url;
//        link.style.display = 'none';
//
//        document.body.appendChild(link);
//        link.click();
//        document.body.removeChild(link);
//    };

    
//    $scope.downloadInvoice = function(item) {
//        const url =
//            'app/invoice/print?invoiceno=' + encodeURIComponent(item.invoiceNo) +
//            '&selectedDropDown=' + encodeURIComponent(item.printList);
//
//        window.location.href = url;
//    }

    $scope.printInvoicewithReference = function(printinvoicevalue, selection, index) {
        if (utilsService.isUndefinedOrNull(selection)) {
            logger.logError("Please select Drop down");
        } else if (utilsService.isUndefinedOrNull(printinvoicevalue)) {
            logger.logError("Please Enter Invoice Number");
        } else {
            console.log("Invoice view Print");
            var url = 'app/invoice/printwithReference?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }

    };

    /**
     * Print Invoice On Action
     */
    $scope.clickInvoiceFunction = function(printinvoicevalue, selection, index) {
        console.log(printinvoicevalue);
        $scope.printInvoice(printinvoicevalue, selection, index);
    }
    $scope.clickInvoiceFunctionwithReference = function(printinvoicevalue, selection, index) {
        $scope.printInvoicewithReference(printinvoicevalue, selection, index);
    }

});

app.controller('invoiceReverseViewController', function($stateParams, $scope, $rootScope, $http, ngDialog, $location, logger, utilsService, $state, $window, $controller) {
    $scope.viewInvoiceHeaderDtl = [ {
        slNo : '',
        accountHead : '',
        amountaed : '',
        amountusd : '',
    } ];

    var invoiceNo = $stateParams.invoiceNo;

    $http.get('app/invoice/invoiceReverseView?invoiceNo=' + invoiceNo).success(function(data) {
        console.log(data);
        if (data.errors.length == 0) {
            $scope.viewInvoiceHeader = data.invoice;
            $scope.viewInvoiceHeaderDtl = data.searchList;
            $scope.viewInvoiceHeaderDtl[0].slNo = 0;
            angular.forEach($scope.viewInvoiceHeaderDtl, function(row, index) {
                console.log("HI = " + index);
                $scope.viewInvoiceHeaderDtl[index].slNo = index + 1;
            });

        } else {
            logger.logError("Error Please Try Again");
        }
    });

    $scope.cancel = function() {
        $location.path("/invoice/invoiceview");

    };

    $scope.printInvoice = function(printinvoicevalue, selection, index) {
        if (utilsService.isUndefinedOrNull(selection)) {
            logger.logError("Please select Drop down");
        } else if (utilsService.isUndefinedOrNull(printinvoicevalue)) {
            logger.logError("Please Enter Invoice Number");
        } else {
            console.log("Invoice view Print");
            var url = 'app/invoice/print?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }

    };
    
    $scope.printInvoicewithReference = function(printinvoicevalue, selection, index) {
        if (utilsService.isUndefinedOrNull(selection)) {
            logger.logError("Please select Drop down");
        } else if (utilsService.isUndefinedOrNull(printinvoicevalue)) {
            logger.logError("Please Enter Invoice Number");
        } else {
            console.log("Invoice view Print");
            var url = 'app/invoice/printwithReference?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }

    };
    /**
     * Print Invoice On Action
     */
    $scope.clickInvoiceFunction = function(printinvoicevalue, selection, index) {
        console.log(printinvoicevalue);
        $scope.printInvoice(printinvoicevalue, selection, index);
    }
    $scope.clickInvoiceFunctionwithReference = function(printinvoicevalue, selection, index) {
        $scope.printInvoicewithReference(printinvoicevalue, selection, index);
    }

    $scope.reverseInvoice = function(invoiceNo) {
        // ngDialog.close();
        ngDialog.open({
            template : 'invoiceReverse',
            scope : $scope,
            controller : $controller('invoiceReverseCtrl', {
                $scope : $scope,
                sInvoiceNo : invoiceNo
            })
        });
    };

});

