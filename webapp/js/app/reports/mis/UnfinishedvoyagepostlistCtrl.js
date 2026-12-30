
app.controller('unfinisedvoyagelistpostCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, 
        $modal, $location, $sce, $filter, $timeout,$state) {
  
    $scope.hideUploadIcon = true;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;
    $scope.revandcost=false;
    $scope.searchList = [];
    $scope.costList=[];
    $scope.bean = { fromDate:'', toDate : '', filePath: '',fileName:'' }
    
    $scope.unfinised = {
            month : '',
            year : '',
            
                filePath:'',
                fileName:'',
                    closeDate:'',
                    accountNo:'',
                    voyageId:'',
                    company:'',
                    accountNo:''
    }
    
   /* $('#closeDateTime').datetimepicker({
        format : 'DD/MM/YYYY'
    })*/
    
     /*$('#closeDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false,
        
    });*/
    
    $scope.monthList = [];
    $scope.companyList = [];
    var month = {};
    month.id = 1;
    month.text = 'Month';
    $scope.monthList.push(month);

    month = {};
    month.id = 2;
    month.text = 'Year';
    $scope.monthList.push(month);
    
    $scope.closedatechange=function(closeDate){
        if(closeDate!=''&&closeDate!=null&&closeDate!=undefined){
        $scope.revandcost=false;
        }
    }
    
    $scope.monyerchange=function(month){
        if(month!=''&&month!=null&&month!=undefined){
        $scope.revandcost=false;
        }
    }

   /* month = {};
    month.id = 3;
    month.text = 'March';
    $scope.monthList.push(month);

    month = {};
    month.id = 4;
    month.text = 'April';
    $scope.monthList.push(month);

    month = {};
    month.id = 5;
    month.text = 'May';
    $scope.monthList.push(month);
    
    month = {};
    month.id = 6;
    month.text = 'June';
    $scope.monthList.push(month);
    
    month = {};
    month.id = 7;
    month.text = 'July';
    $scope.monthList.push(month);
    
    month = {};
    month.id = 8;
    month.text = 'August';
    $scope.monthList.push(month);
    
    month = {};
    month.id = 9;
    month.text = 'September';
    $scope.monthList.push(month);
    
    month = {};
    month.id = 10;
    month.text = 'October';
    $scope.monthList.push(month);
    
    month = {};
    month.id = 11;
    month.text = 'November';
    $scope.monthList.push(month);
    
    month = {};
    month.id = 12;
    month.text = 'December';
    $scope.monthList.push(month);*/
    
    
    $scope.yearList = [];
    for (var i = 2015; i <= 2025; i++) {
        var year = {};
        year.id = i;
        year.text = '' + i;
        $scope.yearList.push(year);
    }
    
    /*$scope.$watch('unfinised.closeDate',function(newValue, oldValue){
        if(newValue!=''&&newValue!=null&&newValue!=undefined){
            $scope.revandcost=false;
            }
        
    });*/
    $scope.$watch('unfinised.month',function(newValue, oldValue){
        if(newValue!=''&&newValue!=null&&newValue!=undefined){
            $scope.revandcost=false;
            }
        
    });
    
    
 $scope.exportunfinisedvoyagereportuf = function(unfinised) {
        
        // $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy');
         
       //  $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy 23:59');

         if ($scope.unfinised.closeDate != null && $scope.unfinised.closeDate != '' && $scope.unfinised.closeDate != undefined) {

             $http.post('app/unfinisedvoyagereport/generateExcelReportuf', $scope.unfinised).success(function(data) {
                 if (data.success == true) {
                     logger.logSuccess("Report Exported successfully!");
                     $scope.unfinised.filePath = "filePath/" + data.fileName;
                     $scope.unfinised.fileName = data.fileName;
                     $timeout(function() {
                         $('#excelExportunfinised').simulateClick('click')
                     }, 100);
                 }
             }).error(function(data) {
                 logger.logError("Error Please Try Again");
             });
         } else {
             logger.logError("Please select the ClosingDate");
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
    

    $scope.viewReportrevenue = function(){
       // $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy 23:59');
        $scope.unfinised.groupCode="'40%','70%'";
        if ($scope.unfinised.closeDate != null && $scope.unfinised.closeDate != '' && $scope.unfinised.closeDate != undefined) {
            $http.post('app/unfinisedvoyagereport/viewReportrevenue', $scope.unfinised).success(function(datas) {
                    if (datas.listBean != null && datas.listBean.length > 0) {
                        $scope.searchList = datas.listBean; 
                       
                     //   $("#opExpensesGridrevenue").jqGrid('clearGridData'); 
                        $("#opExpensesGridcost").jqGrid('clearGridData'); 
                        $scope.OPExpensesGridrevenue( datas.listBean);
                        if(datas.closeDate!=$scope.unfinised.closeDate){
                            $scope.rev=true;
                        }else{
                            $scope.rev=false; 
                            logger.logError("The JV is already posted "+datas.jvnumber);
                        }
                        $scope.cost=false;
                    }
                   }).error(function(datas) {
                       logger.logError("Error Please Try Again");
               });
        }else {
            logger.logError("Please select the ClosingDate");
        }
    }
    
    $scope.viewReportcost = function(){
        // $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy 23:59');
         $scope.unfinised.groupCode="'50%','60%','80%'";
         if ($scope.unfinised.closeDate != null && $scope.unfinised.closeDate != '' && $scope.unfinised.closeDate != undefined) {
             $http.post('app/unfinisedvoyagereport/viewReportcost', $scope.unfinised).success(function(datas) {
                 $scope.costList = datas.costBean; 
                     if (datas.costBean != null && datas.costBean.length > 0) {
                        
                       //  $("#opExpensesGridcost").jqGrid('clearGridData'); 
                         $("#opExpensesGridrevenue").jqGrid('clearGridData');
                         $scope.OPExpensesGridcost(datas.costBean);
                         if(datas.closeDate!=$scope.unfinised.closeDate){
                             $scope.cost=true;
                         }else{
                             $scope.cost=false; 
                             logger.logError("The JV is already posted "+datas.jvnumber);
                         }
                         $scope.rev=false;
                        
                         
                        
                     }
                    }).error(function(datas) {
                        logger.logError("Error Please Try Again");
                });
         }else {
             logger.logError("Please select the ClosingDate");
         }
     }
    
    
    
    
    $scope.saverevenue=function(values){
       
        
        var abc = {
                closeDate:$scope.unfinised.closeDate,
                listBean : $scope.searchList,
                company:$scope.unfinised.company
        }
     console.log(abc)
    $http.post('app/unfinisedvoyagereport/saverevenue',abc).success(function(data) {
            console.log("data")
            console.log(data)
            $scope.success=data.success;
            if(data.message==''){
                logger.logSuccess("JV Created Successfully");
                }else{
              	  logger.logError(data.message); 
                }
           // $state.go('app.finance.controlscreen.closingaccounts');
        }).error(function(data) {

        });
    }
    
    
 $scope.savecost=function(values){
       
        
        var abc = {
                closeDate:$scope.unfinised.closeDate,
                costBean : $scope.costList,
                company:$scope.unfinised.company
        }
     console.log(abc)
    $http.post('app/unfinisedvoyagereport/savecost',abc).success(function(data) {
            console.log("data")
            console.log(data)
            $scope.success=data.success;
            if(data.message==''){
                logger.logSuccess("JV Created Successfully");
                }else{
              	  logger.logError(data.message); 
                }
           // $state.go('app.finance.controlscreen.closingaccounts');
        }).error(function(data) {

        });
    }
    
    
  /*  $scope.OPExpensesGridrevenue = function(sgListData){
        debugger;
        var data=[];
        $("#opExpensesGridrevenue").jqGrid({
            data: sgListData,
            datatype: "local",
            multiboxonly: true,
            autowidth: true,
            height: '100%',
            rowNum:100,
            rowList: [100,200,300],
            multiselect: false,
            loadonce: true,
            gridview:true,
            
            colNames : ['Voyage','Sector','USD Debit','USD Credit','Balance'],
            colModel:[
                {name:'voyageId',index:'voyageId', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                {name:'sector',index:'sector', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                {name:'balance',index:'balance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                ],
            pager: "#opExpensesPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            footerrow: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            loadComplete : function(){
               var $grid = $('#opExpensesGridrevenue');
              var credit = $grid.jqGrid('getCol', 'usdCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'usdDebit', false, 'sum');
                credit = credit.toFixed(2);
                debit=debit.toFixed(2);
                var bal=debit-credit;
                $(this).jqGrid('footerData','set',{ accountName:'Total', usdCredit:credit,usdDebit:debit,balance:bal.toFixed(2)});
                
            },
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#opExpensesGridrevenue').jqGrid ('getRowData', row_id);
                $scope.unfinised.voyageId =rowData.voyageId;
                var Ahurl ='';
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/unfinisedvoyagereport/getSubReportrevenue',$scope.unfinised).success(function(data) {
                 if(data.success){
                     debugger;
                     var tbAHlevelDataList =data.subReportrevenue;
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: tbAHlevelDataList,
                     colNames : [ 'Account Code', 'Account Name','USD Debit','USD Credit','Balance'],
                     colModel:[
                         {name:'accountNo',index:'accountNo', width:80, align:"left",searchoptions:{sopt:['cn']},classes: 'level_class1'},
                         {name:'accountName',index:'accountName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                         {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                         {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                         {name:'balance',index:'balance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                         ],
                        onCellSelect: function(rowid, iCol)
                        {
                            debugger;
                             Row Click Based Event ******************** Start 
                            var cm = jQuery("#"+subgrid_table_id).jqGrid("getGridParam", "colModel");
                            var voucherNoCell = jQuery("#"+subgrid_table_id).jqGrid("getCell", rowid, "voucherNo");
                            var colName = cm[iCol];
                            console.log(colName);
                            if(colName.name=="voucherNo"){
                                utilsService.reportVoucherPrint(voucherNoCell);
                            }
                            //jqGridRowClickBasedEvent('productMasterGrid',rowid,'viewRow','editrow',iCol,colName.name);
                             Row Click Based Event ******************** Endss  
                        },
                     autowidth: true,
                     height: '100%',
                     pager: pager_id,
                     sortname: 'num',
                     sortorder: "asc",
                     // transaction level
                     subGrid: false,
                     subGridOptions: {
                         "plusicon" : 'ui-icon-plus',
                         "minusicon" : 'ui-icon-minus'
                     },

                     }).jqGrid('setGridParam', { data : tbAHlevelDataList }).trigger("reloadGrid");
                 }
                
                }).error(function(tbAHlevelDataList) {
                });
             }
        }).jqGrid('setGridParam', { data : sgListData }).trigger("reloadGrid");
        $("#opExpensesGridrevenue").jqGrid('navGrid','#opExpensesPage',{edit:false,add:false,del:false,search:false,refresh:false});
        
    }*/
    
    
    
    $scope.OPExpensesGridrevenue = function(sgListData){
        debugger;
        var data=[];
        $("#opExpensesGridrevenue").jqGrid({
            data: sgListData,
            datatype: "local",
            multiboxonly: true,
            autowidth: true,
            height: '100%',
            rowNum:100,
            rowList: [100,200,300],
            multiselect: false,
            loadonce: true,
            gridview:true,
            
            colNames : ['Voyage','Sector','USD Debit','USD Credit','Balance'],
            colModel:[
                {name:'voyageId',index:'voyageId', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                {name:'sector',index:'sector', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                {name:'balance',index:'balance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                ],
            pager: "#opExpensesPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            footerrow: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            loadComplete : function(){
               var $grid = $('#opExpensesGridrevenue');
              var credit = $grid.jqGrid('getCol', 'usdCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'usdDebit', false, 'sum');
                credit = credit.toFixed(2);
                debit=debit.toFixed(2);
                var bal=debit-credit;
                $(this).jqGrid('footerData','set',{ accountName:'Total', usdCredit:credit,usdDebit:debit,balance:bal.toFixed(2)});
                
            },
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#opExpensesGridrevenue').jqGrid ('getRowData', row_id);
                $scope.unfinised.voyageId =rowData.voyageId;
                var Ahurl ='';
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/unfinisedvoyagereport/getSubReportrevenue',$scope.unfinised).success(function(data) {
                 if(data.success){
                     debugger;
                     var glAHlevelDataList =data.subReportrevenue;
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: glAHlevelDataList,
                     colNames : [ 'Account Code', 'Account Name','USD Debit','USD Credit','Balance'],
                     colModel:[
                         {name:'accountNo',index:'accountNo', width:80, align:"left",searchoptions:{sopt:['cn']},classes: 'level_class1'},
                         {name:'accountName',index:'accountName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                         {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                         {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                         {name:'balance',index:'balance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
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
                    $scope.unfinised.accountNo =rowData.accountNo;
                    $("#"+subgrid_child_id).html("<table id='"+subgridchild_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                    $http.post('app/unfinisedvoyagereport/getSubReportuf',$scope.unfinised).success(function(data) {
                     if(data.success){
                         debugger;
                         var tbAHlevelDataLists =data.subReport;
                         $("#"+subgridchild_table_id).jqGrid({
                         datatype: "local",
                         data: tbAHlevelDataLists,
                         colNames:['Voucher Date','Voucher No','Description',"Payer Name",'USD Debit','USD Cr','Vessel','Voyage','Pol','Pod'],
                         colModel:[
                                {name:'voucherDate',index:'voucherDate', width:100, align:"left",searchoptions:{sopt:['cn']},classes: 'level_class2'},
                                {name:'voucherNo',index:'voucherNo', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                {name:'description',index:'description', width:400,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                {name:'payerName',index:'payerName', width:400,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                {name:'vesselCode',index:'vesselCode', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                {name:'voyageId',index:'voyageId', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                            ],
                            onCellSelect: function(rowid, iCol)
                            {
                                debugger;
                                /* Row Click Based Event ******************** Start */
                                var cm = jQuery("#"+subgrid_table_id).jqGrid("getGridParam", "colModel");
                                var voucherNoCell = jQuery("#"+subgrid_table_id).jqGrid("getCell", rowid, "voucherNo");
                                var colName = cm[iCol];
                                console.log(colName);
                                if(colName.name=="voucherNo"){
                                    utilsService.reportVoucherPrint(voucherNoCell);
                                }
                                //jqGridRowClickBasedEvent('productMasterGrid',rowid,'viewRow','editrow',iCol,colName.name);
                                /* Row Click Based Event ******************** Endss */ 
                            },
                         autowidth: true,
                         height: '100%',
                         pager: pager_id,
                         sortname: 'num',
                         sortorder: "asc",
                         // transaction level
                         subGrid: false,
                         subGridOptions: {
                             "plusicon" : 'ui-icon-plus',
                             "minusicon" : 'ui-icon-minus'
                         },

                         }).jqGrid('setGridParam', { data : tbAHlevelDataLists }).trigger("reloadGrid");
                     }
                    
                    }).error(function(tbAHlevelDataList) {
                    });
                 } }).jqGrid('setGridParam', { data : glAHlevelDataList }).trigger("reloadGrid");
                 }
                     
                
                }).error(function(tbAHlevelDataList) {
                });
            }
        }).jqGrid('setGridParam', { data : sgListData }).trigger("reloadGrid");

        $("#opExpensesGridrevenue").jqGrid('navGrid','#opExpensesPage',{edit:false,add:false,del:false,search:false,refresh:false});
        
    }
    
    
    
    
    
    
    
    
  /*  $scope.OPExpensesGridcost = function(sgListData){
        debugger;
        var data=[];
        $("#opExpensesGridrevenue").jqGrid({
            data: sgListData,
            datatype: "local",
            multiboxonly: true,
            autowidth: true,
            height: '100%',
            rowNum:100,
            rowList: [100,200,300],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : ['Voyage','Sector','USD Debit','USD Credit','Balance'],
            colModel:[
                {name:'voyageId',index:'voyageId', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                {name:'sector',index:'sector', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                {name:'balance',index:'balance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                ],
            pager: "#opExpensesPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            footerrow: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            loadComplete : function(){
               var $grid = $('#opExpensesGridrevenue');
              var credit = $grid.jqGrid('getCol', 'usdCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'usdDebit', false, 'sum');
                credit = credit.toFixed(2);
                debit=debit.toFixed(2);
                var bal=debit-credit;
                $(this).jqGrid('footerData','set',{ accountName:'Total', usdCredit:credit,usdDebit:debit,balance:bal.toFixed(2)});
                
            },
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#opExpensesGridrevenue').jqGrid ('getRowData', row_id);
                $scope.unfinised.voyageId =rowData.voyageId;
                var Ahurl ='';
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/unfinisedvoyagereport/getSubReportcost',$scope.unfinised).success(function(data) {
                 if(data.success){
                     debugger;
                     var tbAHlevelDataList =data.subReportcost;
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: tbAHlevelDataList,
                     colNames : [ 'Account Code', 'Account Name','USD Debit','USD Credit','Balance'],
                     colModel:[
                         {name:'accountNo',index:'accountNo', width:80, align:"left",searchoptions:{sopt:['cn']},classes: 'level_class1'},
                         {name:'accountName',index:'accountName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                         {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                         {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                         {name:'balance',index:'balance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                         ],
                        onCellSelect: function(rowid, iCol)
                        {
                            debugger;
                             Row Click Based Event ******************** Start 
                            var cm = jQuery("#"+subgrid_table_id).jqGrid("getGridParam", "colModel");
                            var voucherNoCell = jQuery("#"+subgrid_table_id).jqGrid("getCell", rowid, "voucherNo");
                            var colName = cm[iCol];
                            console.log(colName);
                            if(colName.name=="voucherNo"){
                                utilsService.reportVoucherPrint(voucherNoCell);
                            }
                            //jqGridRowClickBasedEvent('productMasterGrid',rowid,'viewRow','editrow',iCol,colName.name);
                             Row Click Based Event ******************** Endss  
                        },
                     autowidth: true,
                     height: '100%',
                     pager: pager_id,
                     sortname: 'num',
                     sortorder: "asc",
                     // transaction level
                     subGrid: false,
                     subGridOptions: {
                         "plusicon" : 'ui-icon-plus',
                         "minusicon" : 'ui-icon-minus'
                     },

                     }).jqGrid('setGridParam', { data : tbAHlevelDataList }).trigger("reloadGrid");
                 }
                
                }).error(function(tbAHlevelDataList) {
                });
             }
        }).jqGrid('setGridParam', { data : sgListData }).trigger("reloadGrid");
        $("#opExpensesGridrevenue").jqGrid('navGrid','#opExpensesPage',{edit:false,add:false,del:false,search:false,refresh:false});
        
    }*/
    
    
    
    $scope.OPExpensesGridcost = function(sgListData){
        debugger;
        var data=[];
        $("#opExpensesGridrevenue").jqGrid({
            data: sgListData,
            datatype: "local",
            multiboxonly: true,
            autowidth: true,
            height: '100%',
            rowNum:100,
            rowList: [100,200,300],
            multiselect: false,
            loadonce: true,
            gridview:true,
            
            colNames : ['Voyage','Sector','USD Debit','USD Credit','Balance'],
            colModel:[
                {name:'voyageId',index:'voyageId', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                {name:'sector',index:'sector', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                {name:'balance',index:'balance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                ],
            pager: "#opExpensesPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            footerrow: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            loadComplete : function(){
               var $grid = $('#opExpensesGridrevenue');
              var credit = $grid.jqGrid('getCol', 'usdCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'usdDebit', false, 'sum');
                credit = credit.toFixed(2);
                debit=debit.toFixed(2);
                var bal=debit-credit;
                $(this).jqGrid('footerData','set',{ accountName:'Total', usdCredit:credit,usdDebit:debit,balance:bal.toFixed(2)});
                
            },
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#opExpensesGridrevenue').jqGrid ('getRowData', row_id);
                $scope.unfinised.voyageId =rowData.voyageId;
                var Ahurl ='';
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/unfinisedvoyagereport/getSubReportcost',$scope.unfinised).success(function(data) {
                 if(data.success){
                     debugger;
                     var glAHlevelDataList =data.subReportcost;
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: glAHlevelDataList,
                     colNames : [ 'Account Code', 'Account Name','USD Debit','USD Credit','Balance'],
                     colModel:[
                         {name:'accountNo',index:'accountNo', width:80, align:"left",searchoptions:{sopt:['cn']},classes: 'level_class1'},
                         {name:'accountName',index:'accountName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                         {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                         {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                         {name:'balance',index:'balance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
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
                    $scope.unfinised.accountNo =rowData.accountNo;
                    $("#"+subgrid_child_id).html("<table id='"+subgridchild_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                    $http.post('app/unfinisedvoyagereport/getSubReportuf',$scope.unfinised).success(function(data) {
                     if(data.success){
                         debugger;
                         var tbAHlevelDataLists =data.subReport;
                         $("#"+subgridchild_table_id).jqGrid({
                         datatype: "local",
                         data: tbAHlevelDataLists,
                         colNames:['Voucher Date','Voucher No','Description',"Payer Name",'USD Debit','USD Cr','Vessel','Voyage','Pol','Pod'],
                         colModel:[
                                {name:'voucherDate',index:'voucherDate', width:100, align:"left",searchoptions:{sopt:['cn']},classes: 'level_class2'},
                                {name:'voucherNo',index:'voucherNo', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                {name:'description',index:'description', width:400,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                {name:'payerName',index:'payerName', width:400,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                {name:'vesselCode',index:'vesselCode', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                {name:'voyageId',index:'voyageId', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                            ],
                            onCellSelect: function(rowid, iCol)
                            {
                                debugger;
                                /* Row Click Based Event ******************** Start */
                                var cm = jQuery("#"+subgrid_table_id).jqGrid("getGridParam", "colModel");
                                var voucherNoCell = jQuery("#"+subgrid_table_id).jqGrid("getCell", rowid, "voucherNo");
                                var colName = cm[iCol];
                                console.log(colName);
                                if(colName.name=="voucherNo"){
                                    utilsService.reportVoucherPrint(voucherNoCell);
                                }
                                //jqGridRowClickBasedEvent('productMasterGrid',rowid,'viewRow','editrow',iCol,colName.name);
                                /* Row Click Based Event ******************** Endss */ 
                            },
                         autowidth: true,
                         height: '100%',
                         pager: pager_id,
                         sortname: 'num',
                         sortorder: "asc",
                         // transaction level
                         subGrid: false,
                         subGridOptions: {
                             "plusicon" : 'ui-icon-plus',
                             "minusicon" : 'ui-icon-minus'
                         },

                         }).jqGrid('setGridParam', { data : tbAHlevelDataLists }).trigger("reloadGrid");
                     }
                    
                    }).error(function(tbAHlevelDataList) {
                    });
                 } }).jqGrid('setGridParam', { data : glAHlevelDataList }).trigger("reloadGrid");
                 }
                     
                
                }).error(function(tbAHlevelDataList) {
                });
            }
        }).jqGrid('setGridParam', { data : sgListData }).trigger("reloadGrid");

        $("#opExpensesGridrevenue").jqGrid('navGrid','#opExpensesPage',{edit:false,add:false,del:false,search:false,refresh:false});
        
    }
    
    
    
    
/*    $scope.OPExpensesGridrevenue = function(sgListData){
        debugger;
        var data=[];
        $("#opExpensesGridrevenue").jqGrid({
            data: sgListData,
            datatype: "local",
            multiboxonly: true,
            autowidth: true,
            height: '100%',
            rowNum:100,
            rowList: [100,200,300],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Account Code', 'Account Name','USD Debit','USD Credit','Balance'],
            colModel:[
                {name:'accountNo',index:'accountNo', width:80, align:"left",searchoptions:{sopt:['cn']},classes: 'level_class1'},
                {name:'accountName',index:'accountName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                {name:'balance',index:'balance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                ],
            pager: "#opExpensesPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            footerrow: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            loadComplete : function(){
               var $grid = $('#opExpensesGrid');
              var credit = $grid.jqGrid('getCol', 'usdCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'usdDebit', false, 'sum');
                credit = credit.toFixed(2);
                debit=debit.toFixed(2);
                var bal=debit-credit;
                $(this).jqGrid('footerData','set',{ accountName:'Total', usdCredit:credit,usdDebit:debit,balance:bal.toFixed(2)});
                
            },
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#opExpensesGrid').jqGrid ('getRowData', row_id);
                $scope.unfinised.accountNo =rowData.accountNo;
                var Ahurl ='';
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('analytical/unfinisedvoyagereport/getSubReportrevenue',$scope.unfinised).success(function(data) {
                 if(data.success){
                     debugger;
                     var tbAHlevelDataList =data.subReport;
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: tbAHlevelDataList,
                     colNames:['Voucher Date','Voucher No','Description',"Payer Name",'USD Debit','USD Cr','Vessel','Voyage','Pol','Pod'],
                     colModel:[
                            {name:'voucherDate',index:'voucherDate', width:100, align:"left",searchoptions:{sopt:['cn']},classes: 'level_class2'},
                            {name:'voucherNo',index:'voucherNo', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                            {name:'description',index:'description', width:400,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                            {name:'payerName',index:'payerName', width:400,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                            {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                            {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                            {name:'vesselCode',index:'vesselCode', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                            {name:'voyageId',index:'voyageId', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                            {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                            {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                        ],
                        onCellSelect: function(rowid, iCol)
                        {
                            debugger;
                             Row Click Based Event ******************** Start 
                            var cm = jQuery("#"+subgrid_table_id).jqGrid("getGridParam", "colModel");
                            var voucherNoCell = jQuery("#"+subgrid_table_id).jqGrid("getCell", rowid, "voucherNo");
                            var colName = cm[iCol];
                            console.log(colName);
                            if(colName.name=="voucherNo"){
                                utilsService.reportVoucherPrint(voucherNoCell);
                            }
                            //jqGridRowClickBasedEvent('productMasterGrid',rowid,'viewRow','editrow',iCol,colName.name);
                             Row Click Based Event ******************** Endss  
                        },
                     autowidth: true,
                     height: '100%',
                     pager: pager_id,
                     sortname: 'num',
                     sortorder: "asc",
                     // transaction level
                     subGrid: false,
                     subGridOptions: {
                         "plusicon" : 'ui-icon-plus',
                         "minusicon" : 'ui-icon-minus'
                     },

                     }).jqGrid('setGridParam', { data : tbAHlevelDataList }).trigger("reloadGrid");
                 }
                
                }).error(function(tbAHlevelDataList) {
                });
             }
        }).jqGrid('setGridParam', { data : sgListData }).trigger("reloadGrid");
        $("#opExpensesGridrevenue").jqGrid('navGrid','#opExpensesPage',{edit:false,add:false,del:false,search:false,refresh:false});
        
    }*/
    
  
    
  
    
    $scope.exportunfinisedvoyagereport = function(unfinised) {
        
       // $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy');
        
      //  $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy 23:59');

        if ($scope.unfinised.closeDate != null && $scope.unfinised.closeDate != '' && $scope.unfinised.closeDate != undefined) {

            $http.post('app/unfinisedvoyagereport/generateExcelReport', $scope.unfinised).success(function(data) {
                if (data.success == true) {
                    logger.logSuccess("Report Exported successfully!");
                    $scope.unfinised.filePath = "filePath/" + data.fileName;
                    $scope.unfinised.fileName = data.fileName;
                    $timeout(function() {
                        $('#excelExportunfinised').simulateClick('click')
                    }, 100);
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {
            logger.logError("Please select the ClosingDate");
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
    
    $scope.exportunfinisedvoyagesummaryreport = function(unfinised) {
        
        // $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy');
         
       //  $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy 23:59');

         if ($scope.unfinised.closeDate != null && $scope.unfinised.closeDate != '' && $scope.unfinised.closeDate != undefined) {
             
             $http.post('app/unfinisedvoyagereport/generateExcelSummaryReport', $scope.unfinised).success(function(data) {
                 if (data.success == true) {
                     logger.logSuccess("Report Exported successfully!");
                     $scope.unfinised.filePath = "filePath/" + data.fileName;
                     $scope.unfinised.fileName = data.fileName;
                     $timeout(function() {
                         $('#excelExportunfinisedsummary').simulateClick('click')
                     }, 100);
                 }
             }).error(function(data) {
                 logger.logError("Error Please Try Again");
             });
         } else {
             logger.logError("Please select the ClosingDate");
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
     
     
     $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
         $scope.companyList = datas;
         console.log("Kathir Check Data")
         console.log(datas);
        // var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
        // $scope.unfinised.company=foundItemDest.id;
         }).error(function(datas) {
     });   
     
     
    
    
    $scope.formreset = function() {
        $scope.unfinised.month ='';
        $scope.unfinised.year = '';
        $scope.unfinised.closeDate = '';
        
        
    }
            
 });
