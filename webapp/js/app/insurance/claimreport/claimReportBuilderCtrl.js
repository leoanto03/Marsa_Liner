'use strict';
app.controller('ClaimReportBuilderCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog,
        $modal, utilsService, sharedProperties, $state, $stateParams, validationService, toaster,$filter) {

    $scope.clubList = [];
    $scope.vesselList = [];
    $scope.statuslist = [];
    $scope.claimHeaderList = [];
    
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $scope.insClaimsModelData = {
            insClaimRefNo:'',clubCode:'',vesselCode:'',totalLoss:'',clubReimbursement:'', simatechLoss:'',incidentDate:'',
            statusCode:'',claimsDesc:'',remarks:'', finYear:'',
            claimstables: []
    };
    $scope.reportBuilder={
            clubCode:'',
            finYear:'',
            headerList:[],
    }
    $scope.isUpdate = false;
    $scope.insClaimBean = {
        insClaimRefId : 0
    };
    
    //$scope.finYearList = [2015,2016,2017];
    
    /*$scope.finYearList = [ {"id" : "2016","text" : "2016"},{"id" : "2015","text" : "2015"},{"id" : "2014","text" : "2014"},
                           {"id" : "2013","text" : "2013"},{"id" : "2012","text" : "2012"},{"id" : "2011","text" : "2011"},
                           {"id" : "2010","text" : "2010"}];*/
     $scope.finYearList=[];
    var d = new Date();
    var n = d.getFullYear();
    for(var i=2015;i<=n+3;i++){
        var year={"id" : i,"text" : i};
        $scope.finYearList.push(year);
    }

    $scope.getData = function() {
        if($scope.insClaimBean.insClaimRefId==0){
            $http.get('app/insclaim/get/' + $scope.insClaimBean.insClaimRefId).success(function(data) {
                if (data.success) {
                    $scope.clubList = data.lClubBean;
                    /*$scope.finYearList = data.insFinYearBean;*/
                    
                    angular.forEach($scope.finYearList, function(key,index){
                        $scope.currentYear = new Date().getFullYear();
                        if(key.id==$scope.currentYear){
                            $scope.insClaimsModelData.finYear=key.id;
                        }
                    })
                }
            }).error(function(data) {
            });
        }
    };

    $scope.getData();
    
    $scope.getClaimHeaderList=function(){
        $http.get('app/insclaim/getInsClaimHeaderList?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.claimHeaderList  = datas.claimHeaderList;
            console.log($scope.claimHeaderList);
        }).error(function(data) {
        });
    }
    $scope.getClaimHeaderList();
    
    
    $scope.selectedVisibility = [];
    $scope.getSelectedColumn = function(index) {
        var value = $scope.claimHeaderList.indexOf(index);
        var indexExsists = $scope.selectedVisibility.indexOf(index);
        if (indexExsists == -1) {
            $scope.selectedVisibility.push(value);
        }
     
    };
    
    
    $scope.onDropComplete = function(index, obj, evt) {
        var otherIndex = $scope.claimHeaderList.indexOf(obj);
        if (index != undefined &&  otherIndex>-1) {
            $scope.claimHeaderList.splice(otherIndex, 1);            
            $scope.claimHeaderList.splice(index, 0, obj);
        }
        else if (index = "undefined" && otherIndex>-1) {
            $scope.claimHeaderList.splice(otherIndex, 1);
            $scope.claimHeaderList.splice($scope.claimHeaderList.length, 0, obj);
        }
    };
    
    
    $scope.viewReport = function() {
        $scope.reportBuilder.finYear= $scope.insClaimsModelData.finYear;
        $scope.reportBuilder.clubCode= $scope.insClaimsModelData.clubCode;
        
        if($scope.reportBuilder.finYear=='' || $scope.reportBuilder.finYear==null){
            logger.logError("Please Select Financial Year...!");
        }else{
                var headerSelectedList= $filter('filter')($scope.claimHeaderList, { visible: true}, true);
                $scope.reportBuilder.headerList=headerSelectedList;
               
                console.log($scope.reportBuilder);
                $http.post('app/insclaim/viewClaimReport', $scope.reportBuilder).success(function(datas) {
                    console.log("datas.lClaimReportBuilderBean:::::::::::::::::::::::GET_FINAL_DATA:::::::");
                    console.log(datas.lClaimReportBuilderBean);
                    if(datas.success==true && datas.lClaimReportBuilderBean.length>0){
                        $scope.rowCollection = datas.lClaimReportBuilderBean;
                    }else{
                        $scope.rowCollection =[];
                        logger.logError("No Records Found!...");
                    }
                }).error(function(data) {
        
                });
        }
             
    };
   
});
