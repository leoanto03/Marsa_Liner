'use strict';
app.controller('attributesListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state) {
    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.getAttributesList = function() {
        var url = 'app/attributes/list';
        $http.get(url).success(function(data) {
            console.log(data);
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lAttributeList);
            }else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    };
    $scope.getAttributesList();
    
    $scope.add = function() {
        $state.go('app.finance.controlscreen.attributesadd');
    };
   
   
   /* $scope.edit=function(jvAccountNo){
        $location.path("/transaction/jvaccounts/jvaccounting/edit/"+jvAccountNo);
    }*/
    
  /* $scope.deleteJVAccount = function(JvAccountCode) {
       ngDialog.close();
       ngDialog.open({
           template : 'JVAccountDeleteModal',
           scope :$scope,
           controller: $controller('jvaccountingctrlDelete', {
               $scope: $scope,
               sJvAccountCode: JvAccountCode
           })
       });
      
  };*/
  
});

app.controller('attributesAddCtrl', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, utilsService,$stateParams,$timeout) {
    $scope.isEdit =false;
    $scope.attribute={
            attributeId:'',
            attributeName:'',
            attributeValue:''
    }
    
    $scope.cancel =function(){
        $location.path("/controlscreen/attributes/attributesList");
    };
    
    $scope.save =function(){
        debugger;
        
        if($scope.isEdit==false){
            $http.post('app/attributes/save',  $scope.attribute).success(function(data) {
                debugger;
                if (data == true) {
                    logger.logSuccess("Created successfully!");
                    $location.path("/controlscreen/attributes/attributesList");
                }else{
                    logger.logError("Unable to Save");
                    $location.path("/controlscreen/attributes/attributesList");
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        }else{
            $http.post('app/attributes/update', objJvAccount).success(function(data) {
                if (data == true) {
                    logger.logSuccess("Updated successfully!");
                    $location.path("/controlscreen/attributes/attributesList");
                }else{
                    logger.logError("Unable to Update");
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        }
    }
});
