'use strict';
app.controller('terminalDepartureReportCtrl', function($scope,$state, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$filter,sharedProperties,finalLoadingSummaryService) {
    
    $scope.defaultvesselist=[];
    $scope.defaultvoyageList=[];
    
    $scope.getVesselList = function() {
        //Get Vessel dropDown
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.defaultvesselist=data.vesselList;
            $scope.vesselist  =data.vesselList;
        });
    };

    $scope.getVesselList();
    $scope.isSubmit=false;
    
    finalLoadingSummaryService.dropDownList().then(function(result) {
        $scope.defaultvoyageList=result.data.voyageList;
        $scope.voyageList = result.data.voyageList;
        $scope.slotList = result.data.slotList;
        
        $http.get('booking/summary/stack').success(function(datas) {
            $scope.stackList = datas.stackList;     
        });

        
    });
    $scope.finalloadingSummarylist={
            vessel :'',
            voyage :'',
            pol : '',
            pod : '',
            slot :'',
            service :'',
            activity:'',
            companyLocation :'',
            stack:''
            
            
    }
    
    $scope.copyfinalloadingSummarylist={
            vessel :'',
            voyage :'',
            pol : '',
            pod : '',
            slot :'',
            service :'',
            activity:'',
            companyLocation :''
    }
    
   
    $scope.cancel=function(){
        angular.copy($scope.copyfinalloadingSummarylist, $scope.finalloadingSummarylist);
        $scope.messageHeaderList=[];
        $scope.isSubmit=false;
    }
    
    
    
    $scope.$watch('finalloadingSummarylist.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVoyage(newValue.id);
            $scope.voyage = '';
        } else {
            $scope.voyageList = $scope.defaultvoyageList;
            $scope.voyage = '';
            $scope.finalloadingSummarylist.voyage = ''
        }
    });
    $scope.$watch('vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

        } else {
            $scope.voyage = '';
            $scope.finalloadingSummarylist.voyage = ''
        }
    });
    $scope.$watch('voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVessel(newValue.id);
            $scope.getVoyagePort(newValue.id);
            $scope.getfetchingActivityService(newValue.id);
        } else {
            $scope.vessel = '';
            $scope.finalloadingSummarylist.vessel = '';
            $scope.voyageList = $scope.defaultvoyageList;
        }
    });
    
    $scope.getVoyage = function(vesselCode) {
        finalLoadingSummaryService.voyageList(vesselCode).then(function(result) {
           $scope.voyageList = result.data;
        });
        
    }
    $scope.getVoyagePort = function(voyageCode) {
        finalLoadingSummaryService.port(voyageCode).then(function(result) {
            $scope.voyagePolList = result.data.listPolList;
            $scope.voyagePodList = result.data.listPodList;
        });
        
    }
    $scope.getVessel = function(voyageCode) {
        finalLoadingSummaryService.vessel(voyageCode).then(function(result) {
           $scope.vessel = result.data[0].id;
        });
    }
    
    $scope.getfetchingActivityService=function(voyageCode){
        var url='app/terminaldeparture/fetchingActivityService?voyageCode='+voyageCode;
        $http.post(url).success(function(result) {
            if (result) {
                $scope.globalMessageHeaderList =result.headerList;
                
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    };
    
    
    $scope.doSubmit=function(finalLoadingSummary,methodName){
        if (finalLoadingSummary.vessel === "") {
            logger.logError("Select Vessel!");
        } else if (finalLoadingSummary.voyage === "") {
            logger.logError("Select Voyage!");
        } else if (finalLoadingSummary.pol === "") {
            logger.logError("Select Pol!");
        } 
        
        else {
            var vessel=finalLoadingSummary.vessel.id;
            var voyage=finalLoadingSummary.voyage;
            var pol=finalLoadingSummary.pol;
            var pod=finalLoadingSummary.pod;
            var slot=finalLoadingSummary.slot;
            var stack=finalLoadingSummary.stack;
            switch(methodName){
                
            case 'submitView':
                $state.go('app.operations.vesselreport.terminaldeparturereport-view',({ 'vessel': vessel,'voyage':voyage,'pol':pol,'pod':pod}));
                $rootScope.messageHeadrList=$scope.messageHeaderList
                break;
            case 'clickView' :
                $scope.isSubmit=true;
                $scope.messageHeaderList =$scope.globalMessageHeaderList;
                break;    
                
            }
        }
    }
    
   
    
});

app.factory('finalLoadingSummaryService',function($http){
    
    return {
        dropDownList :function(){
            return $http.get('app/loadingSummary/dropDownList').then(function(result){
                return result;
            });
        },
        voyageList :function(vesselCode){
            var url = 'app/commonUtility/voyageList?vesselCode='+vesselCode;
            return $http.get(url).then(function(result){
                return result;
            });
        },
        vessel :function(voyageCode){
            var url = 'app/loadingSummary/vesselList?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result){
                return result;
            });
        },
        port : function(voyageCode){
            var url = 'app/loadingSummary/voyagePort?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result){
                return result;
            });
        }
    }
    
    
});
