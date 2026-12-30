'use strict';
app.controller('vesselDepartureListCtrl', function($scope, $timeout, $rootScope, $http, $location, logger,
        $log, ngDialog, utilsService, $injector, sharedProperties,$state, toaster, validationService,$controller) {
    
    var inputs = document.getElementsByClassName('form-control input-sm p-tb-14 bg-white rounded padder');
    for(var i = 0; i < inputs.length; i++) {
        inputs[i].disabled = false;
    }

    
        $http.get('app/vesselMaster/vesseldeplist').success(function(data) {
            console.log(data);
            $scope.rowCollection=data.vesseldepList; 
            $scope.userId= data.userId;
            //forloop date time split
            for(var i =0;i<data.vesseldepList.length;i++){
                var dateSplitted = data.vesseldepList[i].departureDate.split(" ");
                var dateSplitted1 = dateSplitted[0].split("/").reverse().join("/");
                var  ms = Date.parse(dateSplitted1+ " " +dateSplitted[1]);
                console.log(dateSplitted +" : " +ms)
                data.vesseldepList[i].id1=ms;
                
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    
        
        
        $scope.approve1 = function(id){
            $scope.crreqid =  id;
            $location.url('/operations/vesselreport/vesseldeparturecorrection/approve1?id=' + $scope.crreqid);

           
        }
        
        $scope.approve2 = function(id){
            $scope.crreqid =  id;
            $location.url('/operations/vesselreport/vesseldeparturecorrection/approve2?id=' + $scope.crreqid);

          /*  $http.get('app/operations/departurereport/approve2?id=' + $scope.crreqid).success(function(datas) {         
               if(datas.success){
                   logger.logSuccess("Approved Successfully!");
                   $state.reload();
               }else{
                   logger.logError("Error in Approved");
                   $state.reload();
               }       
            }).error(function(datas){
            logger.logError("Error");
        });*/
        }
        
        $scope.mail = function(id){
            $scope.crreqid =  id;
            $http.get('app/operations/departurereport/resendMail?id=' + $scope.crreqid).success(function(datas) {     
                    
               if(datas.success){
                   logger.logSuccess("Mail Send Successfully!");
                   $state.reload();
               }else{
                   logger.logError("Error in Mail");
                   $state.reload();
               }       
            }).error(function(datas){
            logger.logError("Error");
        });
        }
        
        $scope.view = function(id) {
            $scope.rowId =  id;
            $location.url('/operations/vesselreport/vesseldeparturecorrection/view?id=' + $scope.rowId);
        };
        
        $scope.cnTypeList = [];
        $scope.cnTypeList = [ {
            id : 'Agent',
            text : 'Agent'
        }, {
            id : 'FOC',
            text : 'FOC'
        } ];

        $scope.$watch('departureReport.cntype', function(newValue, oldValue) {
            if (newValue == 'Agent') {
                $scope.departureReport.cost = 50;
            } else {
                $scope.departureReport.cost = 0;
            }
        });
        
        
        $scope.firstapprove = function(departureReport) {

            $http.post('app/operations/departurereport/approveLevelManual', $scope.departureReport).success(function(result) {

                if (result.success == true) {

                    logger.logSuccess("Approved successfully!");
                    $scope.cancel();
                    
                    // adding
                    
                    /*console.log(result);
                    if(result.estimates != null){
                    $scope.estimates = result.estimates;
                    if(result.estimates.portCostList != null){
                        $scope.portCostList = result.estimates.portCostList;
                        }
                    }
                   
                    $scope.slotCostDtlList = data.slotCostDtlList; 
                    $scope.slotCostDtlObj=data.slotCostDtl;
                    console.log("Estimate slot cost dtl");
                    console.log($scope.slotCostDtlList);
                    ngDialog.open({
                        scope : $scope,
                        template : 'vesseldepartureestimatepopupdialogbox',
                        controller : $controller('vesseldepartureestimateCtrl', {
                            $scope : $scope
                        }),
                        className : 'ngdialog-theme-plain',
                        showClose : false,
                        closeByDocument : false,
                        closeByEscape : false,
                        preCloseCallback : $scope.getList
                        
                    });*/

                }

                else {
                    logger.logError("Please try again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });

        }

        $scope.firstreject = function(departureReport) {

            $http.post('app/operations/departurereport/rejectLevelManual', $scope.departureReport).success(function(result) {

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
        
        $scope.estimatesbunkerFOCost = {
                
                fuelOilCost : '',
                fuelOilCostcrt : '',
                fuelOilCostbalance : ''
                
        };
        
        $scope.estimatesbunkerGOCost = {
                
                gasOilCost : '',
                gasOilCostcrt : '',
                gasOilCostbalance : ''
                
        };
        
        $scope.estimatescharterHireCost = {
                
                charterHireCost : '',
                charterHireCostcrt : '',
                charterHireCostbalance : ''
                
        };
       
      $scope.isSubmitCheck = false;
        
      $scope.secondapprove = function(arrivalReport) {
		
		if($scope.departureReport.cntype == null || $scope.departureReport.cntype == undefined || $scope.departureReport.cntype.trim() == "") {
			logger.logError("Enter Cost type!");
			return;
		}
          
        $scope.isSubmitCheck = true;

        $http.post('app/operations/departurereport/approveLevel2Manual', $scope.departureReport).success(function(result) {
			
			if(result != null && result.success == false && result.message == 'Enter Cost type') {
				$scope.isSubmitCheck = false;
				logger.logError("Enter Cost type!");
				return;
			}
			
            console.log(result);
            if (result.estimates != null) {
                $scope.estimates = result.estimates;
                if (result.estimates.portCostList != null) {
                    $scope.portCostList = result.estimates.portCostList;
                }
            }
            
            if (result.estimatesbunkerFOCost == null) {
                $scope.estimatesbunkerFOCost.fuelOilCost = 0.0;
                $scope.estimatesbunkerFOCost.fuelOilCostcrt = 0.0;
                $scope.estimatesbunkerFOCost.fuelOilCostbalance = 0.0;
            } else {
                $scope.estimatesbunkerFOCost = result.estimatesbunkerFOCost;
            }

            if (result.estimatesbunkerGOCost == null) {
                $scope.estimatesbunkerGOCost.gasOilCost = 0.0;
                $scope.estimatesbunkerGOCost.gasOilCostcrt = 0.0;
                $scope.estimatesbunkerGOCost.gasOilCostbalance = 0.0;
            } else {
                $scope.estimatesbunkerGOCost = result.estimatesbunkerGOCost;
            }

            if (result.estimatescharterHireCost == null) {
                $scope.estimatescharterHireCost.charterHireCost = 0.0;
                $scope.estimatescharterHireCost.charterHireCostcrt = 0.0;
                $scope.estimatescharterHireCost.charterHireCostbalance = 0.0;
            } else {
                $scope.estimatescharterHireCost = result.estimatescharterHireCost;
            }

            /*
             * $scope.slotCostDtlList = data.slotCostDtlList;
             * $scope.slotCostDtlObj=data.slotCostDtl; console.log("Estimate
             * slot cost dtl"); console.log($scope.slotCostDtlList);
             */
            ngDialog.open({
                scope : $scope,
                template : 'vesseldepartureestimatepopupdialogbox',
                controller : $controller('vesseldepartureestimateCtrl', {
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

      /*
         * $scope.secondapprove = function(departureReport) {
         * 
         * $http.post('app/operations/departurereport/approveLevel2Manual',
         * $scope.departureReport).success(function(result) {
         * 
         * if (result.success == true) {
         * 
         * logger.logSuccess("Second Level Approved successfully!");
         * $scope.cancel();
         *  }
         * 
         * else { logger.logError("Please try again"); } }).error(function(data) {
         * logger.logError("Error Please Try Again"); });
         *  }
         */

        $scope.secondreject = function(departureReport) {

            $http.post('app/operations/departurereport/rejectLevel2Manual', $scope.departureReport).success(function(result) {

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
       
        $scope.crreqid = $location.search().id;
        if ($scope.crreqid != null && $scope.crreqid != undefined ) {
            
            $http.get('app/operations/departurereport/editdeparture?id=' + $scope.crreqid).success(function(result) {
                
                if(result.success){
                    console.log(result);   
                    
                    $scope.departureReport = result.newdepartureReportBean;
                    $scope.departureReport.noOfTugsForSailing = result.newdepartureReportBean.noOfTugsForSailing.toString();
                    $scope.departureReport.portStayDays = result.newdepartureReportBean.portStayDays;
                    $scope.departureReport.portStayHours = result.newdepartureReportBean.portStayHours;
                    $scope.hourList = result.hourList;
                    $scope.minuteList = result.minuteList;
                    $scope.isEdit = true;
                    if($scope.departureReport.goStatus == 'A'){
                      $scope.isGOApproved = true;
                    }
                    if($scope.departureReport.foStatus == 'A'){
                        $scope.isFOApproved = true;
                     }
                   // console.log($scope.newdepartureReportBean)
               
                   $scope.newdepartureReport = result.newdepartureReportBean;
                   $scope.correctionReqId = result.department_id;
                   $scope.olddepartureReport = result.olddepartureReportBean;
                   
					$http.get('app/operations/departurereport/editdeparture1?id=' + $scope.crreqid).success(function(result) {
						$scope.departureReport = result.newdepartureReportBean;
						$scope.newdepartureReport = result.newdepartureReportBean;
						$scope.correctionReqId = result.department_id;
						$scope.olddepartureReport = result.olddepartureReportBean;
					});
                }else{
                    console.log(result); 
                }
                
                $scope.showdepartureDate = false;
                $scope.showcommencedLoading = false;
                $scope.showcompletedLoading = false;
                $scope.showcommencedDischarge = false;    
                $scope.showpobForSailing = false;
                $scope.showvesselReadyForSail =false;
                $scope.showcompletedDischarge =false;
                $scope.showcosp =false;
                $scope.showvesselUnberthed =false;
                $scope.showsailingDelayHrs =false;
                $scope.showsailingDelayMin =false;
                $scope.showvesselRelatedHrs =false;
                $scope.showvesselRelatedMin =false;
                $scope.showoperationalDelayHrs = false;
                $scope.showoperationalDelayMins =false;
                $scope.showtug1Hour =false;
                $scope.showtug1Min =false;
                $scope.showportStayHours =false;
                $scope.showportStayMins =false;
                $scope.showdftAft =false;
                $scope.showdftFwd =false;
                $scope.showetaNextPort =false;
                $scope.showspeed =false;
                $scope.showmiscellaneousCost =false;
                $scope.showhatchCoverMoves =false;
                $scope.showtotalHatchCoverMoves =false;
                $scope.shownextport =false;
                $scope.showgearBox =false;
                $scope.showgearBox20 =false;
                $scope.showgearBox40 =false;
                $scope.showancillaries =false;
                $scope.showslotLoss =false;
                $scope.showfoConsumpionQty =false;
                $scope.showgoConsumptionQty =false;
                $scope.showfuelSuppliedDate =false;    
                $scope.showfoSuppliedQty =false;
                $scope.showfoSuppliedRate =false;
                $scope.showgoSuppliedQty =false;    
                $scope.showgoSuppliedRate =false;
                
                $scope.showlsMgoQty =false;
                $scope.showlsMgoRate =false;
                $scope.showvlsFoQty =false;
                $scope.showvlsFoRate =false;
                $scope.showNoOfPilotage =false;
                
                $scope.showpilotHrs =false;
                $scope.showmoorBoattHrs =false;
                $scope.showonDeck =false;
                $scope.showunderDeck =false;
                $scope.shownumOfBerth =false;    
                $scope.showtug1Hour = false;
                $scope.showtug1Min = false;
                $scope.showtug2Hour = false;
                $scope.showtug2Min = false;
                $scope.showtug3Hour = false;
                $scope.showtug3Min = false;
                $scope.showtug4Hour = false;
                $scope.showtug4Min = false;
                
                $scope.showreceivedfuelquantityRate = false;
                $scope.showreceivedgasquantityRate = false;
                $scope.showreceivedwaterquantityRate = false;
                $scope.showreceivedmiscellaneousquantityRate = false;
                $scope.showreceivedfobargingquantityrate = false;
                $scope.showreceivedgobargingquantityrate = false;
                $scope.showreceivedartilleryquantityRate = false;
                $scope.showreceivedindustrialquantityrate = false;
                
                $scope.showrobArrivalfuelquantityRate = false;
                $scope.showrobArrivalgasquantityRate = false;
                $scope.showrobArrivalwaterquantityRate = false;
                $scope.showrobArrivalmiscellaneousquantityRate = false;
                $scope.showrobArrivalfobargingquantityrate = false;
                $scope.showrobArrivalgobargingquantityrate = false;
                $scope.showrobArrivalartilleryquantityRate = false;
                $scope.showrobArrivalindustrialquantityrate = false;
                
                $scope.showdeparturefuelquantityRate = false;
                $scope.showdeparturegasquantityRate = false;
                $scope.showdeparturewaterquantityRate = false;
                $scope.showdeparturemiscellaneousquantityRate = false;
                $scope.showdeparturefobargingquantityrate = false;
                $scope.showdeparturegobargingquantityrate = false;
                $scope.showdepartureartilleryquantityRate = false;
                $scope.showdepartureindustrialquantityrate = false;
                
                $scope.showusedCranes = false;
                $scope.showtotalCraneWrkHrs = false;
                $scope.showtotalMoves = false;
                $scope.shownetProductvity = false;
                $scope.showremarks = false;
                $scope.showestimateOverTime =false;   
                $scope.showLightingDues =false;
                
                $scope.showDieselPrice =false;
                $scope.showCustomsOvertimeHrsLoading =false;
                $scope.showCustomsOvertimeHrsDischarge =false;
                $scope.showLashingUnlashingEmptyCont =false;
                $scope.showLashingUnlashingFullCont =false;
                $scope.showItt20Container =false;
                $scope.showItt40Container =false;
                $scope.showItt45Container =false;
				$scope.showIttEmpty20Container =false;
				$scope.showIttEmpty40Container =false;
                $scope.showHkgTugInTime =false;
                $scope.showHkgTugOutTime =false;
                $scope.showBunkerAdjHours =false;
                $scope.showLashingUnlashing =false;
                $scope.showNmOverTenMiles =false;
                $scope.showNoOfWatchman =false;
                $scope.showNoOfShift =false;
                $scope.showShifting =false;
                $scope.showAdditionalShifting =false;
                $scope.showDardanellesPassage =false;
                $scope.showTugServiceWithoutShipAid =false;
                $scope.showTugPushing =false;
                $scope.showTugOvertime =false;
                $scope.showDoubleBanging =false;
                $scope.showNsdIdleBerthDate =false;
                $scope.showNsdIdleUnberthDate =false;
                $scope.showCraneOtHours =false;
                $scope.showSuezCanalTransitCharges =false;
                $scope.showLastLineAshore =false;
                $scope.showBerthOneAndTwo =false;
                $scope.showDepartureSpeedBoatHrs =false;
                $scope.showShorePowerUsage =false;
                $scope.showLashingUnlashingContainerCountOnHoliday =false;
                $scope.showReHatchCover =false;
                $scope.showAdditionalTugUsed =false;
                $scope.showMotorBoatUsedDays =false;
                $scope.showLashingUnlashingContainerCountAfterMidNight =false;
                $scope.showHatchCoverMovesDuringTheHoliday =false;
                $scope.showHatchCoverMovesAfterMidNight =false;
                $scope.showNoOfGangsUsed =false;
                $scope.showNumberOfMarineEventAlert =false;
                $scope.showShipGarbageVolume =false;
				$scope.showNumberOfRopesUsed = false;
				$scope.showTotalOilConsumption = false;
				$scope.showFuelPriceForMgo = false;
				$scope.showLashingUnlashingCtnr = false;
				$scope.showHatchCoverOvertimeShift = false;
				$scope.showNoOfOvertimeHatchesShift1 = false;
				$scope.showNoOfOvertimeHatchesShift2 = false;
				$scope.showNoOfOvertimeHatchesShift3 = false;
				$scope.showNoOfOvertimeHatchesShift4 = false;
				$scope.showScnt = false;
				$scope.showSdrRate = false;
				$scope.showTiresOnDeck = false;
				$scope.showSouthBondVessel = false;
				$scope.showNorthBondVessel = false;
				$scope.showBerthToBerthShifting = false;
				$scope.showHatchCoverCbmM3 = false;
                
                //check Condition duplicate Starts
               
                if($scope.olddepartureReport.departureDate != $scope.newdepartureReport.departureDate){      
                    $scope.showdepartureDate =true;

                }
                if($scope.olddepartureReport.commencedLoading != $scope.newdepartureReport.commencedLoading){      
                    $scope.showcommencedLoading =true;

                }
                if($scope.olddepartureReport.commencedDischarge != $scope.newdepartureReport.commencedDischarge){      
                    $scope.showcommencedDischarge =true;

                }
                if($scope.olddepartureReport.pobForSailing != $scope.newdepartureReport.pobForSailing){      
                    $scope.showpobForSailing =true;

                }
                if($scope.olddepartureReport.vesselReadyForSail != $scope.newdepartureReport.vesselReadyForSail){      
                    $scope.showvesselReadyForSail =true;

                }
                if($scope.olddepartureReport.completedDischarge != $scope.newdepartureReport.completedDischarge){      
                    $scope.showcompletedDischarge =true;

                }
                if($scope.olddepartureReport.cosp != $scope.newdepartureReport.cosp){      
                    $scope.showcosp =true;

                }
                if($scope.olddepartureReport.vesselUnberthed != $scope.newdepartureReport.vesselUnberthed){      
                    $scope.showvesselUnberthed =true;

                }
                if($scope.olddepartureReport.sailingDelayHrs != $scope.newdepartureReport.sailingDelayHrs){      
                    $scope.showsailingDelayHrs =true;

                }
                if($scope.olddepartureReport.sailingDelayMin != $scope.newdepartureReport.sailingDelayMin){      
                    $scope.showsailingDelayMin =true;

                }if($scope.olddepartureReport.vesselRelatedHrs != $scope.newdepartureReport.vesselRelatedHrs){      
                    $scope.showvesselRelatedHrs =true;

                }if($scope.olddepartureReport.vesselRelatedMin != $scope.newdepartureReport.vesselRelatedMin){      
                    $scope.showvesselRelatedMin =true;

                }if($scope.olddepartureReport.operationalDelayHrs != $scope.newdepartureReport.operationalDelayHrs){      
                    $scope.showoperationalDelayHrs = true;
                    

                }if($scope.olddepartureReport.operationalDelayMin != $scope.newdepartureReport.operationalDelayMin){      
                    $scope.showoperationalDelayMins =true;
                    

                }
                if($scope.olddepartureReport.portStayHours != $scope.newdepartureReport.portStayHours){      
                    $scope.showportStayHours = true;
                }
                if($scope.olddepartureReport.portStayMins != $scope.newdepartureReport.portStayMins){      
                    $scope.showportStayMins =true;
                }  
                
                if($scope.olddepartureReport.dftAft != $scope.newdepartureReport.dftAft){      
                    $scope.showdftAft =true;
                }      
                
                if($scope.olddepartureReport.dftFwd != $scope.newdepartureReport.dftFwd){      
                    $scope.showdftFwd =true;
                }  
                
                if($scope.olddepartureReport.nextport != $scope.newdepartureReport.nextport){      
                    $scope.shownextport =true;
                }  
                
                if($scope.olddepartureReport.etaNextPort != $scope.newdepartureReport.etaNextPort){      
                    $scope.showetaNextPort =true;
                }  
                
                if($scope.olddepartureReport.speed != $scope.newdepartureReport.speed){      
                    $scope.showspeed =true;
                }  
                
                if($scope.olddepartureReport.miscellaneousCost != $scope.newdepartureReport.miscellaneousCost){      
                    $scope.showmiscellaneousCost =true;
                } 
                
                if($scope.olddepartureReport.hatchCoverMoves != $scope.newdepartureReport.hatchCoverMoves){      
                    $scope.showhatchCoverMoves =true;
                } 
                
                if($scope.olddepartureReport.totalHatchCoverMoves != $scope.newdepartureReport.totalHatchCoverMoves){      
                    $scope.showtotalHatchCoverMoves =true;
                } 
                
                if($scope.olddepartureReport.gearBox != $scope.newdepartureReport.gearBox){      
                    $scope.showgearBox =true;
                } 
                
                if($scope.olddepartureReport.gearBox20 != $scope.newdepartureReport.gearBox20){      
                    $scope.showgearBox20 =true;
                } 
                
                if($scope.olddepartureReport.gearBox40 != $scope.newdepartureReport.gearBox40){      
                    $scope.showgearBox40 =true;
                } 
                
                if($scope.olddepartureReport.ancillaries != $scope.newdepartureReport.ancillaries){      
                    $scope.showancillaries =true;
                } 
                
                if($scope.olddepartureReport.slotLoss != $scope.newdepartureReport.slotLoss){      
                    $scope.showslotLoss =true;
                } 
                if($scope.olddepartureReport.foConsumpionQty != $scope.newdepartureReport.foConsumpionQty){      
                    $scope.showfoConsumpionQty =true;
                } 
                if($scope.olddepartureReport.goConsumptionQty != $scope.newdepartureReport.goConsumptionQty){      
                    $scope.showgoConsumptionQty =true;
                } 
                if($scope.olddepartureReport.fuelSuppliedDate != $scope.newdepartureReport.fuelSuppliedDate){      
                   
                    if($scope.olddepartureReport.fuelSuppliedDate == null && $scope.newdepartureReport.fuelSuppliedDate == ''){      
                        $scope.showfuelSuppliedDate =false;
                    }else{
                        $scope.showfuelSuppliedDate =true;
                    } 
                    
                   
                } 
                if($scope.olddepartureReport.foSuppliedQty != $scope.newdepartureReport.foSuppliedQty){      
                    $scope.showfoSuppliedQty =true;
                } 
                if($scope.olddepartureReport.foSuppliedRate != $scope.newdepartureReport.foSuppliedRate){      
                    $scope.showfoSuppliedRate =true;
                } 
                if($scope.olddepartureReport.goSuppliedQty != $scope.newdepartureReport.goSuppliedQty){      
                    $scope.showgoSuppliedQty =true;
                } 
                if($scope.olddepartureReport.goSuppliedRate != $scope.newdepartureReport.goSuppliedRate){      
                    $scope.showgoSuppliedRate =true;
                } 
                
                if($scope.olddepartureReport.lsMgoQty != $scope.newdepartureReport.lsMgoQty){      
                    $scope.showlsMgoQty =true;
                } 
                if($scope.olddepartureReport.lsMgoRate != $scope.newdepartureReport.lsMgoRate){      
                    $scope.showlsMgoRate =true;
                } 
                if($scope.olddepartureReport.vlsFoQty != $scope.newdepartureReport.vlsFoQty){      
                    $scope.showvlsFoQty =true;
                } 
                if($scope.olddepartureReport.vlsFoRate != $scope.newdepartureReport.vlsFoRate){      
                    $scope.showvlsFoRate =true;
                } 
                if($scope.olddepartureReport.noOfPilotage != $scope.newdepartureReport.noOfPilotage){      
                    $scope.showNoOfPilotage =true;
                }
                
                if($scope.olddepartureReport.dieselPrice != $scope.departureReport.dieselPrice){      
                    $scope.showDieselPrice =true;
                }
                if($scope.olddepartureReport.customsOvertimeHrsLoading != $scope.departureReport.customsOvertimeHrsLoading){      
                    $scope.showCustomsOvertimeHrsLoading =true;
                }
                if($scope.olddepartureReport.customsOvertimeHrsDischarge != $scope.departureReport.customsOvertimeHrsDischarge){      
                    $scope.showCustomsOvertimeHrsDischarge =true;
                }
                
                // ADDED BY SUGAND
                
                if($scope.olddepartureReport.lashingUnlashingEmptyCont != $scope.departureReport.lashingUnlashingEmptyCont){      
                    $scope.showLashingUnlashingEmptyCont =true;
                }
                if($scope.olddepartureReport.lashingUnlashingFullCont != $scope.departureReport.lashingUnlashingFullCont){      
                    $scope.showLashingUnlashingFullCont =true;
                }
                
                // END
                
                // ADDED BY SUNDAR FOR CICT PORT
                
                if($scope.olddepartureReport.itt20Container != $scope.departureReport.itt20Container){      
                    $scope.showItt20Container =true;
                }
                if($scope.olddepartureReport.itt40Container != $scope.departureReport.itt40Container){      
                    $scope.showItt40Container =true;
                }
                if($scope.olddepartureReport.itt45Container != $scope.departureReport.itt45Container){      
                    $scope.showItt45Container =true;
                }

				// ADDED BY JAWAHIR FOR IMICT PORT (TT2500098)

				if($scope.olddepartureReport.ittEmpty20Container != $scope.departureReport.ittEmpty20Container){      
				    $scope.showIttEmpty20Container =true;
				}
				if($scope.olddepartureReport.ittEmpty40Container != $scope.departureReport.ittEmpty40Container){      
				    $scope.showIttEmpty40Container =true;
				}
                
                // END
                
                // ADDED BY SUNDAR FOR CNDCB PORT
                
                if($scope.olddepartureReport.hkgTugInTime != $scope.departureReport.hkgTugInTime){      
                    $scope.showHkgTugInTime =true;
                }
                if($scope.olddepartureReport.hkgTugOutTime != $scope.departureReport.hkgTugOutTime){      
                    $scope.showHkgTugOutTime =true;
                }
                
                // END
                
                // ADDED BY SUNDAR FOR PSA PORT
                
                if($scope.olddepartureReport.bunkerAdjHours != $scope.departureReport.bunkerAdjHours){      
                    $scope.showBunkerAdjHours = true;
                }
                
                if($scope.olddepartureReport.numberOfMarineEventAlert != $scope.departureReport.numberOfMarineEventAlert){      
                    $scope.showNumberOfMarineEventAlert = true;
                }
                
                // END
                
                // ADDED BY SUNDAR FOR CITPL PORT (Lashing / Unlashing - CITPL) && (Lashing and Unlashing charges at YEADE port)
                
                if($scope.olddepartureReport.lashingUnlashing != $scope.departureReport.lashingUnlashing){      
                    $scope.showLashingUnlashing = true;
                }
                
                // END
                
                // ADDED BY SUNDAR FOR CHINA PORTS (Pilotage -China)
                
                if($scope.olddepartureReport.nmOverTenMiles != $scope.departureReport.nmOverTenMiles){      
                    $scope.showNmOverTenMiles = true;
                }
                
                // END
                
                // ADDED BY SUNDAR FOR OMSOH PORT (Port Tariff - OMSOH)
                
                if($scope.olddepartureReport.craneOtHours != $scope.departureReport.craneOtHours){      
                    $scope.showCraneOtHours = true;
                }
                
                // END
                
                // ADDED BY SUNDAR FOR EGSUZ PORT (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
                
                if($scope.olddepartureReport.suezCanalTransitCharges != $scope.departureReport.suezCanalTransitCharges){      
                    $scope.showSuezCanalTransitCharges = true;
                }
                
                // END
                
                // ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port)
                
                if($scope.olddepartureReport.lastLineAshore != $scope.departureReport.lastLineAshore){      
                    $scope.showLastLineAshore =true;
                }
                
                // END
                
                // ADDED BY SUNDAR FOR PICT & SAPT PORT (ATTENDANCE FEES _ SAPT & PICT)
                
                if($scope.olddepartureReport.berthOneAndTwo != $scope.departureReport.berthOneAndTwo){      
                    $scope.showBerthOneAndTwo = true;
                }
                
                // END
                
                // ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA)
                
                if($scope.olddepartureReport.departureSpeedBoatHrs != $scope.departureReport.departureSpeedBoatHrs){      
                    $scope.showDepartureSpeedBoatHrs = true;
                }
                
                // END
                
                // ADDED BY SUNDAR FOR MOROCCO PORTS (Morocco PORT Tariff)
                
                if($scope.olddepartureReport.noOfWatchman != $scope.departureReport.noOfWatchman){      
                    $scope.showNoOfWatchman = true;
                }
                
                if($scope.olddepartureReport.noOfShift != $scope.departureReport.noOfShift){      
                    $scope.showNoOfShift = true;
                }
                
                // END

				// ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023)

				if($scope.olddepartureReport.numberOfRopesUsed != $scope.departureReport.numberOfRopesUsed){      
				    $scope.showNumberOfRopesUsed = true;
				}

 				// END

				// ADDED BY PRATHAP FOR LIBYA PORT (TT2500077)

				if($scope.olddepartureReport.hatchCoverCbmM3 != $scope.departureReport.hatchCoverCbmM3){      
				    $scope.showHatchCoverCbmM3 = true;
				}
				
				// END

				// ADDED BY JAWAHIR FOR IDSUB PORT (TT2500047)

				if($scope.olddepartureReport.totalOilConsumption != $scope.departureReport.totalOilConsumption){      
				    $scope.showTotalOilConsumption = true;
				}

				// ADDED BY JAWAHIR FOR AECSP, AEKHL PORT (TT2500111)

				if($scope.olddepartureReport.fuelPriceForMgo != $scope.departureReport.fuelPriceForMgo){      
				    $scope.showFuelPriceForMgo = true;
				}

				// ADDED BY JAWAHIR FOR AECSP, AEKHL PORT (TT2500111)

				if($scope.olddepartureReport.lashingUnlashingCtnr != $scope.departureReport.lashingUnlashingCtnr){      
				    $scope.showLashingUnlashingCtnr = true;
				}				
				
				// ADDED BY JAWAHIR FOR ESCSP PORT (TT2500147)

				const areHatchCoverOvertimeShiftSame = $scope.olddepartureReport.hatchCoverOvertimeShift.join(',') === $scope.departureReport.hatchCoverOvertimeShift.join(',');

				if(!areHatchCoverOvertimeShiftSame){      
				    $scope.showHatchCoverOvertimeShift = true;
				}

				// ADDED BY JAWAHIR FOR ESCSP PORT (TT2500147)

				if($scope.olddepartureReport.noOfOvertimeHatchesShift1 != $scope.departureReport.noOfOvertimeHatchesShift1){      
				    $scope.showNoOfOvertimeHatchesShift1 = true;
				}

				if($scope.olddepartureReport.noOfOvertimeHatchesShift2 != $scope.departureReport.noOfOvertimeHatchesShift2){      
				    $scope.showNoOfOvertimeHatchesShift2 = true;
				}

				if($scope.olddepartureReport.noOfOvertimeHatchesShift3 != $scope.departureReport.noOfOvertimeHatchesShift3){      
				    $scope.showNoOfOvertimeHatchesShift3 = true;
				}

				if($scope.olddepartureReport.noOfOvertimeHatchesShift4 != $scope.departureReport.noOfOvertimeHatchesShift4){      
				    $scope.showNoOfOvertimeHatchesShift4 = true;
				}
				
				// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)

				if($scope.olddepartureReport.scnt != $scope.departureReport.scnt){      
				    $scope.showScnt = true;
				} 
				
				// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)

				if($scope.olddepartureReport.sdrRate != $scope.departureReport.sdrRate){      
				    $scope.showSdrRate = true;
				}
				
				// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)

				if($scope.olddepartureReport.southBondVessel != $scope.departureReport.southBondVessel){      
				    $scope.showSouthBondVessel = true;
				}
				
				// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)

				if($scope.olddepartureReport.northBondVessel != $scope.departureReport.northBondVessel){      
				    $scope.showNorthBondVessel = true;
				}
				
				// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)

				if($scope.olddepartureReport.tiresOnDeck != $scope.departureReport.tiresOnDeck){      
				    $scope.showTiresOnDeck = true;
				}

				// ADDED BY JAWAHIR FOR EGYPT PORTS (TT2500064)

				if($scope.olddepartureReport.berthToBerthShifting != $scope.departureReport.berthToBerthShifting){      
				    $scope.showBerthToBerthShifting = true;
				}

				
				// END
                
                if($scope.olddepartureReport.pilotHrs != $scope.newdepartureReport.pilotHrs){      
                    $scope.showpilotHrs =true;
                }
                if($scope.olddepartureReport.moorBoattHrs != $scope.newdepartureReport.moorBoattHrs){      
                    $scope.showmoorBoattHrs =true;
                }
                if($scope.olddepartureReport.onDeck != $scope.newdepartureReport.onDeck){      
                    $scope.showonDeck =true;
                }
                if($scope.olddepartureReport.underDeck != $scope.newdepartureReport.underDeck){      
                    $scope.showunderDeck =true;
                }
                if($scope.olddepartureReport.numOfBerth != $scope.newdepartureReport.numOfBerth){      
                    $scope.shownumOfBerth =true;
                }
                
                if($scope.olddepartureReport.sailingDelay != $scope.newdepartureReport.sailingDelay){      
                    $scope.showsailingDelay =true;
                }else{
                    $scope.showsailingDelay =false;

                }
                if($scope.olddepartureReport.vesselRelatedDelay != $scope.newdepartureReport.vesselRelatedDelay){      
                    $scope.showvesselRelatedDelay =true;
                }else{
                    $scope.showvesselRelatedDelay =false;

                }
                if($scope.olddepartureReport.operationalDelay != $scope.newdepartureReport.operationalDelay){      
                    $scope.showoperationalDelay =true;
                }else{
                    $scope.showoperationalDelay =false;

                }
                if($scope.olddepartureReport.noOfTugsForSailing != $scope.newdepartureReport.noOfTugsForSailing){      
                    $scope.shownoOfTugsForSailing =true;
                }else{
                    $scope.shownoOfTugsForSailing =false;

                }
                if($scope.olddepartureReport.tug1 != $scope.newdepartureReport.tug1){      
                    $scope.showtug1 =true;
                }else{
                    $scope.showtug1 =false;

                }
                if($scope.olddepartureReport.tug2 != $scope.newdepartureReport.tug2){      
                    $scope.showtug2 =true;
                }else{
                    $scope.showtug2 =false;

                }
                if($scope.olddepartureReport.tug3 != $scope.newdepartureReport.tug3){      
                    $scope.showtug3 =true;
                }else{
                    $scope.showtug3 =false;

                }
                
                if($scope.olddepartureReport.tug4 != $scope.newdepartureReport.tug4){      
                    $scope.showtug4 =true;
                }else{
                    $scope.showtug4 =false;

                }
                if($scope.olddepartureReport.totalUnBerthingTime != $scope.newdepartureReport.totalUnBerthingTime){      
                    $scope.showtotalUnBerthingTime =true;
                }else{
                    $scope.showtotalUnBerthingTime =false;

                }
                if($scope.olddepartureReport.tuesCheck != $scope.newdepartureReport.tuesCheck){      
                    $scope.showLightingDues =true;
                }else{
                    $scope.showLightingDues =false;

                }
                if($scope.olddepartureReport.shifting != $scope.departureReport.shifting){      
                    $scope.showShifting = true;
                }
                if($scope.olddepartureReport.additionalShifting != $scope.departureReport.additionalShifting){      
                    $scope.showAdditionalShifting = true;
                }
                if($scope.olddepartureReport.dardanellesPassage != $scope.departureReport.dardanellesPassage){      
                    $scope.showDardanellesPassage = true;
                }
                if($scope.olddepartureReport.tugServiceWithoutShipAid != $scope.departureReport.tugServiceWithoutShipAid){      
                    $scope.showTugServiceWithoutShipAid = true;
                }
                if($scope.olddepartureReport.tugPushing != $scope.departureReport.tugPushing){      
                    $scope.showTugPushing = true;
                }
                if($scope.olddepartureReport.tugOvertime != $scope.departureReport.tugOvertime){      
                    $scope.showTugOvertime = true;
                }
                
                //  ADDED BY SUNDAR FOR INCCU PORT [INCCU port Report - Update]
                
                if($scope.olddepartureReport.doubleBanging != $scope.departureReport.doubleBanging){      
                    $scope.showDoubleBanging = true;
                }
                if($scope.olddepartureReport.nsdIdleBerthDate != $scope.departureReport.nsdIdleBerthDate){      
                    $scope.showNsdIdleBerthDate =true;
                }
                if($scope.olddepartureReport.nsdIdleUnberthDate != $scope.departureReport.nsdIdleUnberthDate){      
                    $scope.showNsdIdleUnberthDate =true;
                }
                
                // END
                
                // ADDED BY SUNDAR FOR CNSHA PORT (CNSHA _ SHORE POWER CHARGES)
                
                if($scope.olddepartureReport.shorePowerUsage != $scope.departureReport.shorePowerUsage){      
                    $scope.showShorePowerUsage = true;
                }
                
                // END
                
                // ADDED BY SUNDAR FOR YEHOD PORT (PORT TARIFF UPDATION _YEHOD)
                
                if($scope.olddepartureReport.lashingUnlashingContainerCountOnHoliday != $scope.departureReport.lashingUnlashingContainerCountOnHoliday){      
                    $scope.showLashingUnlashingContainerCountOnHoliday = true;
                }
                
                if($scope.olddepartureReport.lashingUnlashingContainerCountAfterMidNight != $scope.departureReport.lashingUnlashingContainerCountAfterMidNight){      
                    $scope.showLashingUnlashingContainerCountAfterMidNight = true;
                }
                
                if($scope.olddepartureReport.reHatchCover != $scope.departureReport.reHatchCover){      
                    $scope.showReHatchCover = true;
                }
                
                if($scope.olddepartureReport.hatchCoverMovesDuringTheHoliday != $scope.departureReport.hatchCoverMovesDuringTheHoliday){      
                    $scope.showHatchCoverMovesDuringTheHoliday = true;
                }
                
                if($scope.olddepartureReport.hatchCoverMovesAfterMidNight != $scope.departureReport.hatchCoverMovesAfterMidNight){      
                    $scope.showHatchCoverMovesAfterMidNight = true;
                }
                
                // END
                
//                // ADDED BY SUNDAR FOR MYPKG PORT START (PORT TARIFF UPDATION _ MYPKG PORT ( ADDITIONAL TUG USAGE ))
//                
//                if($scope.olddepartureReport.additionalTugUsed != $scope.departureReport.additionalTugUsed){      
//                    $scope.showAdditionalTugUsed = true;
//                }
//                
//                // END
                
                // ADDED BY SUNDAR FOR EGPSE & EGPSD PORT (PORT TARIFF UPDATION _ EGPSE,EGPSD,EGALI,EGALY & EGDAM)
                
                if($scope.olddepartureReport.motorBoatUsedDays != $scope.departureReport.motorBoatUsedDays){      
                    $scope.showMotorBoatUsedDays = true;
                }
                
                // END
                
                // ADDED BY SUNDAR FOR EGPSE & EGPSD PORT (PORT TARIFF UPDATION _ EGPSE,EGPSD,EGALI,EGALY & EGDAM)
                
                if($scope.olddepartureReport.noOfGangsUsed != $scope.departureReport.noOfGangsUsed){      
                    $scope.showNoOfGangsUsed = true;
                }
                
                // END
                
                // ADDED BY SUNDAR FOR IDJKT PORT (SHIP GARBAGE COST AT IDJKT)
                
                if($scope.olddepartureReport.shipGarbageVolume != $scope.departureReport.shipGarbageVolume){      
                    $scope.showShipGarbageVolume = true;
                }
                
                if($scope.olddepartureReport.bunkerSupplyDate == $scope.newdepartureReport.bunkerSupplyDate){ $scope.changebunkerSupplyDate=false; } else { $scope.changebunkerSupplyDate=true; }
                if($scope.olddepartureReport.bunkerSupplyFoQty == $scope.newdepartureReport.bunkerSupplyFoQty){ $scope.changebunkerSupplyFoQty=false; } else { $scope.changebunkerSupplyFoQty=true; }
                if($scope.olddepartureReport.bunkerSupplyDoQty == $scope.newdepartureReport.bunkerSupplyDoQty){ $scope.changebunkerSupplyDoQty=false; } else { $scope.changebunkerSupplyDoQty=true; }

                if($scope.olddepartureReport.vesselReadyForSailFoQty == $scope.newdepartureReport.vesselReadyForSailFoQty){ $scope.changevesselReadyForSailFoQty=false; } else { $scope.changevesselReadyForSailFoQty=true; }
                if($scope.olddepartureReport.vesselReadyForSailDoQty == $scope.newdepartureReport.vesselReadyForSailDoQty){ $scope.changevesselReadyForSailDoQty=false; } else { $scope.changevesselReadyForSailDoQty=true; }

                if($scope.olddepartureReport.pobForSailingFoQty == $scope.newdepartureReport.pobForSailingFoQty){ $scope.changepobForSailingFoQty=false; } else { $scope.changepobForSailingFoQty=true; }
                if($scope.olddepartureReport.pobForSailingDoQty == $scope.newdepartureReport.pobForSailingDoQty){ $scope.changepobForSailingDoQty=false; } else { $scope.changepobForSailingDoQty=true; }

                if($scope.olddepartureReport.vesselUnberthedFoQty == $scope.newdepartureReport.vesselUnberthedFoQty){ $scope.changevesselUnberthedFoQty=false; } else { $scope.changevesselUnberthedFoQty=true; }
                if($scope.olddepartureReport.vesselUnberthedDoQty == $scope.newdepartureReport.vesselUnberthedDoQty){ $scope.changevesselUnberthedDoQty=false; } else { $scope.changevesselUnberthedDoQty=true; }

                if($scope.olddepartureReport.bospDate == $scope.newdepartureReport.bospDate){ $scope.changebospDate=false; } else { $scope.changebospDate=true; }
                if($scope.olddepartureReport.bospFoQty == $scope.newdepartureReport.bospFoQty){ $scope.changebospFoQty=false; } else { $scope.changebospFoQty=true; }
                if($scope.olddepartureReport.bospDoQty == $scope.newdepartureReport.bospDoQty){ $scope.changebospDoQty=false; } else { $scope.changebospDoQty=true; }
                
                // END
                
                
             for(var i=0;i<$scope.olddepartureReport.bunkerTypeList.length;i++){
                    
                    
                    if($scope.olddepartureReport.bunkerTypeList[i].bunkerReceived != $scope.newdepartureReport.bunkerTypeList[i].bunkerReceived){            
                       
                        if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Fuel Oil'){
                            $scope.showreceivedfuelquantityRate = true;    
                        } 
                        
                        if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Gas Oil'){
                            $scope.showreceivedgasquantityRate = true;    
                        } 
                        
                        if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Fresh Water'){
                            $scope.showreceivedwaterquantityRate = true;    
                        } 
                        
                        if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Miscellaneous'){
                            $scope.showreceivedmiscellaneousquantityRate = true;    
                        } 
                        
                        if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'FO BARGING FEE'){
                            $scope.showreceivedfobargingquantityrate = true;    
                        } 
                        
                        if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'GO BARGING FEE'){
                            $scope.showreceivedgobargingquantityrate = true;    
                        } 
                        
                        if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Artillery'){
                            $scope.showreceivedartilleryquantityRate = true;    
                        } 
                        
                        if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Industrial'){
                            $scope.showreceivedindustrialquantityrate = true;    
                        } 
                                
                        
                         
                    }
                }
             
             for(var i=0;i<$scope.olddepartureReport.bunkerTypeList.length;i++){
                 
                 
                 if($scope.olddepartureReport.bunkerTypeList[i].robArrival != $scope.olddepartureReport.bunkerTypeList[i].robArrival){            
                    
                     if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Fuel Oil'){
                         $scope.showrobArrivalfuelquantityRate = true;    
                     } 
                     
                     if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Gas Oil'){
                         $scope.showrobArrivalgasquantityRate = true;    
                     } 
                     
                     if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Fresh Water'){
                         $scope.showrobArrivalwaterquantityRate = true;    
                     } 
                     
                     if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Miscellaneous'){
                         $scope.showrobArrivalmiscellaneousquantityRate = true;    
                     } 
                     
                     if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'FO BARGING FEE'){
                         $scope.showrobArrivalfobargingquantityrate = true;    
                     } 
                     
                     if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'GO BARGING FEE'){
                         $scope.showrobArrivalgobargingquantityrate = true;    
                     } 
                     
                     if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Artillery'){
                         $scope.showrobArrivalartilleryquantityRate = true;    
                     } 
                     
                     if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Industrial'){
                         $scope.showrobArrivalindustrialquantityrate = true;    
                     } 
                             
                     
                      
                 }
             }
             
            for(var i=0;i<$scope.olddepartureReport.bunkerTypeList.length;i++){
                 
                 
                 if($scope.olddepartureReport.bunkerTypeList[i].bunkerDeparture != $scope.newdepartureReport.bunkerTypeList[i].bunkerDeparture){            
                    
                     if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Fuel Oil'){
                         $scope.showdeparturefuelquantityRate = true;    
                     } 
                     
                     if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Gas Oil'){
                         $scope.showdeparturegasquantityRate = true;    
                     } 
                     
                     if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Fresh Water'){
                         $scope.showdeparturewaterquantityRate = true;    
                     } 
                     
                     if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Miscellaneous'){
                         $scope.showdeparturemiscellaneousquantityRate = true;    
                     } 
                     
                     if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'FO BARGING FEE'){
                         $scope.showdeparturefobargingquantityrate = true;    
                     } 
                     
                     if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'GO BARGING FEE'){
                         $scope.showdeparturegobargingquantityrate = true;    
                     } 
                     
                     if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Artillery'){
                         $scope.showdepartureartilleryquantityRate = true;    
                     } 
                     
                     if($scope.olddepartureReport.bunkerTypeList[i].bunkerDescription == 'Industrial'){
                         $scope.showdepartureindustrialquantityrate = true;    
                     } 
                             
                     
                      
                 }
             }
                

            if($scope.olddepartureReport.usedCranes != $scope.newdepartureReport.usedCranes){      
                $scope.showusedCranes =true;

            }
            if($scope.olddepartureReport.totalCraneWrkHrs != $scope.newdepartureReport.totalCraneWrkHrs){      
                $scope.showtotalCraneWrkHrs =true;

            }
            if($scope.olddepartureReport.totalMoves != $scope.newdepartureReport.totalMoves){      
                $scope.showtotalMoves =true;

            }
            if($scope.olddepartureReport.netProductvity != $scope.newdepartureReport.netProductvity){      
                $scope.shownetProductvity =true;

            }
            if($scope.olddepartureReport.remarks != $scope.newdepartureReport.remarks){      
                $scope.showremarks =true;

            }
            if($scope.olddepartureReport.estimateOverTime != $scope.newdepartureReport.estimateOverTime){      
                $scope.showestimateOverTime =true;

            }
              

            if($scope.newdepartureReport.usedCranes != null){
                
                for(var i=0;i<$scope.newdepartureReport.craneList.length;i++){
                    if($scope.olddepartureReport.craneList.length > 0 ){
                        if($scope.olddepartureReport.craneList[i].craneHours != $scope.newdepartureReport.craneList[i].craneHours){      
                            $scope.newdepartureReport.craneList[i].statushour = true;
                       }
                       if($scope.olddepartureReport.craneList[i].craneMins != $scope.newdepartureReport.craneList[i].craneMins){      
                           $scope.newdepartureReport.craneList[i].statusmin = true;
                       }
                    }else if($scope.newdepartureReport.craneList.length > 0 ){
                        if($scope.newdepartureReport.craneList[i].craneHours){             
                            $scope.newdepartureReport.craneList[i].statushour = true;
                           
                        }if($scope.newdepartureReport.craneList[i].craneMins){  
                           
                            $scope.newdepartureReport.craneList[i].statusmin = true;
                        }
                    }
                    
                
                
                }}
            });
        }
        
      /// download
        $scope.downloadNewFile = function(id)
         {
            $timeout(function(){ $("#tbnewExport"+id).simulateClick('click')},100);
        }
        $.fn.simulateClick = function() {
            return this.each(function() {
                if ('createEvent' in document) {
                    var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                    evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                    this.dispatchEvent(evt);
                } else {
                    this.click(); // IE
                }
            });
        }
        
        $scope.cancel = function() {
            $state.go('app.operations.vesselreport.vesseldeparturecorrection');
        }
        
        $scope.toggleBlockold = function(blockId) {
            $('#'+blockId).slideToggle(10);
    }
    $("div[id$='Block']").slideToggle(10);
    
    $scope.toggleBlocknew = function(blockId) {
        $('#'+blockId).slideToggle(10);
}
$("div[id$='Block']").slideToggle(10);
    
});


app.controller('vesseldepartureestimateCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,ngDialog, $timeout) {
   
  
  //check Condition duplicate Ends
    
    
    $scope.clickCheck = true;
//    $scope.confirm = function(arrivalReport){
//        if($scope.clickCheck == true){
//            $scope.clickCheck=false;
//            $http.post('app/operations/departurereport/approveLevel2Manual', $scope.departureReport).success(function(result) {
//                console.log(result);
//                if(result.estimates != null){
//                $scope.estimates = result.estimates;
//                if(result.estimates.portCostList != null){
//                    $scope.portCostList = result.estimates.portCostList;
//                    }
//                
//                if (result.success == false) {
//                    logger.logSuccess("Second Level Approved successfully!");
//                    $scope.closeDialog();
//                    $scope.clickCheck = true;
//                } else {
//                    logger.logSuccess("Second Level Approved successfully!");
//                    $scope.closeDialog();
//                    $scope.clickCheck = true;
//                }
//                }
//            
//            });    
//        }else{
//            logger.logError("Please wait!");
//        }
//    
//    }
    
    $scope.departureReport.isCheck = false;
  

    $scope.confirm = function() {
        $scope.departureReport.isCheck = true;
        $http.post('app/operations/departurereport/finalapprove', $scope.departureReport).success(function(result) {
            if (result.success == false) {
                logger.logSuccess("Second Level Approved successfully!");
                $scope.closeDialog();

            } else {

                logger.logSuccess("Second Level Approved successfully!");
                $scope.closeDialog();

            }
        }).error(function(data) {
            $scope.departureReport.isCheck = false;
        });
    }
    
    $scope.reject = function(){
       $http.post('app/operations/departurereport/finalreject', $scope.departureReport).success(function(result) {
//            $http.post('app/operations/departurereport/rejectLevel2Manual', $scope.departureReport).success(function(result) {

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



