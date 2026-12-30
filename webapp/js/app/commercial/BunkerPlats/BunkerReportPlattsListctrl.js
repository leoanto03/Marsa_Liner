

app.controller('BunkerReportListctrl', function($controller,sharedProperties,$injector,$scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,validationService,toaster,$stateParams) {
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
 

    $scope.databank = {
            fromDate:'',
            toDate:'',
            port:'',
            type:'',
            
       
    };
   
    $scope.getDropdownvalue = function() {
        $http.get('app/distance/getPort').success(function(datas) {
            console.log(datas.portList);
            $scope.polList = datas.portList;
            $scope.podList = datas.portList;
        });

    }
    
    $scope.typeList=[
        {
            id:'FO (380cst)Low Sulphur',
            text:'VLSFO'
        },{
            id:'FO (380cst)High Sulphur',
            text:'HSFO'
        },
        {
            id:'MGO Low Sulphur',
            text:'LSMGO'
        }]
    
    $scope.getDropdownvalue();

    
    


     $scope.getList = function() {
                     $http.post($stateParams.tenantid+'/app/bunkerplatsreport/list',$scope.databank).success(function(response) {
                             $scope.rowCollection = response;
                        
                     })
 };
               $scope.getList();
               
               $scope.reset = function(containerReport) {
                   $scope.container = {
                            containerNo:'',
                            containerType:'',
                            port:'',
                            fromDate:'',
                            toDate:''
                       
                    };
                    
                    $scope.getList();

                }
         
    
    //Excel Export  
     $scope.exportExcel = function(){
if($scope.databank.type=="FO (380cst)High Sulphur"){
                $http.post($stateParams.tenantid+'/app/bunkerplatsreport/ExportExcelhigh', $scope.databank).success(function(response) {
                    if(response){
                        debugger;
                        $("#containerExport").bind('click', function() {
                        });
                        $('#containerExport').simulateClick('click');
                        logger.logSuccess("Exported successfully!");
                    }else{
                        logger.logError("Failed to export");
                    }
                    
                 })
}else if($scope.databank.type=="FO (380cst)Low Sulphur"){
    $http.post($stateParams.tenantid+'/app/bunkerplatsreport/ExportExcellow', $scope.databank).success(function(response) {
        if(response){
            debugger;
            $("#containerExport").bind('click', function() {
            });
            $('#containerExport').simulateClick('click');
            logger.logSuccess("Exported successfully!");
        }else{
            logger.logError("Failed to export");
        }
        
     })
} else if($scope.databank.type=="MGO Low Sulphur"){
    $http.post($stateParams.tenantid+'/app/bunkerplatsreport/ExportExcelmgo', $scope.databank).success(function(response) {
        if(response){
            debugger;
            $("#containerExport").bind('click', function() {
            });
            $('#containerExport').simulateClick('click');
            logger.logSuccess("Exported successfully!");
        }else{
            logger.logError("Failed to export");
        }
        
     })
} else if($scope.databank.type==""){
    $http.post($stateParams.tenantid+'/app/bunkerplatsreport/ExportExcel', $scope.databank).success(function(response) {
        if(response){
            debugger;
            $("#containerExport").bind('click', function() {
            });
            $('#containerExport').simulateClick('click');
            logger.logSuccess("Exported successfully!");
        }else{
            logger.logError("Failed to export");
        }
        
     })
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

