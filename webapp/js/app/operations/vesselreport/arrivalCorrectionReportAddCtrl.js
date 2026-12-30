'use strict';
app.factory('ARRIVALREPORTADD', function($http, $q, logger) {
    var ARRIVALREPORTADD = new Object();
    ARRIVALREPORTADD.add = function(arrivalReport) {
        var arrivalReportData = $q.defer();
        $http.post('app/operations/arrivalcorrectionreport/add',arrivalReport).success(function(arrivalReportResultBean) {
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
        $http.post('app/operations/arrivalcorrectionreport/checkAlreadyExist',arrivalReport).success(function(arrivalReportResultBean) {
            arrivalReportList = arrivalReportResultBean;
                arrivalReportData.resolve(arrivalReportList);
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
        return arrivalReportData.promise
    }
    return ARRIVALREPORTADD;
});
app.controller('arrivalCorrectionReportAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,sharedProperties,$state,ARRIVALREPORTADD,validationService,toaster) {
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
        "bunkerTypeList":[],
        "correctionList":[],
        "pilotHrs" :'',
        "company" :''
    };
    $scope.isEdit=false;
    $scope.crReq = false;
    $scope.viewDisable=true;
    $scope.hourList = [];
    $scope.minuteList = [];
    $scope.berthNumberList = [];
    $scope.isFOApproved = false;
    $scope.isGOApproved = false;
    $scope.saveClick=false;
    $scope.dateCheck=false;
    
    
    var arrivalReportId = $location.search().arrivalReportId;
    if(arrivalReportId == undefined){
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
				angular.forEach($scope.bunkerTypeList, function(bunkerType) {
					var url = 'app/operations/arrivalreport/getbunkerROBValues?bunkerTypeID=' + bunkerType.bunkerId;
					$http.post(url, $scope.arrivalReport).then(function(response) {
							bunkerType.quantityRate = response.data;
						}).catch(function(error) {
							console.error("Error retrieving bunker quantity: " + error);
						});
				});
                /*for(var index in $scope.bunkerTypeList){
                    if($scope.bunkerTypeList[index].bunkerId == 'BT001'){
                        $scope.bunkerTypeList[index].quantityRate = $scope.arrivalReport.prevDeptQuantity;
                        break;
                    }
                }*/
            }
        });
        $scope.isEdit=false;
    }else{
        
                $http.post('app/operations/arrivalcorrectionreport/edit',arrivalReportId).success(function(resultBean) {
            if (resultBean.success == false) {
                //logger.logError("Please try again later.");
            } else {
                $scope.bunkerTypeList = resultBean.arrivalReportBean.bunkerTypeList;
                $scope.containerList = resultBean.containerList;
                $scope.arrivalReport = resultBean.arrivalReportBean;
                $scope.arrivalReport1 =resultBean.arrivalReportBean.correctionList[0];

                $scope.hourList = resultBean.hoursList;
                $scope.minuteList = resultBean.minuteList;
                $scope.berthNumberList = resultBean.berthNumberList;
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
    $scope.checkArriavalExists = function(arrivalReportForm){
//        $('#add').attr('disabled',true);
        var resultBean = ARRIVALREPORTADD.checkExist($scope.arrivalReport);
        resultBean.then(function(data){
            if(data.success == true){
                $scope.save(arrivalReportForm);
            }else{
//                $('#add').attr('disabled',false);
                logger.logError(data.message);
            }
        });
    }
    $scope.$watch('[arrivalReport.harbourDate,arrivalReport.pilotAway]', function(newValue) {
        debugger;
       /* var startTime = moment('11:50:33 AM', 'h:mm:ss a');
        var endTime = moment('10:50:33 AM', 'h:mm:ss a');
        if(startTime.isBefore(endTime)) {
            console.log("Correct. Start Time is below End Time");   
           } else {
           console.log("Error. Start Time is more than End Time");
           }*/
        if (newValue != "") {
            if ($scope.arrivalReport.harbourDate != '' && $scope.arrivalReport.pilotAway != '') {
                var fromDateTime = $scope.arrivalReport.harbourDate;
                var toDateTime = $scope.arrivalReport.pilotAway;
               var  fDarray = fromDateTime.split(" ");
               var fromDate = fDarray[0];
//               var startTime = moment(fDarray[1] , 'h:mm' );
               var startTime =fDarray[1];
               
               var  tDarray = toDateTime.split(" ");
               var toDate = tDarray[0];
             //  var endTime = moment(tDarray[1] , 'h:mm');
               var endTime = tDarray[1];
               
               
               fromDate = fromDate.split("/");
               fromDate = fromDate[2]+","+ fromDate[1]+","+ fromDate[0];
               var fromDT = new Date(fromDate+" "+startTime);
               toDate = toDate.split("/");
                toDate = toDate[2]+","+ toDate[1]+","+ toDate[0];
                var toDT = new Date(toDate+" "+endTime);
                if(fromDT >= toDT)/* && (startTime.getTime() >= endTime.getTime()))*/ {
             /*  $scope.arrivalReport.harbourDate = '';*/
                    $scope.arrivalReport.pilotAway = '';
                    logger.logError("pilot Away  should be greater than Vessel Arrived Outer Harbour");
                }
            }
        }
    });
    $scope.save = function(arrivalReportForm){
//        $('#add').attr('disabled',true);
        $scope.arrivalReport['bunkerTypeList'] = $scope.bunkerTypeList;
        var flag = $scope.arrivalValidation();
        if(flag == true){
            if($scope.dateCheck==true){
            if (new validationService().checkFormValidity(arrivalReportForm)) {
                if(!moment($scope.arrivalReport.harbourDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                    logger.logError("Vessel Arrived Outer Harbour(EOSP) ON format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }else if(!moment($scope.arrivalReport.pilotStationDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                    logger.logError("Vessel Arrived Pilot Station ON format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }else if(!moment($scope.arrivalReport.anchoredDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                    logger.logError("Anchored ON format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }else if(!moment($scope.arrivalReport.anchoredAwayDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                    logger.logError("Anchor Aweigh format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }else if(!moment($scope.arrivalReport.pilotOnBoardDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                    logger.logError("Pilot On Board ON format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }else if($scope.arrivalReport.pilotAway != null && $scope.arrivalReport.pilotAway.trim() != '' && !moment($scope.arrivalReport.pilotAway, 'DD/MM/YYYY HH:mm', true).isValid()){
                    logger.logError("Pilot Away/FEW format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }else if(!moment($scope.arrivalReport.birthedOnDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                    logger.logError("Berthed ON format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }else if(!moment($scope.arrivalReport.expectDepartDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                    logger.logError("Expected Time of Departure format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }
               if(flag == true && $scope.saveClick==false){
                   $scope.saveClick=true;
                $http.post('app/operations/arrivalcorrectionreport/save',  $scope.arrivalReport).success(function(result) {
                    if (result.success == false) {
                        //logger.logError("Please try again later.");
//                        $('#add').attr('disabled',false);
                        $scope.saveClick=false;
                    } else {
                        $scope.saveClick=true;
                        logger.logSuccess("Vessel Arrival Report for Voyage - "+$scope.arrivalReport.voyageId+" Port - "+$scope.arrivalReport.port+" saved successfully.");
                        $state.go('app.operations.vesselreport.arrivalreport');
                    }
                }).error(function(data) {
                    console.log("data" + data);
                    $scope.saveClick=false;
//                    $('#add').attr('disabled',false);
                });
               }
            }else{
//                $('#add').attr('disabled',false);
                toaster.pop('error', "Please fill the required fields", 
                        logger.getErrorHtmlNew(arrivalReportForm.$validationSummary), 55000, 'trustedHtml');
            }
            }else{
                logger.logError($scope.dateErrorMsg);
            }
        }else{
//            $('#add').attr('disabled',false);
        }        
            
    };
    $scope.update = function(arrivalReportForm){
//        $('#update').attr('disabled',true);
        $scope.arrivalReport['bunkerTypeList'] = $scope.bunkerTypeList;
        var flag = $scope.arrivalValidation();
        if(flag == true){
            if($scope.dateCheck==true){
            if (new validationService().checkFormValidity(arrivalReportForm)) {
                if(!moment($scope.arrivalReport.harbourDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                    logger.logError("Vessel Arrived Outer Harbour(EOSP) ON format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }else if(!moment($scope.arrivalReport.pilotStationDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                    logger.logError("Vessel Arrived Pilot Station ON format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }else if(!moment($scope.arrivalReport.anchoredDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                    logger.logError("Anchored ON format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }else if(!moment($scope.arrivalReport.anchoredAwayDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                    logger.logError("Anchor Aweigh format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }else if(!moment($scope.arrivalReport.pilotOnBoardDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                    logger.logError("Pilot On Board ON format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }else if($scope.arrivalReport.pilotAway != null && $scope.arrivalReport.pilotAway.trim() != '' && !moment($scope.arrivalReport.pilotAway, 'DD/MM/YYYY HH:mm', true).isValid()){
                    logger.logError("Pilot Away/FEW format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }else if(!moment($scope.arrivalReport.birthedOnDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                    logger.logError("Berthed ON format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }else if(!moment($scope.arrivalReport.expectDepartDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                    logger.logError("Expected Time of Departure format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }
               if(flag == true && $scope.saveClick==false){
                   $scope.saveClick=true;
                   $http.post('app/operations/arrivalreport/update',  $scope.arrivalReport).success(function(result) {
                       if (result.success == false) {
                           $scope.saveClick=false;
//                           $('#update').attr('disabled',false);
                           logger.logError("Please try again later.");
                       } else {
                           $scope.saveClick=true;
                           logger.logSuccess("Vessel Arrival Report for Voyage - "+$scope.arrivalReport.voyageId+" Port - "+$scope.arrivalReport.port+" updated successfully.");
                           $state.go('app.operations.vesselreport.arrivalreport');
                       }
                   }).error(function(data) {
                       $scope.saveClick=false;
                       console.log("data" + data);
                   });
               }
            }else{
//                $('#update').attr('disabled',false);
                toaster.pop('error', "Please fill the required fields", 
                        logger.getErrorHtmlNew(arrivalReportForm.$validationSummary), 555000, 'trustedHtml');
            }
        }else{
            logger.logError($scope.dateErrorMsg);
        }
        }else{
//            $('#update').attr('disabled',false);
        }        
    };
    $scope.cancel = function(){
       $state.go('app.operations.vesselreport.arrivalCorrectionReport');
       // var opr="cancel"; ,{opr:"cancel"}
       // $location.path("/operations/vesselreport/arrivalreport");
    };
    
    $scope.arrivalValidation = function(){
        var flag = true;
        $scope.arrivalReport.harbourDate = $('#harbour_date').find(':text').val();
        $scope.arrivalReport.pilotStationDate = $('#vsl_arrd_pilot_date').find(':text').val();
        $scope.arrivalReport.anchoredDate = $('#anchored_date').find(':text').val();
        $scope.arrivalReport.anchoredAwayDate = $('#anchored_aweigh').find(':text').val();
        $scope.arrivalReport.pilotOnBoardDate = $('#pil_board_on').find(':text').val();
        $scope.arrivalReport.birthedOnDate = $('#berthed_on').find(':text').val();
        $scope.arrivalReport.expectDepartDate = $('#etd_date').find(':text').val();
//        if($scope.arrivalReport.company=='C0001'){
        if($scope.arrivalReport.harbourDate == null || $scope.arrivalReport.harbourDate == undefined || $scope.arrivalReport.harbourDate.trim()==''){
            logger.logError("Vessel Arrived Outer Harbour(EOSP) ON is Required.");
            flag = false;
        }else if($scope.arrivalReport.pilotStationDate == null || $scope.arrivalReport.pilotStationDate == undefined || $scope.arrivalReport.pilotStationDate.trim()==''){
            logger.logError("Vessel Arrived Pilot Station ON is Required.");
            flag = false;
        }else if($scope.arrivalReport.anchoredDate == null || $scope.arrivalReport.anchoredDate == undefined || $scope.arrivalReport.anchoredDate.trim()==''){
            logger.logError("Anchored ON is Required.");
            flag = false;
        }else if($scope.arrivalReport.anchoredAwayDate == null || $scope.arrivalReport.anchoredAwayDate == undefined || $scope.arrivalReport.anchoredAwayDate.trim()==''){
            logger.logError("Anchor Aweigh is Required.");
            flag = false;
        }else if($scope.arrivalReport.pilotOnBoardDate == null || $scope.arrivalReport.pilotOnBoardDate == undefined || $scope.arrivalReport.pilotOnBoardDate.trim()==''){
            logger.logError("Pilot On Board ON is Required.");
            flag = false;
        }else if($scope.arrivalReport.birthedOnDate == null || $scope.arrivalReport.birthedOnDate == undefined || $scope.arrivalReport.birthedOnDate.trim()==''){
            logger.logError("Berthed ON is Required.");
            flag = false;
        }else if($scope.arrivalReport.expectDepartDate == null || $scope.arrivalReport.expectDepartDate == undefined || $scope.arrivalReport.expectDepartDate.trim()==''){
            logger.logError("Expected Time of Departure is Required.");
            flag = false;
        }
//        }
        return flag;
    }
    
    $scope.$watchCollection('[arrivalReport.harbourDate,arrivalReport.birthedOnDate,arrivalReport.expectDepartDate]', function(newVal,oldVal) {
        if($scope.arrivalReport.company=='C0001'){
        if($scope.arrivalReport.harbourDate!=undefined && $scope.arrivalReport.harbourDate!=null && $scope.arrivalReport.harbourDate!=''){
            $http.post('app/operations/arrivalreport/checkArrival', $scope.arrivalReport).success(function(resultBean) {
                if (resultBean.success == true) {
//                    $scope.dateCheck=false;
//                    debugger;
                } else {
                    logger.logError('Arrival Date & Time should be greater than Previous Port Departure Date & Time!!');
                    $scope.arrivalReport.harbourDate='';
                }
            }).error(function(data) {
               // logger.logError("Error Please Try Again");
            });
        }
        
        if($scope.arrivalReport.harbourDate!= null  && $scope.arrivalReport.birthedOnDate!= null && $scope.arrivalReport.expectDepartDate!= null
                && $scope.arrivalReport.harbourDate!= undefined && $scope.arrivalReport.birthedOnDate!= undefined && $scope.arrivalReport.expectDepartDate!= undefined
                && $scope.arrivalReport.harbourDate!= '' && $scope.arrivalReport.birthedOnDate!= '' && $scope.arrivalReport.expectDepartDate!= ''){
            var hbDate = moment($scope.arrivalReport.harbourDate, "DD/MM/YYYY HH:mm");
            var berthDate = moment($scope.arrivalReport.birthedOnDate, "DD/MM/YYYY HH:mm");
            var depDate = moment($scope.arrivalReport.expectDepartDate, "DD/MM/YYYY HH:mm");
            
            if(hbDate.isBefore(berthDate) &&  berthDate.isBefore(depDate) ){
//                if( pilotOnDate.isSameOrBefore(berthDate) &&  berthDate.isSameOrBefore(depDate) ){
                    $scope.dateCheck=true;
//                }else{
//                    logger.logError('Please check Arrival,Berth & Departure Timings!');
//                    $scope.dateCheck=false;
//                    $scope.dateErrorMsg = 'Please check Arrival,Berth & Departure Timings!';
//                }
            }
            else{
                logger.logError('Please check Arrival,Berth & Departure Timings!');
                $scope.dateCheck=false;
                $scope.dateErrorMsg = 'Please check Arrival,Berth & Departure Timings!';
            }
        }
        }else{
            $scope.dateCheck=true;
        }
    });
    
    $scope.submit = function(arrivalReportForm){


//      $('#add').attr('disabled',true);
      $scope.arrivalReport['bunkerTypeList'] = $scope.bunkerTypeList;
      var flag = $scope.arrivalValidation();
      if(flag == true){
          if($scope.dateCheck==true){
          if (new validationService().checkFormValidity(arrivalReportForm)) {
              if(!moment($scope.arrivalReport.harbourDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                  logger.logError("Vessel Arrived Outer Harbour(EOSP) ON format should be DD/MM/YYYY hh:mm");
                  flag = false;
              }else if(!moment($scope.arrivalReport.pilotStationDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                  logger.logError("Vessel Arrived Pilot Station ON format should be DD/MM/YYYY hh:mm");
                  flag = false;
              }else if(!moment($scope.arrivalReport.anchoredDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                  logger.logError("Anchored ON format should be DD/MM/YYYY hh:mm");
                  flag = false;
              }else if(!moment($scope.arrivalReport.anchoredAwayDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                  logger.logError("Anchor Aweigh format should be DD/MM/YYYY hh:mm");
                  flag = false;
              }else if(!moment($scope.arrivalReport.pilotOnBoardDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                  logger.logError("Pilot On Board ON format should be DD/MM/YYYY hh:mm");
                  flag = false;
              }else if($scope.arrivalReport.pilotAway != null && $scope.arrivalReport.pilotAway.trim() != '' && !moment($scope.arrivalReport.pilotAway, 'DD/MM/YYYY HH:mm', true).isValid()){
                  logger.logError("Pilot Away/FEW format should be DD/MM/YYYY hh:mm");
                  flag = false;
              }else if(!moment($scope.arrivalReport.birthedOnDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                  logger.logError("Berthed ON format should be DD/MM/YYYY hh:mm");
                  flag = false;
              }else if(!moment($scope.arrivalReport.expectDepartDate, 'DD/MM/YYYY HH:mm', true).isValid()){
                  logger.logError("Expected Time of Departure format should be DD/MM/YYYY hh:mm");
                  flag = false;
              }
             if(flag == true && $scope.saveClick==false){
                 $scope.saveClick=true;
              $http.post('app/operations/arrivalcorrectionreport/savecr',  $scope.arrivalReport).success(function(result) {
                  if (result.success == false) {
                      //logger.logError("Please try again later.");
//                      $('#add').attr('disabled',false);
                      $scope.saveClick=false;
                  } else {
                      $scope.saveClick=true;
                      logger.logSuccess("Vessel Arrival Report for Voyage - "+$scope.arrivalReport.voyageId+" Port - "+$scope.arrivalReport.port+" saved successfully.");
                      $scope.arrivalReport.crreqid = result.crreqid;
                      $http.post('app/operations/arrivalreport/sendMail',$scope.arrivalReport).success(function(result) {
                          
                      });
                      $scope.cancel();
                  }
              }).error(function(data) {
                  console.log("data" + data);
                  $scope.saveClick=false;
//                  $('#add').attr('disabled',false);
              });
             }
          }else{
//              $('#add').attr('disabled',false);
              toaster.pop('error', "Please fill the required fields", 
                      logger.getErrorHtmlNew(arrivalReportForm.$validationSummary), 55000, 'trustedHtml');
          }
          }else{
              logger.logError($scope.dateErrorMsg);
          }
      }else{
//          $('#add').attr('disabled',false);
      }        
          
      
  }
});
