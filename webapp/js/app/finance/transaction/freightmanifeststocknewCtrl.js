
app.controller('freightmanifeststocknewCtrl', function($scope, $window, $rootScope, $location, $http, $filter,
        logger, $log, ngDialog, $modal, utilsService,$state , $timeout) {
    
    $scope.companyList = [];  
    $scope.serviceList = [];
    $scope.excelList = [];
    $scope.displayedCollection = [];
    $scope.messageHeaderList = [];
    
    $scope.freightmanifeststock={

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

    
   $http.post('app/freightmanifeststack/list').success(function(datas) {
          console.log(datas);
          $scope.rowCollection = datas;
          $scope.details = false;
          }).error(function(datas) {
      });
                  
    
    
    /*
    $scope.onSearch = function() {

     $http.post('app/freightmanifeststack/searchlist',$scope.freightmanifeststock).success(function(datas) {
            console.log(datas);
            $scope.rowCollection = datas;
            $scope.details = false;
            }).error(function(datas) {
        });
                    }
     */

    
    
    //Search
    $scope.onSearch = function(){
          
         if($scope.freightmanifeststock.lineCode != undefined  && $scope.freightmanifeststock.lineCode != '' ){ 
          
           $http.post('app/freightmanifeststack/searchlist', $scope.freightmanifeststock).success(function(response) {
          console.log(response.searchList.length);

               if(response.searchList.length==0){
                   logger.logError("No Records Found")
                   $scope.rowCollection=[];
               
               }
               else
                   {
                   $scope.rowCollection=response.searchList;
                   
                   }
           }); 
            }else{
	logger.logError("Please Select Line!..")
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
    
    $scope.exportExcelstack = function(){

if($scope.freightmanifeststock.lineCode != undefined  && $scope.freightmanifeststock.lineCode != '' ){

        $http.post('app/freightmanifeststack/ExportExcel', $scope.freightmanifeststock).success(function(response) {
            if(response){
                debugger;
                $("#StackExport").bind('click', function() {
                });
                $('#StackExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            }else{
                logger.logError("Failed to export");
            }
            
        }).error(function(response) {
            logger.logError("Error Please Try Again");
        });
        }else{
	logger.logError("Please Select Line!..")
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

