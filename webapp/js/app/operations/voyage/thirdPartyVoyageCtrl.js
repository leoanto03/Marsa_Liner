'use strict';
app.factory('THIRDPARTYVOYAGE',function($http,$q,logger){
    var THIRDPARTYVOYAGE=new Object();
    THIRDPARTYVOYAGE.getThirdPartyVoyageList=function(obj){
        var voyageData=$q.defer();
        var List;
        $http.post('voyage/thirdPartyVoyage/getThirdPartyVoyageList',obj).success(function(thirdPartyVoyageResultBean){
            if(thirdPartyVoyageResultBean.success=true){
                voyageData.resolve(thirdPartyVoyageResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise;
    }
    THIRDPARTYVOYAGE.getVoyageList = function(obj){
        var serviceData=$q.defer();
        $http.post('voyage/thirdPartyVoyage/getVoyageList',obj).success(function(thirdPartyVoyageResultBean){
            if (thirdPartyVoyageResultBean.success = true) {
                serviceData.resolve(thirdPartyVoyageResultBean);
            } else {
                logger.logError("Error Please Try Again");
            } 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return serviceData.promise;
    }
    return THIRDPARTYVOYAGE;
    
})
app.controller('thirdPartyVoyageCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,THIRDPARTYVOYAGE,$state,sharedProperties) {
    $scope.voyageList = [];
    $scope.reasonList=[{id:'Dry Dock',text:'Dry Dock'},
                       {id:'OFF Hire',text:'OFF Hire'},
                       {id:'Repair',text:'Repair'},
                       {id:'Voyage Cut',text:'Voyage Cut'},
                       {id:'Bunker Supply',text:'Bunker Supply'}]
    $scope.thirdPartyVoyageList = [];
    $scope.searchPlanVoyageList =[];
    $scope.portList = [];
    $scope.rowCollection = [];
    $scope.voyageHeader={
            voyageId:'',
            formCode: '',
            vesselCode:'',
            activityCode:''
    };
    
     var formCode=$('#form_code_id').val();
     $scope.voyageHeader.formCode = formCode;
    
    $scope.getThirdPartyVoyageList=function(){
     $scope.tempList=THIRDPARTYVOYAGE.getThirdPartyVoyageList($scope.voyageHeader);
     debugger;
     $scope.tempList.then(function(data){
       //forloop date time split
         for(var i =0;i<data.thirdPartyVoyageList.length;i++){
             var dateSplitted = data.thirdPartyVoyageList[i].schStartDate.split(" ");
             var dateSplitted1 = dateSplitted[0].split("/").reverse().join("/");
             var  ms = Date.parse(dateSplitted1+ " " +dateSplitted[1]);
             console.log(dateSplitted +" : " +ms)
             data.thirdPartyVoyageList[i].vesselName1=ms;
             
         }
         //forloop date time split
         for(var i =0;i<data.thirdPartyVoyageList.length;i++){
             var dateSplitted = data.thirdPartyVoyageList[i].schEndDate.split(" ");
             var dateSplitted1 = dateSplitted[0].split("/").reverse().join("/");
             var  ms = Date.parse(dateSplitted1+ " " +dateSplitted[1]);
             console.log(dateSplitted +" : " +ms)
             data.thirdPartyVoyageList[i].voyageId1=ms;
             
         }
         
         
        
         
         $scope.thirdPartyVoyageList=data.thirdPartyVoyageList;
       //  $scope.voyageList=data.voyageList;
         $scope.vesselList=data.vesselList;
         $scope.activityTypes=data.activityTypes;
         $scope.rowCollection = [];
         $scope.rowCollection = $scope.rowCollection.concat($scope.thirdPartyVoyageList);
     })
    }
    $scope.getThirdPartyVoyageList();
    
    $scope.add =function(){
        $location.url('operations/voyage/thirdPartyVoyage/add');
       
    }
    $scope.editVoyage = function(objVoyage){
        console.log(objVoyage);
        $location.url('operations/voyage/thirdPartyVoyage/add?vesselCode='+objVoyage.vesselCode+'&voyageId='+objVoyage.voyageId+'&sectorId='+objVoyage.sectorId+'&vesselName='+objVoyage.vesselName);
    }
    $scope.viewVoyage = function(objVoyage) {
        $location.url('operations/voyage/thirdPartyVoyage/add?vesselCode=' + objVoyage.vesselCode + '&voyageId=' + objVoyage.voyageId + '&sectorId=' + objVoyage.sectorId+'&vesselName='+objVoyage.vesselName+'&focusFlag=V');
    }
    $scope.copyVoyage = function(){
        $scope.voyageHeader.flag = 'COPY';
        if($scope.voyageHeader.voyageId != ''){
        $location.url('operations/voyage/thirdPartyVoyage/add?voyageId='+$scope.voyageHeader.voyageId + '&flag='+$scope.voyageHeader.flag);
        }else{
            logger.logError('Please select voyage');
        }
    }
    $scope.deleteRow = function(voyageId, index) {
        ngDialog.openConfirm().then(function() {
	
	var myURL = 'voyage/thirdPartyVoyage/checkglvoyage';
            $http({
                method : 'post',
                url : myURL,
                data : voyageId,
            }).success(function(data) {
                if (data == true) {
	
            var myURL = 'voyage/thirdPartyVoyage/deleteThirdPartyVoyage';
            $http({
                method : 'post',
                url : myURL,
                data : voyageId,
            }).success(function(data) {
                if (data) {
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Third Party Voyage deleted Successfully.");
                } else {
                    logger.logError("Please check bookings for this voyage.");
                }
            }).error(function(data) {
                logger.logError("Please try again later..!");
            });
            
            } else {
                    logger.logError("Unable to delete!. System transaction's existing for the voyage in system.!");
                }
            }).error(function(data) {
                logger.logError("Please try again later...!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
    };
 
   $scope.searchThirtPartyVoyage =function(){
       $scope.getThirdPartyVoyageList();
   }
   $scope.$watch('voyageHeader.vesselCode',function(newValue,oldValue){
       $scope.voyageHeader.voyageId='';
       $scope.voyageHeader.activityCode='';
       $scope.voyageList=[];
       console.log($scope.planVoyageHeader)
       if($scope.voyageHeader.vesselCode != '' ){
           $scope.getVoyageList();
       }
   });
   $scope.getVoyageList = function(){
       $scope.tempList = THIRDPARTYVOYAGE.getVoyageList($scope.voyageHeader);
       $scope.tempList.then(function(data){
           console.log(data);
           $scope.voyageList = data.voyageList;
          
       })
   }
   $scope.syncVoyage = function(voyageId, index) {
		var url = 'app/gfsIntegration/syncVoyage?voyageId=' + voyageId;
		$http.get(url).success(function(result) {
			if (result.success == true) {
				logger.logSuccess(result.message);
			} else {
				logger.logError(result.message);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	};
    });
