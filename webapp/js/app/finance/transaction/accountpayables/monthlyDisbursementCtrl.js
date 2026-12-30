'use strict';
app.controller('monthlyDisbursementCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter) {

    $('#gl_fromDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    
    $('#gl_toDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    $scope.monthlyDisbursement = {
            vendorCode:'',
            vendorName:'',
            fromDate:'',
            toDate:'',
            accountHeadCode:''
    };

    $scope.formreset = function() {
        $scope.monthlyDisbursement = {};
    };

    
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.subGroupList = [];
    $scope.companyList = [];
    
    $scope.getDropDownList = function() {
        $http.get('app/monthlydisbursement/getVendorList').success(function(data) {
            $scope.vendorList = data;
        }).error(function(data) {
        });        
      
    };
    
    $scope.getDropDownList();
    
    $scope.viewGeneralLedgerReport = function(){
        debugger;
        $scope.monthlyDisbursement.fromDate = $('#fromDate').val();
        $scope.monthlyDisbursement.toDate = $('#toDate').val();
        if(($scope.monthlyDisbursement.vendorCode!='')||($scope.monthlyDisbursement.toDate !='' && $scope.monthlyDisbursement.fromDate != '')){
            $http.post('app/monthlydisbursement/getGroupList', $scope.monthlyDisbursement).success(function(data) {
                if(data.success){
                    debugger;
                    console.log(data.lGeneralLedgerList);
                    $("#generalLedgerGrid").jqGrid('clearGridData'); 
                    $scope.populateGeneralLedgerGrid(data.monthlyDisbursementBeanList);
                }else{
                    
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            if(($scope.monthlyDisbursement.toDate =='' || $scope.monthlyDisbursement.fromDate == '') && $scope.monthlyDisbursement.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.monthlyDisbursement.companyCode =='')
                logger.logError("Please select Company");
            else if($scope.monthlyDisbursement.toDate =='' && $scope.monthlyDisbursement.fromDate == '')
                logger.logError("Please select valid date range");
        }
    };
    
    $scope.viewExcelExport = function(){
        debugger;
        $scope.monthlyDisbursement.fromDate = $('#fromDate').val();
        $scope.monthlyDisbursement.toDate = $('#toDate').val();
        if(($scope.monthlyDisbursement.vendorCode!='')||($scope.monthlyDisbursement.toDate !='' && $scope.monthlyDisbursement.fromDate != '')){
            $http.post('app/monthlydisbursement/exportExcel', $scope.monthlyDisbursement).success(function(data) {
                if(data){
                    debugger;
                    $("#GLExport").bind('click', function() {
                    });
                    $('#GLExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            if(($scope.monthlyDisbursement.toDate =='' || $scope.monthlyDisbursement.fromDate == '') && $scope.monthlyDisbursement.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.monthlyDisbursement.companyCode =='')
                logger.logError("Please select Company");
            else if($scope.monthlyDisbursement.toDate =='' && $scope.monthlyDisbursement.fromDate == '')
                logger.logError("Please select valid date range");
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

    $scope.populateGeneralLedgerGrid = function(sgListData){
        debugger;
        var data=[];
        $("#generalLedgerGrid").jqGrid({
            data: sgListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Vendor Code','Vendor Name','Opening Balance', 'Debit Local','Debit USD', 'Credit Local','Credit USD'],
            colModel:[
                {name:'vendorCode',index:'vendorCode', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:true},
                {name:'vendorName',index:'vendorName', width:80, align:"left",searchoptions:{sopt:['cn']}},
                {name:'openingBalance',index:'openingBalance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'debitLocal',index:'debitLocal', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'debitUsd',index:'debitUsd', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'creditLocal',index:'creditLocal', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'creditUsd',index:'creditUsd', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false}
                ],
            pager: "#generalLedgerPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            footerrow: true,
            loadComplete: function () {
                var $grid = $('#generalLedgerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
                $(this).jqGrid('footerData','set',{ subGroupName:'Total', bcDebit:debit,bcCredit:credit});
            },
           
          
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#generalLedgerGrid').jqGrid ('getRowData', row_id);
                $scope.monthlyDisbursement.vendorCode =rowData.vendorCode;
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/monthlydisbursement/getDibursementList',$scope.monthlyDisbursement).success(function(data) {
                 if(data.success){
                     debugger;
                     var glAHlevelDataList =data.monthlyDisbursementBeanList;
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: glAHlevelDataList,
                     colNames : [ 'Description', 'Debit Local','Debit USD', 'Credit Local','Credit USD'],
                     colModel:[
                         {name:'disbursementNo',index:'disbursementNo', width:80, align:"left",searchoptions:{sopt:['cn']}},
                         {name:'debitLocal',index:'debitLocal', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                         {name:'debitUsd',index:'debitUsd', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                         {name:'creditLocal',index:'creditLocal', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                         {name:'creditUsd',index:'creditUsd', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false}
                         ],
                     autowidth: true,
                     height: '100%',
                     pager: pager_id,
                     sortname: 'num',
                     sortorder: "asc",
                     // transaction level
                    /* subGrid: true,
                     subGridOptions: {
                         "plusicon" : 'ui-icon-plus',
                         "minusicon" : 'ui-icon-minus'
                     },*/
                     

                     footerrow: true,
/*
                     subGridRowExpanded: function(subgrid_child_id, row_id) {
                         debugger;
                         var subgridchild_table_id, pager_id; subgridchild_table_id = subgrid_child_id+"_t";
                         pager_id = "p_"+subgridchild_table_id;
                         var rowData = jQuery('#'+subgrid_table_id).jqGrid ('getRowData', row_id);
                         $scope.monthlyDisbursement.accountHeadCode =rowData.accountHeadCode;
                         $("#"+subgrid_child_id).html("<table id='"+subgridchild_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                         $http.post('app/generalLedger/getGLTransactionLevel', $scope.monthlyDisbursement).success(function(data) {
                          if(data.success){
                              debugger;
                              var glTransactionlevelDataList =data.lGeneralLedgerTransactionList;
                              $("#"+subgridchild_table_id).jqGrid({
                              datatype: "local",
                              data: glTransactionlevelDataList,
                              colNames:['Transaction No','Ledger Dt','Currency','Ex-Rate','SA Code','SA Name','TC Debit','TC Credit','BC Debit','BC Credit'],
                              colModel:[
                                 {name:'transactionNo',index:'transactionNo', width:200, align:"left",searchoptions:{sopt:['cn']}},
                                 {name:'ledgerDate',index:'ledgerDate', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'currency',index:'currency', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'exchangeRate',index:'exchangeRate', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'subAccountCode',index:'subAccountCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                                 {name:'subAccountName',index:'subAccountName', width:300, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'tcDebit',index:'tcDebit', width:150,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'tcCredit',index:'tcCredit', width:150,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'bcDebit',index:'bcDebit', width:150,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'bcCredit',index:'bcCredit', width:150,align:"right", searchoptions:{sopt:['cn']},hidden:false}
                                 ],
                              autowidth: true,
                              height: '100%',
                              pager: pager_id,
                              sortname: 'num',
                              sortorder: "asc", }).jqGrid('setGridParam', { data : glTransactionlevelDataList }).trigger("reloadGrid");
                          }
                         
                         }).error(function(tbAHlevelDataList) {
                         });
                      }*/
                     }).jqGrid('setGridParam', { data : glAHlevelDataList }).trigger("reloadGrid");
                 }
                
                }).error(function(glAHlevelDataList) {
                });
             }
        }).jqGrid('setGridParam', { data : sgListData }).trigger("reloadGrid");
        
    }
    
});


