'use strict';
app.controller('balanceSheetController', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter,$timeout) {
    $scope.currencyCode = "";   
    $scope.balanceSheet={
           toDate:'',
           company:'',
           groupid:'',
           groupname :'',
           companyCode:'',
           groupHeadCode:'',
           currency:'USD',
           balcheck:false,
           balexpcheck:false
        }
    
        $('#bs_toDate').datetimepicker({
           format : 'DD/MM/YYYY',
           pickTime: false
       });
        debugger;
        $scope.toggleBlock = function(blockId) {
            $('#'+blockId).slideToggle(10);
    }
 /*       $http.get('app/balanceSheet/getCompanyList').success(function(datas) {
            $scope.companyList = datas;
            }).error(function(datas) {
        });*/
        
        var companyCode = $("#companyCode").val();
        if(companyCode=='C0029' || companyCode=='C0033'){
            $scope.currencyCode = "- (MYR)";
        }else{
            $scope.currencyCode = "";
        }
        
       
        
        $scope.getTranslationList = function() {
            $scope.dataLoopCount = 0;
            $scope.from = 0;
            $scope.to = 100;
            $scope.companyGroupList = [];

            var url = 'app/companygroup/companyGroubTableList';
            $http.get(url).success(function(data) {
                
                if (data.success == true) {
                    $scope.companyGroupList = $scope.companyGroupList.concat(data.lCompanyGroupBean);
                    $timeout(function () {
                        if ($scope.companyGroupList.length > 0) {
                            $scope.balanceSheet.groupid = String($scope.companyGroupList[0].id);
                        }
                    }, 0);
                }
            });
             
            $("#txtCompanyCode").multiselect({
                maxHeight: 200,   
                includeSelectAllOption: true,
                disableIfEmpty: true,
                enableCaseInsensitiveFiltering: true,
                onDropdownHide: function (event) {
                    
                }
              });
            
            console.log($('#form_code_id').val());
            $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
                debugger;           
                $scope.companyList = datas;    
                var defaultCompany = datas.find(function(c) { return c.baseCompany === 1; });
                $scope.companyCodes = defaultCompany ? [defaultCompany.id] : (datas.length ? [datas[0].id] : []);
                $timeout(function() {
                    $("#txtCompanyCode option").each(function() {
                        $(this).prop('selected', $scope.companyCodes.indexOf($(this).val().replace('string:', '')) !== -1);
                    });
                    $("#txtCompanyCode").multiselect('rebuild');
                }, 1000, false);
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                }).error(function(datas) {
            });
        };

        $scope.getTranslationList();
        
        $scope.balanceSheet.groupid = $scope.companyGroupList.groupid;
        $scope.balanceSheet.groupname = $scope.companyGroupList.groupname;
        
        if($scope.balanceSheet.groupid != '' && $scope.balanceSheet.groupid != undefined){
            
            $("#txtCompanyCode").multiselect({
                maxHeight: 200,   
                includeSelectAllOption: true,
                disableIfEmpty: true,
                enableCaseInsensitiveFiltering: true,
                onDropdownHide: function (event) {
                    
                }
              });
            
            console.log($('#form_code_id').val());
            $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
                debugger;           
                $scope.companyList = datas;    
                $timeout(function() {
                    $('#txtCompanyCode').multiselect('deselectAll', false);
                    $('#txtCompanyCode').multiselect('updateButtonText');
                    $("#txtCompanyCode").multiselect('rebuild');
                
                }, 2, false);
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                }).error(function(datas) {
            }); 
        }
         
         $scope.$watch('balanceSheet.groupid', function(newValue, oldValue) {
             if (newValue != '' && newValue != undefined) {/*
                console.log(newValue);
              var url = 'app/companygroup/editDetList?groupId='+newValue;
              $http.get(url).success(function(data) {
                  $scope.companyCodes =[];

                  $scope.companyList = data.lCompanyGroupBean;
            
                  
                      var arr=[];
                      angular.forEach($scope.companyList, function(bean, idx) {                           

                          
                          $scope.companyCodes.push($scope.companyList[idx].id);
                      });

                  
                  
                  $("#txtCompanyCode").multiselect({
                      maxHeight: 200,   
                      includeSelectAllOption: true,
                      disableIfEmpty: true,
                      enableCaseInsensitiveFiltering: true,
                      selectAll : true,
                      onDropdownHide: function (event) {
                             
                      }
                    });
             //     var companyList = [];
                  $timeout(function() {
                      
                      $('#txtCompanyCode').multiselect('deselectAll', true);
                      $('#txtCompanyCode').multiselect('updateButtonText');
                      $("#txtCompanyCode").multiselect('rebuild');
                  
                  },500, false);
                  $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                
                 
             }).error(function(data) {
                 
            });
                
             */} 
             
   else{
              //   $scope.getTranslationList();
             
             
             console.log($('#form_code_id').val());
             $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
                 debugger;           
                 $scope.companyList = datas;    
                 var defaultCompany = datas.find(function(c) { return c.baseCompany === 1; });
                 $scope.companyCodes = defaultCompany ? [defaultCompany.id] : (datas.length ? [datas[0].id] : []);
                 $timeout(function() {
                     $("#txtCompanyCode option").each(function() {
                         $(this).prop('selected', $scope.companyCodes.indexOf($(this).val().replace('string:', '')) !== -1);
                     });
                     $("#txtCompanyCode").multiselect('rebuild');
                 }, 1000, false);
                 $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                 }).error(function(datas) {
             }); 
        
             
             $("#txtCompanyCode").multiselect({
                 maxHeight: 200,   
                 includeSelectAllOption: true,
                 disableIfEmpty: true,
                 enableCaseInsensitiveFiltering: true,
                 selectAll : true,
                 onDropdownHide: function (event) {
                        
                 }
               });
             
             
             $timeout(function() {
                 
                 $('#txtCompanyCode').multiselect('deselectAll', true);
                 $('#txtCompanyCode').multiselect('updateButtonText');
                 $("#txtCompanyCode").multiselect('rebuild');
             
             }, 2, false);
             $("#multiselect-button").addClass("width_100 input-sm line-height-5");
           
             }
            
         });
         
         $scope.AccountClick=function(id,balanceSheet) 
         {
             
        	 var today = new Date();
        	 var startOfYear = new Date(today.getFullYear(), 0, 1); // 1 Jan YYYY

        	 function formatDate(date) {
        	     let dd = String(date.getDate()).padStart(2, '0');
        	     let mm = String(date.getMonth() + 1).padStart(2, '0'); // Months start at 0
        	     let yyyy = date.getFullYear();
        	     return dd + "/" + mm + "/" + yyyy;
        	 }

        	 $scope.fromDate = formatDate(startOfYear);
             $rootScope.id=id;
             $rootScope.pl=balanceSheet;
             $scope.screen = "balanceSheet"
             console.log($rootScope);

             var id1=id;
             var acccode = (id.split(' ')[0]);
             if($scope.balanceSheet.groupCode!=null&&$scope.balanceSheet.groupCode!=""&&$scope.balanceSheet.groupCode==undefined){
                 $scope.groupCode=$scope.balanceSheet.groupCode;
             }
             $scope.companyId = $scope.companyCodes[0];
             
             $scope.fromDate = formatDate(startOfYear);
             
             if($scope.balanceSheet.toDate!=null&&$scope.balanceSheet.toDate!=""&&$scope.balanceSheet.toDate!=undefined)
                 {
                 $scope.toDate = $scope.balanceSheet.toDate ;
                 }
              
             $scope.subGroupCode=acccode;
             $scope.groupCode=acccode;
            
           /*  $location.path("/reports/finance/generalLedgeraccountgroup");
             window.open(url);*/
            var url='/MARSALINER/#/reports/finance/generalLedgeraccountgroup?companyId='+$scope.companyId+'&subGroupCode='+$scope.subGroupCode+'&fromDate='+$scope.fromDate+'&toDate='+$scope.toDate+'&screen='+$scope.screen;
             window.open(url);
   
         
         }
        
        $scope.generateBalanceSheetReport = function(){
        	$scope.balanceSheet.toDate = $('#toDate').val();
            $http.post('app/balanceSheet/generateBalanceSheetReport',$scope.balanceSheet).success(function(datas) {
                debugger;
                $scope.populateBalanceSheetGrid(datas);
                }).error(function(datas) {
            });
        }
        
        $scope.generateBalanceSheetReportNew = function(){
        	$scope.balanceSheet.balcheck=true;
            //$scope.balanceSheet.fromDate = $('#fromDate').val();
            $scope.balanceSheet.toDate = $('#toDate').val();
             debugger;
            if($scope.companyCodes.length>0){
                $scope.balanceSheet.company=$scope.companyCodes.join(",");
            }
            console.log($scope.balanceSheet.company);
            
           // $scope.balanceSheet.fromDate = $('#fromDate').val();
           var date =$scope.balanceSheet.toDate;
           var gid =$scope.balanceSheet.groupid;
           var currency =$scope.balanceSheet.currency;

           var bsReportUrl = (currency == 'AED') ? 'app/balanceSheet/generateBalanceSheetReportNewAed' : 'app/balanceSheet/generateBalanceSheetReportNew';
            $http.post(bsReportUrl,$scope.balanceSheet).success(function(datas) {
                $scope.balanceSheet=datas;
                console.log("Result:::"+datas);
             $scope.balanceSheet.toDate=date;
                $scope.balanceSheet.groupid=gid;
                $scope.balanceSheet.currency=currency;
                }).error(function(datas) {
            });
        }
        
        $scope.exportBSExcel = function(){
        	$scope.balanceSheet.balexpcheck=true;
            $scope.balanceSheet.toDate = $('#toDate').val();
            if($scope.companyCodes.length>0){
                $scope.balanceSheet.company=$scope.companyCodes.join(",");
            }
            console.log($scope.balanceSheet.company);
            
            $http.post('app/balanceSheet/exportBSExcel',$scope.balanceSheet).success(function(data) {
                if(data){
                    debugger;
                    $("#BSExport").bind('click', function() {
                    });
                    $('#BSExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                    $scope.balanceSheet.balexpcheck=false;
                }else{
                    logger.logSuccess("Failed to export");
                    $scope.balanceSheet.balexpcheck=false;
                }
                }).error(function(datas) {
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
        
        $scope.populateBalanceSheetGrid=function(data){
                debugger;
               $("#masterBalanceGrid").jqGrid({
                   data: data,
                   datatype: "local",
                   autowidth:true,
                   autoheight:true,
                   rowList: [5, 10, 20],
                   gridview: true,
                   multiselect: true,
                   multiboxonly: false,
                   colNames:['Group Code','Group Name','Balance'],
                   colModel:[
                       {name:'groupHeadCode',index:'groupHeadCode', width:100, align: "left",sorttype:'text',searchoptions:{sopt:['cn']},resizable: false},//Added for avoid resizing the grid.
                       {name:'groupHeadName',index:'groupHeadName', width:400, align: "left",searchoptions:{sopt:['cn']},resizable: false,sorttype:'text'},
                       {name:'balance',index:'balance', width:250, align: "right",searchoptions:{sopt:['cn']},resizable: false,sorttype:'number'}
                   ],
                   loadOnce : true,
                   pager: '#masterBalancePage',
                   height: '100%',
                   rowNum: 10,
                   subGrid: true,
                   subGridOptions: {
                       "plusicon" : 'ui-icon-plus',
                       "minusicon" : 'ui-icon-minus'
                   },
                    subGridRowExpanded: function(subgrid_id, row_id) {
                           var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                           pager_id = "p_"+subgrid_table_id;
                           var rowData = jQuery('#masterBalanceGrid').jqGrid ('getRowData', row_id);
                           $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                           var mainCode;
                           debugger;
                           if(rowData.groupHeadCode == 'A')
                               mainCode ='100%'
                           else
                               mainCode ='200%'
                         $scope.balanceSheet.groupHeadCode=mainCode;
                          
                         var subdata=[];
                         $http.post('app/balanceSheet/generateBalanceSheetReportDtl',$scope.balanceSheet).success(function(datas) {
                             debugger;
                             subdata =datas;
                             
                             console.log("data:::::::::::SUB GRID:::data:::::");
                             console.log(subdata);
                                $("#"+subgrid_table_id).jqGrid({
                                    datatype: "local",
                                    data: subdata,
                                    colNames:['Account Code','Account Name','Balance'],
                                    colModel:[
                                        {name:'groupHeadCode',index:'groupHeadCode', width:100, align: "left",sorttype:'text',searchoptions:{sopt:['cn']},resizable: false},//Added for avoid resizing the grid.
                                        {name:'groupHeadName',index:'groupHeadName', width:400, align: "left",searchoptions:{sopt:['cn']},resizable: false,sorttype:'text'},
                                        {name:'balance',index:'balance', width:250, align: "right",searchoptions:{sopt:['cn']},resizable: false,sorttype:'number'}
                                    ],
                                    rowNum:20,
                                    autowidth:true,
                                    autoheight:true,
                                    pager: pager_id,
                                    sortname: 'num',
                                    sortorder: "asc", height: '100%',
                                    subGrid: true,
                                    subGridOptions: {
                                        "plusicon" : 'ui-icon-plus',
                                        "minusicon" : 'ui-icon-minus'
                                    },
                                     subGridRowExpanded: function(subgridah_id, rowah_id) {
                                            debugger;
                                            var subgridah_table_id, pagerah_id; subgridah_table_id = subgridah_id+"_t";
                                            pager_id = "p_"+subgridah_table_id;
                                            var rowData = jQuery('#'+subgrid_table_id).jqGrid ('getRowData', row_id);
                                            $("#"+subgridah_id).html("<table id='"+subgridah_table_id+"' class='scroll'></table><div id='"+pagerah_id+"' class='scroll'></div>");
                                         
                                            $scope.balanceSheet.groupHeadCode=rowData.groupHeadCode;
                                           
                                          var ahdata=[];
                                          $http.post('app/balanceSheet/generateBalanceSheetReportAHDtl',$scope.balanceSheet).success(function(datas) {
                                              debugger;
                                              ahdata =datas;
                                              
                                              console.log("data:::::::::::SUB GRID AH :::data:::::");
                                              console.log(ahdata);
                                                 $("#"+subgridah_table_id).jqGrid({
                                                     datatype: "local",
                                                     data: ahdata,
                                                     colNames:['Account Code','Account Name','Balance'],
                                                     colModel:[
                                                         {name:'groupHeadCode',index:'groupHeadCode', width:100, align: "left",sorttype:'text',searchoptions:{sopt:['cn']},resizable: false},//Added for avoid resizing the grid.
                                                         {name:'groupHeadName',index:'groupHeadName', width:400, align: "left",searchoptions:{sopt:['cn']},resizable: false,sorttype:'text'},
                                                         {name:'balance',index:'balance', width:250, align: "right",searchoptions:{sopt:['cn']},resizable: false,sorttype:'number'}
                                                     ],
                                                     rowNum:20,
                                                     autowidth:true,
                                                     autoheight:true,
                                                     pager: pager_id,
                                                     sortname: 'num',
                                                     sortorder: "asc", height: '100%'}).jqGrid('setGridParam', { data: ahdata }).trigger("reloadGrid");
                                                  $("#"+subgridah_table_id).jqGrid('navGrid',"#"+pagerah_id,{edit:false,search:false,refresh:false,add:false,del:false});
                                                 
                                          }).error(function(datas) {
                                          });
                                         
                                         }
                                       
                                
                                
                                
                                    }).jqGrid('setGridParam', { data: subdata }).trigger("reloadGrid");
                                 $("#"+subgrid_table_id).jqGrid('navGrid',"#"+pager_id,{edit:false,search:false,refresh:false,add:false,del:false});
                                
                         }).error(function(datas) {
                         });
                        
                        }
                   });
               $("#masterBalanceGrid").jqGrid('navGrid','#masterBalancePage',{edit:false,add:false,del:false,search:false,refresh:true});
             
           }
        
            
 });
