'use strict';
app.factory('PLANVOYAGE', function($http, $q, logger) {
    var PLANVOYAGE = new Object();
    PLANVOYAGE.getPlanVoyageList = function(obj) {
        var voyageData = $q.defer();
        var List;
        $http.post('voyage/planVoyage/getPlanVoyageList', obj).success(function(planVoyageResultBean) {
            if (planVoyageResultBean.success = true) {
                voyageData.resolve(planVoyageResultBean);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise;
    }
    PLANVOYAGE.getVoyageList = function(obj){
        var serviceData=$q.defer();
        $http.post('voyage/planVoyage/getVoyageList',obj).success(function(planVoyageResultBean){
            if (planVoyageResultBean.success = true) {
                serviceData.resolve(planVoyageResultBean);
            } else {
                logger.logError("Error Please Try Again");
            } 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return serviceData.promise;
    }
    return PLANVOYAGE;

})
app.controller('planVoyageCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, PLANVOYAGE, $state, sharedProperties) {
    $scope.vesselList=[];
    $scope.companyList=[];
    $scope.voyageList = [];
    $scope.activityTypes=[];
    $scope.reasonList = [ {
        id : 'Dry Dock',
        text : 'Dry Dock'
    }, {
        id : 'OFF Hire',
        text : 'OFF Hire'
    }, {
        id : 'Repair',
        text : 'Repair'
    }, {
        id : 'Voyage Cut',
        text : 'Voyage Cut'
    }, {
        id : 'Bunker Supply',
        text : 'Bunker Supply'
    } ]
    $scope.planVoyageList = [];
    $scope.searchPlanVoyageList = [];
    $scope.portList = [];
    $scope.rowCollection = [];
    $scope.voyageHeader = {
            vesselCode:'',
            activityCode:'',
            voyageId : '',
            formCode :''
    };
    
    
    var formCode = $('#form_code_id').val();
    $scope.voyageHeader.formCode = formCode;
    $scope.getPlanVoyageList = function() {
        debugger;
        $scope.tempList = PLANVOYAGE.getPlanVoyageList($scope.voyageHeader);
        $scope.tempList.then(function(data) {
            for(var i =0;i<data.planVoyageList.length;i++){
                var dateSplitted = data.planVoyageList[i].schStartDate.split(" ");
                var dateSplitted1 = dateSplitted[0].split("/").reverse().join("/");
                var  ms = Date.parse(dateSplitted1+ " " +dateSplitted[1]);
                console.log(dateSplitted +" : " +ms)
                data.planVoyageList[i].schStartDate1=ms;
                
            }
            //forloop date time split
            for(var i =0;i<data.planVoyageList.length;i++){
                var dateSplitted = data.planVoyageList[i].schEndDate.split(" ");
                var dateSplitted1 = dateSplitted[0].split("/").reverse().join("/");
                var  ms = Date.parse(dateSplitted1+ " " +dateSplitted[1]);
                console.log(dateSplitted +" : " +ms)
                data.planVoyageList[i].schEndDate1=ms;
                
            }
            console.log(data)
            $scope.planVoyageList = data.planVoyageList;
            $scope.vesselList=data.vesselList;
            $scope.activityTypes=data.activityTypes;
            $scope.rowCollection = [];
            $scope.rowCollection = $scope.rowCollection.concat($scope.planVoyageList);
        })
    }
    $scope.getPlanVoyageList();

    $scope.add = function() {
        $location.url('operations/voyage/planVoyage/add');

    }
    $scope.editVoyage = function(objVoyage) {
        $location.url('operations/voyage/planVoyage/add?vesselCode=' + objVoyage.vesselCode + '&voyageId=' + objVoyage.voyageId + '&sectorId=' + objVoyage.sectorId+'&vesselName='+objVoyage.vesselName+'&focusFlag=E');
    }
    $scope.viewVoyage = function(objVoyage) {
        $location.url('operations/voyage/planVoyage/add?vesselCode=' + objVoyage.vesselCode + '&voyageId=' + objVoyage.voyageId + '&sectorId=' + objVoyage.sectorId+'&vesselName='+objVoyage.vesselName+'&focusFlag=V');
    }
    $scope.copyVoyage = function(){
        if($scope.voyageHeader.voyageId != ''){
        $location.url('operations/voyage/planVoyage/add?voyageId='+$scope.voyageHeader.voyageId);
        }else{
            logger.logError('Please select voyage');
        }
    }
    $scope.deleteRow = function(voyageId, index) {
        ngDialog.openConfirm().then(function() {
	
	
	var myURL = 'voyage/planVoyage/checkglvoyage';
            $http({
                method : 'post',
                url : myURL,
                data : voyageId,
            }).success(function(data) {
                if (data.success) {
	
	
            var myURL = 'voyage/planVoyage/deletePlanVoyage';
            $http({
                method : 'post',
                url : myURL,
                data : voyageId,
            }).success(function(data) {
                if (data.success) {
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Plan Voyage deleted Successfully.");
                } else {
                    logger.logError(data.message);
                }
            }).error(function(data) {
                logger.logError("Please try again later.");
            });
            } else {
                    logger.logError("Unable to delete!. System transaction's existing for the voyage in system.!");
                }
            }).error(function(data) {
                logger.logError("Please try again later.");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
    };

    $scope.searchPlanVoyage = function() {
        $scope.tempList = PLANVOYAGE.getPlanVoyageList($scope.voyageHeader);
        $scope.tempList.then(function(data) {
            console.log(data)
            $scope.planVoyageList=[];
            $scope.planVoyageList = data.planVoyageList;
            $scope.rowCollection = [];
            $scope.rowCollection = $scope.rowCollection.concat($scope.planVoyageList);
        });
    }
    
    $scope.$watch('voyageHeader.vesselCode',function(newValue,oldValue){
        $scope.voyageHeader.voyageId='';
        $scope.voyageHeader.activityCode='';
        console.log($scope.planVoyageHeader)
        if($scope.voyageHeader.vesselCode != '' ){
            $scope.getVoyageList();
        }
    });
    $scope.getVoyageList = function(){
        $scope.tempList = PLANVOYAGE.getVoyageList($scope.voyageHeader);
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
