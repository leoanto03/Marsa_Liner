'use strict';
app.factory('ARRIVALREPORT', function($http, $q, logger) {
    var ARRIVALREPORT = new Object();
    ARRIVALREPORT.getVesselList = function(i) {
        var vesselData = $q.defer();
        var vesselList;
        $http.post('app/operations/arrivalcorrectionreport/vesselList').success(function(arrivalReportResultBean) {
            vesselList = arrivalReportResultBean.vesselList;
            if(arrivalReportResultBean.message == "success"){
                vesselData.resolve(vesselList);
            }else{
                //logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
        return vesselData.promise
    }
    ARRIVALREPORT.getVoyageList = function(arrivalReport) {
        var voyageData = $q.defer();
        var voyageList;
        $http.get('app/commonUtility/voyageList?vesselCode='+arrivalReport.vesselCode).success(function(arrivalReportResultBean) {
            voyageList = arrivalReportResultBean;
            //if(arrivalReportResultBean.message == "success"){
                voyageData.resolve(voyageList);
            /*}else{
                logger.logError("Error Please Try Again");
            }*/
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
        return voyageData.promise
    }
    ARRIVALREPORT.getPortList = function(arrivalReport) {
        var portData = $q.defer();
        var portList;
        $http.post('app/operations/arrivalcorrectionreport/portList',arrivalReport).success(function(arrivalReportResultBean) {
            portList = arrivalReportResultBean.portList;
            if(arrivalReportResultBean.message == "success"){
                portData.resolve(portList);
            }else{
                //logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
           // logger.logError("Error Please Try Again");
        });
        return portData.promise
    }
    ARRIVALREPORT.getArrivalReportList = function(arrivalReport) {
        var arrivalReportData = $q.defer();
        var arrivalReportList;
        $http.post('app/operations/arrivalcorrectionreport/arrivalReportList',arrivalReport).success(function(arrivalReportResultBean) {
            arrivalReportList = arrivalReportResultBean.arrivalReportList;
            if(arrivalReportResultBean.message == "success"){
                arrivalReportData.resolve(arrivalReportList);
            }else{
                //logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
        
        return arrivalReportData.promise
    }
    ARRIVALREPORT.checkExist = function(arrivalReport) {
        var arrivalReportData = $q.defer();
        var arrivalReportList;
        $http.post('app/operations/arrivalcorrectionreport/checkAlreadyExist',arrivalReport).success(function(arrivalReportResultBean) {
            arrivalReportList = arrivalReportResultBean;
                arrivalReportData.resolve(arrivalReportList);
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
        return arrivalReportData.promise
    }
    return ARRIVALREPORT;
});

app.controller('arrivalCorrectionReportListCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,ARRIVALREPORT,$state,sharedProperties,VesselArrivalSearchService) {
  
   /* var obj = $rootScope.messageHeadrList;
   if (obj !== undefined) {
        localStorage.setItem('vesselArrivalObj', JSON.stringify(obj));
        var list = $rootScope.messageHeadrList;
    } else {
        var retrievedObject = localStorage.getItem('vesselArrivalObj');
        console.log(JSON.parse(retrievedObject));
        var list = JSON.parse(retrievedObject);
        ARRIVALREPORT.getArrivalReportList(list);
    }

    */
   $scope.value = 'vessel'
    $scope.voyageList = [];
    $scope.vesselList = [];
    $scope.portList = [];
    $scope.arrivalReportList = [];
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
            "pilotOnBoardDate" :'',
            "birthedOnDate":'',
            "birthNo" :'',
            "noOfTugs":'',
            "forward":'',
            "after":'',
            "expectDepartDate":'',
            "berthingDelay":'',
            "comments":'',
            "tugBirthTime":'',
            "isEdit":false,
            "bunkerTypeList":[],
            "correctionId" :'',
            "fromDate":'',
            "toDate":''
        };
    $scope.itemsByPage = 150;
    
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    
    $scope.tempList = ARRIVALREPORT.getVesselList();
    
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
     $scope.tempList.then(function(data){
         $scope.vesselList = data;
     });
     $scope.$watch('arrivalReport.vesselCode', function(newValue, oldValue) {
      //   $scope.arrivalReport.voyageId = ''
      //   $scope.arrivalReport.port = ''
         $scope.voyageList = [];
         $scope.portList = [];
         if(newValue != ''){
             $scope.getVoyageList();
         }
     });
     $scope.getVoyageList = function(){
         $scope.tempList = ARRIVALREPORT.getVoyageList($scope.arrivalReport);
         $scope.tempList.then(function(data){
             $scope.voyageList = data;
         });
         
     };
     $scope.$watch('arrivalReport.voyageId', function(newValue, oldValue) {
    //     $scope.arrivalReport.port = '';
         $scope.portList = [];
         if(newValue != ''){
             $scope.getPortList();
         }
     });
     $scope.getPortList = function(){
         $scope.tempList = ARRIVALREPORT.getPortList($scope.arrivalReport);
         $scope.tempList.then(function(data){
             $scope.portList = data;
         });
     };
     
    
     
     $rootScope.$on('$stateChangeStart', 
             function(event, toState, toParams, fromState, fromParams){ 
         console.log("from state");
                 console.log(fromState);
                 console.log(toState);
                 if(toState.url=="/operations/vesselreport/arrivalreport/edit"||fromState.url=="/operations/vesselreport/arrivalreport/edit"
                     || fromState.url=="/operations/vesselreport/arrivalreport/view" || toState.url=="/operations/vesselreport/arrivalreport/view"){
                     console.log("loscal if");
                 
                    
                 }else{
                     console.log("else local");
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
                             "pilotOnBoardDate" :'',
                             "birthedOnDate":'',
                             "birthNo" :'',
                             "noOfTugs":'',
                             "forward":'',
                             "after":'',
                             "expectDepartDate":'',
                             "berthingDelay":'',
                             "comments":'',
                             "tugBirthTime":'',
                             "isEdit":false,
                             "bunkerTypeList":[]
                         };
                     VesselArrivalSearchService.setObject($scope.arrivalReport);
                 }
             })
     
     $scope.getArrivalReportList = function(){
         
       
     /*    if($scope.arrivalReport.vesselCode==''){
             var retrievedObject = localStorage.getItem('vesselArrivalObj');
             if(retrievedObject!=undefined){
                 console.log(JSON.parse(retrievedObject));
                 $scope.arrivalReport = JSON.parse(retrievedObject);
             }else{
                 localStorage.setItem('vesselArrivalObj', JSON.stringify(obj));
                 var list = $rootScope.messageHeadrList;
             }
         }*/
         
        /* var retrievedObject =$scope.arrivalReport;
         if($scope.arrivalReport.vesselCode !== ""){
             $rootScope.objHeaderList=$scope.arrivalReport;
             localStorage.setItem('listObj1', JSON.stringify($rootScope.objHeaderList));
              retrievedObject = localStorage.getItem('listObj1');
         }else if($rootScope.objHeaderList != undefined){
              retrievedObject = localStorage.getItem('listObj1');
         }
*/
         var obj=VesselArrivalSearchService.getObject();
         console.log("SEarch service");
         
         console.log(obj);
         if(obj.vesselCode!=''){
             $scope.arrivalReport=obj;
         }else{
             VesselArrivalSearchService.setObject($scope.arrivalReport);
         }
         
       
         $scope.arrivalReportList = ARRIVALREPORT.getArrivalReportList($scope.arrivalReport);
        
         $scope.arrivalReportList.then(function(data){
             $scope.arrivalReportList = data;
             
             angular.forEach($scope.arrivalReportList, function(row, index) {
                 if ($scope.arrivalReportList[index].crcount >0)
                 {
                     $scope.arrivalReportList[index].crReq = true;
                 }
             else
                 {
                     $scope.arrivalReportList[index].crReq = false;
                 }
             });
             
            console.log($scope.arrivalReportList);
             $scope.rowCollection = [];
                 $scope.rowCollection = $scope.rowCollection.concat(data);
         });
     };
     
     
     $scope.resetTdrMlo = function(){
        $scope.arrivalReport.vesselCode = '';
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
                "pilotOnBoardDate" :'',
                "birthedOnDate":'',
                "birthNo" :'',
                "noOfTugs":'',
                "forward":'',
                "after":'',
                "expectDepartDate":'',
                "berthingDelay":'',
                "comments":'',
                "tugBirthTime":'',
                "isEdit":false,
                "bunkerTypeList":[],
                "correctionId" :'',
                "fromDate":'',
                "toDate":''
            };
        VesselArrivalSearchService.setObject($scope.arrivalReport);
        $scope.getArrivalReportList();
     };
     
     $scope.getArrivalReportList();
     $scope.add = function(){
         if($scope.arrivalReport.vesselCode == null || $scope.arrivalReport.vesselCode == ''){
             logger.logError("Please Select Vessel Name");
         }else if($scope.arrivalReport.voyageId == null || $scope.arrivalReport.voyageId == ''){
             logger.logError("Please Select Voyage Id");
         }else if($scope.arrivalReport.port == null || $scope.arrivalReport.port == ''){
             logger.logError("Please Select Port");
         }else{
             var resultBean = ARRIVALREPORT.checkExist($scope.arrivalReport);
             resultBean.then(function(data){
                 if(data.success == true){
                     $location.url('/operations/vesselreport/arrivalreport/add?vesselCode='+$scope.arrivalReport.vesselCode+'&voyageId='+$scope.arrivalReport.voyageId+'&port='+$scope.arrivalReport.port);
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
     
     $rootScope.uploadArrivalReport =function(){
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
                     url : "app/operations/arrivalreport/uploadfile",
                     data : frmData,
                     contentType: false,
                     processData: false,
                     success : function(result) {
                         if(result.success==true){
                             $scope.getArrivalReportList();
                             logger.logSuccess('Excel File Uploaded Successfully!');
                         }else{
                             logger.logError(result.message);    
                         }
                         
                         }
                    
                 });
             }
             
         }
     }
     
    /* $scope.helpVideo = function() {
         ngDialog.close();
         ngDialog.open({
             template : 'ArrivalReportHelpModal',
             scope : $scope,
             controller : $controller('FinalLoadingSummaryHelpCtrl', {
                 $scope : $scope
             })
         });
     };*/
     
     
     $scope.buttonvisible = false;

         $scope.deleteRow = function(arrivalReportId, index, eStatus) {
             debugger;
             $http.post('app/operations/arrivalcorrectionreport/checkEstimateApproved',arrivalReportId).success(function(arrivalReportResultBean) {
                 if(arrivalReportResultBean.success == true ){
                     if(arrivalReportResultBean.estatus == 'A'){
                         $scope.buttonvisible = true;
                         logger.logError("Delete operation is restricted,Since the Estimation for this Port is already approved and also the Voyage is Closed.");
                      }else{
                          ngDialog.openConfirm().then(function() {
                              var myURL = 'app/operations/arrivalreport/delete';
                              $http({
                                  method : 'post',
                                  url : myURL,
                                  data : arrivalReportId,
                              }).success(function(data) {
                                  if (data.success == true) {
                                      $scope.displayedCollection.splice(index, 1);
                                      logger.logSuccess("Vessel Arrival Report deleted successfully");
                                  } else {
                                     // logger.logError("Please try again later.");
                                  }
                              }).error(function(data) {
                                 // logger.logSuccess("Please try again later.");
                              });
                          }, function(reason) {
                              console.log('Modal promise rejected. Reason: ', reason);
                          });
                      } 
                 } 
             }).error(function(data) {
                  logger.logError("Error Please Try Again");
             });
         };
       
        $scope.editRow = function(arrivalReportId, eStatus){
            debugger;
            $http.post('app/operations/arrivalcorrectionreport/checkEstimateApproved',arrivalReportId).success(function(arrivalReportResultBean) {
                if(arrivalReportResultBean.success == true ){
                    if(arrivalReportResultBean.estatus == 'A'){
                        logger.logError("Edit operation is restricted,Since the Estimation for this Port is already approved and also the Voyage is Closed.");
                     }else{
                         $location.url('/operations/vesselreport/arrivalreport/edit?arrivalReportId='+arrivalReportId);
                     } 
                }else{
                    $location.url('/operations/vesselreport/arrivalreport/edit?arrivalReportId='+arrivalReportId);
                }
            }).error(function(data) {
                 logger.logError("Error Please Try Again");
            });
        }
        
        $scope.view = function(arrivalReportId){
            $location.url('/operations/vesselreport/arrivalCorrectionReport/view?arrivalReportId='+arrivalReportId);

            /*$http.post('app/operations/arrivalcorrectionreport/checkcorrectionrequest',arrivalReportId).success(function(data) {
                if(data == true)
                    {
                    $scope.crReq = true;
                    $location.url('/operations/vesselreport/arrivalCorrectionReport/view?arrivalReportId='+arrivalReportId);
                    }
                else
                    {
                    logger.logError("Estimates Approved but there is no vessel arrival correction request for selected Id " + arrivalReportId );

                    }
            });
            */
            
        }
      
        $scope.getArrivalReportCR = function(arrivalReportId){
            
            $location.url('/operations/vesselreport/arrivalreport/addCR?arrivalReportId='+arrivalReportId);
                    

        }
});

