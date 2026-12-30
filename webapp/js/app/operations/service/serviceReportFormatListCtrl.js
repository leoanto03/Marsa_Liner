'use strict';
app.controller('serviceReportFormatlistCtrl', function($scope, $rootScope, ngDialog, $http, $location, logger, utilsService, $state, sharedProperties, $window) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;
   

    $scope.emptyObject = {};

    $scope.add = function() {
        $state.go('app.master.general.projectdeclaration-add');
    };
    
    $scope.addNewone = function(serviceCode,serviceName) {
        $state.go('app.master.general.projectdeclaration-addCode',{serviceCode:serviceCode,serviceName:serviceName});
    };
    
    
    $scope.editRow = function(serviceNo) {
        $state.go('app.master.general.projectdeclaration-edit',{serviceNo:serviceNo});

    };

    $scope.view = function(serviceNo) {
        $state.go('app.master.general.projectdeclaration-view',{serviceNo:serviceNo});

    };


    $scope.getList = function() {
        var url = 'app/portrotation/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            console.log(data);
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lServiceBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lServiceBean);
                
                if ($scope.rowCollection.length > 0) {
                    $scope.rowCollection[0].matchPreviousRow=false;
                    for (var i = 0; i < $scope.rowCollection.length; i++) {
                      var field = $scope.rowCollection[i].serviceCode;
                      var rows = 1;
                     
                      for (var j = i + 1; j < $scope.rowCollection.length; j++) {
                        if ($scope.rowCollection[j].serviceCode === field) { //
                          rows++;
                          $scope.rowCollection[j].matchPreviousRow=true;
                          
                        } else {
                          $scope.rowCollection[j].matchPreviousRow=false;
                          
                          break;
                        }
                      }
                      $scope.rowCollection[i].rows = rows;
                      
                    }
                  }
                
                $scope.uniqueNames = [];
                for(var i = 0; i< $scope.rowCollection.length; i++){    
                    if($scope.uniqueNames.indexOf($scope.rowCollection[i].serviceCode) === -1){
                        $scope.uniqueNames.push($scope.rowCollection[i].serviceCode);        
                    }        
                }
                var bgcolor="";
                for(var j = 0; j< $scope.rowCollection.length; j++){ 
                   
                    for(var k=0; k < $scope.uniqueNames.length; k++){
                        if($scope.rowCollection[j].serviceCode == $scope.uniqueNames[k] && $scope.rowCollection[j].matchPreviousRow==false){
                           if(k % 2 == 0){
                               $scope.rowCollection[j].color = 'black';
                           }else{
                               $scope.rowCollection[j].color = 'white';
                           }
                           
                        }
                    }
                   
                }
                
                
                
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
   
    // remove to the real data holder
    $scope.deleteRow = function(serviceNo, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/portrotation/delete';
            $http({
                method : 'post',
                url : myURL,
                data : serviceNo,
            }).success(function(data) {
                console.log();
                if (data == true) {                    
                    logger.logSuccess("deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in Delete!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    
        
    

});
