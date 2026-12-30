'use strict';
app.controller('proformaInvoiceListCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog, $modal, $controller,$stateParams) {

    $scope.offsetCount = 0;
    $scope.limitCount = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.rowCollection1 = [];
    $scope.displayedCollection1 = [];
    $scope.rowCollection2 = [];
    $scope.displayedCollection2 = [];
    $scope.rowCollection3 = [];
    $scope.displayedCollection3 = [];
    $scope.vesselList = [];
    $scope.customerList = [];
    $scope.voyageList = [];
    $scope.portList = [];
    $scope.itemsByPage = 150;
    $scope.showEmptyLabel = false;
    $scope.details = false;
    $scope.shownormal = false;
    $scope.deleted = false;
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
		checkBox : 'normal'
    };
    
    
    $scope.objProformaDtl={
            invoiceNo:'',
            blno :'',
            remarks :'',
            reason :'',
            deleteMode : ''
                
    };

    $scope.reasonList = [];
    
    $scope.reasonList.push('');
    $scope.reasonList.push('Prior loading customer becomes cheque deposit');
    $scope.reasonList.push('Payment not received from prior loading customer');
    $scope.reasonList.push('User clicks the proforma request by mistake');
    $scope.reasonList.push('Prior loading customer given time to settle after sailing of vessel');
    
    
    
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
            invoiceDate1:'',
            containerNo :'',
			checkBox : 'normal'
        };
        $scope.searchInvoiceDtl();
    }; 

    $scope.vesselObj = new Object();
    $scope.fileName="";
  

    $scope.view = function(invoiceNo) {
        $state.go('app.finance.invoice.viewinvoice', ({
            'invoiceNo' : invoiceNo
        }));
    }

    
    
    
    
    $scope.exportExcel=function(){
        debugger;
        //$scope.invoiceViewHeader.invoiceDate = $('#invoice_date').val();
     
      
        //if($scope.invoiceViewHeader.invoiceDate !=''){
            $http.post('app/proformainvoice/exportExcel', $scope.invoiceViewHeader).success(function(data) {
                if(data){
                    debugger;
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
      /*  }else{
           if($scope.invoiceViewHeader.invoiceDate =='')
                logger.logError("Please select valid date range");
        }*/
    
    }
    

    
    $scope.normalList = function() {
        
        if (document.getElementById('normal').checked) {
            
            document.getElementById('normal').style.display = 'block';
            document.getElementById('deactivated').style.display = 'none';
            document.getElementById('deleted').style.display = 'none';
            $scope.invoiceViewHeader.deactivated='';

            $scope.invoiceViewHeader.deleted='';
        }
        $scope.rowCollection =[];
        var url = 'app/proformainvoice/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
      
            if (data.success == true && !utilsService.isUndefinedOrNull(data.invoiceBean)) {
                //forloop...time to ms
                for(var i =0;i<data.invoiceBean.length;i++){
                    var dateSplitted = data.invoiceBean[i].invoiceDate.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.invoiceBean[i].invoiceDate1=ms;
                     }
            
                
                console.log("load record")
                console.log(data.invoiceBean)
                angular.forEach(data.invoiceBean, function(row, index) {
                    data.invoiceBean[index].printList = "both";
                if(data.invoiceBean[index].otherblno != null && data.invoiceBean[index].otherblno != ''){
                data.invoiceBean[index].blno = data.invoiceBean[index].blno+','+data.invoiceBean[index].otherblno;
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
    
$scope.deletedList = function() {
    if (document.getElementById('deleted').checked) {
        
        document.getElementById('deleted').style.display = 'block';
        document.getElementById('normal').style.display = 'none';
        document.getElementById('deactivated').style.display = 'none';
        $scope.invoiceViewHeader.deactivated='';

        $scope.invoiceViewHeader.normal='';
    }
     //$scope.details = false;
    //  $http.get('app/proformainvoice/deletedlist').success(function(response) {
   // $scope.rowCollection ='';
    $scope.rowCollection =[];
          var url = 'app/proformainvoice/deletedlist';
 
          $http.get(url).success(function(data) {
              console.log($scope.payerList);
             // $scope.vesselList = data.vesselList;
           //   $scope.payerList = data.payerList;

             // console.log("$scope.payerList");
            //  console.log($scope.payerList);
             // $scope.customerList = data.customerList;
             /// console.log("data loaded")
             // console.log(data.invoiceBean)
   
              if (data.success == true && !utilsService.isUndefinedOrNull(data.invoiceBean)) {
                  console.log("load record")
                  console.log(data.invoiceBean)
                  angular.forEach(data.invoiceBean, function(row, index) {
                      data.invoiceBean[index].printList = "both";

                  });

                  $scope.rowCollection = $scope.rowCollection.concat(data.invoiceBean);
                  //$scope.details = true;
              } else {
                  logger.logError("No Records Found");
              }
          }).error(function(data) {
              logger.logError("Error Please Try Again");
          });       
};
$scope.deactivatedList = function() {
    
   if (document.getElementById('deactivated').checked) {
        
        document.getElementById('deactivated').style.display = 'block';
        document.getElementById('normal').style.display = 'none';
        document.getElementById('deleted').style.display = 'none';
        $scope.invoiceViewHeader.deleted='';

        $scope.invoiceViewHeader.normal='';
    }
   //  $scope.details = false;
   $scope.rowCollection =[];
    var url = 'app/proformainvoice/deactivatedlist';
    
    $http.get(url).success(function(data) {
        console.log($scope.payerList);
       // $scope.vesselList = data.vesselList;
     //   $scope.payerList = data.payerList;

       // console.log("$scope.payerList");
      //  console.log($scope.payerList);
       // $scope.customerList = data.customerList;
       /// console.log("data loaded")
       // console.log(data.invoiceBean)

        if (data.success == true && !utilsService.isUndefinedOrNull(data.invoiceBean)) {
            console.log("load record")
            console.log(data.invoiceBean)
            angular.forEach(data.invoiceBean, function(row, index) {
                data.invoiceBean[index].printList = "both";

            });

            $scope.rowCollection = $scope.rowCollection.concat(data.invoiceBean);
         //  $scope.details = true;
        } else {
            logger.logError("No Records Found");
        }
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });    
};
  
    
    
    $scope.getTranslationListUtil = function() {
        var url = 'app/proformainvoice/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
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
                    if(data.invoiceBean[index].otherblno != null && data.invoiceBean[index].otherblno != ''){
                        data.invoiceBean[index].blno = data.invoiceBean[index].blno+','+data.invoiceBean[index].otherblno;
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
            $scope.voyageList = [];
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
            var url = 'app/proformainvoice/print?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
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

    /* E-mail */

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
    
    
    $scope.deleteProInvoice = function(obj) {
        
            $scope.objProformaDtl.invoiceNo = obj.invoiceNo;
            $scope.objProformaDtl.blno = obj.blno;
            $scope.objProformaDtl.remarks = '';
            $scope.objProformaDtl.deleteMode = 'D';
            $scope.objProformaDtl.reason = '';
        
            ngDialog.open({
            scope : $scope,
            template : 'views/finance/invoice/proformaInvoice/deleteProformaInvoiceTemplate',
            controller : $controller('deleteProformaInvoice', {
                $stateParams :$stateParams,
                $scope : $scope, 
                $rootScope :$rootScope, 
                $http:$http, 
                $location:$location,
                logger:logger, 
                utilsService:utilsService, 
                $state:$state, 
                $window:$window
            }),
            showClose : false,
            closeByDocument : false,
            closeByEscape : false,
            preCloseCallback : $scope.getTranslationListUtil
        });
        };
        
        $scope.deActivateProInvoice = function(obj) {
            
            $scope.objProformaDtl.invoiceNo = obj.invoiceNo;
            $scope.objProformaDtl.blno = obj.blno;
            $scope.objProformaDtl.remarks = '';
            $scope.objProformaDtl.deleteMode = 'DA';
            $scope.objProformaDtl.reason = '';
        
            ngDialog.open({
            scope : $scope,
            template : 'views/finance/invoice/proformaInvoice/deactivateProformaInvoiceTemplate',
            controller : $controller('deactivateProformaInvoice', {
                $stateParams :$stateParams,
                $scope : $scope, 
                $rootScope :$rootScope, 
                $http:$http, 
                $location:$location,
                logger:logger, 
                utilsService:utilsService, 
                $state:$state, 
                $window:$window
            }),
            showClose : false,
            closeByDocument : false,
            closeByEscape : false,
            preCloseCallback : $scope.getTranslationListUtil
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
            var url = 'app/proformainvoice/print?invoiceno=' + checking + '&';
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }
    };

    $scope.searchInvoiceDtl = function() {
        $scope.rowCollection = [];

        console.log(" $scope.invoiceViewHeader")
        console.log($scope.invoiceViewHeader)
        
        if($scope.invoiceViewHeader.vesselid != undefined && $scope.invoiceViewHeader.vesselid != ''){
        
        $http.post('app/proformainvoice/searchInvoiceDtl', $scope.invoiceViewHeader).success(function(data) {
            if (data.success == true) {

                angular.forEach(data.invoiceBean, function(row, index) {
                    data.invoiceBean[index].printList = "both";

                });

                $scope.rowCollection = $scope.rowCollection.concat(data.invoiceBean);
                console.log($scope.rowCollection)
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{
	logger.logError("Please Select Vessel!..")
}
    }

    $scope.bulkPrint = function(data) {

        var invoice = '';
        var len = data.length;
        for ( var i = 0; i < len; i++) {
            var rowData = data[i];
            if (typeof rowData.check == "undefined") {
                rowData["check"] = false;
            }
            if (rowData.check == true) {
                invoice += rowData.invoiceNo + ',';
            }
        }

        var url = 'app/proformainvoice/bulkPrint?invoiceno=' + invoice + '&selectedDropDown=both';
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
        $http.get('app/proformainvoice/invoiceHMMEDI?invoiceNo='+invoiceNo).success(function(departureReportResultBean) {
            if (departureReportResultBean.success == true) {
                console.log(departureReportResultBean.fullPath);
              $("#ediExport"+invoiceNo).attr('href',"edi/"+departureReportResultBean.fullPath)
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

});

app.controller('invoiceMailCtrl', function($scope, $http, ngDialog, logger, data) {
    console.log(data.invoice);
    $scope.SendConfirm = function() {
        $http.get('app/proformainvoice/sendMail?invoiceno=' + data.invoice + '&selectedDropDown=' + data.selection).success(function(data) {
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
        $http.get('app/proformainvoice/delete?invoiceNo=' + sInvoiceNo).success(function(data) {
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

app.controller('deleteProformaInvoice', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    
 
        $scope.cancel = function() {
            ngDialog.close();    
        };
        
        
        $scope.deleteInvoice = function(objItem){
            var invoice = objItem.invoiceNo;
            if(objItem.remarks != ''){
                $http.post('app/proformainvoice/delete',objItem).success(function(response) {
                   if(response.success){
                       logger.logSuccess('Deleted Successfully');
                       
                       $scope.rowCollection = $scope.rowCollection.filter(function(obj) {
                           return obj.invoiceNo !== invoice;
                       });
                       
                       ngDialog.close();    
                       
                   }else{
                       logger.logError('Not Deleted');
                       ngDialog.close();
                   }
                });
            }else{
                logger.logError('Enter the Reason for deleting...!');
            }
        }
      
});


app.controller('deactivateProformaInvoice', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    
    
    $scope.cancel = function() {
        ngDialog.close();    
    };
    
    
    $scope.deactiveInvoice = function(objItem){
        
        var invoice = objItem.invoiceNo;
        if(objItem.remarks != '' && objItem.reason != ''){
            $http.post('app/proformainvoice/delete',objItem).success(function(response) {
               if(response.success){
                   logger.logSuccess('Deactivated Successfully');
                   
                   $scope.rowCollection = $scope.rowCollection.filter(function(obj) {
                       return obj.invoiceNo !== invoice;
                   });
                   
                   ngDialog.close();    
                   
               }else{
                   logger.logError('Not Deactivated');
                   ngDialog.close();
               }
            });
        }else{
            logger.logError('Enter the Reason & Remarks for deactivating...!');
        }
    }
  
});



app.controller('invoiceReverseCtrl', function($scope, $http, ngDialog, logger, sInvoiceNo, $location) {
    $scope.ReverseConfirm = function() {
        $http.get('app/proformainvoice/reverse?invoiceNo=' + sInvoiceNo).success(function(data) {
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

    $http.get('app/proformainvoice/view?invoiceNo=' + invoiceNo).success(function(data) {
        if (data.errors.length == 0) {

            $scope.viewInvoiceHeader = data.invoice;

        } else {
            logger.logError("Error Please Try Again");
        }
    });

});

app.controller('proformaInvoiceViewCtrl', function($stateParams, $scope, $rootScope, $http, $location, logger, utilsService, $state, $window) {
    $scope.viewInvoiceHeaderDtl = [ {
        slNo : '',
        accountHead : '',
        amountaed : '',
        amountusd : '',
    } ];

    
    $scope.invoiceTable = false;
    var invoiceNo = $stateParams.invoiceNo;
    
    if(invoiceNo != undefined && invoiceNo != ''){
    $http.get('app/proformainvoice/proformaInvoiceView?invoiceNo=' + invoiceNo).success(function(data) {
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
    }
    
    var invoiceNo1 = $stateParams.invoiceNo1;
    if(invoiceNo1 != undefined && invoiceNo1 != ''){
    $http.get('app/proformainvoice/singleInvoiceViewNew?invoiceNo=' + invoiceNo1).success(function(data) {
        $scope.invoiceTable = true;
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

    }
    $scope.cancel = function() {
        $location.path("/invoice/proformaInvoiceList");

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
            var url = 'app/proformainvoice/print?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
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

});

app.controller('invoiceReverseViewController', function($stateParams, $scope, $rootScope, $http, ngDialog, $location, logger, utilsService, $state, $window, $controller) {
    $scope.viewInvoiceHeaderDtl = [ {
        slNo : '',
        accountHead : '',
        amountaed : '',
        amountusd : '',
    } ];

    var invoiceNo = $stateParams.invoiceNo;

    $http.get('app/proformainvoice/invoiceReverseView?invoiceNo=' + invoiceNo).success(function(data) {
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
        $location.path("/invoice/proformaInvoiceList");

    };

    $scope.printInvoice = function(printinvoicevalue, selection, index) {
        if (utilsService.isUndefinedOrNull(selection)) {
            logger.logError("Please select Drop down");
        } else if (utilsService.isUndefinedOrNull(printinvoicevalue)) {
            logger.logError("Please Enter Invoice Number");
        } else {
            console.log("Invoice view Print");
            var url = 'app/proformainvoice/print?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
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

