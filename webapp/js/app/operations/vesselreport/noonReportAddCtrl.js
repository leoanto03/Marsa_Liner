'use strict';
app.factory('ARRIVALREPORTADD', function($http, $q, logger) {
    var ARRIVALREPORTADD = new Object();
    ARRIVALREPORTADD.add = function(arrivalReport) {
        var arrivalReportData = $q.defer();
        $http.post('app/operations/arrivalreport/add',arrivalReport).success(function(arrivalReportResultBean) {
            if(arrivalReportResultBean.success == true){
                arrivalReportData.resolve(arrivalReportResultBean);
            }else{
                if(arrivalReportResultBean.message == ''){
                    //logger.logError("Error Please Try Again");
                }else{
                    logger.logError(arrivalReportResultBean.message);
                }
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return arrivalReportData.promise
    }
    ARRIVALREPORTADD.checkExist = function(arrivalReport) {
        var arrivalReportData = $q.defer();
        var arrivalReportList;
        $http.post('app/operations/arrivalreport/checkAlreadyExist',arrivalReport).success(function(arrivalReportResultBean) {
            arrivalReportList = arrivalReportResultBean;
                arrivalReportData.resolve(arrivalReportList);
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
        return arrivalReportData.promise
    }
    return ARRIVALREPORTADD;
});
app.controller('noonReportAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,sharedProperties,$state,ARRIVALREPORTADD,validationService,toaster,$controller)
        {
    $scope.doubleClickCheck= false;
    $scope.arrivalReport = {
        "vesselCode" : '',
        "vesselName" : '',
        "voyageId" : '',
        "port" : '',
        "portCode" : '',
        "arrivalId" : '',
        "vesselFlag" : '',
        "callSign" :'',
        "harbourDate" : '',
        "pilotStationDate" :'',
        "anchoredDate" :'',
        "anchoredAwayDate" :'',
        "pilotOnBoardDate" :'',
        "pilotAway" :'',
        "birthedOnDate":'',
        "birthNo" :'',
        "noOfTugs":'',
        "forward":'',
        "after":'',
        "expectDepartDate":'',
        "berthingDelay":'',
        "comments":'',
        "tugBirthTime":'',
        "tug1Hour" : '',
        "tug1Min" : '',
        "tug2Hour" : '',
        "tug2Min" : '',
        "tug3Hour" : '',
        "tug3Min" : '',
        "tug4Hour" : '',
        "tug4Min" : '',
        "tug1hp" : '',
        "tug2hp" : '',
        "tug3hp" : '',
        "tug4hp" : '',
        "holiday" : '',
        "bunkerTypeList":[],
        "pilotHrs" :'',
        "company" :'',
        "tugOvertime" :'NO'
    };
    $scope.isEdit=false;
    $scope.viewDisable=true;
    $scope.hourList = [];
    $scope.minuteList = [];
    $scope.berthNumberList = [];
    $scope.isFOApproved = false;
    $scope.isGOApproved = false;
    $scope.saveClick=false;
    $scope.dateCheck=false;
    $scope.showcomments = false;
    
    var noonReportId = $location.search().noonReportId;
    if(noonReportId == undefined){
        $scope.arrivalReport.vesselCode = $location.search().vesselCode;
        $scope.arrivalReport.voyageId = $location.search().voyageId;
        $scope.arrivalReport.port = $location.search().port;
        var bunkerContainerList = ARRIVALREPORTADD.add($scope.arrivalReport);
        var bunkerContainer = new Object();
        bunkerContainerList.then(function(data){
            if(data.success == true){
                bunkerContainerList = data;
                $scope.bunkerTypeList = bunkerContainerList.bunkerTypeList;
                $scope.containerList = bunkerContainerList.containerList;
                $scope.arrivalReport = bunkerContainerList.arrivalReportBean;
                $scope.hourList = bunkerContainerList.hoursList;
                $scope.minuteList = bunkerContainerList.minuteList;
                $scope.berthNumberList = bunkerContainerList.berthNumberList;
                for(var index in $scope.bunkerTypeList){
                    if($scope.bunkerTypeList[index].bunkerId == 'BT001'){
                        $scope.bunkerTypeList[index].quantityRate = $scope.arrivalReport.prevDeptQuantity;
                        break;
                    }
                }
            }
        });
        $scope.isEdit=false;
    }else{
        $http.post('app/operations/noonreport/edit',noonReportId).success(function(resultBean) {
            if (resultBean.success == false) {
                
            } else {
                $scope.arrivalReport = resultBean.noonReportBean;                
                $scope.isEdit=true;
                if($scope.arrivalReport.goStatus == 'A'){
                    $scope.isGOApproved = true;
                  }
                if($scope.arrivalReport.foStatus == 'A'){
                      $scope.isFOApproved = true;
                }
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }

    $scope.cancel = function(){
       $state.go('app.operations.vesselreport.noonreport');
    };
        
});

