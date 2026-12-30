'use strict';
app.controller('CustCCListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$window) {     
   
    $scope.index=[];
    $scope.checked = [];
    var index="";
    $scope.itemsByPage =150 ;
    
    //Add
    $scope.add = function(){
        $state.go('app.master.general.customercodecreation-add');
    }; 
    
    //Populate Grid
    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        var url = 'app/customerCC/list?limit=' + $scope.from + '&offset=' + $scope.to;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lCustomerDet);
            }
        });
    };

    $scope.getTranslationList();
        
    //Edit
    $scope.editRow = function(customerCode) { 
       // sharedProperties.setObject(Data);
         $location.url('/general/CustomerPayerCodeCreate/edit?customerCode='+customerCode);
   }
       
    // Delete
    $scope.deleteRow = function(customerCode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/customerCC/delete';
            $http({
                url : myURL,
                data : customerCode,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                console.log("delete data**************************************************8888");
                console.log(data);
                if (data.success) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Deleted Successfully");
                } else {
                    logger.logError("You Can't Delete this Record, Related Data Exist");
                }
            }).error(function(data) {
                logger.logError("Error in Delete Customer Detail!");
            });
        });
    };
      
});

