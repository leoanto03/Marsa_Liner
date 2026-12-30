'use strict';
app.controller('ProjectDeclarationCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $state,$window) {
    
  
    //Populate Grid
    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        var url = 'app/projectdeclaration/list?limit=' + $scope.from + '&offset=' + $scope.to;
        $http.get(url).success(function(data) {
            console.log("data**************************************");
            console.log(data);
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lProjectDeclarationBean);
            }
        });
    };
    
    $scope.getTranslationList();
    
    
    
    //Add
    $scope.add = function(){
        $state.go('app.master.general.projectdeclaration-add');
    };
       
    
    
 // Delete
    $scope.deleteRow = function(projectcode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/projectdeclaration/delete';
            $http({
                url : myURL,
                data : projectcode,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Project Declaration Deleted Successfully");
                } else {
                    logger.logSuccess("You Can't Delete this Record, Related Data Exist!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Project Declaration!");
            });
        });
    };
    
    
    //Edit
    $scope.editedRow = function(projectcode) { 
        $location.url('/general/projectdeclaration/edit?projectcode='+projectcode);
   }
 
});