'use strict';
app.controller('vesselArrivalListCtrl', function($scope, $timeout, $rootScope, $http, $location, logger,$controller, $log, ngDialog, utilsService, $injector, sharedProperties, $state, toaster, validationService) {

    $scope.estimatesbunkerFOCost ={
            fuelOilCost :0.0,
            fuelOilCostcrt :0.0,
            fuelOilCostbalance :0.0
    };
    $scope.estimatesbunkerGOCost ={
            
            gasOilCost :0.0,
            gasOilCostcrt :0.0,
            gasOilCostbalance :0.0
    };
    $scope.estimatescharterHireCost ={
            charterHireCost :0.0,
            charterHireCostcrt :0.0,
            charterHireCostbalance :0.0
    };
    var inputs = document.getElementsByClassName('form-control input-sm p-tb-14 bg-white rounded padder');
    for (var i = 0; i < inputs.length; i++) {
        inputs[i].disabled = false;
    }

    $http.get('app/operations/arrivalreport/vesselarrlist').success(function(data) {
        console.log(data);
        $scope.rowCollection = data.vesselarrlist;
        $scope.userId= data.userId;
        //forloop date time split
                 for(var i =0;i<data.vesselarrlist.length;i++){
                     var dateSplitted = data.vesselarrlist[i].arrivedDate.split(" ");
                     var dateSplitted1 = dateSplitted[0].split("/").reverse().join("/");
                     var  ms = Date.parse(dateSplitted1+ " " +dateSplitted[1]);
                     console.log(dateSplitted +" : " +ms)
                     data.vesselarrlist[i].rowId1=ms;
                     
                 }
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.approve1 = function(id) {
        $scope.crreqid = id;
        $scope.rowId = id;
        $location.url('/operations/vesselreport/vesselarrivalcorrection/approve1?id=' + $scope.rowId);
        /*
         * $http.get('app/operations/arrivalreport/approve1?id=' +
         * $scope.crreqid).success(function(datas) { if(datas.success){
         * logger.logSuccess("Approved Successfully!"); $state.reload(); }else{
         * logger.logError("Error in Approved"); $state.reload(); }
         * }).error(function(datas){ logger.logError("Error"); });
         */
    }
    $scope.cnTypeList = [];
    $scope.cnTypeList = [ {
        id : 'Agent',
        text : 'Agent'
    }, {
        id : 'FOC',
        text : 'FOC'
    } ];

    $scope.$watch('arrivalReport.cntype', function(newValue, oldValue) {
        if (newValue == 'Agent') {
            $scope.arrivalReport.cost = 50;
        } else {
            $scope.arrivalReport.cost = 0;
        }
    });

    $scope.approve2 = function(id) {
        $scope.crreqid = id;
        $scope.rowId = id;

        $location.url('/operations/vesselreport/vesselarrivalcorrection/approve2?id=' + $scope.rowId);
        /*
         * $http.get('app/operations/arrivalreport/approve2?id=' +
         * $scope.crreqid).success(function(datas) { if(datas.success){
         * logger.logSuccess("Approved Successfully!"); $state.reload(); }else{
         * logger.logError("Error in Approved"); $state.reload(); }
         * }).error(function(datas){ logger.logError("Error"); });
         */
    }

    $scope.firstapprove = function(arrivalReport) {

        $http.post('app/operations/arrivalreport/approveLevelManual', $scope.arrivalReport).success(function(result) {

            if (result.success == true) {

                logger.logSuccess("Approved successfully!");
                $scope.cancel();

            }

            else {
                logger.logError("Please try again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }

    $scope.firstreject = function(arrivalReport) {

        $http.post('app/operations/arrivalreport/rejectLevelManual', $scope.arrivalReport).success(function(result) {

            if (result.success == true) {

                logger.logSuccess("Rejected successfully!");
                $scope.cancel();

            }

            else {
                logger.logError("Please try again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
    $scope.isSubmitCheck = false;
    
    $scope.secondapprove = function(arrivalReport) {
		
		if($scope.arrivalReport.cntype == null || $scope.arrivalReport.cntype == "" || $scope.arrivalReport.cntype == undefined) {
			logger.logError("Enter Cost type!");
			return;
		}
		
		$scope.isSubmitCheck = true;
        
        $http.post('app/operations/arrivalreport/approveLevel2Manual', $scope.arrivalReport).success(function(result) {
            console.log(result);
            if(result.estimates != null){
            $scope.estimates = result.estimates;
            if (result.estimatesbunkerFOCost == null)
                {
                $scope.estimatesbunkerFOCost.fuelOilCost = 0.0;
                $scope.estimatesbunkerFOCost.fuelOilCostcrt = 0.0;
                $scope.estimatesbunkerFOCost.fuelOilCostbalance = 0.0;
                }
            else
                {
                $scope.estimatesbunkerFOCost = result.estimatesbunkerFOCost;
                }
            
            if (result.estimatesbunkerGOCost == null)
            {
            $scope.estimatesbunkerGOCost.gasOilCost =  0.0;
            $scope.estimatesbunkerGOCost.gasOilCostcrt =  0.0;
            $scope.estimatesbunkerGOCost.gasOilCostbalance = 0.0;
            }
            else
            {
            $scope.estimatesbunkerGOCost = result.estimatesbunkerGOCost;
            }
            
            if (result.estimatescharterHireCost == null)
                {
                $scope.estimatescharterHireCost.charterHireCost =  0.0;
                $scope.estimatescharterHireCost.charterHireCostcrt = 0.0;
                $scope.estimatescharterHireCost.charterHireCostbalance =  0.0;
                }
            else
                {
                $scope.estimatescharterHireCost = result.estimatescharterHireCost;
                }
            //$scope.estimatesbunkerFOCost = result.estimatesbunkerFOCost;
           // $scope.estimatesbunkerGOCost = result.estimatesbunkerGOCost;
           // $scope.estimatescharterHireCost = result.estimatescharterHireCost;
            if(result.estimates.portCostList != null){
                $scope.portCostList = result.estimates.portCostList;
                }
            }
           
            /*$scope.slotCostDtlList = data.slotCostDtlList; 
            $scope.slotCostDtlObj=data.slotCostDtl;
            console.log("Estimate slot cost dtl");
            console.log($scope.slotCostDtlList);*/
            ngDialog.open({
                scope : $scope,
                template : 'vesselarrivalestimatepopupdialogbox',
                controller : $controller('vesselarrivalestimateCtrl', {
                    $scope : $scope
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
                
            });
    });
        
        
      
    }
        
        
       

   /* $scope.secondapprove = function(arrivalReport) {

        $http.post('app/operations/arrivalreport/approveLevel2Manual', $scope.arrivalReport).success(function(result) {

            if (result.success == true) {

                logger.logSuccess("Second Level Approved successfully!");
                $scope.cancel();

            }

            else {
                logger.logError("Please try again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }*/

    $scope.secondreject = function(arrivalReport) {

        $http.post('app/operations/arrivalreport/rejectLevel2Manual', $scope.arrivalReport).success(function(result) {

            if (result.success == true) {

                logger.logSuccess("Second Level Rejected successfully!");
                $scope.cancel();

            }

            else {
                logger.logError("Please try again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }

    $scope.mail = function(id) {
        $scope.crreqid = id;
        $http.get('app/operations/arrivalreport/resendMail?id=' + $scope.crreqid).success(function(datas) {

            if (datas.success) {
                logger.logSuccess("Mail Send Successfully!");
                $state.reload();
            } else {
                logger.logError("Error in Mail");
                $state.reload();
            }
        }).error(function(datas) {
            logger.logError("Error");
        });
    }

    $scope.view = function(id) {
        $scope.rowId = id;
        $location.url('/operations/vesselreport/vesselarrivalcorrection/view?id=' + $scope.rowId);
    };

    $scope.crreqid = parseInt($location.search().id);
if ($scope.crreqid != null && $scope.crreqid != undefined && !isNaN($scope.crreqid)) {
    $http.get('app/operations/arrivalreport/editArrival?id=' + $scope.crreqid).success(function(resultBean) {

            if (resultBean.success) {
                console.log(resultBean);
                $scope.bunkerTypeList = resultBean.arrivalReportBean.bunkerTypeList;
                $scope.containerList = resultBean.containerList;
                $scope.arrivalReport = resultBean.arrivalReportBean;
                $scope.hourList = resultBean.hoursList;
                $scope.minuteList = resultBean.minuteList;
                $scope.berthNumberList = resultBean.berthNumberList;
                $scope.isEdit = true;
                $scope.arrivalReport.rowId = $scope.crreqid;
                $scope.viewDisable = true;
                if ($scope.arrivalReport.goStatus == 'A') {
                    $scope.isGOApproved = true;
                }
                if ($scope.arrivalReport.foStatus == 'A') {
                    $scope.isFOApproved = true;
                }
            } else {
                console.log(resultBean);
            }

        });
    }

        
        $scope.viewId = parseInt($location.search().id);
if ($scope.viewId != null && $scope.viewId != undefined && !isNaN($scope.viewId)) {
    $http.get('app/operations/arrivalreport/viewArrival?id=' + $scope.viewId).success(function(result) {
                
                if(result.success){ 
                    console.log(result); 
                    $scope.correctionReqId = result.department_id;
                  
                    
                    /* New */
                    
                    $scope.newbunkerTypeList = result.newarrivalReportBean.bunkerTypeList;
                    $scope.newcontainerList = result.newcontainerList;
                    $scope.newarrivalReport = result.newarrivalReportBean;
                    $scope.newhourList = result.newhoursList;
                    $scope.newminuteList = result.newminuteList;
                    $scope.newberthNumberList = result.newberthNumberList;
                    $scope.isEdit=true;
                    $scope.newarrivalReport.rowId = $scope.crreqid;
                    $scope.viewDisable=true;
                    if($scope.newarrivalReport.goStatus == 'A'){
                        $scope.isGOApproved = true;
                      }
                    if($scope.newarrivalReport.foStatus == 'A'){
                          $scope.isFOApproved = true;
                    }
                    
                    /* old */
                    $scope.oldbunkerTypeList = result.oldarrivalReportBean.bunkerTypeList;
                    $scope.oldcontainerList = result.containerList;
                    $scope.oldarrivalReport = result.oldarrivalReportBean;
                    $scope.oldhourList = result.hoursList;
                    $scope.oldminuteList = result.minuteList;
                    $scope.oldberthNumberList = result.berthNumberList;
                    $scope.isEdit=true;
                    $scope.oldarrivalReport.rowId = $scope.crreqid;
                    $scope.viewDisable=true;
                    $scope.showfuelquantityRate = false;
                    $scope.showgasquantityRate = false;
                    $scope.showwaterquantityRate = false;
                    $scope.showmiscellaneousquantityRate = false;
                    $scope.showfobargingquantityrate = false;
                    $scope.showgobargingquantityrate = false;
                    $scope.showartilleryquantityRate = false;
                    $scope.showindustrialquantityrate = false;
                    $scope.showDieselPrice = false;
                    $scope.showFirstLineAshore =false;
                    $scope.showArrivalSpeedBoatHrs =false;
					$scope.showNumberOfRopesUsed = false;
					
                    if($scope.oldarrivalReport.goStatus == 'A'){
                        $scope.isGOApproved = true;
                      }
                    if($scope.oldarrivalReport.foStatus == 'A'){
                          $scope.isFOApproved = true;
                    }
                   
                    if(result.oldarrivalReportBean.after == result.newarrivalReportBean.after){
                        $scope.changeafter=false;
                    }else{
                        $scope.changeafter=true;
                    }
                    
                    if(result.oldarrivalReportBean.anchored == result.newarrivalReportBean.anchored){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.anchoredAway == result.newarrivalReportBean.anchoredAway){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.anchoredAwayDate == result.newarrivalReportBean.anchoredAwayDate){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.anchoredDate == result.newarrivalReportBean.anchoredDate){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.ancillaries == result.newarrivalReportBean.ancillaries){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    if(result.oldarrivalReportBean.arrivalId == result.newarrivalReportBean.arrivalId){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    if(result.oldarrivalReportBean.arrival_id == result.newarrivalReportBean.arrival_id){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    if(result.oldarrivalReportBean.arrived == result.newarrivalReportBean.arrived){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.arrivedDate == result.newarrivalReportBean.arrivedDate){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.arrivedMonth == result.newarrivalReportBean.arrivedMonth){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.berthNo == result.newarrivalReportBean.berthNo){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    if(result.oldarrivalReportBean.berthStay == result.newarrivalReportBean.berthStay){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    if(result.oldarrivalReportBean.berthed == result.newarrivalReportBean.berthed){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    if(result.oldarrivalReportBean.berthingDelay == result.newarrivalReportBean.berthingDelay){
                        $scope.changeberthingDelay=false;
                    }else{
                        $scope.changeberthingDelay=true;
                    }
                    if(result.oldarrivalReportBean.berthingDelay1 == result.newarrivalReportBean.berthingDelay1){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.berthingDelayHour == result.newarrivalReportBean.berthingDelayHour){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.berthingDelayMin == result.newarrivalReportBean.berthingDelayMin){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    if(result.oldarrivalReportBean.birthNo == result.newarrivalReportBean.birthNo){
                        $scope.changebirthNo=false;
                    }else{
                        $scope.changebirthNo=true;
                    }
                    if(result.oldarrivalReportBean.birthedOnDate == result.newarrivalReportBean.birthedOnDate){
                        $scope.changebirthedOnDate=false;
                    }else{
                        $scope.changebirthedOnDate=true;
                    }
                    if(result.oldarrivalReportBean.berthingDelayMin == result.newarrivalReportBean.berthingDelayMin){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    if(result.oldarrivalReportBean.tug3 == result.newarrivalReportBean.tug3){
                        $scope.changetug3=false;
                    }else{
                        $scope.changetug3=true;
                    }
                    if(result.oldarrivalReportBean.tug3Hour == result.newarrivalReportBean.tug3Hour){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    if(result.oldarrivalReportBean.tug3Min == result.newarrivalReportBean.tug3Min){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.callSign == result.newarrivalReportBean.callSign){
                        $scope.changecallSign=false;
                    }else{
                        $scope.changecallSign=true;
                    }
                    
                    if(result.oldarrivalReportBean.cmDischarged == result.newarrivalReportBean.cmDischarged){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    if(result.oldarrivalReportBean.comLoading == result.newarrivalReportBean.comLoading){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.comments == result.newarrivalReportBean.comments){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.holiday == result.newarrivalReportBean.holiday){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.compDischarge == result.newarrivalReportBean.compDischarge){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.compLoading == result.newarrivalReportBean.compLoading){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.cosp == result.newarrivalReportBean.cosp){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.crans == result.newarrivalReportBean.crans){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.departureDate == result.newarrivalReportBean.departureDate){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.noOfTugs == result.newarrivalReportBean.noOfTugs){
                        $scope.changenoOfTugs=false;
                    }else{
                        $scope.changenoOfTugs=true;
                    }
                    if(result.oldarrivalReportBean.vesselName == result.newarrivalReportBean.vesselName){
                        $scope.changevesselName=false;
                    }else{
                        $scope.changevesselName=true;
                    }
                    
                    if(result.oldarrivalReportBean.voyageId == result.newarrivalReportBean.voyageId){
                        $scope.changevoyageId=false;
                    }else{
                        $scope.changevoyageId=true;
                    }
                    
                    if(result.oldarrivalReportBean.port == result.newarrivalReportBean.port){
                        $scope.changeport=false;
                    }else{
                        $scope.changeport=true;
                    }
                    
                    if(result.oldarrivalReportBean.vesselFlag == result.newarrivalReportBean.vesselFlag){
                        $scope.changevesselFlag=false;
                    }else{
                        $scope.changevesselFlag=true;
                    }
                    
                    if(result.oldarrivalReportBean.harbourDate == result.newarrivalReportBean.harbourDate){
                        $scope.changeharbourDate=false;
                    }else{
                        $scope.changeharbourDate=true;
                    }
                    
                    if(result.oldarrivalReportBean.pilotStationDate == result.newarrivalReportBean.pilotStationDate){
                        $scope.changepilotStationDate=false;
                    }else{
                        $scope.changepilotStationDate=true;
                    }
                    
                    if(result.oldarrivalReportBean.anchoredDate == result.newarrivalReportBean.anchoredDate){
                        $scope.changeanchoredDate=false;
                    }else{
                        $scope.changeanchoredDate=true;
                    }
                    
                    if(result.oldarrivalReportBean.anchoredAwayDate == result.newarrivalReportBean.anchoredAwayDate){
                        $scope.changeanchoredAwayDate=false;
                    }else{
                        $scope.changeanchoredAwayDate=true;
                    }
                    
                    if(result.oldarrivalReportBean.pilotOnBoardDate == result.newarrivalReportBean.pilotOnBoardDate){
                        $scope.changepilotOnBoardDate=false;
                    }else{
                        $scope.changepilotOnBoardDate=true;
                    }
                    
                    if(result.oldarrivalReportBean.pilotAway == result.newarrivalReportBean.pilotAway){
                        $scope.changepilotAway=false;
                    }else{
                        $scope.changepilotAway=true;
                    }
                    
                    if(result.oldarrivalReportBean.forward == result.newarrivalReportBean.forward){
                        $scope.changeforward=false;
                    }else{
                        $scope.changeforward=true;
                    }
                    
                    if(result.oldarrivalReportBean.expectDepartDate == result.newarrivalReportBean.expectDepartDate){
                        $scope.changeexpectDepartDate=false;
                    }else{
                        $scope.changeexpectDepartDate=true;
                    }
                    
                    if(result.oldarrivalReportBean.tug1 == result.newarrivalReportBean.tug1){
                        $scope.changetug1=false;
                    }else{
                        $scope.changetug1=true;
                    }
                    
                    if(result.oldarrivalReportBean.tug2 == result.newarrivalReportBean.tug2){
                        $scope.changetug2=false;
                    }else{
                        $scope.changetug2=true;
                    }
                    
                    if(result.oldarrivalReportBean.tug4 == result.newarrivalReportBean.tug4){
                        $scope.changetug4=false;
                    }else{
                        $scope.changetug4=true;
                    }
                    
                    if(result.oldarrivalReportBean.tugBirthTime == result.newarrivalReportBean.tugBirthTime){
                        $scope.changetugBirthTime=false;
                    }else{
                        $scope.changetugBirthTime=true;
                    }
                    
                    if(result.oldarrivalReportBean.tug4 == result.newarrivalReportBean.tug4){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.tug4 == result.newarrivalReportBean.tug4){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.tug4 == result.newarrivalReportBean.tug4){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if(result.oldarrivalReportBean.tug4 == result.newarrivalReportBean.tug4){
                        $scope.change=false;
                    }else{
                        $scope.change=true;
                    }
                    
                    if($scope.oldarrivalReport.dieselPrice != $scope.arrivalReport.dieselPrice){      
                        $scope.showDieselPrice = true;

                    }
                    
                    // ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port)
                    
                    if($scope.oldarrivalReport.firstLineAshore != $scope.arrivalReport.firstLineAshore){      
                        $scope.showFirstLineAshore = true;
                    }
                    
                    // END
                    
                    // ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA)
                    
                    if($scope.oldarrivalReport.arrivalSpeedBoatHrs != $scope.arrivalReport.arrivalSpeedBoatHrs){      
                        $scope.showArrivalSpeedBoatHrs =true;
                    }
                    
                    // END
                	
                	// ADDED BY SUNDAR FOR INCCU PORT START [INCCU port Report - Update] -- (PORT TARIFF NEW Request - INCCU - TT2500045)
                	
                	if($scope.oldarrivalReport.nsdIdleBerthDate != $scope.arrivalReport.nsdIdleBerthDate){      
                        $scope.showNsdIdleBerthDate =true;
                    }
                    if($scope.oldarrivalReport.nsdIdleUnberthDate != $scope.arrivalReport.nsdIdleUnberthDate){      
                        $scope.showNsdIdleUnberthDate =true;
                    }
                    if($scope.oldarrivalReport.neapingPriority != $scope.arrivalReport.neapingPriority){      
                        $scope.showNeapingPriority = true;
                    }

					// ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023)
					
					if($scope.oldarrivalReport.numberOfRopesUsed != $scope.arrivalReport.numberOfRopesUsed){      
					    $scope.showNumberOfRopesUsed =true;
					}
                    
                    // END

//					// ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034)
//
//					if($scope.oldarrivalReport.additionalTugUsed != $scope.arrivalReport.additionalTugUsed){      
//					    $scope.showAdditionalTugUsed =true;
//					}
					
					if(result.oldarrivalReportBean.harbourDateFoQty == result.newarrivalReportBean.harbourDateFoQty){ $scope.changeharbourDateFoQty=false; } else { $scope.changeharbourDateFoQty=true; }
					if(result.oldarrivalReportBean.harbourDateDoQty == result.newarrivalReportBean.harbourDateDoQty){ $scope.changeharbourDateDoQty=false; } else { $scope.changeharbourDateDoQty=true; }

					if(result.oldarrivalReportBean.pilotStationDateFoQty == result.newarrivalReportBean.pilotStationDateFoQty){ $scope.changepilotStationDateFoQty=false; } else { $scope.changepilotStationDateFoQty=true; }
					if(result.oldarrivalReportBean.pilotStationDateDoQty == result.newarrivalReportBean.pilotStationDateDoQty){ $scope.changepilotStationDateDoQty=false; } else { $scope.changepilotStationDateDoQty=true; }

					if(result.oldarrivalReportBean.anchorDropDate == result.newarrivalReportBean.anchorDropDate){ $scope.changeanchorDropDate=false; } else { $scope.changeanchorDropDate=true; }
					if(result.oldarrivalReportBean.anchorDropFoQty == result.newarrivalReportBean.anchorDropFoQty){ $scope.changeanchorDropFoQty=false; } else { $scope.changeanchorDropFoQty=true; }
					if(result.oldarrivalReportBean.anchorDropDoQty == result.newarrivalReportBean.anchorDropDoQty){ $scope.changeanchorDropDoQty=false; } else { $scope.changeanchorDropDoQty=true; }

					if(result.oldarrivalReportBean.anchoredDateFoQty == result.newarrivalReportBean.anchoredDateFoQty){ $scope.changeanchoredDateFoQty=false; } else { $scope.changeanchoredDateFoQty=true; }
					if(result.oldarrivalReportBean.anchoredDateDoQty == result.newarrivalReportBean.anchoredDateDoQty){ $scope.changeanchoredDateDoQty=false; } else { $scope.changeanchoredDateDoQty=true; }

					if(result.oldarrivalReportBean.anchoredAwayDateFoQty == result.newarrivalReportBean.anchoredAwayDateFoQty){ $scope.changeanchoredAwayDateFoQty=false; } else { $scope.changeanchoredAwayDateFoQty=true; }
					if(result.oldarrivalReportBean.anchoredAwayDateDoQty == result.newarrivalReportBean.anchoredAwayDateDoQty){ $scope.changeanchoredAwayDateDoQty=false; } else { $scope.changeanchoredAwayDateDoQty=true; }

					if(result.oldarrivalReportBean.pilotOnBoardDateFoQty == result.newarrivalReportBean.pilotOnBoardDateFoQty){ $scope.changepilotOnBoardDateFoQty=false; } else { $scope.changepilotOnBoardDateFoQty=true; }
					if(result.oldarrivalReportBean.pilotOnBoardDateDoQty == result.newarrivalReportBean.pilotOnBoardDateDoQty){ $scope.changepilotOnBoardDateDoQty=false; } else { $scope.changepilotOnBoardDateDoQty=true; }

					if(result.oldarrivalReportBean.birthedOnDateFoQty == result.newarrivalReportBean.birthedOnDateFoQty){ $scope.changebirthedOnDateFoQty=false; } else { $scope.changebirthedOnDateFoQty=true; }
					if(result.oldarrivalReportBean.birthedOnDateDoQty == result.newarrivalReportBean.birthedOnDateDoQty){ $scope.changebirthedOnDateDoQty=false; } else { $scope.changebirthedOnDateDoQty=true; }

					if(result.oldarrivalReportBean.pilotAwayFoQty == result.newarrivalReportBean.pilotAwayFoQty){ $scope.changepilotAwayFoQty=false; } else { $scope.changepilotAwayFoQty=true; }
					if(result.oldarrivalReportBean.pilotAwayDoQty == result.newarrivalReportBean.pilotAwayDoQty){ $scope.changepilotAwayDoQty=false; } else { $scope.changepilotAwayDoQty=true; }
                    
                    for(var i=0;i<$scope.oldbunkerTypeList.length;i++){
                        
                        
                        if($scope.oldbunkerTypeList[i].quantityRate != $scope.bunkerTypeList[i].quantityRate){            
                           
                            if($scope.bunkerTypeList[i].bunkerDescription == 'Fuel Oil'){
                                $scope.showfuelquantityRate = true;    
                            }
                            
                            if($scope.bunkerTypeList[i].bunkerDescription == 'Gas Oil'){
                                $scope.showgasquantityRate = true;    
                            } 
                            
                            if($scope.bunkerTypeList[i].bunkerDescription == 'Fresh Water'){
                                $scope.showwaterquantityRate = true;    
                            } 
                            
                            if($scope.bunkerTypeList[i].bunkerDescription == 'Miscellaneous'){
                                $scope.showmiscellaneousquantityRate = true;    
                            } 
                            
                            if($scope.bunkerTypeList[i].bunkerDescription == 'FO BARGING FEE'){
                                $scope.showfobargingquantityrate = true;    
                            } 
                            
                            if($scope.bunkerTypeList[i].bunkerDescription == 'GO BARGING FEE'){
                                $scope.showgobargingquantityrate = true;    
                            } 
                            
                            if($scope.bunkerTypeList[i].bunkerDescription == 'Artillery'){
                                $scope.showartilleryquantityRate = true;    
                            } 
                            
                            if($scope.bunkerTypeList[i].bunkerDescription == 'Industrial'){
                                $scope.showindustrialquantityrate = true;    
                            } 
                                    
                            
                             
                        }
                    }
                    
                    
                }else{
                    console.log(result);   
                }
                
        
    
            });
            
        }
      
        
        
        $scope.toggleBlockold = function(blockId) {
            $('#'+blockId).slideToggle(10);
    }
    $("div[id$='Block']").slideToggle(10);
    
    $scope.toggleBlocknew = function(blockId) {
        $('#'+blockId).slideToggle(10);
}
$("div[id$='Block']").slideToggle(10);

        
        
        
    $scope.cancel = function() {
        $state.go('app.operations.vesselreport.vesselarrivalcorrection');
    }

});

app.controller('vesselarrivalestimateCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,ngDialog, $timeout) {
   
  
  //check Condition duplicate Ends
    
    $scope.arrivalReport.isCheck = false;
  
    $scope.confirm = function(){
        $scope.arrivalReport.isCheck = true;
        $http.post('app/operations/arrivalreport/finalapprove', $scope.arrivalReport).success(function(result) {
            if (result.success == false) {
                logger.logSuccess("Second Level Approved successfully!");
                $scope.closeDialog();

            } else {
               
                logger.logSuccess("Second Level Approved successfully!");
                $scope.closeDialog();

            }
        }).error(function(data) {
            $scope.arrivalReport.isCheck = false;

        });
    }
    
    $scope.reject = function(){
        $http.post('app/operations/arrivalreport/finalreject', $scope.arrivalReport).success(function(result) {
            if (result.success == false) {
                logger.logSuccess("Second Level Rejected successfully!");
                $scope.closeDialog();

            } else {
               
               
                logger.logSuccess("Second Level Rejected successfully!");
                $scope.closeDialog();
            }
        });
    }
    
    $scope.closeDialog = function(){
        ngDialog.close();
        $scope.saveClick=false;
    }
});
