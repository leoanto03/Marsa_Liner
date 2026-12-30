'use strict';
app.controller('CompanyDetailsCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$window) {     
   
    $scope.index=[];
    $scope.checked = [];
    var index="";
    $scope.itemsByPage =150 ;
    
    //Add
    $scope.add = function(){
        $state.go('app.master.general.companydetails-add');
    }; 
    
    //Populate Grid
    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        var url = 'app/companydetails/list?limit=' + $scope.from + '&offset=' + $scope.to;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lCompanyDetailsBean);
            }
        });
    };

    $scope.getTranslationList();
        
    //Edit
    $scope.editedRow = function(companycode) { 
       // sharedProperties.setObject(Data);
         $location.url('/general/companydetails/edit?companycode='+companycode);
   }
       
    // Delete
    $scope.deleteRow = function(companycode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/companydetails/delete';
            $http({
                url : myURL,
                data : companycode,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                console.log("delete data**************************************************8888");
                console.log(data);
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Deleted Successfully");
                } else {
                    logger.logSuccess("You Can't Delete this Record, Related Data Exist");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Company Detail!");
            });
        });
    };
    
     $scope.syncVoyage = function(companycode, index) {
		var url = 'app/gfsIntegration/companyMasterSync?companycode=' + companycode;
		$http.get(url).success(function(result) {
			if (result.success == true) {
				logger.logSuccess(result.message);
			} else {
				logger.logError(result.message);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	};
      
});

