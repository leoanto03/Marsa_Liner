'use strict';
app.controller('insurerCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, 
        utilsService, sharedProperties, $state,validationService) {
    
    $scope.insurer = {
            insurer : '',
            insurerName : '',
            broker : '',
            brokerName : '',
            insurerType : 'I',
            brokerType : 'B'
    };
  var temp =  angular.copy($scope.insurer);
    
    
    $scope.getList = function() {
        var url = 'app/insurancemaster/getdropdownvaluesot';

        $http.get(url).success(function(data) {

            debugger;
            if (data.success == true) {
                 $scope.insurerDtlList = data.lInsurerBean;
                $scope.brokerDtlList =  data.lBrokerBean ;
            } else {
                logger.logError("Please Try Again");
            } 
        }).error(function(data) {

            logger.logError("Please Try Again");
        });

    }

    $scope.getList();
    
    $scope.addInsurerOrBroker = function(code,type) {
        if (code != "" && code != undefined && code != null) {
            $http.post('app/insurancemaster/addInsurerOrBroker?code=' + code + '&type=' + type).success(function(data) {
                debugger;
                if (data.success == true) {
                    logger.logSuccess("Name Updated Successfully");
                    if(type == 'I'){
                        $scope.insurer.insurerName = code;
                     $scope.rowCollection = $scope.rowCollection.concat(data.lInsurerBean);
                    }else{
                        $scope.insurer.brokerName = code;
                        $scope.rowCollection1 = $scope.rowCollection.concat(data.lBrokerBean);
                    }
                } else {
                    logger.logError("Name Already Exists");
                }
            })
        } else {
            logger.logError("Please Enter Name..!");
        }

    }
    
    $scope.reset = function(){
        $scope.insurer = angular.copy(temp);
    }
    
    
});