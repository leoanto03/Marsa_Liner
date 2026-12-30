'use strict';
app.controller('crewsallotmentctrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    
    $scope.getCrewsAllocation=function(){
        $http.get('app/danaoscrew/allotmentList').success(function(data){
            if (data.success == true) {
                
             
              //forloop...time to ms
                for(var i =0;i<data.lCrewsAllocationBean.length;i++){
                    var dateSplitted = data.lCrewsAllocationBean[i].dateCrew.split("-").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lCrewsAllocationBean[i].dateCrew2=ms;
}
                $scope.rowCollection=data.lCrewsAllocationBean;  
            }
        }).error(function (data){
            logger.logError("Error Please Try Again");
        });
    }
    $scope.getCrewsAllocation();
    $scope.viewApprove = function(crewAllotment) {
        console.log("test");
        console.log(crewAllotment);
        $location.path("/Danaos/crewAllotmentView/"+crewAllotment.vesselCode+"/"+crewAllotment.period+"/"+crewAllotment.yearCrew+"/"+crewAllotment.vessel+"/"+crewAllotment.dateCrew+"/approve/"+crewAllotment.dateCrew);
    }
 
    $scope.printJournalVoucherDiv = function(journalNo){
        var url = 'app/journalVoucher/print?journalNo=' + journalNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
});
app.controller('crewAllotmentViewctrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    var path = $location.path();
    var splitPath = path.split("/");
    var vesselCode= splitPath[3]; 
    var dateCrew= splitPath[7]; 
    var period= splitPath[4];
    var yearCrew= splitPath[5];
    var vessel=splitPath[6];
    var oper=splitPath[8];
    var approvedDt=splitPath[9];
    $scope.rowCrewCollection={
            vesselCode:'',
            dateCrew:'',
            period:'',
            yearCrew:'',
            vessel:'',
            operation:'',
            crewAllocDate:''
    }
    $scope.rowCrewCollection.vesselCode= vesselCode;
    $scope.rowCrewCollection.dateCrew=dateCrew.replace(/-/g, "/") ;
    if(approvedDt==null|| approvedDt==''){
        $scope.rowCrewCollection.crewAllocDate=$scope.rowCrewCollection.dateCrew;
    }else{
        $scope.rowCrewCollection.crewAllocDate=approvedDt.replace(/-/g, "/");
    }
 
    $scope.rowCrewCollection.period= period;
    $scope.rowCrewCollection.yearCrew= yearCrew;
    $scope.rowCrewCollection.vessel= vessel; 
    $scope.operation=oper;
    $('#dp_crew_date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    console.log($scope.rowCrewCollection);
    $http.post('app/danaoscrew/listview',$scope.rowCrewCollection).success(function(result) {
        $scope.rowCrewCollection=result;
        $scope.rowCollection=result.lCrewAllocationDetailBean;
      
        console.log($scope.rowCollection);
    });
    
    $scope.viewApprove = function(crewObj) {
      
        $http.post('app/danaoscrew/listview',$scope.rowCrewCollection).success(function(result) {
            $scope.rowCrewCollection=result;
            $scope.rowCollection=result.lCrewAllocationDetailBean;
            console.log($scope.rowCollection);
        });
    }
    
    $scope.approve = function() {
        
        var approveDate=$('#crewAllocDate').val();    
        
        if(approveDate==null || approveDate==''){
            logger.logError("Please select date");
        }else{
            $scope.rowCrewCollection.crewAllocDate=approveDate;
        }
        $http.post('app/danaoscrew/crewAllotmentApprove',$scope.rowCrewCollection).success(function(result) {
            if (result.success) {              
                logger.logSuccess("Crew allotment approved successfully.");
                $location.path("/Danaos/crewallotment");
            } else {
              
                logger.logError(result.message);
               
            }
            
        });
    }
    $scope.cancel = function() {
        $location.path("/Danaos/crewallotment");
    };
});
