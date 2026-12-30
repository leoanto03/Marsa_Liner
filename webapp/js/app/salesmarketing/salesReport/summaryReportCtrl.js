'use strict';
app.controller('summaryReportCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter,utilsService) {
   $scope.summaryObj = {
            fromDate:'',
            toDate:'',
            type:'VSL',
            formCode:'',
            accountNo:'',
                today:'',
                grandtotal:0
    };
   var today = new Date();
   var dd = today.getDate();
   var mm = today.getMonth() + 1; // January is 0!
   var yyyy = today.getFullYear();
   if (dd < 10) {
       dd = '0' + dd;
   }
   if (mm < 10) {
       mm = '0' + mm;
   }
   var today = dd + '-' + mm + '-' + yyyy;

   $scope.summaryObj.today = today;
    $scope.displayedCollection = [];
    $scope.rowCollection = [];
    $scope.income = [];
    $scope.expense = [];
    $scope.companyList = [];
    $scope.sumOfCredit=0;
    $scope.sumOfDebit=0;
    $scope.sumOfTotal=0;
    var formCode = $('#form_code_id').val();
   $scope.summaryObj.formCode = formCode;
    $scope.getDropDownList = function() {
        debugger;
        $http.post('app/misreport/summaryReport/getDropDownList',$scope.summaryObj).success(function(data) {
            $scope.vesselList = data.vesselList;
            $scope.voyageList = data.voyageList;
            $scope.serviceList=data.serviceList;
            $scope.companyList=data.companyList;
            $scope.accoundHeadList=data.accountHeadList;
        }).error(function(data) {
        });
    };
    
    $scope.getDropDownList();
    
    $scope.search=function(){
            $scope.viewSummary();
    }
    $scope.$watch('summaryObj.type',function(newVal,oldVal){
       $scope.summaryObj.vesselCode='';
       $scope.summaryObj.voyageId='';
       $scope.summaryObj.serviceCode='';
        $("#opExpensesGrid").jqGrid('clearGridData'); 
    })
    
    $scope.viewSummary = function(){
        debugger;
        var isValid=true;
        if($scope.summaryObj.type =='VSL' && utilsService.isUndefinedOrNull($scope.summaryObj.vesselCode)){
          logger.logError('Please select vessel');  isValid=false;
        }else if($scope.summaryObj.type =='SER' && utilsService.isUndefinedOrNull($scope.summaryObj.serviceCode)){
          logger.logError('Please select service'); isValid=false;  
        }else if($scope.summaryObj.type =='VOY' && utilsService.isUndefinedOrNull($scope.summaryObj.voyageId)){
          logger.logError('Please select voyage');   isValid=false;
        }
        
        if(isValid){
            $http.post('app/misreport/summaryReport/getMainReport',$scope.summaryObj).success(function(data) {
                console.log(" final data");
                console.log(data)
                $scope.expense=data.mainReportExpenses;
                   $scope.income=data.mainReportIncome;
                   $scope.EsumOfCredit=data.esumOfCredit;
                    $scope.EsumOfDebit=data.esumOfDebit;
                    $scope.EsumOfTotal=data.esumOfTotal;
                    $scope.IsumOfCredit=data.isumOfCredit;
                    $scope.IsumOfDebit=data.isumOfDebit;
                    $scope.IsumOfTotal=data.isumOfTotal;
                    $scope.summaryObj.grandtotal = $scope.IsumOfTotal - $scope.EsumOfTotal;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
      
    };
    
    $scope.exportExcel = function(){
        var isValid=true;
        if($scope.summaryObj.type =='VSL' && utilsService.isUndefinedOrNull($scope.summaryObj.vesselCode)){
          logger.logError('Please select vessel');  isValid=false;
        }else if($scope.summaryObj.type =='SER' && utilsService.isUndefinedOrNull($scope.summaryObj.serviceCode)){
          logger.logError('Please select service'); isValid=false;  
        }else if($scope.summaryObj.type =='VOY' && utilsService.isUndefinedOrNull($scope.summaryObj.voyageId)){
          logger.logError('Please select voyage');   isValid=false;
        }
        if(isValid){
            $http.post('app/misreport/summaryReport/exportExcel',$scope.summaryObj).success(function(data) {
                if(data.success){
                    debugger;
                    $("#TBExport").bind('click', function() {
                    });
                    $('#TBExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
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

