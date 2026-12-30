'use strict';
app.controller('auditReportCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, 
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
            objGroupCodes:[]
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
                objGroupCodes:[]
        };
        
     };

    
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.subGroupList = [];
    $scope.companyList = [];
    $scope.vesselList = [];

    $scope.voyageList = [];
    $scope.serviceList = [];

    $scope.getDropDownList = function() {
        
        $http.get('app/generalLedger/getCompanyList').success(function(data) {
            console.log("data")
            console.log(data)
            $scope.companyList = data;
            
            var defaultCompany = data.find(function(c) { return c.baseCompany === 1; });
            if (defaultCompany) {
                $scope.generalLedger.companyCode = defaultCompany.id;
            } else if (data.length > 0) {
                $scope.generalLedger.companyCode = data[0].id;
            }
 
        }).error(function(data) {
        });
        
        
    };
    
    $scope.getDropDownList();
    
   
    
     
      
    
 // Audit Report
    $scope.auditReportExcel = function(){
        debugger;
        $scope.generalLedger.fromDate = $('#fromDate').val();
        $scope.generalLedger.toDate = $('#toDate').val();
        if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
            $http.post('app/generalLedger/auditReportExcel', $scope.generalLedger).success(function(data) {
                if(data){
                    debugger;
                    $("#auditReport").bind('click', function() {
                    });
                    $('#auditReport').simulateClick('click');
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
    
    
     
});


