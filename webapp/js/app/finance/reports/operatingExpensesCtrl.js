'use strict';
app.controller('operatingExpensesCtrl', function($templateCache, $scope,$timeout, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter,utilsService) {
    $scope.operatingExp = {
            fromDate:'',
            toDate:'',
            type:'VOY',
            formCode:'',
            accountNo:'',
            objGroupCodes:[],
            groupCode:'',
            pol:'',
            lpol:[],
            pod:'',
            lpod : [],
            thirdpartyvoyageId:'',
            polSeq:'',
            podSeq:'',
            companyCode:'',
            objCompCodes:[],
            analcheck:false,
            analexpcheck:false,
            analmexpcheck:false
    };
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 100;
    $scope.subGroupList = [];
    $scope.companyList = [];
    $scope.groupHeadList=[];
    $scope.cmpCount = 0;
    $http.post('app/dashboard/getUserObj').success(function(comdatas){
        $scope.companyCode=comdatas.companyCode;
    }).error(function(datas){
        logger.logError("Error");
    });
    var formCode = $('#form_code_id').val();
    $scope.operatingExp.formCode = formCode;
    $scope.getDropDownList = function() {
        $http.post('analytical/operatingExpenses/getDropDownList',$scope.operatingExp).success(function(data) {
            $scope.vesselList = data.vesselList;
            $scope.voyageList = data.voyageList;
            $scope.serviceList=data.serviceList;
            $scope.thirdVoyageList=data.thirdVoyageList;
            $scope.accoundHeadList=data.accountHeadList;
        }).error(function(data) {
        });
      
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(data) {
            console.log("operating")
            console.log(data)
            $scope.companyList=data;
           
        }).error(function(data) {
        });
        
    };
    
    $scope.getDropDownList();
    
    $scope.search=function(){
    
            $scope.viewOpxReport();
    }
    
     $scope.$watch('operatingExp.voyageId', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {


 var url = 'app/commonUtility/getPortByVoyage?voyageId=' + newValue;
            $http.get(url).success(function(datas) {
            	$scope.polList = datas.voyagebasedportList;
                if (datas.portList.length > 0) {
                    $scope.polSeqList = datas.portList;
                    $scope.podSeqList = datas.portList;
                } else {
                    $scope.polSeqList = [];
                    $scope.polSeqList = 'Select';
                    $scope.podSeqList = [];
                    $scope.podSeqList = 'Select';
                }
                
          		//pol list
                $timeout(function() { // You might need this timeout to be sure its run after DOM render.      
                    $("#pol").multiselect({
                        maxHeight: 200,
                        includeSelectAllOption: true,
                        selectAllText: 'Select All',
                        enableFiltering: true,
                        enableCaseInsensitiveFiltering: true,
                        filterPlaceholder: 'Search',
                        onChange: function(element, checked) {
                          console.log(element);
                               $scope.operatingExp.podSeq ='';
                              // $scope.operatingExp.polSeq =;
                           var ct=""; 
                           var pol="";
                           if($scope.polList.length>0){
                               console.log($scope.operatingExp.lpol);
                               $scope.operatingExp.pol='';
                              angular.forEach($scope.operatingExp.lpol, function (item, key) {
                                  console.log("pol")
                                  console.log(item);
                                  let polseq=item.id.split("-");
                                  if(pol==""){
                                	  pol = "'"+polseq[0]+"'";
                                  }else{
                                	  pol +=",'"+polseq[0]+"'";
                                  }
                                  if(ct==""){
                                      ct = "'"+polseq[1]+"'";
                                  }else{
                                      ct +=",'"+polseq[1]+"'";
                                  }
                                  $scope.operatingExp.polSeq=pol;
                                  $scope.operatingExp.pol = ct;
                                  
                                  console.log(" pol selected")
                                   console.log( $scope.operatingExp.pol)
                              });
                           }
                        
                           else{
                               $scope.polList = [];
                               $scope.polList = 'Select';
                           }
                        }
                    });
                    $("#pol").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                    $('#pol').multiselect('deselectAll', false);
                    $('#pol').multiselect('updateButtonText');
                    $("#pol").multiselect('rebuild');
                }, 2, false); 
        		
                
                });
            
            
        	
        		
        		
      
        	

           
        } else {
        	$http.get('app/TransQuot/getPort').success(function(datas) {
                
        		$scope.polList = datas;
        		
        	
        	//pol list
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.      
                $("#pol").multiselect({
                    maxHeight: 200,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                      console.log(element);
                           $scope.operatingExp.podSeq ='';
                          // $scope.operatingExp.polSeq ='';
                       var ct=""; 
                       var pol="";
                       if($scope.polList.length>0){
                           console.log($scope.operatingExp.lpol);
                           $scope.operatingExp.pol='';
                          angular.forEach($scope.operatingExp.lpol, function (item, key) {
                              console.log("pol")
                              console.log(item);
                         
                              if(item.id.includes("-")){
                              let polseq=item.id.split("-");
                              if(pol==""){
                            	  pol = "'"+polseq[0]+"'";
                              }else{
                            	  pol +=",'"+polseq[0]+"'";
                              }
                              if(ct==""){
                                  ct = "'"+polseq[1]+"'";
                              }else{
                                  ct +=",'"+polseq[1]+"'";
                              }
                              $scope.operatingExp.polSeq=pol;
                              $scope.operatingExp.pol = ct;
                              }else{
                            	     if(ct==""){
                                  ct = "'"+item.id+"'";
                              }else{
                                  ct +=",'"+ item.id+"'";
                              }       
                              $scope.operatingExp.pol = ct;
                              $scope.operatingExp.polSeq =null;
                              }
                              console.log(" pol selected")
                               console.log( $scope.operatingExp.pol)
                          });
                       }
                    
                       else{
                           $scope.polList = [];
                           $scope.polList = 'Select';
                       }
                    }
                });
                $("#pol").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                $('#pol').multiselect('deselectAll', false);
                $('#pol').multiselect('updateButtonText');
                $("#pol").multiselect('rebuild');
            }, 2, false); 
            
        	});
           
        }
    });
    
    
    
    $scope.$watch('operatingExp.type',function(newVal,oldVal){
        $scope.operatingExp.vesselCode='';
        $scope.operatingExp.voyageId='';
        $scope.operatingExp.serviceCode='';
        $("#opExpensesGrid").jqGrid('clearGridData'); 
        $('#opExpensesGrid').jqGrid('footerData','set',{ accountName:'Total', usdCredit:0,usdDebit:0});

    })
    
    $scope.viewOpxReport = function(){
    	$scope.operatingExp.analcheck=true;
        debugger;
        var isValid=true;
        /*if($scope.operatingExp.type =='VSL' && utilsService.isUndefinedOrNull($scope.operatingExp.vesselCode)){
          logger.logError('Please select vessel');  isValid=false;
        }else if($scope.operatingExp.type =='SER' && utilsService.isUndefinedOrNull($scope.operatingExp.serviceCode)){
          logger.logError('Please select service'); isValid=false;  
        }else if($scope.operatingExp.type =='VOY' && utilsService.isUndefinedOrNull($scope.operatingExp.voyageId)){
          logger.logError('Please select voyage');   isValid=false;
        }*/
        if(isValid){
            if($scope.operatingExp.groupCode == null  ||  $scope.operatingExp.groupCode == ''){
            $scope.operatingExp.groupCode="'40%','50%','60%','70%','80%'";
            }
            if($scope.operatingExp.companyCode!=null && $scope.operatingExp.companyCode != ''){
            $http.post('analytical/operatingExpenses/getMainReport', $scope.operatingExp).success(function(data) {
                    console.log(data);
                    $("#opExpensesGrid").jqGrid('clearGridData'); 
                    $scope.OPExpensesGrid(data.mainReport);
                    $scope.operatingExp.analcheck=false;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.operatingExp.analcheck=false;
            });
            }else{
            	logger.logError("Company Field is Required");
            	 $scope.operatingExp.analcheck=false;
            }
        }
      
    };


    $scope.clearSequence = function(){
    $scope.operatingExp.podSeq = '';
    $scope.operatingExp.polSeq = '';
     }


$scope.clearPODandPOL = function(){
    $scope.operatingExp.pod = '';
    $scope.operatingExp.pol = '';
    $scope.operatingExp.lpod = [];
    $scope.operatingExp.lpol = [];
     }

$scope.$watch('operatingExp.podSeq', function(newValue, oldValue) {
    if(newValue!=null && newValue!=''){
        $scope.operatingExp.pod = '';
    $scope.operatingExp.pol = '';
    $scope.operatingExp.lpod = [];
    $scope.operatingExp.lpol = [];
    }
 
  });

$scope.$watch('operatingExp.polSeq', function(newValue, oldValue) {
    if(newValue!=null && newValue!=''){
        $scope.operatingExp.pod = '';
  //  $scope.operatingExp.pol = '';
    $scope.operatingExp.lpod = [];
    $scope.operatingExp.lpol = [];
        }
 
  });


    $scope.exportExcel = function(){
        var isValid=true;
    	$scope.operatingExp.analexpcheck=true;
        /*if($scope.operatingExp.type =='VSL' && utilsService.isUndefinedOrNull($scope.operatingExp.vesselCode)){
          logger.logError('Please select vessel');  isValid=false;
        }else if($scope.operatingExp.type =='SER' && utilsService.isUndefinedOrNull($scope.operatingExp.serviceCode)){
          logger.logError('Please select service'); isValid=false;  
        }else if($scope.operatingExp.type =='VOY' && utilsService.isUndefinedOrNull($scope.operatingExp.voyageId)){
          logger.logError('Please select voyage');   isValid=false;
        }*/
        if(isValid){
        	if($scope.operatingExp.companyCode!=null && $scope.operatingExp.companyCode != ''){

            $http.post('analytical/operatingExpenses/exportExcel', $scope.operatingExp).success(function(data) {
                if(data.success){
                    debugger;
                    $("#TBExport").bind('click', function() {
                    });
                    $('#TBExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                	$scope.operatingExp.analexpcheck=false;
                }else{
                    logger.logSuccess("Failed to export");
                    $scope.operatingExp.analexpcheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.operatingExp.analexpcheck=false;
            });
        	}else{
            	logger.logError("Company Field is Required");
            	$scope.operatingExp.analexpcheck=false;
            }
        }
    }
    $scope.monthlyPerformanceExcel = function(){
        var isValid=true;
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
    	$scope.operatingExp.analmexpcheck=true;
      
        
        $scope.filename="MonthlyPerfReport"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.operatingExp.filename="MonthlyPerfReport"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
        if(isValid){
        	if($scope.operatingExp.companyCode!=null && $scope.operatingExp.companyCode != ''){
            $http.post('analytical/operatingExpenses/monthlyPerformanceExcel', $scope.operatingExp).success(function(data) {
                if(data.success){
                    debugger;
                    
                    $('#exportXl').remove();
                    $('.excelexportoption').append('<div id="exportXl"></div>');
                            var file='<a id="monthlyperExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                        
                           $('#exportXl').append(file);
                            
                            
                    $("#monthlyperExcelExport").bind('click', function() {
                    });
                    $('#monthlyperExcelExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                	$scope.operatingExp.analmexpcheck=false;
                }else{
                    logger.logSuccess("Failed to export");
                    $scope.operatingExp.analmexpcheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.operatingExp.analmexpcheck=false;
            });
        	}else{
            	logger.logError("Company Field is Required");
            	$scope.operatingExp.analmexpcheck=false;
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
    $scope.OPExpensesGrid = function(sgListData){
        debugger;
        var data=[];
        $("#opExpensesGrid").jqGrid({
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
            colNames : [ 'Account Code', 'Account Name','USD Debit','USD Credit','USD Balance','AED Debit','AED Credit','AED Balance'],
            colModel:[
                {name:'accountNo',index:'accountNo', width:80, align:"left",searchoptions:{sopt:['cn']},classes: 'level_class1'},
                {name:'accountName',index:'accountName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1',formatter: 'number', formatoptions: {thousandsSeparator: ",", decimalPlaces: 2}},
                {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1',formatter: 'number', formatoptions: {thousandsSeparator: ",", decimalPlaces: 2}},
                {name:'balance',index:'balance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1',formatter: 'number', formatoptions: {thousandsSeparator: ",", decimalPlaces: 2}},
                {name:'debitAed',index:'debitAed', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1',formatter: 'number', formatoptions: {thousandsSeparator: ",", decimalPlaces: 2}},
                {name:'creditAed',index:'creditAed', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1',formatter: 'number', formatoptions: {thousandsSeparator: ",", decimalPlaces: 2}},
                {name:'balanceAed',index:'balanceAed', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1',formatter: 'number', formatoptions: {thousandsSeparator: ",", decimalPlaces: 2}},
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
               
               // USD totals
               var credit = $grid.jqGrid('getCol', 'usdCredit', false, 'sum');
               var debit = $grid.jqGrid('getCol', 'usdDebit', false, 'sum');
               credit = credit.toFixed(2);
               debit = debit.toFixed(2);
               var bal = debit - credit;
               
               // AED totals
               var creditAed = $grid.jqGrid('getCol', 'creditAed', false, 'sum');
               var debitAed = $grid.jqGrid('getCol', 'debitAed', false, 'sum');
               creditAed = creditAed.toFixed(2);
               debitAed = debitAed.toFixed(2);
               var balAed = debitAed - creditAed;
               
               // Set footer data with both USD and AED totals
               $(this).jqGrid('footerData', 'set', {
                   accountName: 'Total',
                   usdCredit: credit,
                   usdDebit: debit,
                   balance: bal.toFixed(2),
                   creditAed: creditAed,
                   debitAed: debitAed,
                   balanceAed: balAed.toFixed(2)
               });
                
            },
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#opExpensesGrid').jqGrid ('getRowData', row_id);
                $scope.operatingExp.accountNo =rowData.accountNo;
                var Ahurl ='';
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('analytical/operatingExpenses/getSubReport',$scope.operatingExp).success(function(data) {
                 if(data.success){
                     debugger;
                     var tbAHlevelDataList =data.subReport;
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: tbAHlevelDataList,
                     colNames:['Voucher Date','Voucher No','Description',"Payer Name",'USD Debit','USD Credit','AED Debit','AED Credit','Vessel','Voyage','Pol','Pod'],
                     colModel:[
                            {name:'voucherDate',index:'voucherDate', width:100, align:"left",searchoptions:{sopt:['cn']},classes: 'level_class2'},
                            {name:'voucherNo',index:'voucherNo', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                            {name:'description',index:'description', width:400,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                            {name:'payerName',index:'payerName', width:400,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                            {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2',formatter: 'number', formatoptions: {thousandsSeparator: ",", decimalPlaces: 2}},
                            {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2',formatter: 'number', formatoptions: {thousandsSeparator: ",", decimalPlaces: 2}},

                            {name:'debitAed',index:'debitAed', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2',formatter: 'number', formatoptions: {thousandsSeparator: ",", decimalPlaces: 2}},
                            {name:'creditAed',index:'creditAed', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2',formatter: 'number', formatoptions: {thousandsSeparator: ",", decimalPlaces: 2}},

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

                     }).jqGrid('setGridParam', { data : tbAHlevelDataList }).trigger("reloadGrid");
                 }
                
                }).error(function(tbAHlevelDataList) {
                });
             }
        }).jqGrid('setGridParam', { data : sgListData }).trigger("reloadGrid");
        $("#opExpensesGrid").jqGrid('navGrid','#opExpensesPage',{edit:false,add:false,del:false,search:false,refresh:false});
        
    }
    $http.get('analytical/operatingExpenses/getGroupHeadList').success(function(data) {
        $scope.groupHeadList = data;
        
        $timeout(function() { 
            var groupCodes = "";
            $("#txtGroupCode").multiselect({
                maxHeight: 400,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                   
                  if($scope.operatingExp.objGroupCodes.length>0){
                      groupCodes="";
                      angular.forEach($scope.operatingExp.objGroupCodes, function (item, key) {
                          if($scope.operatingExp.objGroupCodes.length>0){
                            
                              if($scope.operatingExp.objGroupCodes[key]!=undefined){
                                  
                                  var companyCode = item.id;
                                  
                                  if(groupCodes==""){
                                      groupCodes = "'"+item.id+"%'";
                                  }else{
                                      groupCodes +=",'"+ item.id+"%'";
                                  }       
                                  $scope.operatingExp.groupCode = groupCodes;
                              }                             
                          }                              
                      });
                  }else{
                      $scope.operatingExp.groupCode = '';
                  }
                  console.log($scope.generalLedger.groupCode);
                }
              });
            var incomeObj=$filter('filter')($scope.groupHeadList,{id:'40'},true);
            var expObj=$filter('filter')($scope.groupHeadList,{id:'60'},true);
            var cosObj=$filter('filter')($scope.groupHeadList,{id:'50'},true);
            var orObj=$filter('filter')($scope.groupHeadList,{id:'70'},true);
            var oepObj=$filter('filter')($scope.groupHeadList,{id:'80'},true);
            $("#txtGroupCode").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
            $("#txtGroupCode").find("option[label='"+incomeObj[0].text+"']").prop("selected", "selected");
            $("#txtGroupCode").find("option[label='"+expObj[0].text+"']").prop("selected", "selected");
            $("#txtGroupCode").find("option[label='"+cosObj[0].text+"']").prop("selected", "selected");
            $("#txtGroupCode").find("option[label='"+orObj[0].text+"']").prop("selected", "selected");
            $("#txtGroupCode").find("option[label='"+oepObj[0].text+"']").prop("selected", "selected");
            //$("#txtGroupCode").find("option").prop('selected','selected')
            groupCodes="'40%','50%','60%','70%','80%'";
            $scope.operatingExp.groupCode=groupCodes;
            $("#txtGroupCode").multiselect("refresh");
            }, 2, false);
    }).error(function(data) {
    });
    
    $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(data) {
        console.log("operating",data)
        console.log(data)
        $scope.companyList=data;
      
$timeout(function () {
    const foundItemDest = $filter('filter')($scope.companyList, { baseCompany: 1 })[0];

    $scope.operatingExp.objCompCodes = foundItemDest ? [foundItemDest] : [];
    $scope.operatingExp.companyCode = foundItemDest ? "'" + foundItemDest.id + "'" : '';
    $scope.cmpCount = 0;

    $timeout(function () {
        $("#txtCompanyCode").multiselect({
            maxHeight: 400,
            includeSelectAllOption: true,
            selectAllText: 'Select All',
            enableFiltering: true,
            enableCaseInsensitiveFiltering: true,
            filterPlaceholder: 'Search',
            onChange: function (element, checked) {
                $scope.cmpCount++;

                $timeout(function () {
                    $scope.$apply(function () {
                        // On first user change, remove base company if it's present
                        if ($scope.cmpCount === 1 && foundItemDest) {
                            const index = $scope.operatingExp.objCompCodes.findIndex(c => c.id === foundItemDest.id);
                            if (index !== -1) {
                                $scope.operatingExp.objCompCodes.splice(index, 1);

                                // Update the multiselect AFTER model changes
                                $timeout(function() {
                                    $("#txtCompanyCode").multiselect("deselect", foundItemDest.id);
                                    $("#txtCompanyCode").multiselect("refresh");
                                }, 0);
                            }
                        }

                        // Update companyCode from current selected companies
                        const compCodes = $scope.operatingExp.objCompCodes
                            .filter(item => item && item.id)
                            .map(item => `'${item.id}'`)
                            .join(",");
                        $scope.operatingExp.companyCode = compCodes;
                    });
                }, 300);
            }
        });

        // Select base company only initially
        if (foundItemDest) {
            $("#txtCompanyCode").multiselect("select", foundItemDest.id);
            $("#txtCompanyCode").multiselect("refresh");
        }
    }, 0);
}, 0);





    /* $timeout(function() { 
        var compCodes = "";
        var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
        console.log('---DfId',foundItemDest.id)
        if(foundItemDest.id=='C0001'){
            var compObj=$filter('filter')($scope.companyList,{id:'C0001'},true);
            $scope.operatingExp.companyCode="'C0001'";
            $scope.operatingExp.objCompCodes.push(foundItemDest);
            }else if(foundItemDest.id=='C0028'){
            	var compObj=$filter('filter')($scope.companyList,{id:'C0028'},true);
            	 $scope.operatingExp.companyCode="'C0028'";
             	$scope.operatingExp.objCompCodes.push(foundItemDest);

            }else if(foundItemDest.id=='C0029'){
            	var compObj=$filter('filter')($scope.companyList,{id:'C0029'},true);
            	 $scope.operatingExp.companyCode="'C0029'";
              	$scope.operatingExp.objCompCodes.push(foundItemDest);
            }else if(foundItemDest.id=='C0031'){
            	var compObj=$filter('filter')($scope.companyList,{id:'C0031'},true);
            	 $scope.operatingExp.companyCode="'C0031'";
              	$scope.operatingExp.objCompCodes.push(foundItemDest);
            }else if(foundItemDest.id=='C0032'){
            	var compObj=$filter('filter')($scope.companyList,{id:'C0032'},true);
            	 $scope.operatingExp.companyCode="'C0032'";
              	$scope.operatingExp.objCompCodes.push(foundItemDest);
            }else if(foundItemDest.id=='C0033'){
            	var compObj=$filter('filter')($scope.companyList,{id:'C0033'},true);
            	 $scope.operatingExp.companyCode="'C0033'";
              	$scope.operatingExp.objCompCodes.push(foundItemDest);
            }
   
        $("#txtCompanyCode").multiselect({
            maxHeight: 400,
            includeSelectAllOption: true,
            selectAllText: 'Select All',
            enableFiltering: true,
            enableCaseInsensitiveFiltering: true,
            filterPlaceholder: 'Search',
            onChange: function(element, checked) {
              // $scope.operatingExp.objCompCodes[0].id.push($scope.operatingExp.companyCode);
            	$scope.operatingExp.objCompCodes.push(foundItemDest);
              if($scope.operatingExp.objCompCodes.length>0){
            	  compCodes="";
            	 
                  angular.forEach($scope.operatingExp.objCompCodes, function (item, key) {
                      if($scope.operatingExp.objCompCodes.length>0){
                        
                          if($scope.operatingExp.objCompCodes[key]!=undefined){
                            
                              
                              if(compCodes==""){
                            	  compCodes = "'"+item.id+"'";
                              }else{
                            	  compCodes +=",'"+ item.id+"'";
                              }       
                              $scope.operatingExp.companyCode = compCodes;
                              
                          }                             
                      }                              
                  });
              }else{
                  $scope.operatingExp.companyCode = '';
              }
            
            }
          });
        console.log('COM DATA',$scope.operatingExp.companyCode)
        $("#txtCompanyCode").find("option[label='"+compObj[0].text+"']").prop("selected", "selected");
        $scope.operatingExp.objCompCodes=foundItemDest.id
        $("#txtCompanyCode").multiselect("refresh");
        }, 2, false); */
    //$("#txtCompanyCode").multiselect('selectAllText', $scope.operatingExp.objCompCodes);
}).error(function(data) {
});
    
    
    
    $http.get('app/TransQuot/getPod').success(function(datas) {
        $scope.podList = datas;
       // $scope.polList = datas;
        
        
        $timeout(function() { // You might need this timeout to be sure its run after DOM render.      
            $("#pod").multiselect({
                maxHeight: 200,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                       $scope.operatingExp.podSeq ='';
                       $scope.operatingExp.polSeq ='';

                  console.log(element);
                   var ct=""; 
                   if($scope.podList.length>0){   
                       console.log($scope.operatingExp.lpod);
                       $scope.operatingExp.pod ='';
                      angular.forEach($scope.operatingExp.lpod, function (item, key) {
                          console.log("pod")
                          console.log(item);
                          if(ct==""){
                              ct = "'"+item.id+"'";
                          }else{
                              ct +=",'"+ item.id+"'";
                          }       
                          $scope.operatingExp.pod = ct;
                          console.log("pod selected")
                           console.log( $scope.operatingExp.pod)
                      });
                   }
                
                   else{
                       $scope.podList = [];
                       $scope.podList = 'Select';
                   }
                }
            });
            $("#pod").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
        }, 2, false); 
        
  /*      if($scope.operatingExp.voyageId=='' || $scope.operatingExp.thirdpartyvoyageId==''){
      //pol list
        $timeout(function() { // You might need this timeout to be sure its run after DOM render.      
            $("#pol").multiselect({
                maxHeight: 200,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                  console.log(element);
                       $scope.operatingExp.podSeq ='';
                       $scope.operatingExp.polSeq ='';
                   var ct=""; 
                   if($scope.polList.length>0){
                       console.log($scope.operatingExp.lpol);
                       $scope.operatingExp.pol='';
                      angular.forEach($scope.operatingExp.lpol, function (item, key) {
                          console.log("pol")
                          console.log(item);
                          if(ct==""){
                              ct = "'"+item.id+"'";
                          }else{
                              ct +=",'"+ item.id+"'";
                          }       
                          $scope.operatingExp.pol = ct;
                          console.log(" pol selected")
                           console.log( $scope.operatingExp.pol)
                      });
                   }
                
                   else{
                       $scope.polList = [];
                       $scope.polList = 'Select';
                   }
                }
            });
            $("#pol").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
            $('#pol').multiselect('deselectAll', false);
            $('#pol').multiselect('updateButtonText');
            $("#pol").multiselect('rebuild');
        }, 2, false); 
      
        }*/
    
    });
    
    
  /*  $scope.$watch('operatingExp.thirdpartyvoyageId', function(newValue, oldValue) {
        if(newValue!=null && newValue!=''){
        	
        	$http.get('app/TransQuot/getPort').success(function(datas) {
        
        		$scope.polList = datas;
//pol list
        $timeout(function() { // You might need this timeout to be sure its run after DOM render.      
            $("#pol").multiselect({
                maxHeight: 200,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                  console.log(element);
                       $scope.operatingExp.podSeq ='';
                       $scope.operatingExp.polSeq ='';
                   var ct=""; 
                   if($scope.polList.length>0){
                       console.log($scope.operatingExp.lpol);
                       $scope.operatingExp.pol='';
                      angular.forEach($scope.operatingExp.lpol, function (item, key) {
                          console.log("pol")
                          console.log(item);
                          if(ct==""){
                              ct = "'"+item.id+"'";
                          }else{
                              ct +=",'"+ item.id+"'";
                          }       
                          $scope.operatingExp.pol = ct;
                          console.log(" pol selected")
                           console.log( $scope.operatingExp.pol)
                      });
                   }
                
                   else{
                       $scope.polList = [];
                       $scope.polList = 'Select';
                   }
                }
            });
            $("#pol").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
        }, 2, false); 
        
        });
        }
    });*/
    
    
    
        
});

