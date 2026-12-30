'use strict';
app.factory('DEPARTUREREPORT', function($http, $q, logger) {
    var DEPARTUREREPORT = new Object();
    DEPARTUREREPORT.getVesselList = function(i) {
        var vesselData = $q.defer();
        var vesselList;
        $http.post('app/operations/departurecorrectionreport/vesselList').success(function(departureReportResultBean) {
            vesselList = departureReportResultBean.vesselList;
            if(departureReportResultBean.message == "success"){
                vesselData.resolve(vesselList);
            }else{
               // logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
           // logger.logError("Error Please Try Again");
        });
        return vesselData.promise
    }
    DEPARTUREREPORT.getVoyageList = function(departureReport) {
        var voyageData = $q.defer();
        var voyageList;
        $http.get('app/commonUtility/voyageList?vesselCode='+departureReport.vesselCode).success(function(departureReportResultBean) {
            voyageList = departureReportResultBean;
           // if(departureReportResultBean.message == "success"){
                voyageData.resolve(voyageList);
           /* }else{
                logger.logError("Error Please Try Again");
            }*/
        }).error(function(data) {
           // logger.logError("Error Please Try Again");
        });
        return voyageData.promise
    }
    DEPARTUREREPORT.getPortList = function(departureReport) {
        var portData = $q.defer();
        var portList;
        $http.post('app/operations/departurecorrectionreport/portList',departureReport).success(function(departureReportResultBean) {
            portList = departureReportResultBean.portList;
            if(departureReportResultBean.message == "success"){
                portData.resolve(portList);
            }else{
                //logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
        return portData.promise
    }
    DEPARTUREREPORT.getDepartureReportList = function(departureReport) {
        var departureReportData = $q.defer();
        var departureReportList;
        $http.post('app/operations/departurecorrectionreport/departureReportList',departureReport).success(function(departureReportResultBean) {
            departureReportList = departureReportResultBean.departureReportList;
            if(departureReportResultBean.message == "success"){
                departureReportData.resolve(departureReportList);
            }else{
              //  logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
           // logger.logError("Error Please Try Again");
        });
        return departureReportData.promise
    }
    DEPARTUREREPORT.add = function(departureReport) {
        var departureReportData = $q.defer();
        $http.post('app/operations/departurecorrectionreport/add',departureReport).success(function(departureReportResultBean) {
            if(departureReportResultBean.success == true){
                departureReportData.resolve(departureReportResultBean);
            }else{
                if(departureReportResultBean.message == ''){
                   // logger.logError("Error Please Try Again");
                }else{
                    logger.logError(departureReportResultBean.message);
                }
            }
        }).error(function(data) {
           // logger.logError("Error Please Try Again");
        });
        return departureReportData.promise
    }
    DEPARTUREREPORT.checkExist = function(departureReport) {
        var departureReportData = $q.defer();
        var departureReportList;
        $http.post('app/operations/departurecorrectionreport/checkAlreadyExist',departureReport).success(function(departureReportResultBean) {
            departureReportList = departureReportResultBean;
            departureReportData.resolve(departureReportList);
        }).error(function(data) {
           // logger.logError("Error Please Try Again");
        });
        return departureReportData.promise
    }
    return DEPARTUREREPORT;
});
app.controller('departureCorrectionReportListCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,DEPARTUREREPORT,$state,sharedProperties,VesselDepatureSearchService) {
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.portList = [];
    $scope.departureReportList = [];
    $scope.departureReport = {
            "vesselCode" : '',
            "vesselName" : '',
            "voyageId" : '',
            "port" : '',
            "portCode" : ''
        };
    $scope.itemsByPage = 150;
    
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.vesselObj = '';

    $scope.tempList = DEPARTUREREPORT.getVesselList();
    
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
   
     $scope.tempList.then(function(data){
         $scope.vesselList = data;
     });
     $scope.$watch('departureReport.vesselCode', function(newValue, oldValue) {
       //  $scope.departureReport.voyageId = ''
      //   $scope.departureReport.port = ''
         $scope.voyageList = [];
         $scope.portList = [];
         if(newValue != ''){
             $scope.getVoyageList();
         }
         $scope.departureReport.vesselName = $scope.vesselObj.text;
     });
     
     
     
     $scope.getVoyageList = function(){
         $scope.tempList = DEPARTUREREPORT.getVoyageList($scope.departureReport);
         $scope.tempList.then(function(data){
             $scope.voyageList = data;
         });
         
     };
     $scope.$watch('departureReport.voyageId', function(newValue, oldValue) {
       //  $scope.departureReport.port = '';
         $scope.portList = [];
         if(newValue != ''){
             $scope.getPortList();
         }
     });
     $scope.getPortList = function(){
         $scope.tempList = DEPARTUREREPORT.getPortList($scope.departureReport);
         $scope.tempList.then(function(data){
             $scope.portList = data;
         });
         
     };
     $rootScope.$on('$stateChangeStart', 
             function(event, toState, toParams, fromState, fromParams){ 
         console.log("from state");
                 console.log(fromState);
                 console.log(toState);
                 if(toState.url=="/operations/vesselreport/departureCorrectionReport/edit"||fromState.url=="/operations/vesselreport/departureCorrectionReport/edit"
                     || fromState.url=="/operations/vesselreport/departureCorrectionReport/view" || toState.url=="/operations/vesselreport/departureCorrectionReport/view"
                         || toState.url=="/operations/vesselreport/departureCorrectionReport/addCR"||fromState.url=="/operations/vesselreport/departureCorrectionReport/addCR"){
                     console.log("loscal if");
                 
                     $scope.departureReport = localStorage.getItem('listObj');
                 }else{
                     console.log("else local");
                     $scope.departureReport = {
                             "vesselCode" : '',
                             "vesselName" : '',
                             "voyageId" : '',
                             "port" : '',
                             "portCode" : ''
                         };
                     VesselDepatureSearchService.setObject($scope.departureReport);
                 }
             })
     $scope.getDepartureReportList = function(){
        /* var retrievedObject =$scope.departureReport;
         if($scope.departureReport.vesselCode !== ""){
             $rootScope.objHeaderList=$scope.departureReport;
             localStorage.setItem('listObj', JSON.stringify($rootScope.objHeaderList));
              retrievedObject = localStorage.getItem('listObj');
         }else if($rootScope.objHeaderList != undefined){
              retrievedObject = localStorage.getItem('listObj');
         }
*/
         
         var obj=VesselDepatureSearchService.getObject();
         console.log("SEarch service");
         
         console.log(obj);
         if(obj.vesselCode!=''){
             $scope.departureReport=obj;
         }else{
             VesselDepatureSearchService.setObject($scope.departureReport);
         }
       
                 
         $scope.departureReportList = DEPARTUREREPORT.getDepartureReportList($scope.departureReport);
         $scope.departureReportList.then(function(data){
             $scope.departureReportList = data;
             $scope.rowCollection = [];
             $scope.rowCollection = $scope.rowCollection.concat(data);
             console.log($scope.rowCollection.length)
         });
     };
     
     $scope.resetTdrMlo = function(){
         $scope.departureReport.vesselCode = '';
         $scope.departureReport = {
                 "vesselCode" : '',
                 "vesselName" : '',
                 "voyageId" : '',
                 "port" : '',
                 "portCode" : ''
             };
         VesselDepatureSearchService.setObject($scope.departureReport);
         $scope.getDepartureReportList();
     };
     
     $scope.getDepartureReportList();
     
     $scope.add = function(){
         if($scope.departureReport.vesselCode == null || $scope.departureReport.vesselCode == ''){
             logger.logError("Please Select Vessel Name");
         }else if($scope.departureReport.voyageId == null || $scope.departureReport.voyageId == ''){
             logger.logError("Please Select Voyage Id");
         }else if($scope.departureReport.port == null || $scope.departureReport.port == ''){
             logger.logError("Please Select Port");
         }else{
             var resultBean = DEPARTUREREPORT.checkExist($scope.departureReport);
             resultBean.then(function(data){
                 if(data.success == true){
                     $location.url('/operations/vesselreport/departureCorrectionReport/add?vesselCode='+$scope.departureReport.vesselCode+'&voyageId='+$scope.departureReport.voyageId+'&port='+$scope.departureReport.port);
                 }else{
                     logger.logError(data.message);
                 }
             });
         }
     };
     
     
     
     $scope.fileUpload=function(){
         ngDialog.close();
         ngDialog.open({
             template : 'fileModal',
             scope :$scope
         });
     };
     
     $rootScope.uploadFile = function(element){
         $scope.excelfile = element.files[0];
     }
     
     $rootScope.closeFileDialog = function() {
         ngDialog.close();
      };
     
     $rootScope.uploadDepartureReport =function(){
         ngDialog.close();
         var excelfile=$scope.excelfile;
         var fileExtension= excelfile.name;
         var fName=[];
         fName=fileExtension.split(".");
         for(var i=0;i<fName.length;i++){
             if(fName[i] == "xls" || fName[i] == "xlsx"){
                 var frmData=new FormData();
                 frmData.append("file",excelfile);
                 $.ajax({
                     type : "POST",
                     url : "app/operations/departurecorrectionreport/uploadfile",
                     data : frmData,
                     contentType: false,
                     processData: false,
                     success : function(result) {
                         if(result.success){
                             $scope.getDepartureReportList();
                             logger.logSuccess(result.message);
                         }else{
                             logger.logError(result.message);    
                         }
                         
                         }
                    
                 });
             }
             
         }
     }
     
     $scope.buttonvisible = false;

         $scope.deleteRow = function(departureReportId, index, eStatus) {
             debugger;
             $http.post('app/operations/departurecorrectionreport/checkEstimateApproved',departureReportId).success(function(departureReportResultBean) {
                 if(departureReportResultBean.success == true ){
                     if(departureReportResultBean.estatus == 'A'){
                         $scope.buttonvisible = true;
                         logger.logError("Delete operation is restricted,Since the Estimation for this Port is already approved and also the Voyage is Closed.");
                      }else{
                          ngDialog.openConfirm().then(function() {
                              var myURL = 'app/operations/departurereport/delete';
                              $http({
                                  method : 'post',
                                  url : myURL,
                                  data : departureReportId,
                              }).success(function(data) {
                                  if (data.success == true) {
                                      $scope.displayedCollection.splice(index, 1);
                                      logger.logSuccess("Vessel Departure Report deleted successfully");
                                  } else {
                                     // logger.logError("Please try again later.");
                                  }
                              }).error(function(data) {
                                  //logger.logSuccess("Please try again later.");
                              });
                          }, function(reason) {
                              console.log('Modal promise rejected. Reason: ', reason);
                          });
                      } 
                 }else{
                     ngDialog.openConfirm().then(function() {
                         var myURL = 'app/operations/departurecorrectionreport/delete';
                         $http({
                             method : 'post',
                             url : myURL,
                             data : departureReportId,
                         }).success(function(data) {
                             if (data.success == true) {
                                 $scope.displayedCollection.splice(index, 1);
                                 logger.logSuccess("Vessel Departure Report deleted successfully");
                             } else {
                                // logger.logError("Please try again later.");
                             }
                         }).error(function(data) {
                             //logger.logSuccess("Please try again later.");
                         });
                     }, function(reason) {
                         console.log('Modal promise rejected. Reason: ', reason);
                     });
                 }
             }).error(function(data) {
                  logger.logError("Error Please Try Again");
             });
         };
       
        $scope.editRow = function(departureReportId, eStatus){
            debugger;
            $http.post('app/operations/departurecorrectionreport/checkEstimateApproved',departureReportId).success(function(departureReportResultBean) {
                if(departureReportResultBean.success == true ){
                    if(departureReportResultBean.estatus == 'A'){
                        logger.logError("Edit operation is restricted,Since the Estimation for this Port is already approved and also the Voyage is Closed.");
                     }else{
                         $location.url('/operations/vesselreport/departureCorrectionReport/edit?departureReportId='+departureReportId);
                     } 
                } 
            }).error(function(data) {
                 logger.logError("Error Please Try Again");
            });
          
        }
        
        $scope.view = function(departureReportId){
            $location.url('/operations/vesselreport/departureCorrectionReport/view?departureReportId='+departureReportId);
        }
        
        $scope.getDepartureReportCR = function(departureReportId){
            
            $location.url('/operations/vesselreport/departureCorrectionReport/addCR?departureReportId='+departureReportId);
                    

        }
});

