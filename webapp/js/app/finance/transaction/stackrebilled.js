

app.controller('stackrebilledListCtrl', function($controller,sharedProperties,$injector,$scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,validationService,toaster,$stateParams) {
    $scope.dummy = '';
    $scope.dummy1 = '';
    $scope.dummy2 = ''
        $scope.list = {
            stack_usage_id :'',
           
            remarks :''
    }
        $('#gl_fromDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        
        $('#gl_toDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
    $scope.stack={
            pending:'',
            loading_id :'',
            voyage_no:'',
            filename:'',
            voyage:'',
            rotationNo:'',
            mlo:'',
            fromdate:'',
            service:'',
            todate:'',
            disRotation:'',
            loadRotation:'',
            loadVoyage:'',
            creditnote_date:'',
          fromDate:'',
          toDate:'',
            invoice_no:'',
            pending:'',
            //dummy2:'',
          //  createdDate:'',
       scontainerno:''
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
    
    
    $scope.getList = function() {
	
	if($scope.stack.fromdate == undefined || $scope.stack.fromdate == ''){
	logger.logError("Please Select From Date");
} else if($scope.stack.todate == undefined || $scope.stack.todate == ''){
	logger.logError("Please Select To Date");
}else{
        $http.post('app/stackrebil/list' , $scope.stack).success(function(response) {
                $scope.rowCollection = response;
           
        })
        }
    };
    //$scope.getList();
  
    $scope.pendingList = function() {
      
    
      $scope.rowCollection =[];
      $http.post('app/stackrebil/pendinglist', $scope.stack).success(function(response) {
          $scope.rowCollection = response;
     
    })
   
};

   /* $scope.ExcelExport=function(translo){
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
    //  $scope.translo.fromdate = $('#fromdate').val();
     //   $scope.translo.todate = $('#todate').val();
       
        $scope.filename="StackRebilling"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
        
        $scope.stack.filename="StackRebilling"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
        $scope.obj={
                headerList:$scope.messageHeaderList,
                bTransReportBean:$scope.translo,
                lTransReportBean:[]
        }
        
        $http.post('app/stackrebil/excelExport', $scope.stack).success(function(data) {
            

            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
        
    }*/
    
    $scope.exportExcel = function(){
if($scope.stack.fromdate == undefined || $scope.stack.fromdate == ''){
	logger.logError("Please Select From Date");
} else if($scope.stack.todate == undefined || $scope.stack.todate == ''){
	logger.logError("Please Select To Date");
}else{
        $http.post('app/stackrebil/excelExport', $scope.stack).success(function(response) {
            if(response){
                debugger;
                $("#containerExport").bind('click', function() {
                });
                $('#containerExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            }else{
                logger.logError("Failed to export");
            }
            
        }).error(function(response) {
            logger.logError("Error Please Try Again");
        });
        }

}

    $scope.saveRemarks = function(reportObj) {
        $scope.fulllist = reportObj;
        debugger;
        ngDialog.open({
            template : 'views/finance/transaction/stackrebilled/stackrebilledRemarksPop',
            scope : $scope,
            controller : $controller('remarksPopCtrl', {
                $scope : $scope,
                data : $scope.fulllist,
                $http : $http,
                ngDialog : ngDialog,
                logger : logger,
                $injector : $injector,
                sharedProperties : sharedProperties,
                toaster : toaster,
                $rootScope : $rootScope
            }),
            closeByEscape : false,
})  
  
    }
 


});

app.controller('remarksPopCtrl', function($scope, $timeout, $stateParams,
        $filter, $rootScope, $http, $location, logger, $state, ngDialog) {
    $scope.itemsByPage = 150;

     $scope.saveRemarkvalue = function(reportObj) {
         debugger;
//         $scope.fulllist = reportObj;
         $scope.list.stack_usage_id = reportObj.stack_usage_id;
         //$scope.list.payerName = reportObj.payerName;
         $scope.list.remarks = reportObj.remarks;
 
         if( $scope.list.remarks !='')
                 {
     
             $http.post('app/stackrebil/saveremarks', $scope.list).success(function(data)
             {
                
            if(data.success)
                {
                logger.logSuccess("save successfully!");
                ngDialog.close();
                }
            else
                {
                logger.logError("Error occur Please try Again");
                }
             });
             
             }
//         else
//         {
//             logger.logError("Please create Remarks");
//             }
   }
/*
$scope.saveremarks = function(reportObj) {
    $scope.fulllist = reportObj;
    $scope.fulllist.payerCode = reportObj.payerCode;
  $scope.fulllist.payerName = reportObj.payerName;
  $scope.fulllist.remarks = reportObj.remarks;

  if( $scope.fulllist.remarks !='')
          {
      ngDialog.openConfirm({template : 'chequeview' ,  preCloseCallback : 'preCloseCallbackOnScope',
          scope : $scope}).then(function() {
        
      });
      $http.post('app/chqDepsit/saveremarks', $scope.chequeDepoObjs).success(function(data)
      {
          if(data.success)
          {
          logger.logSuccess("save successfully!");
          }
      else
          {
          logger.logError("Error occur Please try Again");
          }
       });   
      }
       
          }*/


});

