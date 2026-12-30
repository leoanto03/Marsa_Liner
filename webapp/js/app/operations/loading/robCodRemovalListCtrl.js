'use strict';
app.controller('robCodRemovallistCtrl', function($scope, $rootScope, ngDialog, $http, $location, logger, utilsService, $state, sharedProperties, $window) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;

    $scope.emptyObject = {};
    
    $scope.objDistanceItem ={
            robCode : '',
            unit20 : '',
            unit40 : '',
            container : '',
            trade :'', 
            remarks : '',           
            check : ''
            
    };

    $scope.objDistanceItem=[];
 
      
    $scope.getList = function() {
        var url = 'app/robcodremoval/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lRobBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lRobBean);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
   
    
/* // watch for check
    $scope.check= function(value,objDistanceItem){
        if (value != '' && value != undefined) {           
                $scope.objDistanceItem.checkAll = true;
        }
    }*/
    
    
    //save
    $scope.save = function(objDistanceItem) {
        $scope.objDistanceItemList=[];
        var length = objDistanceItem.length;
    if(length > 0 ){
        
        var i = 0;
        for (i ; i < length; i++) {
         
            if (objDistanceItem[i].check == true){
                if(objDistanceItem[i].remarks != undefined && objDistanceItem[i].remarks != null  && objDistanceItem[i].remarks != ""){
                    $scope.objDistanceItemList.push(objDistanceItem[i]);
                    var flag = true;
                }else{
                    var flag = false;
                    logger.logError("Remarks is Mandatory!!");
                }                                                    
        }
        } 
        if(flag == true){
         $http.post('app/robcodremoval/add', $scope.objDistanceItemList).success(function(datas) {       
            
             if(datas = true){
                 logger.logSuccess("Saved Successfully!");
                 $state.go("app.operations.loading.robCodRemoval");
             } else {
                 logger.logError("Not Saved");
             }             
         }); 
        }
    }else{
        logger.logError("Please select atleast one ROB!!");
    }  
            
        
    };
    


    
    
});
