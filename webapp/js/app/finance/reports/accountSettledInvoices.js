'use strict';
app.controller('accountSettledInvoicesCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter,$timeout) {

    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    
    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    
    
    $('#tb_week').datetimepicker({
        format : 'DD/MM/YYYY',
        calendarWeeks: true
    });

    $scope.accountSettledInvoices = {
            companyCode: 'C0001',
            fromDate: '',
            toDate: '',
            mloCode: '',
            invoice: '',
            docNo: '',
            docDate: '',
            recNo: '',
            recDt: '',
            chqNo: '',
            chqDt: '',
            localAmt:'',
            usdAmt :'',
            postedBy:'',
            invoiceType:'',
            bulkInvoice:[],
            invoices:''
    };

    
    $scope.formreset = function() {
        $scope.accountSettledInvoices = {};
    };
    //$scope.pageCounters = [ 10,15, 25, 50, 75, 100, 125,150 ];
    $scope.index=[];
    $scope.checked = [];
    var index="";
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon=true;
    $scope.hideDeleteIcon=true;
    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.rowCollectionAg = [];

    $scope.displayedCollection = [];
    $scope.displayedCollectionAg = [];


    $scope.subGroupList = [];
    $scope.companyList = [];
    $scope.mloList = [];
    $scope.invoiceListDropdown = [];
    $scope.jvcode ='';
    $scope.accountSettledInvoices.invoice = $("#invoice .selectivity-single-select-input").val();

    
    
    $('#invoice').on('selectivity-selected', function(obj) {
        $scope.accountSettledInvoices.invoice = obj.id;
    });
    $('#invoice').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.accountSettledInvoices.invoice = '';
        }
    });
    
    $('#invoice').selectivity({
        ajax : {
            url : 'app/accountSettledInvoiceController/getInvoiceList',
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
                console.log("ASI")
                 console.log(data)
                return {
                  
                    results : data,
                    more : (offset + data.length > data.total_count)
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
    
    
    
    
    
    
    
    $scope.getDropDownList = function() {
      
       /* 
        $http.get('app/accountSettledInvoiceController/getCompanyList').success(function(data) {
            $scope.companyList = data;
        }).error(function(data) {
        });*/
        
        $http.get('app/accountSettledInvoiceController/getUserList').success(function(data) {
            debugger;
            $scope.userList=data;
        }).error(function(data) {
        });
        
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(data) {
            $scope.companyList=data;
        }).error(function(data) {
        });
        
        $http.get('app/accountSettledInvoiceController/getInvoiceList').success(function(data) {
            debugger;
            $scope.invoiceListDropdown = data;
        }).error(function(data) {
        });
        
        $http.get('app/accountSettledInvoiceController/getMloList').success(function(data) {
            debugger;
            $scope.mloList = data;
        }).error(function(data) {
        });
        
        
//        $scope.$watch('accountSettledInvoices.mloCode',function(newValue,oldValue){
//            console.log(newValue);
//            if(newValue != null && newValue != undefined)
//                {
//                $http.get('app/accountSettledInvoiceController/getInvoiceListForMlo?mloCode='+newValue).success(function(datas) {
//                    
//                    debugger;
//                    $scope.invoiceList = datas;
//                }).error(function(data) {
//
//                });
//                }
//        });
    };
        

    
    $scope.getDropDownList();
    
    $scope.isViewAg=false;
    $scope.isViewPyr = false;
    $scope.isbulkprint = false;

    
 $scope.invoiceTypeList =[];
    
    var data4 ={
            'id':'Sel',
            'text':'Select'
    };
    
    $scope.invoiceTypeList.push(data4);
    
    var data ={
            'id':'MGI',
            'text':'General Invoice'
    };
    
    $scope.invoiceTypeList.push(data);
    
    var data1 ={
            'id':'RRI',
            'text':'Freight Invoice'
    };
    $scope.invoiceTypeList.push(data1);
    
    var data2 ={
            'id':'PHC',
            'text':'PHC Invoice'
    };

    $scope.invoiceTypeList.push(data2);
    
    var data3 ={
            'id':'MCN',
            'text':'Credit Note'
    };

    $scope.invoiceTypeList.push(data3);
    
    var data4 ={
            'id':'MDN',
            'text':'Debit Note'
    };

    $scope.invoiceTypeList.push(data4);
    
    var data5 ={
            'id':'SF',
            'text':'Safeen Invoice'
    };

    $scope.invoiceTypeList.push(data5);
    
    $scope.$watch('accountSettledInvoices.invoiceType', function(newValue, oldValue) {
        $scope.invoiceListbulk=[];
        if(newValue == 'MGI')
        {
            angular.forEach($scope.rowCollection, function (row,index) {
                debugger;
                if(row.docNo.indexOf(newValue) > -1)
                {
                    var obj={
                            'id':row.docNo,
                            'text':row.docNo
                    }
                    $scope.invoiceListbulk.push(obj);
                }
            });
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
            
            $timeout(function() {
                $('#txtInvoice').multiselect('deselectAll', false);
                $('#txtInvoice').multiselect('updateButtonText');
                $("#txtInvoice").multiselect('rebuild');
            
            }, 2, false);
            console.log($scope.invoiceListbulk);
        }
        else if(newValue == 'RRI')
        {                
//            alert("hello");

            angular.forEach($scope.rowCollection, function (row,index) {

                debugger;
                if(row.docNo.indexOf('IN') > -1)
                {
                    var obj={
                            'id':row.docNo,
                            'text':row.docNo
                    }
                    $scope.invoiceListbulk.push(obj);
                }
            });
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
            
            $timeout(function() {
                $('#txtInvoice').multiselect('deselectAll', false);
                $('#txtInvoice').multiselect('updateButtonText');
                $("#txtInvoice").multiselect('rebuild');
            
            }, 2, false);
            console.log($scope.invoiceListbulk);
        }
        else if(newValue == 'PHC')
        {
            angular.forEach($scope.rowCollection, function (row,index) {
                debugger;
                if(row.docNo.indexOf(newValue) > -1)
                {
                    var obj={
                            'id':row.docNo,
                            'text':row.docNo
                    }
                    $scope.invoiceListbulk.push(obj);
                }
            });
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
            
            $timeout(function() {
                $('#txtInvoice').multiselect('deselectAll', false);
                $('#txtInvoice').multiselect('updateButtonText');
                $("#txtInvoice").multiselect('rebuild');
            
            }, 2, false);
            console.log($scope.invoiceListbulk);
        }
        else if(newValue == 'MCN')
        {
            angular.forEach($scope.rowCollection, function (row,index) {
                debugger;
                if(row.docNo.indexOf(newValue) > -1)
                {
                    var obj={
                            'id':row.docNo,
                            'text':row.docNo
                    }
                    $scope.invoiceListbulk.push(obj);
                }
            });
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
            
            $timeout(function() {
                $('#txtInvoice').multiselect('deselectAll', false);
                $('#txtInvoice').multiselect('updateButtonText');
                $("#txtInvoice").multiselect('rebuild');
            
            }, 2, false);
            console.log($scope.invoiceListbulk);
        }
        else if(newValue == 'MDN')
        {
            angular.forEach($scope.rowCollection, function (row,index) {
                debugger;
                if(row.docNo.indexOf(newValue) > -1)
                {
                    var obj={
                            'id':row.docNo,
                            'text':row.docNo
                    }
                    $scope.invoiceListbulk.push(obj);
                }
            });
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
            
            $timeout(function() {
                $('#txtInvoice').multiselect('deselectAll', false);
                $('#txtInvoice').multiselect('updateButtonText');
                $("#txtInvoice").multiselect('rebuild');
            
            }, 2, false);
            console.log($scope.invoiceListbulk);
        }else if(newValue == 'SF')
        {
            angular.forEach($scope.rowCollection, function (row,index) {
                debugger;
                if(row.docNo.indexOf(newValue) > -1)
                {
                    var obj={
                            'id':row.docNo,
                            'text':row.docNo
                    }
                    $scope.invoiceListbulk.push(obj);
                }
            });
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
            
            $timeout(function() {
                $('#txtInvoice').multiselect('deselectAll', false);
                $('#txtInvoice').multiselect('updateButtonText');
                $("#txtInvoice").multiselect('rebuild');
            
            }, 2, false);
            console.log($scope.invoiceListbulk);
        }
    });
    $scope.ViewaccountSettledInvoicesReport = function(){
        debugger;
        $scope.rowCollectionAg =[];
        $scope.rowCollection =[];
        $scope.rowCollection1 =[];
        $scope.accountSettledInvoices.fromDate = $('#fromDate').val();
        $scope.accountSettledInvoices.toDate = $('#toDate').val();
        if( $scope.accountSettledInvoices.companyCode !=''){
            
            $http.post('app/accountSettledInvoiceController/getAccountSettledInvoiceReport', $scope.accountSettledInvoices).success(function(data) {
                console.log("data??????>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
                console.log(data.accountSettledInvoiceList[0]);
                 if (data.success == true) {
                    $scope.rowCollection = $scope.rowCollection.concat(data.accountSettledInvoiceList);
                    if(data.accountSettledInvoiceList.length==0){
                        logger.logError("No Records Found!...");
                    }
                }else{
                    logger.logError("Some errors occured.Please try again!...");
                } 
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            if($scope.accountSettledInvoices.companyCode ==null || $scope.accountSettledInvoices.companyCode ==undefined ||$scope.accountSettledInvoices.companyCode ==''){
                logger.logError("Please select Company");
            }
                
        }
    };
 $scope.bulkPrint=function(){
        
        var invoice = "";
        if($scope.accountSettledInvoices.docNo.length>0){
            var invoice = '';
            angular.forEach($scope.accountSettledInvoices.docNo, function (item, key) {
//                alert("inside bulokprint");
                debugger;
                if($scope.accountSettledInvoices.docNo.length>0){
                    debugger;
                    if($scope.accountSettledInvoices.docNo[key]!=undefined){
                        if(invoice==""){
                            invoice = item.id;
                        }else{
                            invoice +=","+ item.id;
                        }       
                        $scope.accountSettledInvoices.invoices = invoice;
                    }                             
                }                              
            });
            debugger;
            console.log($scope.accountSettledInvoices);
        }else{
            $scope.accountSettledInvoices.invoices = '';
        }
        
        if($scope.accountSettledInvoices.invoiceType=='PHC'){
            var url = 'app/PHCInvoice/bulkPrint?phcInvoiceNos='+$scope.accountSettledInvoices.invoices;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();    
        }else if($scope.accountSettledInvoices.invoiceType=='RRI'){
            var url = 'app/invoice/bulkPrint?invoiceno=' + $scope.accountSettledInvoices.invoices + '&selectedDropDown=both';
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }else if($scope.accountSettledInvoices.invoiceType=='MGI'){
            var url = 'app/generalinvoice/bulkPrint?invoiceNos='+$scope.accountSettledInvoices.invoices;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }else if($scope.accountSettledInvoices.invoiceType=='MCN'){
            var url = 'app/creditNote/bulkPrint?creditNoteCodes='+$scope.accountSettledInvoices.invoices;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }else if($scope.accountSettledInvoices.invoiceType=='MDN'){
            var url = 'app/debitnote/bulkPrint?creditNoteCodes='+$scope.accountSettledInvoices.invoices;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }else if($scope.accountSettledInvoices.invoiceType=='SF'){
            var url = 'app/safeenInvoice/print?invoiceno=' + $scope.accountSettledInvoices.invoices + '&selectedDropDown=both';
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }
        
    }
    
    $scope.report = function(){
        $scope.isbulkprint = true;
        debugger;
        $scope.rowCollectionAg =[];
        $scope.rowCollection =[];
        $scope.rowCollection1 =[];
        $scope.accountSettledInvoices.fromDate = $('#fromDate').val();
        $scope.accountSettledInvoices.toDate = $('#toDate').val();
        if( $scope.accountSettledInvoices.companyCode !=''){
            
            $http.post('app/accountSettledInvoiceController/getAccountSettledInvoiceReport', $scope.accountSettledInvoices).success(function(data) {
                console.log("data??????>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
                console.log(data.accountSettledInvoiceList[0]);
                 if (data.success == true) {
                    $scope.rowCollection = $scope.rowCollection.concat(data.accountSettledInvoiceList);
                    
                    $scope.invoiceListbulk=[];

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
                    
                    $timeout(function() {
                        $('#txtInvoice').multiselect('deselectAll', false);
                        $('#txtInvoice').multiselect('updateButtonText');
                        $("#txtInvoice").multiselect('rebuild');
                    
                    }, 2, false);
                    if(data.accountSettledInvoiceList.length==0){
                        logger.logError("No Records Found!...");
                    }
                }else{
                    logger.logError("Some errors occured.Please try again!...");
                } 
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            if($scope.accountSettledInvoices.companyCode ==null || $scope.accountSettledInvoices.companyCode ==undefined ||$scope.accountSettledInvoices.companyCode ==''){
                logger.logError("Please select Company");
            }
                
        }
    };
    
    
    $scope.ViewaccountSettledPayerReport = function(){
        
        $scope.isViewPyr = true;
        $scope.isbulkprint = false;

       
        
        debugger;
        $scope.rowCollection1 =[];
        $scope.rowCollectionAg =[];
        $scope.rowCollection =[];
        $scope.accountSettledInvoices.fromDate = $('#fromDate').val();
        $scope.accountSettledInvoices.toDate = $('#toDate').val();
        $scope.accountSettledInvoices.invoice = $("#invoice .selectivity-single-select-input").val();
        if( $scope.accountSettledInvoices.companyCode !=''){
            
            $http.post('app/accountSettledInvoiceController/getAccountSettledPayerReport', $scope.accountSettledInvoices).success(function(data) {
                console.log("data??????>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
                console.log(data.accountSettledInvoiceList[0]);
                 if (data.success == true) {
                    $scope.rowCollection1 = $scope.rowCollection1.concat(data.accountSettledInvoiceList);
                    if(data.accountSettledInvoiceList.length==0){
                        logger.logError("No Records Found!...");
                    }
                }else{
                    logger.logError("Some errors occured.Please try again!...");
                } 
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            if($scope.accountSettledInvoices.companyCode ==null || $scope.accountSettledInvoices.companyCode ==undefined ||$scope.accountSettledInvoices.companyCode ==''){
                logger.logError("Please select Company");
            }
                
        }
    };
    
    
    
    
    $scope.ViewaccountSettledInvoicesReportag = function(){
        debugger;
        $scope.isViewAg=true;
        $scope.rowCollection1 =[];
        $scope.rowCollection =[];
        $scope.rowCollectionAg =[];
        $scope.accountSettledInvoices.fromDate = $('#fromDate').val();
        $scope.accountSettledInvoices.toDate = $('#toDate').val();
        if( $scope.accountSettledInvoices.companyCode !=''){
            
            $http.post('app/accountSettledInvoiceController/getAccountSettledInvoiceReportag', $scope.accountSettledInvoices).success(function(data) {
                console.log("data??????>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
                console.log(data.accountSettledInvoiceListAg[0]);
                 if (data.success == true) {
                    $scope.rowCollectionAg = $scope.rowCollectionAg.concat(data.accountSettledInvoiceListAg);
                    if(data.accountSettledInvoiceListAg.length==0){
                        logger.logError("No Records Found!...");
                    }
                }else{
                    logger.logError("Some errors occured.Please try again!...");
                } 
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            if($scope.accountSettledInvoices.companyCode ==null || $scope.accountSettledInvoices.companyCode ==undefined ||$scope.accountSettledInvoices.companyCode ==''){
                logger.logError("Please select Company");
            }
                
        }
    };
    
    $scope.exportaccountSettledInvoicesExcel = function(){
        $scope.accountSettledInvoices.fromDate = $('#fromDate').val();
        $scope.accountSettledInvoices.toDate = $('#toDate').val();
        if( $scope.accountSettledInvoices.companyCode !=''){
            
            $http.post('app/accountSettledInvoiceController/excelExport', $scope.accountSettledInvoices).success(function(data) {
                console.log(data);
                if (data.success == true) {
                    $("#AccountSettledInvoicesExport").bind('click', function() {
                    });
                    $('#AccountSettledInvoicesExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logError("Failed to Export!..");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            if($scope.accountSettledInvoices.companyCode ==null || $scope.accountSettledInvoices.companyCode ==undefined ||$scope.accountSettledInvoices.companyCode ==''){
                logger.logError("Please select Company");
            } 
                
        }
        
        
       
    }
    
    
    
    $scope.exportaccountSettledPayerwiseExcel = function(){
        $scope.accountSettledInvoices.fromDate = $('#fromDate').val();
        $scope.accountSettledInvoices.toDate = $('#toDate').val();
        if( $scope.accountSettledInvoices.companyCode !=''){
            
            $http.post('app/accountSettledInvoiceController/excelExport1', $scope.accountSettledInvoices).success(function(data) {
                console.log(data);
                if (data.success == true) {
                    $("#AccountSettledPayerWiseExport").bind('click', function() {
                    });
                    $('#AccountSettledPayerWiseExport').simulateClick1('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logError("Failed to Export!..");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            if($scope.accountSettledInvoices.companyCode ==null || $scope.accountSettledInvoices.companyCode ==undefined ||$scope.accountSettledInvoices.companyCode ==''){
                logger.logError("Please select Company");
            } 
                
        }
        
        
       
    }
    
    
    
    
    $.fn.simulateClick1 = function() {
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
    
    
    $scope.exportaccountSettledInvoicesExcelag = function(){
        $scope.accountSettledInvoices.fromDate = $('#fromDate').val();
        $scope.accountSettledInvoices.toDate = $('#toDate').val();
        if( $scope.accountSettledInvoices.companyCode !=''){
            
            $http.post('app/accountSettledInvoiceController/excelExportag', $scope.accountSettledInvoices).success(function(data) {
                console.log(data);
                if (data.success == true) {
                    $("#AgentCollectionExport").bind('click', function() {
                    });
                    $('#AgentCollectionExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logError("Failed to Export!..");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            if($scope.accountSettledInvoices.companyCode ==null || $scope.accountSettledInvoices.companyCode ==undefined ||$scope.accountSettledInvoices.companyCode ==''){
                logger.logError("Please select Company");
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
    
   
    
});


