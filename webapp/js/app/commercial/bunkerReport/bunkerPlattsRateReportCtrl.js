'use strict';
 
app.controller('bunkerPlattsRateReportCtrl', function($scope, $rootScope, $http, 
$location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties) {
    
    $scope.itemsByPage = 150;
    $scope.messageHeaderList = [];
    $scope.checked = [];
    $scope.rowCollection = [];
    $scope.messageHeaderList1 = [];
    
    
    $scope.bunkerreportData = {
             finYear:'' ,     	 port:''
   };
 
   
   $scope.finYearList = [ {"id" : "2016","text" : "2016"},{"id" : "2017","text" : "2017"},{"id" : "2018","text" : "2018"},{"id" : "2019","text" : "2019"},
                          {"id" : "2020","text" : "2020"},{"id" : "2021","text" : "2021"},{"id" : "2022","text" : "2022"},{"id" : "2023","text" : "2023"}, 
                          {"id" : "2024","text" : "2024"} ];
   
   $scope.getDropdownValues = function(){
	    $http.get('app/commonUtility/getPortList').success(function(datas) {
	        $scope.portList = datas;
	        }).error(function(datas) {
	    });
	}
	$scope.getDropdownValues();
	
     
    
    $scope.viewReport = function(){
     
        debugger;
        
        if( $scope.bunkerreportData.finYear =='' || $scope.bunkerreportData.finYear==null || $scope.bunkerreportData.port =='' || $scope.bunkerreportData.port==null){
            logger.logError("Please Select All Search criteria...!");
        }else{
            
            $http.post('app/bunkerReport/getBunkerPlattsRateValues?year=' + $scope.bunkerreportData.finYear + '&port=' + $scope.bunkerreportData.port).success(function(data) {
            if (data.success == true ) {
                $scope.rowCollection  = data.bunkerList;
                console.log( $scope.rowCollection );
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }
    }
    
});


