'use strict';

app.controller('vendorAgentMappingController', function($scope, $rootScope, $http, $location, logger, utilsService,$state,sharedProperties,$window,ngDialog) {

    $scope.rowCollection=[];
 	
 	$scope.hideAddIcon = false;
    
  
    
    $scope.add=function(){
        $state.go('app.finance.controlscreen.vendoragentmappingadd');
    }
    
    
    $scope.getvendoragentmappinglist = function() {
        
        $http.get('app/vendorAgentMapping/list').success(function(data) {
          console.log("list data")
            console.log(data)
          $scope.rowCollection= data;
                console.log($scope.rowCollection);
                
           }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

   $scope.getvendoragentmappinglist();
   
    
     $scope.deleteRow = function(index, empId, vendorCode) {
	   let url = "app/vendorAgentMapping/delete?empId=" + empId + "&vendorCode=" + vendorCode;
	   $http.post(url).success(function(data) {
		   if(data.success) {
			   $scope.rowCollection.splice(index, 1);
			   logger.logSuccess("Vendor Agent Mapping deleted successfully");
		   } else {
			   logger.logError("Error while deleting vendor agent mapping");
		   }
	   }).error(function(result){
		   logger.logError("Error while deleting vendor agent mapping");
	   });
   }
  
  
     
  
  

   
   
   
   
});