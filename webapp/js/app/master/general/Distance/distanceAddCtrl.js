'use strict';
app.controller('distanceAddCtrl', function($scope, $rootScope, $injector, $http, $location, logger, utilsService, $state, sharedProperties, $window,toaster,validationService) {

   
    $scope.viewDisable=true;
    $scope.cancel = function() {
        $location.path("/general/distance");
    };

   $scope.legList = [  {
        id : 'WB',
        text : 'West Bound (WB)'
    }, {
        id : 'EB',
        text : 'East Bound (EB)'
    }, {
        id : 'NB',
        text : 'North Bound (NB)'
    }, {
        id : 'SB',
        text : 'South Bound(SB)'
    }, ];

  $scope.reset = function() {
    $scope.distanceData = {
        dNo : '',
        fromPort : '',
        toPort : '',        
        disMiles : '',
        bound : '',  
        isEdit : false
    };
    $scope.getDropdownvalue();
};


    $scope.distanceData = {
            dNo : '',
        fromPort : '',
        toPort : '',        
        disMiles : '',
        bound:'',
        isEdit : false
    };
 
    $scope.portList = [];
    
    // Drop Down Functionality

    $scope.getDropdownvalue = function() { 
        $http.get('app/distance/getPort').success(function(datas) {
             $scope.portList =datas.portList;
             console.log("HI");
             console.log(datas.portList);
          
        });
    }
    $scope.getDropdownvalue();
    
    $scope.isEdit=false;
    var dNo = $location.search().dNo;
    if(dNo == undefined){
       var fromPort = $scope.distanceData.fromPort; 
       var toPort = $scope.distanceData.toPort; 
        var disMiles = $scope.distanceData.disMiles;
        $scope.distanceData.isEdit=false;
    }else {
    $http.post('app/distance/edit',dNo).success(function(result) {
        if (result.isEdit == false) {
            logger.logError("Error! Please Try Again");
        } else {
            console.log("************")
            console.log(result)
            $scope.distanceData.fromPort=result.fromPort;
            console.log(result.fromPort);
            $scope.distanceData.toPort=result.toPort;
            $scope.distanceData.bound=result.bound;
            $scope.distanceData.disMiles=result.disMiles;
            $scope.distanceData.isEdit=true;
        }
    }).error(function(data) {
        console.log("data" + data);
    });
    }

    $scope.save = function(distanceAddForm,distanceData) {
        if (new validationService().checkFormValidity($scope.distanceAddForm)) {
          if(distanceData.fromPort == distanceData.toPort)
              {
              logger.logError("From port and To port should be different");
              }
          else{
          $http.post('app/distance/add', distanceData).success(function(result) {
                console.log("result" + result);
                if (result) {
                    logger.logSuccess("Saved successfully!");
                    $state.go('app.master.general.distance');
                } else {
                    logger.logError("Data Already Exist, Please use edit option");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
            }
      }
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.distanceAddForm.$validationSummary), 5000, 'trustedHtml');
                       }
    };
    
        
        
        
    $scope.reset1=function(){
        $scope.distanceData=[];
        $http.post('app/distance/edit',dNo).success(function(result) {
            if (result.isEdit == false) {
                logger.logError("Error! Please Try Again");
            } else {
                $scope.distanceData.fromPort=result.fromPort;
                console.log(result.fromPort);
                $scope.distanceData.toPort=result.toPort;
                $scope.distanceData.disMiles=result.disMiles;
                $scope.distanceData.isEdit=true;
            }
        }).error(function(data) {
            console.log("data" + data);
        });
        
    }
        
        
        
    $scope.update = function(distanceAddForm,distanceData) {
        if (new validationService().checkFormValidity($scope.distanceAddForm)) {
          if(distanceData.fromPort == distanceData.toPort)
          {
          logger.logError("From port and To port should be different");
          }
      else{
            var dNo = $location.search().dNo;
            $scope.distanceData.dNo = $location.search().dNo;
            $http.post('app/distance/update', distanceData).success(function(result) {
                if (result) {
                    logger.logSuccess("Updated successfully!");
                    $state.go('app.master.general.distance');
                } else {
                    logger.logError("Error! Update Unsuccessfull!");
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        }
      }
        
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.distanceAddForm.$validationSummary), 5000, 'trustedHtml');
                       }
    }
});