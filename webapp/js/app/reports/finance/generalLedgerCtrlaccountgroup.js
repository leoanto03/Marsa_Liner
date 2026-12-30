'use strict';
app.controller('generalLedgerController1', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, 
        $modal, $location, $sce, $filter, $timeout,utilsService,$compile) {

    $('#gl_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#gl_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
   

    $scope.generalLedger = {
            subGroupCode:'',
            groupCode:'',
            companyCode:'',
            fromDate:'',
            toDate:'',
            type:'VSL',
            vesselCode:'',
            voyageCode:'',
            sectorCode:'',
            accountHeadCode:'',
            filterAccountHeadCode:'',
            mainAccountCode:'',
            subAccountCode:'',
            objCompanyCodes:[],
            objGroupCodes:[],
            activityCode:'',
            subAccountCode:''
    };
    
   

    $scope.formreset = function() {
        debugger;
        $scope.generalLedger = {
                subGroupCode:'',
                groupCode:'',
                companyCode:'',
                fromDate:'',
                toDate:'',
                accountHeadCode:'',
                filterAccountHeadCode:'',
                mainAccountCode:'',
                subAccountCode:'',
                objCompanyCodes:[],
                objGroupCodes:[],
                activityCode:'',
                subAccountCode:''
                
        };
        $scope.cleardata('txtGroupCode');
        
      
    
        
        $timeout(function() {
            $("#txtCompanyCode").multiselect("refresh");
            $("#txtCompanyCode").multiselect({
                maxHeight: 400,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                    debugger;
                  var companyCodes = "", jvpShortNames="";
                  if($scope.generalLedger.objCompanyCodes.length>0){
                      angular.forEach($scope.generalLedger.objCompanyCodes, function (item, key) {
                          debugger;
                          if($scope.generalLedger.objCompanyCodes.length>0){
                              debugger;
                              if($scope.generalLedger.objCompanyCodes[key]!=undefined){
                                  
                                  var companyCode = item.id;
                                  
                                  if(companyCodes==""){
                                      companyCodes = item.id;
                                  }else{
                                      companyCodes +=","+ item.id;
                                  }       
                                  $scope.generalLedger.companyCode = companyCodes;
                              }                             
                          }                              
                      });
                  }else{
                      $scope.generalLedger.companyCode = '';
                  }
                  
                }
              });
            
            $("#multiselect-button").addClass("width_100 input-sm line-height-5");
            
            }, 2, false);
    };

     $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.subGroupList = [];
    $scope.companyList = [];
    $scope.vesselList = [];

    $scope.voyageList = [];
    $scope.serviceList = [];
    $scope.vesselactivityList= [];
    $scope.serviceactivityList= [];
    $scope.voyageactivityList= [];
    

    
    $scope.$watch('generalLedger.type',function(newVal,oldVal){
        $scope.generalLedger.vesselCode='';
        $scope.generalLedger.voyageCode='';
        $scope.generalLedger.sectorCode='';
       

    })
    
    
    
     $http.get('app/generalLedger/getactivitytype').success(function(datas) {
                    $scope.activitytypelist = datas
                    console.log(datas);
                    }).error(function(datas) {
                }); 
    
    $scope.$watch('generalLedger.activityCode', function(newValue, oldValue) {
    $http.get('app/generalLedger/getVoyageList?activityCode='+newValue).success(function(result) {
        $scope.voyageactivityList = result;
    }).error(function(result) {
    });
    });
    
    $scope.$watch('generalLedger.activityCode', function(newValue, oldValue) {
    $http.get('app/generalLedger/getVesselList?activityCode='+newValue).success(function(result) {
        $scope.vesselactivityList = result;
    }).error(function(result) {
    });
    });
    
    $scope.$watch('generalLedger.activityCode', function(newValue, oldValue) {
        $http.get('app/generalLedger/getSectorList?activityCode='+newValue).success(function(result) {
            $scope.serviceactivityList = result;
        }).error(function(result) {
        });
        });
    
    
    
    
    
    
    
    
    
    
    
    
    $scope.$watch('generalLedger.mainAccountCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.subAccountCodeList = [];
            debugger;
            $scope.generalLedger.subGroupCode=newValue.substring(0, 4);
            if(newValue == '10080001'  || newValue == '20020002' || newValue == '20020006' ){
                $scope.subAccountCodeList = [];
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                    console.log("sub acct 1")
                    $scope.subAccountCodeList = datas
                    console.log(datas);
                    }).error(function(datas) {
                });               
            }else if(newValue == '20010001' || newValue == '10070002' || newValue =='20050015' || newValue=='10120001' || newValue =='20010002' || newValue == '10050002' || newValue == '10050001' || newValue == '10040004'){
                $scope.subAccountCodeList = [];
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    console.log("sub acct 2")                   
                    $scope.subAccountCodeList = datas;
                  
                    }).error(function(datas) {
                });   
            }else if(newValue == '20010004'){
                $scope.subAccountCodeList = [];
                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    console.log("sub acct 3")
                      console.log(datas)
                    $scope.subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }else if(newValue == '10070001'){
                $scope.subAccountCodeList = [];
                $http.get("app/commonUtility/getStaffListForAdvancesALL?companyCode="+$scope.generalLedger.companyCode).success(function(datas) {
                    console.log("sub acct 4")
                      console.log(datas)
                    $scope.subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }
            else if(newValue == '10040004' || newValue == '10090017' ){
                $scope.subAccountCodeList = [];
                $http.get('app/commonUtility/getVendorList').success(function(datas) {
                    console.log("sub acct 5")
                      console.log(datas)
                    $scope.subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }else if(newValue == '10070004' || newValue == '50060004' || newValue == '50000002'){
                
                $scope.subAccountCodeList = [];
                $http.get('app/commonUtility/getVessel').success(function(datas) {
                    console.log("sub acct 6")
                      console.log(datas)
                    $scope.subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }else if( newValue == '20040001'){
                
                $scope.subAccountCodeList = [];
                $http.get('app/commonUtility/getSubAccountCodeList').success(function(datas) {
                    console.log("sub acct 6")
                      console.log(datas)
                    $scope.subAccountCodeList = datas.commonUtilityBean;
                    }).error(function(datas) {
                });   
            }
            /*else{
                $scope.subAccountCodeList = [];
                $http.get('app/commonUtility/getSubAccountCodeList').success(function(datas) {
                    console.log("sub acct 6")
                      console.log(datas)
                    $scope.subAccountCodeList = datas.commonUtilityBean;
                    }).error(function(datas) {
                });  
            }*/
        }else{
            $scope.subAccountCodeList = [];
            $http.get('app/commonUtility/getSubAccountCodeList').success(function(datas) {
            //    $scope.subAccountCodeList = datas;
                 $scope.subAccountCodeList = datas.commonUtilityBean;
                console.log("sub acct 7")
                console.log(datas);
                }).error(function(datas) {
            });  
        }
    });
    

    
    
    $scope.screen = $location.search().screen;
    $scope.generalLedger.companyCode=$location.search().companyId;
    $scope.generalLedger.fromDate=$location.search().fromDate;
    $scope.generalLedger.toDate=$location.search().toDate;
   $scope.generalLedger.mainAccountCode=$location.search().subGroupCode;

   
   $scope.cancel=function(){
       $location.path("/reports/finance/profitandloss");
   }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    // export excel by account head
    $scope.exportGeneralLedgerExcel = function(){
        debugger;
       
        
        if(($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') &&  $scope.generalLedger.fromDate==''){
            $scope.generalLedger.fromDate='01/01/2017';
        }
        if( ($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') && $scope.generalLedger.toDate==''){
            var d = new Date();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            $scope.generalLedger.toDate=day+"/"+mon+"/"+yr;
        }
        if($scope.generalLedger.activityCode==''){
        if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
            $http.post('app/generalLedger/exportGeneralLedgerExcel', $scope.generalLedger).success(function(data) {
                if(data){
                    debugger;
                    $("#GLExport").bind('click', function() {
                    });
                    $('#GLExport').simulateClick('click');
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
        }else{
            if($scope.generalLedger.vesselCode==''&&$scope.generalLedger.voyageCode==''&&$scope.generalLedger.sectorCode==''){
                logger.logError("Please select vessel/voyage/service");
            }else{
                $http.post('app/generalLedger/exportGeneralLedgerExcel', $scope.generalLedger).success(function(data) {
                    if(data){
                        debugger;
                        $("#GLExport").bind('click', function() {
                        });
                        $('#GLExport').simulateClick('click');
                        logger.logSuccess("Exported successfully!");
                    }else{
                        logger.logError("Failed to export");
                    }
                    
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            } 
        }
    }
    //export excel
    $scope.exportGeneralLedgerExcelOP = function(){
        $scope.generalLedger.companyCode=$location.search().companyId;
        $scope.generalLedger.fromDate=$location.search().fromDate;
        $scope.generalLedger.toDate=$location.search().toDate;
       $scope.generalLedger.mainAccountCode=$location.search().subGroupCode;
       $scope.generalLedger.subAccountCode = $location.search().subAcctCode;
        
  
        if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
            $http.post('app/generalLedger/exportGeneralLedgerExcelOP', $scope.generalLedger).success(function(data) {
                if(data && data.filename){
                    $scope.exportedFileName = data.filename;
                    // the link picks up the new name after this digest
                    $timeout(function() {
                        $('#GLAccountExport').simulateClick('click');
                    }, 100);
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
    
    
    
    
    
    
    
    
    
    
    $scope.Report = function(){
       
        $scope.generalLedger.companyCode=$location.search().companyId;
        $scope.generalLedger.fromDate=$location.search().fromDate;
        $scope.generalLedger.toDate=$location.search().toDate;
       $scope.generalLedger.mainAccountCode=$location.search().subGroupCode;
       $scope.generalLedger.accountHeadCode =$location.search().subGroupCode;
       $scope.generalLedger.subAccountCode = $location.search().subAcctCode;
            var url = 'app/subgroupacct/accountcode?subgroup=' +$scope.generalLedger.mainAccountCode;
            $http.get(url).success(function(data) {
                ;
                console.log("****datasubgroup***");
                console.log(data);
                if(data.objSubGroupAccountBeanBean  != undefined){
                $scope.generalLedger.subGroupCode=data.objSubGroupAccountBeanBean[0].grpHeadCode;
                }
              
                if($scope.generalLedger!=undefined ){
                   console.log($scope.generalLedger);
                       
                   $http.post('app/generalLedger/getGeneralLedgerAHLevel', $scope.generalLedger).success(function(data) {
                        if(data.success){
                            $scope.rowCollection=data.lGeneralLedgerAHList;
                            console.log($scope.rowCollection);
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
                    else if($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '')
                        logger.logError("Please select valid date range");
                }
                
                $http.post('app/generalLedger/getGLTransactionLevel', $scope.generalLedger).success(function(data) {
                    if(data.success){
                        debugger;
                        $scope.lGeneralLedgerTransactionList =data.lGeneralLedgerTransactionList;
                        if(data.lGeneralLedgerTransactionList.length)
                            $scope.subAcctname = data.lGeneralLedgerTransactionList[0].subAccountName;
                    }
                      
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                   });
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        
            
    }
    $scope.Report();

/*    $http.post('app/generalLedger/getGeneralLedgerReport',$scope.generalLedger).success(function(data) {
        
    
        
        
        if(data.success){
            debugger;
            console.log("General Ledger Report");
            console.log(data);
            $("#generalLedgerGrid").jqGrid('clearGridData');
            jQuery('#generalLedgerGrid').jqGrid('clearGridData').jqGrid('setGridParam', {data: data, datatype: 'json'}).trigger('reloadGrid');
            $scope.populateGeneralLedgerGrid(data);
            //$scope.rowCollection=data.lGeneralLedgerList;
            
          
        }else{
        }
   }).error(function(data) {
        logger.logError("Error Please Try Again");
   });*/
    
     
    
    
    $scope.printLedger = function(){
        debugger;
        $scope.generalLedger.fromDate = $('#fromDate').val();
        $scope.generalLedger.toDate = $('#toDate').val();
        $scope.generalLedger.accountHeadCode =$scope.generalLedger.mainAccountCode;
        
        if(($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') &&  $scope.generalLedger.fromDate==''){
            $scope.generalLedger.fromDate='01/01/2017';
        }
        if( ($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') && $scope.generalLedger.toDate==''){
            var d = new Date();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            $scope.generalLedger.toDate=day+"/"+mon+"/"+yr;
        }
        if($scope.generalLedger.fromDate!="" && $scope.generalLedger.toDate!=""){
            $http.post('app/generalLedger/printGLReport', $scope.generalLedger).success(function(data) {

                var mywindow = window.open('', 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                mywindow.document.write(data);
                mywindow.document.close(); // necessary for IE >= 10
                mywindow.focus(); // necessary for IE >= 10
                mywindow.print();
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            logger.logError("Please Select Date Range");
        }
        }
    
    
    
    
    $scope.exportTransactionLevelExcel = function(){
        debugger;
        $scope.generalLedger.fromDate = $('#fromDate').val();
        $scope.generalLedger.toDate = $('#toDate').val();
        if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
            $http.post('app/generalLedger/exportTransactionLevelExcel', $scope.generalLedger).success(function(data) {
                if(data){
                    debugger;
                    $("#GLExport").bind('click', function() {
                    });
                    $('#GLExport').simulateClick('click');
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

    // Transaction numbers in the ledger table open that voucher in its own
    // window, the same way the jqGrid transaction level does further down.
    $scope.openVoucher = function(transactionNo){
        if(transactionNo == null || transactionNo === '')
            return;

        utilsService.reportVoucherPrint(transactionNo);
    };

    $scope.populateGeneralLedgerGrid = function(sgListData){
        var companyCode = $("#companyCode").val();
//        alert(companyCode);
        if(companyCode=='C0029' || companyCode=='C0033'){
            $scope.currencCode= "(MYR)";
        }else{
            $scope.currencCode= "";
        }
        console.log("sgListData")
        console.log(sgListData)
        debugger;
        var data=[];
        $("#generalLedgerGrid").GridUnload();
        $("#generalLedgerGrid").jqGrid({
            data: sgListData.lGeneralLedgerList,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowNum: 100,
            rowList: [100,200,300],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Sub Group Head Code', 'Sub Group Head Name','Op.Bal USD','Debit-USD', 'Credit-USD','Closing Bal USD','TC Opening','TC Debit', 'TC Credit','TC Closing'],
            colModel:[
                {name:'subGroupCode',index:'subGroupCode', width:80, align:"left",searchoptions:{sopt:['cn']}},
                {name:'subGroupName',index:'subGroupName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                {name:'openingBalance',index:'openingBalance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'bcDebit',index:'bcDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'bcCredit',index:'bcCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'currentBalance',index:'currentBalance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'openingBalanceTC',index:'openingBalanceTC', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'tcDebit',index:'tcDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'tcCredit',index:'tcCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'currentTCBalance',index:'currentTCBalance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false}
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
                var tcCredit = $grid.jqGrid('getCol', 'tcCredit', false, 'sum');
                var tcDebit = $grid.jqGrid('getCol', 'tcDebit', false, 'sum');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var closingbal = $grid.jqGrid('getCol', 'currentBalance', false, 'sum');
                var closingbalTC = $grid.jqGrid('getCol', 'currentTCBalance', false, 'sum');
                var openingbal = $grid.jqGrid('getCol', 'openingBalance', false, 'sum');
                var openingbalTC = $grid.jqGrid('getCol', 'openingBalanceTC', false, 'sum');


                
                var difference = debit - credit;
                var tcDifference = tcDebit - tcCredit;
                
                console.log("difference")
                 console.log(sgListData.amt.closingBalance)


                 $(this).jqGrid('footerData','set',{ subGroupName:'Total', openingBalance:openingbal.toFixed(2),openingBalanceTC:openingbalTC.toFixed(2),tcDebit:tcDebit.toFixed(2),tcCredit:tcCredit.toFixed(2),
                     bcDebit:debit.toFixed(2),bcCredit:credit.toFixed(2),currentTCBalance:closingbalTC.toFixed(2),currentBalance:closingbal.toFixed(2)});
             },
            
           
            
            
          
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#generalLedgerGrid').jqGrid ('getRowData', row_id);
                $scope.generalLedger.subGroupCode =rowData.subGroupCode;
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/generalLedger/getGeneralLedgerAHLevel',$scope.generalLedger).success(function(data) {
                 if(data.success){
                     debugger;
                     var glAHlevelDataList =data.lGeneralLedgerAHList;
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: glAHlevelDataList,
                     colNames:['Acct Head Code','Acct Head Name','Op.Bal USD','Debit-USD', 'Credit-USD','Closing Bal USD','TC Opening','TC Debit', 'TC Credit','TC Closing'],
                     
                     colModel:[
                            {name:'accountHeadCode',index:'accountHeadCode', width:200, align:"left",searchoptions:{sopt:['cn']}},
                            {name:'accountHeadName',index:'accountHeadName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'openingBalance',index:'openingBalance', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'bcDebit',index:'bcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'bcCredit',index:'tcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'currentBalance',index:'currentBalance', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'openingBalanceTC',index:'openingBalanceTC', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'tcDebit',index:'tcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'tcCredit',index:'tcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'currentTCBalance',index:'currentTCBalance', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false}
                        ],
                     autowidth: true,
                     height: '100%',
                     pager: pager_id,
                     sortname: 'num',
                     sortorder: "asc",
                     // transaction level
                     subGrid: true,
                     subGridOptions: {
                         "plusicon" : 'ui-icon-plus',
                         "minusicon" : 'ui-icon-minus'
                     },
                     

                     footerrow: true,

                     subGridRowExpanded: function(subgrid_child_id, row_id) {
                         debugger;
                         var subgridchild_table_id, pager_id; subgridchild_table_id = subgrid_child_id+"_t";
                         pager_id = "p_"+subgridchild_table_id;
                         var rowData = jQuery('#'+subgrid_table_id).jqGrid ('getRowData', row_id);
                         $scope.generalLedger.accountHeadCode =rowData.accountHeadCode;
                         $("#"+subgrid_child_id).html("<table id='"+subgridchild_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                         $http.post('app/generalLedger/getGLTransactionLevel', $scope.generalLedger).success(function(data) {
                          if(data.success){
                              debugger;
                              var glTransactionlevelDataList =data.lGeneralLedgerTransactionList;
                              $("#"+subgridchild_table_id).jqGrid({
                              datatype: "local",
                              data: glTransactionlevelDataList,
                              colNames:['Transaction No','Intra Company Voucher No','Ledger Dt','Party Inv No','Narration','SA Code','SA Name','Currency','Ex-Rate','BC Debit','BC Credit','TC Debit','TC Credit','Status','Allocated to'],
                              colModel:[
                                 {name:'transactionNo',index:'transactionNo', width:100, align:"left",
                                     searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},
                                 {name:'voucherNo',index:'voucherNo', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},    
                                 {name:'ledgerDate',index:'ledgerDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'partyInvoiceNo',index:'partyInvoiceNo', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'narration',index:'narration', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'subAccountCode',index:'subAccountCode', width:70, align:"left",searchoptions:{sopt:['cn']}},
                                 {name:'subAccountName',index:'subAccountName', width:300, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'currency',index:'currency', width:50,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'exchangeRate',index:'exchangeRate', width:50,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'bcDebit',index:'bcDebit', width:150,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'bcCredit',index:'bcCredit', width:150,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'tcDebit',index:'tcDebit', width:150,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'tcCredit',index:'tcCredit', width:150,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'allocationStatus',index:'allocationStatus', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'allocatedTo',index:'allocatedTo', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                                 
                                 ],
                                 onCellSelect: function(rowid, iCol)
                                 {
                                     debugger;
                                     /* Row Click Based Event ******************** Start */
                                     var cm = jQuery("#"+subgridchild_table_id).jqGrid("getGridParam", "colModel");
                                     var transactionNoCell = jQuery("#"+subgridchild_table_id).jqGrid("getCell", rowid, "transactionNo");
                                     var colName = cm[iCol];
                                     console.log(colName);
                                     if(colName.name=="transactionNo"){
                                         utilsService.reportVoucherPrint(transactionNoCell);
                                     }
                                     //jqGridRowClickBasedEvent('productMasterGrid',rowid,'viewRow','editrow',iCol,colName.name);
                                     /* Row Click Based Event ******************** Endss */ 
                                 },
                              autowidth: true,
                              height: '100%',
                              pager: pager_id,
                              sortname: 'num',
                              sortorder: "asc", }).jqGrid('setGridParam', { data : glTransactionlevelDataList }).trigger("reloadGrid");
                          }
                         
                         }).error(function(tbAHlevelDataList) {
                         });
                      } }).jqGrid('setGridParam', { data : glAHlevelDataList }).trigger("reloadGrid");
                 }
                
                }).error(function(glAHlevelDataList) {
                });
             }
        }).jqGrid('setGridParam', { data : sgListData }).trigger("reloadGrid");
        
    }
    
    
    // GL ledger seq based excel start //
    
    $scope.generateLedgerSeqExcel = function(){
      debugger;
        $scope.generalLedger.ledgerNo = $('#ledgerNo').val();
        $scope.generalLedger.fromDate = $('#fromDate').val();
        $scope.generalLedger.toDate = $('#toDate').val();
        
        if(($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') &&  $scope.generalLedger.fromDate==''){
            $scope.generalLedger.fromDate='01/01/2017';
        }
        if( ($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') && $scope.generalLedger.toDate==''){
            var d = new Date();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            $scope.generalLedger.toDate=day+"/"+mon+"/"+yr;
        }
        if($scope.generalLedger.activityCode==''){
        if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
            $http.post('app/generalLedger/generateLedgerSeqExcel', $scope.generalLedger).success(function(data) {
                if(data){
                    debugger;
                    $("#GLSeqExport").bind('click', function() {
                    });
                    $('#GLSeqExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logError("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
             if($scope.generalLedger.ledgerNo =='' || $scope.generalLedger.ledgerNo == undefined) 
                logger.logError("Please enter GL ledger Seq No");
            else if(($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '') && $scope.generalLedger.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.generalLedger.companyCode =='')
                logger.logError("Please select Company");
            else if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
                logger.logError("Please select valid date range");
            else 
                logger.logError("unable to download the GL Ledger Seq report");
        
        }
        }else{
            if($scope.generalLedger.vesselCode==''&&$scope.generalLedger.voyageCode==''&&$scope.generalLedger.sectorCode==''){
                logger.logError("Please select vessel/voyage/service");
            }else{
                $http.post('app/generalLedger/generateLedgerSeqExcel', $scope.generalLedger).success(function(data) {
                    if(data){
                        debugger;
                        $("#GLSeqExport").bind('click', function() {
                        });
                        $('#GLSeqExport').simulateClick('click');
                        logger.logSuccess("Exported successfully!");
                    }else{
                        logger.logError("Failed to export");
                    }
                    
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
               
            }
            
        }
    
    }
     
});



