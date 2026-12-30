app.controller('customerOutstandingReportController', function($scope, $rootScope, 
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
            countryCode:'C0000' ,
            limit : 20,
            companyCodes:[]
            
    }
    $scope.countryList=[];
    $('#soaFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    $('#soaToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $scope.companyList = [];
    $("#txtCompanyCode").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
        enableCaseInsensitiveFiltering: true,
        onDropdownHide: function (event) {
            
        }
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
        
    $scope.payerCountryList = [];
    $scope.getPayerCountry = function() {
        
        var data = {};
        data["id"] = "C0000";
        data["text"] = "All";
        $scope.payerCountryList.push(data);
        
          data = {};
        data["id"] = "C0001";
        data["text"] = "Dubai";
        $scope.payerCountryList.push(data);

        data = {};
        data["id"] = "C0003";
        data["text"] = "Singapore";
        $scope.payerCountryList.push(data);

        data = {};
        data["id"] = "C0017";
        data["text"] = "India";
        $scope.payerCountryList.push(data);

    }
    $scope.getPayerCountry();
    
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
  /*      console.log("soa " + $('#form_code_id').val())
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(data) {
            $scope.companyList = data;
            console.log($scope.companyList);
        }).error(function(data) {
        });
        */
        $("#txtCompanyCode").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
        $('#txtCompanyCode').multiselect('deselectAll', false);
        $('#txtCompanyCode').multiselect('updateButtonText');
        $("#txtCompanyCode").multiselect('rebuild');
        console.log($('#form_code_id').val());
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
            debugger;           
            $scope.companyList = datas;   
            
            if ($scope.companyList && $scope.companyList.length > 0) {
                // Must be an array for 'multiple' select
                var defaultId = $scope.companyList[0].id;
                $scope.soa.companyCodes = [defaultId]; 
            }
            
            $timeout(function() {
                var $el = $('#txtCompanyCode');
                // Rebuild is necessary to sync the jQuery plugin with the new Angular data
                $el.multiselect('rebuild');
                
                // Explicitly select the value to ensure the button text updates
                if ($scope.soa.companyCodes.length > 0) {
                    $el.multiselect('select', $scope.soa.companyCodes);
                }
                
                // Styling fix
                $(".multiselect").addClass("width_100 input-sm line-height-5");
            }, 50); // Increased slightly to ensure ng-options has finished rendering
        });
        
        $http.get('app/receivable/getPaymentCentreList').success(function(data) {
            $scope.paymentList = data;
        }).error(function(data) {
        });
        
        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
            $scope.payerList = [];
            $scope.payerList = datas;
            }).error(function(datas) {
        }); 
        
        $http.get('app/payer/getListOfDropdowns').success(function(data) {
            $scope.paymentCenterList = data.paymentCenterList;
            $scope.paymentCenterListFilter = [];
            angular.forEach(data.paymentCenterList, function(paymentCenter){console.log(paymentCenter.text);
                if(paymentCenter.text == "DUBAI" || paymentCenter.text == "SINGAPORE" || paymentCenter.text == "INDIA"){
                    $scope.paymentCenterListFilter.push(paymentCenter);console.log("added");
                }                        
            });
            $scope.paymentCenterList = $scope.paymentCenterListFilter;
            console.log($scope.paymentCenterList);
        });
    
    };
    
    $scope.getList();
    
    $scope.formreset = function(){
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
                countryCode:'C0000' ,
                limit : 20
                
        }
      
    
    };
    
    $scope.$watch('soa.isCustomer', function(newValue, oldValue) {
        $scope.customerList = [];
        if (newValue == true) {
            $http.get('app/corgCustomerWise/getCustomerList').success(function(datas) {
                $scope.customerList = datas.mloList;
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
   
    
    $scope.viewoutstandingReport = function(trialBalanceForm){
        debugger;
        $scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());
        $scope.isConsolidated =false;
       // if (new validationService().checkFormValidity(trialBalanceForm)) {
        
        $scope.soa.companyCode='';
        
        if( $scope.soa.companyCodes.length == 0 ){
                    logger.logError("Please select Company or payment Centre");
                }else{
       // if($scope.soa.companyCodes.length>0){
            $scope.soa.companyCode=$scope.soa.companyCodes.join(",");
    //    }
        console.log($scope.soa.companyCode);
          
                  $http.post('app/receivable/getCustomerOutstandingRpt', $scope.soa).success(function(data) {
                if(data.success){
                    debugger;
                    $("#soaCustomerGrid").jqGrid('clearGridData'); 
                        $scope.populateSubLedgerGrid(data.lCustomerDtlReportList1); 
                    
                } 
                }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
           }
             
         
       /* }else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(trialBalanceForm.$validationSummary), 555000, 'trustedHtml');
        }*/
    };
    
    $scope.populateSubLedgerGrid = function(ListData){
        debugger;
        var data=[];
        $("#soaCustomerGrid").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: true,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Payer Code', 'Payer Name','Balance Amount','Balance Amount AED','0 -30 Days', '30-45 Days','45-60 Days','60 - 99 Days','Above 100 Days','Collected Amount','Payer Country','Company' ],
            colModel:[
                {name:'payergroupcode',index:'payergroupcode', width:50, align:"left",searchoptions:{sopt:['cn']}},
                {name:'payergroupname',index:'payergroupname', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                {name:'balanceAmount',index:'balanceAmount', width:40,align:"right", searchoptions:{sopt:['cn']},hidden:false
                    , template: "number",formatter: "number", formatoptions: {decimalSeparator:".", thousandsSeparator: ",", decimalPlaces: 0, defaultValue: '0'}},
                {name:'balanceAmountAed',index:'balanceAmountAed', width:40,align:"right", searchoptions:{sopt:['cn']},hidden:false
                    	, template: "number",formatter: "number", formatoptions: {decimalSeparator:".", thousandsSeparator: ",", decimalPlaces: 0, defaultValue: '0'}},
                {name:'days0to30',index:'days0to30', width:40,align:"right", searchoptions:{sopt:['cn']},hidden:false
                    , template: "number",formatter: "number", formatoptions: {decimalSeparator:".", thousandsSeparator: ",", decimalPlaces: 0, defaultValue: '0'}},
                {name:'days30to45',index:'days30to45', width:40,align:"right", searchoptions:{sopt:['cn']},hidden:false
                    , template: "number",formatter: "number", formatoptions: {decimalSeparator:".", thousandsSeparator: ",", decimalPlaces: 0, defaultValue: '0'}},
                {name:'days45to60',index:'days45to60', width:40,align:"right", searchoptions:{sopt:['cn']},hidden:false
                    , template: "number",formatter: "number", formatoptions: {decimalSeparator:".", thousandsSeparator: ",", decimalPlaces: 0, defaultValue: '0'}},
                {name:'days60andabove',index:'days60andabove', width:40,align:"right", searchoptions:{sopt:['cn']},hidden:false
                        , template: "number",formatter: "number", formatoptions: {decimalSeparator:".", thousandsSeparator: ",", decimalPlaces: 0, defaultValue: '0'}},
                {name:'days100andabove',index:'days100andabove', width:40,align:"right", searchoptions:{sopt:['cn']},hidden:false
                    , template: "number",formatter: "number", formatoptions: {decimalSeparator:".", thousandsSeparator: ",", decimalPlaces: 0, defaultValue: '0'}},
                {name:'collectedamount',index:'collectedamount', width:40,align:"right", searchoptions:{sopt:['cn']},hidden:false
                    , template: "number",formatter: "number", formatoptions: {decimalSeparator:".", thousandsSeparator: ",", decimalPlaces: 0, defaultValue: '0'}},
                {name:'countryname',index:'countryname', width:40,align:"right", searchoptions:{sopt:['cn']},hidden:false}, 
                {name:'company',index:'company', width:40,align:"right", searchoptions:{sopt:['cn']},hidden:false}, 
                
                ],
            pager: "#soaCustomerGrid",
            viewrecords: false,
            ignoreCase: true,
            subGrid: false,
            footerrow: false,
            loadComplete: function () {
                var balanceAmount=0,days0to30 = 0,days30to45=0,days45to60=0,days60andabove=0, days100andabove=0, collectedamount=0 ;
               var rows= jQuery("#soaCustomerGrid").jqGrid('getRowData');
               for(var i=0;i<rows.length;i++){
                  var row=rows[i];
                 
                  balanceAmount += Number(row['balanceAmount']);
                  days0to30 += Number(row['days0to30']);
                  days30to45 += Number(row['days30to45']);
                  days45to60 += Number(row['days45to60']);
                  days60andabove += Number(row['days60andabove']);
                  days100andabove += Number(row['days100andabove']);
                  days100andabove += Number(row['collectedamount']); 
              }
           
               $(this).jqGrid('footerData','set',{ customerName:'Total', balanceAmount:balanceAmount.toFixed(0)});
               $(this).jqGrid('footerData','set',{ customerName:'Total', days0to30:days0to30.toFixed(0)});
               $(this).jqGrid('footerData','set',{ customerName:'Total', days30to45:days30to45.toFixed(0)});
               $(this).jqGrid('footerData','set',{ customerName:'Total', days45to60:days45to60.toFixed(0)});
               $(this).jqGrid('footerData','set',{ customerName:'Total', days60andabove:days60andabove.toFixed(0)});
               $(this).jqGrid('footerData','set',{ customerName:'Total', days100andabove:days100andabove.toFixed(0)});
               $(this).jqGrid('footerData','set',{ customerName:'Total', collectedamount:collectedamount.toFixed(0)});
               
           },

           gridComplete: function() {
                  var $grid = $('#soaCustomerGrid');
                  var balanceAmount = $grid.jqGrid('getCol', 'balanceAmount', false, 'sum' );
                  var days0to30 = $grid.jqGrid('getCol', 'days0to30', false, 'sum' );
                  var days30to45 = $grid.jqGrid('getCol', 'days30to45', false, 'sum' );
                  var days45to60 = $grid.jqGrid('getCol', 'days45to60', false, 'sum' );
                  var days60andabove = $grid.jqGrid('getCol', 'days60andabove', false, 'sum' );
                  var days100andabove = $grid.jqGrid('getCol', 'days100andabove', false, 'sum' );
                  var collectedamount = $grid.jqGrid('getCol', 'collectedamount', false, 'sum' );
                  
                  $(this).jqGrid('footerData','set',{ groupHeadName:'Total',balanceAmount:balanceAmount,days0to30:days0to30,
                      days30to45:days30to45,days45to60:days45to60,days60andabove:days60andabove, days100andabove:days100andabove,
                      collectedamount:collectedamount });
              }, 
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
    $scope.exportoutstandingReport = function(){
        debugger;
        $scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());
        console.log($scope.soa);
        $scope.soa.companyCode='';
        
         if( $scope.soa.companyCodes.length == 0 ){
                    logger.logError("Please select Company or payment Centre");
                }else{
	
      //  if($scope.soa.companyCodes.length>0){
            $scope.soa.companyCode=$scope.soa.companyCodes.join(",");
    //    }
        console.log($scope.soa.companyCode);
        $scope.soa.expFlag = 'G';
        
            $http.post('app/receivable/exportCustomerOutstandingRpt',$scope.soa).success(function(data) {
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
    
    $scope.returnEmptyForUndefined=function(value){
        if(value==undefined)
            value="";
        
        return value;
    }
     
   

});