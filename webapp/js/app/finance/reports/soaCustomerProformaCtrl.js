


app.controller('proformaCustomerController', function($scope, $rootScope, 
            $http, logger, $log, ngDialog, $modal, $window,$location,$filter, $timeout,validationService,toaster) {
    $scope.soa={
            companyCode :'',
            usercomp   :'',
            payerCode : '',
            filterPayerCode:'',
            fromDate :'',
            toDate :'',
            paymentCode:'',
            isInvoiceAmount:false,
            bulkInvoice:[],
            isCustomer : '',
            
    }
    
    $('#soaFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    $('#soaToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $scope.isConsolidated =false;
    $scope.agentviewonly = false;

    $http.post('app/dashboard/getUserObj').success(function(comdatas){
        debugger;
        if(comdatas.agent){
            $scope.agentviewonly = true;
        }
        else{
            $scope.agentviewonly = false;
        }
        $scope.soa.companyCode=comdatas.companyCode;
        $scope.soa.usercomp=comdatas.companyCode;
    }).error(function(datas){
        logger.logError("Error");
    });
    
    $scope.getList = function(){

        $scope.CategoryList =[];
        var data ={
                'id':'paymentCentre',
                'text':'Payment centre wise'
        };
        
        $scope.CategoryList.push(data);
        var data1 ={
                'id':'company',
                'text':'Company Wise'
        };
       
        $scope.CategoryList.push(data1);
       
        debugger;
        console.log("soa " + $('#form_code_id').val())
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(data) {
            $scope.companyList = data;
            console.log($scope.companyList);
        }).error(function(data) {
        });
        
        $http.get('app/proformasoa/getPaymentCentreList').success(function(data) {
            $scope.paymentList = data;
        }).error(function(data) {
        });
        
        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
            $scope.payerList = [];
            $scope.payerList = datas;
            }).error(function(datas) {
        }); 
        
       
    
    };
    
    $scope.getList();
    
    $scope.$watch('soa.isCustomer', function(newValue, oldValue) {
        $scope.customerList = [];
        if (newValue == true) {
            $http.get('app/corgCustomerWise/getCustomerList').success(function(datas) {
                $scope.customerList = datas.mloList;
                }).error(function(datas) {
            }); 
        }
    });
    
    $scope.$watch('soa.customerCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.payerList = [];
            $http.post('app/corgCustomerWise/getPayerForCustomer', newValue).success(function(datas) {
                $scope.payerList = datas.payerList;
                }).error(function(datas) {
            });
        }else{
            $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                $scope.payerList = [];
                $scope.payerList = datas;
                }).error(function(datas) {
            }); 
        }
    });
    
    $scope.categoryType ='company';
    $scope.isPayementCentre =false; 
    $scope.isPayerselected=false;
    $scope.$watch('categoryType', function(newValue, oldValue) {
        debugger;
        if(newValue.id =='paymentCentre'){
           $scope.soa.companyCode = '';
           $scope.isPayementCentre =true; 
        }if(newValue.id =='company'){
            $scope.soa.paymentCode = '';
            $scope.isPayementCentre =false; 
         }
    });
    
    
    $scope.objsoa={
            payerCode:$scope.soa.payerCode,
            invoiceType:'',
            bulkInvoice:[],
            invoices:''
    }
    
    $scope.invoiceTypeList =[];
    
    var data4 ={
            'id':'Sel',
            'text':'Select'
    };
    
    $scope.invoiceTypeList.push(data4);
    
    var data ={
            'id':'PROIN',
            'text':'Proforma Invoice'
    };
    
    $scope.invoiceTypeList.push(data);
    
//    var data1 ={
//            'id':'SI',
//            'text':'Freight Invoice'
//    };
//    $scope.invoiceTypeList.push(data1);
//    
//    var data2 ={
//            'id':'PHC',
//            'text':'PHC Invoice'
//    };
//
//    $scope.invoiceTypeList.push(data2);
//    
//    var data3 ={
//            'id':'CN',
//            'text':'Credit Note'
//    };
//
//    $scope.invoiceTypeList.push(data3);
//    
//    var data4 ={
//            'id':'DN',
//            'text':'Debit Note'
//    };
//
//    $scope.invoiceTypeList.push(data4);
    
    $scope.$watch('objsoa.invoiceType', function(newValue, oldValue) {
        $scope.invoiceList=[];
        if(newValue == 'PROIN')
        {
            angular.forEach($scope.outStandingList, function (row,index) {
                debugger;
                if(row.transactionNo.indexOf(newValue) > -1)
                {
                    var obj={
                            'id':row.transactionNo,
                            'text':row.transactionNo
                    }
                    $scope.invoiceList.push(obj);
                }
            });
            console.log($scope.invoiceList);
        }
       
        $timeout(function() { 
            
            $("#txtInvoice").multiselect({
                maxHeight: 400,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                    debugger;
                 
                  
                }
              });
            
            $("#multiselect-button").addClass("width_75 input-sm line-height-5");
            
            
            
            }, 2, false);
        
        $timeout(function() {
            $('#txtInvoice').multiselect('deselectAll', false);
            $('#txtInvoice').multiselect('updateButtonText');
            $("#txtInvoice").multiselect('rebuild');
        
        }, 2, false);
       
    });
    // FIRST EXPORT
    $scope.viewsoaCustomerReport = function(trialBalanceForm){
        debugger;
        $scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());
        $scope.isConsolidated =false;
        if (new validationService().checkFormValidity(trialBalanceForm)) {
            if(!$scope.isPayementCentre){
                
                if( $scope.soa.companyCode !=''){
                  $http.post('app/proformasoa/getSOACustomerReportProforma', $scope.soa).success(function(data) {
                if(data.success){
                    debugger;
                    $("#soaCustomerGrid").jqGrid('clearGridData'); 
                    if($scope.soa.usercomp == 'C0001' || $scope.soa.usercomp == 'C0002'){
                        $scope.populateSubLedgerGrid(data.lCustomerReportList); 
                    }
                    else{
                        $scope.populateSubLedgerGridOthers(data.lCustomerReportList); 
                    }
                    
                    
                }else{
                    
                } }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
           }
                else{
                    logger.logError("Please select Company");
            }
         } else {
                
                if( $scope.soa.paymentCode !=''){
                    $http.post('app/proformasoa/getSOACustomerReportProforma', $scope.soa).success(function(data) {
                        if(data.success){
                            debugger;
                            $("#soaCustomerGrid").jqGrid('clearGridData'); 
                            if($scope.soa.usercomp == 'C0001' || $scope.soa.usercomp == 'C0002'){
                                $scope.populateSubLedgerGridPCWise(data.lCustomerReportList);
                            }
                            else{
                                $scope.populateSubLedgerGridPCWiseOthers(data.lCustomerReportList);
                            }
                            
                        }else{
                            
                        }
                        
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                
                }
                else{
                    logger.logError("Please select Payment centre");
            }
            }
        }else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(trialBalanceForm.$validationSummary), 555000, 'trustedHtml');
        }
    };
    
    
    $scope.isBulkMail=false;
    $scope.ViewBulkMailDiv=function(trialBalanceForm){
        $scope.objsoa.invoiceType='Sel';
        if (new validationService().checkFormValidity(trialBalanceForm)) {
                if($scope.soa.payerCode != ''){
                    if(!$scope.isBulkMail){
                        $scope.viewsoaConsolidated();
                        $scope.isBulkMail=true;
                        $scope.isPayerselected=true;
                        $scope.invoiceList=[];

                        $timeout(function() { 
                            
                            $("#txtInvoice").multiselect({
                                maxHeight: 400,
                                includeSelectAllOption: true,
                                selectAllText: 'Select All',
                                enableFiltering: true,
                                enableCaseInsensitiveFiltering: true,
                                filterPlaceholder: 'Search',
                               
                              });
                            
                            $("#multiselect-button").addClass("width_75 input-sm line-height-5");
                            
                            
                            
                            }, 2, false);
                            
                    }
                    else{
                        $scope.isBulkMail=false;
                    }
                }else{
                    $scope.soa.payerCode = '';
                    logger.logError("Please select Payer!..");
                }
            
        }else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(trialBalanceForm.$validationSummary), 555000, 'trustedHtml');
        }
    }

    $scope.bulkPrint=function(){
        
        var invoice = "";
        if($scope.objsoa.bulkInvoice.length>0){
            var invoice = '';
            angular.forEach($scope.objsoa.bulkInvoice, function (item, key) {
                debugger;
                if($scope.objsoa.bulkInvoice.length>0){
                    debugger;
                    if($scope.objsoa.bulkInvoice[key]!=undefined){
                        if(invoice==""){
                            invoice = item.id;
                        }else{
                            invoice +=","+ item.id;
                        }       
                        $scope.objsoa.invoices = invoice;
                    }                             
                }                              
            });
            debugger;
            console.log($scope.objsoa);
        }else{
            $scope.objsoa.invoices = '';
        }
        
        if($scope.objsoa.invoiceType=='PROIN'){
            var url = 'app/proformainvoice/bulkPrint?invoiceno=' + $scope.objsoa.invoices  + '&selectedDropDown=both';
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
//            var url = 'app/PHCInvoice/bulkPrint?phcInvoiceNos='+$scope.objsoa.invoices;
//            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
//            wnd.print();    
        }else if($scope.objsoa.invoiceType=='SI'){
            var url = 'app/invoice/bulkPrint?invoiceno=' + $scope.objsoa.invoices + '&selectedDropDown=both';
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }else if($scope.objsoa.invoiceType=='GI'){
            var url = 'app/generalinvoice/bulkPrint?invoiceNos='+$scope.objsoa.invoices;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }else if($scope.objsoa.invoiceType=='CN'){
            var url = 'app/creditNote/bulkPrint?creditNoteCodes='+$scope.objsoa.invoices;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }else if($scope.objsoa.invoiceType=='DN'){
            var url = 'app/debitnote/bulkPrint?creditNoteCodes='+$scope.objsoa.invoices;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }
        
    }
    
    $scope.sendSOA=function(trialBalanceForm){
        if (new validationService().checkFormValidity(trialBalanceForm)) {
            if($scope.soa.payerCode != ''){
                $http.post('app/proformasoa/sendSOA', $scope.soa).success(function(data) {
                    if(data.success){
                        logger.logSuccess("Mail sent successfully!");
                    }else{
                        logger.logError("Mail not Sent"); 
                    }
                        
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }else{
                logger.logError("Please select Payer!..");
            }
        }else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(trialBalanceForm.$validationSummary), 555000, 'trustedHtml');
        }
    };
    
    $scope.sendBulkMail =function(){
        debugger;
        $scope.soa.bulkInvoice=[];
        var ids = jQuery("#soaConsolidatedGrid").jqGrid('getGridParam', 'selarrrow');
        for (var i = 0; i < ids.length; i++) 
        {
            debugger;
            var rowId = ids[i];
            var rowData = jQuery('#soaConsolidatedGrid').jqGrid ('getRowData', rowId);
            var data = {};
            data["id"] = rowData.transactionNo;
            data["text"] = rowData.transactionNo;
            $scope.soa.bulkInvoice.push(data)
        }
        console.log($scope.soa);
        
       $http.post('app/proformasoa/bulkMail2', $scope.soa).success(function(data) {
            if(data.success){
                logger.logSuccess("Mail sent successfully!");
            }else{
                logger.logError("Mail not Sent"); 
            }
                
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    
    $scope.viewsoaConsolidated = function(){
        debugger;
        $scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());
        if($scope.soa.isInvoiceAmount){
            if(!$scope.isPayementCentre){
                $scope.isConsolidated =true;
                if( $scope.soa.companyCode !=''){
                    $http.post('app/proformasoa/getSOAConsolidatedReportProforma', $scope.soa).success(function(data) {
                        if(data.success){
                            debugger;
                            console.log(data.lCustomerDtlReportList);
                            $scope.outStandingList = data.lCustomerDtlReportList;
                            $("#soaConsolidatedGridinv").jqGrid('clearGridData'); 
                            if($scope.soa.usercomp == 'C0001' || $scope.soa.usercomp == 'C0002'){
                                $scope.populatesoaConsolidatedGridInv(data.lCustomerDtlReportList); 
                            }
                            else{
                                $scope.populatesoaConsolidatedGridInvOthers(data.lCustomerDtlReportList); 
                            }
                            
                        }else{
                            
                        }
                        
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                }else{
                        logger.logError("Please select Company");
                }
            }else{
                $scope.isConsolidated =true;
                if( $scope.soa.paymentCode !=''){
                    $http.post('app/proformasoa/getSOAConsolidatedReportPaymentCentreProforma', $scope.soa).success(function(data) {
                        if(data.success){
                            debugger;
                            console.log(data.lCustomerDtlReportList);
                            $("#soaConsolidatedGridinv").jqGrid('clearGridData'); 
                            if($scope.soa.usercomp == 'C0001' || $scope.soa.usercomp == 'C0002'){
                                $scope.populatesoaConsolidatedGridInvPCWise(data.lCustomerDtlReportList);
                                }
                            else{
                                $scope.populatesoaConsolidatedGridInvPCWiseOthers(data.lCustomerDtlReportList); 
                            }
                        }else{
                            
                        }
                        
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                }else{
                        logger.logError("Please select Payment centre");
                }
            }
        }else{
            if(!$scope.isPayementCentre){
                $scope.isConsolidated =true;
                if( $scope.soa.companyCode !=''){
                    $http.post('app/proformasoa/getSOAConsolidatedReportProforma', $scope.soa).success(function(data) {
                        if(data.success){
                            debugger;
                            console.log("data.lCustomerDtlReportList***********");
                            console.log(data.lCustomerDtlReportList);
                            $scope.outStandingList = data.lCustomerDtlReportList;
                            $("#soaConsolidatedGrid").jqGrid('clearGridData'); 
                            if($scope.soa.usercomp == 'C0001' || $scope.soa.usercomp == 'C0002'){
                                $scope.populatesoaConsolidatedGrid(data.lCustomerDtlReportList);
                                }
                            else{
                                $scope.populatesoaConsolidatedGridOthers(data.lCustomerDtlReportList); 
                            }
                            
                        }else{
                            
                        }
                        
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                }else{
                        logger.logError("Please select Company");
                }
            }else{
                $scope.isConsolidated =true;
                if( $scope.soa.paymentCode !=''){
                    $http.post('app/proformasoa/getSOAConsolidatedReportPaymentCentreProforma', $scope.soa).success(function(data) {
                        if(data.success){
                            debugger;
                            console.log(data.lCustomerDtlReportList);
                            $("#soaConsolidatedGrid").jqGrid('clearGridData'); 
                            if($scope.soa.usercomp == 'C0001' || $scope.soa.usercomp == 'C0002'){
                                $scope.populatesoaConsolidatedGridPCWISE(data.lCustomerDtlReportList);
                                }
                            else{
                                $scope.populatesoaConsolidatedGridPCWISEOthers(data.lCustomerDtlReportList);
                            }
                            
                        }else{
                            
                        }
                        
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                }else{
                        logger.logError("Please select Payment centre");
                }
            }
        }
        
        
    };

    
    
    $scope.exportsoaCustomerExcel = function(trialBalanceForm){
        debugger;
        $scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());

        if (new validationService().checkFormValidity(trialBalanceForm)) {
            $http.post('app/proformasoa/exportSOACustomerReport',$scope.soa).success(function(data) {
                if(data){
                    debugger;
                    $("#SOACustomerExport").bind('click', function() {
                    });
                    $('#SOACustomerExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
        else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(trialBalanceForm.$validationSummary), 555000, 'trustedHtml');
        }
        

    }
    
    $scope.exportsoaConsolidatedExcel = function(){
        debugger;
        $scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());
        console.log($scope.soa);
        $scope.soa.expFlag = 'G';
        
        if(!$scope.isPayementCentre){
        if( $scope.soa.companyCode !=''){
            $http.post('app/proformasoa/exportSOAconsolidatedReport',$scope.soa).success(function(data) {
                if(data){
                    debugger;
                    $("#SOACustomerExport").bind('click', function() {
                    });
                    $('#SOACustomerExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
            else{
                logger.logError("Please select Company");
        }
        }else{  if( $scope.soa.paymentCode !=''){
            $http.post('app/proformasoa/exportSOAconsolidatedReportPaymentCentre',$scope.soa).success(function(data) {
                if(data){
                    debugger;
                    $("#SOACustomerExport").bind('click', function() {
                    });
                    $('#SOACustomerExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
            else{
                logger.logError("Please select Payment centre");
        }
       }
       
    }
    

    
    $scope.returnEmptyForUndefined=function(value){
        if(value==undefined)
            value="";
        
        return value;
    }
    
    $scope.populateSubLedgerGrid = function(ListData){
        debugger;
        var data=[];
        $("#soaCustomerGrid").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Payer Code', 'Payer Name','Current balance','Payment Center'],
            colModel:[
                {name:'payerCode',index:'payerCode', width:80, align:"left",searchoptions:{sopt:['cn']}},
                {name:'payerName',index:'payerName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               
                {name:'balanceAmount',index:'balanceAmount', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'paymentcentername',index:'paymentcentername', width:80,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                ],
            pager: "#soaCustomerPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            loadComplete: function () {
                var $grid = $('#soaCustomerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#soaCustomerGrid').jqGrid ('getRowData', row_id);
                $scope.soa.filterPayerCode =rowData.payerCode;
                $scope.soa.filterCustomerCode =$scope.soa.customerCode;
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/proformasoa/getSOACustomerDtlReport',$scope.soa).success(function(data) {
                 if(data.success){
                     debugger;
                     var dtllist =data.lCustomerDtlReportList;
                     console.log(dtllist);
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: dtllist,
                     colNames:['Transaction No.','Transaction Date','Transaction Amount','Received Amount','Balance Amount','Age in Days','Vessel','Voyage','Pol','Pod','Sailing Date','Service','Location'],
                     colModel:[
                            {name:'transactionNo',index:'transactionNo', width:200, align:"left",searchoptions:{sopt:['cn']}},

                            {name:'transactionDate',index:'transactionDate', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'transactionAmount',index:'transactionAmount', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'receivedAmount',index:'receivedAmount', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'balanceAmount',index:'balanceAmount', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'ageInDays',index:'exchangeRate', width:200, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'vessel',index:'bcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'voyage',index:'bcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},

                            {name:'pol',index:'tcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'pod',index:'tcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                        ],
                     autowidth: true,
                     height: '100%',
                     pager: pager_id,
                     sortname: 'num',
                     sortorder: "asc"
                    
                     }).jqGrid('setGridParam', { data : dtllist }).trigger("reloadGrid");
                 }
                
                }).error(function(dtllist) {
                });
             }
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
    $scope.populateSubLedgerGridOthers = function(ListData){
        debugger;
        var data=[];
        $("#soaCustomerGrid").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Payer Code', 'Payer Name','Current balance','Payment Center'],
            colModel:[
                {name:'payerCode',index:'payerCode', width:80, align:"left",searchoptions:{sopt:['cn']}},
                {name:'payerName',index:'payerName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               
                {name:'balanceAmount',index:'balanceAmount', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'paymentcentername',index:'paymentcentername', width:80,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                ],
            pager: "#soaCustomerPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            loadComplete: function () {
                var $grid = $('#soaCustomerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#soaCustomerGrid').jqGrid ('getRowData', row_id);
                $scope.soa.filterPayerCode =rowData.payerCode;
                $scope.soa.filterCustomerCode =$scope.soa.customerCode;
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/proformasoa/getSOACustomerDtlReport',$scope.soa).success(function(data) {
                 if(data.success){
                     debugger;
                     var dtllist =data.lCustomerDtlReportList;
                     console.log(dtllist);
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: dtllist,
                     colNames:['Transaction No.','Transaction Date','Transaction Amount','Received Amount','Balance Amount','Age in Days','Vessel','Voyage','Pol','Pod','Sailing Date','Service','Location'],
                     colModel:[
                            {name:'referenceNo',index:'referenceNo', width:200, align:"left",searchoptions:{sopt:['cn']}},

                            {name:'transactionDate',index:'transactionDate', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'transactionAmount',index:'transactionAmount', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'receivedAmount',index:'receivedAmount', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'balanceAmount',index:'balanceAmount', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'ageInDays',index:'exchangeRate', width:200, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'vessel',index:'bcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'voyage',index:'bcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},

                            {name:'pol',index:'tcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'pod',index:'tcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                        ],
                     autowidth: true,
                     height: '100%',
                     pager: pager_id,
                     sortname: 'num',
                     sortorder: "asc"
                    
                     }).jqGrid('setGridParam', { data : dtllist }).trigger("reloadGrid");
                 }
                
                }).error(function(dtllist) {
                });
             }
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
    
    $scope.populateSubLedgerGridPCWise = function(ListData){
        debugger;
        var data=[];
        $("#soaCustomerGrid").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Payer Code', 'Payer Name','Current balance','Payment Center'],
            colModel:[
                {name:'payerCode',index:'payerCode', width:80, align:"left",searchoptions:{sopt:['cn']}},
                {name:'payerName',index:'payerName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               
                {name:'balanceAmount',index:'balanceAmount', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'paymentcentername',index:'paymentcentername', width:80,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                ],
            pager: "#soaCustomerPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            loadComplete: function () {
                var $grid = $('#soaCustomerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#soaCustomerGrid').jqGrid ('getRowData', row_id);
                $scope.soa.filterPayerCode =rowData.payerCode;
                $scope.soa.filterCustomerCode =$scope.soa.customerCode;
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/proformasoa/getSOACustomerDtlReport',$scope.soa).success(function(data) {
                 if(data.success){
                     debugger;
                     var dtllist =data.lCustomerDtlReportList;
                     console.log(dtllist);
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: dtllist,
                     colNames:['Transaction No.','Reference No.','Transaction Date','Transaction Amount','Received Amount','Balance Amount','Age in Days','Vessel','Voyage','Pol','Pod','Sailing Date','Service','Location'],
                     colModel:[
                            {name:'transactionNo',index:'transactionNo', width:200, align:"left",searchoptions:{sopt:['cn']}},
                            {name:'referenceNo',index:'referenceNo', width:200, align:"left",searchoptions:{sopt:['cn']}},

                            {name:'transactionDate',index:'transactionDate', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'transactionAmount',index:'transactionAmount', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'receivedAmount',index:'receivedAmount', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'balanceAmount',index:'balanceAmount', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'ageInDays',index:'exchangeRate', width:200, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'vessel',index:'bcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'voyage',index:'bcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},

                            {name:'pol',index:'tcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'pod',index:'tcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                        ],
                     autowidth: true,
                     height: '100%',
                     pager: pager_id,
                     sortname: 'num',
                     sortorder: "asc"
                    
                     }).jqGrid('setGridParam', { data : dtllist }).trigger("reloadGrid");
                 }
                
                }).error(function(dtllist) {
                });
             }
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
    
    $scope.populateSubLedgerGridPCWiseOthers = function(ListData){
        debugger;
        var data=[];
        $("#soaCustomerGrid").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Payer Code', 'Payer Name','Current balance','Payment Center'],
            colModel:[
                {name:'payerCode',index:'payerCode', width:80, align:"left",searchoptions:{sopt:['cn']}},
                {name:'payerName',index:'payerName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               
                {name:'balanceAmount',index:'balanceAmount', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'paymentcentername',index:'paymentcentername', width:80,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                ],
            pager: "#soaCustomerPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            loadComplete: function () {
                var $grid = $('#soaCustomerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#soaCustomerGrid').jqGrid ('getRowData', row_id);
                $scope.soa.filterPayerCode =rowData.payerCode;
                $scope.soa.filterCustomerCode =$scope.soa.customerCode;
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/proformasoa/getSOACustomerDtlReport',$scope.soa).success(function(data) {
                 if(data.success){
                     debugger;
                     var dtllist =data.lCustomerDtlReportList;
                     console.log(dtllist);
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: dtllist,
                     colNames:['Transaction No.','Transaction Date','Transaction Amount','Received Amount','Balance Amount','Age in Days','Vessel','Voyage','Pol','Pod','Sailing Date','Service','Location'],
                     colModel:[
                            {name:'referenceNo',index:'referenceNo', width:200, align:"left",searchoptions:{sopt:['cn']}},

                            {name:'transactionDate',index:'transactionDate', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'transactionAmount',index:'transactionAmount', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'receivedAmount',index:'receivedAmount', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'balanceAmount',index:'balanceAmount', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'ageInDays',index:'exchangeRate', width:200, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'vessel',index:'bcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'voyage',index:'bcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},

                            {name:'pol',index:'tcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'pod',index:'tcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                        ],
                     autowidth: true,
                     height: '100%',
                     pager: pager_id,
                     sortname: 'num',
                     sortorder: "asc"
                    
                     }).jqGrid('setGridParam', { data : dtllist }).trigger("reloadGrid");
                 }
                
                }).error(function(dtllist) {
                });
             }
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    $scope.populatesoaConsolidatedGrid = function(ListData){
        debugger;
        var data=[];
        $("#soaConsolidatedGrid").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Payer Code','Payer name','Transaction No.','Transaction Date','Inv Amt','TOTAL Amt','TC Amount','Voyage','Pol','Pod','Sailing Date','Service','Age in Days','Country','Payment Center'],
            colModel:[
                    {name:'payerCode',index:'payerCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'payerName',index:'payerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   
                   {name:'transactionNo',index:'transactionNo', width:100, align:"left",searchoptions:{sopt:['cn']}},

                   {name:'transactionDate',index:'transactionDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionAmount',index:'transactionAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:true, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmount',index:'balanceAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'tcAmount',index:'tcAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'voyage',index:'bcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'ageInDays',index:'ageInDays', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'paymentcentername',index:'paymentcentername', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               ],
            pager: "#soaConsolidatedPage",
            viewrecords: true,
            ignoreCase: true,
            
            loadComplete: function () {
                var $grid = $('#soaCustomerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
    }
            
       
    $scope.populatesoaConsolidatedGridOthers = function(ListData){
        debugger;
        var data=[];
        $("#soaConsolidatedGrid").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Payer Code','Payer name','Transaction No.','Transaction Date','Inv Amt','TOTAL Amt','TC Amount','Voyage','Pol','Pod','Sailing Date','Service','Age in Days','Country','Payment Center'],
            colModel:[
                    {name:'payerCode',index:'payerCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'payerName',index:'payerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   
                   {name:'referenceNo',index:'referenceNo', width:100, align:"left",searchoptions:{sopt:['cn']}},

                   {name:'transactionDate',index:'transactionDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionAmount',index:'transactionAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:true, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmount',index:'balanceAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'tcAmount',index:'tcAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'voyage',index:'bcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'ageInDays',index:'ageInDays', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'paymentcentername',index:'paymentcentername', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               ],
            pager: "#soaConsolidatedPage",
            viewrecords: true,
            ignoreCase: true,
            
            loadComplete: function () {
                var $grid = $('#soaCustomerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
    }
            
       
        
    $scope.populatesoaConsolidatedGridPCWISE = function(ListData){
        debugger;
        var data=[];
        $("#soaConsolidatedGrid").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Payer Code','Payer name','Transaction No.','Reference No.','Transaction Date','Inv Amt','TOTAL Amt','TC Amount','Voyage','Pol','Pod','Sailing Date','Service','Age in Days','Country','Payment Center'],
            colModel:[
                    {name:'payerCode',index:'payerCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'payerName',index:'payerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   
                   {name:'transactionNo',index:'transactionNo', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'referenceNo',index:'referenceNo', width:100, align:"left",searchoptions:{sopt:['cn']}},

                   {name:'transactionDate',index:'transactionDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionAmount',index:'transactionAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:true, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmount',index:'balanceAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'tcAmount',index:'tcAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'voyage',index:'bcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'ageInDays',index:'ageInDays', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'paymentcentername',index:'paymentcentername', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               ],
            pager: "#soaConsolidatedPage",
            viewrecords: true,
            ignoreCase: true,
            
            loadComplete: function () {
                var $grid = $('#soaCustomerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
    }
           
    $scope.populatesoaConsolidatedGridPCWISEOthers = function(ListData){
        debugger;
        var data=[];
        $("#soaConsolidatedGrid").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Payer Code','Payer name','Transaction No.','Transaction Date','Inv Amt','TOTAL Amt','TC Amount','Voyage','Pol','Pod','Sailing Date','Service','Age in Days','Country','Payment Center'],
            colModel:[
                    {name:'payerCode',index:'payerCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'payerName',index:'payerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   
                   {name:'referenceNo',index:'referenceNo', width:100, align:"left",searchoptions:{sopt:['cn']}},

                   {name:'transactionDate',index:'transactionDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionAmount',index:'transactionAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:true, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmount',index:'balanceAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'tcAmount',index:'tcAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'voyage',index:'bcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'ageInDays',index:'ageInDays', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'paymentcentername',index:'paymentcentername', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               ],
            pager: "#soaConsolidatedPage",
            viewrecords: true,
            ignoreCase: true,
            
            loadComplete: function () {
                var $grid = $('#soaCustomerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
    }
    
    $scope.populatesoaConsolidatedGridInv = function(ListData){
        debugger;
        var data=[];
        $("#soaConsolidatedGridinv").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Payer Code','Payer name','Transaction No.','Transaction Date','Inv Amt','TOTAL Amt','TC Amount','Voyage','Pol','Pod','Sailing Date','Service','Age in Days','Country','Payment Center'],
            colModel:[
                    {name:'payerCode',index:'payerCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'payerName',index:'payerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionNo',index:'transactionNo', width:100, align:"left",searchoptions:{sopt:['cn']}},

                   {name:'transactionDate',index:'transactionDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionAmount',index:'transactionAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmount',index:'balanceAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'tcAmount',index:'tcAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'voyage',index:'voyage', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'ageInDays',index:'ageInDays', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'paymentcentername',index:'paymentcentername', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               ],
            pager: "#soaConsolidatedPageinv",
            viewrecords: true,
            ignoreCase: true, 
            loadComplete: function () {
                var $grid = $('#soaCustomerGridinv');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
    
    $scope.populatesoaConsolidatedGridInvOthers = function(ListData){
        debugger;
        var data=[];
        $("#soaConsolidatedGridinv").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Payer Code','Payer name','Transaction No.','Transaction Date','Inv Amt','TOTAL Amt','TC Amount','Voyage','Pol','Pod','Sailing Date','Service','Age in Days','Country','Payment Center'],
            colModel:[
                    {name:'payerCode',index:'payerCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'payerName',index:'payerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'referenceNo',index:'referenceNo', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'transactionDate',index:'transactionDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionAmount',index:'transactionAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmount',index:'balanceAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'tcAmount',index:'tcAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'voyage',index:'voyage', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'ageInDays',index:'ageInDays', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'paymentcentername',index:'paymentcentername', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               ],
            pager: "#soaConsolidatedPageinv",
            viewrecords: true,
            ignoreCase: true, 
            loadComplete: function () {
                var $grid = $('#soaCustomerGridinv');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
    
    $scope.populatesoaConsolidatedGridInvPCWise = function(ListData){
        debugger;
        var data=[];
        $("#soaConsolidatedGridinv").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Payer Code','Payer name','Transaction No.','Reference No.','Transaction Date','Inv Amt','TOTAL Amt','TC Amount','Voyage','Pol','Pod','Sailing Date','Service','Age in Days','Country','Payment Center'],
            colModel:[
                    {name:'payerCode',index:'payerCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'payerName',index:'payerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionNo',index:'transactionNo', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'referenceNo',index:'referenceNo', width:100, align:"left",searchoptions:{sopt:['cn']}},

                   {name:'transactionDate',index:'transactionDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionAmount',index:'transactionAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmount',index:'balanceAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'tcAmount',index:'tcAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'voyage',index:'voyage', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'ageInDays',index:'ageInDays', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'paymentcentername',index:'paymentcentername', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               ],
            pager: "#soaConsolidatedPageinv",
            viewrecords: true,
            ignoreCase: true, 
            loadComplete: function () {
                var $grid = $('#soaCustomerGridinv');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
    
    $scope.populatesoaConsolidatedGridInvPCWiseOthers = function(ListData){
        debugger;
        var data=[];
        $("#soaConsolidatedGridinv").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Payer Code','Payer name','Transaction No.','Transaction Date','Inv Amt','TOTAL Amt','TC Amount','Voyage','Pol','Pod','Sailing Date','Service','Age in Days','Country','Payment Center'],
            colModel:[
                    {name:'payerCode',index:'payerCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'payerName',index:'payerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'referenceNo',index:'referenceNo', width:100, align:"left",searchoptions:{sopt:['cn']}},

                   {name:'transactionDate',index:'transactionDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionAmount',index:'transactionAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmount',index:'balanceAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'tcAmount',index:'tcAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'voyage',index:'voyage', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'ageInDays',index:'ageInDays', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'paymentcentername',index:'paymentcentername', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               ],
            pager: "#soaConsolidatedPageinv",
            viewrecords: true,
            ignoreCase: true, 
            loadComplete: function () {
                var $grid = $('#soaCustomerGridinv');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
   

});