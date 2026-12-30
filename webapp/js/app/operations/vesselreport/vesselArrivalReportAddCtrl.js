'use strict';
app.factory('ARRIVALREPORTADD', function($http, $q, logger) {
	var ARRIVALREPORTADD = new Object();
	ARRIVALREPORTADD.add = function(arrivalReport) {
		var arrivalReportData = $q.defer();
		$http.post('app/operations/arrivalreport/add', arrivalReport).success(function(arrivalReportResultBean) {
			if (arrivalReportResultBean.success == true) {
				arrivalReportData.resolve(arrivalReportResultBean);
			} else {
				if (arrivalReportResultBean.message == '') {
					//logger.logError("Error Please Try Again");
				} else {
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
		$http.post('app/operations/arrivalreport/checkAlreadyExist', arrivalReport).success(function(arrivalReportResultBean) {
			arrivalReportList = arrivalReportResultBean;
			arrivalReportData.resolve(arrivalReportList);
		}).error(function(data) {
			//logger.logError("Error Please Try Again");
		});
		return arrivalReportData.promise
	}
	return ARRIVALREPORTADD;
});
app.controller('vesselArrivalReportAddCtrl', function($stateParams, $scope, $rootScope, $http, logger, $log, ngDialog, $timeout,$modal, $location, $filter, utilsService, sharedProperties, $state, ARRIVALREPORTADD, validationService, toaster, $controller, $window) {
	$scope.doubleClickCheck = false;
	$scope.arrivalReport = {
		"vesselCode": '',
		"vesselName": '',
		"voyageId": '',
		"port": '',
		"portCode": '',
		"arrivalId": '',
		"vesselFlag": '',
		"callSign": '',
		"harbourDate": '',
		"pilotStationDate": '',
		"anchoredDate": '',
		"anchoredAwayDate": '',
		"pilotOnBoardDate": '',
		"pilotAway": '',
		"birthedOnDate": '',
		"birthNo": '',
		"noOfTugs": '',
		"forward": '',
		"after": '',
		"expectDepartDate": '',
		"berthingDelayDay":'',
		"berthingDelayHour":'',
		"berthingDelayMin":'',
		"berthingDelay": '',
		"comments": '',
		"tugBirthTime": '',
		"tug1Hour": '',
		"tug1Min": '',
		"tug2Hour": '',
		"tug2Min": '',
		"tug3Hour": '',
		"tug3Min": '',
		"tug4Hour": '',
		"tug4Min": '',
		"tug1hp": '',
		"tug2hp": '',
		"tug3hp": '',
		"tug4hp": '',
		"holiday": '',
		"bunkerTypeList": [],
		"pilotHrs": '',
		"company": '',
		"dieselPrice": '',
		"tugOvertime": 'NO',
		"wfm": '',
		"wdu": '',
		"wmv": '',
		"firstLineAshore": '',
		"arrivalSpeedBoatHrs": '',
		"numberOfRopesUsed": '',
		"additionalTugUsed": 'NO',
		"neapingPriority": 'NO',
		"harbourDateFoQty": '', "harbourDateDoQty": '', "harbourDateDoDate": '',
		"anchoredDateFoQty": '', "anchoredDateDoQty": '', "anchoredDateDoDate": '',
		"anchoredAwayDateFoQty": '', "anchoredAwayDateDoQty": '', "anchoredAwayDateDoDate": '',
		"pilotStationDateFoQty": '', "pilotStationDateDoQty": '', "pilotStationDateDoDate": '',
		"pilotOnBoardDateFoQty": '', "pilotOnBoardDateDoQty": '', "pilotOnBoardDateDoDate": '',
		"birthedOnDateFoQty": '', "birthedOnDateDoQty": '', "birthedOnDateDoDate": '',
		"pilotAwayFoQty": '', "pilotAwayDoQty": '', "pilotAwayDoDate": '',
		
		"anchorDropDate": '', "anchorDropFoQty": '', "anchorDropDoQty": '', "anchorDropDoDate": '',
		"berthingPobDate": '', "berthingPobFoQty": '', "berthingPobDoQty": '', "berthingPobDoDate": '',
		"allFastDate": '', "allFastFoQty": '', "allFastDoQty": '', "allFastDoDate": ''

	};
	
	$scope.tugsMand = {
		mandTugsUsed: 0,
		isBowThrustOpr: 'N',
		bowThrustUsed: 0,
		mandRemarks: ''
	}


	
	$scope.isEdit = false;
	$scope.viewDisable = true;
	$scope.hourList = [];
	$scope.minuteList = [];
	$scope.berthNumberList = [];
	$scope.isFOApproved = false;
	$scope.isGOApproved = false;
	$scope.saveClick = false;
	$scope.dateCheck = false;
	$scope.showcomments = false;

	// First port after a closed previous voyage: the Actual Voyage closing fuel must equal the arrival (EOSP) fuel,
	// and the arrival fuel cannot be more than the previous departure ROB - fuel is only burnt on passage.
	// Either fuel may be used, so each one may stay the same or go down.
	$scope.prevDeptRob = {};
	function loadPrevDeptRob() {
		angular.forEach(['BT012', 'BT010'], function(bunkerId) {
			$http.post('app/operations/arrivalreport/getbunkerROBValues?bunkerTypeID=' + bunkerId, $scope.arrivalReport).then(function(response) {
				$scope.prevDeptRob[bunkerId] = parseFloat(response.data);
			}).catch(function(error) {
				console.error("Error retrieving bunker quantity: " + error);
			});
		});
	}
	function arrivalBunkerAboveDeparture() {
		var fuels = [{ id: 'BT012', name: 'VLSFO', qty: $scope.arrivalReport.harbourDateFoQty, closingQty: $scope.arrivalReport.prevVoyClosingVLSFOQty },
			{ id: 'BT010', name: 'LSMGO', qty: $scope.arrivalReport.harbourDateDoQty, closingQty: $scope.arrivalReport.prevVoyClosingLSMGOQty }];
		for (var i = 0; i < fuels.length; i++) {
			var deptQty = $scope.prevDeptRob[fuels[i].id];
			var arrQty = isNaN(parseFloat(fuels[i].qty)) ? 0 : parseFloat(fuels[i].qty);
			var closingQty = isNaN(parseFloat(fuels[i].closingQty)) ? 0 : parseFloat(fuels[i].closingQty);
			if (Math.abs(arrQty - closingQty) > 0.001) {
				return 'Arrival (EOSP) ' + fuels[i].name + ' ' + arrQty + ' does not match Actual Voyage closing ' + closingQty + ' for previous voyage. Please check bunker qty!!';
			}
			if (!isNaN(deptQty) && arrQty - deptQty > 0.001) {
				return 'Arrival (EOSP) ' + fuels[i].name + ' ' + arrQty + ' cannot be more than previous departure ROB ' + deptQty + '. Please check bunker qty!!';
			}
		}
		return null;
	}

	var arrivalReportId = $location.search().arrivalReportId;
	if (arrivalReportId == undefined) {
		$scope.arrivalReport.vesselCode = $location.search().vesselCode;
		$scope.arrivalReport.voyageId = $location.search().voyageId;
		$scope.arrivalReport.port = $location.search().port;
		var bunkerContainerList = ARRIVALREPORTADD.add($scope.arrivalReport);
		var bunkerContainer = new Object();
		bunkerContainerList.then(function(data) {
			if (data.success == true) {
				bunkerContainerList = data;
				$scope.bunkerTypeList = bunkerContainerList.bunkerTypeList;
				$scope.containerList = bunkerContainerList.containerList;
				$scope.arrivalReport = bunkerContainerList.arrivalReportBean;
			
				
				$scope.dayList = [];
				for (var d = 0; d <= 365; d++) { $scope.dayList.push(d); }

				$scope.hourList  = [];
				for (var h = 0; h <= 23; h++) { $scope.hourList .push(h); }

				$scope.minuteList  = [];
				for (var m = 0; m <= 59; m++) { $scope.minuteList.push(m); }
			
				$scope.berthNumberList = bunkerContainerList.berthNumberList;
				$scope.onHireDate = bunkerContainerList.onHire;
				angular.forEach($scope.bunkerTypeList, function(bunkerType) {
					var url = 'app/operations/arrivalreport/getbunkerROBValues?bunkerTypeID=' + bunkerType.bunkerId;
					$http.post(url, $scope.arrivalReport).then(function(response) {
						bunkerType.quantityRate = response.data;
						$scope.prevDeptRob[bunkerType.bunkerId] = parseFloat(response.data);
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
			$scope.isEdit = false;
		} else {
			$http.post('app/operations/arrivalreport/edit', arrivalReportId).success(function(resultBean) {
				if (resultBean.success == false) {
	
				} else {
					
					
					
					$scope.bunkerTypeList = resultBean.arrivalReportBean.bunkerTypeList;
					$scope.containerList = resultBean.containerList;
					$scope.arrivalReport = resultBean.arrivalReportBean;
				
					
					
					$scope.berthNumberList = resultBean.berthNumberList;
					$scope.onHireDate = resultBean.onHire;
					loadPrevDeptRob();
					$scope.tugsMand = $scope.arrivalReport.tugsMand;
					 $scope.arrivalReport.berthingDelayDay = parseInt($scope.arrivalReport.berthingDelayDay) || 0;
			            $scope.arrivalReport.berthingDelayHour = parseInt($scope.arrivalReport.berthingDelayHour) || 0;
			            $scope.arrivalReport.berthingDelayMin = parseInt($scope.arrivalReport.berthingDelayMin) || 0;
					//$scope.child = angular.copy($scope.bunkerTypeList);
					$scope.arrivalReport.berthingDelayDay =
					    parseInt($scope.arrivalReport.berthingDelayDay) || 0;
	
					$scope.arrivalReport.berthingDelayHour =
					    parseInt($scope.arrivalReport.berthingDelayHour) || 0;
	
					$scope.arrivalReport.berthingDelayMin =
					    parseInt($scope.arrivalReport.berthingDelayMin) || 0;
	
					$scope.oldbunkerTypeList = angular.copy($scope.bunkerTypeList);
					$scope.oldcontainerList = angular.copy($scope.containerList);
					$scope.oldarrivalReport = angular.copy($scope.arrivalReport);
					$scope.oldhourList = angular.copy($scope.hourList);
					$scope.oldminuteList = angular.copy($scope.minuteList);
					$scope.oldberthNumberList = angular.copy($scope.berthNumberList);
	
	
	
	
	
					$scope.isEdit = true;
					if ($scope.arrivalReport.goStatus == 'A') {
						$scope.isGOApproved = true;
					}
					if ($scope.arrivalReport.foStatus == 'A') {
						$scope.isFOApproved = true;
					}
				}
			}).error(function(data) {
				console.log("data" + data);
			});
		}
	$scope.checkArriavalExists = function(arrivalReportForm) {
		//        $('#add').attr('disabled',true);
		var resultBean = ARRIVALREPORTADD.checkExist($scope.arrivalReport);
		resultBean.then(function(data) {
			if (data.success == true) {
				$scope.save(arrivalReportForm);
			} else {
				//                $('#add').attr('disabled',false);
				logger.logError(data.message);
			}
		});
	}
	//    $scope.$watch('[arrivalReport.harbourDate,arrivalReport.pilotAway]', function(newValue) {
	//        debugger;
	//       /* var startTime = moment('11:50:33 AM', 'h:mm:ss a');
	//        var endTime = moment('10:50:33 AM', 'h:mm:ss a');
	//        if(startTime.isBefore(endTime)) {
	//            console.log("Correct. Start Time is below End Time");   
	//           } else {
	//           console.log("Error. Start Time is more than End Time");
	//           }*/
	//        if (newValue != "") {
	//            if ($scope.arrivalReport.harbourDate != '' && $scope.arrivalReport.pilotAway != '') {
	//                var fromDateTime = $scope.arrivalReport.harbourDate;
	//                var toDateTime = $scope.arrivalReport.pilotAway;
	//               var  fDarray = fromDateTime.split(" ");
	//               var fromDate = fDarray[0];
	////               var startTime = moment(fDarray[1] , 'h:mm' );
	//               var startTime =fDarray[1];
	//               
	//               var  tDarray = toDateTime.split(" ");
	//               var toDate = tDarray[0];
	//             //  var endTime = moment(tDarray[1] , 'h:mm');
	//               var endTime = tDarray[1];
	//               
	//               
	//               fromDate = fromDate.split("/");
	//               fromDate = fromDate[2]+","+ fromDate[1]+","+ fromDate[0];
	//               var fromDT = new Date(fromDate+" "+startTime);
	//               toDate = toDate.split("/");
	//                toDate = toDate[2]+","+ toDate[1]+","+ toDate[0];
	//                var toDT = new Date(toDate+" "+endTime);
	//                if(fromDT >= toDT)/* && (startTime.getTime() >= endTime.getTime()))*/ {
	//             /*  $scope.arrivalReport.harbourDate = '';*/
	//                    $scope.arrivalReport.pilotAway = '';
	//                    logger.logError("pilot Away  should be greater than Vessel Arrived Outer Harbour");
	//                }
	//            }
	//        }
	//    });
	
	$scope.robAndDateChronologicalValidation = function(report) {
		var isValid = true;
		
		var parseDateTime = function(dateStr) {
			if (!dateStr || dateStr.trim() === '' || dateStr.indexOf('01/01/0001') !== -1) return null;
			// Use moment to strictly parse the exact date and time
			var m = moment(dateStr.trim(), "DD/MM/YYYY HH:mm");
			// Return exact timestamp in milliseconds for flawless comparison
			return m.isValid() ? m.valueOf() : null;
		};
		
		// Define the strict chronological order of events
		var events = [
			{ name: 'Vessel Arrived Outer Harbour (EOSP)', date: report.harbourDate, fo: report.harbourDateFoQty, do: report.harbourDateDoQty },
			{ name: 'Vessel Arrived Pilot Station', date: report.pilotStationDate, fo: report.pilotStationDateFoQty, do: report.pilotStationDateDoQty },
			{ name: 'Anchor Drop', date: report.anchorDropDate, fo: report.anchorDropFoQty, do: report.anchorDropDoQty },
			{ name: 'Anchored ON', date: report.anchoredDate, fo: report.anchoredDateFoQty, do: report.anchoredDateDoQty },
			{ name: 'Anchor Aweigh', date: report.anchoredAwayDate, fo: report.anchoredAwayDateFoQty, do: report.anchoredAwayDateDoQty },
			{ name: 'Pilot On Board', date: report.pilotOnBoardDate, fo: report.pilotOnBoardDateFoQty, do: report.pilotOnBoardDateDoQty },
			{ name: 'Berthed ON', date: report.birthedOnDate, fo: report.birthedOnDateFoQty, do: report.birthedOnDateDoQty },
			{ name: 'Pilot Away/FWE', date: report.pilotAway, fo: report.pilotAwayFoQty, do: report.pilotAwayDoQty }
		];

		// Filter out empty events (e.g., if vessel didn't anchor)
		var validEvents = [];
		for(var i = 0; i < events.length; i++) {
			var ev = events[i];
			if(ev.date && ev.date.trim() !== '' && ev.date.indexOf('01/01/0001') === -1) {
				validEvents.push(ev);
			}
		}

		// Compare each event with the previous one
		for(var i = 1; i < validEvents.length; i++) {
			var prev = validEvents[i-1];
			var curr = validEvents[i];

			// 1. Date Check (Current Date must be >= Previous Date)
			var prevTime = parseDateTime(prev.date);
			var currTime = parseDateTime(curr.date);
			if(currTime !== null && prevTime !== null && currTime < prevTime) {
				logger.logError(curr.name + " Date/Time (" + curr.date + ") cannot be earlier than " + prev.name + " Date/Time (" + prev.date + ").");
				isValid = false;
				break;
			}

			// 2. FO Qty Check (Current Qty must be <= Previous Qty)
			var prevFo = parseFloat(prev.fo);
			var currFo = parseFloat(curr.fo);
			if(!isNaN(prevFo) && !isNaN(currFo)) {
				if(currFo > prevFo) {
					logger.logError(curr.name + " VLSFO Qty (" + currFo + ") cannot be greater than " + prev.name + " VLSFO Qty (" + prevFo + ").");
					isValid = false;
					break;
				}
			}

			// 3. DO Qty Check (Current Qty must be <= Previous Qty)
			var prevDo = parseFloat(prev.do);
			var currDo = parseFloat(curr.do);
			if(!isNaN(prevDo) && !isNaN(currDo)) {
				if(currDo > prevDo) {
					logger.logError(curr.name + " LSMGO Qty (" + currDo + ") cannot be greater than " + prev.name + " LSMGO Qty (" + prevDo + ").");
					isValid = false;
					break;
				}
			}
		}
		return isValid;
	};
	
	$scope.save = function(arrivalReportForm) {
		if ($scope.arrivalReport.wfm == null || $scope.arrivalReport.wfm == undefined || $scope.arrivalReport.wfm == '') {
			ngDialog.open({
				scope: $scope,
				template: 'views/operations/vesselapproval/vesselarrivalreport',
				controller: $controller('vesselarrivalsaveCtrl', {
					$stateParams: $stateParams,
					$scope: $scope, $rootScope: $rootScope, $http: $http, $location: $location,
					logger: logger, utilsService: utilsService, $state: $state, $window: $window, validationService: validationService
				}),
				showClose: false,
				closeByDocument: false,
				closeByEscape: false,
				preCloseCallback: $scope.getList
			});
		} else {
			//    $scope.save = function(arrivalReportForm){
			//              $('#add').attr('disabled',true);

			$scope.arrivalReport['bunkerTypeList'] = $scope.bunkerTypeList;
			var flag = $scope.arrivalValidation();
			if (flag == true) {
				flag = $scope.robAndDateChronologicalValidation($scope.arrivalReport);
			}
			if (flag == true) {
				$scope.arrivalReport.tugsMand = $scope.tugsMand;
				var flagDateCheck = $scope.dateCheckNew($scope.arrivalReport);
				if (flagDateCheck == true) {
					if (new validationService().checkFormValidity(arrivalReportForm)) {
						if (!moment($scope.arrivalReport.harbourDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
							logger.logError("Vessel Arrived Outer Harbour(EOSP) ON format should be DD/MM/YYYY hh:mm");
							flag = false;
						} else if (!moment($scope.arrivalReport.pilotStationDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
							logger.logError("Vessel Arrived Pilot Station ON format should be DD/MM/YYYY hh:mm");
							flag = false;
						} else if (!moment($scope.arrivalReport.anchoredDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
							logger.logError("Anchored ON format should be DD/MM/YYYY hh:mm");
							flag = false;
						} else if (!moment($scope.arrivalReport.anchoredAwayDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
							logger.logError("Anchor Aweigh format should be DD/MM/YYYY hh:mm");
							flag = false;
						} else if (!moment($scope.arrivalReport.pilotOnBoardDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
							logger.logError("Pilot On Board ON format should be DD/MM/YYYY hh:mm");
							flag = false;
						} else if (($scope.arrivalReport.pilotAway == null || $scope.arrivalReport.pilotAway.trim() == '') && !moment($scope.arrivalReport.pilotAway, 'DD/MM/YYYY HH:mm', true).isValid()) {
							logger.logError("Pilot Away/FEW format should be DD/MM/YYYY hh:mm");
							flag = false;
						} else if (!moment($scope.arrivalReport.birthedOnDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
							logger.logError("Berthed ON format should be DD/MM/YYYY hh:mm");
							flag = false;
						} else if (!moment($scope.arrivalReport.expectDepartDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
							logger.logError("Expected Time of Departure format should be DD/MM/YYYY hh:mm");
							flag = false;
						} 
//						else if (!moment($scope.arrivalReport.wfm, 'DD/MM/YYYY HH:mm', true).isValid()) {
//							logger.logError("Window start time format should be DD/MM/YYYY hh:mm");
//							flag = false;
//						}

						// ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port)

						else if ($scope.arrivalReport.portCode == 'ESVGO') {
							$scope.arrivalReport.firstLineAshore = $('#first_line_ashore').find(':text').val();

							if ($scope.arrivalReport.firstLineAshore == null || $scope.arrivalReport.firstLineAshore == undefined || $scope.arrivalReport.firstLineAshore.trim() == '') {
								logger.logError("First Line Ashore Date is Required.");
								flag = false;
							} else {
								if (!moment($scope.arrivalReport.firstLineAshore, 'DD/MM/YYYY HH:mm', true).isValid()) {
									logger.logError("First Line Ashore format should be DD/MM/YYYY hh:mm");
									flag = false;
								}
							}
						}

						// END

						// ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA)

						else if ($scope.arrivalReport.portCode == 'MAAGA') {
							if ($scope.arrivalReport.arrivalSpeedBoatHrs == null || $scope.arrivalReport.arrivalSpeedBoatHrs == undefined || $scope.arrivalReport.arrivalSpeedBoatHrs.trim() == '') {
								logger.logError("Arrival Speed Boat Hrs should not be empty");
								flag = false;
							}
						}

						// END 
		                
		                // ADDED BY SUNDAR FOR INCCU PORT START [INCCU port Report - Update]
		                
		                else if ($scope.arrivalReport.portCode == 'INCCU') {
		                    $scope.arrivalReport.nsdIdleBerthDate = $('#nsd_berth_date').find(':text').val();
		                    $scope.arrivalReport.nsdIdleUnberthDate = $('#nsd_unberth_date').find(':text').val();
		                    
		                    if ($scope.arrivalReport.nsdIdleBerthDate == null || $scope.arrivalReport.nsdIdleBerthDate == undefined || $scope.arrivalReport.nsdIdleBerthDate.trim() == '') {
		                        logger.logError("NSD Idle Berth Date is Required.");
		                        flag = false;
		                    } else {
		                        if (!moment($scope.arrivalReport.nsdIdleBerthDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
		                            logger.logError("NSD Idle Berth format should be DD/MM/YYYY hh:mm");
		                            flag = false;
		                        }
		                    }

		                    if ($scope.arrivalReport.nsdIdleUnberthDate == null || $scope.arrivalReport.nsdIdleUnberthDate == undefined || $scope.arrivalReport.nsdIdleUnberthDate.trim() == '') {
		                        logger.logError("NSD Idle Unberth Date is Required.");
		                        flag = false;
		                    } else {
		                        if (!moment($scope.arrivalReport.nsdIdleUnberthDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
		                            logger.logError("NSD Idle Unberth format should be DD/MM/YYYY hh:mm");
		                            flag = false;
		                        }
		                    }
		                }

						// END

						// ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023)

						else if ($scope.arrivalReport.portCode == 'ESTTI') {
							if ($scope.arrivalReport.numberOfRopesUsed == null || $scope.arrivalReport.numberOfRopesUsed == undefined || $scope.arrivalReport.numberOfRopesUsed.trim() == '') {
								logger.logError("Number of Ropes Used Should not be empty");
								flag = false;
							}
						}
		            
		               // END

						// ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034)

						else if ($scope.arrivalReport.portCode == 'MYPKG') {
							if ($scope.arrivalReport.additionalTugUsed == null || $scope.arrivalReport.additionalTugUsed == undefined || $scope.arrivalReport.additionalTugUsed.trim() == '') {
								logger.logError("Additional Tugs Used Should not be empty");
								flag = false;
							}
						}

					   // END
						
						var prevVoyClsDateCheck = true;
						var prevVoyBunkerQtyCheck = true;
						var isHarborAfterOnHire = true;
						var onHireAvailable = false;
						if ($scope.arrivalReport.prevVoyageClosed) {
							var dateString1 = $scope.arrivalReport.harbourDate;
							var dateString2 = $scope.arrivalReport.prevVoyageClosingDate;
							var dateString3 = $scope.onHireDate;
							var date1 = parseDate(dateString1);
							var date2 = parseDate(dateString2);

							// Checking if harbour date is after on hire date
							if ($scope.onHireDate != '' && $scope.onHireDate != undefined && $scope.onHireDate != null) {
								onHireAvailable = true;
								var date3 = parseDate(dateString3);
								if (date3 > date1) {
									isHarborAfterOnHire = false;
								}
							}

							if (date1.getTime() != date2.getTime()) {
								prevVoyClsDateCheck = false;
							}

							var bunkerQtyError = arrivalBunkerAboveDeparture();
							if (bunkerQtyError) {
								prevVoyBunkerQtyCheck = false;
							}
						}

						if (flag == true && $scope.saveClick == false && $scope.doubleClickCheck == false) {
							$scope.saveClick = false;
							$scope.doubleClickCheck = true;
							var flagPilotAway = $scope.pilotAwayValidation($scope.arrivalReport);
							if (flagPilotAway == true) {
								var flagPilotOnBoard = $scope.pilotOnBoardValidation($scope.arrivalReport);
								if (flagPilotOnBoard == true) {
									var flagPreviousDepartureDate = $scope.previousDepartureDate($scope.arrivalReport);
									if (flagPreviousDepartureDate == true) {
										if (prevVoyClsDateCheck == true || (onHireAvailable && isHarborAfterOnHire)) {
											if (prevVoyBunkerQtyCheck == true || (onHireAvailable && isHarborAfterOnHire)) {
												$http.post('app/operations/arrivalreport/save', $scope.arrivalReport).success(function(result) {
													if (result.success == false) {
														//logger.logError("Please try again later.");
														//                                             $('#add').attr('disabled',false);
														$scope.saveClick = false;
													} else {
														$scope.doubleClickCheck = false;
														$scope.saveClick = false;
														logger.logSuccess("Vessel Arrival Report for Voyage - " + $scope.arrivalReport.voyageId + " Port - " + $scope.arrivalReport.port + " saved successfully.");
														$state.go('app.operations.vesselreport.arrivalreport');
													}
												}).error(function(data) {
													console.log("data" + data);
													$scope.saveClick = false;
													$scope.doubleClickCheck = false;
													//                                         $('#add').attr('disabled',false);
												});
											} else {
												if(!isHarborAfterOnHire) {
													logger.logError('Vessel Arrival Date & Time should be greater than or equal to the OnHire Date & Time!!   '+ $scope.onHireDate);
												}else{
													logger.logError(bunkerQtyError);
													}
													$scope.doubleClickCheck = false;
											}
										} else {
											if(!isHarborAfterOnHire) {
													logger.logError('Vessel Arrival Date & Time should be greater than or equal to the OnHire Date & Time!!   '+ $scope.onHireDate);
												}else{
											logger.logError('Vessel Arrived Outer Harbour(EOSP) ON date/time is not correct with previous voyage closing date/time!!');
												$scope.arrivalReport.harbourDate = '';
												}
												$scope.doubleClickCheck = false;
										}
									} else {
										logger.logError('Arrival Date & Time should be greater than Previous Port Departure Date & Time!!');
										$scope.arrivalReport.harbourDate = '';
										$scope.doubleClickCheck = false;
									}
								} else {
									$scope.arrivalReport.pilotOnBoardDate = '';
									logger.logError(" Pilot On Board should be greater than Vessel Arrived Outer Harbour(EOSP)");
									$scope.doubleClickCheck = false;
								}
							} else {
								$scope.arrivalReport.pilotAway = '';
								logger.logError("Pilot Away should be greater than Vessel Arrived Outer Harbour");
								$scope.doubleClickCheck = false;
							}
						} else {
							logger.logError("Please wait!");
						}
					} else {
						//                      $('#add').attr('disabled',false);
						toaster.pop('error', "Please fill the required fields",
							logger.getErrorHtmlNew(arrivalReportForm.$validationSummary), 55000, 'trustedHtml');
					}
				}
				/*else{
					logger.logError('Please check Arrival,Berth & Departure Timings!');
	  //            logger.logError($scope.dateErrorMsg);
				}*/
			} else {
				//                  $('#add').attr('disabled',false);
			}

			//  };


		}

	}

	/*$scope.save = function(arrivalReportForm){
//        $('#add').attr('disabled',true);
	    
		$scope.arrivalReport['bunkerTypeList'] = $scope.bunkerTypeList;
		var flag = $scope.arrivalValidation();
		if(flag == true){
			var flagDateCheck = $scope.dateCheckNew($scope.arrivalReport);
			if(flagDateCheck == true){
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
				}else if(!moment($scope.arrivalReport.wfm, 'DD/MM/YYYY HH:mm', true).isValid()){
					logger.logError("Window start time format should be DD/MM/YYYY hh:mm");
					flag = false;
				}
			    
			   if(flag == true && $scope.saveClick==false && $scope.doubleClickCheck==false){
				   $scope.saveClick=false;
				   $scope.doubleClickCheck = true;
				   var flagPilotAway = $scope.pilotAwayValidation($scope.arrivalReport);
				   if(flagPilotAway == true){
					   var flagPilotOnBoard = $scope.pilotOnBoardValidation($scope.arrivalReport);
					   if(flagPilotOnBoard == true){
						   var flagPreviousDepartureDate = $scope.previousDepartureDate($scope.arrivalReport);
						   if(flagPreviousDepartureDate == true){
							   $http.post('app/operations/arrivalreport/save',  $scope.arrivalReport).success(function(result) {
								   if (result.success == false) {
									   //logger.logError("Please try again later.");
//                                       $('#add').attr('disabled',false);
									   $scope.saveClick=false;
								   } else {
									   $scope.doubleClickCheck = false;
									   $scope.saveClick=false;
									   logger.logSuccess("Vessel Arrival Report for Voyage - "+$scope.arrivalReport.voyageId+" Port - "+$scope.arrivalReport.port+" saved successfully.");
									   $state.go('app.operations.vesselreport.arrivalreport');
								   }
							   }).error(function(data) {
								   console.log("data" + data);
								   $scope.saveClick=false;
								   $scope.doubleClickCheck = false;
//                                   $('#add').attr('disabled',false);
							   });
						   }else{
							   logger.logError('Arrival Date & Time should be greater than Previous Port Departure Date & Time!!');
							   $scope.arrivalReport.harbourDate = '';
						   }
					   }else{
						   $scope.arrivalReport.pilotOnBoardDate = '';
						   logger.logError(" Pilot On Board should be greater than Vessel Arrived Outer Harbour(EOSP)");
					   }
				   }else{
					   $scope.arrivalReport.pilotAway = '';
					   logger.logError("Pilot Away should be greater than Vessel Arrived Outer Harbour");
				   }
			   }else{
				   logger.logError("Please wait!");
			   }
			}else{
//                $('#add').attr('disabled',false);
				toaster.pop('error', "Please fill the required fields", 
						logger.getErrorHtmlNew(arrivalReportForm.$validationSummary), 55000, 'trustedHtml');
			}
			}else{
				logger.logError('Please check Arrival,Berth & Departure Timings!');
//              logger.logError($scope.dateErrorMsg);
			}
		}else{
//            $('#add').attr('disabled',false);
		}        
		    
	};*/
	// Function to parse date string in the format dd/mm/yyyy hh:mm
	function parseDate(dateString) {
		var parts = dateString.split(/[\s\/:]/); // Split the string by space, /, or :
		// parts[0] -> day, parts[1] -> month, parts[2] -> year
		// parts[3] -> hours, parts[4] -> minutes
		var day = parseInt(parts[0], 10);
		var month = parseInt(parts[1], 10) - 1; // Subtract 1 from month since months are zero-indexed
		var year = parseInt(parts[2], 10);
		var hours = parseInt(parts[3], 10);
		var minutes = parseInt(parts[4], 10);
		return new Date(year, month, day, hours, minutes);
	}

	$scope.harbourDateCheck = function(newValue) {
		if (newValue != null && newValue != undefined && newValue != '') {
			$http.post('app/operations/arrivalreport/checkArrival', $scope.arrivalReport).success(function(resultBean) {
				if (resultBean.success == false) {
					logger.logError('Arrival Date & Time should be greater than Previous Port Departure Date & Time!!');
					$scope.arrivalReport.harbourDate = '';
				} else {
				}
			}).error(function(data) {
			})
		}
	};

	$scope.update = function(arrivalReportForm) {
		//        $('#update').attr('disabled',true);
		$scope.arrivalReport['bunkerTypeList'] = $scope.bunkerTypeList;
		var flag = $scope.arrivalValidation();
		if (flag == true) {
			flag = $scope.robAndDateChronologicalValidation($scope.arrivalReport);
		}
		if (flag == true) {
			$scope.arrivalReport.tugsMand = $scope.tugsMand;
			var flagDateCheck = $scope.dateCheckNew($scope.arrivalReport);
			if (flagDateCheck == true) {
				if (new validationService().checkFormValidity(arrivalReportForm)) {
					if (!moment($scope.arrivalReport.harbourDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Vessel Arrived Outer Harbour(EOSP) ON format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.pilotStationDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Vessel Arrived Pilot Station ON format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.anchoredDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Anchored ON format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.anchoredAwayDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Anchor Aweigh format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.pilotOnBoardDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Pilot On Board ON format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (($scope.arrivalReport.pilotAway == null || $scope.arrivalReport.pilotAway.trim() == '') && !moment($scope.arrivalReport.pilotAway, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Pilot Away/FEW format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.birthedOnDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Berthed ON format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.expectDepartDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Expected Time of Departure format should be DD/MM/YYYY hh:mm");
						flag = false;
					} 
//					else if (($scope.arrivalReport.wfm == null || $scope.arrivalReport.wfm == undefined || $scope.arrivalReport.wfm != '') && !moment($scope.arrivalReport.wfm, 'DD/MM/YYYY HH:mm', true).isValid()) {
//						logger.logError("Window start time format should be DD/MM/YYYY hh:mm");
//						flag = false;
//					}

					// ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port)

					else if ($scope.arrivalReport.portCode == 'ESVGO') {
						$scope.arrivalReport.firstLineAshore = $('#first_line_ashore').find(':text').val();

						if ($scope.arrivalReport.firstLineAshore == null || $scope.arrivalReport.firstLineAshore == undefined || $scope.arrivalReport.firstLineAshore.trim() == '') {
							logger.logError("First Line Ashore Date is Required.");
							flag = false;
						} else {
							if (!moment($scope.arrivalReport.firstLineAshore, 'DD/MM/YYYY HH:mm', true).isValid()) {
								logger.logError("First Line Ashore format should be DD/MM/YYYY hh:mm");
								flag = false;
							}
						}
					}

					// END

					// ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA)

					else if ($scope.arrivalReport.portCode == 'MAAGA') {
						if ($scope.arrivalReport.arrivalSpeedBoatHrs == null || $scope.arrivalReport.arrivalSpeedBoatHrs == undefined || $scope.arrivalReport.arrivalSpeedBoatHrs.trim() == '') {
							logger.logError("Arrival Speed Boat Hrs should not be empty");
							flag = false;
						}
					}

					// END 
                    
                    // ADDED BY SUNDAR FOR INCCU PORT START [INCCU port Report - Update]
                    
                    else if ($scope.arrivalReport.portCode == 'INCCU') {
                        $scope.arrivalReport.nsdIdleBerthDate = $('#nsd_berth_date').find(':text').val();
                        $scope.arrivalReport.nsdIdleUnberthDate = $('#nsd_unberth_date').find(':text').val();
                        
                        if ($scope.arrivalReport.nsdIdleBerthDate == null || $scope.arrivalReport.nsdIdleBerthDate == undefined || $scope.arrivalReport.nsdIdleBerthDate.trim() == '') {
                            logger.logError("NSD Idle Berth Date is Required.");
                            flag = false;
                        } else {
                            if (!moment($scope.arrivalReport.nsdIdleBerthDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                                logger.logError("NSD Idle Berth format should be DD/MM/YYYY hh:mm");
                                flag = false;
                            }
                        }

                        if ($scope.arrivalReport.nsdIdleUnberthDate == null || $scope.arrivalReport.nsdIdleUnberthDate == undefined || $scope.arrivalReport.nsdIdleUnberthDate.trim() == '') {
                            logger.logError("NSD Idle Unberth Date is Required.");
                            flag = false;
                        } else {
                            if (!moment($scope.arrivalReport.nsdIdleUnberthDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                                logger.logError("NSD Idle Unberth format should be DD/MM/YYYY hh:mm");
                                flag = false;
                            }
                        }
                    }

					// END

					// ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023)

					else if ($scope.arrivalReport.portCode == 'ESTTI') {
						if ($scope.arrivalReport.numberOfRopesUsed == null || $scope.arrivalReport.numberOfRopesUsed == undefined || $scope.arrivalReport.numberOfRopesUsed.trim() == '') {
							logger.logError("Number of Ropes Used Cannot be empty");
							flag = false;
						}
					}
                
                   // END

					// ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034)

					else if ($scope.arrivalReport.portCode == 'MYPKG') {
						if ($scope.arrivalReport.additionalTugUsed == null || $scope.arrivalReport.additionalTugUsed == undefined || $scope.arrivalReport.additionalTugUsed.trim() == '') {
							logger.logError("Additional Tug Used Cannot be empty");
							flag = false;
						}
					}

				   // END
					
					var prevVoyClsDateCheck = true;
					var prevVoyBunkerQtyCheck = true;
						var onHireAvailable = false;
						var isHarborAfterOnHire = true;
					if ($scope.arrivalReport.prevVoyageClosed) {
						var dateString1 = $scope.arrivalReport.harbourDate;
						var dateString2 = $scope.arrivalReport.prevVoyageClosingDate;
						var dateString3 = $scope.onHireDate;
						var date1 = parseDate(dateString1);
						var date2 = parseDate(dateString2);
						
						if ($scope.onHireDate != '' && $scope.onHireDate != undefined && $scope.onHireDate != null) {
							onHireAvailable = true;
							var date3 = parseDate(dateString3);
							if (date3 > date1) {
								isHarborAfterOnHire = false;
							}
						}

						if (date1.getTime() != date2.getTime()) {
							prevVoyClsDateCheck = false;
						}

						var bunkerQtyError = arrivalBunkerAboveDeparture();
						if (bunkerQtyError) {
							prevVoyBunkerQtyCheck = false;
						}
					}

					if (flag == true && $scope.saveClick == false) {
						$scope.saveClick = false;
						var flagPilotAway = $scope.pilotAwayValidation($scope.arrivalReport);
						if (flagPilotAway == true) {
							var flagPilotOnBoard = $scope.pilotOnBoardValidation($scope.arrivalReport);
							if (flagPilotOnBoard == true) {
								var flagPreviousDepartureDate = $scope.previousDepartureDate($scope.arrivalReport);
								if (flagPreviousDepartureDate == true) {
									if (prevVoyClsDateCheck == true || (onHireAvailable && isHarborAfterOnHire)) {
										if (prevVoyBunkerQtyCheck == true || (onHireAvailable && isHarborAfterOnHire)) {
											$http.post('app/operations/arrivalreport/update', $scope.arrivalReport).success(function(result) {
												if (result.success == false) {
													$scope.saveClick = false;
													//                                       $('#update').attr('disabled',false);
													logger.logError("Please try again later.");
												} else {
													$scope.saveClick = false;
													logger.logSuccess("Vessel Arrival Report for Voyage - " + $scope.arrivalReport.voyageId + " Port - " + $scope.arrivalReport.port + " updated successfully.");
													$state.go('app.operations.vesselreport.arrivalreport');
												}
											}).error(function(data) {
												$scope.saveClick = false;
												console.log("data" + data);
											});
										} else {
											if (!isHarborAfterOnHire) {
												logger.logError('Vessel Arrival Date & Time should be greater than or equal to the OnHire Date & Time!!   ' + $scope.onHireDate);
											} else {
												logger.logError(bunkerQtyError);
											}
											$scope.doubleClickCheck = false;
										}

									} else {
										if (!isHarborAfterOnHire) {
											logger.logError('Vessel Arrival Date & Time should be greater than or equal to the OnHire Date & Time!!   ' + $scope.onHireDate);
										} else {
										logger.logError('Vessel Arrived Outer Harbour(EOSP) ON date/time is not correct with previous voyage closing date/time!!');
											$scope.arrivalReport.harbourDate = '';
										}
										$scope.doubleClickCheck = false;
									}
								} else {
									logger.logError('Arrival Date & Time should be greater than Previous Port Departure Date & Time!!');
									$scope.arrivalReport.harbourDate = '';
								}
							} else {
								$scope.arrivalReport.pilotOnBoardDate = '';
								logger.logError(" Pilot On Board should be greater than Vessel Arrived Outer Harbour(EOSP)");
							}
						} else {
							$scope.arrivalReport.pilotAway = '';
							logger.logError("Pilot Away should be greater than Vessel Arrived Outer Harbour");
						}
					}
				} else {
					//                $('#update').attr('disabled',false);
					toaster.pop('error', "Please fill the required fields",
						logger.getErrorHtmlNew(arrivalReportForm.$validationSummary), 555000, 'trustedHtml');
				}
			}
			/*else{
				logger.logError('Please check Arrival,Berth & Departure Timings!');
	//          logger.logError($scope.dateErrorMsg);
			}*/
		} else {
			//            $('#update').attr('disabled',false);
		}
	};
	$scope.cancel = function() {
		$state.go('app.operations.vesselreport.arrivalreport');
		// var opr="cancel"; ,{opr:"cancel"}
		// $location.path("/operations/vesselreport/arrivalreport");
	};



	// ADDED BY SUNDAR FOR VALIDATIONS

	$scope.dateCheckNew = function(arrivalReport) {
		var flag = true;
		if (arrivalReport.company == 'C0001') {
			if (arrivalReport.harbourDate != null && arrivalReport.birthedOnDate != null && arrivalReport.expectDepartDate != null && arrivalReport.pilotStationDate != null && arrivalReport.anchoredDate != null && arrivalReport.pilotOnBoardDate != null && arrivalReport.pilotAway != null
				&& arrivalReport.harbourDate != undefined && arrivalReport.birthedOnDate != undefined && arrivalReport.expectDepartDate != undefined && arrivalReport.pilotStationDate != undefined && arrivalReport.anchoredDate != undefined && arrivalReport.pilotOnBoardDate != undefined && arrivalReport.pilotAway != undefined
				&& arrivalReport.harbourDate != '' && arrivalReport.birthedOnDate != '' && arrivalReport.expectDepartDate != '' && arrivalReport.pilotStationDate != '' && arrivalReport.anchoredDate != '' && arrivalReport.pilotOnBoardDate != '' && arrivalReport.pilotAway != '') {
				var hbDate = moment(arrivalReport.harbourDate, "DD/MM/YYYY HH:mm");
				var pilotsatation = moment(arrivalReport.pilotStationDate, "DD/MM/YYYY HH:mm");
				var anchored = moment(arrivalReport.anchoredDate, "DD/MM/YYYY HH:mm");
				var anchoredAweight = moment(arrivalReport.anchoredAwayDate, "DD/MM/YYYY HH:mm")
				var piloton = moment(arrivalReport.pilotOnBoardDate, "DD/MM/YYYY HH:mm");
				var berthDate = moment(arrivalReport.birthedOnDate, "DD/MM/YYYY HH:mm");
				var pilotaway = moment(arrivalReport.pilotAway, "DD/MM/YYYY HH:mm");
				var depDate = moment(arrivalReport.expectDepartDate, "DD/MM/YYYY HH:mm");




				if (!hbDate.isAfter(pilotsatation)) {
					if (!pilotsatation.isAfter(anchored)) {
						if (!anchored.isAfter(anchoredAweight)) {
							if (!anchoredAweight.isAfter(piloton)) {
								if (piloton.isBefore(berthDate)) {
									if (berthDate.isBefore(pilotaway)) {
										if (pilotaway.isBefore(depDate)) {
											flag = true;
										} else {
											flag = false;
											/*$scope.arrivalReport.pilotAway = '';*/
											logger.logError("Pilot Away/FWE should be lesser than Expected Time of Departure");
										}
									} else {
										flag = false;
										/*$scope.arrivalReport.pilotAway = '';*/
										logger.logError("Berthed ON should be lesser than Pilot Away/FWE");
									}
								} else {
									flag = false;
									/*$scope.arrivalReport.birthedOnDate = '';*/
									logger.logError("Pilot On should be lesser than  Berthed ON");
								}
							} else {
								flag = false;
								/*$scope.arrivalReport.pilotOnBoardDate = '';*/
								logger.logError("Anchor Aweigh  should be lesser than or equal to Pilot On Board ON");
							}
						} else {
							flag = false;
							/*$scope.arrivalReport.pilotStationDate = '';*/
							logger.logError("Anchored ON should be lesser than or equal to Anchor Aweigh");
						}
					} else {
						flag = false;
						/*$scope.arrivalReport.anchoredDate = '';*/
						logger.logError("Vessel Arrived Pilot Station ON should be lesser than or equal to Anchored ON");
					}

				} else {
					flag = false;
					/*$scope.arrivalReport.harbourDate = '';*/
					logger.logError("Vessel arrived EOSP should be lesser than or equal to Vessel Arrived Pilot Station ON");
				}
			}
		}
		return flag;
	}

	$scope.previousDepartureDate = function(arrivalReport) {
		var flag = true;
		if (arrivalReport.company == 'C0001') {
			if (arrivalReport.harbourDate != undefined && arrivalReport.harbourDate != null && arrivalReport.harbourDate != '') {
				var i = 0;
				(function(i) {
					$http.post('app/operations/arrivalreport/checkArrival', $scope.arrivalReport).success(function(resultBean) {
						if (resultBean.success == true) {
							flag = true;
						} else {
							flag = false;
						}
					}).error(function(data) {
					})
				})(i);
			}
		}
		return flag;
	}

	$scope.pilotOnBoardValidation = function(arrivalReport) {
		var flag = true;
		if (arrivalReport.harbourDate != '' && arrivalReport.pilotOnBoardDate != '') {
			var fromDateTime = arrivalReport.harbourDate;
			var toDateTime = arrivalReport.pilotOnBoardDate;
			var fDarray = fromDateTime.split(" ");
			var fromDate = fDarray[0];
			var startTime = fDarray[1];
			var tDarray = toDateTime.split(" ");
			var toDate = tDarray[0];
			var endTime = tDarray[1];
			fromDate = fromDate.split("/");
			fromDate = fromDate[2] + "," + fromDate[1] + "," + fromDate[0];
			var fromDT = new Date(fromDate + " " + startTime);
			toDate = toDate.split("/");
			toDate = toDate[2] + "," + toDate[1] + "," + toDate[0];
			var toDT = new Date(toDate + " " + endTime);
			if (fromDT >= toDT) {
				flag = false;
			}
		}
		return flag;
	}

	$scope.pilotAwayValidation = function(arrivalReport) {
		var flag = true;
		if (arrivalReport.harbourDate != '' && arrivalReport.pilotAway != '') {
			var fromDateTime = arrivalReport.harbourDate;
			var toDateTime = arrivalReport.pilotAway;
			var fDarray = fromDateTime.split(" ");
			var fromDate = fDarray[0];
			var startTime = fDarray[1];
			var tDarray = toDateTime.split(" ");
			var toDate = tDarray[0];
			var endTime = tDarray[1];
			fromDate = fromDate.split("/");
			fromDate = fromDate[2] + "," + fromDate[1] + "," + fromDate[0];
			var fromDT = new Date(fromDate + " " + startTime);
			toDate = toDate.split("/");
			toDate = toDate[2] + "," + toDate[1] + "," + toDate[0];
			var toDT = new Date(toDate + " " + endTime);
			if (fromDT >= toDT) {
				flag = false;
			}
		}
		return flag;
	}

	// END

	$scope.arrivalValidation = function() {
		var flag = true;
		$scope.arrivalReport.harbourDate = $('#harbour_date').find(':text').val();
		$scope.arrivalReport.pilotStationDate = $('#vsl_arrd_pilot_date').find(':text').val();
		$scope.arrivalReport.anchoredDate = $('#anchored_date').find(':text').val();
		$scope.arrivalReport.anchoredAwayDate = $('#anchored_aweigh').find(':text').val();
		$scope.arrivalReport.pilotOnBoardDate = $('#pil_board_on').find(':text').val();
		$scope.arrivalReport.birthedOnDate = $('#berthed_on').find(':text').val();
		$scope.arrivalReport.expectDepartDate = $('#etd_date').find(':text').val();
		//        if($scope.arrivalReport.company=='C0001'){
		if ($scope.arrivalReport.harbourDate == null || $scope.arrivalReport.harbourDate == undefined || $scope.arrivalReport.harbourDate.trim() == '') {
			logger.logError("Vessel Arrived Outer Harbour(EOSP) ON is Required.");
			flag = false;
		} else if ($scope.arrivalReport.pilotStationDate == null || $scope.arrivalReport.pilotStationDate == undefined || $scope.arrivalReport.pilotStationDate.trim() == '') {
			logger.logError("Vessel Arrived Pilot Station ON is Required.");
			flag = false;
		} else if ($scope.arrivalReport.anchoredDate == null || $scope.arrivalReport.anchoredDate == undefined || $scope.arrivalReport.anchoredDate.trim() == '') {
			logger.logError("Anchored ON is Required.");
			flag = false;
		} else if ($scope.arrivalReport.anchoredAwayDate == null || $scope.arrivalReport.anchoredAwayDate == undefined || $scope.arrivalReport.anchoredAwayDate.trim() == '') {
			logger.logError("Anchor Aweigh is Required.");
			flag = false;
		} else if ($scope.arrivalReport.pilotOnBoardDate == null || $scope.arrivalReport.pilotOnBoardDate == undefined || $scope.arrivalReport.pilotOnBoardDate.trim() == '') {
			logger.logError("Pilot On Board ON is Required.");
			flag = false;
		} else if ($scope.arrivalReport.birthedOnDate == null || $scope.arrivalReport.birthedOnDate == undefined || $scope.arrivalReport.birthedOnDate.trim() == '') {
			logger.logError("Berthed ON is Required.");
			flag = false;
		} else if ($scope.arrivalReport.expectDepartDate == null || $scope.arrivalReport.expectDepartDate == undefined || $scope.arrivalReport.expectDepartDate.trim() == '') {
			logger.logError("Expected Time of Departure is Required.");
			flag = false;
		} else if (($scope.arrivalReport.dieselPrice == null || $scope.arrivalReport.dieselPrice == undefined || $scope.arrivalReport.dieselPrice == '') && $scope.arrivalReport.portCode == 'THLCH') {
			logger.logError("Enter tht Diesel Price");
			flag = false;
		}
		
		else if ($scope.arrivalReport.harbourDateFoQty == null || $scope.arrivalReport.harbourDateFoQty === '') {
			logger.logError("Vessel Arrived Outer Harbour(EOSP) VLSFO Qty is Required.");
			flag = false;
		} else if ($scope.arrivalReport.harbourDateDoQty == null || $scope.arrivalReport.harbourDateDoQty === '') {
			logger.logError("Vessel Arrived Outer Harbour(EOSP) LSMGO Qty is Required.");
			flag = false;
		} else if ($scope.arrivalReport.pilotStationDateFoQty == null || $scope.arrivalReport.pilotStationDateFoQty === '') {
			logger.logError("Vessel Arrived Pilot Station VLSFO Qty is Required.");
			flag = false;
		} else if ($scope.arrivalReport.pilotStationDateDoQty == null || $scope.arrivalReport.pilotStationDateDoQty === '') {
			logger.logError("Vessel Arrived Pilot Station LSMGO Qty is Required.");
			flag = false;
		} else if ($scope.arrivalReport.anchoredDateFoQty == null || $scope.arrivalReport.anchoredDateFoQty === '') {
			logger.logError("Anchored ON VLSFO Qty is Required.");
			flag = false;
		} else if ($scope.arrivalReport.anchoredDateDoQty == null || $scope.arrivalReport.anchoredDateDoQty === '') {
			logger.logError("Anchored ON LSMGO Qty is Required.");
			flag = false;
        } else if ($scope.arrivalReport.anchoredAwayDateFoQty == null || $scope.arrivalReport.anchoredAwayDateFoQty === '') {
			logger.logError("Anchor Aweigh VLSFO Qty is Required.");
			flag = false;
		} else if ($scope.arrivalReport.anchoredAwayDateDoQty == null || $scope.arrivalReport.anchoredAwayDateDoQty === '') {
			logger.logError("Anchor Aweigh LSMGO Qty is Required.");
			flag = false;
		} else if ($scope.arrivalReport.pilotOnBoardDateFoQty == null || $scope.arrivalReport.pilotOnBoardDateFoQty === '') {
			logger.logError("Pilot On Board VLSFO Qty is Required.");
			flag = false;
		} else if ($scope.arrivalReport.pilotOnBoardDateDoQty == null || $scope.arrivalReport.pilotOnBoardDateDoQty === '') {
			logger.logError("Pilot On Board LSMGO Qty is Required.");
			flag = false;
		} else if ($scope.arrivalReport.birthedOnDateFoQty == null || $scope.arrivalReport.birthedOnDateFoQty === '') {
			logger.logError("Berthed ON VLSFO Qty is Required.");
			flag = false;
		} else if ($scope.arrivalReport.birthedOnDateDoQty == null || $scope.arrivalReport.birthedOnDateDoQty === '') {
			logger.logError("Berthed ON LSMGO Qty is Required.");
			flag = false;
		} else if ($scope.arrivalReport.pilotAwayFoQty == null || $scope.arrivalReport.pilotAwayFoQty === '') {
			logger.logError("Pilot Away/FWE VLSFO Qty is Required.");
			flag = false;
		} else if ($scope.arrivalReport.pilotAwayDoQty == null || $scope.arrivalReport.pilotAwayDoQty === '') {
			logger.logError("Pilot Away/FWE LSMGO Qty is Required.");
			flag = false;
		}
		
		
		if ($scope.arrivalReport.additionalTugUsed == 'YES') {
			if ($scope.tugsMand.mandTugsUsed == null || $scope.tugsMand.mandTugsUsed == undefined || $scope.tugsMand.mandTugsUsed == 0) {
				logger.logError("Mandatory Tugs Used is Required.");
				flag = false;
			} else if ($scope.tugsMand.isBowThrustOpr == 'Y' && ($scope.tugsMand.bowThrustUsed == null || $scope.tugsMand.bowThrustUsed == undefined || $scope.tugsMand.bowThrustUsed == 0)) {
				logger.logError("No. of Bow Thruster Used is Required.");
				flag = false;
			} else if ($scope.tugsMand.mandRemarks == null || $scope.tugsMand.mandRemarks == undefined || $scope.tugsMand.mandRemarks.trim() == '') {
				logger.logError("Remarks for Additional Tugs Used is Required.");
				flag = false;
			}
		}

        
		//        }
		return flag;
	}


	//    $scope.$watch('[arrivalReport.harbourDate,arrivalReport.pilotOnBoardDate]', function(newValue) {
	//        debugger;
	//       /* var startTime = moment('11:50:33 AM', 'h:mm:ss a');
	//        var endTime = moment('10:50:33 AM', 'h:mm:ss a');
	//        if(startTime.isBefore(endTime)) {
	//            console.log("Correct. Start Time is below End Time");   
	//           } else {
	//           console.log("Error. Start Time is more than End Time");
	//           }*/
	//        if (newValue != "") {
	//            if ($scope.arrivalReport.harbourDate != '' && $scope.arrivalReport.pilotOnBoardDate != '') {
	//                var fromDateTime = $scope.arrivalReport.harbourDate;
	//                var toDateTime = $scope.arrivalReport.pilotOnBoardDate;
	//               var  fDarray = fromDateTime.split(" ");
	//               var fromDate = fDarray[0];
	////               var startTime = moment(fDarray[1] , 'h:mm' );
	//               var startTime =fDarray[1];
	//               
	//               var  tDarray = toDateTime.split(" ");
	//               var toDate = tDarray[0];
	//             //  var endTime = moment(tDarray[1] , 'h:mm');
	//               var endTime = tDarray[1];
	//               
	//               
	//               fromDate = fromDate.split("/");
	//               fromDate = fromDate[2]+","+ fromDate[1]+","+ fromDate[0];
	//               var fromDT = new Date(fromDate+" "+startTime);
	//               toDate = toDate.split("/");
	//                toDate = toDate[2]+","+ toDate[1]+","+ toDate[0];
	//                var toDT = new Date(toDate+" "+endTime);
	//                if(fromDT >= toDT)/* && (startTime.getTime() >= endTime.getTime()))*/ {
	//             /*  $scope.arrivalReport.harbourDate = '';*/
	//                    $scope.arrivalReport.pilotOnBoardDate = '';
	//                    logger.logError(" Pilot On Board should be greater than Vessel Arrived Outer Harbour(EOSP)");
	//                }
	//            }
	//        }
	//    });

	//    $scope.$watchCollection('[arrivalReport.harbourDate,arrivalReport.birthedOnDate,arrivalReport.expectDepartDate]', function(newVal,oldVal) {
	//        if($scope.arrivalReport.company=='C0001'){
	//        if($scope.arrivalReport.harbourDate!=undefined && $scope.arrivalReport.harbourDate!=null && $scope.arrivalReport.harbourDate!=''){
	//            $http.post('app/operations/arrivalreport/checkArrival', $scope.arrivalReport).success(function(resultBean) {
	//                if (resultBean.success == true) {
	////                    $scope.dateCheck=false;
	////                    debugger;
	//                } else {
	//                    logger.logError('Arrival Date & Time should be greater than Previous Port Departure Date & Time!!');
	//                    $scope.arrivalReport.harbourDate='';
	//                }
	//            }).error(function(data) {
	//               // logger.logError("Error Please Try Again");
	//            });
	//        }
	//        
	//        if($scope.arrivalReport.harbourDate!= null  && $scope.arrivalReport.birthedOnDate!= null && $scope.arrivalReport.expectDepartDate!= null
	//                && $scope.arrivalReport.harbourDate!= undefined && $scope.arrivalReport.birthedOnDate!= undefined && $scope.arrivalReport.expectDepartDate!= undefined
	//                && $scope.arrivalReport.harbourDate!= '' && $scope.arrivalReport.birthedOnDate!= '' && $scope.arrivalReport.expectDepartDate!= ''){
	//            var hbDate = moment($scope.arrivalReport.harbourDate, "DD/MM/YYYY HH:mm");
	//            var berthDate = moment($scope.arrivalReport.birthedOnDate, "DD/MM/YYYY HH:mm");
	//            var depDate = moment($scope.arrivalReport.expectDepartDate, "DD/MM/YYYY HH:mm");
	//            
	//            if(hbDate.isBefore(berthDate) &&  berthDate.isBefore(depDate) ){
	////                if( pilotOnDate.isSameOrBefore(berthDate) &&  berthDate.isSameOrBefore(depDate) ){
	//                    $scope.dateCheck=true;
	////                }else{
	////                    logger.logError('Please check Arrival,Berth & Departure Timings!');
	////                    $scope.dateCheck=false;
	////                    $scope.dateErrorMsg = 'Please check Arrival,Berth & Departure Timings!';
	////                }
	//            }
	//            else{
	//                logger.logError('Please check Arrival,Berth & Departure Timings!');
	//                $scope.dateCheck=false;
	//                $scope.dateErrorMsg = 'Please check Arrival,Berth & Departure Timings!';
	//            }
	//        }
	//        }else{
	//            $scope.dateCheck=true;
	//        }
	//    });

	$scope.submit = function(arrivalReportForm) {

		$scope.arrivalReport['bunkerTypeList'] = $scope.bunkerTypeList;
		var flag = $scope.arrivalValidation();
		// Same chronological date / ROB qty check as save() and update(), before the CR popup opens
		if (flag == true) {
			flag = $scope.robAndDateChronologicalValidation($scope.arrivalReport);
		}
		if (flag == true) {
			$scope.arrivalReport.tugsMand = $scope.tugsMand;
			var flagDateCheck = $scope.dateCheckNew($scope.arrivalReport);
			if (flagDateCheck == true) {
				if (new validationService().checkFormValidity(arrivalReportForm)) {
					if (!moment($scope.arrivalReport.harbourDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Vessel Arrived Outer Harbour(EOSP) ON format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.pilotStationDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Vessel Arrived Pilot Station ON format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.anchoredDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Anchored ON format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.anchoredAwayDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Anchor Aweigh format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.pilotOnBoardDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Pilot On Board ON format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (($scope.arrivalReport.pilotAway == null || $scope.arrivalReport.pilotAway.trim() == '') && !moment($scope.arrivalReport.pilotAway, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Pilot Away/FEW format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.birthedOnDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Berthed ON format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.expectDepartDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Expected Time of Departure format should be DD/MM/YYYY hh:mm");
						flag = false;
					}
//					else if (!moment($scope.arrivalReport.wfm, 'DD/MM/YYYY HH:mm', true).isValid()) {
//						logger.logError("Window start time format should be DD/MM/YYYY hh:mm");
//						flag = false;
//					}
					else if ($scope.arrivalReport.reason == null || $scope.arrivalReport.reason == undefined || $scope.arrivalReport.reason.trim()=='') {
						logger.logError("Reason is Required");
						flag = false;
					}

					// ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port)

					else if ($scope.arrivalReport.portCode == 'ESVGO') {
						$scope.arrivalReport.firstLineAshore = $('#first_line_ashore').find(':text').val();

						if ($scope.arrivalReport.firstLineAshore == null || $scope.arrivalReport.firstLineAshore == undefined || $scope.arrivalReport.firstLineAshore.trim() == '') {
							logger.logError("First Line Ashore Date is Required.");
							flag = false;
						} else {
							if (!moment($scope.arrivalReport.firstLineAshore, 'DD/MM/YYYY HH:mm', true).isValid()) {
								logger.logError("First Line Ashore format should be DD/MM/YYYY hh:mm");
								flag = false;
							}
						}
					}

					// END

					// ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA)

					else if ($scope.arrivalReport.portCode == 'MAAGA') {
						if ($scope.arrivalReport.arrivalSpeedBoatHrs == null || $scope.arrivalReport.arrivalSpeedBoatHrs == undefined || $scope.arrivalReport.arrivalSpeedBoatHrs.trim() == '') {
							logger.logError("Arrival Speed Boat Hrs should not be empty");
							flag = false;
						}
					}

					// END 
                    
                    // ADDED BY SUNDAR FOR INCCU PORT START [INCCU port Report - Update]
                    
                    else if ($scope.arrivalReport.portCode == 'INCCU') {
                        $scope.arrivalReport.nsdIdleBerthDate = $('#nsd_berth_date').find(':text').val();
                        $scope.arrivalReport.nsdIdleUnberthDate = $('#nsd_unberth_date').find(':text').val();
                        
                        if ($scope.arrivalReport.nsdIdleBerthDate == null || $scope.arrivalReport.nsdIdleBerthDate == undefined || $scope.arrivalReport.nsdIdleBerthDate.trim() == '') {
                            logger.logError("NSD Idle Berth Date is Required.");
                            flag = false;
                        } else {
                            if (!moment($scope.arrivalReport.nsdIdleBerthDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                                logger.logError("NSD Idle Berth format should be DD/MM/YYYY hh:mm");
                                flag = false;
                            }
                        }

                        if ($scope.arrivalReport.nsdIdleUnberthDate == null || $scope.arrivalReport.nsdIdleUnberthDate == undefined || $scope.arrivalReport.nsdIdleUnberthDate.trim() == '') {
                            logger.logError("NSD Idle Unberth Date is Required.");
                            flag = false;
                        } else {
                            if (!moment($scope.arrivalReport.nsdIdleUnberthDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                                logger.logError("NSD Idle Unberth format should be DD/MM/YYYY hh:mm");
                                flag = false;
                            }
                        }
                    }

					// END

					// ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023)

					else if ($scope.arrivalReport.portCode == 'ESTTI') {
						if ($scope.arrivalReport.numberOfRopesUsed == null || $scope.arrivalReport.numberOfRopesUsed == undefined || $scope.arrivalReport.numberOfRopesUsed.trim() == '') {
							logger.logError("Number of Ropes Used Cannot be empty");
							flag = false;
						}
					}
                
                   // END

					// ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034)

					else if ($scope.arrivalReport.portCode == 'MYPKG') {
						if ($scope.arrivalReport.additionalTugUsed == null || $scope.arrivalReport.additionalTugUsed == undefined || $scope.arrivalReport.additionalTugUsed.trim() == '') {
							logger.logError("Additional Tug Used Should not be empty");
							flag = false;
						}
					}

				   // END

					if (flag == true && $scope.saveClick == false) {
						$scope.saveClick = false;
						var flagPilotAway = $scope.pilotAwayValidation($scope.arrivalReport);
						if (flagPilotAway == true) {
							var flagPilotOnBoard = $scope.pilotOnBoardValidation($scope.arrivalReport);
							if (flagPilotOnBoard == true) {
								var flagPreviousDepartureDate = $scope.previousDepartureDate($scope.arrivalReport);
								if (flagPreviousDepartureDate == true) {
									ngDialog.open({
										scope: $scope,
										template: 'vesselarrivalpopupdialogbox',
										controller: $controller('vesselarrivalCtrl', {
											$scope: $scope
										}),
										className: 'ngdialog-theme-plain',
										showClose: false,
										closeByDocument: false,
										closeByEscape: false,
										preCloseCallback: $scope.getList

									});
								} else {
									logger.logError('Arrival Date & Time should be greater than Previous Port Departure Date & Time!!');
									$scope.arrivalReport.harbourDate = '';
								}
							} else {
								$scope.arrivalReport.pilotOnBoardDate = '';
								logger.logError(" Pilot On Board should be greater than Vessel Arrived Outer Harbour(EOSP)");
							}
						} else {
							$scope.arrivalReport.pilotAway = '';
							logger.logError("Pilot Away should be greater than Vessel Arrived Outer Harbour");
						}




						/*$http.post('app/operations/arrivalreport/savecr',  $scope.arrivalReport).success(function(result) {
							if (result.success == false) {
							   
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
		
						});*/
					}
				} else {

					toaster.pop('error', "Please fill the required fields",
						logger.getErrorHtmlNew(arrivalReportForm.$validationSummary), 55000, 'trustedHtml');
				}
			}
			/*else{
				logger.logError('Please check Arrival,Berth & Departure Timings!');
//              logger.logError($scope.dateErrorMsg);
			}*/
		} else {

		}
	}
	
	
//////////////////////////////////////////////////
	$scope.refreshDelayLists = function() {
	    $scope.dayList = [];
	    for (var d = 0; d <= 365; d++) { $scope.dayList.push(d); }

	    $scope.hourList = [];
	    for (var i = 0; i <= 23; i++) { $scope.hourList.push(i); } // 0-23

	    $scope.minuteList = [];
	    for (var j = 0; j <= 59; j++) { $scope.minuteList.push(j); } // 0-59
	};
	$scope.refreshDelayLists();

	
$scope.calculateBerthingDelay = function() {
    var hDateStr = $scope.arrivalReport.harbourDate;
    var bDateStr = $scope.arrivalReport.birthedOnDate;

    if (hDateStr && bDateStr) {
        var start = moment(hDateStr, 'DD/MM/YYYY HH:mm');
        var end = moment(bDateStr, 'DD/MM/YYYY HH:mm');

        if (start.isValid() && end.isValid()) {
            var diffInMinutes = end.diff(start, 'minutes');

            $timeout(function() {
                if (diffInMinutes >= 0) {
                    var totalHours = Math.floor(diffInMinutes / 60);
                    
                    $scope.arrivalReport.berthingDelayDay = Math.floor(totalHours / 24);
                    $scope.arrivalReport.berthingDelayHour = totalHours % 24;
                    $scope.arrivalReport.berthingDelayMin = diffInMinutes % 60;
                } else {
                    $scope.arrivalReport.berthingDelayDay = 0;
                    $scope.arrivalReport.berthingDelayHour = 0;
                    $scope.arrivalReport.berthingDelayMin = 0;
                }
                console.log("Calculated: ", $scope.arrivalReport.berthingDelayDay, "d ", $scope.arrivalReport.berthingDelayHour, "h");
            });
        }
    }
};

$scope.$watch('arrivalReport.harbourDate', function(val) { if(val) $scope.calculateBerthingDelay(); });
$scope.$watch('arrivalReport.birthedOnDate', function(val) { if(val) $scope.calculateBerthingDelay(); });
	

	
	///////////////////////////////////////////////////
	
});

app.controller('vesselarrivalsaveCtrl', function($state, $scope, $rootScope, $http, logger, $log, ngDialog,$modal, $location, $filter, utilsService, toaster, $stateParams, validationService) {

	// Function to parse date string in the format dd/mm/yyyy hh:mm
	function parseDate(dateString) {
		var parts = dateString.split(/[\s\/:]/); // Split the string by space, /, or :
		// parts[0] -> day, parts[1] -> month, parts[2] -> year
		// parts[3] -> hours, parts[4] -> minutes
		var day = parseInt(parts[0], 10);
		var month = parseInt(parts[1], 10) - 1; // Subtract 1 from month since months are zero-indexed
		var year = parseInt(parts[2], 10);
		var hours = parseInt(parts[3], 10);
		var minutes = parseInt(parts[4], 10);
		return new Date(year, month, day, hours, minutes);
	}
	
	function arrivalBunkerAboveDeparture() {
		var fuels = [{ id: 'BT012', name: 'VLSFO', qty: $scope.arrivalReport.harbourDateFoQty, closingQty: $scope.arrivalReport.prevVoyClosingVLSFOQty },
			{ id: 'BT010', name: 'LSMGO', qty: $scope.arrivalReport.harbourDateDoQty, closingQty: $scope.arrivalReport.prevVoyClosingLSMGOQty }];
		for (var i = 0; i < fuels.length; i++) {
			var deptQty = $scope.prevDeptRob[fuels[i].id];
			var arrQty = isNaN(parseFloat(fuels[i].qty)) ? 0 : parseFloat(fuels[i].qty);
			var closingQty = isNaN(parseFloat(fuels[i].closingQty)) ? 0 : parseFloat(fuels[i].closingQty);
			if (Math.abs(arrQty - closingQty) > 0.001) {
				return 'Arrival (EOSP) ' + fuels[i].name + ' ' + arrQty + ' does not match Actual Voyage closing ' + closingQty + ' for previous voyage. Please check bunker qty!!';
			}
			if (!isNaN(deptQty) && arrQty - deptQty > 0.001) {
				return 'Arrival (EOSP) ' + fuels[i].name + ' ' + arrQty + ' cannot be more than previous departure ROB ' + deptQty + '. Please check bunker qty!!';
			}
		}
		return null;
	}
	
	// if($scope.arrivalReport.wfm!=null&&$scope.arrivalReport.wfm!=undefined&&$scope.arrivalReport.wfm!=''){
	$scope.confirm = function(arrivalReportForm) {
		//      $('#add').attr('disabled',true);
		ngDialog.close();
		$scope.arrivalReport['bunkerTypeList'] = $scope.bunkerTypeList;
		var flag = $scope.arrivalValidation();
		// Same chronological date / ROB qty check as save() and update()
		if (flag == true) {
			flag = $scope.robAndDateChronologicalValidation($scope.arrivalReport);
		}
		if (flag == true) {
			$scope.arrivalReport.tugsMand = $scope.tugsMand;
			var flagDateCheck = $scope.dateCheckNew($scope.arrivalReport);
			if (flagDateCheck == true) {
				if (new validationService().checkFormValidity($scope.arrivalReportForm)) {
					if (!moment($scope.arrivalReport.harbourDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Vessel Arrived Outer Harbour(EOSP) ON format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.pilotStationDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Vessel Arrived Pilot Station ON format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.anchoredDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Anchored ON format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.anchoredAwayDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Anchor Aweigh format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.pilotOnBoardDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Pilot On Board ON format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (($scope.arrivalReport.pilotAway == null || $scope.arrivalReport.pilotAway.trim() == '') && !moment($scope.arrivalReport.pilotAway, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Pilot Away/FEW format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.birthedOnDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Berthed ON format should be DD/MM/YYYY hh:mm");
						flag = false;
					} else if (!moment($scope.arrivalReport.expectDepartDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
						logger.logError("Expected Time of Departure format should be DD/MM/YYYY hh:mm");
						flag = false;
					}/*else if(!moment($scope.arrivalReport.wfm, 'DD/MM/YYYY HH:mm', true).isValid()){
                  logger.logError("Window start time format should be DD/MM/YYYY hh:mm");
                  flag = false;
              }*/

					// ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port)

					else if ($scope.arrivalReport.portCode == 'ESVGO') {
						$scope.arrivalReport.firstLineAshore = $('#first_line_ashore').find(':text').val();

						if ($scope.arrivalReport.firstLineAshore == null || $scope.arrivalReport.firstLineAshore == undefined || $scope.arrivalReport.firstLineAshore.trim() == '') {
							logger.logError("First Line Ashore Date is Required.");
							flag = false;
						} else {
							if (!moment($scope.arrivalReport.firstLineAshore, 'DD/MM/YYYY HH:mm', true).isValid()) {
								logger.logError("First Line Ashore format should be DD/MM/YYYY hh:mm");
								flag = false;
							}
						}
					}

					// END

					// ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA)

					else if ($scope.arrivalReport.portCode == 'MAAGA') {
						if ($scope.arrivalReport.arrivalSpeedBoatHrs == null || $scope.arrivalReport.arrivalSpeedBoatHrs == undefined || $scope.arrivalReport.arrivalSpeedBoatHrs.trim() == '') {
							logger.logError("Arrival Speed Boat Hrs should not be empty");
							flag = false;
						}
					}

					// END 
                    
                    // ADDED BY SUNDAR FOR INCCU PORT START [INCCU port Report - Update]
                    
                    else if ($scope.arrivalReport.portCode == 'INCCU') {
                        $scope.arrivalReport.nsdIdleBerthDate = $('#nsd_berth_date').find(':text').val();
                        $scope.arrivalReport.nsdIdleUnberthDate = $('#nsd_unberth_date').find(':text').val();
                        
                        if ($scope.arrivalReport.nsdIdleBerthDate == null || $scope.arrivalReport.nsdIdleBerthDate == undefined || $scope.arrivalReport.nsdIdleBerthDate.trim() == '') {
                            logger.logError("NSD Idle Berth Date is Required.");
                            flag = false;
                        } else {
                            if (!moment($scope.arrivalReport.nsdIdleBerthDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                                logger.logError("NSD Idle Berth format should be DD/MM/YYYY hh:mm");
                                flag = false;
                            }
                        }

                        if ($scope.arrivalReport.nsdIdleUnberthDate == null || $scope.arrivalReport.nsdIdleUnberthDate == undefined || $scope.arrivalReport.nsdIdleUnberthDate.trim() == '') {
                            logger.logError("NSD Idle Unberth Date is Required.");
                            flag = false;
                        } else {
                            if (!moment($scope.arrivalReport.nsdIdleUnberthDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                                logger.logError("NSD Idle Unberth format should be DD/MM/YYYY hh:mm");
                                flag = false;
                            }
                        }
                    }

					// END

					// ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023)

					else if ($scope.arrivalReport.portCode == 'ESTTI') {
						if ($scope.arrivalReport.numberOfRopesUsed == null || $scope.arrivalReport.numberOfRopesUsed == undefined || $scope.arrivalReport.numberOfRopesUsed.trim() == '') {
							logger.logError("Number of Ropes Used Cannot be empty");
							flag = false;
						}
					}
                
                   // END

					// ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034)

					else if ($scope.arrivalReport.portCode == 'MYPKG') {
						if ($scope.arrivalReport.additionalTugUsed == null || $scope.arrivalReport.additionalTugUsed == undefined || $scope.arrivalReport.additionalTugUsed.trim() == '') {
							logger.logError("Additional Tugs Used Cannot be Empty");
							flag = false;
						}
					}

				   // END

					var prevVoyClsDateCheck = true;
					var prevVoyBunkerQtyCheck = true;
					var isHarborAfterOnHire = true;
					var onHireAvailable = false;
					if ($scope.arrivalReport.prevVoyageClosed) {
						var dateString1 = $scope.arrivalReport.harbourDate;
						var dateString2 = $scope.arrivalReport.prevVoyageClosingDate;
						var dateString3 = $scope.onHireDate;
						var date1 = parseDate(dateString1);
						var date2 = parseDate(dateString2);
						
						// Checking if harbour date is after on hire date
						if ($scope.onHireDate != '' && $scope.onHireDate != undefined && $scope.onHireDate != null) {
							onHireAvailable = true;
							var date3 = parseDate(dateString3);
							if (date3 > date1) {
								isHarborAfterOnHire = false;
							}
						}

						if (date1.getTime() != date2.getTime()) {
							prevVoyClsDateCheck = false;
						}

						var bunkerQtyError = arrivalBunkerAboveDeparture();
						if (bunkerQtyError) {
							prevVoyBunkerQtyCheck = false;
						}
					}


					if (flag == true && $scope.saveClick == false && $scope.doubleClickCheck == false) {
						$scope.saveClick = false;
						$scope.doubleClickCheck = true;
						var flagPilotAway = $scope.pilotAwayValidation($scope.arrivalReport);
						if (flagPilotAway == true) {
							var flagPilotOnBoard = $scope.pilotOnBoardValidation($scope.arrivalReport);
							if (flagPilotOnBoard == true) {
								var flagPreviousDepartureDate = $scope.previousDepartureDate($scope.arrivalReport);
								if (flagPreviousDepartureDate == true) {
									if (prevVoyClsDateCheck == true || (onHireAvailable && isHarborAfterOnHire)) {
										if (prevVoyBunkerQtyCheck == true || (onHireAvailable && isHarborAfterOnHire)) {
											$http.post('app/operations/arrivalreport/save', $scope.arrivalReport).success(function(result) {
												if (result.success == false) {
													//logger.logError("Please try again later.");
													//                                     $('#add').attr('disabled',false);
													$scope.saveClick = false;
												} else {
													$scope.doubleClickCheck = false;
													$scope.saveClick = false;
													logger.logSuccess("Vessel Arrival Report for Voyage - " + $scope.arrivalReport.voyageId + " Port - " + $scope.arrivalReport.port + " saved successfully.");
													$state.go('app.operations.vesselreport.arrivalreport');
													ngDialog.close();
												}
											}).error(function(data) {
												console.log("data" + data);
												$scope.saveClick = false;
												$scope.doubleClickCheck = false;
												//                                 $('#add').attr('disabled',false);
											});
										} else {
											if (!isHarborAfterOnHire) {
												logger.logError('Vessel Arrival Date & Time should be greater than or equal to the OnHire Date & Time!!   ' + $scope.onHireDate);
											} else {
												logger.logError(bunkerQtyError);
											}
											$scope.doubleClickCheck = false;
										}

									} else {
										if (!isHarborAfterOnHire) {
											logger.logError('Vessel Arrival Date & Time should be greater than or equal to the OnHire Date & Time!!   ' + $scope.onHireDate);
										} else {
										logger.logError('Vessel Arrived Outer Harbour(EOSP) ON date/time is not correct with previous voyage closing date/time!!');
											$scope.arrivalReport.harbourDate = '';
										}
										$scope.doubleClickCheck = false;
									}
								} else {
									logger.logError('Arrival Date & Time should be greater than Previous Port Departure Date & Time!!');
									$scope.arrivalReport.harbourDate = '';
									$scope.doubleClickCheck = false;
								}
							} else {
								$scope.arrivalReport.pilotOnBoardDate = '';
								$scope.doubleClickCheck = false;
								logger.logError(" Pilot On Board should be greater than Vessel Arrived Outer Harbour(EOSP)");
							}
						} else {
							$scope.arrivalReport.pilotAway = '';
							$scope.doubleClickCheck = false;
							logger.logError("Pilot Away should be greater than Vessel Arrived Outer Harbour");
						}
					} else {
						logger.logError("Please wait!");
					}
				} else {
					//              $('#add').attr('disabled',false);
					toaster.pop('error', "Please fill the required fields",
						logger.getErrorHtmlNew($scope.arrivalReportForm.$validationSummary), 55000, 'trustedHtml');
				}
			}
			/*else{
				logger.logError('Please check Arrival,Berth & Departure Timings!');
  //            logger.logError($scope.dateErrorMsg);
			}*/
		} else {
			//          $('#add').attr('disabled',false);
		}

	};

	/*$scope.dateCheckNew = function(arrivalReport){
		var flag = true;
		if(arrivalReport.company=='C0001'){
			if(arrivalReport.harbourDate!= null  && arrivalReport.birthedOnDate!= null && arrivalReport.expectDepartDate!= null
					&& arrivalReport.harbourDate!= undefined && arrivalReport.birthedOnDate!= undefined && arrivalReport.expectDepartDate!= undefined
					&& arrivalReport.harbourDate!= '' && arrivalReport.birthedOnDate!= '' && arrivalReport.expectDepartDate!= ''){
				var hbDate = moment(arrivalReport.harbourDate, "DD/MM/YYYY HH:mm");
				var berthDate = moment(arrivalReport.birthedOnDate, "DD/MM/YYYY HH:mm");
				var depDate = moment(arrivalReport.expectDepartDate, "DD/MM/YYYY HH:mm");
				if(hbDate.isBefore(berthDate) &&  berthDate.isBefore(depDate) ){
					flag=true;
				}else{
					flag=false;
				}
			} 
		}
		return flag;
	}*/


	$scope.dateCheckNew = function(arrivalReport) {
		var flag = true;
		if (arrivalReport.company == 'C0001') {
			if (arrivalReport.harbourDate != null && arrivalReport.birthedOnDate != null && arrivalReport.expectDepartDate != null && arrivalReport.pilotStationDate != null && arrivalReport.anchoredDate != null && arrivalReport.pilotOnBoardDate != null && arrivalReport.pilotAway != null
				&& arrivalReport.harbourDate != undefined && arrivalReport.birthedOnDate != undefined && arrivalReport.expectDepartDate != undefined && arrivalReport.pilotStationDate != undefined && arrivalReport.anchoredDate != undefined && arrivalReport.pilotOnBoardDate != undefined && arrivalReport.pilotAway != undefined
				&& arrivalReport.harbourDate != '' && arrivalReport.birthedOnDate != '' && arrivalReport.expectDepartDate != '' && arrivalReport.pilotStationDate != '' && arrivalReport.anchoredDate != '' && arrivalReport.pilotOnBoardDate != '' && arrivalReport.pilotAway != '') {
				var hbDate = moment(arrivalReport.harbourDate, "DD/MM/YYYY HH:mm");
				var pilotsatation = moment(arrivalReport.pilotStationDate, "DD/MM/YYYY HH:mm");
				var anchored = moment(arrivalReport.anchoredDate, "DD/MM/YYYY HH:mm");
				var anchoredAweight = moment(arrivalReport.anchoredAwayDate, "DD/MM/YYYY HH:mm")
				var piloton = moment(arrivalReport.pilotOnBoardDate, "DD/MM/YYYY HH:mm");
				var berthDate = moment(arrivalReport.birthedOnDate, "DD/MM/YYYY HH:mm");
				var pilotaway = moment(arrivalReport.pilotAway, "DD/MM/YYYY HH:mm");
				var depDate = moment(arrivalReport.expectDepartDate, "DD/MM/YYYY HH:mm");




				if (!hbDate.isAfter(pilotsatation)) {
					if (!pilotsatation.isAfter(anchored)) {
						if (!anchored.isAfter(anchoredAweight)) {
							if (!anchoredAweight.isAfter(piloton)) {
								if (piloton.isBefore(berthDate)) {
									if (berthDate.isBefore(pilotaway)) {
										if (pilotaway.isBefore(depDate)) {
											flag = true;
										} else {
											flag = false;
											/*$scope.arrivalReport.pilotAway = '';*/
											logger.logError("Pilot Away/FWE should be lesser than Expected Time of Departure");
										}
									} else {
										flag = false;
										/*$scope.arrivalReport.pilotAway = '';*/
										logger.logError("Berthed ON should be lesser than Pilot Away/FWE");
									}
								} else {
									flag = false;
									/*$scope.arrivalReport.birthedOnDate = '';*/
									logger.logError("Pilot On should be lesser than  Berthed ON");
								}
							} else {
								flag = false;
								/*$scope.arrivalReport.pilotOnBoardDate = '';*/
								logger.logError("Anchor Aweigh  should be lesser than or equal to Pilot On Board ON");
							}
						} else {
							flag = false;
							/*$scope.arrivalReport.pilotStationDate = '';*/
							logger.logError("Anchored ON should be lesser than or equal to Anchor Aweigh");
						}
					} else {
						flag = false;
						/*$scope.arrivalReport.anchoredDate = '';*/
						logger.logError("Vessel Arrived Pilot Station ON should be lesser than or equal to Anchored ON");
					}

				} else {
					flag = false;
					/*$scope.arrivalReport.harbourDate = '';*/
					logger.logError("Vessel arrived EOSP should be lesser than or equal to Vessel Arrived Pilot Station ON");
				}
			}
		}
		return flag;
	}

	//    }

	$scope.closeThisDialog = function() {
		ngDialog.close();
	};
	
	
	$scope.refreshDelayLists = function() {
	    $scope.dayList = [];
	    for (var d = 0; d <= 365; d++) { $scope.dayList.push(d); }

	    $scope.hourList = [];
	    for (var i = 0; i <= 23; i++) { $scope.hourList.push(i); } // 0-23

	    $scope.minuteList = [];
	    for (var j = 0; j <= 59; j++) { $scope.minuteList.push(j); } // 0-59
	};
	$scope.refreshDelayLists();

	
	$scope.calculateBerthingDelay = function() {
	    var hDateStr = $scope.arrivalReport.harbourDate;
	    var bDateStr = $scope.arrivalReport.birthedOnDate;

	    if (hDateStr && bDateStr) {
	        var start = moment(hDateStr, 'DD/MM/YYYY HH:mm');
	        var end = moment(bDateStr, 'DD/MM/YYYY HH:mm');

	        if (start.isValid() && end.isValid()) {
	            var diffInMinutes = end.diff(start, 'minutes');

	            $timeout(function() {
	                if (diffInMinutes >= 0) {
	                    var totalHours = Math.floor(diffInMinutes / 60);
	                    
	                    // Use Math.floor to ensure they are Integers
	                    $scope.arrivalReport.berthingDelayDay = Math.floor(totalHours / 24);
	                    $scope.arrivalReport.berthingDelayHour = Math.floor(totalHours % 24);
	                    $scope.arrivalReport.berthingDelayMin = Math.floor(diffInMinutes % 60);
	                } else {
	                    $scope.arrivalReport.berthingDelayDay = 0;
	                    $scope.arrivalReport.berthingDelayHour = 0;
	                    $scope.arrivalReport.berthingDelayMin = 0;
	                }
	            });
	        }
	    }
	};

$scope.$watch('arrivalReport.harbourDate', function(val) { if(val) $scope.calculateBerthingDelay(); });
$scope.$watch('arrivalReport.birthedOnDate', function(val) { if(val) $scope.calculateBerthingDelay(); });
	


});

app.controller('vesselarrivalCtrl', function($scope, $rootScope, sharedProperties,
	logger, $http, $filter, $location, $stateParams, validationService, toaster, $window, ngDialog, $timeout) {

	$scope.showharbourDate = false;
	$scope.showpilotStationDate = false;
	$scope.showanchoredDate = false;
	$scope.showanchoredAwayDate = false;
	$scope.showpilotOnBoardDate = false;
	$scope.showpilotAway = false;
	$scope.showbirthedOnDate = false;
	$scope.showbirthNo = false;
	$scope.showforward = false;
	$scope.showafter = false;
	$scope.showexpectDepartDate = false;
	$scope.showberthingDelayMin = false;
	$scope.showberthingDelayHour = false;
	$scope.showberthingDelayDay = false;

	$scope.showberthingDelayHour = false;
	$scope.showberthingDelayDay = false;

	$scope.showberthingDelayMin = false;


	$scope.showtug1Hour = false;
	$scope.showtug1Min = false;
	$scope.showtug2Hour = false;
	$scope.showtug2Min = false;
	$scope.showtug3Hour = false;
	$scope.showtug3Min = false;
	$scope.showtug4Hour = false;
	$scope.showtug4Min = false;
	$scope.showcomments = false;
	$scope.showfuelquantityRate = false;
	$scope.showgasquantityRate = false;
	$scope.showwaterquantityRate = false;
	$scope.showmiscellaneousquantityRate = false;
	$scope.showfobargingquantityrate = false;
	$scope.showgobargingquantityrate = false;
	$scope.showartilleryquantityRate = false;
	$scope.showindustrialquantityrate = false;
	$scope.showDieselPrice = false;
	$scope.showFirstLineAshore = false;
	$scope.showArrivalSpeedBoatHrs = false;
    $scope.showNsdIdleBerthDate =false;
    $scope.showNsdIdleUnberthDate =false;
    $scope.showNumberOfRopesUsed =false;
	$scope.showAdditionalTugUsed = false;
	$scope.showNeapingPriority =false;

	//check Condition duplicate Starts

	if ($scope.oldarrivalReport.harbourDate != $scope.arrivalReport.harbourDate) {
		$scope.showharbourDate = true;

	}
	if ($scope.oldarrivalReport.pilotStationDate != $scope.arrivalReport.pilotStationDate) {
		$scope.showpilotStationDate = true;

	}
	if ($scope.oldarrivalReport.anchoredDate != $scope.arrivalReport.anchoredDate) {
		$scope.showanchoredDate = true;

	}
	if ($scope.oldarrivalReport.anchoredAwayDate != $scope.arrivalReport.anchoredAwayDate) {
		$scope.showanchoredAwayDate = true;

	}
	if ($scope.oldarrivalReport.anchoredAwayDate != $scope.arrivalReport.anchoredAwayDate) {
		$scope.showanchoredAwayDate = true;

	}
	if ($scope.oldarrivalReport.pilotOnBoardDate != $scope.arrivalReport.pilotOnBoardDate) {
		$scope.showpilotOnBoardDate = true;

	}
	if ($scope.oldarrivalReport.pilotAway != $scope.arrivalReport.pilotAway) {
		$scope.showpilotAway = true;

	}
	if ($scope.oldarrivalReport.birthedOnDate != $scope.arrivalReport.birthedOnDate) {
		$scope.showbirthedOnDate = true;

	}
	if ($scope.oldarrivalReport.birthNo != $scope.arrivalReport.birthNo) {
		$scope.showbirthNo = true;

	}
	if ($scope.oldarrivalReport.forward != $scope.arrivalReport.forward) {
		$scope.showforward = true;

	} if ($scope.oldarrivalReport.after != $scope.arrivalReport.after) {
		$scope.showafter = true;

	} if ($scope.oldarrivalReport.expectDepartDate != $scope.arrivalReport.expectDepartDate) {
		$scope.showexpectDepartDate = true;

	} 
	
	if (parseInt($scope.oldarrivalReport.berthingDelayHour || 0) != parseInt($scope.arrivalReport.berthingDelayHour || 0)) {
	    $scope.showberthingDelayHour = true;
	} 
	if (parseInt($scope.oldarrivalReport.berthingDelayMin || 0) != parseInt($scope.arrivalReport.berthingDelayMin || 0)) {
	    $scope.showberthingDelayMin = true;
	} 
	
	if(($scope.oldarrivalReport.harbourDateFoQty || "") != ($scope.arrivalReport.harbourDateFoQty || "")){ $scope.showharbourDateFoQty = true; }
	if(($scope.oldarrivalReport.harbourDateDoQty || "") != ($scope.arrivalReport.harbourDateDoQty || "")){ $scope.showharbourDateDoQty = true; }

	if(($scope.oldarrivalReport.pilotStationDateFoQty || "") != ($scope.arrivalReport.pilotStationDateFoQty || "")){ $scope.showpilotStationDateFoQty = true; }
	if(($scope.oldarrivalReport.pilotStationDateDoQty || "") != ($scope.arrivalReport.pilotStationDateDoQty || "")){ $scope.showpilotStationDateDoQty = true; }

	if(($scope.oldarrivalReport.anchorDropDate || "") != ($scope.arrivalReport.anchorDropDate || "")){ $scope.showanchorDropDate = true; }
	if(($scope.oldarrivalReport.anchorDropFoQty || "") != ($scope.arrivalReport.anchorDropFoQty || "")){ $scope.showanchorDropFoQty = true; }
	if(($scope.oldarrivalReport.anchorDropDoQty || "") != ($scope.arrivalReport.anchorDropDoQty || "")){ $scope.showanchorDropDoQty = true; }

	if(($scope.oldarrivalReport.anchoredDateFoQty || "") != ($scope.arrivalReport.anchoredDateFoQty || "")){ $scope.showanchoredDateFoQty = true; }
	if(($scope.oldarrivalReport.anchoredDateDoQty || "") != ($scope.arrivalReport.anchoredDateDoQty || "")){ $scope.showanchoredDateDoQty = true; }

	if(($scope.oldarrivalReport.anchoredAwayDateFoQty || "") != ($scope.arrivalReport.anchoredAwayDateFoQty || "")){ $scope.showanchoredAwayDateFoQty = true; }
	if(($scope.oldarrivalReport.anchoredAwayDateDoQty || "") != ($scope.arrivalReport.anchoredAwayDateDoQty || "")){ $scope.showanchoredAwayDateDoQty = true; }

	if(($scope.oldarrivalReport.pilotOnBoardDateFoQty || "") != ($scope.arrivalReport.pilotOnBoardDateFoQty || "")){ $scope.showpilotOnBoardDateFoQty = true; }
	if(($scope.oldarrivalReport.pilotOnBoardDateDoQty || "") != ($scope.arrivalReport.pilotOnBoardDateDoQty || "")){ $scope.showpilotOnBoardDateDoQty = true; }

	if(($scope.oldarrivalReport.birthedOnDateFoQty || "") != ($scope.arrivalReport.birthedOnDateFoQty || "")){ $scope.showbirthedOnDateFoQty = true; }
	if(($scope.oldarrivalReport.birthedOnDateDoQty || "") != ($scope.arrivalReport.birthedOnDateDoQty || "")){ $scope.showbirthedOnDateDoQty = true; }

	if(($scope.oldarrivalReport.pilotAwayFoQty || "") != ($scope.arrivalReport.pilotAwayFoQty || "")){ $scope.showpilotAwayFoQty = true; }
	if(($scope.oldarrivalReport.pilotAwayDoQty || "") != ($scope.arrivalReport.pilotAwayDoQty || "")){ $scope.showpilotAwayDoQty = true; }
	
	if ($scope.oldarrivalReport.tug1Hour != $scope.arrivalReport.tug1Hour) {
		$scope.showtug1Hour = true;

	} if ($scope.oldarrivalReport.tug1Min != $scope.arrivalReport.tug1Min) {
		$scope.showtug1Min = true;

	} if ($scope.oldarrivalReport.tug2Hour != $scope.arrivalReport.tug2Hour) {
		$scope.showtug2Hour = true;

	} if ($scope.oldarrivalReport.tug2Min != $scope.arrivalReport.tug2Min) {
		$scope.showtug2Min = true;

	} if ($scope.oldarrivalReport.tug3Hour != $scope.arrivalReport.tug3Hour) {
		$scope.showtug3Hour = true;

	} if ($scope.oldarrivalReport.tug3Min != $scope.arrivalReport.tug3Min) {
		$scope.showtug3Min = true;

	} if ($scope.oldarrivalReport.tug4Hour != $scope.arrivalReport.tug4Hour) {
		$scope.showtug4Hour = true;

	} if ($scope.oldarrivalReport.tug4Min != $scope.arrivalReport.tug4Min) {
		$scope.showtug4Min = true;

	} if ($scope.oldarrivalReport.comments != $scope.arrivalReport.comments) {
		$scope.showcomments = true;

	} if ($scope.oldarrivalReport.dieselPrice != $scope.arrivalReport.dieselPrice) {
		$scope.showDieselPrice = true;

	}
	if(($scope.oldarrivalReport.reason || "") != ($scope.arrivalReport.reason || "")){ $scope.showreason = true; }


	// ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port)

	if ($scope.oldarrivalReport.firstLineAshore != $scope.arrivalReport.firstLineAshore) {
		$scope.showFirstLineAshore = true;
	}

	// END

	// ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA)

	if ($scope.oldarrivalReport.arrivalSpeedBoatHrs != $scope.arrivalReport.arrivalSpeedBoatHrs) {
		$scope.showArrivalSpeedBoatHrs = true;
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

	// END

	// ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023)

	if($scope.oldarrivalReport.numberOfRopesUsed != $scope.arrivalReport.numberOfRopesUsed){      
	    $scope.showNumberOfRopesUsed =true;
	}
    
    // END

	// ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034)

//	if($scope.oldarrivalReport.additionalTugUsed != $scope.arrivalReport.additionalTugUsed){      
//	    $scope.showAdditionalTugUsed =true;
//	}

	// END
	
	// Additional Mandatory Tug Used 
    
    if($scope.oldarrivalReport.additionalTugUsed != $scope.arrivalReport.additionalTugUsed){      
        $scope.showAdditionalTugUsed = true;
    }
    
    if($scope.oldarrivalReport.tugsMand.mandTugsUsed != $scope.arrivalReport.tugsMand.mandTugsUsed){      
        $scope.showmandTugsUsed = true;
    }
    
    if($scope.oldarrivalReport.tugsMand.isBowThrustOpr != $scope.arrivalReport.tugsMand.isBowThrustOpr){      
        $scope.showisBowThrustOpr = true;
    }
    
    if($scope.oldarrivalReport.tugsMand.bowThrustUsed != $scope.arrivalReport.tugsMand.bowThrustUsed){      
        $scope.showbowThrustUsed = true;
    }
    
    if($scope.oldarrivalReport.tugsMand.mandRemarks != $scope.arrivalReport.tugsMand.mandRemarks){      
        $scope.showmandRemarks = true;
    }
    
    
    // END
    

	for (var i = 0; i < $scope.oldbunkerTypeList.length; i++) {


		if ($scope.oldbunkerTypeList[i].quantityRate != $scope.bunkerTypeList[i].quantityRate) {

			//            if($scope.bunkerTypeList[i].bunkerDescription == 'Fuel Oil'){
			//                $scope.showfuelquantityRate = true;    
			//            }

			if ($scope.bunkerTypeList[i].bunkerDescription == 'Fuel Oil (HS)') {
				$scope.showfuelquantityRate = true;
			}

			if ($scope.bunkerTypeList[i].bunkerDescription == 'Gas Oil') {
				$scope.showgasquantityRate = true;
			}

			if ($scope.bunkerTypeList[i].bunkerDescription == 'Fresh Water') {
				$scope.showwaterquantityRate = true;
			}

			if ($scope.bunkerTypeList[i].bunkerDescription == 'Miscellaneous') {
				$scope.showmiscellaneousquantityRate = true;
			}

			//            if($scope.bunkerTypeList[i].bunkerDescription == 'FO BARGING FEE'){
			//                $scope.showfobargingquantityrate = true;    
			//            } 

			//            if($scope.bunkerTypeList[i].bunkerDescription == 'GO BARGING FEE'){
			//                $scope.showgobargingquantityrate = true;    
			//            }

			if ($scope.bunkerTypeList[i].bunkerDescription == 'Fuel Oil (VLS)') {
				$scope.showfobargingquantityrate = true;
			}

			if ($scope.bunkerTypeList[i].bunkerDescription == 'LS MGO') {
				$scope.showgobargingquantityrate = true;
			}

			if ($scope.bunkerTypeList[i].bunkerDescription == 'Artillery') {
				$scope.showartilleryquantityRate = true;
			}

			if ($scope.bunkerTypeList[i].bunkerDescription == 'Industrial') {
				$scope.showindustrialquantityrate = true;
			}



		}
	}

	$scope.robAndDateChronologicalValidation = function(report) {
		var isValid = true;
		var parseDateTime = function(dateStr) {
			if (!dateStr || dateStr.trim() === '' || dateStr.indexOf('01/01/0001') !== -1) return null;
			// Use moment to strictly parse the exact date and time
			var m = moment(dateStr.trim(), "DD/MM/YYYY HH:mm");
			// Return exact timestamp in milliseconds for flawless comparison
			return m.isValid() ? m.valueOf() : null;
		};
		
		var events = [
			{ name: 'Vessel Arrived Outer Harbour (EOSP)', date: report.harbourDate, fo: report.harbourDateFoQty, do: report.harbourDateDoQty },
			{ name: 'Vessel Arrived Pilot Station', date: report.pilotStationDate, fo: report.pilotStationDateFoQty, do: report.pilotStationDateDoQty },
			{ name: 'Anchor Drop', date: report.anchorDropDate, fo: report.anchorDropFoQty, do: report.anchorDropDoQty },
			{ name: 'Anchored ON', date: report.anchoredDate, fo: report.anchoredDateFoQty, do: report.anchoredDateDoQty },
			{ name: 'Anchor Aweigh', date: report.anchoredAwayDate, fo: report.anchoredAwayDateFoQty, do: report.anchoredAwayDateDoQty },
			{ name: 'Pilot On Board', date: report.pilotOnBoardDate, fo: report.pilotOnBoardDateFoQty, do: report.pilotOnBoardDateDoQty },
			{ name: 'Berthed ON', date: report.birthedOnDate, fo: report.birthedOnDateFoQty, do: report.birthedOnDateDoQty },
			{ name: 'Pilot Away/FWE', date: report.pilotAway, fo: report.pilotAwayFoQty, do: report.pilotAwayDoQty }
		];

		var validEvents = [];
		for(var i = 0; i < events.length; i++) {
			var ev = events[i];
			if(ev.date && ev.date.trim() !== '' && ev.date.indexOf('01/01/0001') === -1) {
				validEvents.push(ev);
			}
		}

		for(var i = 1; i < validEvents.length; i++) {
			var prev = validEvents[i-1];
			var curr = validEvents[i];

			var prevTime = parseDateTime(prev.date);
			var currTime = parseDateTime(curr.date);
			if(currTime !== null && prevTime !== null && currTime < prevTime) {
				logger.logError(curr.name + " Date/Time (" + curr.date + ") cannot be earlier than " + prev.name + " Date/Time (" + prev.date + ").");
				isValid = false; break;
			}

			var prevFo = parseFloat(prev.fo);
			var currFo = parseFloat(curr.fo);
			if(!isNaN(prevFo) && !isNaN(currFo) && currFo > prevFo) {
				logger.logError(curr.name + " VLSFO Qty (" + currFo + ") cannot be greater than " + prev.name + " VLSFO Qty (" + prevFo + ").");
				isValid = false; break;
			}

			var prevDo = parseFloat(prev.do);
			var currDo = parseFloat(curr.do);
			if(!isNaN(prevDo) && !isNaN(currDo) && currDo > prevDo) {
				logger.logError(curr.name + " LSMGO Qty (" + currDo + ") cannot be greater than " + prev.name + " LSMGO Qty (" + prevDo + ").");
				isValid = false; break;
			}
		}
		return isValid;
	};
	
	//check Condition duplicate Ends

	$scope.confirm = function() {
//		if ($scope.showharbourDate == true || $scope.showpilotStationDate == true || $scope.showanchoredDate == true || $scope.showanchoredAwayDate == true || $scope.showpilotOnBoardDate == true || $scope.showpilotAway == true || $scope.showbirthedOnDate == true || $scope.showbirthNo == true || $scope.showforward == true || $scope.showafter == true || $scope.showexpectDepartDate == true || $scope.showberthingDelayHour == true || $scope.showberthingDelayMin == true || $scope.showtug1Hour == true || $scope.showtug1Min == true || $scope.showtug2Hour == true || $scope.showtug2Min == true || $scope.showtug3Hour == true || $scope.showtug3Min == true || $scope.showtug4Hour == true || $scope.showtug4Min == true || $scope.showcomments == true || $scope.showfuelquantityRate == true || $scope.showgasquantityRate == true || $scope.showwaterquantityRate == true || $scope.showmiscellaneousquantityRate == true || $scope.showfobargingquantityrate == true || $scope.showgobargingquantityrate == true || $scope.showartilleryquantityRate == true || $scope.showindustrialquantityrate == true || $scope.showDieselPrice == true || $scope.showFirstLineAshore == true || $scope.showArrivalSpeedBoatHrs == true || $scope.showNsdIdleBerthDate == true || $scope.showNsdIdleUnberthDate == true || $scope.showNumberOfRopesUsed == true || $scope.showAdditionalTugUsed == true || $scope.showNeapingPriority == true) {
		
		var isRobValid = $scope.robAndDateChronologicalValidation($scope.arrivalReport);
		if (!isRobValid) {
			$scope.saveClick = false;
			return; // Stop submission if validation fails
		}
		
		if ($scope.showharbourDate == true || $scope.showpilotStationDate == true || $scope.showanchoredDate == true || $scope.showanchoredAwayDate == true || $scope.showpilotOnBoardDate == true || $scope.showpilotAway == true || $scope.showbirthedOnDate == true || $scope.showbirthNo == true || $scope.showforward == true || $scope.showafter == true || $scope.showexpectDepartDate == true || $scope.showberthingDelayHour == true || $scope.showberthingDelayMin == true || $scope.showtug1Hour == true || $scope.showtug1Min == true || $scope.showtug2Hour == true || $scope.showtug2Min == true || $scope.showtug3Hour == true || $scope.showtug3Min == true || $scope.showtug4Hour == true || $scope.showtug4Min == true || $scope.showcomments == true || $scope.showfuelquantityRate == true || $scope.showgasquantityRate == true || $scope.showwaterquantityRate == true || $scope.showmiscellaneousquantityRate == true || $scope.showfobargingquantityrate == true || $scope.showgobargingquantityrate == true || $scope.showartilleryquantityRate == true || $scope.showindustrialquantityrate == true || $scope.showDieselPrice == true || $scope.showFirstLineAshore == true || $scope.showArrivalSpeedBoatHrs == true || $scope.showNsdIdleBerthDate == true || $scope.showNsdIdleUnberthDate == true || $scope.showNumberOfRopesUsed == true || $scope.showAdditionalTugUsed == true || $scope.showNeapingPriority == true || 
				$scope.showreason == true || 
				$scope.showharbourDateFoQty == true || $scope.showharbourDateDoQty == true || $scope.showpilotStationDateFoQty == true || $scope.showpilotStationDateDoQty == true || $scope.showanchorDropDate == true || $scope.showanchorDropFoQty == true || $scope.showanchorDropDoQty == true || $scope.showanchoredDateFoQty == true || $scope.showanchoredDateDoQty == true || $scope.showanchoredAwayDateFoQty == true || $scope.showanchoredAwayDateDoQty == true || $scope.showpilotOnBoardDateFoQty == true || $scope.showpilotOnBoardDateDoQty == true || $scope.showbirthedOnDateFoQty == true || $scope.showbirthedOnDateDoQty == true || $scope.showpilotAwayFoQty == true || $scope.showpilotAwayDoQty == true || $scope.showmandTugsUsed == true || $scope.showisBowThrustOpr == true || $scope.showbowThrustUsed == true || $scope.showmandRemarks == true) {
		$scope.arrivalReport.tugsMand = $scope.tugsMand;
			$http.post('app/operations/arrivalreport/savecr', $scope.arrivalReport).success(function(result) {
				if (result.success == false) {
					logger.logError(result.message);
					$scope.saveClick = false;
				} else {
					$scope.saveClick = false;
					logger.logSuccess("Vessel Arrival Report for Voyage - " + $scope.arrivalReport.voyageId + " Port - " + $scope.arrivalReport.port + " saved successfully.");
					$scope.arrivalReport.crreqid = result.crreqid;
					$http.post('app/operations/arrivalreport/sendMail', $scope.arrivalReport).success(function(result) {

					});
					$scope.cancel();
				}
				ngDialog.close();
			}).error(function(data) {
				console.log("data" + data);
				$scope.saveClick = false;

			});
		} else {
			logger.logError('Please Make Any One Of The Field Correction To Raise The CR Request!!');
			$scope.saveClick = false;
		}
	}

	$scope.closePopup = function() {
		ngDialog.close();
		$scope.saveClick = false;
	}
	
	
	$scope.refreshDelayLists = function() {
	    $scope.dayList = [];
	    for (var d = 0; d <= 365; d++) { $scope.dayList.push(d); }

	    $scope.hourList = [];
	    for (var i = 0; i <= 23; i++) { $scope.hourList.push(i); } // 0-23

	    $scope.minuteList = [];
	    for (var j = 0; j <= 59; j++) { $scope.minuteList.push(j); } // 0-59
	};
	$scope.refreshDelayLists();

	
$scope.calculateBerthingDelay = function() {
    var hDateStr = $scope.arrivalReport.harbourDate;
    var bDateStr = $scope.arrivalReport.birthedOnDate;

    if (hDateStr && bDateStr) {
        var start = moment(hDateStr, 'DD/MM/YYYY HH:mm');
        var end = moment(bDateStr, 'DD/MM/YYYY HH:mm');

        if (start.isValid() && end.isValid()) {
            var diffInMinutes = end.diff(start, 'minutes');

            $timeout(function() {
                if (diffInMinutes >= 0) {
                    var totalHours = Math.floor(diffInMinutes / 60);
                    
                    $scope.arrivalReport.berthingDelayDay = Math.floor(totalHours / 24);
                    $scope.arrivalReport.berthingDelayHour = totalHours % 24;
                    $scope.arrivalReport.berthingDelayMin = diffInMinutes % 60;
                } else {
                    $scope.arrivalReport.berthingDelayDay = 0;
                    $scope.arrivalReport.berthingDelayHour = 0;
                    $scope.arrivalReport.berthingDelayMin = 0;
                }
                console.log("Calculated: ", $scope.arrivalReport.berthingDelayDay, "d ", $scope.arrivalReport.berthingDelayHour, "h");
            });
        }
    }
};

$scope.$watch('arrivalReport.harbourDate', function(val) { if(val) $scope.calculateBerthingDelay(); });
$scope.$watch('arrivalReport.birthedOnDate', function(val) { if(val) $scope.calculateBerthingDelay(); });
	

	
	
	
});
