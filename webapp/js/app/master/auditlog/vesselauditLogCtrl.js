'use strict';
app.controller('auditLogCtrl', function($scope, $state, $timeout, $rootScope, $http, $location, logger, $log, ngDialog, utilsService, $injector, sharedProperties, toaster) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];

    $scope.auditLog = {
        createdOn : '',
        employeeId : ''
    };

    $scope.getAuditLogList = function() {
        $http.post('app/auditlog/list', $scope.auditLog).success(function(response) {
            $scope.rowCollection = response.auditLogBeanList;
        });
    };

    $scope.getEmployeeList = function() {
        $http.get('app/auditlog/employeelist').success(function(response) {
            $scope.employeeList = response.employeeList;
        });
    };

    $scope.getEmployeeList();

});

app.controller('userLogListCtrl', function($scope, $state, $timeout, $rootScope, $http, $location, logger, $log, ngDialog, utilsService, $injector, sharedProperties, toaster) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.formCodeList = [];
    $scope.employeeList = [];
    $scope.tableNameList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];
    
  
    $scope.isDisplay = true;

    
//    $scope.getUserLogList = function() {
//        console.log($scope.userLog)
//        $http.post('app/userlog/list', $scope.userLog).success(function(response) {
//            $scope.rowCollection = response.userLogList;
//        });
//    };

    $scope.userLog = {
            vesselCode : '',
            voyageId : ''
        };


        
        $scope.getVesselMasterList = function() {
            $http.get('app/commonUtility/getVesselList').success(function(response) {
                $scope.vesselList = response.vesselList ? response.vesselList : response;
            }).error(function() {
                logger.logError("Unable to fetch standard master vessel selection registries.");
            });
        };

        $scope.$watch('userLog.vesselCode', function(newVesselCode) {
            if (!newVesselCode || !newVesselCode.id) {
                $scope.voyageList = [];
                $scope.userLog.voyageId = '';
                
                return;
            }
            $scope.userLog.voyageId = '';
            $http.get('app/commonUtility/voyageList', {
                params : {
                    vesselCode : newVesselCode.id
                }
            }).success(function(response) {
                $scope.voyageList = response.voyageList
                    ? response.voyageList : response;
            }).error(function() {
                logger.logError("Failed to load voyage list.");
            });
        });

        $scope.getVesselMasterList();
   
//        $scope.getUserLogList = function() {
//            var requestData = {
//                vesselCode : $scope.userLog.vesselCode ? $scope.userLog.vesselCode : null,
//                voyageId : $scope.userLog.voyageId ? $scope.userLog.voyageId.id : null
//            };
//            // Validation
//            if  (!requestData.vesselCode || !requestData.voyageId)  {
//                logger.logError( "Please select both Vessel and Voyage." );
//                return;
//            }
//            // API Call
//            $http.post(
//                'app/userlog/vslVoyUserLogList',
//                requestData
//            ).success(function(response) {
//                if (response.success === true) {
//                    $scope.rowCollection = response.userLogList;
//                } else {
//                    logger.logError( "No logs recovered matching target vessel/voyage timeline." );
//                }
//            }).error(function() {
//                logger.logError( "Failed to load Data." );
//            });
//        };
        
        
        //  ---------------- new grid Changes ____________
        
        $scope.getUserLogList = function() {
            var requestData = {
                vesselCode : $scope.userLog.vesselCode ? $scope.userLog.vesselCode : null,
                voyageId : $scope.userLog.voyageId ? $scope.userLog.voyageId.id : null
            };
            
            // Form Input Validation
            if (!requestData.vesselCode || !requestData.voyageId) {
                logger.logError("Please select both Vessel and Voyage.");
                return;
            }
            
            // API Post Request
            $http.post('app/userlog/vslVoyUserLogList', requestData).success(function(response) {
                if (response.success === true && response.userLogList) {
                    
                    // 1. Sort flat raw entries into functional layout buckets
                    var categorizedData = $scope.processRawLogsIntoBuckets(response.userLogList);
                    
                    if (categorizedData.length > 0) {
                        // 2. Pass categorized rows to build the nested tree
                        $scope.buildHierarchicalLogGrid(categorizedData);
                    } else {
                        // Clear grid if array is empty
                        $("#userLogGrid").jqGrid('clearGridData');
                        logger.logError("No logs matched your target vessel/voyage parameters.");
                    }
                    
                } else {
                    logger.logError("No logs recovered matching target vessel/voyage timeline.");
                }
            }).error(function() {
                logger.logError("Failed to load Data.");
            });
        };

//        $scope.processRawLogsIntoBuckets = function(rawLogs) {
//            var moduleBuckets = {
//                'CRR': { categoryCode: 'CRR', categoryName: 'CRR Logs', entries: [] },
//                'QUOte': { categoryCode: 'QUOte', categoryName: 'Quotation Module', entries: [] },
//                'Booking': { categoryCode: 'Booking', categoryName: 'Booking List', entries: [] },
//                'Profoma': { categoryCode: 'Profoma', categoryName: 'Proforma Invoices', entries: [] },
//                'Agency Recipt': { categoryCode: 'Agency Recipt', categoryName: 'Agency Receipts', entries: [] },
//                'Loading': { categoryCode: 'Loading', categoryName: 'Loading Summaries', entries: [] },
//                'Slot': { categoryCode: 'Slot', categoryName: 'Slot Management', entries: [] },
//                'Invoice': { categoryCode: 'Invoice', categoryName: 'Final Invoices & Balances', entries: [] }
//            };
//
//            // Run string classification loops on data array
//            angular.forEach(rawLogs, function(log) {
//                var code = (log.formCode || log.formName || '').trim().toUpperCase();
//                
//                if (code.indexOf('CRR') !== -1) {
//                    moduleBuckets['CRR'].entries.push(log);
//                } else if (code.indexOf('QUOTE') !== -1 || code.indexOf('QUOTATION') !== -1) {
//                    moduleBuckets['QUOte'].entries.push(log);
//                } else if (code.indexOf('BOOKING') !== -1) {
//                    moduleBuckets['Booking'].entries.push(log);
//                } else if (code.indexOf('PROFORMA') !== -1 || code.indexOf('PROFOMA') !== -1) {
//                    moduleBuckets['Profoma'].entries.push(log);
//                } else if (code.indexOf('AGENCY') !== -1 || code.indexOf('RECIPT') !== -1) {
//                    moduleBuckets['Agency Recipt'].entries.push(log);
//                } else if (code.indexOf('LOADING') !== -1) {
//                    moduleBuckets['Loading'].entries.push(log);
//                } else if (code.indexOf('SLOT') !== -1) {
//                    moduleBuckets['Slot'].entries.push(log);
//                } else if (code.indexOf('INVOICE') !== -1 || code.indexOf('BALANCE') !== -1 || code.indexOf('COST') !== -1) {
//                    moduleBuckets['Invoice'].entries.push(log);
//                }
//            });
//
//            var finalGridRows = [];
//            angular.forEach(moduleBuckets, function(bucket) {
//                // FIX: Calculate totalCount dynamically and ignore empty data lists entirely
//                bucket.totalCount = bucket.entries.length;
//                
//                if (bucket.totalCount > 0) {
//                    // Push only populated headers to the final presentation array
//                    finalGridRows.push({
//                        categoryCode: bucket.categoryCode,
//                        categoryName: bucket.categoryName,
//                        totalCount: bucket.totalCount,
//                        entries: bucket.entries
//                    });
//                }
//            });
//
//            return finalGridRows;
//        };
        
        $scope.processRawLogsIntoBuckets = function(rawLogs) {

            // FIXED DISPLAY ORDER
            var categoryConfig = [
                { code: 'CRR', name: 'Customer Rate Request' },
                { code: 'Quote', name: 'Quotation' },
                { code: 'Booking', name: 'Booking Request Details' },
                { code: 'Proforma', name: 'Proforma Invoices' },
                { code: 'Agency Receipt', name: 'Agency Receipts' },
                { code: 'Loading', name: 'Loading Summary Details' },
                { code: 'Slot', name: 'Slot Message Details' },
                { code: 'Invoice', name: 'Invoices' },
                { code: 'Others', name: 'Other Logs' }
            ];

            var moduleBuckets = {};

            // Initialize buckets in fixed order
            angular.forEach(categoryConfig, function(category) {

                moduleBuckets[category.code] = {
                    categoryCode: category.code,
                    categoryName: category.name,
                    entries: []
                };
            });

            // Push logs into buckets
            angular.forEach(rawLogs, function(log) {

                var moduleType = log.moduleType || 'Others';

                if (!moduleBuckets[moduleType]) {

                    moduleType = 'Others';
                }

                moduleBuckets[moduleType].entries.push(log);
            });

            var finalGridRows = [];

            // Maintain exact order always
            angular.forEach(categoryConfig, function(category) {

                var bucket = moduleBuckets[category.code];

                bucket.totalCount = bucket.entries.length;

                // Optional:
                // show only non-empty categories
                if (bucket.totalCount > 0) {

                    finalGridRows.push({
                        categoryCode: bucket.categoryCode,
                        categoryName: bucket.categoryName,
                        totalCount: bucket.totalCount,
                        entries: bucket.entries
                    });
                }
            });

            return finalGridRows;
        };

        // Generates the hierarchical tree display layout
        $scope.buildHierarchicalLogGrid = function(gridData) {
            $("#userLogGrid").jqGrid('GridUnload');

            // TIER 1: Module Categories
            $("#userLogGrid").jqGrid({
                data: gridData,
                datatype: "local",
                autowidth: true,
                height: '100%',
                rowNum: 20,
                pager: "#userLogPager", 
                viewrecords: true,
                colNames: ['Module Code', 'Booking Flow Category Name', 'Total Consolidated Entries'],
                colModel: [
                    { name: 'categoryCode', index: 'categoryCode', width: 150, align: "center", key: true, classes: 'level_class1' },
                    { name: 'categoryName', index: 'categoryName', width: 450, align: "center", classes: 'level_class1' },
                    { name: 'totalCount', index: 'totalCount', width: 150, align: "center", formatter: 'integer', classes: 'level_class1' }
                ],
                subGrid: true,
                subGridOptions: {
                    "plusicon": 'ui-icon-plus',
                    "minusicon": 'ui-icon-minus',
                    "openicon": 'ui-icon-carat-1-s'
                },
                
                // TIER 2: Executed when user clicks '+' icon on a row
                subGridRowExpanded: function(subgrid_id, row_id) {
                    var subgrid_table_id = subgrid_id + "_t";
                    var pager_id = "p_" + subgrid_table_id;
                    
                    var parentRowData = jQuery('#userLogGrid').jqGrid('getRowData', row_id);
                    
                    var chosenCategory = gridData.find(function(item) {
                        return item.categoryCode === parentRowData.categoryCode;
                    });
                    
                    var childEntries = chosenCategory ? chosenCategory.entries : [];
                    
                    $("#" + subgrid_id).html("<table id='" + subgrid_table_id + "' class='scroll'></table><div id='" + pager_id + "' class='scroll'></div>");
                    
                    $("#" + subgrid_table_id).jqGrid({
                        datatype: "local",
                        data: childEntries,
                        colNames: ['User ID', 'Action', 'Reference Identifier', 'Log Description Details', 'Timestamp', 'IP Address'],
                        colModel: [
                            { name: 'employeeId', index: 'employeeId', width: 110, align: "left", classes: 'level_class2' },
                            { name: 'actionType', index: 'actionType', width: 90, align: "center", classes: 'level_class2' },
                            { name: 'primaryDataId', index: 'primaryDataId', width: 130, align: "left", classes: 'level_class2' },
                            { name: 'logDescription', index: 'logDescription', width: 380, align: "left", classes: 'level_class2' },
                            { name: 'logdate', index: 'logdate', width: 150, align: "center", classes: 'level_class2' },
                            { name: 'ipAddres', index: 'ipAddres', width: 120, align: "left", classes: 'level_class2' }
                        ],
                        autowidth: true,
                        height: '100%',
                        rowNum: 1000,
                        pager: pager_id,
                        gridview: true
                    }).jqGrid('setGridParam', { data: childEntries }).trigger("reloadGrid");
                }
            }).jqGrid('setGridParam', { data: gridData }).trigger("reloadGrid");
        };
    
    // excel export
    $scope.excelReport=function(){


       // $scope.userLog.dateFrom= $('#dateFrom').val();
       // $scope.userLog.dateTo = $('#dateTo').val();
              
        var dateFrom = $scope.userLog.dateFrom;
        var dateTo = $scope.userLog.dateTo;
        var employeeId = $scope.userLog.employeeId;
        var formCode = $scope.userLog.formCode;
        var actionType = $scope.userLog.actionType;
        if(dateFrom != null && dateFrom != undefined && dateFrom != "" 
            && dateTo != null && dateTo != undefined && dateTo != "" 
                || employeeId != null && employeeId != undefined && employeeId != ""){
            
        
            /*if(dateFrom==null || dateFrom==undefined || dateFrom=="" 
                && dateTo==null || dateTo==undefined || dateTo=="" ){*/
                
                //if(employeeId != undefined && employeeId != ""){
            debugger
                    $http.post('app/userlog/generateExcel',$scope.userLog).success(function(response) {
                        debugger
                        if(response.success==true){
                            logger.logSuccess("Exported Successfully!!"); 
                         }
                        $('#exportXlReport').append('<a id="tbExcelReportExport" stype="display:none" href="filePath/UserLogReport.xlsx" download="UserLogReport.xlsx"></a>');
                        $("#tbExcelReportExport").bind('click', function() {
                        });
                        $('#tbExcelReportExport').simulateClick('click');
                        

                 }).error(function(result) {
                     logger.logError("Error Please Try Again");
                 });
                }/*else{
                    //logger.logError("Please select Customer");   
                //}*/
            //}
    /*else{
                if(dateFrom != undefined && dateFrom != ''){
                    if(dateTo != undefined && dateTo != ''){
                
                $http.post('app/userLog/generateExcel',$scope.userLog).success(function(response) {
                    if(response.success==true){
                        logger.logSuccess("Exported Successfully!!"); 
                     }
                    
                    $('#exportXlReport').append('<a id="tbExcelReportExport" stype="display:none" href="filePath/UserLogReport.xlsx" download="UserLogReport.xlsx"></a>');
                    $("#tbExcelReportExport").bind('click', function() {
                    });
                    $('#tbExcelReportExport').simulateClick('click');

             }).error(function(result) {
                 logger.logError("Error Please Try Again");
             });
                    }else{
                        logger.logError("Please select To Date"); 
                    }
                }else{
                    logger.logError("Please select From Date"); 
                }
            }
                
            }else{
                logger.logError("Please select Date Range or Employee Id");*/   
           // }
    

        
        
             $.fn.simulateClick = function() {   return this.each(function() {
                     if ('createEvent' in document) {
                         var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                         evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                          this.dispatchEvent(evt);
                      } else {
                         this.click(); // IE
                     }
                 });
             }

        

}
   
//    $scope.getEmployeeList = function() {
//        $http.get('app/userlog/employeelist').success(function(response) {
//            $scope.employeeList = response.employeeList;
//            $scope.formCodeList = response.formCodeList;
//           /* $scope.tableNameList = response.tableNameList;*/
//            $scope.actionList=[{
//                actionType :'ADD',
//                id:'ADD', 
//                text:'ADD'
//            },{
//                actionType :'UPDATE',
//                id:'UPDATE', 
//                text:'UPDATE'
//            },{
//                actionType :'DELETE',
//                id:'DELETE', 
//                text:'DELETE'
//            }]
//        });
//    };

  //  $scope.getEmployeeList();

});


//User IP Log

app.controller('userIpLogListCtrl', function($scope, $state, $timeout, $rootScope, $http, $location, logger, $log, ngDialog, utilsService, $injector, sharedProperties, toaster) {

  $scope.rowCollection = [];
  $scope.displayedCollection = [];
  $scope.employeeList = [];
  $scope.tableNameList = [];

  $scope.isDisplay = true;

  $scope.userIPLog = {
      dateFrom : '',
      dateTo : '',
      employeeId : '',
      actionType:''
  };

  $scope.getUserIPLogList = function() {
      $http.post('app/userlog/userlist', $scope.userIPLog).success(function(response) {
          $scope.rowCollection = response.userIPLogList;
      });
  };

  $scope.getEmployeeList = function() {
      console.log("response")
      $http.get('app/userlog/employeelist').success(function(response) {
          $scope.employeeList = response.employeeList;
          $scope.tableNameList = response.tableNameList;
          $scope.actionList=[{
              actionType :'Login',
              id:'Login', 
              text:'Login'
          },{
              actionType :'Logout',
              id:'Logout', 
              text:'Logout'
          }]
      });
  };

  $scope.getEmployeeList();

});



app.controller('sesLogListCtrl', function($scope, $state, $timeout, $rootScope, $http, $location, logger, $log, ngDialog, utilsService, $injector, sharedProperties, toaster) {


    $scope.rowCollection = [];
    $scope.displayedCollection = [];

    $scope.sesLog = {
        createdOn : '',
        employeeId : ''
    };

    $scope.getSesLogList = function() {
        $http.post('app/auditlog/session/list', $scope.sesLog).success(function(response) {
            $scope.rowCollection = response.sesLogBeanList;
        });
    };

    $scope.getEmployeeList = function() {
        $http.get('app/auditlog/employeelist').success(function(response) {
            $scope.employeeList = response.employeeList;
        });
    };

    $scope.getEmployeeList();

});
