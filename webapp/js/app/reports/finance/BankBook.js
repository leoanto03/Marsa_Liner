
app.controller('BankBookCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter,$timeout) {

    
    $scope.accountList = [];
    $scope.companyList = []; 
    $scope.BankBook = { fromDate:'', toDate : '', accountCode: '', companyCode:'', objCompanyCodes:[] }
    
//getAccountList
    $('#bb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#bb_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    $scope.getDropDownList = function() {
        $http.post('finance/bank/getAccountList').success(function(datas) {
            $scope.accountList = datas.laccountList;
              }).error(function(datas) {
          });
        
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(data) {
            $scope.companyList = data;
            console.log($scope.companyList);
            
            var defaultCompany = data.find(function(c) { return c.baseCompany === 1; });
            var defaultId = defaultCompany ? defaultCompany.id : (data.length ? data[0].id : null);
            if (defaultId) {
                $scope.BankBook.objCompanyCodes = [defaultId];
                $scope.BankBook.companyCode = defaultId;
            }
            
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.  
            	 $("#txtCompanyCode option").each(function() {
            	        $(this).prop('selected', $scope.BankBook.objCompanyCodes.indexOf($(this).val().replace('string:', '')) !== -1);
            	    });
                 $("#txtCompanyCode").multiselect({
                    maxHeight: 400,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                    	 $timeout(function() {
                    	        var selectedValues = $("#txtCompanyCode").val() || [];
                    	        var cleanValues = selectedValues.map(function(v) { return v.replace('string:', ''); });
                    	        $scope.BankBook.companyCode = cleanValues.join(",");
                    	        $scope.BankBook.objCompanyCodes = cleanValues;
                    	    });
                    }
                  });
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                }, 2, false);
            }).error(function(data) {
        });
    }
   
    $scope.getDropDownList();
        
   
        $scope.getBankReport = function(){
            $scope.BankBook.fromDate = $('#fromDate').val();
            $scope.BankBook.toDate = $('#toDate').val();
            
            if($scope.BankBook.toDate !='' && $scope.BankBook.fromDate != '' && $scope.BankBook.companyCode !=''){
                      
                $scope.offsetCount = 0;
               $scope.limitCount = 100;
           
               $http.post('finance/bank/getMainGrid', $scope.BankBook).success(function(datas) {
                       $('#BankBookMainGrid').jqGrid('clearGridData')
                       $scope.populateBankBookGrid(datas.lBankBook);
                   }).error(function(datas) {
               });
            }else{
                if(($scope.BankBook.toDate =='' || $scope.BankBook.fromDate == '') && $scope.BankBook.companyCode =='')
                    logger.logError("Please select Company and valid date range");
                else if($scope.BankBook.companyCode =='')
                    logger.logError("Please select Company");
                else if($scope.BankBook.toDate =='' && $scope.BankBook.fromDate == '')
                    logger.logError("Please select valid date range");
            }
        }
        $scope.populateBankBookGrid=function(listdata){
            var data=[];
               $("#BankBookMainGrid").jqGrid({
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
                       {name:'accountCode',index:'accountCode', width:100, key: true, align: "left",sorttype:'text',searchoptions:{sopt:['cn']},resizable: false},//Added for avoid resizing the grid.
                       {name:'accountName',index:'accountName', width:400, align: "left",searchoptions:{sopt:['cn']},resizable: false,sorttype:'text'},
                       {name:'debit',index:'debit', width:250, align: "right",searchoptions:{sopt:['cn']},resizable: false,sorttype:'number', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                       {name:'credit',index:'credit', width:250, align: "right",searchoptions:{sopt:['cn']},resizable: false,sorttype:'number', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                       {name:'currentBalance',index:'currentBalance', width:250, align: "right",searchoptions:{sopt:['cn']},resizable: false,sorttype:'number', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }}
                   ],
                   pager: '#bankBookPage',
                   viewrecords: true,
                   ignoreCase: true,
                   subGrid: true,
                   subGridOptions: {
                       "plusicon" : 'ui-icon-plus',
                       "minusicon" : 'ui-icon-minus'
                   },
                   footerrow: true,
                   height: '100%',
                   rowNum: 10,
                   subGridRowExpanded: function(subgrid_id, row_id) {
                       var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                       pager_id = "p_"+subgrid_table_id;
                       var rowData = jQuery('#BankBookMainGrid').jqGrid ('getRowData', row_id);
                       console.log("rowData:::::::::::SUB GRID::::::::");
                       console.log(rowData.accountCode);
                       var obj = angular.copy($scope.BankBook);
                       obj.accountCode = rowData.accountCode;
                       $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                   $http.post('finance/bank/getSubGrid',obj).success(function(dtlData) {
                                  console.log(dtlData.lBankBook);
                           $("#"+subgrid_table_id).jqGrid({
                               datatype: "local",
                               data: dtlData.lBankBook,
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
               $("#BankBookMainGrid").jqGrid('setGridParam', { data : listdata }).trigger('reloadGrid');
             
           }
        
        $scope.exportBankBook = function(){
            debugger;
            if($scope.BankBook.toDate !='' && $scope.BankBook.fromDate != ''){
                $http.post('finance/bank/exportBankBookExcel', $scope.BankBook).success(function(data) {
                    if(data){
                        debugger;
                        $("#BBExport").bind('click', function() {
                        });
                        $('#BBExport').simulateClick('click');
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
