'use strict';
app.controller('cashandBankMasterCtrl', function($scope, $rootScope, $http, $location, logger, utilsService,$state,sharedProperties,$window,ngDialog) {
	
	 $scope.rowCollection = [];
	 $scope.displayedCollection = [];
	 $scope.emptyObject={};
	  $scope.itemsByPage = 150;
	    
	    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];
	    $scope.itemsByPage = 150;
	 
	 $scope.add = function() {
	     $state.go('app.master.financeControl.cashandBankAdd');
	 };
	
	  $scope.getCashandBankList = function() {
          
          $http.get('app/cashAndBank/list').success(function(data) {
              if (data.success == true && !utilsService.isUndefinedOrNull(data.listcashAndBankBean)) {
                  $scope.rowCollection = $scope.rowCollection.concat(data.listcashAndBankBean);
                  sharedProperties.setObject($scope.emptyObject);
             } else {
                  logger.logError("Error Please Try Again");
              }
          }).error(function(data) {
              logger.logError("Error Please Try Again");
          });
      };

	 $scope.getCashandBankList();
	 
	
	/**
	  * Delete RowngDialog
	  */
	 $scope.deleteRow = function(bankId) {
	     ngDialog.openConfirm().then(function() {
	         var url = 'app/cashAndBank/delete?bankCode=' + bankId;
	         $http.get(url).success(function(result){
	             if (result ==  true) {
	                 logger.logSuccess("Data Deleted successfully");
	                 $state.reload();
	            } else {
	                 logger.logError("You Can't Delete this Record, Related Data Exist");
	             }
	         }).error(function(result) {
	             logger.logError("Error Please Try Again");
	         });
	     });
	 };
	     
	     
	     
	     
     
	 
	  // Redirecting Page For Edit  Functionality
     
     $scope.editRow = function(cashandBankData) {            
          sharedProperties.setObject(cashandBankData);
          $state.go('app.master.financeControl.cashandBankAdd');
     }
     
     
     
    
     
	 
})

