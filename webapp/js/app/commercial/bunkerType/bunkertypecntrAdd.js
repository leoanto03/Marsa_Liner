'use strict';

app.controller('BunkerTypeCntrlAdd',function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties){
  
    
    var maybeObject = {};
    maybeObject = sharedProperties.getObject();
    console.log(maybeObject);
    $scope.BunkerTypeDataClear={};
   
   $scope.BunkerTypeData={
           bunkerDescription : '',
           activeFlag : 'Y',
           bunkerId:'',
           
   };
   $scope.BunkerTypeDataValidateData = {
           isEdit : false,
           };
   
   var s1="";
   
   
   $scope.cancelb = function() {
       $scope.BunkerTypeDataClear = angular.copy($scope.BunkerTypeData);
       $state.go('app.commercial.bunkerType.list');

   }
  
   $scope.reset=function(){
      
       if ($scope.BunkerTypeDataValidateData.isEdit == false){
        $scope.BunkerTypeData.bunkerDescription="";
        $scope.BunkerTypeData.activeFlag='N';}
       else
           {                   
           $scope.FetchingValues1(sharedProperties.getObject());
           }
    }
   
   $scope.FetchingValues1 = function(data) {
           $scope.BunkerTypeData.bunkerDescription = data.bunkerDescription;
           $scope.BunkerTypeData.activeFlag = data.activeFlag;
           $scope.BunkerTypeData.bunkerId=data.bunkerId;
           $scope.BunkerTypeDataValidateData.isEdit = true;
          
       }           
  
   
   $scope.FetchingValues = function(data) {
       
       if (data == undefined) {
           $scope.BunkerTypeData = angular.copy($scope.BunkerTypeDataClear);
           $scope.BunkerTypeData.activeFlag='Y';
           $scope.BunkerTypeDataValidateData.isEdit = false;
        } else {
           
           $scope.BunkerTypeData.bunkerDescription = data.bunkerDescription;
           $scope.BunkerTypeData.activeFlag = data.activeFlag;
           $scope.BunkerTypeData.bunkerId=data.bunkerId;
           $scope.BunkerTypeDataValidateData.isEdit = true;
       }

   }
   
   $scope.FetchingValues(sharedProperties.getObject());
     
   
   
   $scope.save=function(BunkerTypeForm,BunkerTypeData,BunkerTypeDataValidateData){
       
       $scope.submitted==true;
       
       if (BunkerTypeDataValidateData.isEdit == false) 
       {  
           if(BunkerTypeForm.bunkerDescription.$invalid){
               s1="<li>Enter Bunker Type!</li>"; 
            }
           
            if(BunkerTypeForm.$invalid){
                logger.logError(s1); 
                S1="";
                }
            
            else{
                
                var checkData = BunkerTypeData ;
                $http.post('bunkerType/check', checkData).success(function(result) {
                
                if (result) {
                    s1="<li>Bunker Type Already Exists!</li>";
                    logger.logError("Bunker Type Already Exists !");
                   
                }   
                
                else{
                var addData= BunkerTypeData;
                $http.post('bunkerType/add',addData).success(function(result){
                    if(result){
                        logger.logSuccess("Details Saved Sucessfully");
                       $state.go('app.commercial.bunkerType.list');
                    }
                    else{
                        logger.logError("Details not added");
                    }
                }).error(function(result){});
                
            }
                }).error(function(data) {
                    
                    console.log("data" + data);
                });
            
            
            }
        }
           
       else
       {
       if(BunkerTypeForm.bunkerDescription.$invalid){
          s1="<li>Enter Bunker Type!</li>"; 
       }
     
       if(BunkerTypeForm.$invalid){
           logger.logError(s1); 
           s1="";
           }
       
       else{
        
           var checkData = BunkerTypeData ;
           $http.post('bunkerType/checkup', checkData).success(function(result) {
           
           if (result) {
               s1="<li>Bunker Type Aleardy Exists!</li>";
               logger.logError("Bunker Type Aleardy Exists !");
              
           }   
           else{
           
           
        var updateData= BunkerTypeData;
        $http.post('bunkerType/update',updateData).success(function(result){
            if(result){
                logger.logSuccess("Details updated Sucessfully");
                $state.go('app.master.employee.empmaster');
            }
            else{
                logger.logError("Details not updated");
            }
        }).error(function(result){});
           }
           }).error(function(data) {
               
               console.log("data" + data);
           });
   }
   }
   }
});