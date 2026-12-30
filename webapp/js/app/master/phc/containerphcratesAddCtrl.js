'use strict';
app.controller('containerphcratesAddCtrl', function($scope, $rootScope, $http,$injector, $location, logger, $log, ngDialog, $modal, utilsService,sharedProperties,validationService,toaster) {
  
    $scope.locationList = [];
    $scope.containerList = [];
    $scope.portisocodeList = [];
    
    $scope.ContainerRateMasterData = {
            edit:false,
            location:"C0003",
            locationname:'',
            containerId:'',
            containertype:'',
            portid:''
   };
    
    //Cancel
    $scope.cancel = function() {
        $location.path("/phc/containerphcrates");
    };
    
    //Reset on add mode
    $scope.reset = function() {
        $scope.ContainerRateMasterData=[];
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
            $scope.ContainerRateMasterData.location="C0003";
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
   
    $scope.save = function(ContainerRateMasterForm,ContainerRateMasterData) {  
        if (new validationService().checkFormValidity($scope.ContainerRateMasterForm)) {
            var addRowData = ContainerRateMasterData;
            $http.post('app/containerphcrates/add', ContainerRateMasterData).success(function(result) {
                if (result) {
                    logger.logSuccess("Saved successfully!");
                    $location.path('/phc/containerphcrates');
                } else {
                    logger.logError("Not Saved!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
        }
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.ContainerRateMasterForm.$validationSummary), 5000, 'trustedHtml');
                       }
    }
      
   

});