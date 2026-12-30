'use strict';
app.factory('ACTUALVOYAGEVIEWVIEW',function($http,$q,logger){
    var ACTUALVOYAGEVIEW=new Object();
    ACTUALVOYAGEVIEW.getActualVoyageList=function(voyageId){
        var voyageData=$q.defer();
        var List;
        $http.post('/voyage/actualVoyage/getActualVoyageList',voyageId).success(function(actualVoyageResultBean){
            if(actualVoyageResultBean.success=true){
                voyageData.resolve(actualVoyageResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise;
    }
    return ACTUALVOYAGEVIEW;
    
})
app.controller('actualVoyageCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,ACTUALVOYAGEVIEW,$state,sharedProperties) {
    $scope.voyageList = [];
    $scope.actualVoyageList = [];
    $scope.rowCollection = [];
    $scope.voyageHeader={
            voyageId:''
    };
    $scope.getActualVoyageList=function(voyageId){
     $scope.tempList=ACTUALVOYAGEVIEW.getActualVoyageList(voyageId);
     $scope.tempList.then(function(data){
         debugger;
         $scope.actualVoyageList=data.actualVoyageList;
         $scope.voyageList=data.voyageList;
         console.log($scope.actualVoyageList)
         $scope.rowCollection = [];
         $scope.rowCollection = $scope.rowCollection.concat($scope.actualVoyageList);
     })
    }
    $scope.getActualVoyageList($scope.voyageHeader.voyageId);
    
    $scope.viewVoyage = function(objVoyage){
        console.log(objVoyage);
        $location.url('/operations/voyage/actualVoyage/view?vesselCode='+objVoyage.voyageId);
    }
    
   /* $scope.add =function(){
        $location.url('/operations/voyage/actualVoyage/add');
       
    }
    
    $scope.deleteRow = function(voyageId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = '/voyage/actualVoyage/deletePlanVoyage';
            $http({
                method : 'post',
                url : myURL,
                data : voyageId,
            }).success(function(data) {
                if (data) {
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Plan Voyage deleted Successfully.");
                } else {
                    logger.logError("Please try again later.");
                }
            }).error(function(data) {
                logger.logSuccess("Please try again later.");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
    };*/
   $scope.$watch('voyageHeader.voyageId',function(newValue,oldValue){
       if($scope.voyageHeader.voyageId != null && $scope.voyageHeader.voyageId != ''){
           $scope.getActualVoyageList($scope.voyageHeader.voyageId);
       }else{
           $scope.getActualVoyageList();
       }
   })
    });
