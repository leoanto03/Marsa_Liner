'use strict';
app.controller('crewsallocationctrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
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
        $http.get('app/danaoscrew/allocationList').success(function(data){
            if (data.success == true) {
                
                //forloop...time to ms
                for(var i =0;i<data.lCrewsAllocationBean.length;i++){
                    var dateSplitted = data.lCrewsAllocationBean[i].dateCrew.split("-").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lCrewsAllocationBean[i].dateCrew3=ms;
}
                $scope.rowCollection=data.lCrewsAllocationBean;  
            }
        }).error(function (data){
            logger.logError("Error Please Try Again");
        });
    }
    $scope.getCrewsAllocation();
    
});
app.controller('crewsallocationviewctrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    var path = $location.path();
    var splitPath = path.split("/");
    var vesselCode= splitPath[3]; 
    var dateCrew= splitPath[7]; 
    var period= splitPath[4];
    var yearCrew= splitPath[5];
    var vessel=splitPath[6];
    $scope.rowCrewCollection={
            vesselCode:'',
            dateCrew:'',
            period:'',
            yearCrew:'',
            vessel:''
    }
    $scope.rowCrewCollection.vesselCode= vesselCode; 
    $scope.rowCrewCollection.dateCrew= dateCrew;
    $scope.rowCrewCollection.period= period;
    $scope.rowCrewCollection.yearCrew= yearCrew;
    $scope.rowCrewCollection.vessel= vessel; 
    console.log($scope.rowCrewCollection);
    $http.post('app/danaoscrew/listview',$scope.rowCrewCollection).success(function(result) {
        $scope.rowCrewCollection=result;
        $scope.rowCollection=result.lCrewAllocationDetailBean;
        console.log($scope.rowCollection);
    });
    $scope.cancel = function() {
        $location.path("/Danaos/crewAllocation");
    };
    
});
