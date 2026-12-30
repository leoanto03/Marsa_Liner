'use strict';

app.controller('BunkerRobEntAddCtrl',function($scope, $rootScope,$stateParams, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties){
  
    $scope.vesselList = [];
    $scope.voaygeList = [];
    var maybeObject = {};
    maybeObject = sharedProperties.getObject();
    console.log(maybeObject);
    $scope.BunkerTypeDataClear={};
    $scope.edit=false;
     $scope.vesselPerf={ 
            vesselCode: '',
            voyageCode: '', 
            lastPort:'',
            lsfo:'',
            lsgo:'',
            vsfo:'',
            vsgo:'',
            date:''
    }
   
   
       /**
        * Edit Functionality
        */

       var reqNo=$stateParams.requestNo;
       if(reqNo == undefined || reqNo == null || reqNo ==""){
      
       }else{
           $http.post('bunkerRequest/bunkerRObEdit',reqNo).success(function(result) {
               $scope.edit = true;               
               $scope.vesselPerf=result;
           }).error(function(result) {
               console.log("data" + result);
           });
       }
   
        /**
        * vessel Functionality
        */
    $scope.dropDownList=function(){
        $http.post('app/operations/arrivalreport/vesselList').success(function(arrivalReportResultBean) {
            $scope.vesselList = arrivalReportResultBean.vesselList;
            $scope.optrList = arrivalReportResultBean.vslOptrList;
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
        
        
    };
    
    $scope.dropDownList();
    
    $scope.$watch('vesselPerf.vesselCode', function(newValue, oldValue) {
        $http.post('app/operations/arrivalreport/voyageList',$scope.vesselPerf).success(function(arrivalReportResultBean) {
            $scope.voaygeList = arrivalReportResultBean.voyageList;
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
    });
    
    
    $scope.$watch('vesselPerf.voyageCode', function(newValue, oldValue) {
	if(newValue !=""){
        $http.post('bunkerRequest/getLastPort?voyage='+ $scope.vesselPerf.voyageCode).success(function(data) {
            $scope.vesselPerf.lastPort = data.code;
           
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
      }
    });
    
    
     $scope.polList = [];
    $http.get('app/commonUtility/getPortList').success(function(datas) {
        $scope.polList = datas;
    })
   
   $scope.cancelb = function() {
       $scope.BunkerTypeDataClear = angular.copy($scope.BunkerTypeData);
       $state.go('app.commercial.bunkerRobEntry.list');

   }
  
   $scope.reset=function(){ 
      
    } 
   
   
  $scope.savebunkerRobEntry = function(BunkerROBForm,vesselPerf) {
           if ($scope.edit) { 
                  var updateRowData =vesselPerf;
                  if (updateRowData.date !== '' && updateRowData.date !== null && updateRowData.date !== undefined) {
	                  $http.post('bunkerRequest/updateBunkerROB', updateRowData).success(function(result) {
                      if (result.objBunkerBean.saveSuccess) {
                          logger.logSuccess("Updated successfully!");
                          $state.go('app.commercial.bunkerRobEntry.list');
                      } else {
                          logger.logError("Not Updated!");
                      }
                  }).error(function(data) {
                      console.log("data" + data);
                  });
                  }
				  else {
					  logger.logError("Please Select Date Field");
				  }
           }
           else {  
               console.log($scope.vesselPerf);
               if (vesselPerf.date !== '' && vesselPerf.date !== null && vesselPerf.date !== undefined) {
               $http.post('bunkerRequest/saveBunkerROB', $scope.vesselPerf).success(function(result) {
                   if (result.objBunkerBean.saveSuccess) {
                       console.log(result);
                       logger.logSuccess("Saved successfully!");
                   $state.go('app.commercial.bunkerRobEntry.list');
                   } else {
                        logger.logError("Not Saved!");
                   }
               }).error(function(result) {
                   console.log("data" + result);
               });
               }
				  else {
					  logger.logError("Please Select Date Field");
				  }
           }
       }
});