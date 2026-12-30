'use strict';
app.controller('subLedgerController', function($templateCache, $timeout, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter) {

    $('#gl_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#gl_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    $scope.userId ='';
    $scope.generalLedger = {
            companyCode:'',
            fromDate:'',
            toDate:'',
            subAccountCode:'',
            allotedStaus:'',
            lpayer : [],
            mainAccountCode : '',
            status: '',
            filterCode : '',
            acctHeadCode :''
    };

    $scope.formreset = function() {
    	var savedCompanyCode = $scope.generalLedger.companyCode;
        $scope.generalLedger = {
            companyCode: savedCompanyCode,
            fromDate:'',
            toDate:'',
            subAccountCode:'',
            allotedStaus:'',
            lpayer:[],
            mainAccountCode:'',
            status:'',
            filterCode:'',
            acctHeadCode:''
        };
    };

    
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.subGroupList = [];
    $scope.companyList = [];
   $scope.allocationStatusList  = [];
    
    $scope.getDropDownList = function() {
  /*      $http.get('app/trialBalance/getCompanyList').success(function(data) {
            $scope.companyList = data;
        }).error(function(data) {
        });
        */
  
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
            debugger;           
            $scope.companyList = datas;
            var defaultCompany = datas.find(function(c) { return c.baseCompany == 1; });
            if (defaultCompany) {
                $scope.generalLedger.companyCode = defaultCompany.id;
            }
            console.log("company")
              console.log($scope.companyList)
            }).error(function(datas) {
        });
  /*      $http.get('app/commonUtility/getSubAccountCodeList').success(function(datas) {
            $scope.subAccountCodeList = [];
            $scope.subAccountCodeList = datas.commonUtilityBean;
            console.log("list")
            console.log($scope.subAccountCodeList)
            }).error(function(datas) {
        });  */
        debugger;
        var data = {};
        data["id"] = "1";
        data["text"] = "Allocated";
        
        $scope.allocationStatusList.push(data);

        data = {};
        data["id"] = "2";
        data["text"] = "UnAllocated";
        $scope.allocationStatusList.push(data);
        
        $http.post('app/dashboard/getUserObj').success(function(datas){
            $scope.userId = datas.userId;
            $scope.companyCode=datas.companyCode;
         //  alert ($scope.companyCode);
         //  alert ($scope.userId);
        }).error(function(datas) {
        });
  
  
      
    };
    
   
    $("#lpayer").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        enableCaseInsensitiveFiltering: true,
        disableIfEmpty: true,
        onDropdownHide: function (event) {
            
        }
      });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
    $scope.getDropDownList();
    $http.get('app/commonUtility/getSubAccountCodeListALL').success(function(data) {
        $scope.subAccountCodeList = [];
        $scope.subAccountCodeList = data.commonUtilityBean;  
        
        $timeout(function() {
            $('#lpayer').multiselect('deselectAll', false);
            $('#lpayer').multiselect('updateButtonText');
            $("#lpayer").multiselect('rebuild');
       
        }, 2, false); 
        
    }).error(function(data) {

    });
    
    $http.get('app/generalinvoice/getAccountHeadList').success(function(datas) {
        $scope.accountHeadList = datas;
        }).error(function(datas) {
    });
    
    $http.get('app/commonUtility/getSubAccountCodeListALL').success(function(datas) {
        $scope.subAccountCodeList = [];
        $scope.subAccountCodeList = datas.commonUtilityBean;
        $timeout(function() {
            $('#lpayer').multiselect('deselectAll', false);
            $('#lpayer').multiselect('updateButtonText');
            $("#lpayer").multiselect('rebuild');
       
        }, 2, false); 
        console.log(datas);
        }).error(function(datas) {
    });  

    
    $scope.$watch('generalLedger.mainAccountCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.generalLedger.subAccountCode = '';
            $scope.generalLedger.subGroupCode=newValue.substring(0, 4);
            if(newValue == '10080001'){
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                    $scope.subAccountCodeList = [];
                    $scope.subAccountCodeList = datas;
                    $timeout(function() {
                        $('#lpayer').multiselect('deselectAll', false);
                        $('#lpayer').multiselect('updateButtonText');
                        $("#lpayer").multiselect('rebuild');
                   
                    }, 2, false); 
                    console.log(datas);
                    }).error(function(datas) {
                });
            }else if(newValue == '20010001' || newValue == '10040004'){
                $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                    $scope.subAccountCodeList = [];
                    $scope.subAccountCodeList = datas;
                    $timeout(function() {
                        $('#lpayer').multiselect('deselectAll', false);
                        $('#lpayer').multiselect('updateButtonText');
                        $("#lpayer").multiselect('rebuild');
                   
                    }, 2, false); 
                    }).error(function(datas) {
                });   
            }else{
                $http.get('app/commonUtility/getSubAccountCodeList').success(function(datas) {
                    $scope.subAccountCodeList = [];
                    $scope.subAccountCodeList = datas.commonUtilityBean;
                    $timeout(function() {
                        $('#lpayer').multiselect('deselectAll', false);
                        $('#lpayer').multiselect('updateButtonText');
                        $("#lpayer").multiselect('rebuild');
                   
                    }, 2, false); 
                    }).error(function(datas) {
                });  
            }
        }else{
            //$scope.generalLedger.mainAccountCode = '';
        } 
    });
   // $("#test").hide();
    
    $scope.statusinfoview1=false;
    $scope.viewSubLedgerReport = function(){
        var subAcct = "";
       // $("#test").show();
        $scope.statusinfoview1=true;
        $scope.statusinfo=false;
        if($scope.lpayer != undefined){
            angular.forEach($scope.lpayer, function (item, key) {
                if(subAcct == ""){
                    subAcct = item.id;
                }else{
                    subAcct +=","+ item.id;
                }       
                $scope.generalLedger.subAccountCode = subAcct;
            });
               
            }
        $scope.generalLedger.fromDate = $('#fromDate').val();
        $scope.generalLedger.toDate = $('#toDate').val();
//        $scope.generalLedger.allotedStatus = $('#allotedStatus').val();
   
        if($scope.generalLedger.companyCode != '' && $scope.generalLedger.companyCode != undefined){
      // if($scope.generalLedger.subAccountCode !=''){
        if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
            $http.post('app/generalLedger/getsubLedgerReport', $scope.generalLedger).success(function(data) {
                if(data.success){
                    console.log(data.lGeneralLedgerList);
                
                    $("#subLedgerGrid").jqGrid('clearGridData'); 
                   // $scope.populate(data.lGeneralLedgerList);
                    if (data.lGeneralLedgerList.length > 0)
                    {
                   $('#subLedgerGrid').show();
                    }
                    $scope.populateSubLedgerGrid(data.lGeneralLedgerList);
                    
                    
                }else{
                    
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            if(($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '') && $scope.generalLedger.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.generalLedger.companyCode =='')
                logger.logError("Please select Company");
            else if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
                logger.logError("Please select valid date range");
        }
       }
//       else{
//            logger.logError("Please select sub account");
//        }
else {
    
    if($scope.generalLedger.subAccountCode !=''){
    if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
        $http.post('app/generalLedger/getsubLedgerReport', $scope.generalLedger).success(function(data) {
            if(data.success){
                console.log(data.lGeneralLedgerList);
                $("#subLedgerGrid").jqGrid('clearGridData'); 
               
             
                $scope.populateSubLedgerGrid(data.lGeneralLedgerList);
            }else{
                
            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }else{
        if(($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '') && $scope.generalLedger.companyCode =='')
            logger.logError("Please select Company and valid date range");
        else if($scope.generalLedger.companyCode =='')
            logger.logError("Please select Company");
        else if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
            logger.logError("Please select valid date range");
    }
   }
  else{
        logger.logError("Please select sub account");
   }
}
        
    };
    
    $scope.statusinfo= false; 
    $scope.statusinfoview2 = false;
    
    $scope.viewTrialBalanceReport = function(){
        debugger;
        $scope.generalLedger.status='inside';
        var subAcct = "";
        if($scope.lpayer != undefined){
            ($scope.lpayer, function (item, key) {
                if(subAcct == ""){
                    subAcct = item.id;
                }else{
                    subAcct +=","+ item.id;
                }       
                $scope.generalLedger.subAccountCode = subAcct;
            });
               
            }
       
        if($scope.generalLedger.subAccountCode == null || $scope.generalLedger.subAccountCode =='' ){
            debugger;
            $scope.statusinfo=true;
            $scope.statusinfoview1=true;
            }
        else {
            $scope.statusinfo=false;
            $scope.statusinfoview1=false;
            $scope.statusinfoview2=true;
        }

        var sgListData = [];
      
        console.log($scope.generalLedger.companyCode);
        
        console.log($scope.generalLedger.subAccountCode);

        
        $scope.generalLedger.fromDate = $('#fromDate').val();
        $scope.generalLedger.toDate = $('#toDate').val();
        $scope.generalLedger.filterCode =$scope.generalLedger.mainAccountCode;

        if($scope.generalLedger.companyCode !=''){
        if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' /*&& $scope.trialBalance.companyCode !=''*/){
            if($scope.generalLedger.subAccountCode == null || $scope.generalLedger.subAccountCode =='' ){
            
            
            $http.post('app/trialBalance/getTrialBalanceAHLevelView2', $scope.generalLedger).success(function(data) {
                if(data.success){
                    debugger;
                    console.log(data.lTrialBalanceAHLevelListView2);
                    $("#trialBalanceGrid").jqGrid('clearGridData'); 
                    
                    sgListData = data.lTrialBalanceAHLevelListView2;
                    $scope.populateTrialBalanceGrid(sgListData);
                }else{
                    
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            }
            else {
                debugger;
                
                $http.post('app/trialBalance/getTrialBalanceSALevelView2', $scope.generalLedger).success(function(data) {
                    if(data.success){
                        debugger;
                        console.log(data.lTrialBalanceTransactionLevelList);
                        $("#trialBalanceGrid").jqGrid('clearGridData'); 
                        $scope.populateTrialBalanceGridViewSA(data.lTrialBalanceTransactionLevelList);
                    }else{
                        
                    }
                    
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }
        }else{
           /* if(($scope.trialBalance.toDate =='' || $scope.trialBalance.fromDate == '') && $scope.trialBalance.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.trialBalance.companyCode =='')
                logger.logError("Please select Company");
            else*/ if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
                logger.logError("Please select valid date range");
        }
        }else{
            logger.logError("Please select company");
        }
    };
    
    $scope.populateTrialBalanceGrid = function(sgListData){
        var companyCode = $("#companyCode").val();
        debugger;
        if(companyCode=='C0017'){
            $scope.currencCode= "(MYR)";
        }else{
            $scope.currencCode= "";
        }
        var data=[];
        $("#trialBalanceGrid").jqGrid({
            data: sgListData,
            datatype: "local",
            multiboxonly: true,
            autowidth: true,
            height: '100%',
            rowNum: 100,
            rowList: [100,200,300],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames:['Acct Head Code','Acct Head Name','Opening Bal','Debit','Credit','Current Bal','Related Party'],
            colModel:[
                   {name:'acctHeadCode',index:'acctHeadCode', width:200, align:"left",searchoptions:{sopt:['cn']},classes: 'level_class2'},
                   {name:'acctHeadName',index:'acctHeadName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                   {name:'openingBalance',index:'openingBalance', width:200,align:"center", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'debitAmount',index:'debitAmount', width:200,align:"center", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'creditAmount',index:'creditAmount', width:200,align:"center", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'currentBalance',index:'currentBalance', width:200,align:"center", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'relatedParty',index:'relatedParty', width:80,align:"center", searchoptions:{sopt:['cn']},hidden:true,classes: 'level_class2'},
               ],

            pager: "#trialBalancePage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            footerrow: true,
      
           
          
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#trialBalanceGrid').jqGrid ('getRowData', row_id);
                
                $scope.generalLedger.acctHeadCode =rowData.acctHeadCode;

               // $scope.trialBalance.filterCode =rowData.subGroupCode;
                var Ahurl ='';
                    Ahurl ='app/trialBalance/getTrialBalanceSALevel';
     
                    
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post(Ahurl,$scope.generalLedger).success(function(data) {
                 if(data.success){
                     debugger;
                     var tbTransactionlevelDataList =data.lTrialBalanceTransactionLevelList;      
                     $("#"+subgrid_table_id).jqGrid({

                         datatype: "local",
                         data: tbTransactionlevelDataList,
                         colNames:['Sub Account code','Sub Account Name','Opening Bal','Debit','Credit','Current Bal'],
                         colModel:[
                            {name:'subAccountCode',index:'subAccountCode', width:200, align:"left",searchoptions:{sopt:['cn']},
                                classes: 'level_class3 cursor-pointer'},
                            {name:'subAccountName',index:'subAccountName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class3'},
                            {name:'openingBalance',index:'openingBalance', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class3', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'debitAmount',index:'debitAmount', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class3', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'creditAmount',index:'creditAmount', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class3', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'currentBalance',index:'currentBalance', width:200,align:"right", 
                                searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class3', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            ],

                              
                     autowidth: true,
                     height: '100%',
                     pager: pager_id,
                     sortname: 'num',
                     sortorder: "asc",
                     // transaction level
                     subGrid: false,
//                     subGridOptions: {
//                         "plusicon" : 'ui-icon-plus',
//                         "minusicon" : 'ui-icon-minus'
//                     },
                     

                     /*subGridRowExpanded: function(subgrid_child_id, row_id) {
                         debugger;
                         var subgridchild_table_id, pager_id; subgridchild_table_id = subgrid_child_id+"_t";
                         pager_id = "p_"+subgridchild_table_id;
                         var ahrowData = jQuery('#'+subgrid_table_id).jqGrid ('getRowData', row_id);
                         $scope.trialBalance.acctHeadCode =ahrowData.acctHeadCode;
                         var transactionURL='';
                         if($scope.trialBalance.relatedParty =='N'){
                             transactionURL ='app/trialBalance/getTrialBalanceSALevel';
                         }else{
                             if(ahrowData.relatedParty=='Y')
                                 transactionURL='app/trialBalance/getTrialBalanceSALevelRPonly';
                             else
                                 transactionURL='app/trialBalance/getTrialBalanceSALevelExcludeRP';
                         }
                         
                         $("#"+subgrid_child_id).html("<table id='"+subgridchild_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                         $http.post(transactionURL,$scope.trialBalance).success(function(data) {
                          if(data.success){
                              debugger;
                              var tbTransactionlevelDataList =data.lTrialBalanceTransactionLevelList;
                              $("#"+subgridchild_table_id).jqGrid({
                              datatype: "local",
                              data: tbTransactionlevelDataList,
                              colNames:['Sub Account code','Sub Account Name','Opening Bal','Debit','Credit','Current Bal'],
                              colModel:[
                                 {name:'subAccountCode',index:'subAccountCode', width:200, align:"left",searchoptions:{sopt:['cn']},
                                     classes: 'level_class3 cursor-pointer'},
                                 {name:'subAccountName',index:'subAccountName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class3'},
                                 {name:'openingBalance',index:'openingBalance', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class3'},
                                 {name:'debitAmount',index:'debitAmount', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class3'},
                                 {name:'creditAmount',index:'creditAmount', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class3'},
                                 {name:'currentBalance',index:'currentBalance', width:200,align:"right", 
                                     searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class3'},
                                 ],
                                 onCellSelect: function(rowid, iCol){
                                     var cm = jQuery("#"+subgridchild_table_id).jqGrid("getGridParam", "colModel");
                                     var transactionNoCell = jQuery("#"+subgridchild_table_id).jqGrid("getCell", rowid, "transactionNo");
                                     var colName = cm[iCol];
                                     console.log(colName);
                                     if(colName.name=="transactionNo"){
                                         utilsService.reportVoucherPrint(transactionNoCell);
                                     }
                                 },
                              autowidth: true,
                              height: '100%',
                              pager: pager_id,
                              sortname: 'num',
                              sortorder: "asc", }).jqGrid('setGridParam', { data : tbTransactionlevelDataList }).trigger("reloadGrid");
                          }
                         
                         }).error(function(tbAHlevelDataList) {
                         });
                      }*/ }).jqGrid('setGridParam', { data : tbTransactionlevelDataList }).trigger("reloadGrid");
                 }
                
                }).error(function(tbTransactionlevelDataList) {
                });
             }
        }).jqGrid('setGridParam', { data : sgListData }).trigger("reloadGrid");
        
    }
    
 
    $scope.exportSubLedgerExcel = function(){
        var subAcct = "";
        if($scope.lpayer!=undefined){
            angular.forEach($scope.lpayer, function (item, key) {
                if(subAcct == ""){
                    subAcct = item.id;
                }else{
                    subAcct +=","+ item.id;
                }       
                $scope.generalLedger.subAccountCode = subAcct;
            });
            }
        $scope.generalLedger.fromDate = $('#fromDate').val();
        $scope.generalLedger.toDate = $('#toDate').val();
        if(($scope.companyCode == 'C0001'  || $scope.companyCode == 'C0002') && $scope.generalLedger.subAccountCode =='' && $scope.generalLedger.allotedStaus ==''){
          
                
      //  if($scope.generalLedger.subAccountCode !=''){
        if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
            $http.post('app/generalLedger/exportGeneralLedgerExcelOPSubLedger', $scope.generalLedger).success(function(data) {
                if(data){
                    debugger;
                    $("#SLExport").bind('click', function() {
                    });
                    $('#SLExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logError("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            if(($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '') && $scope.generalLedger.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.generalLedger.companyCode =='')
                logger.logError("Please select Company");
            else if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
                logger.logError("Please select valid date range");
        }
        }
//        else{
//            logger.logError("Please select sub account");
//        }
  
        else if(($scope.generalLedger.companyCode == 'C0001' || $scope.generalLedger.companyCode == 'C0002') && $scope.generalLedger.subAccountCode =='' && $scope.generalLedger.allotedStaus !=''){
            
            
            //  if($scope.generalLedger.subAccountCode !=''){
              if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
                  $http.post('app/generalLedger/exportGeneralLedgerExcelOPSubLedger', $scope.generalLedger).success(function(data) {
                      if(data){
                          debugger;
                          $("#SLExport").bind('click', function() {
                          });
                          $('#SLExport').simulateClick('click');
                          logger.logSuccess("Exported successfully!");
                      }else{
                          logger.logError("Failed to export");
                      }
                      
                  }).error(function(data) {
                      logger.logError("Error Please Try Again");
                  });
              }else{
                  if(($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '') && $scope.generalLedger.companyCode =='')
                      logger.logError("Please select Company and valid date range");
                  else if($scope.generalLedger.companyCode =='')
                      logger.logError("Please select Company");
                  else if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
                      logger.logError("Please select valid date range");
              }
              }
        else{
            
             if($scope.generalLedger.subAccountCode !=''){
                if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
                    $http.post('app/generalLedger/exportSubLedgerExcel', $scope.generalLedger).success(function(data) {
                        if(data.success){
                          
                          $("#SLExport").bind('click', function() {
                          });
                          $("#SLExport").simulateClick('click');
                      }
                        
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                }else{
                    if(($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '') && $scope.generalLedger.companyCode =='')
                        logger.logError("Please select Company and valid date range");
                    else if($scope.generalLedger.companyCode =='')
                        logger.logError("Please select Company");
                    else if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
                        logger.logError("Please select valid date range");
                }
                }else{
                  logger.logError("Please select sub account");
                }
            
            
            
        }
    };
    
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
    
    $scope.populateSubLedgerGrid = function(ListData){
        var data=[];
        $("#subLedgerGrid").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Transaction No', 'Transaction Date','Currency','Exchange rate','Party invoice','Narration','Account Head','Sub account code','Sub account name','BC Debit','BC Credit','TC Debit','TC Credit'],
            colModel:[
                {name:'transactionNo',index:'transactionNo', width:80, align:"left",searchoptions:{sopt:['cn']}},
                {name:'transactionDate',index:'transactionDate', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                {name:'currency',index:'currency', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'exchangeRate',index:'exchangeRate', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'partyInvoiceNo',index:'partyInvoiceNo', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'narration',index:'narration', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'accountHeadName',index:'accountHeadName', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'subAccountCode',index:'subAccountCode', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'subAccountName',index:'partyInvoiceNo', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'bcDebit',index:'bcDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'bcCredit',index:'bcCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'tcDebit',index:'tcDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'tcCredit',index:'tcCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }}
                ],
            pager: "#subLedgerPage",
            viewrecords: true,
            ignoreCase: true,
            //subGrid: true,
            
            //footerrow: true,
            loadComplete: function () {
                var $grid = $('#subLedgerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
    
    $scope.populate = function(ListData){
        var data=[];
        $("#subLedgerGrid").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Opening Balance', 'Closing Balance'],
           colModel:[
               {name:'tcDebit',index:'tcDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
               {name:'tcCredit',index:'tcCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }}
           
              ],
            pager: "#subLedgerPage",
            viewrecords: true,
            ignoreCase: true,
            //subGrid: true,
            
            //footerrow: true,
            loadComplete: function () {
                var $grid = $('#subLedgerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
    $scope.populateTrialBalanceGridViewSA = function(sgListData){
        var companyCode = $("#companyCode").val();
        debugger;
        if(companyCode=='C0017'){
            $scope.currencCode= "(MYR)";
        }else{
            $scope.currencCode= "";
        }
        var data=[];
        $("#trialBalanceGridSALevel").jqGrid({
            data: sgListData,
            datatype: "local",
            multiboxonly: true,
            autowidth: true,
            height: '100%',
            rowNum: 100,
            rowList: [100,200,300],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames:['Sub Account code','Sub Account Name','Opening Bal','Debit','Credit','Current Bal'],
            colModel:[
               {name:'subAccountCode',index:'subAccountCode', width:200, align:"left",searchoptions:{sopt:['cn']},
                   classes: 'level_class3 cursor-pointer'},
               {name:'subAccountName',index:'subAccountName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class3'},
               {name:'openingBalance',index:'openingBalance', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class3', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
               {name:'debitAmount',index:'debitAmount', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class3', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
               {name:'creditAmount',index:'creditAmount', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class3', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
               {name:'currentBalance',index:'currentBalance', width:200,align:"right", 
                   searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class3', formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
               ],
      
            pager: "#trialBalancePage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: false,
//            subGridOptions: {
//                "plusicon" : 'ui-icon-plus',
//                "minusicon" : 'ui-icon-minus'
//            },
     
           
         

         
        }).jqGrid('setGridParam', { data : sgListData }).trigger("reloadGrid");
        
    }
    
});


