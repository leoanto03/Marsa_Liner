'use strict';
app.controller('stackusageCaCrCtrl', function($scope, $rootScope, $stateParams, $state, $http, logger, $log, ngDialog, $modal, $location, $timeout, $filter, utilsService, validationService, toaster) {

    $scope.stackCa = {
        stackUsageId : '',
        customer : '',
        voyage : '',
        pol : '',
        pod : '',
        fpod : '',
        dischargeDt : '',
        disLoadId : '',
        reason : '',
    }
    $scope.stackCorrectionList = [];
    $scope.mloList = [];
    $scope.portList = [];
    $scope.payerList = [];
    $scope.requestCa =true;
    
    $scope.stuid = $stateParams.stackUsageIdsp;
    $scope.stackCAMtdsp = $stateParams.stackCAMtdsp;
    if ($scope.stackCAMtdsp == 'CR') {
        ///////For request/////////
        $http.post('app/stackUsage/getCorrectionTDLList', $scope.stuid).success(function(datas) {
            $scope.stackCa = datas.stackUsageHdr;
            $scope.stackCorrectionList = datas.tdlCaList;
        }).error(function(data) {
            logger.logError("Please try again later!");
        });
    }else{
        $scope.requestCa=false;
        //////???For Approval////////
        $http.post('app/stackUsage/viewStCorrectionApprove', $scope.stuid).success(function(datas) {
            $scope.stackCa = datas.stackUsageHdr;
            $scope.stackCorrectionList = datas.tdlCaList;
        }).error(function(data) {
            logger.logError("Please try again later!");
        });
    }
    

    $http.get('app/commonUtility/getCustomerList').success(function(datas) {
        $scope.mloList = datas;
    }).error(function(data) {

    });
    
    $http.get('app/commonUtility/getPort').success(function(datas) {
        $scope.portList = datas.commonUtilityBean;
    }).error(function(data) {

    });
    
    $http.get('app/customer/getListOfDropdowns').success(function(datas) {
        $scope.payerList = datas.payerList;
    }).error(function(data) {

    });
    
    $scope.cancel = function() {
        $location.path("/stackusage/list");
    }

    $scope. correctionRequest= function() {
        if($scope.stackCa.reason!=undefined && $scope.stackCa.reason!=null && $scope.stackCa.reason!=''){
            var count=0;
            var alrtMsg="";
//            angular.forEach($scope.stackCorrectionList, function(value, key) {
            for(var i =0;i<$scope.stackCorrectionList.length;i++) {
                var value = $scope.stackCorrectionList[i];
                if (value.select == true) {
                    count = count + 1;
                }
                if(value.subTdlCaList.length>0 ){
                    if(value.subTdlCaList[0].container_no==undefined||value.subTdlCaList[0].container_no==null || value.subTdlCaList[0].container_no==''){
                        alrtMsg="Container no. mandatory";
                        break;
                    }
                    if(value.subTdlCaList[0].check_digit==undefined||value.subTdlCaList[0].check_digit==null || value.subTdlCaList[0].check_digit==''){
                        alrtMsg="Check Digit mandatory";
                        break;
                    }
                    if(value.subTdlCaList[0].iso_code==undefined||value.subTdlCaList[0].iso_code==null || value.subTdlCaList[0].iso_code==''){
                        alrtMsg="ISO Code mandatory";
                        break;
                    }
                    if(value.subTdlCaList[0].rotation_number==undefined||value.subTdlCaList[0].rotation_number==null || value.subTdlCaList[0].rotation_number==''){
                        alrtMsg="Rotation No. mandatory";
                        break;
                    }
                    if(value.subTdlCaList[0].line_code==undefined||value.subTdlCaList[0].line_code==null || value.subTdlCaList[0].line_code==''){
                        alrtMsg="Line Code mandatory";
                        break;
                    }
                    if(value.subTdlCaList[0].stackusgtype==undefined||value.subTdlCaList[0].stackusgtype==null || value.subTdlCaList[0].stackusgtype==''){
                        alrtMsg="Stack Usage Type mandatory";
                        break;
                    }
                    if(value.subTdlCaList[0].designation==undefined||value.subTdlCaList[0].designation==null || value.subTdlCaList[0].designation==''){
                        alrtMsg="Designation mandatory";
                        break;
                    }
                    if(value.subTdlCaList[0].mloId==undefined||value.subTdlCaList[0].mloId==null || value.subTdlCaList[0].mloId==''){
                        alrtMsg="MLO mandatory";
                        break;
                    }
                    if(value.subTdlCaList[0].origin_port==undefined||value.subTdlCaList[0].origin_port==null || value.subTdlCaList[0].origin_port==''){
                        alrtMsg="Origin mandatory";
                        break;
                    }
                    if(value.subTdlCaList[0].load_port==undefined||value.subTdlCaList[0].load_port==null || value.subTdlCaList[0].load_port==''){
                        alrtMsg="Load mandatory";
                        break;
                    }
                    if(value.subTdlCaList[0].pot1==undefined||value.subTdlCaList[0].pot1==null || value.subTdlCaList[0].pot1==''){
                        alrtMsg="Pot1 mandatory";
                        break;
                    }
                    if(value.subTdlCaList[0].distination_port==undefined||value.subTdlCaList[0].distination_port==null || value.subTdlCaList[0].distination_port==''){
                        alrtMsg="Destination mandatory";
                        break;
                    }
                }
            };
            if(count>0){
                if(alrtMsg==""){
                    var rsobj = {
                            'stackUsageHdr' :  $scope.stackCa,
                                'tdlCaList' : $scope.stackCorrectionList
                    }
                    $http.post('app/stackUsage/stckCorrectionRequest', rsobj).success(function(datas) {
                        if(datas.success){
                            logger.logSuccess("Correction Requested Successfully!");
                            $scope.cancel();
                        }else{
                            logger.logError("Request Failed!");
                        }
                    }).error(function(data) {
                        logger.logError("Please try again later!");
                    });
                }else{
                    logger.logError(alrtMsg);
                }
            }else{
                logger.logError("Please select atleast one container to proceed with changes")
            }
        }else{
            logger.logError("Reason Required!");
        }
    }
    
    $scope.checkfield= function(stackusgtype) { 
        if(stackusgtype=='NOT LANDED CONTAINERS')
            {
             logger.logError("Please Select BillType for No Rebil Required");
              $scope.stackCa.billtype='';
            }
        }
    
    $scope. correctionApprove= function() {
        if($scope.stackCa.reason!=undefined && $scope.stackCa.reason!=null && $scope.stackCa.reason!=''){
            var rsobj = {
                    'stackUsageHdr' :  $scope.stackCa,
                        'tdlCaList' : $scope.stackCorrectionList
            }
            $http.post('app/stackUsage/stckCorrectionApprove', rsobj).success(function(datas) {
                if(datas.success){
                    logger.logSuccess("Correction Approved Successfully!");
                    $scope.cancel();
                }else{
                    logger.logError("Approve Failed!");
                }
            }).error(function(data) {
                logger.logError("Please try again later!");
            });
        }else{
            logger.logError("Reason Required!");
        }
    }
    
    $scope. correctionReject= function() {
        if($scope.stackCa.reason!=undefined && $scope.stackCa.reason!=null && $scope.stackCa.reason!=''){
        var rsobj = {
                'stackUsageHdr' :  $scope.stackCa,
                    'tdlCaList' : $scope.stackCorrectionList
        }
        $http.post('app/stackUsage/stckCorrectionReject', rsobj).success(function(datas) {
            if(datas.success){
                logger.logSuccess("Correction Rejected !");
                $scope.cancel();
            }else{
                logger.logError("Rejecttion Failed!");
            }
        }).error(function(data) {
            logger.logError("Please try again later!");
        });
    }else{
        logger.logError("Reason Required!");
    }
}
    
    $scope.deleteSubList = function(headIndex,subIndex){
        $scope.stackCorrectionList[headIndex].subTdlCaList.splice(subIndex,1)
    }
    
});
