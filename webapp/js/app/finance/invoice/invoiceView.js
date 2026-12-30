'use strict';
app.controller('invoiceViewController', function($scope, $rootScope, $http, $location, logger, utilsService, $state, $window, sharedProperties,ngDialog,$controller) {

    $scope.displayCollection = [];
    $scope.rowCollection = [];
    $scope.showEmptyLabel = false;
    $scope.selection = [];
    $scope.getCountryList1 = [];
    $scope.countryList =[];
    $scope.checklist=[];
    $scope.color=false;
    $scope.invoiceGenerateData = {

        submitVesselName : '',
        submitVoyageId : '',
        companyCode : '',
        taxStatus : '',
        submitMlo : '',
        submitSlot : '',
        submitShortMlo : '',
        submitPayer : '',
        submitShortPayer:'',
        submitPol : '',
        submitPod : '',
        submitBlno : '',
        submithidBlno : '',
        quotationNo : '',
        sailingDate : '',
        currency : '',
        exRate : '',
        submitTranshipment : '',
        qutoRemarks : '',
        flsRemarks : '',
        allInRate : false,

    };

    $scope.getinvoiceGenerateData={
            vesselCode :'',
            voyageId :'',
            pol :'',
            pod:'',
            slot:'',
            customer :'',
            company_code :'',

    };

/*    $('#invoice_date').datetimepicker({
        minDate : "01/01/2016",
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
    $scope.invoiceDet.invoiceDate = today;*/
   
    
    
    
    
    
    
    
    
    
    
    $scope.getinvoiceGenerateData.vesselCode = $location.search().vesselCode;
    $scope.getinvoiceGenerateData.voyageId = $location.search().voyageId;
    $scope.getinvoiceGenerateData.pol= $location.search().pol; 
    $scope.getinvoiceGenerateData.pod= $location.search().pod;
    $scope.getinvoiceGenerateData.slot= $location.search().slot;

    $http.get('app/Quotation/getMloMaster').success(function(datas) {
        $scope.mloList = datas.lQuotationBean;
    }).error(function(data) {

        logger.logError("Please Try Again");
    });
    $scope.sendList = [];

  /*  $scope.getList = function() {
        var url = 'invoiceGenerate/view';
        var viewData = $scope.getinvoiceGenerateData;
        $http.post(url, viewData).success(function(data) {
            console.log(viewData);
            $scope.rowCollection = $scope.rowCollection.concat(data.lInvoiceGenarateShowList);
            $scope.countryList=$scope.countryList.concat(data.lCountryCodeForInvoice);
            $scope.message=data.messages;
            if($scope.message!="null" && $scope.message!="")
                {
                var msg=$scope.message+"";
                logger.logError(msg);
                }
            $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
            console.log($scope.showEmptyLabel);
            $scope.showingAlert($scope.rowCollection);
        }).error(function(data) {

            logger.logError("Please Try Again");
        });

    }

    $scope.getList();*/


    $scope.print = function(data) {
        for (var i = 0; i < data.length; i++) {
            if (data[i].checkalt1) {
                var invoiceGenerateData = {};
                invoiceGenerateData.submitVesselName = $scope.getinvoiceGenerateData.vesselCode;
                invoiceGenerateData.submitVoyageId = $scope.getinvoiceGenerateData.voyageId;
                invoiceGenerateData.companyCode = data[i].companyCode;
                invoiceGenerateData.taxStatus = data[i].taxStatus;
                invoiceGenerateData.submitShortMlo = data[i].submitShortMlo;
                invoiceGenerateData.submitMlo = data[i].submitMlo;
                invoiceGenerateData.submitPayer = data[i].submitPayer;
                invoiceGenerateData.submitShortPayer = data[i].submitShortPayer;               
                invoiceGenerateData.submitPol = data[i].submitPol;
                invoiceGenerateData.submitPod = data[i].submitPod;
                invoiceGenerateData.submitSlot = data[i].submitSlot;
                invoiceGenerateData.submitShortSlot= data[i].submitShortSlot;
                invoiceGenerateData.submitBlno = data[i].submitBlno;
                invoiceGenerateData.submithidBlno = data[i].submitHidBlno;
                invoiceGenerateData.quotationNo = data[i].submitQuotationNo;
                invoiceGenerateData.sailingDate = data[i].submitSailingDate;
                invoiceGenerateData.currency = data[i].submitCurrency;
                invoiceGenerateData.exRate = data[i].submitex_rate;
                invoiceGenerateData.submitTranshipment = data[i].submitTranshipment;
                invoiceGenerateData.qutoRemarks = data[i].submitQuotRemarks;
                invoiceGenerateData.flsRemarks = data[i].submitFLSRemarks;
                invoiceGenerateData.submitDisableMode=data[i].submitDisableMode;
                $scope.sendList.push(invoiceGenerateData);
                
                 }
        }
        
        if($scope.sendList.length>0){
        $http.post('invoiceGenerate/List', $scope.sendList).success(function(data) {
            if(data)
                {
               // $state.go('app.finance.invoice.invoiceList');
                $location.url('/invoice/invoiceList?vesselCode='+ $scope.getinvoiceGenerateData.vesselCode+'&voyageId='+$scope.getinvoiceGenerateData.voyageId);
                }
        }).error(function(data) {
            logger.logError("Please select to generate invoice");
        })
        }
        else 
            {
            logger.logError("Please select to generate invoice");
            }
    };

    $scope.gotosummay = function(objectItem) {

       /* $scope.sendList.push(objectItem);
        $scope.sendList.push($scope.getinvoiceGenerateData);

        sharedProperties.setObject($scope.sendList);
        $state.go('app.finance.invoice.invoiceSummary');*/
        
        $location.url('/invoice/invoiceSummary?vesselCode='+ $scope.getinvoiceGenerateData.vesselCode+'&voyageId='+$scope.getinvoiceGenerateData.voyageId+'&summryPol='+objectItem.submitPol+'&summryPod='+objectItem.submitPod+'&summryBlno='+objectItem.submitBlno+'&summryQuotationNo='+objectItem.submitQuotationNo+'&summryex_rate='+objectItem.submitex_rate+'&summaryCurrency='+objectItem.submitCurrency+'&submitShortMlo='+objectItem.submitShortMlo+'&submitShortPayer='+objectItem.submitShortPayer+'&submitFLSRemarks='+objectItem.submitFLSRemarks);
    
    }
    
    
    $scope.showingAlert=function(data){
      
        
        var flag=[];
        var flag1=0,flag2=0,flag3=0;
        var billNos = "Nil";
        var billSlotVariance = "Nil";   
        var len=data.length;
        for(var i=0;i<len;i++){
            
            var mode=data[i].submitDisableMode;
            if(mode=="Yes"){
                flag[i]="ofalert";
              
            }   
            else if(mode=="RED"){
                flag[i]="slotalert";
                
                if(billSlotVariance == "Nil"){
                  billSlotVariance = data[i].submitHidBlno;
                    
                }else {
                    
                  billSlotVariance += ", "+ data[i].submitHidBlno ;
                
                }
            }
      
            else if(mode=="IMCO"){
                flag[i]="imcoalert";
                $scope.color=true;
                if(billNos == "Nil"){
                    billNos = data[i].submitHidBlno;
                    
               }else {
                    
                  billNos += ", "+ data[i].submitHidBlno ;
                
                }
            
            }
        }
    
        for(var j=0;j<flag.length;j++)
           {
            if(flag[j]=="ofalert"){
                flag1++; 
            }else if(flag[j] == "slotalert"){
                flag2++;
                }
            }
        if(flag1>0)
            {
            logger.logError("please check if Ocean freight is available in quotation for the Records which are disabled ");
            
            }
        if(flag2>0)
            {
            var a=billSlotVariance+"";
            var text="Invoice can't be generated with Fls Slot Variance for this BL No "+a;
           logger.logError(text);      
            
            }
    }
   
    //$location.url('/invoice/invoiceSummary?vesselCode='+ $scope.getinvoiceGenerateData.vesselCode+'&voyageId='+$scope.getinvoiceGenerateData.voyageId+'&summryPol='+objectItem.submitPol+'&summryPod='+objectItem.submitPod+'&summryBlno='+objectItem.submitBlno+'&summryQuotationNo='+objectItem.submitQuotationNo+'&summryex_rate='+objectItem.submitex_rate+'&summaryCurrency='+objectItem.submitCurrency+'&submitShortMlo='+objectItem.submitShortMlo+'&submitShortPayer='+objectItem.submitShortPayer+'&submitFLSRemarks='+objectItem.submitFLSRemarks);
    $scope.showReceiptInvoicePopup=function(rowData){
        ngDialog.open({
            scope : $scope,
            template : 'views/finance/invoice/invoiceSummaryDialog',
            controller : $controller('invoiceQuotationSummaryCtrl', {
                $scope : $scope,
                rowData:rowData,                                                                               
                selectedRowId : 1
            }),
            className : 'ngdialog-theme-plain',
            showClose : false,
            closeByDocument : false,
            closeByEscape : false,
            preCloseCallback : $scope.getList
        });
    }
    

        // Harsha
    $scope.empList = [ {
        "id" : "E449",
        "text" : "JITHIMOL K JAYAKUMAR"
    }, {
        "id" : "E452",
        "text" : "ANOOP C ANTONY"
    }, {
        "id" : "E464",
        "text" : "VENKATESH R. BHAT"
    }, {
        "id" : "E453",
        "text" : "JINCE JOB"
    }, {
        "id" : "E487",
        "text" : "SUBY ALIAS"
    } 
    ];
    
    
    $('#invoice_date').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    
    $scope.invoiceDet = {
            invoiceDate:'' ,
            customer:''
        };
    
    $scope.$watch('invoiceDet.customer', function(newValue, oldValue) {
        console.log(newValue);
    });
    $scope.getList = function() {
//        var empid = $('#invoiceDate').val();
//     
//        $scope.invoiceDet.invoiceDate=$('#invoiceDate').val();
        $http.post('invoiceGenerate/getInvoiceSendList', $scope.invoiceDet).success(function(data) {
            if (data) {
                console.log(data);
                $scope.rowCollection = data;
            }
        }).error(function(data) {
            logger.logError("Please select to generate invoice");
        })
    }
    $scope.getList();
    
    $scope.bulkSelect = function(data) {

        var flag = false;
        var len = data.length;
        for (var i = 0; i <= len; i++) {
            var rowData = data[i];

            if (typeof rowData.checkalt1 == "undefined") {
                rowData["checkalt1"] = false;
            }
            console.log("ko = " + rowData.checkalt1);
            if (rowData.checkalt1 == false) {
                rowData.checkalt1 = true;
            } else {
                rowData.checkalt1 = false;
            }

        }

    }

    $scope.clickInvoiceFunction = function(printinvoicevalue, selection, index) {
        $scope.printInvoice(printinvoicevalue, selection, index);
    }

    $scope.printInvoice = function(printinvoicevalue, selection, index) {
        var url = 'app/invoice/print?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
        var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();

    };

    $scope.bulkMail = function(data) {
        debugger;
        var flag = false;
        var len = data.length;
        var k = 0;
        for (var i = 0; i <= len; i++) {
            var rowData = data[i];
            var check = rowData.checkalt1;
            if (check) {
                k++;
                var invoiceno = rowData.invoiceNo;
                console.log(rowData.printList);
                $http.get('invoiceGenerate/sendMailByUser?invoiceno=' + invoiceno + '&selectedDropDown=' + rowData.printList + ' &createdBy=' + rowData.createdBy).success(function(data) {
                    if (data.success == false) {
                    }
                }).error(function(data) {
                    console.log("data" + data);
                });

            }

        }
        if (k == 0) {
            logger.logError("Please select Checkbox!");
        } else {
            logger.logSuccess("Mail Sent Successfully!");
        }

        ngDialog.close();

    }

    // end
    
  
});


app.controller('invoiceQuotationSummaryCtrl', function($scope,$http, $filter,logger,ngDialog,rowData,selectedRowId){
    $scope.totalBCAmount=0.0;
    $scope.totalTCAmount=0.0;
    debugger;
    $http.get('app/cashbankreceipt/getIAReceiptList?customerCode='+rowData.subAccountCode).success(function(datas) {
        debugger;
        $scope.rowCollection=[];
        $scope.receiptList = datas.lReceiptList;
        $scope.pendingInvoices = datas.lPendingInvoice;
        $scope.rowCollection = datas.lPendingInvoice;
        if(rowData.cbInvoiceDtl.length > 0) {
            angular.forEach(rowData.cbInvoiceDtl, function(row, index) {
                var foundItemVen = $filter('filter')($scope.rowCollection, { invoiceNo:  row.invoiceNo })[index];
                var indexVen = $scope.rowCollection.indexOf(foundItemVen);
                if(indexVen > -1){
                    $scope.rowCollection[indexVen]=row;
                }
            });
        }
        if($scope.rowCollection.length<0){
            logger.logError("No pending invoice for this customer"); 
        }
        }).error(function(datas) {
    });
    
    $scope.cancelng = function(){
        ngDialog.close();
    }
    
    $scope.calculateBCAmountForIA =function(rowData){
        debugger;
        rowData.paidBCAmount=parseFloat(rowData.paidTCAmount)*parseFloat(rowData.exchangeRate);
        $scope.calculateTotalAmountForIA();
    }
    
    $scope.calculateTCAmountForIA =function(rowData){
        debugger;
       rowData.paidTCAmount =parseFloat(rowData.paidBCAmount)/parseFloat(rowData.exchangeRate);
       $scope.calculateTotalAmountForIA();
    }
    
    $scope.calculateTotalAmountForIA =function(){
        debugger;
        $scope.totalBCAmount=0.0;
        $scope.totalTCAmount=0.0;
        $scope.currencyCode ='';
        $scope.exchangerate ;
        var iCounter=0;
        angular.forEach($scope.rowCollection, function(row, index) {
            var check =row.select;
            if (check ==true) {
                console.log(row);
                if(iCounter==0){
                    iCounter++;
                    $scope.currencyCode = row.currencyCode;
                    $scope.exchangerate = parseFloat(row.exchangeRate);
                    $scope.totalBCAmount=parseFloat($scope.totalBCAmount)+parseFloat(row.paidBCAmount);
                    $scope.totalTCAmount=parseFloat($scope.totalTCAmount)+parseFloat(row.paidTCAmount);
                }else{
                    if($scope.currencyCode == row.currencyCode){
                        $scope.currencyCode = row.currencyCode;
                        $scope.exchangerate = row.exchangeRate;
                        $scope.totalBCAmount=parseFloat($scope.totalBCAmount)+parseFloat(row.paidBCAmount);
                        $scope.totalTCAmount=parseFloat($scope.totalTCAmount)+parseFloat(row.paidTCAmount);
                    }else{
                        row.select=false;
                        logger.logError("System doesn't allow Multicurrency option"); 
                    }
                }
            }else{
                
            }
        });
    }
   
    $scope.saveInvoiceDtl = function(displayedCollection){
        var isFlag =true;
        rowData.cbInvoiceDtl=[];
        angular.forEach(displayedCollection, function(row, index) {
            if(isFlag){
            var check =row.select;
            if (check ==true) {
                if(row.paidBCAmount == 0 || row.paidBCAmount == null){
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
            angular.forEach(rowData.cbInvoiceDtl, function(row, index) {
                if(index ==0)
                    sInvoiceNo =sInvoiceNo + row.invoiceNo
                else
                    sInvoiceNo = sInvoiceNo +','+row.invoiceNo;
            });
            rowData.bcamount = $scope.totalBCAmount;
            rowData.tcamount = $scope.totalTCAmount;
            rowData.currency = $scope.currencyCode;
            rowData.exgRate  = $scope.exchangerate;
            //rowData.shortDetail=sInvoiceNo;
            $scope.totalAmountCalculation();        
            ngDialog.close();
        }
    }
});

