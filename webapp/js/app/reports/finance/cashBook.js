
app.controller('cashBookCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, 
        $modal, $location, $sce, $filter, $timeout) {

    $scope.accountList = [];    
    $scope.companyList = []; 
    $scope.CashBook = { fromDate:'', toDate : '', accountCode: '',companyCode:'', objCompanyCodes:[] }
    
    $('#cb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#cb_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $scope.getDropDownList = function() {
        $http.post('finance/cash/getAccountList').success(function(datas) {
            $scope.accountList = datas.lAccountList;
            }).error(function(datas) {
        });
        
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(data) {
       /* $http.get('app/trialBalance/getCompanyList').success(function(data) {*/
            $scope.companyList = data;
            console.log($scope.companyList);
            
            var defaultCompany = data.find(function(c) { return c.baseCompany === 1; });
            var defaultId = defaultCompany ? defaultCompany.id : (data.length ? data[0].id : null);
            if (defaultId) {
                $scope.CashBook.objCompanyCodes = [defaultId];
                $scope.CashBook.companyCode = defaultId;
            }
            
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.          
            	$("#txtCompanyCode option").each(function() {
                    $(this).prop('selected', $scope.CashBook.objCompanyCodes.indexOf($(this).val().replace('string:', '')) !== -1);
                }); 
            	$("#txtCompanyCode").multiselect({
                    maxHeight: 400,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) { $timeout(function() {
                        var selectedValues = $("#txtCompanyCode").val() || [];
                        var cleanValues = selectedValues.map(function(v) { return v.replace('string:', ''); });
                        $scope.CashBook.companyCode = cleanValues.join(",");
                        $scope.CashBook.objCompanyCodes = cleanValues;
                    });
                    }
                  });
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                }, 1000, false);
            }).error(function(data) {
        });
    }
    $scope.getDropDownList();
        
    
        $scope.getCashReport = function(){
            $scope.CashBook.fromDate = $('#fromDate').val();
            $scope.CashBook.toDate = $('#toDate').val();
            if($scope.CashBook.toDate !='' && $scope.CashBook.fromDate != '' && $scope.CashBook.companyCode !=''){
                $http.post('finance/cash/getMainGrid', $scope.CashBook).success(function(datas) {
                    $("#cashBookMainGrid").jqGrid('clearGridData'); 
                     $scope.populateCashBookGrid(datas.lCashBook);
                       }).error(function(datas) {
                   });
            }else{
                if(($scope.CashBook.toDate =='' || $scope.CashBook.fromDate == '') && $scope.CashBook.companyCode =='')
                    logger.logError("Please select Company and valid date range");
                else if($scope.CashBook.companyCode =='')
                    logger.logError("Please select Company");
                else if($scope.CashBook.toDate =='' && $scope.CashBook.fromDate == '')
                    logger.logError("Please select valid date range");
            }
        }
        
        
        
        $scope.populateCashBookGrid=function(listdata){
            var date=[];
               debugger;
               var data=[];
               $("#cashBookMainGrid").jqGrid({
                   data: listdata,
                   datatype: "local",
                   multiboxonly: false,
                   autowidth: true,
                   height: '100%',
                   rowList: [10,20,30],
                   multiselect: false,
                   loadonce: true,
                   gridview:true,
                   colNames:['Account Code','Account Name','Debit','Credit','Current Balance'],
                   colModel:[
                       {name:'accountCode',index:'accountCode', key: true, width:100, align: "left",sorttype:'text',searchoptions:{sopt:['cn']},resizable: false},//Added for avoid resizing the grid.
                       {name:'accountName',index:'accountName', width:400, align: "left",searchoptions:{sopt:['cn']},resizable: false,sorttype:'text'},
                       {name:'debit',index:'debit', width:250, align: "right",searchoptions:{sopt:['cn']},resizable: false,sorttype:'number', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                       {name:'credit',index:'credit', width:250, align: "right",searchoptions:{sopt:['cn']},resizable: false,sorttype:'number', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                       {name:'currentBalance',index:'currentBalance', width:250, align: "right",searchoptions:{sopt:['cn']},resizable: false,sorttype:'number', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }}
                   ],
                   pager: '#cashBookPage',
                   viewrecords: true,
                   ignoreCase: true,
                   subGrid: true,
                   subGridOptions: {
                       "plusicon" : 'ui-icon-plus',
                       "minusicon" : 'ui-icon-minus'
                   },
                   footerrow: true,
                   rowNum: 10,
                   
                   subGridRowExpanded: function(subgrid_id, row_id) {
                       var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                       pager_id = "p_"+subgrid_table_id;
                       var rowData = jQuery('#cashBookMainGrid').jqGrid ('getRowData', row_id);
                       console.log("rowData:::::::::::SUB GRID::::::::");
                       console.log(rowData.accountCode);
                       $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                       var obj = angular.copy($scope.CashBook);
                       obj.accountCode = rowData.accountCode;
                   $http.post('finance/cash/getSubGrid',obj).success(function(dtlData) {
                                  console.log(dtlData.lCashBook);
                           $("#"+subgrid_table_id).jqGrid({
                               datatype: "local",
                               data: dtlData.lCashBook,
                               colNames:['Transaction Date','Transaction No.','Narration','BC Debit','BC Credit','TC Debit','TC Credit'],
                               colModel:[
                                   {name:'transactionDate',index:'transactionDate', width:50, align:"left",searchoptions:{sopt:['cn']}},
                                   {name:'transactionNo',index:'transactionNo', width:50, align:"left",searchoptions:{sopt:['cn']}},
                                   {name:'narration',index:'narration', width:50, align:"left",searchoptions:{sopt:['cn']}},
                                   {name:'bcDebit',index:'bcDebit', width:50, align:"right",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                                   {name:'bcCredit',index:'bcCredit', width:50, align:"right",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                                   {name:'tcDebit',index:'bcDebit', width:50, align:"right",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                                   {name:'tcCredit',index:'bcCredit', width:50, align:"right",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               ],
                               autowidth: true,
                               height: '100%',
                               pager: pager_id,
                               sortname: 'num',
                               sortorder: "asc",            
                           });
                           
                           
                           }).error(function(dtlData) {
                       });
                    }
               });
               $("#cashBookMainGrid").jqGrid('setGridParam', { data : listdata }).trigger('reloadGrid');
               
           
           }
        
            $scope.exportCashBook = function(){
            debugger;
            if($scope.CashBook.toDate !='' && $scope.CashBook.fromDate != ''){
                $http.post('finance/cash/exportCashBookExcel', $scope.CashBook).success(function(data) {
                    if(data){
                        debugger;
                        $("#CBExport").bind('click', function() {
                        });
                        $('#CBExport').simulateClick('click');
                        logger.logSuccess("Exported successfully!");
                    }else{
                        logger.logSuccess("Failed to export");
                    }
                    
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }else{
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
            
 });
