'use strict';
app.controller('voyageCreationCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal,validationService,toaster,
        $location, $filter, utilsService, $state, sharedProperties, $controller) {
    $scope.vesselList = [];
    $scope.serviceList = [];
    $scope.activityTypes = [];
   
    $scope.terminalList=[];
    var formCode = $('#form_code_id').val();
    $scope.vesselTypeList=[{id:'S',text:'Owned Vessel'},{id:'T',text:'Tparty Vessel'}]
        $scope.voyageHeader ={
      voyageId:'',
      vesselCode:'',
      activityCode:'',
      sectorId:'',
      activityeId:'',
      mloShortName:'',
      formCode:$('#form_code_id').val(),
      vesselType:''
    };
    $scope.reasonList=[{id:'Dry Dock',text:'Dry Dock'},
                       {id:'OFF Hire',text:'OFF Hire'},
                       {id:'Repair',text:'Repair'},
                       {id:'Voyage Cut',text:'Voyage Cut'},
                       {id:'Bunker Supply',text:'Bunker Supply'}]
    $scope.getHeaderList = function() {
        $http.post('voyage/planVoyage/voyageCreationHeaderList', $scope.voyageHeader).success(function(resultBean) {
            console.log(resultBean)
            $scope.vesselList = resultBean.allVesselList;
            $scope.activityTypes = resultBean.allActivityList;
            $scope.mloShortNameList=resultBean.mloShortNameList;
            $scope.serviceList = resultBean.allServiceList;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.$watch('voyageHeader.vesselType',function(newValue,oldValue){
        if(newValue != ''){
            $scope.getHeaderList();
        }else{
            $scope.voyageHeader.sectorId='';
        }
    });
   /* $scope.$watch('voyageHeader.vesselCode',function(newValue,oldValue){
        console.log($scope.voyageHeader)
        if(newValue != ''){
            $http.post('voyage/planVoyage/getServiceList',$scope.voyageHeader).success(function(resultBean){
                $scope.serviceList = resultBean.serviceList;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            $scope.voyageHeader.sectorId='';
        }
    });*/
    
    $scope.saveVoyage=function(){
        var objPlanVoyageData={
                planVoyageHeader : $scope.voyageHeader
        }
        var warningMsg='';var isValid=true;
        if($scope.voyageHeader.vesselType == null || $scope.voyageHeader.vesselType == '' ){
            warningMsg="<li>Please Select Vessel Type</li>"
                isValid=false;
        }else if($scope.voyageHeader.vesselCode == null || $scope.voyageHeader.vesselCode == '' ){
            warningMsg="<li>Please Select Vessel Name</li>"
                isValid=false;
        }else if($scope.voyageHeader.sectorId == null || $scope.voyageHeader.sectorId == '' ){
            warningMsg+="<li>Please Select Service Id</li>"
                isValid=false;
        }else if($scope.voyageHeader.voyageId == null || $scope.voyageHeader.voyageId == '' ){
            warningMsg+="<li>Please Enter Voyage</li>"
                isValid=false;
        }
        else if($scope.voyageHeader.activityCode == null || $scope.voyageHeader.activityCode == '' ){
            warningMsg+="<li>Please Select Activity Type</li>"
                isValid=false;
        }
        if(isValid){
        $http.post('voyage/planVoyage/saveVoyageCreation',objPlanVoyageData).success(function(data){
            console.log(data);
                if(data.success == true){
                    logger.logSuccess('Voyage Created Successfully.')
                    $scope.clear()
                }else{
                    logger.logError(data.message);
                }
                
               // $state.reload();
        }).error(function(data){
            logger.logError("Error Please Try Again");
        })
        }else{
            logger.logError(warningMsg)
        }
    }
    $scope.clear=function(){
        $scope.voyageHeader ={
                voyageId:'',
                vesselCode:'',
                activityCode:'',
                sectorId:'',
                activityeId:'',
                mloShortName:'',
                formCode:$('#form_code_id').val(),
                vesselType:''
              };
    }
  

});

