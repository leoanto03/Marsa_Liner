'use strict';
app.controller('containerphcratesCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$window) {

    $scope.itemsByPage = 150;
    
    //Add
    $scope.add = function(){
        $state.go('app.master.phc.rates-add');
    };
   
    //Populate Grid
    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        var url = 'app/containerphcrates/list?limit=' + $scope.from + '&offset=' + $scope.to;
        $http.get(url).success(function(data) {           
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lcontainerphcratesBean);
            }
        });
    };

    $scope.getTranslationList();
      
    //Edit
    $scope.editedRow = function(phc_rate_id) { 
         $location.url('/phc/containerphcrates/edit?phc_rate_id='+phc_rate_id);
   }
    
 // Delete
    $scope.deleteRow = function(phcrateid, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/containerphcrates/delete';
            $http({
                url : myURL,
                data : phcrateid,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                   /* var tableData = $scope.rowCollection;
                    var keys = Object.keys('RFP0247');*/
                    logger.logSuccess("Container PHC Rate Deleted Successfully");
                    $scope.getTranslationList();
                    $state.go('app.master.phc.rates'); 
                } else {
                    logger.logSuccess("Error in Delete Vessel Master!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Vessel Master!");
            });
        });
    }; 
    
    
    
 /*   $scope.CheckboxSelect=function(phc_rate_id)
    {
        alert("phc_rate_id"+phc_rate_id);
        var comArr = eval( $scope.rowCollection );
        alert("comArr"+comArr);
        for( var i = 0; i < comArr.length; i++ ) {
            alert("comArr[i].phc_rate_id"+comArr[i].phc_rate_id);
            alert("phc_rate_id"+phc_rate_id);
            if( comArr[i].phc_rate_id === phc_rate_id ) {
            
                index = i;
                alert("index"+index);
    }
        }
    }*/
   
});

