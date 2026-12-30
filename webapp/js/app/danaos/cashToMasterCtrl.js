'use strict';
app.controller('cashToMasterCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties) {
    
    
    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.cashToMaster={
            vesselCode:'',
            vesselName:'',
            department:'',
            period:'',
            year:'',
            item:'',
            journalRefNo:'',
            currency:'',    
            remarks:'',
            port:'',
            asOfDate:'',
            localAmount:0,
            usdAmount:0,
            exchangeRate:0,
            counter:0,
    }
    $scope.hideUploadIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    
    $scope.getlist=function(){
        var url = 'app/cashtomaster/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            console.log("Cash to Master");
            console.log(data);
            if (data.success == true && !utilsService.isUndefinedOrNull(data.cashToMasterList)) {
                
                
                //forloop...time to ms
                for(var i =0;i<data.cashToMasterList.length;i++){
                    var dateSplitted = data.cashToMasterList[i].asOfDate.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.cashToMasterList[i].asOfDate1=ms;
}
                
                
                
                 $scope.rowCollection = $scope.rowCollection.concat(data.cashToMasterList);
             }
        })
    }
   $scope.getlist();
   ///cashtomaster/view/:vesselCode/:period/:year/:counter/:item/:port/:operation
    $scope.view = function(ctm) {
       $location.path("/cashtomaster/view/"+ctm.vesselCode+"/"+ctm.period+"/"+ctm.year+"/"+ctm.counter+"/"+ctm.item+"/"+ctm.port+"/view");
   };

   $scope.approve = function(ctm) {
      $location.path("/cashtomaster/view/"+ctm.vesselCode+"/"+ctm.period+"/"+ctm.year+"/"+ctm.counter+"/"+ctm.item+"/"+ctm.port+"/approve");
  };
   
   $scope.printJournalVoucherDiv = function(journalNo){
       var url = 'app/journalVoucher/print?journalNo=' + journalNo;
       var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
       wnd.print();   
    }
   
})


app.controller('cashToMasterViewCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties,$stateParams) {
    var path = $location.path();
    
    var splitPath = path.split("/");
    var selectedpath= splitPath[splitPath.length - 1];  

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    
    $scope.cashToMaster={
            vesselCode:'',
            vesselName:'',
            department:'',
            period:'',
            year:'',
            item:'',
            journalRefNo:'',
            currency:'',    
            remarks:'',
            port:'',
            asOfDate:'',
            localAmount:0,
            usdAmount:0,
            exchangeRate:0,
            counter:0,
            jvNo:''
    }
    
    var lpoNo=$stateParams.lpoNo;
    $scope.cashToMaster.vesselCode=$stateParams.vesselCode;
    $scope.cashToMaster.period=$stateParams.period;
    $scope.cashToMaster.year=$stateParams.year;
    $scope.cashToMaster.item=$stateParams.item;
    $scope.cashToMaster.counter=$stateParams.counter;
    $scope.cashToMaster.port=$stateParams.port;
    $scope.operation=$stateParams.operation;
    
    $('#asOfDatediv').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $scope.cancel = function() {
        $location.path("/danaosToSimaMigration/list");
    };
 
    $scope.viewApprove = function(lpoNo) {
        $http.post('app/cashtomaster/view',$scope.cashToMaster).success(function(result) {
            console.log("cash to master approve");
            console.log(result)
         
        })
    };
            $http.post('app/cashtomaster/view',$scope.cashToMaster).success(function(result) {
                console.log("cash to master view");
                console.log(result);
                $scope.cashToMaster=result;
               
            })
            $scope.approveCashToMaster = function(){
                debugger;
                var asOfDate=$('#asOfDate').val();    
                
                if(asOfDate==null || asOfDate==''){
                    logger.logError("Please select date");
                }else{
                    $scope.cashToMaster.asOfDate=asOfDate;
                }
                console.log($scope.cashToMaster);
                $http.post('app/cashtomaster/approve', $scope.cashToMaster).success(function(result) {
                    console.log(result);
                   if (result.success) {
                        logger.logSuccess("Cash To Master approved successfully!");
                        $location.path("/cashtomaster/list");             
                    }else{
                        logger.logError(result.message);
                       
                    }
                }).error(function(result) {
                    console.log("data" + result);
                });           
            }
            
    $scope.cancel = function() {
        $location.path("/cashtomaster/list");
    };

   
})


