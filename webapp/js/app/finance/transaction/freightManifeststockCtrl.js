
app.controller('freightManifeststockCtrl', function($scope, $window, $rootScope, $location, $http, $filter,
        logger, $log, ngDialog, $modal, utilsService,$state , $timeout) {
    
    $scope.companyList = [];  
    $scope.serviceList = [];
    $scope.excelList = [];
    $scope.displayedCollection = [];
    $scope.messageHeaderList = [];
    
    $scope.stackdischarge={

            lineCode :'',
            rotationNo:'',
             grp_invoice_dt:'',
             balance:'',
             balance_usd:'',
             voyage:'',
             pol:'',
             pod:'',
             sailingDt:'',
             aging:'',
             mloname:'',
             servicename:'',
             country:'',
             mloCity:'',
             customerShortName:''
               
    }  


   $http.post('app/stackdischarge/list').success(function(datas) {
          console.log(datas);
          $scope.rowCollection = datas;
          $scope.details = false;
          }).error(function(datas) {
      });
                  
    
    
    
    $scope.onSearch = function() {
 
 if($scope.stackdischarge.lineCode != undefined && $scope.stackdischarge.lineCode != ''){
	 
     $http.post('app/stackdischarge/searchlist',$scope.stackdischarge).success(function(datas) {
            console.log(datas);
            $scope.rowCollection = datas;
            $scope.details = false;
            }).error(function(datas) {
        });
           }else{
	logger.logError("Please Select Line !..");
}        
 }
    

    

    
 
    
    
    $http.get('app/agencyTariff/service').success(function(datas) {
        $scope.lineList = datas.lineList;
        console.log("lineList")
        console.log($scope.lineList)
    }).error(function(data) {
    });
    

    
    $scope.reset = function()
    {
        $scope.ARregister.sectorId= '';
        $scope.ARregister.company= '';
        $scope.ARregister.fromDate= '';
        $scope.ARregister.toDate = '';


    }
    
    $scope.exportExcel = function(){
	
	if($scope.stackdischarge.lineCode != undefined && $scope.stackdischarge.lineCode != ''){

        $http.post('app/stackdischarge/ExportExcel', $scope.stackdischarge).success(function(response) {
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
          }else{
	logger.logError("Please Select Line !..");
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


//STACK ECPORT

$scope.exportExcelStack = function(){

    $http.post('app/stackdischarge/exportExcelstack', $scope.stackdischarge).success(function(response) {
        if(response){
            debugger;
            $("#stackExport").bind('click', function() {
            });
            $('#stackExport').simulateClick('click');
            logger.logSuccess("Exported successfully!");
        }else{
            logger.logError("Failed to export");
        }
        
    }).error(function(response) {
        logger.logError("Error Please Try Again");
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

            
   
});

