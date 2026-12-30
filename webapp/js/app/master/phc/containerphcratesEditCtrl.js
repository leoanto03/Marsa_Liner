'use strict';
app.controller('containerphcratesEditCtrl', function($scope, $rootScope, $http, $location,$injector, logger, $log, ngDialog, $modal, utilsService,sharedProperties,validationService,toaster) {
      
    // Injector
    var $validationProvider = $injector.get('$validation');
   
    //Cancel
    $scope.cancel = function() {
        $location.path("/phc/containerphcrates");
    };

    $scope.ContainerRateMasterData = {
            edit:true        
   };
    
    $scope.ContainerRateMasterData=sharedProperties.getObject();
   
  //Reset on edit   
    $scope.originalUser = angular.copy($scope.ContainerRateMasterData);   
 
    $scope.reset = function() {
        $scope.originalUser.edit=true;
        $scope.ContainerRateMasterData = angular.copy($scope.originalUser);
    };
  
   
    //edit Functionality
    var phc_rate_id=$location.search().phc_rate_id;
      var myURL = 'app/containerphcrates/edit';
       $http({
          url : myURL,
           data : phc_rate_id,
           method : 'post',
           dataType : 'json',
           headers : {
               'Accept' : 'application/json',
               'Content-Type' : 'application/json'
           }
      }).success(function(result) {
          $scope.ContainerRateMasterData.phc_rate_id = result.phc_rate_id;
          $scope.ContainerRateMasterData.containertype=result.containerId;
          $scope.ContainerRateMasterData.location = result.location;
          $scope.ContainerRateMasterData.service=result.service;
          $scope.ContainerRateMasterData.rate=result.rate;
          $scope.ContainerRateMasterData.descr=result.descr;
          $scope.ContainerRateMasterData.portid=result.portid;
          $scope.ContainerRateMasterData.edit = result.edit;  
      }).error(function(data) {          
      });
   
  //Update   
    $scope.update=function(ContainerRateMasterForm,ContainerRateMasterData) {  
        if (new validationService().checkFormValidity($scope.ContainerRateMasterForm)) {            
             $http.post('app/containerphcrates/update', ContainerRateMasterData).success(function(result) {
                 if (result) {
                     logger.logSuccess("Updated successfully!");
                     $location.path("/phc/containerphcrates");
                 } else {
                     logger.logError("Not Updated!");
                 }
             }).error(function(data) {
                 console.log("data" + data);
             });            
         } 
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.ContainerRateMasterForm.$validationSummary), 5000, 'trustedHtml');
                       }
    };
       
    /* Fetching Drop Down */
    $scope.getDropdownvalue = function() {
        $http.get('app/containerphcrates/getlocation').success(function(datas) {
            var tempList = [];
            for (var i = 0; i < datas.length; i++) {         
                tempList.push({
                   id: datas[i].location, 
                   text:  datas[i].locationname
               });
            }
            $scope.locationList=tempList;
       }).error(function(data) {
        });  
        
     $http.get('app/containerphcrates/getcontainertype').success(function(datas) {
         var tempList1 = [];
         for (var i = 0; i < datas.length; i++) {         
             tempList1.push( datas[i].containertype);
         }
         $scope.containerList=tempList1;
        }).error(function(data) {
        }) ; 
        
     $http.get('app/containerphcrates/getportisocode').success(function(datas) {
         var tempList2 = [];
         for (var i = 0; i < datas.length; i++) {         
             tempList2.push({
                id: datas[i].portid, 
                text:  datas[i].portisocode
            });
         }
         $scope.portisocodeList=tempList2;
     }).error(function(data) {
     });     
    }
    
    $scope.getDropdownvalue();
    
});