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
    
   /* $('#validdateFrom').datetimepicker({
        //format : 'DD/MM/YYYY',
        pickTime : false
    })
      
    $('#validdateFrom1').datetimepicker({
        //format : 'DD/MM/YYYY',
        pickTime : false
    })
    $('#validdateTo').datetimepicker({
        //format : 'DD/MM/YYYY',
        pickTime : false
    })
    
    $('#validdateTo1').datetimepicker({
        //format : 'DD/MM/YYYY',
        pickTime : false
    })*/

    $scope.isDisplay = true;

    $scope.userLog = {
        dateFrom : '',
        dateTo : '',
        employeeId : '',
        formCode : '',
        actionType:''
    };

   

    
    $scope.getUserLogList = function() {
        console.log($scope.userLog)
        $http.post('app/userlog/list', $scope.userLog).success(function(response) {
            $scope.rowCollection = response.userLogList;
        });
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
    
    $scope.getEmployeeList = function() {
        $http.get('app/userlog/employeelist').success(function(response) {
            $scope.employeeList = response.employeeList;
            $scope.formCodeList = response.formCodeList;
           /* $scope.tableNameList = response.tableNameList;*/
            $scope.actionList=[{
                actionType :'ADD',
                id:'ADD', 
                text:'ADD'
            },{
                actionType :'UPDATE',
                id:'UPDATE', 
                text:'UPDATE'
            },{
                actionType :'DELETE',
                id:'DELETE', 
                text:'DELETE'
            }]
        });
    };

    $scope.getEmployeeList();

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
