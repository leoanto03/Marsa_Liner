
app.controller('pendingapprovalCtrl', function($scope, $window, $rootScope, $location, $http, $filter,
        logger, $log, ngDialog, $modal, utilsService,$state , $timeout) {
    
    $scope.companyList = [];  
    $scope.serviceList = [];
    $scope.excelList = [];
    $scope.displayedCollection = [];
    $scope.messageHeaderList = [];
    
    $scope.stackdischarge={
             dischargerotation :'',
            loadrotation :'',
            linecode :'',
            vesselid : '',
            vessel : '',
            loadVoyage : '',
            dischargeVoyage : '',
            stackid :'',
            stackinvoice :'',
            tues20 :'',
           tues40 :'',
          bcamount :'',
          tcamount :'',
               
    }  

/*
   $http.post('app/pendingapproval/list').success(function(datas) {
          console.log(datas);
          $scope.rowCollection = datas;
          $scope.details = false;
          }).error(function(datas) {
      });
             */     
    

    $scope.getList = function() {
                    $http.post('app/pendingapproval/list',$scope.stackdischarge).success(function(response) {
                            $scope.rowCollection = response;
                     
                    })
};
              $scope.getList();
              
              
         //vessel list     
        $http.get('app/commonUtility/getVesselList').success(function(datas) {
              $scope.vesselList = datas;
              }).error(function(datas) {
           });      
           
        //voyage list
        $scope.$watch('stackdischarge.vessel', function(newValue, oldValue) {
            $scope.stackdischarge.voyageCode = '';
            if ($scope.stackdischarge.vessel != '') {
                //$scope.stackdischarge.vessel = $scope.vesselObj.text;
                $http.get('app/commonUtility/voyageList?vesselCode='+ $scope.stackdischarge.vessel).success(function(data) {
                    $scope.voyageList = data;
                });
            } else {
                $scope.stackdischarge.vessel = '';
            }
        })    
    
    $scope.exportExcel = function(){
	
	if($scope.stackdischarge.lineCode != undefined && $scope.stackdischarge.lineCode != ''){

        $http.post('app/pendingapproval/ExportExcel', $scope.stackdischarge).success(function(response) {
            if(response){
                debugger;
                $("#pendingExport").bind('click', function() {
                });
                $('#pendingExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            }else{
                logger.logError("Failed to export");
            }
            
        }).error(function(response) {
            logger.logError("Error Please Try Again");
        });
        }else{
	logger.logError("Please Select LineCode");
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

    
    
    $scope.onSearchpia = function() {
	
	if($scope.stackdischarge.lineCode != undefined && $scope.stackdischarge.lineCode != ''){
 
     $http.post('app/pendingapproval/searchlist',$scope.stackdischarge).success(function(datas) {
            console.log(datas);
            $scope.rowCollection = datas.searchList;
            $scope.details = false;
            }).error(function(datas) {
        });
        
         }else{
	logger.logError("Please Select LineCode");
}

    }
    

    
    
    
    $http.get('app/agencyTariff/service').success(function(datas) {
        $scope.lineList = datas.lineList;
        console.log("lineList")
        console.log($scope.lineList)
    }).error(function(data) {
    });
    

   
    
    $scope.reset = function() {
        $scope.stackdischarge={
               dischargerotation :'',
               loadrotation :'',
               linecode :'',
               stackid :'',
               stackinvoice :'',
               tues20 :'',
               tues40 :'',
               bcamount :'',
               tcamount :'',
    
       }  
        $scope.rowCollection =[];

    };

         
   
});

