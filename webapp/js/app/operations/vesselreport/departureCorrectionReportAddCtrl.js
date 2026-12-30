'use strict';
app.factory('DEPARTUREREPORTADD', function($http, $q, logger) {
    var DEPARTUREREPORTADD = new Object();
    DEPARTUREREPORTADD.add = function(departureReport) {
        var departureReportData = $q.defer();
        $http.post('app/operations/departurecorrectionreport/add', departureReport).success(function(departureReportResultBean) {
            if (departureReportResultBean.success == true) {
                debugger;
                departureReportData.resolve(departureReportResultBean);
            } else {
                if (departureReportResultBean.message == '') {
                    //logger.logError("Error Please Try Again");
                } else {
                    logger.logError(departureReportResultBean.message);
                }
            }
        }).error(function(data) {
           // logger.logError("Error Please Try Again");
        });
        return departureReportData.promise
    }
    DEPARTUREREPORTADD.checkExist = function(departureReport) {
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
    return DEPARTUREREPORTADD;
});
app.controller('departureCorrectionReportAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, sharedProperties, $state, DEPARTUREREPORTADD, validationService, toaster) {
    $scope.departureReport = {
        vesselCode : '',
        vesselName : '',
        voyageId : '',
        port : '',
        portCode : '',
        departureId : '',
        tugUnBirthTime : '',
        gearBox : '',
        commencedDischarge : '',
        completedDischarge : '',
        commencedLoading : '',
        vesselReadyForSail : '',
        pobForSailing : '',
        noOfTugsForSailing : 0,
        portStayDays : 0,
        portStayHours : 0,
        vesselUnberthed : '',
        cosp : '',
        sailingDelayHrs : '',
        sailingDelayMin : '',
        operationalDelayHrs : '',
        operationalDelaymin : '',
        vesselRelatedHrs : '',
        vesselRelatedMin : '',
        nextport : '',
        etaNextPort : '',
        dftAft : '',
        dftFwd : '',
        speed : '',
        hatchCoverMoves : '',
        totalHatchCoverMoves : '',
        miscellaneousCost : '',
        slotLoss : '',
        tug1Hour : '',
        tug1Min : '',
        tug2Hour : '',
        tug2Min : '',
        tug3Hour : '',
        tug3Min : '',
        tug4Hour : '',
        tug4Min : '',
        foConsumpionQty : '',
        goConsumptionQty : '',
        fuelSuppliedDate : '',
        foSuppliedQty : '',
        foSuppliedRate : '',
        goSuppliedQty : '',
        goSuppliedRate : '',
        estimateOverTime : '',
        pilotHrs : '',
        moorBoattHrs : '',
        company : '',
        onDeck : 0,
        underDeck : 0,
        numOfBerth : '',
            };
    $scope.getVslFlag = "";
    $scope.isFOApproved = false;
    $scope.isGOApproved = false;
    $scope.hourList = [];
    $scope.minuteList = [];
    $scope.isEdit = false;
    $scope.noOfTugsForSailingList = [ 0, 1, 2, 3, 4, 5, 6, 7, 8 ];
    $scope.portStayTimeList = [ 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12 ];
    $scope.portStayDaysList = [ 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31 ];
    $scope.saveClick=false;
    $scope.dateErrorMsg='';
    $scope.dateCheck = false;
    
    var departureReportId = $location.search().departureReportId;
    if (departureReportId == undefined) {
        $scope.departureReport.vesselCode = $location.search().vesselCode;
        $scope.departureReport.voyageId = $location.search().voyageId;
        $scope.departureReport.port = $location.search().port;
        var departureReportResultBean = DEPARTUREREPORTADD.add($scope.departureReport);
        departureReportResultBean.then(function(data) {
            if (data.success == true) {
                $scope.departureReport = data.departureReportBean;
                $scope.hourList = data.hourList;
                $scope.minuteList = data.minuteList;
                for(var index in $scope.departureReport.bunkerTypeList){
                    console.log("anandh");
                    console.log($scope.departureReport.bunkerTypeList[index].bunkerId);
                    if($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT001'){
                        var bunkerFuelQuantity = parseFloat($scope.departureReport.bunkerTypeList[index].robArrival);
                        $scope.departureReport.bunkerTypeList[index].bunkerDeparture = bunkerFuelQuantity;
                        break;
                    }
                }
            }
        });
        $scope.isEdit = false;
    } else {

        $http.post('app/operations/departurecorrectionreport/edit', departureReportId).success(function(resultBean) {
            if (resultBean.success == false) {
              //  logger.logError("Please try again later.");
            } else {
                $scope.departureReport = resultBean.departureReportBean;
                $scope.departureReport.noOfTugsForSailing = resultBean.departureReportBean.noOfTugsForSailing.toString();
                $scope.departureReport.portStayDays = resultBean.departureReportBean.portStayDays;
                $scope.departureReport.portStayHours = resultBean.departureReportBean.portStayHours;
                $scope.hourList = resultBean.hourList;
                $scope.minuteList = resultBean.minuteList;
                $scope.isEdit = true;
                if($scope.departureReport.goStatus == 'A'){
                  $scope.isGOApproved = true;
                }
                if($scope.departureReport.foStatus == 'A'){
                    $scope.isFOApproved = true;
                 }
                console.log($scope.departureReport)
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }
    
    $scope.oilSupplyReceive = function(bunkerId,bunkerReceived){
        if(bunkerId=='BT001'){
            $scope.departureReport.foSuppliedQty = bunkerReceived;
        }else if(bunkerId=='BT002'){
            $scope.departureReport.goSuppliedQty = bunkerReceived;
        }
    }
    
    $scope.foSupplyReceive = function(qty){
        for(var i=0;i<$scope.departureReport.bunkerTypeList.length;i++){
            if($scope.departureReport.bunkerTypeList[i].bunkerId=='BT001'){
                $scope.departureReport.bunkerTypeList[i].bunkerReceived=qty;
            }
        }
    }
    
    $scope.goSupplyReceive = function(qty){
        for(var i=0;i<$scope.departureReport.bunkerTypeList.length;i++){
            if($scope.departureReport.bunkerTypeList[i].bunkerId=='BT002'){
                $scope.departureReport.bunkerTypeList[i].bunkerReceived=qty;
            }
        }
    }
    
    $scope.checkDepartureExist = function(departureReportForm){
//        $('#add').attr('disabled',true);
        var resultBean = DEPARTUREREPORTADD.checkExist($scope.departureReport);
        resultBean.then(function(data){
            if(data.success == true){
               $scope.save(departureReportForm);
            }else{
//                $('#add').attr('disabled',false);
                logger.logError(data.message);
            }
        });
    }
    $scope.$watch('[departureReport.commencedLoading,departureReport.completedLoading]', function(newValue) {
        debugger;
       
        if (newValue != "") {
            if ($scope.departureReport.commencedLoading != '' && $scope.departureReport.completedLoading != '') {
                var fromDateTime = $scope.departureReport.commencedLoading;
                var toDateTime = $scope.departureReport.completedLoading;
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
                    $scope.departureReport.completedLoading = '';
                    logger.logError("completedLoading should be greater than commencedLoading");
                }
            }
        }
    });
    $scope.$watch('[departureReport.commencedDischarge,departureReport.completedDischarge]', function(newValue) {
        debugger;
       
        if (newValue != "") {
            if ($scope.departureReport.commencedDischarge != '' && $scope.departureReport.completedDischarge != '') {
                var fromDateTime = $scope.departureReport.commencedDischarge;
                var toDateTime = $scope.departureReport.completedDischarge;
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
                    $scope.departureReport.completedDischarge= '';
                    logger.logError("completedDischarge should be greater than commencedDischarge");
                }
            }
        }
    });
    
    $scope.save = function(departureReportForm) {
//        $('#add').attr('disabled',true);
        var voyage = $scope.departureReport.voyageId;
        var vessel = voyage.split("-");
        var vesselCode = vessel[0];
        //$http.post('app/vesselMaster/edit', vesselCode).success(function(result) {
          $http.post('app/operations/departurereport/editVesselMaster', vesselCode).success(function(result) {
            $scope.getVslFlag = result.isFlag;
            $scope.save2(departureReportForm);
        }).error(function(data) {
//            $('#add').attr('disabled',false);
        });
        return $scope.getVslFlag;
    };
    
    
    $scope.save2 = function(departureReportForm) {
//        $('#add').attr('disabled',true);
        var flag = $scope.departValidation();
        if (flag == true) {
            if($scope.dateCheck==true){
                var vesselUnberthTime = new Date(moment($scope.departureReport.vesselUnberthed, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
                var cospTime = new Date(moment($scope.departureReport.cosp, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
                var vesselReadyForSail = new Date(moment($scope.departureReport.vesselReadyForSail, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
                if (new validationService().checkFormValidity(departureReportForm)) {
                if (!moment($scope.departureReport.departureDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Departure Date format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.commencedLoading, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Commenced Loading  format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.completedLoading, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Completed Loading format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.commencedDischarge, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Commenced Discharge format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.pobForSailing, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("P.O.B for Sailing format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.vesselReadyForSail, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Vessel Ready for Sailing format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.completedDischarge, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Completed Discharge format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.cosp, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Commencement of Sea Passage(COSP) format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.vesselUnberthed, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Vessel Unberthed format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.etaNextPort, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("ETA Next Port format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if ($scope.departureReport.fuelSuppliedDate != null && $scope.departureReport.fuelSuppliedDate.trim() != '' && !moment($scope.departureReport.fuelSuppliedDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Fuel Supplied Date format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (cospTime < vesselUnberthTime == true) {
                    logger.logError("Vessel Unberthed cannot be greater than Commencement of Sea Passage(COSP)");
                    flag = false;
                } else if (vesselUnberthTime < vesselReadyForSail == true) {
                    logger.logError("Vessel Ready For Sailing cannot be greater than Vessel Unberthed");
                    flag = false;
                } else if ($scope.departureReport.usedCranes != '' && $scope.departureReport.usedCranes > 0) {
                    for ( var crane in $scope.departureReport.craneList) {
                        if (flag) {
                            if ($scope.departureReport.craneList[crane].craneHours == '' && $scope.departureReport.craneList[crane].craneMins == '') {
                                flag = false;
                                logger.logError("Crane Hour should not empty.");
                            }
                        }
                    }
                } else if ($scope.departureReport.portCode == 'OMSOH') {
                    if ($scope.departureReport.estimateOverTime == null) {
                        flag = false;
                        logger.logError("Estimate Over Time should not be empty");
                    }
                }else if ($scope.departureReport.portCode == 'AEKLF') {
                    if ($scope.departureReport.moorBoattHrs == null || $scope.departureReport.moorBoattHrs==0 ) {
                        // ||  ($scope.departureReport.moorBoattHrs).toUpperCase()!=('Nil').toUpperCase()
                        flag = false;
                        logger.logError(" Mooring Boat hours should not be empty");
                    }
                } else if ($scope.departureReport.foSuppliedQty != '' && $scope.departureReport.foSuppliedRate != '') {
                    if($scope.departureReport.foSuppliedQty > 0){
                        if(parseFloat($scope.departureReport.foSuppliedRate) == 0){
                            flag = false;
                            logger.logError("Fuel Supplied Rate is required");
                        }
                    } 
                    else if($scope.departureReport.foSuppliedRate > 0 ){
                        if(parseFloat($scope.departureReport.foSuppliedQty) == 0){
                            flag = false;
                            logger.logError("Fuel Supplied Qty is required");
                        }
                    }
                } else {
                    var mgoCheck=false;
                    var vlsfoCheck=false;

                    for ( var index in $scope.departureReport.bunkerTypeList) {
                        if ($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT012') {
                            var quantity = $scope.departureReport.bunkerTypeList[index].bunkerDeparture;
                            if (quantity < 15) {
                               // logger.logError("Bunker Fuel Quantity should not less than 15MT.");
                                flag = false;
                            }else{
                                vlsfoCheck= true;
                                flag = true;
                                break;
                            }
                        }
                        if ($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT010') {
                            var quantity = $scope.departureReport.bunkerTypeList[index].bunkerDeparture;
                            if (quantity < 15) {
                                //logger.logError("Bunker Fuel Quantity should not less than 15MT.");
                                flag = false;
                            }
                            else{
                              
                                 mgoCheck= true;
                                 flag = true;
                                 break;
                                }
                        }
                    }
                    
                    if(!mgoCheck && !vlsfoCheck){
                        
                        logger.logError("Bunker Fuel Quantity should not less than 15MT.");
                        flag = false;
                        
                    }
                }
                if(flag){
                    if($scope.getVslFlag == "J"){
                        if(parseFloat($scope.departureReport.foSuppliedQty)>0 && parseFloat($scope.departureReport.foSuppliedRate)>0
                                && $scope.departureReport.fuelSuppliedDate  != null && $scope.departureReport.fuelSuppliedDate != ''){
                            flag=true;
                        }else if(parseFloat($scope.departureReport.foSuppliedQty)==0){
                            flag=true;
                        }else{
                            console.log("GET FLAG=> "+$scope.getVslFlag);
                                if($scope.departureReport.foSuppliedRate == null || parseFloat($scope.departureReport.foSuppliedRate) == 0){
                                    flag=false;
                                    logger.logError("FO Supplied Rate must be greater than 0");
                                }else if($scope.departureReport.fuelSuppliedDate == null || $scope.departureReport.fuelSuppliedDate == ''){
                                    flag=false;
                                    logger.logError("Fuel Supplied Date is required");
                                }
                        }
                    }else{
                        if(parseFloat($scope.departureReport.foSuppliedQty)>0 && parseFloat($scope.departureReport.foSuppliedRate)>0){
                            flag=true;
                        }else if(parseFloat($scope.departureReport.foSuppliedQty)==0){
                            flag=true;
                        }
                    }
                }
                if(flag){
                    if($scope.getVslFlag == "J"){
                        if(parseFloat($scope.departureReport.goSuppliedQty)>0 && parseFloat($scope.departureReport.goSuppliedRate)>0
                                && $scope.departureReport.fuelSuppliedDate  != null && $scope.departureReport.fuelSuppliedDate != ''){
                            flag=true;
                        }else if(parseFloat($scope.departureReport.goSuppliedQty)==0){
                            flag=true;
                        }else{
                                if($scope.departureReport.goSuppliedRate == null || parseFloat($scope.departureReport.goSuppliedRate) == 0){
                                    flag=false;
                                    logger.logError("GO Supplied Rate must be greater than 0");
                                }else if($scope.departureReport.fuelSuppliedDate == null || $scope.departureReport.fuelSuppliedDate == ''){
                                    flag=false;
                                    logger.logError("Fuel Supplied Date is required");
                                }
                        }
                    }else{
                        if(parseFloat($scope.departureReport.goSuppliedQty)>0 && parseFloat($scope.departureReport.goSuppliedRate)>0){
                            flag=true;
                        }else if(parseFloat($scope.departureReport.goSuppliedQty)==0){
                            flag=true;
                        }
                    }
                }
                if (flag == true && $scope.saveClick==false) {
                    $scope.saveClick=true;
                    $http.post('app/operations/departurecorrectionreport/save', $scope.departureReport).success(function(result) {
                        if (result.success == false) {
                            $scope.saveClick=false;
                            // logger.logError("Please try again later.");
//                            $('#add').attr('disabled',false);
                        } else {
                            $scope.saveClick=true;
                            logger.logSuccess("Vessel Departure Report for Voyage - " + $scope.departureReport.voyageId + " Port - " + $scope.departureReport.port + " saved successfully.");
                           $scope.cancel();
                        }
                    }).error(function(data) {
                        console.log("data" + data);
//                        $('#add').attr('disabled',false);
                    });
                }
            } else {
//                $('#add').attr('disabled',false);
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(departureReportForm.$validationSummary), 555000, 'trustedHtml');
            }
        }else{
            logger.logError($scope.dateErrorMsg);
        }
        }
//        else{
//            $('#add').attr('disabled',false);
//        }
    };
    
    $scope.update = function(departureReportForm) {
//        $('#update').attr('disabled',true);
        var voyage = $scope.departureReport.voyageId;
        var vessel = voyage.split("-");
        var vesselCode = vessel[0];
        //$http.post('app/vesselMaster/edit', vesselCode).success(function(result) {
        $http.post('app/operations/departurereport/editVesselMaster', vesselCode).success(function(result) {
            $scope.getVslFlag = result.isFlag;
            $scope.update2(departureReportForm);
        }).error(function(data) {
//            $('#update').attr('disabled',false);
        });
        return $scope.getVslFlag;
    };
    
    
    $scope.update2 = function(departureReportForm) {   
//        $('#update').attr('disabled',true);
        var flag = $scope.departValidation();
            if (flag == true) {
                if($scope.dateCheck==true){
            var vesselUnberthTime = new Date(moment($scope.departureReport.vesselUnberthed, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
            var cospTime = new Date(moment($scope.departureReport.cosp, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
            var vesselReadyForSail = new Date(moment($scope.departureReport.vesselReadyForSail, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
            if (new validationService().checkFormValidity(departureReportForm)) {
            if (!moment($scope.departureReport.departureDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("Departure Date format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (!moment($scope.departureReport.commencedLoading, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("Commenced Loading  format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (!moment($scope.departureReport.completedLoading, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("Completed Loading format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (!moment($scope.departureReport.commencedDischarge, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("Commenced Discharge format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (!moment($scope.departureReport.pobForSailing, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("P.O.B for Sailing format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (!moment($scope.departureReport.vesselReadyForSail, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("Vessel Ready for Sailing format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (!moment($scope.departureReport.completedDischarge, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("Completed Discharge format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (!moment($scope.departureReport.cosp, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("Commencement of Sea Passage(COSP) format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (!moment($scope.departureReport.vesselUnberthed, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("Vessel Unberthed format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (!moment($scope.departureReport.etaNextPort, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("ETA Next Port format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if ($scope.departureReport.fuelSuppliedDate != null && $scope.departureReport.fuelSuppliedDate.trim() != '' && !moment($scope.departureReport.fuelSuppliedDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("Fuel Supplied Date format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (cospTime < vesselUnberthTime == true) {
                logger.logError("Vessel Unberthed cannot be greater than Commencement of Sea Passage(COSP)");
                flag = false;
            } else if (vesselUnberthTime < vesselReadyForSail == true) {
                logger.logError("Vessel Ready For Sailing cannot be greater than Vessel Unberthed");
                flag = false;
            } else if ($scope.departureReport.usedCranes != '' && $scope.departureReport.usedCranes > 0) {
                for ( var crane in $scope.departureReport.craneList) {
                    if (flag) {
                        if ($scope.departureReport.craneList[crane].craneHours == '' && $scope.departureReport.craneList[crane].craneMins == '') {
                            flag = false;
                            logger.logError("Crane Hour should not empty.");
                        }
                    }
                }
            } else if ($scope.departureReport.portCode == 'OMSOH') {
                if ($scope.departureReport.estimateOverTime == null) {
                    flag = false;
                    logger.logError("Estimate Over Time should not be empty");
                }
            }else if ($scope.departureReport.portCode == 'AEKLF') {
                if ($scope.departureReport.moorBoattHrs == null || $scope.departureReport.moorBoattHrs==0) {
                    // ||  ($scope.departureReport.moorBoattHrs).toUpperCase()!=('Nil').toUpperCase()
                    flag = false;
                    logger.logError(" Mooring Boat hours should not be empty");
                }
            }  else {
                var mgoCheck=false;
                var vlsfoCheck=false;

                for ( var index in $scope.departureReport.bunkerTypeList) {
                    if ($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT012') {
                        var quantity = $scope.departureReport.bunkerTypeList[index].bunkerDeparture;
                        if (quantity < 15) {
                           // logger.logError("Bunker Fuel Quantity should not less than 15MT.");
                            flag = false;
                        }else{
                            vlsfoCheck= true;
                            flag = true;
                            break;
                        }
                    }
                    if ($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT010') {
                        var quantity = $scope.departureReport.bunkerTypeList[index].bunkerDeparture;
                        if (quantity < 15) {
                            //logger.logError("Bunker Fuel Quantity should not less than 15MT.");
                            flag = false;
                        }
                        else{
                          
                             mgoCheck= true;
                             flag = true;
                             break;
                            }
                    }
                }
                
                if(!mgoCheck && !vlsfoCheck){
                    
                    logger.logError("Bunker Fuel Quantity should not less than 15MT.");
                    flag = false;
                    
                }
            }
            if(flag){
                if($scope.getVslFlag == "J"){
                    if(parseFloat($scope.departureReport.foSuppliedQty)>0 && parseFloat($scope.departureReport.foSuppliedRate)>0
                            && $scope.departureReport.fuelSuppliedDate  != null && $scope.departureReport.fuelSuppliedDate != ''){
                        flag=true;
                    }else if(parseFloat($scope.departureReport.foSuppliedQty)==0){
                        flag=true;
                    }else{
                        console.log("GET FLAG=> "+$scope.getVslFlag);
                        if($scope.getVslFlag == "J"){
                            if($scope.departureReport.foSuppliedRate == null || parseFloat($scope.departureReport.foSuppliedRate) == 0){
                                flag=false;
                                logger.logError("FO Supplied Rate must be greater than 0");
                            }else if($scope.departureReport.fuelSuppliedDate == null || $scope.departureReport.fuelSuppliedDate == ''){
                                flag=false;
                                logger.logError("Fuel Supplied Date is required");
                            }
                        }                   
                    }
                }else{
                    if(parseFloat($scope.departureReport.foSuppliedQty)>0 && parseFloat($scope.departureReport.foSuppliedRate)>0){
                        flag=true;
                    }else if(parseFloat($scope.departureReport.foSuppliedQty)==0){
                        flag=true;
                    }
                }
                
            }
            if(flag){
                if($scope.getVslFlag == "J"){
                    if(parseFloat($scope.departureReport.goSuppliedQty)>0 && parseFloat($scope.departureReport.goSuppliedRate)>0
                            && $scope.departureReport.fuelSuppliedDate  != null && $scope.departureReport.fuelSuppliedDate != ''){
                        flag=true;
                    }else if(parseFloat($scope.departureReport.goSuppliedQty)==0){
                        flag=true;
                    }else{
                        if($scope.getVslFlag == "J"){
                            if($scope.departureReport.goSuppliedRate == null || parseFloat($scope.departureReport.goSuppliedRate) == 0){
                                flag=false;
                                logger.logError("GO Supplied Rate must be greater than 0");
                            }else if($scope.departureReport.fuelSuppliedDate == null || $scope.departureReport.fuelSuppliedDate == ''){
                                flag=false;
                                logger.logError("Fuel Supplied Date is required");
                            }
                        }
                    }
                }else{
                    if(parseFloat($scope.departureReport.goSuppliedQty)>0 && parseFloat($scope.departureReport.goSuppliedRate)>0){
                        flag=true;
                    }else if(parseFloat($scope.departureReport.goSuppliedQty)==0){
                        flag=true;
                    }
                }
            }
            
            if (flag == true && $scope.saveClick==false) {
                $scope.saveClick=true;
               $http.post('app/operations/departurecorrectionreport/update', $scope.departureReport).success(function(result) {
                    if (result.success == false) {
//                        $('#update').attr('disabled',false);
                        $scope.saveClick=false;
                        logger.logError("Please try again later.");
                    } else {
                        $scope.saveClick=true;
                        logger.logSuccess("Vessel Departure Report for Voyage - " + $scope.departureReport.voyageId + " Port - " + $scope.departureReport.port + " updated successfully.");
                        $scope.cancel();
                    }
                }).error(function(data) {
                    console.log("data" + data);
                    
                });
                }
            }else {
//                $('#update').attr('disabled',false);
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(departureReportForm.$validationSummary), 555000, 'trustedHtml');
            }
                }else{
                        logger.logError($scope.dateErrorMsg);
                    }
        }
            else{
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(departureReportForm.$validationSummary), 5000, 'trustedHtml');
            }
    };

    $scope.cancel = function() {
        $state.go('app.operations.vesselreport.departureCorrectionReport');
    }
    $scope.$watch('departureReport.usedCranes', function(newValue, oldValue) {
        var craneList = $scope.departureReport.craneList;
        if (newValue != undefined) {
            var diffValue = 0;
            if ((oldValue == undefined || oldValue == 0) && newValue > 0) {
                diffValue = newValue;
            } else if (newValue > oldValue) {
                diffValue = newValue - oldValue;
            } else if (newValue < oldValue) {
                diffValue = newValue - oldValue;
            }
            if (diffValue >= 0) {
                for (var index = 0; index < diffValue; index++) {
                    var crane = {
                        slNo : craneList.length + 1,
                        craneHours : '',
                        craneMins : '',
                    }
                    if (newValue > $scope.departureReport.craneList.length) {
                        craneList.push(crane);
                    }
                }
            } else {
                for (var index = diffValue; index < 0; index++) {
                    craneList.pop();
                }
            }
            if ($scope.departureReport.craneList != undefined) {
                for (var i = 0; i < $scope.departureReport.craneList.length; i++) {
                    $scope.$watchCollection('[departureReport.craneList[' + i + '].craneHours,departureReport.craneList[' + i + '].craneMins]', function(newVal, oldVal) {
                        $scope.calculateTotalCraneHrs();
                        $scope.calculateTotalMoves();
                    });
                }
            }
        }
    });
    $scope.$watch('departureReport.totalMoves', function(newValue, oldValue) {
        $scope.calculateTotalMoves();
    });
    var qCount = 0;
    $scope.$watchCollection('[departureReport.foConsumpionQty, departureReport.foSuppliedQty]', function(newValue, oldValue) {
        var foSuppliedQty = parseFloat($scope.departureReport.foSuppliedQty);
        var foConsumptionQty = parseFloat($scope.departureReport.foConsumpionQty);
        if($scope.departureReport.foSuppliedQty  == null || $scope.departureReport.foSuppliedQty == ''){
            foSuppliedQty = 0;
        }
        if($scope.departureReport.foConsumpionQty  == null || $scope.departureReport.foConsumpionQty == ''){
            foConsumptionQty = 0;
        }
        for(var index in $scope.departureReport.bunkerTypeList){
            if($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT001'){
                var bunkerFuelQuantity = parseFloat($scope.departureReport.bunkerTypeList[index].robArrival)+foSuppliedQty-foConsumptionQty;
               if($scope.isEdit == false || qCount > 1){
                   $scope.departureReport.bunkerTypeList[index].bunkerDeparture = bunkerFuelQuantity;
               }
                break;
            }
        }
        qCount++;
    }); 
    /*$scope.$watchCollection('[departureReport.goConsumptionQty, departureReport.goSuppliedQty]', function(newValue, oldValue) {
        var goSuppliedQty = parseFloat($scope.departureReport.goSuppliedQty);
        var goConsumptionQty = parseFloat($scope.departureReport.goConsumptionQty);
        if($scope.departureReport.goSuppliedQty  == null || $scope.departureReport.goSuppliedQty == ''){
            goSuppliedQty = 0;
        }
        if($scope.departureReport.goConsumptionQty  == null || $scope.departureReport.goConsumptionQty == ''){
            goConsumptionQty = 0;
        }
        for(var index in $scope.departureReport.bunkerTypeList){
            if($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT002'){
                var bunkerGoQuantity = parseFloat($scope.departureReport.bunkerTypeList[index].robArrival)+goSuppliedQty-goConsumptionQty;
                $scope.departureReport.bunkerTypeList[index].bunkerDeparture = bunkerGoQuantity;
                break;
            }
        }
    });*/
    $scope.calculateTotalCraneHrs = function() {
        var totalMinutes = 0;
        for ( var crane in $scope.departureReport.craneList) {
            if ($scope.departureReport.craneList[crane].craneHours != '' || $scope.departureReport.craneList[crane].craneMins != '') {
                var hour = 0;
                if ($scope.departureReport.craneList[crane].craneHours != '') {
                    hour = parseInt($scope.departureReport.craneList[crane].craneHours);
                }
                var minute = 0;
                if ($scope.departureReport.craneList[crane].craneMins != '') {
                    minute = parseInt($scope.departureReport.craneList[crane].craneMins);
                }
                totalMinutes = totalMinutes + (hour * 60) + minute;
            }
        }
        if (totalMinutes > 0) {
            var hour = parseInt(totalMinutes / 60);
            var min = totalMinutes % 60;
            if (('' + min).length == 0) {
                min = '00';
            } else if (('' + min).length == 1) {
                min = '0' + min;
            }
            if (('' + hour).length == 0) {
                hour = '00';
            } else if (('' + hour).length == 1) {
                hour = '0' + hour;
            }
            $scope.departureReport.totalCraneWrkHrs = hour + ':' + min;
        } else {
            $scope.departureReport.totalCraneWrkHrs = '00:00';
        }
    };
    $scope.calculateTotalMoves = function() {
        if ($scope.departureReport.totalCraneWrkHrs != undefined && $scope.departureReport.totalCraneWrkHrs != '' && $scope.departureReport.totalMoves > 0) {
            var totalMinutes = 0;
            var time = $scope.departureReport.totalCraneWrkHrs.split(':');
            var hour = parseInt(time[0]);
            var minute = parseInt(time[1]);
            totalMinutes = totalMinutes + (hour * 60) + minute;
            if (totalMinutes > 0) {
                var value = $scope.departureReport.totalMoves / totalMinutes;
                $scope.departureReport.netProductvity = Math.round(value * 100) / 100;
            }
        }
    }
    $scope.$watch('departureReport.hatchCoverMoves', function(newValue, oldValue) {
        if (newValue != null && newValue != '') {
            $scope.departureReport.totalHatchCoverMoves = parseInt(newValue) * 2;
        } else {
            $scope.departureReport.totalHatchCoverMoves = '';
        }
    });
    
    $scope.departValidation = function(){
        var flag = true;
        $scope.departureReport.departureDate = $('#depart_date').find(':text').val();
        $scope.departureReport.commencedLoading = $('#comm_loading').find(':text').val();
        $scope.departureReport.completedLoading = $('#comp_loading').find(':text').val();
        $scope.departureReport.commencedDischarge = $('#comm_disc').find(':text').val();
        $scope.departureReport.pobForSailing = $('#pob_sail').find(':text').val();
        $scope.departureReport.vesselReadyForSail = $('#ready_sail').find(':text').val();
        $scope.departureReport.completedDischarge = $('#comp_disc').find(':text').val();
        $scope.departureReport.cosp = $('#cosp').find(':text').val();
        $scope.departureReport.vesselUnberthed = $('#vsl_unberthed').find(':text').val();
        $scope.departureReport.etaNextPort = $('#eta_next_port').find(':text').val();
        $scope.departureReport.fuelSuppliedDate = $('#fuel_supp_date').find(':text').val();
        if($scope.departureReport.commencedDischarge == null || $scope.departureReport.commencedDischarge == undefined || $scope.departureReport.commencedDischarge.trim()==''){
            logger.logError("Commenced Discharge is Required.");
            flag = false;
        }else if($scope.departureReport.completedDischarge == null || $scope.departureReport.completedDischarge == undefined || $scope.departureReport.completedDischarge.trim()==''){
            logger.logError("Completed  Discharge is Required.");
            flag = false;
        }else if($scope.departureReport.commencedLoading == null || $scope.departureReport.commencedLoading == undefined || $scope.departureReport.commencedLoading.trim()==''){
            logger.logError("Commenced Loading is Required.");
            flag = false;
        }else if($scope.departureReport.completedLoading == null || $scope.departureReport.completedLoading == undefined || $scope.departureReport.completedLoading.trim()==''){
            logger.logError("Completed Loading is Required.");
            flag = false;
        }else if($scope.departureReport.vesselReadyForSail == null || $scope.departureReport.vesselReadyForSail == undefined || $scope.departureReport.vesselReadyForSail.trim()==''){
            logger.logError("Vessel Ready for Sailing is Required.");
            flag = false;
        }else if($scope.departureReport.pobForSailing == null || $scope.departureReport.pobForSailing == undefined || $scope.departureReport.pobForSailing.trim()==''){
            logger.logError("P.O.B for Sailing is Required.");
            flag = false;
        }else if($scope.departureReport.vesselUnberthed == null || $scope.departureReport.vesselUnberthed == undefined || $scope.departureReport.vesselUnberthed.trim()==''){
            logger.logError("Vessel Unberthed is Required.");
            flag = false;
        }else if($scope.departureReport.cosp == null || $scope.departureReport.cosp == undefined || $scope.departureReport.cosp.trim()==''){
            logger.logError("Commencement of Sea Passage(COSP) is Required.");
            flag = false;
        }else if($scope.departureReport.departureDate == null || $scope.departureReport.departureDate == undefined || $scope.departureReport.departureDate.trim()==''){
            logger.logError("Departure Date is Required.");
            flag = false;
        }else if($scope.departureReport.etaNextPort == null || $scope.departureReport.etaNextPort == undefined || $scope.departureReport.etaNextPort.trim()==''){
            logger.logError("ETA Next Port is Required.");
            flag = false;
        }
        return flag;
    }

    $scope.$watchCollection('[departureReport.vesselUnberthed,departureReport.departureDate,departureReport.etaNextPort]', function(newVal,oldVal) {
       if($scope.departureReport.company=='C0001'){
        if($scope.departureReport.departureDate!=undefined && $scope.departureReport.departureDate!=null && $scope.departureReport.departureDate!=''){
            $http.post('app/operations/departurecorrectionreport/checkArrival', $scope.departureReport).success(function(departureReportResultBean) {
                if (departureReportResultBean.success == true) {
//                    $scope.dateCheck=false;
//                    debugger;
                } else {
                    logger.logError('Departure date & Time should be greater than Arrival date & Time!!');
                    $scope.departureReport.departureDate='';
                }
            }).error(function(data) {
               // logger.logError("Error Please Try Again");
            });
        }
        
        if($scope.departureReport.vesselUnberthed!= null && $scope.departureReport.departureDate!= null && $scope.departureReport.etaNextPort!= null 
                && $scope.departureReport.vesselUnberthed!= undefined && $scope.departureReport.departureDate!= undefined && $scope.departureReport.etaNextPort!= undefined 
                && $scope.departureReport.vesselUnberthed!= '' && $scope.departureReport.departureDate!= '' && $scope.departureReport.etaNextPort!= '' ){
//            var vslReady = moment($scope.departureReport.vesselReadyForSail, "DD/MM/YYYY HH:mm");
//            var pob = moment($scope.departureReport.pobForSailing, "DD/MM/YYYY HH:mm");
            var vslUnberthed = moment($scope.departureReport.vesselUnberthed, "DD/MM/YYYY HH:mm");
            var depDate = moment($scope.departureReport.departureDate, "DD/MM/YYYY HH:mm");
//            var cosp = moment($scope.departureReport.cosp, "DD/MM/YYYY HH:mm");
            var eta = moment($scope.departureReport.etaNextPort, "DD/MM/YYYY HH:mm");
            
            if(vslUnberthed.isSameOrBefore(depDate) ){
                if( depDate.isBefore(eta) ){
                    $scope.dateCheck=true;
                }else{
                    logger.logError('Please check Departure Date & ETA of Next Port!');
                    $scope.dateCheck=false;
                    $scope.dateErrorMsg = 'Please check Departure Date & ETA of Next Port!';
                }
            }else{
                logger.logError('Please check Vessel Unberthed and Departure Timings!');
                $scope.dateCheck=false;
                $scope.dateErrorMsg = 'Please check Vessel Unberthed and Departure Timings!';
            }
        }
    }else{
        $scope.dateCheck=true;
    }
        
    });
    
    $scope.submit = function(departureReportForm){
//      $('#add').attr('disabled',true);
     
             $scope.submitcr(departureReportForm);
//          }else{
////              $('#add').attr('disabled',false);
//              logger.logError(data.message);
//          }
    /*  });*/
  }
    
    $scope.submitcr = function(departureReportForm){
//        $('#add').attr('disabled',true);
        var flag = $scope.departValidation();
        if (flag == true) {
            if($scope.dateCheck==true){
                var vesselUnberthTime = new Date(moment($scope.departureReport.vesselUnberthed, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
                var cospTime = new Date(moment($scope.departureReport.cosp, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
                var vesselReadyForSail = new Date(moment($scope.departureReport.vesselReadyForSail, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
                if (new validationService().checkFormValidity(departureReportForm)) {
                if (!moment($scope.departureReport.departureDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Departure Date format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.commencedLoading, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Commenced Loading  format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.completedLoading, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Completed Loading format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.commencedDischarge, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Commenced Discharge format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.pobForSailing, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("P.O.B for Sailing format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.vesselReadyForSail, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Vessel Ready for Sailing format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.completedDischarge, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Completed Discharge format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.cosp, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Commencement of Sea Passage(COSP) format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.vesselUnberthed, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Vessel Unberthed format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.etaNextPort, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("ETA Next Port format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if ($scope.departureReport.fuelSuppliedDate != null && $scope.departureReport.fuelSuppliedDate.trim() != '' && !moment($scope.departureReport.fuelSuppliedDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Fuel Supplied Date format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (cospTime < vesselUnberthTime == true) {
                    logger.logError("Vessel Unberthed cannot be greater than Commencement of Sea Passage(COSP)");
                    flag = false;
                } else if (vesselUnberthTime < vesselReadyForSail == true) {
                    logger.logError("Vessel Ready For Sailing cannot be greater than Vessel Unberthed");
                    flag = false;
                } else if ($scope.departureReport.usedCranes != '' && $scope.departureReport.usedCranes > 0) {
                    for ( var crane in $scope.departureReport.craneList) {
                        if (flag) {
                            if ($scope.departureReport.craneList[crane].craneHours == '' && $scope.departureReport.craneList[crane].craneMins == '') {
                                flag = false;
                                logger.logError("Crane Hour should not empty.");
                            }
                        }
                    }
                } else if ($scope.departureReport.portCode == 'OMSOH') {
                    if ($scope.departureReport.estimateOverTime == null) {
                        flag = false;
                        logger.logError("Estimate Over Time should not be empty");
                    }
                }else if ($scope.departureReport.portCode == 'AEKLF') {
                    if ($scope.departureReport.moorBoattHrs == null || $scope.departureReport.moorBoattHrs==0 ) {
                        // ||  ($scope.departureReport.moorBoattHrs).toUpperCase()!=('Nil').toUpperCase()
                        flag = false;
                        logger.logError(" Mooring Boat hours should not be empty");
                    }
                } else if ($scope.departureReport.foSuppliedQty != '' && $scope.departureReport.foSuppliedRate != '') {
                    if($scope.departureReport.foSuppliedQty > 0){
                        if(parseFloat($scope.departureReport.foSuppliedRate) == 0){
                            flag = false;
                            logger.logError("Fuel Supplied Rate is required");
                        }
                    } 
                    else if($scope.departureReport.foSuppliedRate > 0 ){
                        if(parseFloat($scope.departureReport.foSuppliedQty) == 0){
                            flag = false;
                            logger.logError("Fuel Supplied Qty is required");
                        }
                    }
                } else {
                    var mgoCheck=false;
                    var vlsfoCheck=false;

                    for ( var index in $scope.departureReport.bunkerTypeList) {
                        if ($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT012') {
                            var quantity = $scope.departureReport.bunkerTypeList[index].bunkerDeparture;
                            if (quantity < 15) {
                               // logger.logError("Bunker Fuel Quantity should not less than 15MT.");
                                flag = false;
                            }else{
                                vlsfoCheck= true;
                                flag = true;
                                break;
                            }
                        }
                        if ($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT010') {
                            var quantity = $scope.departureReport.bunkerTypeList[index].bunkerDeparture;
                            if (quantity < 15) {
                                //logger.logError("Bunker Fuel Quantity should not less than 15MT.");
                                flag = false;
                            }
                            else{
                              
                                 mgoCheck= true;
                                 flag = true;
                                 break;
                                }
                        }
                    }
                    
                    if(!mgoCheck && !vlsfoCheck){
                        
                        logger.logError("Bunker Fuel Quantity should not less than 15MT.");
                        flag = false;
                        
                    }
                }
                if(flag){
                    if($scope.getVslFlag == "J"){
                        if(parseFloat($scope.departureReport.foSuppliedQty)>0 && parseFloat($scope.departureReport.foSuppliedRate)>0
                                && $scope.departureReport.fuelSuppliedDate  != null && $scope.departureReport.fuelSuppliedDate != ''){
                            flag=true;
                        }else if(parseFloat($scope.departureReport.foSuppliedQty)==0){
                            flag=true;
                        }else{
                            console.log("GET FLAG=> "+$scope.getVslFlag);
                                if($scope.departureReport.foSuppliedRate == null || parseFloat($scope.departureReport.foSuppliedRate) == 0){
                                    flag=false;
                                    logger.logError("FO Supplied Rate must be greater than 0");
                                }else if($scope.departureReport.fuelSuppliedDate == null || $scope.departureReport.fuelSuppliedDate == ''){
                                    flag=false;
                                    logger.logError("Fuel Supplied Date is required");
                                }
                        }
                    }else{
                        if(parseFloat($scope.departureReport.foSuppliedQty)>0 && parseFloat($scope.departureReport.foSuppliedRate)>0){
                            flag=true;
                        }else if(parseFloat($scope.departureReport.foSuppliedQty)==0){
                            flag=true;
                        }
                    }
                }
                if(flag){
                    if($scope.getVslFlag == "J"){
                        if(parseFloat($scope.departureReport.goSuppliedQty)>0 && parseFloat($scope.departureReport.goSuppliedRate)>0
                                && $scope.departureReport.fuelSuppliedDate  != null && $scope.departureReport.fuelSuppliedDate != ''){
                            flag=true;
                        }else if(parseFloat($scope.departureReport.goSuppliedQty)==0){
                            flag=true;
                        }else{
                                if($scope.departureReport.goSuppliedRate == null || parseFloat($scope.departureReport.goSuppliedRate) == 0){
                                    flag=false;
                                    logger.logError("GO Supplied Rate must be greater than 0");
                                }else if($scope.departureReport.fuelSuppliedDate == null || $scope.departureReport.fuelSuppliedDate == ''){
                                    flag=false;
                                    logger.logError("Fuel Supplied Date is required");
                                }
                        }
                    }else{
                        if(parseFloat($scope.departureReport.goSuppliedQty)>0 && parseFloat($scope.departureReport.goSuppliedRate)>0){
                            flag=true;
                        }else if(parseFloat($scope.departureReport.goSuppliedQty)==0){
                            flag=true;
                        }
                    }
                }
                if (flag == true && $scope.saveClick==false) {
                    $scope.saveClick=true;
                    $http.post('app/operations/departurecorrectionreport/savecr', $scope.departureReport).success(function(result) {
                        if (result.success == false) {
                            $scope.saveClick=false;
                            
                            // logger.logError("Please try again later.");
//                            $('#add').attr('disabled',false);
                        } else {
                            $scope.saveClick=true;
                            logger.logSuccess("Vessel Departure Report for Voyage - " + $scope.departureReport.voyageId + " Port - " + $scope.departureReport.port + " saved successfully.");
                            $scope.departureReport.crreqid = result.crreqid;
                            $http.post('app/operations/departurecorrectionreport/sendMail',$scope.departureReport).success(function(result) {
                                
                            });
                            $scope.cancel();
                        }
                    }).error(function(data) {
                        console.log("data" + data);
//                        $('#add').attr('disabled',false);
                    });
                }
            } else {
//                $('#add').attr('disabled',false);
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(departureReportForm.$validationSummary), 555000, 'trustedHtml');
            }
        }else{
            logger.logError($scope.dateErrorMsg);
        }
        }
//        else{
//            $('#add').attr('disabled',false);
//        }
    }
});
