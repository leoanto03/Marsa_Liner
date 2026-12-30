app.controller('scheduleSimulatorCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $timeout, $state, validationService, toaster) {

	$scope.itemsByPage = 150;
	/*$scope.objSectorCodes = [];*/
	$scope.tempList = [];
	$scope.vesselPerf = {
		proformaName: '',
		fuelPrice: '',
		vesselCode: '',
		voyageCodepp: '',
		service: '',
		voyageCode: '',
		objSectorCodes: [],
		pilottime: '',
		vesselsminsp: '',
		vesselsmaxsp: '',
		scheduleSimulatorBeanDetail: [],
		scheduleSimulatorBeanDetail1: [],
		qdate: '',
		remarks: '',
		voyagerseq: '1',
		bunkerrate: '',
		vesselsmin: '',
		vesselsmax: '',
		showPilotIn: false, // Set to the initial visibility status
		showWindow : false, 
		showPilotOut: false 
	}
	$scope.showtable = false;
	$scope.vesselList = [];
	$scope.serviceList = [];
	$scope.searchList = [];
	$scope.profamaList = [];
	$scope.getvesselconsumption = [];
	$scope.Timezone = [];
	$scope.isEdit = false;
	$scope.rowCollection1=[];
	$scope.rowCollection2=[];

	$scope.voyagerseqlist = [];

	$scope.voyagerseqlist.push('1');
	$scope.voyagerseqlist.push('2');
	/*$scope.voyagerseqlist.push('3');*/

	$scope.getCurrentDate = function() {
		var today = new Date();
		var dd = today.getDate();
		var mm = today.getMonth() + 1;

		var yyyy = today.getFullYear();
		if (dd < 10) {
			dd = '0' + dd
		}
		if (mm < 10) {
			mm = '0' + mm
		}
		var today = dd + '/' + mm + '/' + yyyy;
		$scope.vesselPerf.qdate = today;
	}
	$scope.getCurrentDate();


	$scope.dropDownList = function() {
		$http.post('app/operations/arrivalreport/vesselList').success(function(arrivalReportResultBean) {
			//$scope.vesselList = arrivalReportResultBean.vesselList;
			$scope.optrList = arrivalReportResultBean.vslOptrList;
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.dropDownList();

	$scope.$watch('vesselPerf.service', function(newValue, oldValue) {
		/*$scope.vesselPerf.vesselCode = ''
		$scope.serviceList = [];*/
		if (newValue != '') {
			$http.get('app/operations/ScheduleSimulator/sectorVessel?sectorCode=' + newValue).success(function(data) {
				$scope.vesselList = data;
			});
		}
		else
		{
			$scope.vesselList = [];
			$scope.vesselPerf.vesselCode='';
		}
	});

	$scope.cancel = function() {
		$state.go('app.operations.report.scheduleSimulatorlist');
	};

	$scope.closeDialog = function() {
		ngDialog.close();
	};

	$scope.chargesOprInfo = function(ScheduleSimulatorForm) {
		ngDialog.close();
		ngDialog.open({
			template: 'vessel_consumption',
			scope: $scope
		});
		$http.post('app/operations/ScheduleSimulator/search', $scope.vesselPerf).success(function(ScheduleSimulatorResultBean) {
			$scope.getvesselconsumption = ScheduleSimulatorResultBean.getvesselconsumption;
		}).error(function(ScheduleSimulatorResultBean) {
			logger.logError("Error Please Try Again");

		});

	}

	$scope.Timezone1 = function(ScheduleSimulatorForm) {
		ngDialog.close();
		ngDialog.open({
			template: 'time_zone',
			scope: $scope
		});
		$http.post('app/operations/ScheduleSimulator/timezone', $scope.vesselPerf).success(function(ScheduleSimulatorResultBean) {
			$scope.Timezone = ScheduleSimulatorResultBean.timezone;
		}).error(function(ScheduleSimulatorResultBean) {
			logger.logError("Error Please Try Again");

		});
	}

	$scope.$watch('vesselPerf.qdate', function(newValue, oldValue) {
		/*$scope.vesselPerf.vesselCode = ''
		$scope.serviceList = [];*/
		if (newValue != '') {
			$scope.vesselPerf.newValue = newValue;
			$http.post('app/operations/ScheduleSimulator/timezonecal', $scope.vesselPerf).success(function(ScheduleSimulatorResultBean) {
				$scope.Timezone = ScheduleSimulatorResultBean.timezone;
			});
		}
	});

	$scope.$watch('vesselPerf.vesselCode', function(newValue, oldValue) {
		$scope.vesselPerf.voyageCode = ''
		if (newValue != '') {
			$scope.onChangeVesselNew($scope.vesselPerf.vesselCode);
		}
	});

	//Get Bunkerrate dropDown
	$scope.onChangeVesselNew = function(vesselCode) {
		$http.get('app/operations/ScheduleSimulator/getbunkerrate?vesselCode=' + vesselCode).success(function(data) {
			$scope.vesselPerf.fuelPrice = data.bunkerrate;
			$scope.vesselPerf.vesselsminsp = data.vesselsmin;
			$scope.vesselPerf.vesselsmaxsp = data.vesselsmax;
			console.log($scope.vesselPerf.fuelPrice);
		});
	};
	//$scope.suq= false;
	
	$scope.$watch('vesselPerf.voyagerseq', function(newValue, oldValue) {
		if (newValue != '') {
			if (newValue === '2'){
				$scope.suq= true;
			}
			if (newValue === '1'){
				$scope.suq= false;
			}
		}
	});

	/*	//$scope.dropDownList();
		
		  $scope.$watch('vesselPerf.vesselCode', function(newValue, oldValue) {
			$scope.vesselPerf.voyageCode = ''
			$scope.voyageList = [];
			if(newValue != ''){
				$scope.onChangeVesselNew($scope.vesselPerf.vesselCode);
			}
		});
	    
		//Get Voyage dropDown
		$scope.onChangeVesselNew = function(vesselCode) {
			$http.get('app/commonUtility/voyageList?vesselCode='+vesselCode).success(function(data) {
				$scope.voyageList = data;
				console.log( $scope.voyageList);
				$('#voyageNo').on('selectivity-selected',function(obj){
					$scope.voyageCosting.voyageNo = obj.item.id;
				});
			});
		};*/



	$(document).ready(function() {
		$("#toggleTable1").click(function() {
			$("#table1").toggleClass("collapse");
		});

		$("#toggleTable2").click(function() {
			$("#table2").toggleClass("collapse");
		});
		
		$("#toggleTable3").click(function() {
			$("#table3").toggleClass("collapse");
		});
		$("#toggleTable4").click(function() {
			$("#table4").toggleClass("collapse");
		});
		$("#toggleTable5").click(function() {
			$("#table5").toggleClass("collapse");
		});
	});
	
	/*$scope.togglePilotColumns = function () {
    $scope.showPilotColumns = !$scope.showPilotColumns;
};*/
$scope.toggleTable4 = function() {
    $scope.showTable4 = !$scope.showTable4;
};

$scope.toggleTable5 = function() {
    $scope.showTable5 = !$scope.showTable5;
};

	$http.get('app/commonUtility/getSector').success(function(datas) {
		$scope.serviceList = [];
		$scope.serviceList = datas.commonUtilityBean;

		$timeout(function() {
			$("#txtGroupCode").multiselect({
				maxHeight: 400,
				includeSelectAllOption: true,
				selectAllText: 'Select All',
				enableFiltering: true,
				enableCaseInsensitiveFiltering: true,
				filterPlaceholder: 'Search',
				onChange: function(element, checked) {
					debugger;
					var sectorCodes = "";
					if ($scope.vesselPerf.objSectorCodes.length > 0) {
						angular.forEach($scope.vesselPerf.objSectorCodes, function(item, key) {
							debugger;
							if ($scope.vesselPerf.objSectorCodes.length > 0) {
								debugger;
								if ($scope.vesselPerf.objSectorCodes[key] != undefined) {

									var companyCode = item.id;

									if (sectorCodes == "") {
										sectorCodes = "'" + item.id + "'";
									} else {
										sectorCodes += ",'" + item.id + "'";
									}
									$scope.vesselPerf.service = sectorCodes;
								}
							}
						});
					} else {
						$scope.vesselPerf.service = '';
					}
					console.log($scope.vesselPerf.service);
				}
			});
			$("#txtGroupCode").multiselect('refresh');
			$("#txtGroupCode").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
		}, 2, false);

	}).error(function(datas) {
	});
	
	
	$scope.$watch('vesselPerf.service', function(newValue, oldValue) {
		if (newValue != '') {
			var trimmedService = newValue.trim().replace(/^'|'$/g, '');
			$scope.onChangeserviceNew(trimmedService);
		}
	});

	//Get Bunkerrate dropDown
	$scope.onChangeserviceNew = function(service) {
		$http.get('app/operations/ScheduleSimulator/getautoincrement?service=' + service).success(function(data) {
			$scope.vesselPerf.proformaName = data.proformaName;
			console.log($scope.vesselPerf.proformaName);
		});
	};

	$scope.search = function(ScheduleSimulatorForm) {
		if ($scope.vesselPerf.proformaName != undefined && $scope.vesselPerf.proformaName != '') {
			if ($scope.vesselPerf.fuelPrice != undefined && $scope.vesselPerf.fuelPrice != '') {
				//if (new validationService().checkFormValidity($scope.ScheduleSimulatorForm)) {
				//$scope.CompiledChartfunction();
				$http.post('app/operations/ScheduleSimulator/search', $scope.vesselPerf).success(function(ScheduleSimulatorResultBean) {
					console.log("&&&&&&&&&&&&&")
					console.log(ScheduleSimulatorResultBean)
					$scope.searchList = ScheduleSimulatorResultBean.searchList;
					if (ScheduleSimulatorResultBean.searchList[0].simulatorPreVoy != "-") {
						$scope.vesselPerf.voyageCode = ScheduleSimulatorResultBean.searchList[0].voyageCode;
					}
					for (var i = 0; i < ScheduleSimulatorResultBean.searchList.length; i++) {
						if (ScheduleSimulatorResultBean.searchList[i].simulatorPreVoy == "-") {
							$scope.vesselPerf.voyageCodepp = ScheduleSimulatorResultBean.searchList[i].voyageCode;
						}
					}
					for (var i = 0; i < ScheduleSimulatorResultBean.profamaList.length; i++) {
						if (ScheduleSimulatorResultBean.profamaList[i].simulatorPreVoy == "+") {
							$scope.vesselPerf.voyageCodefu = ScheduleSimulatorResultBean.profamaList[i].voyageCode;
						}
					}
					$scope.vesselPerf.vesselsminsp = ScheduleSimulatorResultBean.searchList[0].vesselsminsp;
					$scope.vesselPerf.vesselsmaxsp = ScheduleSimulatorResultBean.searchList[0].vesselsmaxsp;
					$scope.rowCollection = ScheduleSimulatorResultBean.profamaList;
					$scope.getvesselconsumption = ScheduleSimulatorResultBean.getvesselconsumption;
					$scope.vesselPerf.totalideltime = ScheduleSimulatorResultBean.totalideltime.toFixed(2);
					$scope.vesselPerf.totalmoves = ScheduleSimulatorResultBean.totalmoves.toFixed(2);
					$scope.vesselPerf.totalPortStay = ScheduleSimulatorResultBean.totalPortStay.toFixed(2);
					$scope.vesselPerf.totalberth = ScheduleSimulatorResultBean.totalberth.toFixed(2);
					$scope.vesselPerf.totalbuffertime = ScheduleSimulatorResultBean.totalbuffertime.toFixed(2);
					$scope.vesselPerf.totaldistance = ScheduleSimulatorResultBean.totaldistance.toFixed(2);
					$scope.vesselPerf.totalProformaport = ScheduleSimulatorResultBean.averageProformaport.toFixed(2);
					$scope.vesselPerf.totalPlannedport = ScheduleSimulatorResultBean.averagePlannedport.toFixed(2);
					$scope.vesselPerf.totalProformafuel = ScheduleSimulatorResultBean.totalProformafuel.toFixed(2);
					$scope.vesselPerf.totalPlannedfuel = ScheduleSimulatorResultBean.totalPlannedfuel.toFixed(2);
					$scope.vesselPerf.totalEstimatedadditional = ScheduleSimulatorResultBean.totalEstimatedadditional.toFixed(2);

					$scope.vesselPerf.totalideltime1 = ScheduleSimulatorResultBean.totalideltime1.toFixed(2);
					$scope.vesselPerf.totalmoves1 = ScheduleSimulatorResultBean.totalmoves1.toFixed(2);
					$scope.vesselPerf.totalPortStay1 = ScheduleSimulatorResultBean.totalPortStay1.toFixed(2);
					$scope.vesselPerf.totalberth1 = ScheduleSimulatorResultBean.totalberth1.toFixed(2);
					$scope.vesselPerf.totalbuffertime1 = ScheduleSimulatorResultBean.totalbuffertime1.toFixed(2);
					$scope.vesselPerf.totaldistance1 = ScheduleSimulatorResultBean.totaldistance1.toFixed(2);

					$scope.vesselPerf.totalProformaport1 = ScheduleSimulatorResultBean.averageProformaport1.toFixed(2);
					$scope.vesselPerf.totalPlannedport1 = ScheduleSimulatorResultBean.averagePlannedport1.toFixed(2);

					/*$scope.vesselPerf.totalProformaport1 = ScheduleSimulatorResultBean.totalProformaport1.toFixed(2);
					$scope.vesselPerf.totalPlannedport1 = ScheduleSimulatorResultBean.totalPlannedport1;*/
					$scope.vesselPerf.totalProformafuel1 = ScheduleSimulatorResultBean.totalProformafuel1.toFixed(2);
					$scope.vesselPerf.totalPlannedfuel1 = ScheduleSimulatorResultBean.totalPlannedfuel1.toFixed(2);
					$scope.vesselPerf.totalEstimatedadditional1 = ScheduleSimulatorResultBean.totalEstimatedadditional1.toFixed(2);


					$scope.vesselPerf.totalideltime2 = ScheduleSimulatorResultBean.totalideltime2.toFixed(2);
					$scope.vesselPerf.totalmoves2 = ScheduleSimulatorResultBean.totalmoves2.toFixed(2);
					$scope.vesselPerf.totalPortStay2 = ScheduleSimulatorResultBean.totalPortStay2.toFixed(2);
					$scope.vesselPerf.totalberth2 = ScheduleSimulatorResultBean.totalberth2.toFixed(2);
					$scope.vesselPerf.totalbuffertime2 = ScheduleSimulatorResultBean.totalbuffertime2.toFixed(2);
					$scope.vesselPerf.totaldistance2 = ScheduleSimulatorResultBean.totaldistance2.toFixed(2);

					$scope.vesselPerf.totalProformaport2 = ScheduleSimulatorResultBean.averageProformaport2.toFixed(2);
					$scope.vesselPerf.totalPlannedport2 = ScheduleSimulatorResultBean.averagePlannedport2.toFixed(2);

					/*$scope.vesselPerf.totalProformaport1 = ScheduleSimulatorResultBean.totalProformaport1.toFixed(2);
					$scope.vesselPerf.totalPlannedport1 = ScheduleSimulatorResultBean.totalPlannedport1;*/
					$scope.vesselPerf.totalProformafuel2 = ScheduleSimulatorResultBean.totalProformafuel2.toFixed(2);
					$scope.vesselPerf.totalPlannedfuel2 = ScheduleSimulatorResultBean.totalPlannedfuel2.toFixed(2);
					$scope.vesselPerf.totalEstimatedadditional2 = ScheduleSimulatorResultBean.totalEstimatedadditional2.toFixed(2);
					$scope.tempList = angular.copy($scope.rowCollection);

					angular.forEach($scope.rowCollection, function(row, index) {
						var min = row.vesselsminsp;
						if (row.plannedport == '0') {
							$scope.rowCollection[index].plannedport = min;
						}
						var currentTerminal = row.terminal;
						if (row.pilot_in_hrs == '0' && row.window_hrs == '0' && row.pilot_out_hrs == '0') {
							for (var i = 0; i < $scope.rowCollection.length; i++) {
								if ($scope.rowCollection[i].simulatorPreVoy == '-') {
									if (currentTerminal === $scope.rowCollection[i].terminal) {
										var pilot_in_hrs = $scope.rowCollection[i].pilot_in_hrs;
										var pilot_out_hrs = $scope.rowCollection[i].pilot_out_hrs;
										var window_hrs = $scope.rowCollection[i].window_hrs;
										var portstay = $scope.rowCollection[i].portstay;
										var moves = $scope.rowCollection[i].moves;
										var berthProductivity = $scope.rowCollection[i].berthProductivity;

										$scope.rowCollection[index].delayvsproformaETB = pilot_in_hrs;
										$scope.rowCollection[index].delayvsproformaETD = pilot_out_hrs;
										$scope.rowCollection[index].pilot_in_hrs = pilot_in_hrs;
										$scope.rowCollection[index].pilot_out_hrs = pilot_out_hrs;
										$scope.rowCollection[index].window_hrs = window_hrs;
										$scope.rowCollection[index].portstay = portstay;
										$scope.rowCollection[index].moves = moves;
										$scope.rowCollection[index].berthProductivity = berthProductivity;

										var currentEta = $scope.rowCollection[index].eta.toString();

										//pliotin time cal
										// Convert the hours to hour and minute
										var totalmin = pilot_in_hrs * 60;
										var hourpl = Math.floor(totalmin / 60);
										var minutepl = totalmin % 60;

										var etaDate = convertStringToDate2(currentEta);
										// Calculate the next date    
										var nextDay = etaDate;
										nextDay.setHours(nextDay.getHours() + hourpl);
										nextDay.setMinutes(nextDay.getMinutes() + minutepl);

										var formattedNextDate = formatDate2(nextDay);

										$scope.rowCollection[index].etb = formattedNextDate;

										var currectetb = formattedNextDate;

										// Split the date and time parts
										var parts = currectetb.split(' ');
										var dateParts = parts[0].split('/');

										// Create a new Date object with the parts in "YYYY-MM-DD" format
										var date = new Date(dateParts[2], dateParts[1] - 1, dateParts[0]);

										// Assuming the time part is in the "hh:mm" format
										var timeParts = parts[1].split(':');
										date.setHours(timeParts[0]);
										date.setMinutes(timeParts[1]);

										// Get the day of the week (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
										var dayOfWeek = date.getDay();

										// Create an array of days of the week
										var daysOfWeek = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];

										// Get the day name using the dayOfWeek value
										var dayName = daysOfWeek[dayOfWeek];

										//$scope.rowCollection[index].ETBWeeks = dayName;
										if ($scope.rowCollection[index]) {
											$scope.rowCollection[index].ETBWeeks = dayName;
										}

										var etbDate = convertStringToDate2(currectetb);

										// Convert the hours to hour and minute
										var totalmin = window_hrs * 60;
										var hour = Math.floor(totalmin / 60);
										var minute = totalmin % 60;

										var nextetd = etbDate;
										nextetd.setHours(nextetd.getHours() + hour);
										nextetd.setMinutes(nextetd.getMinutes() + minute);

										var formattedNextDate2 = formatDate2(nextetd);

										$scope.rowCollection[index].etd = formattedNextDate2;

										var currentetd = formattedNextDate2;

										var etdDate = convertStringToDate2(currentetd);

										var nextpilot = etdDate;
										nextpilot.setHours(nextpilot.getHours() + pilot_out_hrs);

										var formattedNextDate3 = formatDate2(nextpilot);

										$scope.rowCollection[index].pilottimeout = formattedNextDate3;


										break;
									}
								}
								if ($scope.rowCollection[i].simulatorPreVoy == '+') {
									if (currentTerminal === $scope.rowCollection[i].terminal) {
										var pilot_in_hrs = $scope.rowCollection[i].pilot_in_hrs;
										var pilot_out_hrs = $scope.rowCollection[i].pilot_out_hrs;
										var window_hrs = $scope.rowCollection[i].window_hrs;
										var portstay = $scope.rowCollection[i].portstay;
										var moves = $scope.rowCollection[i].moves;
										var berthProductivity = $scope.rowCollection[i].berthProductivity;

										$scope.rowCollection[index].delayvsproformaETB = pilot_in_hrs;
										$scope.rowCollection[index].delayvsproformaETD = pilot_out_hrs;
										$scope.rowCollection[index].pilot_in_hrs = pilot_in_hrs;
										$scope.rowCollection[index].pilot_out_hrs = pilot_out_hrs;
										$scope.rowCollection[index].window_hrs = window_hrs;
										$scope.rowCollection[index].portstay = portstay;
										$scope.rowCollection[index].moves = moves;
										$scope.rowCollection[index].berthProductivity = berthProductivity;


										break;
									}
								}
							}

						}

						function convertStringToDate2(dateTimeString) {

							var dateTimeParts = dateTimeString.split(' '); // Split date and time parts
							var dateParts = dateTimeParts[0].split('/'); // Split date into day, month, year
							var timeParts = dateTimeParts[1].split(':'); // Split time into hours, minutes

							var day = parseInt(dateParts[0], 10);
							var month = parseInt(dateParts[1], 10) - 1; // JavaScript months are zero-based
							var year = parseInt(dateParts[2], 10);
							var hours = parseInt(timeParts[0], 10);
							var minutes = parseInt(timeParts[1], 10);

							return new Date(year, month, day, hours, minutes);

						}
						function formatDate2(date) {
							var dd = String(date.getDate()).padStart(2, '0');
							var mm = String(date.getMonth() + 1).padStart(2, '0');
							var yyyy = date.getFullYear();
							var hh = String(date.getHours()).padStart(2, '0');
							var mi = String(date.getMinutes()).padStart(2, '0');

							var formattedHour = hh;
							if (formattedHour === '00') {
								formattedHour = '24';
							}
							return dd + '/' + mm + '/' + yyyy + ' ' + hh + ':' + mi;
						}
					})

					angular.forEach($scope.rowCollection, function(row, index) {

						var currentEtb = $scope.rowCollection[index].etb.toString();
						// Split the date and time parts
						var parts = currentEtb.split(' ');
						var dateParts = parts[0].split('/');

						// Create a new Date object with the parts in "YYYY-MM-DD" format
						var date = new Date(dateParts[2], dateParts[1] - 1, dateParts[0]);

						// Assuming the time part is in the "hh:mm" format
						var timeParts = parts[1].split(':');
						date.setHours(timeParts[0]);
						date.setMinutes(timeParts[1]);

						// Get the day of the week (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
						var dayOfWeek = date.getDay();

						// Create an array of days of the week
						var daysOfWeek = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];

						// Get the day name using the dayOfWeek value
						var dayName = daysOfWeek[dayOfWeek];

						$scope.rowCollection[index].ETBWeeks = dayName;

						$scope.isFirstTime = true;
						if (row.simulatorPreVoy == '+') {
							var pilotinhrs = parseFloat($scope.rowCollection[index].pilot_in_hrs);
							var windowhrs = parseFloat($scope.rowCollection[index].window_hrs);
							var pilotouthrs = parseInt($scope.rowCollection[index].pilot_out_hrs);


							var pilotoutt = $scope.rowCollection[index - 1].pilottimeout;
							var curpilotout = convertStringToDate1(pilotoutt);

							var distance = $scope.rowCollection[index - 1].distancetonextport;
							var speed = $scope.rowCollection[index - 1].plannedport;

							var streaminghrs = distance / speed;

							// Convert the hours to hour and minute
							var totalmin = streaminghrs * 60;
							var hour = Math.floor(totalmin / 60);
							var minute = totalmin % 60;

							var nextpilotout = curpilotout;
							nextpilotout.setHours(nextpilotout.getHours() + hour);
							nextpilotout.setMinutes(nextpilotout.getMinutes() + minute);

							var formattedNextDate4 = formatDate1(nextpilotout);

							let a;

							if ($scope.rowCollection[index].simulatorPreVoy == "+") {
								if (formattedNextDate4 >= $scope.rowCollection[index].dstStartDate && formattedNextDate4 <= $scope.rowCollection[index].dstEndDate) {
									a = $scope.rowCollection[index].dst;
									var hourOffset = parseInt(a);
								} else {
									a = $scope.rowCollection[index].std;
									var hourOffset = parseInt(a);
								}
							}
							// Parse the formatted date string into a JavaScript Date object
							let dateObject = new Date(
								parseInt(formattedNextDate4.substring(6, 10)),  // Year
								parseInt(formattedNextDate4.substring(3, 5)) - 1,  // Month (subtract 1 as months are zero-based)
								parseInt(formattedNextDate4.substring(0, 2)),  // Day
								parseInt(formattedNextDate4.substring(11, 13)),  // Hours
								parseInt(formattedNextDate4.substring(14, 16))  // Minutes
							);

							if ($scope.rowCollection[index].dst === "+03:00" && $scope.rowCollection[index].std === "+02:00") {
								// First set of calculations
								dateObject.setHours(dateObject.getHours() - 3); // Subtract 3 hours for the DST and an additional 1 hour
								dateObject.setHours(dateObject.getHours() + hourOffset);
							} else if ($scope.rowCollection[index].dst === "+03:00" && $scope.rowCollection[index].std === "+03:00") {
								// Second set of calculations
								if ($scope.isFirstTime) {
									// First time calculations
									dateObject.setHours(dateObject.getHours() - 4); // Subtract 4 hours for the first calculation
									dateObject.setHours(dateObject.getHours() + hourOffset);
									$scope.isFirstTime = false; // Set isFirstTime to false after the first calculation
								} else {
									// Second time calculations
									dateObject.setHours(dateObject.getHours() - 2); // Subtract 3 hours for the second calculation
									dateObject.setHours(dateObject.getHours() + hourOffset);
								}
							} else {
								// Default calculations
								dateObject.setHours(dateObject.getHours() - 4);
								dateObject.setHours(dateObject.getHours() + hourOffset);
							}


							var formattedNextDate4 = formatDate1(dateObject);

							$scope.rowCollection[index].eta = formattedNextDate4;


							var nexteta = formattedNextDate4;

							var etanext = convertStringToDate1(nexteta)

							//ETB take cal
							// Convert the hours to hour and minute
							var totalmin = pilotinhrs * 60;
							var hourpl = Math.floor(totalmin / 60);
							var minutepl = totalmin % 60;

							// Calculate the next date    
							var nextDay = etanext;
							nextDay.setHours(nextDay.getHours() + hourpl);
							nextDay.setMinutes(nextDay.getMinutes() + minutepl);

							var formattedNextDate5 = formatDate1(nextDay);


							$scope.rowCollection[index].etb = formattedNextDate5;

							//etd time
							var currectetb = formattedNextDate5

							// Split the date and time parts
							var parts = currectetb.split(' ');
							var dateParts = parts[0].split('/');

							// Create a new Date object with the parts in "YYYY-MM-DD" format
							var date = new Date(dateParts[2], dateParts[1] - 1, dateParts[0]);

							// Assuming the time part is in the "hh:mm" format
							var timeParts = parts[1].split(':');
							date.setHours(timeParts[0]);
							date.setMinutes(timeParts[1]);

							// Get the day of the week (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
							var dayOfWeek = date.getDay();

							// Create an array of days of the week
							var daysOfWeek = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];

							// Get the day name using the dayOfWeek value
							var dayName = daysOfWeek[dayOfWeek];

							//$scope.rowCollection[index + 1].ETBWeeks = dayName;
							if ($scope.rowCollection[index + 1]) {
								$scope.rowCollection[index + 1].ETBWeeks = dayName;
							}

							var etbDate = convertStringToDate1(currectetb);

							// Convert the hours to hour and minute
							var totalmin = windowhrs * 60;
							var hour = Math.floor(totalmin / 60);
							var minute = totalmin % 60;

							var nextetd = etbDate;
							nextetd.setHours(nextetd.getHours() + hour);
							nextetd.setMinutes(nextetd.getMinutes() + minute);

							var formattedNextDate2 = formatDate1(nextetd);

							$scope.rowCollection[index].etd = formattedNextDate2;

							var etdDate = convertStringToDate1(formattedNextDate2);

							var nextpilot = etdDate;
							nextpilot.setHours(nextpilot.getHours() + pilotouthrs);

							var formattedNextDate3 = formatDate1(nextpilot);

							$scope.rowCollection[index].pilottimeout = formattedNextDate3;

							function convertStringToDate1(dateTimeString) {

								var dateTimeParts = dateTimeString.split(' '); // Split date and time parts
								var dateParts = dateTimeParts[0].split('/'); // Split date into day, month, year
								var timeParts = dateTimeParts[1].split(':'); // Split time into hours, minutes

								var day = parseInt(dateParts[0], 10);
								var month = parseInt(dateParts[1], 10) - 1; // JavaScript months are zero-based
								var year = parseInt(dateParts[2], 10);
								var hours = parseInt(timeParts[0], 10);
								var minutes = parseInt(timeParts[1], 10);

								return new Date(year, month, day, hours, minutes);

							}
							function formatDate1(date) {
								var dd = String(date.getDate()).padStart(2, '0');
								var mm = String(date.getMonth() + 1).padStart(2, '0');
								var yyyy = date.getFullYear();
								var hh = String(date.getHours()).padStart(2, '0');
								var mi = String(date.getMinutes()).padStart(2, '0');

								var formattedHour = hh;
								if (formattedHour === '00') {
									formattedHour = '24';
								}
								return dd + '/' + mm + '/' + yyyy + ' ' + hh + ':' + mi;
							}
						}

					})
					$scope.showtable = true;

				}).error(function(ScheduleSimulatorResultBean) {
					logger.logError("Error Please Try Again");

				});
			} else {
				logger.logError("Please Enter the Fuel Price!");
			}
		} else {
			logger.logError("Please Enter the Proforma Version!");
		}
	}
	
	

	$scope.resetdl = function() {
		$http.post('app/operations/ScheduleSimulator/search', $scope.vesselPerf).success(function(ScheduleSimulatorResultBean) {

			$scope.searchList = ScheduleSimulatorResultBean.searchList;
			if (ScheduleSimulatorResultBean.searchList[0].simulatorPreVoy != "-") {
				$scope.vesselPerf.voyageCode = ScheduleSimulatorResultBean.searchList[0].voyageCode;
			}
			for (var i = 0; i < ScheduleSimulatorResultBean.searchList.length; i++) {
				if (ScheduleSimulatorResultBean.searchList[i].simulatorPreVoy == "-") {
					$scope.vesselPerf.voyageCodepp = ScheduleSimulatorResultBean.searchList[i].voyageCode;
				}
			}
			for (var i = 0; i < ScheduleSimulatorResultBean.profamaList.length; i++) {
				if (ScheduleSimulatorResultBean.profamaList[i].simulatorPreVoy == "+") {
					$scope.vesselPerf.voyageCodefu = ScheduleSimulatorResultBean.profamaList[i].voyageCode;
				}
			}
			$scope.vesselPerf.vesselsminsp = ScheduleSimulatorResultBean.searchList[0].vesselsminsp;
			$scope.vesselPerf.vesselsmaxsp = ScheduleSimulatorResultBean.searchList[0].vesselsmaxsp;
			$scope.rowCollection = ScheduleSimulatorResultBean.profamaList;
			$scope.getvesselconsumption = ScheduleSimulatorResultBean.getvesselconsumption;
			$scope.vesselPerf.totalideltime = ScheduleSimulatorResultBean.totalideltime.toFixed(2);
			$scope.vesselPerf.totalmoves = ScheduleSimulatorResultBean.totalmoves.toFixed(2);
			$scope.vesselPerf.totalPortStay = ScheduleSimulatorResultBean.totalPortStay.toFixed(2);
			$scope.vesselPerf.totalberth = ScheduleSimulatorResultBean.totalberth.toFixed(2);
			$scope.vesselPerf.totalbuffertime = ScheduleSimulatorResultBean.totalbuffertime.toFixed(2);
			$scope.vesselPerf.totaldistance = ScheduleSimulatorResultBean.totaldistance.toFixed(2);
			$scope.vesselPerf.totalProformaport = ScheduleSimulatorResultBean.averageProformaport.toFixed(2);
			$scope.vesselPerf.totalPlannedport = ScheduleSimulatorResultBean.averagePlannedport.toFixed(2);
			$scope.vesselPerf.totalProformafuel = ScheduleSimulatorResultBean.totalProformafuel.toFixed(2);
			$scope.vesselPerf.totalPlannedfuel = ScheduleSimulatorResultBean.totalPlannedfuel.toFixed(2);
			$scope.vesselPerf.totalEstimatedadditional = ScheduleSimulatorResultBean.totalEstimatedadditional.toFixed(2);

			$scope.vesselPerf.totalideltime1 = ScheduleSimulatorResultBean.totalideltime1.toFixed(2);
			$scope.vesselPerf.totalmoves1 = ScheduleSimulatorResultBean.totalmoves1.toFixed(2);
			$scope.vesselPerf.totalPortStay1 = ScheduleSimulatorResultBean.totalPortStay1.toFixed(2);
			$scope.vesselPerf.totalberth1 = ScheduleSimulatorResultBean.totalberth1.toFixed(2);
			$scope.vesselPerf.totalbuffertime1 = ScheduleSimulatorResultBean.totalbuffertime1.toFixed(2);
			$scope.vesselPerf.totaldistance1 = ScheduleSimulatorResultBean.totaldistance1.toFixed(2);

			$scope.vesselPerf.totalProformaport1 = ScheduleSimulatorResultBean.averageProformaport1.toFixed(2);
			$scope.vesselPerf.totalPlannedport1 = ScheduleSimulatorResultBean.averagePlannedport1.toFixed(2);

			/*$scope.vesselPerf.totalProformaport1 = ScheduleSimulatorResultBean.totalProformaport1.toFixed(2);
			$scope.vesselPerf.totalPlannedport1 = ScheduleSimulatorResultBean.totalPlannedport1;*/
			$scope.vesselPerf.totalProformafuel1 = ScheduleSimulatorResultBean.totalProformafuel1.toFixed(2);
			$scope.vesselPerf.totalPlannedfuel1 = ScheduleSimulatorResultBean.totalPlannedfuel1.toFixed(2);
			$scope.vesselPerf.totalEstimatedadditional1 = ScheduleSimulatorResultBean.totalEstimatedadditional1.toFixed(2);


			$scope.vesselPerf.totalideltime2 = ScheduleSimulatorResultBean.totalideltime2.toFixed(2);
			$scope.vesselPerf.totalmoves2 = ScheduleSimulatorResultBean.totalmoves2.toFixed(2);
			$scope.vesselPerf.totalPortStay2 = ScheduleSimulatorResultBean.totalPortStay2.toFixed(2);
			$scope.vesselPerf.totalberth2 = ScheduleSimulatorResultBean.totalberth2.toFixed(2);
			$scope.vesselPerf.totalbuffertime2 = ScheduleSimulatorResultBean.totalbuffertime2.toFixed(2);
			$scope.vesselPerf.totaldistance2 = ScheduleSimulatorResultBean.totaldistance2.toFixed(2);

			if (typeof ScheduleSimulatorResultBean.averageProformaport2 === 'number' && !isNaN(ScheduleSimulatorResultBean.averageProformaport2)) {
				$scope.vesselPerf.totalProformaport2 = ScheduleSimulatorResultBean.averageProformaport2.toFixed(2);
			}
			if (typeof ScheduleSimulatorResultBean.averagePlannedport2 === 'number' && !isNaN(ScheduleSimulatorResultBean.averagePlannedport2)) {
				$scope.vesselPerf.totalPlannedport2 = ScheduleSimulatorResultBean.averagePlannedport2.toFixed(2);
			}

			/*$scope.vesselPerf.totalProformaport1 = ScheduleSimulatorResultBean.totalProformaport1.toFixed(2);
			$scope.vesselPerf.totalPlannedport1 = ScheduleSimulatorResultBean.totalPlannedport1;*/
			$scope.vesselPerf.totalProformafuel2 = ScheduleSimulatorResultBean.totalProformafuel2.toFixed(2);
			$scope.vesselPerf.totalPlannedfuel2 = ScheduleSimulatorResultBean.totalPlannedfuel2.toFixed(2);
			$scope.vesselPerf.totalEstimatedadditional2 = ScheduleSimulatorResultBean.totalEstimatedadditional2.toFixed(2);
			$scope.tempList = angular.copy($scope.rowCollection);

			angular.forEach($scope.rowCollection, function(row, index) {
				var min = row.vesselsminsp;
				if (row.plannedport == '0') {
					$scope.rowCollection[index].plannedport = min;
				}
				var currentTerminal = row.terminal;
				if (row.pilot_in_hrs == '0' && row.window_hrs == '0' && row.pilot_out_hrs == '0') {
					for (var i = 0; i < $scope.rowCollection.length; i++) {
						if ($scope.rowCollection[i].simulatorPreVoy == '-') {
							if (currentTerminal === $scope.rowCollection[i].terminal) {
								var pilot_in_hrs = $scope.rowCollection[i].pilot_in_hrs;
								var pilot_out_hrs = $scope.rowCollection[i].pilot_out_hrs;
								var window_hrs = $scope.rowCollection[i].window_hrs;
								var portstay = $scope.rowCollection[i].portstay;
								var moves = $scope.rowCollection[i].moves;
								var berthProductivity = $scope.rowCollection[i].berthProductivity;

								$scope.rowCollection[index].delayvsproformaETB = pilot_in_hrs;
								$scope.rowCollection[index].delayvsproformaETD = pilot_out_hrs;
								$scope.rowCollection[index].pilot_in_hrs = pilot_in_hrs;
								$scope.rowCollection[index].pilot_out_hrs = pilot_out_hrs;
								$scope.rowCollection[index].window_hrs = window_hrs;
								$scope.rowCollection[index].portstay = portstay;
								$scope.rowCollection[index].moves = moves;
								$scope.rowCollection[index].berthProductivity = berthProductivity;

								var currentEta = $scope.rowCollection[index].eta.toString();

								//pliotin time cal
								// Convert the hours to hour and minute
								var totalmin = pilot_in_hrs * 60;
								var hourpl = Math.floor(totalmin / 60);
								var minutepl = totalmin % 60;

								var etaDate = convertStringToDate2(currentEta);
								// Calculate the next date    
								var nextDay = etaDate;
								nextDay.setHours(nextDay.getHours() + hourpl);
								nextDay.setMinutes(nextDay.getMinutes() + minutepl);

								var formattedNextDate = formatDate2(nextDay);

								$scope.rowCollection[index].etb = formattedNextDate;

								var currectetb = formattedNextDate;

								// Split the date and time parts
								var parts = currectetb.split(' ');
								var dateParts = parts[0].split('/');

								// Create a new Date object with the parts in "YYYY-MM-DD" format
								var date = new Date(dateParts[2], dateParts[1] - 1, dateParts[0]);

								// Assuming the time part is in the "hh:mm" format
								var timeParts = parts[1].split(':');
								date.setHours(timeParts[0]);
								date.setMinutes(timeParts[1]);

								// Get the day of the week (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
								var dayOfWeek = date.getDay();

								// Create an array of days of the week
								var daysOfWeek = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];

								// Get the day name using the dayOfWeek value
								var dayName = daysOfWeek[dayOfWeek];

								//$scope.rowCollection[index].ETBWeeks = dayName;
								if ($scope.rowCollection[index]) {
									$scope.rowCollection[index].ETBWeeks = dayName;
								}

								var etbDate = convertStringToDate2(currectetb);

								// Convert the hours to hour and minute
								var totalmin = window_hrs * 60;
								var hour = Math.floor(totalmin / 60);
								var minute = totalmin % 60;

								var nextetd = etbDate;
								nextetd.setHours(nextetd.getHours() + hour);
								nextetd.setMinutes(nextetd.getMinutes() + minute);

								var formattedNextDate2 = formatDate2(nextetd);

								$scope.rowCollection[index].etd = formattedNextDate2;

								var currentetd = formattedNextDate2;

								var etdDate = convertStringToDate2(currentetd);

								var nextpilot = etdDate;
								nextpilot.setHours(nextpilot.getHours() + pilot_out_hrs);

								var formattedNextDate3 = formatDate2(nextpilot);

								$scope.rowCollection[index].pilottimeout = formattedNextDate3;


								break;
							}
						}
						if ($scope.rowCollection[i].simulatorPreVoy == '+') {
							if (currentTerminal === $scope.rowCollection[i].terminal) {
								var pilot_in_hrs = $scope.rowCollection[i].pilot_in_hrs;
								var pilot_out_hrs = $scope.rowCollection[i].pilot_out_hrs;
								var window_hrs = $scope.rowCollection[i].window_hrs;
								var portstay = $scope.rowCollection[i].portstay;
								var moves = $scope.rowCollection[i].moves;
								var berthProductivity = $scope.rowCollection[i].berthProductivity;

								$scope.rowCollection[index].delayvsproformaETB = pilot_in_hrs;
								$scope.rowCollection[index].delayvsproformaETD = pilot_out_hrs;
								$scope.rowCollection[index].pilot_in_hrs = pilot_in_hrs;
								$scope.rowCollection[index].pilot_out_hrs = pilot_out_hrs;
								$scope.rowCollection[index].window_hrs = window_hrs;
								$scope.rowCollection[index].portstay = portstay;
								$scope.rowCollection[index].moves = moves;
								$scope.rowCollection[index].berthProductivity = berthProductivity;


								break;
							}
						}
					}

				}

				function convertStringToDate2(dateTimeString) {

					var dateTimeParts = dateTimeString.split(' '); // Split date and time parts
					var dateParts = dateTimeParts[0].split('/'); // Split date into day, month, year
					var timeParts = dateTimeParts[1].split(':'); // Split time into hours, minutes

					var day = parseInt(dateParts[0], 10);
					var month = parseInt(dateParts[1], 10) - 1; // JavaScript months are zero-based
					var year = parseInt(dateParts[2], 10);
					var hours = parseInt(timeParts[0], 10);
					var minutes = parseInt(timeParts[1], 10);

					return new Date(year, month, day, hours, minutes);

				}
				function formatDate2(date) {
					var dd = String(date.getDate()).padStart(2, '0');
					var mm = String(date.getMonth() + 1).padStart(2, '0');
					var yyyy = date.getFullYear();
					var hh = String(date.getHours()).padStart(2, '0');
					var mi = String(date.getMinutes()).padStart(2, '0');

					var formattedHour = hh;
					if (formattedHour === '00') {
						formattedHour = '24';
					}
					return dd + '/' + mm + '/' + yyyy + ' ' + hh + ':' + mi;
				}
			})

			angular.forEach($scope.rowCollection, function(row, index) {

				var currentEtb = $scope.rowCollection[index].etb.toString();
				// Split the date and time parts
				var parts = currentEtb.split(' ');
				var dateParts = parts[0].split('/');

				// Create a new Date object with the parts in "YYYY-MM-DD" format
				var date = new Date(dateParts[2], dateParts[1] - 1, dateParts[0]);

				// Assuming the time part is in the "hh:mm" format
				var timeParts = parts[1].split(':');
				date.setHours(timeParts[0]);
				date.setMinutes(timeParts[1]);

				// Get the day of the week (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
				var dayOfWeek = date.getDay();

				// Create an array of days of the week
				var daysOfWeek = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];

				// Get the day name using the dayOfWeek value
				var dayName = daysOfWeek[dayOfWeek];

				$scope.rowCollection[index].ETBWeeks = dayName;

				if (row.simulatorPreVoy == '+') {
					var pilotinhrs = parseFloat($scope.rowCollection[index].pilot_in_hrs);
					var windowhrs = parseFloat($scope.rowCollection[index].window_hrs);
					var pilotouthrs = parseInt($scope.rowCollection[index].pilot_out_hrs);


					var pilotoutt = $scope.rowCollection[index - 1].pilottimeout;
					var curpilotout = convertStringToDate1(pilotoutt);

					var distance = $scope.rowCollection[index - 1].distancetonextport;
					var speed = $scope.rowCollection[index - 1].plannedport;

					var streaminghrs = distance / speed;

					// Convert the hours to hour and minute
					var totalmin = streaminghrs * 60;
					var hour = Math.floor(totalmin / 60);
					var minute = totalmin % 60;

					var nextpilotout = curpilotout;
					nextpilotout.setHours(nextpilotout.getHours() + hour);
					nextpilotout.setMinutes(nextpilotout.getMinutes() + minute);

					var formattedNextDate4 = formatDate1(nextpilotout);

					let a;

					if ($scope.rowCollection[index].simulatorPreVoy == "+") {
						if (formattedNextDate4 >= $scope.rowCollection[index].dstStartDate && formattedNextDate4 <= $scope.rowCollection[index].dstEndDate) {
							a = $scope.rowCollection[index].dst;
							var hourOffset = parseInt(a);
						} else {
							a = $scope.rowCollection[index].std;
							var hourOffset = parseInt(a);
						}
					}
					// Parse the formatted date string into a JavaScript Date object
					let dateObject = new Date(
						parseInt(formattedNextDate4.substring(6, 10)),  // Year
						parseInt(formattedNextDate4.substring(3, 5)) - 1,  // Month (subtract 1 as months are zero-based)
						parseInt(formattedNextDate4.substring(0, 2)),  // Day
						parseInt(formattedNextDate4.substring(11, 13)),  // Hours
						parseInt(formattedNextDate4.substring(14, 16))  // Minutes
					);

					if ($scope.rowCollection[index].dst === "+03:00" && $scope.rowCollection[index].std === "+02:00") {
						// First set of calculations
						dateObject.setHours(dateObject.getHours() - 3); // Subtract 3 hours for the DST and an additional 1 hour
						dateObject.setHours(dateObject.getHours() + hourOffset);
					} else if ($scope.rowCollection[index].dst === "+03:00" && $scope.rowCollection[index].std === "+03:00") {
						// Second set of calculations
						if ($scope.isFirstTime) {
							// First time calculations
							dateObject.setHours(dateObject.getHours() - 4); // Subtract 4 hours for the first calculation
							dateObject.setHours(dateObject.getHours() + hourOffset);
							$scope.isFirstTime = false; // Set isFirstTime to false after the first calculation
						} else {
							// Second time calculations
							dateObject.setHours(dateObject.getHours() - 2); // Subtract 3 hours for the second calculation
							dateObject.setHours(dateObject.getHours() + hourOffset);
						}
					} else {
						// Default calculations
						dateObject.setHours(dateObject.getHours() - 4);
						dateObject.setHours(dateObject.getHours() + hourOffset);
					}


					var formattedNextDate4 = formatDate1(dateObject);

					$scope.rowCollection[index].eta = formattedNextDate4;


					var nexteta = formattedNextDate4;

					var etanext = convertStringToDate1(nexteta)

					//ETB take cal
					// Convert the hours to hour and minute
					var totalmin = pilotinhrs * 60;
					var hourpl = Math.floor(totalmin / 60);
					var minutepl = totalmin % 60;

					// Calculate the next date    
					var nextDay = etanext;
					nextDay.setHours(nextDay.getHours() + hourpl);
					nextDay.setMinutes(nextDay.getMinutes() + minutepl);

					var formattedNextDate5 = formatDate1(nextDay);


					$scope.rowCollection[index].etb = formattedNextDate5;

					//etd time
					var currectetb = formattedNextDate5

					// Split the date and time parts
					var parts = currectetb.split(' ');
					var dateParts = parts[0].split('/');

					// Create a new Date object with the parts in "YYYY-MM-DD" format
					var date = new Date(dateParts[2], dateParts[1] - 1, dateParts[0]);

					// Assuming the time part is in the "hh:mm" format
					var timeParts = parts[1].split(':');
					date.setHours(timeParts[0]);
					date.setMinutes(timeParts[1]);

					// Get the day of the week (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
					var dayOfWeek = date.getDay();

					// Create an array of days of the week
					var daysOfWeek = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];

					// Get the day name using the dayOfWeek value
					var dayName = daysOfWeek[dayOfWeek];

					//$scope.rowCollection[index + 1].ETBWeeks = dayName;
					if ($scope.rowCollection[index + 1]) {
						$scope.rowCollection[index + 1].ETBWeeks = dayName;
					}

					var etbDate = convertStringToDate1(currectetb);

					// Convert the hours to hour and minute
					var totalmin = windowhrs * 60;
					var hour = Math.floor(totalmin / 60);
					var minute = totalmin % 60;

					var nextetd = etbDate;
					nextetd.setHours(nextetd.getHours() + hour);
					nextetd.setMinutes(nextetd.getMinutes() + minute);

					var formattedNextDate2 = formatDate1(nextetd);

					$scope.rowCollection[index].etd = formattedNextDate2;

					var etdDate = convertStringToDate1(formattedNextDate2);

					var nextpilot = etdDate;
					nextpilot.setHours(nextpilot.getHours() + pilotouthrs);

					var formattedNextDate3 = formatDate1(nextpilot);

					$scope.rowCollection[index].pilottimeout = formattedNextDate3;

					function convertStringToDate1(dateTimeString) {

						var dateTimeParts = dateTimeString.split(' '); // Split date and time parts
						var dateParts = dateTimeParts[0].split('/'); // Split date into day, month, year
						var timeParts = dateTimeParts[1].split(':'); // Split time into hours, minutes

						var day = parseInt(dateParts[0], 10);
						var month = parseInt(dateParts[1], 10) - 1; // JavaScript months are zero-based
						var year = parseInt(dateParts[2], 10);
						var hours = parseInt(timeParts[0], 10);
						var minutes = parseInt(timeParts[1], 10);

						return new Date(year, month, day, hours, minutes);

					}
					function formatDate1(date) {
						var dd = String(date.getDate()).padStart(2, '0');
						var mm = String(date.getMonth() + 1).padStart(2, '0');
						var yyyy = date.getFullYear();
						var hh = String(date.getHours()).padStart(2, '0');
						var mi = String(date.getMinutes()).padStart(2, '0');

						var formattedHour = hh;
						if (formattedHour === '00') {
							formattedHour = '24';
						}
						return dd + '/' + mm + '/' + yyyy + ' ' + hh + ':' + mi;
					}
				}

			})
			$scope.showtable = true;
		});

	};
	/*$scope.search();*/

	$scope.save = function(ScheduleSimulatorForm, displayedCollection, displayedCollection1) {
		if ($scope.vesselPerf.proformaName != undefined && $scope.vesselPerf.proformaName != '') {
			if ($scope.vesselPerf.fuelPrice != undefined && $scope.vesselPerf.fuelPrice != '') {
				if ($scope.vesselPerf.remarks != undefined && $scope.vesselPerf.remarks != '') {
					//$scope.dgMloList = $scope.dgMloData.dgMloDetail;
					$scope.vesselPerf.scheduleSimulatorBeanDetail = displayedCollection;
					$scope.vesselPerf.scheduleSimulatorBeanDetail1 = displayedCollection1;
					//var SaveData = $scope.vesselPerf;
					console.log("Save Detail");


					//var myURL = 'app/operations/ScheduleSimulator/add';
					$http.post('app/operations/ScheduleSimulator/add', $scope.vesselPerf).success(function(data) {
						debugger;
						if (data.success == false) {
							logger.logError("Unable to Save, Data Already Exists!");
						} else {
							logger.logSuccess(" Added Successfully");
							$scope.cancel();
						}
					}).error(function(data) {
						logger.logError("Unable to Save");
					});
				} else {
					logger.logError("Please Enter the Comments & Remarks!");
				}
			} else {
				logger.logError("Please Enter the Fuel Price!");
			}
		} else {
			logger.logError("Please Enter the Proforma Version!");
		}

	};

	$scope.exportExcel = function() {

		$http.post("app/operations/ScheduleSimulator/exportExcel", $scope.vesselPerf).success(function(response) {



			$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/ScheduleSimulator.xlsx" download="ScheduleSimulator.xlsx"></a>');
			$("#tbExcelExport").bind('click', function() {
			});
			$('#tbExcelExport').simulateClick('click');

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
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

	}

	$scope.SendtoMail = function(vesselPerf) {
		/*if (vesselPerf.vesselCode === "") {
			logger.logError("Select Vessel!");
		} else if (vesselPerf.service === "") {
			logger.logError("Select service!");
		}else{*/
		$http.post('app/operations/ScheduleSimulator/sendtoMail', $scope.vesselPerf).success(function(response) {
			if (response.check) {
				logger.logSuccess('Mail sent Successfully..!');
			} else {
				logger.logError('Mail not sent');
			}
		}).error(function(result) {
			logger.logError("Error.Mail not sent");
		})
		/*}*/
	}

	$scope.reset = function() {
		location.reload(),
			$scope.vesselPerf = {
				proformaName: '',
				fuelPrice: '',
				vesselCode: '',
				service: '',
				voyageCode: '',
				objSectorCodes: [],
				pilottime: ''
			};
	}


});

app.controller('scheduleSimulatorDetailCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $timeout, validationService, toaster) {

	$scope.dateChanged = function(index) {
		$scope.$watchCollection('rowCollection', function(newRows, oldRows) {
			console.log('Row collection changed');
			console.log('New rows:', newRows);
			console.log('Old rows:', oldRows);

			$scope.check = 0;
			$scope.check1 = 0;
			$scope.isFirstTime = true;
			// You can also iterate through newRows and oldRows to check for changes in specific properties
			for (var i = index; i < newRows.length; i++) {

				if (newRows[i].eta !== $scope.tempList[i].eta) {
					updateNextDate(i);

				}
			}
			//$scope.totalchange($scope.rowCollection);
			var totalPlannedport1 = 0;
			var totalPlannedport2 = 0;
			var totalidletime1 = 0;
			var totalidletime2 = 0;
			var validCount = 0;
			var validCount0 = 0;
			for (var i = 0; i < newRows.length; i++) {
				if (newRows[i].simulatorPreVoy === "-") {
					totalPlannedport1 += parseFloat(newRows[i].plannedport);
					validCount0++;
					totalidletime1 += parseFloat(newRows[i].idletime);
				} else if (newRows[i].simulatorPreVoy === "+") {
					totalPlannedport2 += parseFloat(newRows[i].plannedport);
					validCount++;
					totalidletime2 += parseFloat(newRows[i].idletime);	
				}
			}

				var averagePlannedport1 = (totalPlannedport1 / validCount0).toFixed(2);
				$scope.vesselPerf.totalPlannedport1 = averagePlannedport1
				$scope.vesselPerf.totalideltime1 = totalidletime1.toFixed(2);

				var averagePlannedport2 = (totalPlannedport2 / validCount).toFixed(2);
				$scope.vesselPerf.totalPlannedport2 = averagePlannedport2
				$scope.vesselPerf.totalideltime2 = totalidletime2.toFixed(2);
			
			for(var i=0; i< newRows.length; i++){
			
				var plannedfuel = 0;
				//var totalproformafue1=0;
				for (var j = 0; j < $scope.getvesselconsumption.length; j++) {
					var speed = parseFloat($scope.getvesselconsumption[j].speed);
					var mainengcons = parseFloat($scope.getvesselconsumption[j].main_eng_cons);
					var distance = parseInt(newRows[i].distancetonextport);
					var plannedspeed = parseFloat(newRows[i].plannedport);
					newRows[i].plannedfuel = 0;
					console.log(speed + "-" + plannedspeed)
					if (speed >= plannedspeed) {
						var streaming_hrs = distance / plannedspeed;
						var plannedfuel = (mainengcons * streaming_hrs) / 24;
						newRows[i].plannedfuel = plannedfuel.toFixed(2);
						//var tot1 = parseFloat(newRows[index].plannedport);
						$scope.totalpromofa(newRows);
						break;
					}
				}

				if (plannedfuel == 0) {
					for (var j = $scope.getvesselconsumption.length - 1; j < $scope.getvesselconsumption.length; j--) {
						var speed = parseFloat($scope.getvesselconsumption[j].speed);
						var mainengcons = parseFloat($scope.getvesselconsumption[j].main_eng_cons);
						var plannedspeed = parseFloat(newRows[i].plannedport);
						newRows[i].plannedfuel = 0;
						console.log(speed + "-" + plannedspeed)
						if (speed <= plannedspeed) {
							var streaming_hrs = distance / plannedspeed;
							var plannedfuel = (mainengcons * streaming_hrs) / 24;
							newRows[i].plannedfuel = plannedfuel.toFixed(2);
							//    var tot1 = parseFloat(newRows[index].plannedport);
							$scope.totalpromofa(newRows);
							break;
						}
					}
				}
			}
			
		});
	}
	$scope.check = 0;
	$scope.check1 = 0;

	function updateNextDate(index) {
		var pilotinhrs = parseFloat($scope.rowCollection[index].pilot_in_hrs);
		var windowhrs = parseFloat($scope.rowCollection[index].window_hrs);
		var pilotouthrs = parseInt($scope.rowCollection[index].pilot_out_hrs);
		var streaminghrs = parseFloat($scope.rowCollection[index].streaming_hrs);
		var distance = parseInt($scope.rowCollection[index].distancetonextport);
		var vesselminspeed = parseInt($scope.rowCollection[index].vesselsminsp);

		//Vessel min Index=0
		$scope.rowCollection[0].vesselsminsp

		// Get the current 'eta' value from the rowCollection at the specified index
		var currentEta = $scope.rowCollection[index].eta.toString();
		
		var pilottime = $scope.rowCollection[index-1].pilottimeout.toString();
		var pilotDate = convertStringToDate(pilottime);
		
		// Parse the current 'eta' into a Date object

		var etaDate = convertStringToDate(currentEta);
		var etbDate1 = convertStringToDate(currentEta);

		//pliotin time cal
		// Convert the hours to hour and minute
		var totalmin = pilotinhrs * 60;
		var hourpl = Math.floor(totalmin / 60);
		var minutepl = totalmin % 60;

		// Calculate the next date    
		var nextDay = etaDate;
		nextDay.setHours(nextDay.getHours() + hourpl);
		nextDay.setMinutes(nextDay.getMinutes() + minutepl);

		var etbnextDay = etbDate1;
		etbnextDay.setHours(etbnextDay.getHours() + hourpl);
		etbnextDay.setMinutes(etbnextDay.getMinutes() + minutepl);


		var formattedNextDate = formatDate(nextDay);

		var formattedNextDate1 = formatDate(etbnextDay);

		//pilotin time take 
		$scope.rowCollection[index].pilottime = formattedNextDate;

		//etb time
		$scope.rowCollection[index].etb = formattedNextDate1;

		//etd time
		var currectetb = $scope.rowCollection[index].etb = formattedNextDate1;
		
		// Split the date and time parts
		var parts = currectetb.split(' ');
		var dateParts = parts[0].split('/');

		// Create a new Date object with the parts in "YYYY-MM-DD" format
		var date = new Date(dateParts[2], dateParts[1] - 1, dateParts[0]);

		// Assuming the time part is in the "hh:mm" format
		var timeParts = parts[1].split(':');
		date.setHours(timeParts[0]);
		date.setMinutes(timeParts[1]);

		// Get the day of the week (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
		var dayOfWeek = date.getDay();

		// Create an array of days of the week
		var daysOfWeek = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];

		// Get the day name using the dayOfWeek value
		var dayName = daysOfWeek[dayOfWeek];

		//$scope.rowCollection[index].ETBWeeks = dayName;
		if ($scope.rowCollection[index]) {
			$scope.rowCollection[index].ETBWeeks = dayName;
		}

		var etbDate = convertStringToDate(currectetb);

		// Convert the hours to hour and minute
		var totalmin = windowhrs * 60;
		var hour = Math.floor(totalmin / 60);
		var minute = totalmin % 60;

		var nextetd = etbDate;
		nextetd.setHours(nextetd.getHours() + hour);
		nextetd.setMinutes(nextetd.getMinutes() + minute);

		var formattedNextDate2 = formatDate(nextetd);

		$scope.rowCollection[index].etd = formattedNextDate2;

		//pilot out time
		var currentetd = $scope.rowCollection[index].etd = formattedNextDate2;

		var etdDate = convertStringToDate(currentetd);

		var nextpilot = etdDate;
		nextpilot.setHours(nextpilot.getHours() + pilotouthrs);

		var formattedNextDate3 = formatDate(nextpilot);

		var pilotoutt = $scope.rowCollection[index].pilottimeout = formattedNextDate3;

		var curpilotout = convertStringToDate(pilotoutt);

		//nexteta
		// Convert the hours to hour and minute
		var totalmin = streaminghrs * 60;
		var hour = Math.floor(totalmin / 60);
		var minute = totalmin % 60;

		var nextpilotout = curpilotout;
		nextpilotout.setHours(nextpilotout.getHours() + hour);
		nextpilotout.setMinutes(nextpilotout.getMinutes() + minute);

		var formattedNextDate4 = formatDate(nextpilotout);

		var len = $scope.rowCollection.length;

		if (index != (len - 1)) {
			let a; 
			if ($scope.rowCollection[index+1].simulatorPreVoy == "-") {
			if (formattedNextDate4 >= $scope.rowCollection[index+1].dstStartDate && formattedNextDate4 <= $scope.rowCollection[index+1].dstEndDate) {
				a = $scope.rowCollection[index+1].dst;
				var hourOffset = parseInt(a);
			} else {
				a = $scope.rowCollection[index+1].std;
				var hourOffset = parseInt(a);
			}
			}
			if ($scope.rowCollection[index+1].simulatorPreVoy == "+") {
			if (formattedNextDate4 >= $scope.rowCollection[index+1].dstStartDate && formattedNextDate4 <= $scope.rowCollection[index+1].dstEndDate) {
				a = $scope.rowCollection[index+1].dst;
				var hourOffset = parseInt(a);
			} else {
				a = $scope.rowCollection[index+1].std;
				var hourOffset = parseInt(a);
			}
			}
			// Parse the formatted date string into a JavaScript Date object
			let dateObject = new Date(
				parseInt(formattedNextDate4.substring(6, 10)),  // Year
				parseInt(formattedNextDate4.substring(3, 5)) - 1,  // Month (subtract 1 as months are zero-based)
				parseInt(formattedNextDate4.substring(0, 2)),  // Day
				parseInt(formattedNextDate4.substring(11, 13)),  // Hours
				parseInt(formattedNextDate4.substring(14, 16))  // Minutes
			);
			
			

			if ($scope.rowCollection[index + 1].dst === "+03:00" && $scope.rowCollection[index + 1].std === "+02:00") {
				// First set of calculations
				dateObject.setHours(dateObject.getHours() - 3); // Subtract 3 hours for the DST and an additional 1 hour
				dateObject.setHours(dateObject.getHours() + hourOffset);
			} else if ($scope.rowCollection[index + 1].dst === "+03:00" && $scope.rowCollection[index + 1].std === "+03:00") {
				// Second set of calculations
				if ($scope.isFirstTime) {
					// First time calculations
					dateObject.setHours(dateObject.getHours() - 4); // Subtract 4 hours for the first calculation
					dateObject.setHours(dateObject.getHours() + hourOffset);
					$scope.isFirstTime = false; // Set isFirstTime to false after the first calculation
				} else {
					// Second time calculations
					dateObject.setHours(dateObject.getHours() - 2); // Subtract 3 hours for the second calculation
					dateObject.setHours(dateObject.getHours() + hourOffset);
				}
			} else {
				// Default calculations
				dateObject.setHours(dateObject.getHours() - 4);
				dateObject.setHours(dateObject.getHours() + hourOffset);
			}

			var formattedNextDate4 = formatDate(dateObject);
			
			$scope.rowCollection[index + 1].eta = formattedNextDate4;
		}
		else {
			if (index != (len - 1)) {
				$scope.rowCollection[index].eta = formattedNextDate4;
			}
		}

		var nexteta = formattedNextDate4;

		var etanext = convertStringToDate(nexteta)
		var etdDate = convertStringToDate(currentetd);
		
		var distancecal = parseInt($scope.rowCollection[index-1].distancetonextport);
		
		var timeDifferenceMilliseconds01 = etaDate - pilotDate;
		var PlanDifferenceHours = timeDifferenceMilliseconds01 / (1000 * 60 * 60);
		var plannedport = (distancecal/PlanDifferenceHours).toFixed(2);
		
		if ($scope.rowCollection[index].simulatorPreVoy === "-") {
			if (plannedport % 1 >= 0.5) {
				$scope.rowCollection[index - 1].plannedport = Math.ceil(plannedport);
			} else {
				$scope.rowCollection[index - 1].plannedport = plannedport;
			}
		}
		
		if($scope.rowCollection[index].simulatorPreVoy === "+") {
			if (plannedport % 1 >= 0.5) {
				$scope.rowCollection[index - 1].plannedport = Math.ceil(plannedport);
			} else {
				$scope.rowCollection[index - 1].plannedport = plannedport;
			}
		}

		//ideletime
		var time = distance / vesselminspeed
		var timeDifferenceMilliseconds = etanext - etdDate;
		var timeDifferenceHours = timeDifferenceMilliseconds / (1000 * 60 * 60);

		if ($scope.rowCollection[index].simulatorPreVoy == "-") {

			if (time < timeDifferenceHours) {
				var idletime = (etanext - (etdDate.getTime() + (time) * 60 * 60 * 1000)) / (60 * 60 * 1000)
				idletime = Math.max(0, idletime);
			
			} else {
				idletime = 0;
			}
			$scope.rowCollection[index + 1].idletime = idletime.toFixed(2);

		}
		if ($scope.rowCollection[index].simulatorPreVoy == "+") {

			if (time < timeDifferenceHours) {
				var idletime = (etanext - (etdDate.getTime() + (time) * 60 * 60 * 1000)) / (60 * 60 * 1000)
				idletime = Math.max(0, idletime);

			} else {
				idletime = 0;
			}
			if ($scope.rowCollection[index + 1]) {
			$scope.rowCollection[index + 1].idletime = idletime.toFixed(2);
			}
			//older Formula:
			//IF((W15/AB15)<((E16-K15)*24), (E16-(K15+(W15/AB15)/24))*24,0)
			//var idiletime = ((distance / vesselminspeed) < ((nexteta - cureta) * 24)) ? 0 : ((distance / vesselminspeed) - ((nexteta - cureta) * 24))
		}	
	}

	$scope.dateChanged1 = function(index) {
		$scope.$watchCollection('rowCollection', function(newRows, oldRows) {
			console.log('Row collection changed');
			console.log('New rows:', newRows);
			console.log('Old rows:', oldRows);
			$scope.check = 0;
			$scope.check1 = 0;
			$scope.totalPortStay1 = 0;
			$scope.totalPortStay2 = 0;
			$scope.isFirstTime = true;
			// You can also iterate through newRows and oldRows to check for changes in specific properties
			for (var i = index; i < newRows.length; i++) {
				if (newRows[i].etb !== $scope.tempList[i].etb) {
					updateNextDate1(i);
				}
			}

			var totalidletime1 = 0;
			var totalidletime2 = 0;

			for (var i = 0; i < newRows.length; i++) {
				if (newRows[i].simulatorPreVoy === "-") {
					
					totalidletime1 += parseFloat(newRows[i].idletime);
					$scope.totalPortStay1 += parseFloat(newRows[i].portstay);
				} else if (newRows[i].simulatorPreVoy === "+") {

					totalidletime2 += parseFloat(newRows[i].idletime);
					$scope.totalPortStay2 += parseFloat(newRows[i].portstay);
				}
			}

			$scope.vesselPerf.totalideltime1 = totalidletime1.toFixed(2);
			$scope.vesselPerf.totalPortStay1 = $scope.totalPortStay1.toFixed(2);
			$scope.vesselPerf.totalideltime2 = totalidletime2.toFixed(2);
			$scope.vesselPerf.totalPortStay2 = $scope.totalPortStay2.toFixed(2);
		});

	}
	$scope.check = 0;
	$scope.check1 = 0;
	function updateNextDate1(index) {
		var pilotinhrs = 0;
		var len = $scope.rowCollection.length;
		// Assuming you have 'berth_hour' and 'berth_min' in your scope
		if (index != (len - 1)) {
			pilotinhrs = parseFloat($scope.rowCollection[index + 1].pilot_in_hrs);
		} else {
			pilotinhrs = parseFloat($scope.rowCollection[index].pilot_in_hrs);
		}
		var windowhrs = parseFloat($scope.rowCollection[index].window_hrs);
		var pilotouthrs = parseInt($scope.rowCollection[index].pilot_out_hrs);
		var streaminghrs = parseFloat($scope.rowCollection[index].streaming_hrs);
		var distance = parseInt($scope.rowCollection[index].distancetonextport);
		var vesselminspeed = parseInt($scope.rowCollection[index].vesselsminsp);


		//etd time
		var currentEtb = $scope.rowCollection[index].etb.toString();

		var etbDate = convertStringToDate(currentEtb);

		var currectetb = currentEtb

		// Split the date and time parts
		var parts = currectetb.split(' ');
		var dateParts = parts[0].split('/');

		// Create a new Date object with the parts in "YYYY-MM-DD" format
		var date = new Date(dateParts[2], dateParts[1] - 1, dateParts[0]);

		// Assuming the time part is in the "hh:mm" format
		var timeParts = parts[1].split(':');
		date.setHours(timeParts[0]);
		date.setMinutes(timeParts[1]);

		// Get the day of the week (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
		var dayOfWeek = date.getDay();

		// Create an array of days of the week
		var daysOfWeek = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];

		// Get the day name using the dayOfWeek value
		var dayName = daysOfWeek[dayOfWeek];

		//$scope.rowCollection[index].ETBWeeks = dayName;

		if ($scope.rowCollection[index]) {
			$scope.rowCollection[index].ETBWeeks = dayName;
		}

		var currentEta = $scope.rowCollection[index].eta.toString();

		var etaDate = convertStringToDate(currentEta);

		if (etaDate <= etbDate) {

			var timeDifferenceMilliseconds1 = etbDate - etaDate;
			var timeDifferenceHours1 = timeDifferenceMilliseconds1 / (1000 * 60 * 60);


			if ($scope.rowCollection[index].simulatorPreVoy == "-") {
				var delayvsproETB = parseFloat($scope.tempList[index].delayvsproformaETB);
				var pilotinHrs = timeDifferenceHours1;
				//Delay Actual vs Profoma
				var delayactvspro = pilotinHrs - delayvsproETB;
				$scope.rowCollection[index].delayvsproformaETB = delayactvspro.toFixed(2);
				/*var pilot_Hrs = timeDifferenceHours1;
				$scope.rowCollection[index].pilot_in_hrs = pilot_Hrs.toFixed(2);*/
				var port_stay = timeDifferenceHours1 + windowhrs + pilotouthrs;
				$scope.rowCollection[index].portstay = port_stay.toFixed(2);
			}

			if ($scope.rowCollection[index].simulatorPreVoy == "+") {
				var delayvsproETB = parseFloat($scope.tempList[index].delayvsproformaETB);
				var pilotinHrs = timeDifferenceHours1;
				//Delay Actual vs Profoma
				var delayactvspro = pilotinHrs - delayvsproETB;
				$scope.rowCollection[index].delayvsproformaETB = delayactvspro.toFixed(2);
				/*var pilot_Hrs = timeDifferenceHours1;
				$scope.rowCollection[index].pilot_in_hrs = pilot_Hrs.toFixed(2);*/
				var port_stay = timeDifferenceHours1 + windowhrs + pilotouthrs;
				$scope.rowCollection[index].portstay = port_stay.toFixed(2);
			}

			// Convert the hours to hour and minute
			var totalmin = windowhrs * 60;
			var hour = Math.floor(totalmin / 60);
			var minute = totalmin % 60;

			var nextetd = etbDate;
			nextetd.setHours(nextetd.getHours() + hour);
			nextetd.setMinutes(nextetd.getMinutes() + minute);

			var formattedNextDate2 = formatDate(nextetd);

			$scope.rowCollection[index].etd = formattedNextDate2;

			//pilot out time
			var currentetd = $scope.rowCollection[index].etd = formattedNextDate2;

			var etdDate = convertStringToDate(currentetd);

			var nextpilot = etdDate;
			nextpilot.setHours(nextpilot.getHours() + pilotouthrs);

			var formattedNextDate3 = formatDate(nextpilot);

			$scope.rowCollection[index].pilottimeout = formattedNextDate3;

			//nexteta
			var pilotoutt = $scope.rowCollection[index].pilottimeout = formattedNextDate3;

			var curpilotout = convertStringToDate(pilotoutt);

			// Convert the hours to hour and minute
			var totalmin = streaminghrs * 60;
			var hour = Math.floor(totalmin / 60);
			var minute = totalmin % 60;

			var nextpilotout = curpilotout;
			nextpilotout.setHours(nextpilotout.getHours() + hour);
			nextpilotout.setMinutes(nextpilotout.getMinutes() + minute);

			var formattedNextDate4 = formatDate(nextpilotout);

			var len = $scope.rowCollection.length;

			if (index != (len - 1)) {
				let a;
				if ($scope.rowCollection[index + 1].simulatorPreVoy == "-") {
					if (formattedNextDate4 >= $scope.rowCollection[index + 1].dstStartDate && formattedNextDate4 <= $scope.rowCollection[index + 1].dstEndDate) {
						a = $scope.rowCollection[index + 1].dst;
						var hourOffset = parseInt(a);
					} else {
						a = $scope.rowCollection[index + 1].std;
						var hourOffset = parseInt(a);
					}
				}

				if ($scope.rowCollection[index + 1].simulatorPreVoy == "+") {
					if (formattedNextDate4 >= $scope.rowCollection[index + 1].dstStartDate && formattedNextDate4 <= $scope.rowCollection[index + 1].dstEndDate) {
						a = $scope.rowCollection[index + 1].dst;
						var hourOffset = parseInt(a);
					} else {
						a = $scope.rowCollection[index + 1].std;
						var hourOffset = parseInt(a);
					}
				}
				// Parse the formatted date string into a JavaScript Date object
				let dateObject = new Date(
					parseInt(formattedNextDate4.substring(6, 10)),  // Year
					parseInt(formattedNextDate4.substring(3, 5)) - 1,  // Month (subtract 1 as months are zero-based)
					parseInt(formattedNextDate4.substring(0, 2)),  // Day
					parseInt(formattedNextDate4.substring(11, 13)),  // Hours
					parseInt(formattedNextDate4.substring(14, 16))  // Minutes
				);

				if ($scope.rowCollection[index + 1].dst === "+03:00" && $scope.rowCollection[index + 1].std === "+02:00") {
					// First set of calculations
					dateObject.setHours(dateObject.getHours() - 3); // Subtract 3 hours for the DST and an additional 1 hour
					dateObject.setHours(dateObject.getHours() + hourOffset);
				} else if ($scope.rowCollection[index + 1].dst === "+03:00" && $scope.rowCollection[index + 1].std === "+03:00") {
					// Second set of calculations
					if ($scope.isFirstTime) {
						// First time calculations
						dateObject.setHours(dateObject.getHours() - 4); // Subtract 4 hours for the first calculation
						dateObject.setHours(dateObject.getHours() + hourOffset);
						$scope.isFirstTime = false; // Set isFirstTime to false after the first calculation
					} else {
						// Second time calculations
						dateObject.setHours(dateObject.getHours() - 2); // Subtract 3 hours for the second calculation
						dateObject.setHours(dateObject.getHours() + hourOffset);
					}
				} else {
					// Default calculations
					dateObject.setHours(dateObject.getHours() - 4);
					dateObject.setHours(dateObject.getHours() + hourOffset);
				}


				var formattedNextDate4 = formatDate(dateObject);

				$scope.rowCollection[index + 1].eta = formattedNextDate4;
			}
			else {
				if (index != (len - 1)) {
					$scope.rowCollection[index].eta = formattedNextDate4;
				}
			}

			var nexteta = formattedNextDate4;

			var etanext = convertStringToDate(nexteta)

			//ETB take cal
			// Convert the hours to hour and minute
			var totalmin = pilotinhrs * 60;
			var hourpl = Math.floor(totalmin / 60);
			var minutepl = totalmin % 60;

			// Calculate the next date    
			var nextDay = etanext;
			nextDay.setHours(nextDay.getHours() + hourpl);
			nextDay.setMinutes(nextDay.getMinutes() + minutepl);

			var formattedNextDate5 = formatDate(nextDay);

			if (index != (len - 1)) {
				$scope.rowCollection[index + 1].etb = formattedNextDate5;
			}
			else {
				if (index != (len - 1)) {
					$scope.rowCollection[index].etb = formattedNextDate5;
				}
			}

			var currectetb = formattedNextDate5

			// Split the date and time parts
			var parts = currectetb.split(' ');
			var dateParts = parts[0].split('/');

			// Create a new Date object with the parts in "YYYY-MM-DD" format
			var date = new Date(dateParts[2], dateParts[1] - 1, dateParts[0]);

			// Assuming the time part is in the "hh:mm" format
			var timeParts = parts[1].split(':');
			date.setHours(timeParts[0]);
			date.setMinutes(timeParts[1]);

			// Get the day of the week (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
			var dayOfWeek = date.getDay();

			// Create an array of days of the week
			var daysOfWeek = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];

			// Get the day name using the dayOfWeek value
			var dayName = daysOfWeek[dayOfWeek];

			//$scope.rowCollection[index + 1].ETBWeeks = dayName;

			if ($scope.rowCollection[index + 1]) {
				$scope.rowCollection[index + 1].ETBWeeks = dayName;
			}


			var etanext = convertStringToDate(nexteta)
			var etdDate = convertStringToDate(currentetd);

			//ideletime
			var time = distance / vesselminspeed
			var timeDifferenceMilliseconds = etanext - etdDate;
			var timeDifferenceHours = timeDifferenceMilliseconds / (1000 * 60 * 60);

			if ($scope.rowCollection[index].simulatorPreVoy == "-") {

				if (time < timeDifferenceHours) {
					var idletime = (etanext - (etdDate.getTime() + (time) * 60 * 60 * 1000)) / (60 * 60 * 1000)
					idletime = Math.max(0, idletime);

				} else {
					idletime = 0;
				}
				//IF((W15/AB15)<((E16-K15)*24), (E16-(K15+(W15/AB15)/24))*24,0)
				//var idiletime = ((distance / vesselminspeed) < ((nexteta - cureta) * 24)) ? 0 : ((distance / vesselminspeed) - ((nexteta - cureta) * 24))

				$scope.rowCollection[index + 1].idletime = idletime.toFixed(2);
			}
			if ($scope.rowCollection[index].simulatorPreVoy == "+") {

				if (time < timeDifferenceHours) {
					var idletime = (etanext - (etdDate.getTime() + (time) * 60 * 60 * 1000)) / (60 * 60 * 1000)
					idletime = Math.max(0, idletime);

				} else {
					idletime = 0;
				}
				//IF((W15/AB15)<((E16-K15)*24), (E16-(K15+(W15/AB15)/24))*24,0)
				//var idiletime = ((distance / vesselminspeed) < ((nexteta - cureta) * 24)) ? 0 : ((distance / vesselminspeed) - ((nexteta - cureta) * 24))
				if ($scope.rowCollection[index + 1]) {
					$scope.rowCollection[index + 1].idletime = idletime.toFixed(2);
				}
			}
		}
		else {
			logger.logError("Please Select ETB Date lesser then ETA Date");
		}

	}


	$scope.dateChanged5 = function(index) {
		$scope.$watchCollection('rowCollection', function(newRows, oldRows) {
			console.log('Row collection changed');
			console.log('New rows:', newRows);
			console.log('Old rows:', oldRows);
			$scope.check = 0;
			$scope.check1 = 0;
			$scope.totalberthProductivity1 = 0;
			$scope.totalPortStay1 = 0;
			$scope.totalPortStay2 = 0;
			$scope.totalberthProductivity2 = 0;
			$scope.totalWindowshrs1 = 0;
			$scope.totalWindowshrs2 = 0;
			$scope.totalMoves1 = 0;
			$scope.totalMoves2 = 0;
			$scope.isFirstTime = true;
			// You can also iterate through newRows and oldRows to check for changes in specific properties
			for (var i = index; i < newRows.length; i++) {
				if (newRows[i].etd !== $scope.tempList[i].etd) {
					updateNextDate2(i);
				}
			}

			var totalidletime1 = 0;
			var totalidletime2 = 0;
			for (var i = 0; i < newRows.length; i++) {
				if (newRows[i].simulatorPreVoy === "-") {
					//$scope.totalberthProductivity1 += parseFloat(newRows[i].berthProductivity);
					$scope.totalPortStay1 += parseFloat(newRows[i].portstay);
					$scope.totalWindowshrs1 += parseFloat(newRows[i].window_hrs);
					totalidletime1 += parseFloat(newRows[i].idletime);
					$scope.totalMoves1 += parseFloat(newRows[i].moves);
				} else if (newRows[i].simulatorPreVoy === "+") {
					//$scope.totalberthProductivity2 += parseFloat(newRows[i].berthProductivity);
					$scope.totalPortStay2 += parseFloat(newRows[i].portstay);
					$scope.totalWindowshrs2 += parseFloat(newRows[i].window_hrs);
					totalidletime2 += parseFloat(newRows[i].idletime);
					$scope.totalMoves2 += parseFloat(newRows[i].moves);
				}
			}

			var totalberthProductivity1 = $scope.totalMoves1 / $scope.totalWindowshrs1;
			var totalberthProductivity2 = $scope.totalMoves2 / $scope.totalWindowshrs2;

			$scope.vesselPerf.totalberth1 = totalberthProductivity1.toFixed(2);
			$scope.vesselPerf.totalideltime1 = totalidletime1.toFixed(2);
			$scope.vesselPerf.totalPortStay1 = $scope.totalPortStay1.toFixed(2);

			$scope.vesselPerf.totalberth2 = totalberthProductivity2.toFixed(2);
			$scope.vesselPerf.totalideltime2 = totalidletime2.toFixed(2);
			$scope.vesselPerf.totalPortStay2 = $scope.totalPortStay2.toFixed(2);
		});
	}
	$scope.check = 0;
	$scope.check1 = 0;

	function updateNextDate2(index) {

		var pilotinhrs = 0;
		var windowhrs = 0;
		var len = $scope.rowCollection.length;
		// Assuming you have 'berth_hour' and 'berth_min' in your scope

		if (index != (len - 1)) {
			pilotinhrs = parseFloat($scope.rowCollection[index + 1].pilot_in_hrs);
		} else {
			pilotinhrs = parseFloat($scope.rowCollection[index].pilot_in_hrs);
		}

		if (index != (len - 1)) {
			windowhrs = parseFloat($scope.rowCollection[index + 1].window_hrs);
		} else {
			windowhrs = parseFloat($scope.rowCollection[index].window_hrs);
		}


		var pilotouthrs = parseFloat($scope.rowCollection[index].pilot_out_hrs);

		var streaminghrs = parseFloat($scope.rowCollection[index].streaming_hrs);
		var distance = parseInt($scope.rowCollection[index].distancetonextport);
		var vesselminspeed = parseInt($scope.rowCollection[index].vesselsminsp);


		//etd time
		var currentEtd = $scope.rowCollection[index].etd.toString();

		var etdDate = convertStringToDate(currentEtd);

		var currentEtb = $scope.rowCollection[index].etb.toString();

		var etbDate = convertStringToDate(currentEtb);

		if (etbDate <= etdDate) {

			var etdDate01 = convertStringToDate(currentEtd);
			var etbDate01 = convertStringToDate(currentEtb);

			var timeDifferenceMilliseconds = etdDate01 - etbDate01;
			var timeDifferenceHours = timeDifferenceMilliseconds / (1000 * 60 * 60);

			if ($scope.rowCollection[index].simulatorPreVoy == "-") {
				var windowhrs1 = timeDifferenceHours;
				$scope.rowCollection[index].window_hrs = windowhrs1.toFixed(2);
			}

			if ($scope.rowCollection[index].simulatorPreVoy == "+") {
				var windowhrs1 = timeDifferenceHours;
				$scope.rowCollection[index].window_hrs = windowhrs1.toFixed(2);
			}


			//pilot out time

			var nextpilot = etdDate;
			nextpilot.setHours(nextpilot.getHours() + pilotouthrs);

			var formattedNextDate3 = formatDate(nextpilot);


			$scope.rowCollection[index].pilottimeout = formattedNextDate3;

			//nexteta
			var pilotoutt = $scope.rowCollection[index].pilottimeout = formattedNextDate3;

			var curpilotout = convertStringToDate(pilotoutt);

			// Convert the hours to hour and minute
			var totalmin = streaminghrs * 60;
			var hour = Math.floor(totalmin / 60);
			var minute = totalmin % 60;

			var nextpilotout = curpilotout;
			nextpilotout.setHours(nextpilotout.getHours() + hour);
			nextpilotout.setMinutes(nextpilotout.getMinutes() + minute);

			var formattedNextDate4 = formatDate(nextpilotout);

			var len = $scope.rowCollection.length;

			if (index != (len - 1)) {
				let a;
				if ($scope.rowCollection[index + 1].simulatorPreVoy == "-") {
					if (formattedNextDate4 >= $scope.rowCollection[index + 1].dstStartDate && formattedNextDate4 <= $scope.rowCollection[index + 1].dstEndDate) {
						a = $scope.rowCollection[index + 1].dst;
						var hourOffset = parseInt(a);
					} else {
						a = $scope.rowCollection[index + 1].std;
						var hourOffset = parseInt(a);
					}
				}

				if ($scope.rowCollection[index + 1].simulatorPreVoy == "+") {
					if (formattedNextDate4 >= $scope.rowCollection[index + 1].dstStartDate && formattedNextDate4 <= $scope.rowCollection[index + 1].dstEndDate) {
						a = $scope.rowCollection[index + 1].dst;
						var hourOffset = parseInt(a);
					} else {
						a = $scope.rowCollection[index + 1].std;
						var hourOffset = parseInt(a);
					}
				}
				// Parse the formatted date string into a JavaScript Date object
				let dateObject = new Date(
					parseInt(formattedNextDate4.substring(6, 10)),  // Year
					parseInt(formattedNextDate4.substring(3, 5)) - 1,  // Month (subtract 1 as months are zero-based)
					parseInt(formattedNextDate4.substring(0, 2)),  // Day
					parseInt(formattedNextDate4.substring(11, 13)),  // Hours
					parseInt(formattedNextDate4.substring(14, 16))  // Minutes
				);

				if ($scope.rowCollection[index + 1].dst === "+03:00" && $scope.rowCollection[index + 1].std === "+02:00") {
					// First set of calculations
					dateObject.setHours(dateObject.getHours() - 3); // Subtract 3 hours for the DST and an additional 1 hour
					dateObject.setHours(dateObject.getHours() + hourOffset);
				} else if ($scope.rowCollection[index + 1].dst === "+03:00" && $scope.rowCollection[index + 1].std === "+03:00") {
					// Second set of calculations
					if ($scope.isFirstTime) {
						// First time calculations
						dateObject.setHours(dateObject.getHours() - 4); // Subtract 4 hours for the first calculation
						dateObject.setHours(dateObject.getHours() + hourOffset);
						$scope.isFirstTime = false; // Set isFirstTime to false after the first calculation
					} else {
						// Second time calculations
						dateObject.setHours(dateObject.getHours() - 2); // Subtract 3 hours for the second calculation
						dateObject.setHours(dateObject.getHours() + hourOffset);
					}
				} else {
					// Default calculations
					dateObject.setHours(dateObject.getHours() - 4);
					dateObject.setHours(dateObject.getHours() + hourOffset);
				}


				var formattedNextDate4 = formatDate(dateObject);

				$scope.rowCollection[index + 1].eta = formattedNextDate4;
			}
			else {
				if (index != (len - 1)) {
					$scope.rowCollection[index].eta = formattedNextDate4;
				}
			}

			var nexteta = formattedNextDate4;

			var etanext = convertStringToDate(nexteta)

			//ETB take cal
			// Convert the hours to hour and minute
			var totalmin = pilotinhrs * 60;
			var hourpl = Math.floor(totalmin / 60);
			var minutepl = totalmin % 60;

			// Calculate the next date    
			var nextDay = etanext;
			nextDay.setHours(nextDay.getHours() + hourpl);
			nextDay.setMinutes(nextDay.getMinutes() + minutepl);

			var formattedNextDate5 = formatDate(nextDay);

			if (index != (len - 1)) {
				$scope.rowCollection[index + 1].etb = formattedNextDate5;
			}
			else {
				if (index != (len - 1)) {
					$scope.rowCollection[index].etb = formattedNextDate5;
				}
			}

			//etd time
			var currectetb = formattedNextDate5

			// Split the date and time parts
			var parts = currectetb.split(' ');
			var dateParts = parts[0].split('/');

			// Create a new Date object with the parts in "YYYY-MM-DD" format
			var date = new Date(dateParts[2], dateParts[1] - 1, dateParts[0]);

			// Assuming the time part is in the "hh:mm" format
			var timeParts = parts[1].split(':');
			date.setHours(timeParts[0]);
			date.setMinutes(timeParts[1]);

			// Get the day of the week (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
			var dayOfWeek = date.getDay();

			// Create an array of days of the week
			var daysOfWeek = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];

			// Get the day name using the dayOfWeek value
			var dayName = daysOfWeek[dayOfWeek];

			//$scope.rowCollection[index + 1].ETBWeeks = dayName;
			if ($scope.rowCollection[index + 1]) {
				$scope.rowCollection[index + 1].ETBWeeks = dayName;
			}

			var etbDate = convertStringToDate(currectetb);

			// Convert the hours to hour and minute
			var totalmin = windowhrs * 60;
			var hour = Math.floor(totalmin / 60);
			var minute = totalmin % 60;

			var nextetd = etbDate;
			nextetd.setHours(nextetd.getHours() + hour);
			nextetd.setMinutes(nextetd.getMinutes() + minute);

			var formattedNextDate2 = formatDate(nextetd);

			if (index != (len - 1)) {
				$scope.rowCollection[index + 1].etd = formattedNextDate2;
			}
			else {
				if (index != (len - 1)) {
					$scope.rowCollection[index].etd = formattedNextDate2;
				}
			}

			if ($scope.rowCollection[index].simulatorPreVoy == "-") {

				var port_stay = timeDifferenceHours + parseFloat($scope.rowCollection[index].pilot_in_hrs) + parseFloat($scope.rowCollection[index].pilot_out_hrs);
				$scope.rowCollection[index].portstay = port_stay.toFixed(2);

				var BerthProductivity = $scope.rowCollection[index].moves / timeDifferenceHours;
				$scope.rowCollection[index].berthProductivity = BerthProductivity.toFixed(2);
			}

			if ($scope.rowCollection[index].simulatorPreVoy == "+") {

				var port_stay = timeDifferenceHours + parseFloat($scope.rowCollection[index].pilot_in_hrs) + parseFloat($scope.rowCollection[index].pilot_out_hrs);
				$scope.rowCollection[index].portstay = port_stay.toFixed(2);

				var BerthProductivity = $scope.rowCollection[index].moves / timeDifferenceHours;
				$scope.rowCollection[index].berthProductivity = BerthProductivity.toFixed(2);
			}

			var time = distance / vesselminspeed
			var timeDifferenceMilliseconds = etanext - etdDate;
			var timeDifferenceHours = timeDifferenceMilliseconds / (1000 * 60 * 60);

			if ($scope.rowCollection[index].simulatorPreVoy == "-") {

				if (time < timeDifferenceHours) {
					var idletime = (etanext - (etdDate.getTime() + (time) * 60 * 60 * 1000)) / (60 * 60 * 1000)
					idletime = Math.max(0, idletime);

				} else {
					idletime = 0;
				}
				//IF((W15/AB15)<((E16-K15)*24), (E16-(K15+(W15/AB15)/24))*24,0)
				//var idiletime = ((distance / vesselminspeed) < ((nexteta - cureta) * 24)) ? 0 : ((distance / vesselminspeed) - ((nexteta - cureta) * 24))

				$scope.rowCollection[index + 1].idletime = idletime.toFixed(2);
			}
			if ($scope.rowCollection[index].simulatorPreVoy == "+") {

				if (time < timeDifferenceHours) {
					var idletime = (etanext - (etdDate.getTime() + (time) * 60 * 60 * 1000)) / (60 * 60 * 1000)
					idletime = Math.max(0, idletime);

				} else {
					idletime = 0;
				}
				//IF((W15/AB15)<((E16-K15)*24), (E16-(K15+(W15/AB15)/24))*24,0)
				//var idiletime = ((distance / vesselminspeed) < ((nexteta - cureta) * 24)) ? 0 : ((distance / vesselminspeed) - ((nexteta - cureta) * 24))
				if ($scope.rowCollection[index + 1]) {
					$scope.rowCollection[index + 1].idletime = idletime.toFixed(2);
				}
			}
		}

		else {
			logger.logError("Please Select ETD Date lesser then ETB Date");
		}

	}
	
	$scope.pilotouttimeChanged = function(index) {
		$scope.$watchCollection('rowCollection', function(newRows, oldRows) {

			console.log('Row collection changed');
			console.log('New rows:', newRows);
			console.log('Old rows:', oldRows);
			$scope.check = 0;
			$scope.check1 = 0;
			$scope.totalPortStay1 = 0;
			$scope.totalPortStay2 = 0;
			$scope.isFirstTime = true;
			// You can also iterate through newRows and oldRows to check for changes in specific properties
			for (var i = index; i < newRows.length; i++) {
				if (newRows[i].pilottimeout !== $scope.tempList[i].pilottimeout) {
					updateNextDate5(i);
				}
			}

			var totalidletime1 = 0;
			var totalidletime2 = 0;
			for (var i = 0; i < newRows.length; i++) {
				if (newRows[i].simulatorPreVoy === "-") {
				
					$scope.totalPortStay1 += parseFloat(newRows[i].portstay);
					totalidletime1 += parseFloat(newRows[i].idletime);
				} else if (newRows[i].simulatorPreVoy === "+") {
				
					$scope.totalPortStay2 += parseFloat(newRows[i].portstay);
					totalidletime2 += parseFloat(newRows[i].idletime);
				}
			}

			$scope.vesselPerf.totalideltime1 = totalidletime1.toFixed(2);
			$scope.vesselPerf.totalPortStay1 = $scope.totalPortStay1.toFixed(2);

			$scope.vesselPerf.totalideltime2 = totalidletime2.toFixed(2);
			$scope.vesselPerf.totalPortStay2 = $scope.totalPortStay2.toFixed(2);

		});
	}

	$scope.check = 0;
	$scope.check1 = 0;

	function updateNextDate5(index) {

		var pilotinhrs = 0;
		var windowhrs = 0;
		var pilotouthrs=0;
		var len = $scope.rowCollection.length;
		// Assuming you have 'berth_hour' and 'berth_min' in your scope

		if (index != (len - 1)) {
			pilotinhrs = parseFloat($scope.rowCollection[index + 1].pilot_in_hrs);
		} else {
			pilotinhrs = parseFloat($scope.rowCollection[index].pilot_in_hrs);
		}

		if (index != (len - 1)) {
			windowhrs = parseFloat($scope.rowCollection[index + 1].window_hrs);
		} else {
			windowhrs = parseFloat($scope.rowCollection[index].window_hrs);
		}
		
		if (index != (len - 1)) {
			pilotouthrs = parseFloat($scope.rowCollection[index + 1].pilot_out_hrs);
		} else {
			pilotouthrs = parseFloat($scope.rowCollection[index].pilot_out_hrs);
		}


		//var pilotouthrs = parseFloat($scope.rowCollection[index].pilot_out_hrs);
		var streaminghrs = parseFloat($scope.rowCollection[index].streaming_hrs);
		var distance = parseInt($scope.rowCollection[index].distancetonextport);
		var vesselminspeed = parseInt($scope.rowCollection[index].vesselsminsp);


		//etd time
		var currentEtd = $scope.rowCollection[index].etd.toString();

		var etdDate01 = convertStringToDate(currentEtd);

		var curpilottimeout = $scope.rowCollection[index].pilottimeout.toString();

		var pilotDate = convertStringToDate(curpilottimeout);

		if (etdDate01 <= pilotDate) {
			
			var etdDate01 = convertStringToDate(currentEtd);
			var pilotDate01 = convertStringToDate(curpilottimeout);

			var timeDifferenceMilliseconds =pilotDate01 - etdDate01;
			var timeDifferenceHours = timeDifferenceMilliseconds / (1000 * 60 * 60);

			if ($scope.rowCollection[index].simulatorPreVoy == "-") {
				var delayvsproETD = parseFloat($scope.tempList[index].delayvsproformaETD);
				var pilotdate = timeDifferenceHours;
				//Delay Actual vs Profoma
				var delayactvspro = pilotdate - delayvsproETD;
				$scope.rowCollection[index].delayvsproformaETD = delayactvspro.toFixed(2);
			}

			if ($scope.rowCollection[index].simulatorPreVoy == "+") {
				var delayvsproETD = parseFloat($scope.tempList[index].delayvsproformaETD);
				var pilotdate = timeDifferenceHours;
				//Delay Actual vs Profoma
				var delayactvspro = pilotdate - delayvsproETD;
				$scope.rowCollection[index].delayvsproformaETD = delayactvspro.toFixed(2);
			}


			// Convert the hours to hour and minute
			var totalmin = streaminghrs * 60;
			var hour = Math.floor(totalmin / 60);
			var minute = totalmin % 60;

			var nextpilotout = pilotDate;
			nextpilotout.setHours(nextpilotout.getHours() + hour);
			nextpilotout.setMinutes(nextpilotout.getMinutes() + minute);

			var formattedNextDate4 = formatDate(nextpilotout);

			var len = $scope.rowCollection.length;

			if (index != (len - 1)) {
				let a;
				if ($scope.rowCollection[index + 1].simulatorPreVoy == "-") {
					if (formattedNextDate4 >= $scope.rowCollection[index + 1].dstStartDate && formattedNextDate4 <= $scope.rowCollection[index + 1].dstEndDate) {
						a = $scope.rowCollection[index + 1].dst;
						var hourOffset = parseInt(a);
					} else {
						a = $scope.rowCollection[index + 1].std;
						var hourOffset = parseInt(a);
					}
				}

				if ($scope.rowCollection[index + 1].simulatorPreVoy == "+") {
					if (formattedNextDate4 >= $scope.rowCollection[index + 1].dstStartDate && formattedNextDate4 <= $scope.rowCollection[index + 1].dstEndDate) {
						a = $scope.rowCollection[index + 1].dst;
						var hourOffset = parseInt(a);
					} else {
						a = $scope.rowCollection[index + 1].std;
						var hourOffset = parseInt(a);
					}
				}
				// Parse the formatted date string into a JavaScript Date object
				let dateObject = new Date(
					parseInt(formattedNextDate4.substring(6, 10)),  // Year
					parseInt(formattedNextDate4.substring(3, 5)) - 1,  // Month (subtract 1 as months are zero-based)
					parseInt(formattedNextDate4.substring(0, 2)),  // Day
					parseInt(formattedNextDate4.substring(11, 13)),  // Hours
					parseInt(formattedNextDate4.substring(14, 16))  // Minutes
				);

				if ($scope.rowCollection[index + 1].dst === "+03:00" && $scope.rowCollection[index + 1].std === "+02:00") {
					// First set of calculations
					dateObject.setHours(dateObject.getHours() - 3); // Subtract 3 hours for the DST and an additional 1 hour
					dateObject.setHours(dateObject.getHours() + hourOffset);
				} else if ($scope.rowCollection[index + 1].dst === "+03:00" && $scope.rowCollection[index + 1].std === "+03:00") {
					// Second set of calculations
					if ($scope.isFirstTime) {
						// First time calculations
						dateObject.setHours(dateObject.getHours() - 4); // Subtract 4 hours for the first calculation
						dateObject.setHours(dateObject.getHours() + hourOffset);
						$scope.isFirstTime = false; // Set isFirstTime to false after the first calculation
					} else {
						// Second time calculations
						dateObject.setHours(dateObject.getHours() - 2); // Subtract 3 hours for the second calculation
						dateObject.setHours(dateObject.getHours() + hourOffset);
					}
				} else {
					// Default calculations
					dateObject.setHours(dateObject.getHours() - 4);
					dateObject.setHours(dateObject.getHours() + hourOffset);
				}


				var formattedNextDate4 = formatDate(dateObject);

				$scope.rowCollection[index + 1].eta = formattedNextDate4;
			}
			else {
				if (index != (len - 1)) {
					$scope.rowCollection[index].eta = formattedNextDate4;
				}
			}

			var nexteta = formattedNextDate4;

			var etanext = convertStringToDate(nexteta)

			//ETB take cal
			// Convert the hours to hour and minute
			var totalmin = pilotinhrs * 60;
			var hourpl = Math.floor(totalmin / 60);
			var minutepl = totalmin % 60;

			// Calculate the next date    
			var nextDay = etanext;
			nextDay.setHours(nextDay.getHours() + hourpl);
			nextDay.setMinutes(nextDay.getMinutes() + minutepl);

			var formattedNextDate5 = formatDate(nextDay);

			if (index != (len - 1)) {
				$scope.rowCollection[index + 1].etb = formattedNextDate5;
			}
			else {
				if (index != (len - 1)) {
					$scope.rowCollection[index].etb = formattedNextDate5;
				}
			}

			//etd time
			var currectetb = formattedNextDate5

			// Split the date and time parts
			var parts = currectetb.split(' ');
			var dateParts = parts[0].split('/');

			// Create a new Date object with the parts in "YYYY-MM-DD" format
			var date = new Date(dateParts[2], dateParts[1] - 1, dateParts[0]);

			// Assuming the time part is in the "hh:mm" format
			var timeParts = parts[1].split(':');
			date.setHours(timeParts[0]);
			date.setMinutes(timeParts[1]);

			// Get the day of the week (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
			var dayOfWeek = date.getDay();

			// Create an array of days of the week
			var daysOfWeek = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];

			// Get the day name using the dayOfWeek value
			var dayName = daysOfWeek[dayOfWeek];

			//$scope.rowCollection[index + 1].ETBWeeks = dayName;
			if ($scope.rowCollection[index + 1]) {
				$scope.rowCollection[index + 1].ETBWeeks = dayName;
			}

			var etbDate = convertStringToDate(currectetb);

			// Convert the hours to hour and minute
			var totalmin = windowhrs * 60;
			var hour = Math.floor(totalmin / 60);
			var minute = totalmin % 60;

			var nextetd = etbDate;
			nextetd.setHours(nextetd.getHours() + hour);
			nextetd.setMinutes(nextetd.getMinutes() + minute);

			var formattedNextDate2 = formatDate(nextetd);

			if (index != (len - 1)) {
				$scope.rowCollection[index + 1].etd = formattedNextDate2;
			}
			else {
				if (index != (len - 1)) {
					$scope.rowCollection[index].etd = formattedNextDate2;
				}
			}
			
			//pilot out time
			var currectetd = formattedNextDate2;
			var etdDate = convertStringToDate(currectetd);

			var nextpilot = etdDate;
			nextpilot.setHours(nextpilot.getHours() + pilotouthrs);

			var formattedNextDate3 = formatDate(nextpilot);
			
			if (index != (len - 1)) {
				$scope.rowCollection[index + 1].pilottimeout = formattedNextDate3;
			}
			else {
				if (index != (len - 1)) {
					$scope.rowCollection[index].pilottimeout = formattedNextDate3;
				}
			}

			if ($scope.rowCollection[index].simulatorPreVoy == "-") {

				var port_stay = timeDifferenceHours + parseFloat($scope.rowCollection[index].pilot_in_hrs) + parseFloat($scope.rowCollection[index].window_hrs);
				$scope.rowCollection[index].portstay = port_stay.toFixed(2);
			}

			if ($scope.rowCollection[index].simulatorPreVoy == "+") {

				var port_stay = timeDifferenceHours + parseFloat($scope.rowCollection[index].pilot_in_hrs) + parseFloat($scope.rowCollection[index].window_hrs);
				$scope.rowCollection[index].portstay = port_stay.toFixed(2);
			}

			var time = distance / vesselminspeed
			var timeDifferenceMilliseconds = etanext - etdDate;
			var timeDifferenceHours = timeDifferenceMilliseconds / (1000 * 60 * 60);

			if ($scope.rowCollection[index].simulatorPreVoy == "-") {

				if (time < timeDifferenceHours) {
					var idletime = (etanext - (etdDate.getTime() + (time) * 60 * 60 * 1000)) / (60 * 60 * 1000)
					idletime = Math.max(0, idletime);

				} else {
					idletime = 0;
				}
				//IF((W15/AB15)<((E16-K15)*24), (E16-(K15+(W15/AB15)/24))*24,0)
				//var idiletime = ((distance / vesselminspeed) < ((nexteta - cureta) * 24)) ? 0 : ((distance / vesselminspeed) - ((nexteta - cureta) * 24))

				$scope.rowCollection[index + 1].idletime = idletime.toFixed(2);
			}
			if ($scope.rowCollection[index].simulatorPreVoy == "+") {

				if (time < timeDifferenceHours) {
					var idletime = (etanext - (etdDate.getTime() + (time) * 60 * 60 * 1000)) / (60 * 60 * 1000)
					idletime = Math.max(0, idletime);

				} else {
					idletime = 0;
				}
				//IF((W15/AB15)<((E16-K15)*24), (E16-(K15+(W15/AB15)/24))*24,0)
				//var idiletime = ((distance / vesselminspeed) < ((nexteta - cureta) * 24)) ? 0 : ((distance / vesselminspeed) - ((nexteta - cureta) * 24))
				if ($scope.rowCollection[index + 1]) {
					$scope.rowCollection[index + 1].idletime = idletime.toFixed(2);
				}
			}
		}

		else {
			logger.logError("Please Select PilotTimeOut(BOSP) Date lesser then ETD Date");
		}

	}
	
	$scope.portstayChanged = function(index) {
		$scope.$watchCollection('rowCollection', function(newRows, oldRows) {
			console.log('Row collection changed');
			console.log('New rows:', newRows);
			console.log('Old rows:', oldRows);

			$scope.totalPortStay1 = 0;
			$scope.totalPortStay2 = 0;
			$scope.check = 0;
			var totalidletime1 = 0;
			var totalidletime2 = 0;
			var totalberthProductivity1 = 0;
			var totalberthProductivity2 = 0;
			$scope.totalWindowshrs1 = 0;
			$scope.totalWindowshrs2 = 0;
			$scope.totalMoves1 = 0;
			$scope.totalMoves2 = 0;
			$scope.isFirstTime = true;
			// You can also iterate through newRows and oldRows to check for changes in specific properties
			for (var i = index; i < newRows.length; i++) {
				/*var windowhrs = parseFloat(newRows[i].window_hrs);*/
				var pilotinhrs = parseFloat(newRows[i].pilot_in_hrs);
				var pilotouthrs = parseFloat(newRows[i].pilot_out_hrs);
				var streaminghrs = parseFloat(newRows[i].streaming_hrs);
				var distance = parseInt(newRows[i].distancetonextport);
				var vesselminspeed = parseInt(newRows[i].vesselsminsp);
				var windowhrs = parseFloat(newRows[i].portstay) - (pilotinhrs + pilotouthrs);

				var currentEtb = newRows[i].etb.toString();

				var etbDate = convertStringToDate(currentEtb);
				
				newRows[i].window_hrs= windowhrs;


				// Convert the hours to hour and minute
				var totalmin = windowhrs * 60;
				var hour = Math.floor(totalmin / 60);
				var minute = totalmin % 60;

				var nextetd = etbDate;
				nextetd.setHours(nextetd.getHours() + hour);
				nextetd.setMinutes(nextetd.getMinutes() + minute);

				var formattedNextDate2 = formatDate(nextetd);

				newRows[i].etd = formattedNextDate2;

				//pilot out time
				var currentetd = newRows[i].etd = formattedNextDate2;

				var etdDate = convertStringToDate(currentetd);

				var nextpilot = etdDate;
				nextpilot.setHours(nextpilot.getHours() + pilotouthrs);

				var formattedNextDate3 = formatDate(nextpilot);

				newRows[i].pilottimeout = formattedNextDate3;

				//nexteta
				var pilotoutt = newRows[i].pilottimeout = formattedNextDate3;

				var curpilotout = convertStringToDate(pilotoutt);

				// Convert the hours to hour and minute
				var totalmin = streaminghrs * 60;
				var hour = Math.floor(totalmin / 60);
				var minute = totalmin % 60;

				var nextpilotout = curpilotout;
				nextpilotout.setHours(nextpilotout.getHours() + hour);
				nextpilotout.setMinutes(nextpilotout.getMinutes() + minute);

				var formattedNextDate4 = formatDate(nextpilotout);

				var len = newRows.length;

				if (i != (len - 1)) {
					let a;
					if (newRows[i + 1].simulatorPreVoy == "-") {
						if (formattedNextDate4 >= newRows[i + 1].dstStartDate && formattedNextDate4 <= newRows[i + 1].dstEndDate) {
							a = newRows[i + 1].dst;
							var hourOffset = parseInt(a);
						} else {
							a = newRows[i + 1].std;
							var hourOffset = parseInt(a);
						}
					}

					if (newRows[i + 1].simulatorPreVoy == "+") {
						if (formattedNextDate4 >= newRows[i + 1].dstStartDate && formattedNextDate4 <= newRows[i + 1].dstEndDate) {
							a = newRows[i + 1].dst;
							var hourOffset = parseInt(a);
						} else {
							a = newRows[i + 1].std;
							var hourOffset = parseInt(a);
						}
					}
					// Parse the formatted date string into a JavaScript Date object
					let dateObject = new Date(
						parseInt(formattedNextDate4.substring(6, 10)),  // Year
						parseInt(formattedNextDate4.substring(3, 5)) - 1,  // Month (subtract 1 as months are zero-based)
						parseInt(formattedNextDate4.substring(0, 2)),  // Day
						parseInt(formattedNextDate4.substring(11, 13)),  // Hours
						parseInt(formattedNextDate4.substring(14, 16))  // Minutes
					);

					if (newRows[i + 1].dst === "+03:00" && newRows[i + 1].std === "+02:00") {
						// First set of calculations
						dateObject.setHours(dateObject.getHours() - 3); // Subtract 3 hours for the DST and an additional 1 hour
						dateObject.setHours(dateObject.getHours() + hourOffset);
					} else if (newRows[i + 1].dst === "+03:00" && newRows[i + 1].std === "+03:00") {
						// Second set of calculations
						if ($scope.isFirstTime) {
							// First time calculations
							dateObject.setHours(dateObject.getHours() - 4); // Subtract 4 hours for the first calculation
							dateObject.setHours(dateObject.getHours() + hourOffset);
							$scope.isFirstTime = false; // Set isFirstTime to false after the first calculation
						} else {
							// Second time calculations
							dateObject.setHours(dateObject.getHours() - 2); // Subtract 3 hours for the second calculation
							dateObject.setHours(dateObject.getHours() + hourOffset);
						}
					} else {
						// Default calculations
						dateObject.setHours(dateObject.getHours() - 4);
						dateObject.setHours(dateObject.getHours() + hourOffset);
					}


					var formattedNextDate4 = formatDate(dateObject);

					newRows[i + 1].eta = formattedNextDate4;
				}
				else {
					if (i != (len - 1)) {
						newRows[i].eta = formattedNextDate4;
					}
				}

				var nexteta = formattedNextDate4;

				var etanext = convertStringToDate(nexteta)

				//ETB take cal
				// Convert the hours to hour and minute
				var totalmin = pilotinhrs * 60;
				var hourpl = Math.floor(totalmin / 60);
				var minutepl = totalmin % 60;

				// Calculate the next date    
				var nextDay = etanext;
				nextDay.setHours(nextDay.getHours() + hourpl);
				nextDay.setMinutes(nextDay.getMinutes() + minutepl);

				var formattedNextDate5 = formatDate(nextDay);

				if (i != (len - 1)) {
					newRows[i + 1].etb = formattedNextDate5;
				}
				else {
					if (i != (len - 1)) {
						newRows[i].etb = formattedNextDate5;
					}
				}

				var currectetb = formattedNextDate5

				// Split the date and time parts
				var parts = currectetb.split(' ');
				var dateParts = parts[0].split('/');

				// Create a new Date object with the parts in "YYYY-MM-DD" format
				var date = new Date(dateParts[2], dateParts[1] - 1, dateParts[0]);

				// Assuming the time part is in the "hh:mm" format
				var timeParts = parts[1].split(':');
				date.setHours(timeParts[0]);
				date.setMinutes(timeParts[1]);

				// Get the day of the week (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
				var dayOfWeek = date.getDay();

				// Create an array of days of the week
				var daysOfWeek = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];

				// Get the day name using the dayOfWeek value
				var dayName = daysOfWeek[dayOfWeek];

				//$scope.rowCollection[index + 1].ETBWeeks = dayName;

				if (newRows[i + 1]) {
					newRows[i + 1].ETBWeeks = dayName;
				}
				
				var etdDate01 = convertStringToDate(currentetd);
				var etbDate01 = convertStringToDate(currentEtb);

				var timeDifferenceMilliseconds1 = etdDate01 - etbDate01;
				var timeDifferenceHours1 = timeDifferenceMilliseconds1 / (1000 * 60 * 60);


				var etanext = convertStringToDate(nexteta)
				var etdDate = convertStringToDate(currentetd);

				//ideletime
				var time = distance / vesselminspeed
				var timeDifferenceMilliseconds = etanext - etdDate;
				var timeDifferenceHours = timeDifferenceMilliseconds / (1000 * 60 * 60);

				if (newRows[i].simulatorPreVoy == "-") {

					if (time < timeDifferenceHours) {
						var idletime = (etanext - (etdDate.getTime() + (time) * 60 * 60 * 1000)) / (60 * 60 * 1000)
						idletime = Math.max(0, idletime);

					} else {
						idletime = 0;
					}
					//IF((W15/AB15)<((E16-K15)*24), (E16-(K15+(W15/AB15)/24))*24,0)
					//var idiletime = ((distance / vesselminspeed) < ((nexteta - cureta) * 24)) ? 0 : ((distance / vesselminspeed) - ((nexteta - cureta) * 24))

					newRows[i + 1].idletime = idletime.toFixed(2);
				}
				if (newRows[i].simulatorPreVoy == "+") {

					if (time < timeDifferenceHours) {
						var idletime = (etanext - (etdDate.getTime() + (time) * 60 * 60 * 1000)) / (60 * 60 * 1000)
						idletime = Math.max(0, idletime);

					} else {
						idletime = 0;
					}
					//IF((W15/AB15)<((E16-K15)*24), (E16-(K15+(W15/AB15)/24))*24,0)
					//var idiletime = ((distance / vesselminspeed) < ((nexteta - cureta) * 24)) ? 0 : ((distance / vesselminspeed) - ((nexteta - cureta) * 24))
					if (newRows[i + 1]) {
						newRows[i + 1].idletime = idletime.toFixed(2);
					}
				}
				if (newRows[i].simulatorPreVoy == "-") {
					var BerthProductivity = newRows[i].moves / timeDifferenceHours1;
					newRows[i].berthProductivity = BerthProductivity.toFixed(2);
				}
				if (newRows[i].simulatorPreVoy == "+") {
					var BerthProductivity = newRows[i].moves / timeDifferenceHours1;
					newRows[i].berthProductivity = BerthProductivity.toFixed(2);
				}
			}
			
			for (var i = 0; i < newRows.length; i++) {
				if (newRows[i].simulatorPreVoy === "-") {
					$scope.totalWindowshrs1 += parseFloat(newRows[i].window_hrs);
					totalidletime1 += parseFloat(newRows[i].idletime);
					$scope.totalPortStay1 += parseFloat(newRows[i].portstay);
					$scope.totalMoves1 += parseFloat(newRows[i].moves);
				} else if (newRows[i].simulatorPreVoy === "+") {
					$scope.totalWindowshrs2 += parseFloat(newRows[i].window_hrs);
					totalidletime2 += parseFloat(newRows[i].idletime);
					$scope.totalPortStay2 += parseFloat(newRows[i].portstay);
					$scope.totalMoves2 += parseFloat(newRows[i].moves);
				}
			}			
			
			totalberthProductivity1  = $scope.totalMoves1/$scope.totalWindowshrs1 ;
			totalberthProductivity2  = $scope.totalMoves2/$scope.totalWindowshrs2 ;
			
			$scope.vesselPerf.totalberth1 = totalberthProductivity1.toFixed(2);
			$scope.vesselPerf.totalideltime1 = totalidletime1.toFixed(2);
			$scope.vesselPerf.totalPortStay1 = $scope.totalPortStay1.toFixed(2);
			
			$scope.vesselPerf.totalberth2 = totalberthProductivity2.toFixed(2);
			$scope.vesselPerf.totalideltime2 = totalidletime2.toFixed(2);
			$scope.vesselPerf.totalPortStay2 = $scope.totalPortStay2.toFixed(2);
			
		});
	}
	
	$scope.berthProductivityChanged = function(index) {
		$scope.$watchCollection('rowCollection', function(newRows, oldRows) {
			console.log('Row collection changed');
			console.log('New rows:', newRows);
			console.log('Old rows:', oldRows);

			$scope.totalPortStay1 = 0;
			$scope.totalPortStay2 = 0;
			$scope.check = 0;
			var totalidletime1 = 0;
			var totalidletime2 = 0;
			$scope.totalberthProductivity1 = 0;
			$scope.totalberthProductivity2 = 0;
			$scope.totalWindowshrs1 = 0;
			$scope.totalWindowshrs2 = 0;
			$scope.totalMoves1 = 0;
			$scope.totalMoves2 = 0;
			$scope.isFirstTime = true;
			for (var i = index; i < newRows.length; i++) {
				var Moves = parseFloat(newRows[i].moves);
				var Bmph = parseFloat(newRows[i].berthProductivity);

				var Windows_hrs = Moves / Bmph;
				newRows[i].window_hrs = Windows_hrs.toFixed(2);

				/*var windowhrs = parseFloat(newRows[i].window_hrs);*/
				var pilotinhrs = parseFloat(newRows[i].pilot_in_hrs);
				var pilotouthrs = parseFloat(newRows[i].pilot_out_hrs);
				var streaminghrs = parseFloat(newRows[i].streaming_hrs);
				var distance = parseInt(newRows[i].distancetonextport);
				var vesselminspeed = parseInt(newRows[i].vesselsminsp);
				var windowhrs = parseInt(newRows[i].window_hrs);

				var currentEtb = newRows[i].etb.toString();

				var etbDate = convertStringToDate(currentEtb);

				// Convert the hours to hour and minute
				var totalmin = windowhrs * 60;
				var hour = Math.floor(totalmin / 60);
				var minute = totalmin % 60;

				var nextetd = etbDate;
				nextetd.setHours(nextetd.getHours() + hour);
				nextetd.setMinutes(nextetd.getMinutes() + minute);

				var formattedNextDate2 = formatDate(nextetd);

				newRows[i].etd = formattedNextDate2;

				//pilot out time
				var currentetd = newRows[i].etd = formattedNextDate2;

				var etdDate = convertStringToDate(currentetd);

				var nextpilot = etdDate;
				nextpilot.setHours(nextpilot.getHours() + pilotouthrs);

				var formattedNextDate3 = formatDate(nextpilot);

				newRows[i].pilottimeout = formattedNextDate3;

				//nexteta
				var pilotoutt = newRows[i].pilottimeout = formattedNextDate3;

				var curpilotout = convertStringToDate(pilotoutt);

				// Convert the hours to hour and minute
				var totalmin = streaminghrs * 60;
				var hour = Math.floor(totalmin / 60);
				var minute = totalmin % 60;

				var nextpilotout = curpilotout;
				nextpilotout.setHours(nextpilotout.getHours() + hour);
				nextpilotout.setMinutes(nextpilotout.getMinutes() + minute);

				var formattedNextDate4 = formatDate(nextpilotout);

				var len = newRows.length;

				if (i != (len - 1)) {
					let a;
					if (newRows[i + 1].simulatorPreVoy == "-") {
						if (formattedNextDate4 >= newRows[i + 1].dstStartDate && formattedNextDate4 <= newRows[i + 1].dstEndDate) {
							a = newRows[i + 1].dst;
							var hourOffset = parseInt(a);
						} else {
							a = newRows[i + 1].std;
							var hourOffset = parseInt(a);
						}
					}

					if (newRows[i + 1].simulatorPreVoy == "+") {
						if (formattedNextDate4 >= newRows[i + 1].dstStartDate && formattedNextDate4 <= newRows[i + 1].dstEndDate) {
							a = newRows[i + 1].dst;
							var hourOffset = parseInt(a);
						} else {
							a = newRows[i + 1].std;
							var hourOffset = parseInt(a);
						}
					}
					// Parse the formatted date string into a JavaScript Date object
					let dateObject = new Date(
						parseInt(formattedNextDate4.substring(6, 10)),  // Year
						parseInt(formattedNextDate4.substring(3, 5)) - 1,  // Month (subtract 1 as months are zero-based)
						parseInt(formattedNextDate4.substring(0, 2)),  // Day
						parseInt(formattedNextDate4.substring(11, 13)),  // Hours
						parseInt(formattedNextDate4.substring(14, 16))  // Minutes
					);

					if (newRows[i + 1].dst === "+03:00" && newRows[i + 1].std === "+02:00") {
						// First set of calculations
						dateObject.setHours(dateObject.getHours() - 3); // Subtract 3 hours for the DST and an additional 1 hour
						dateObject.setHours(dateObject.getHours() + hourOffset);
					} else if (newRows[i + 1].dst === "+03:00" && newRows[i + 1].std === "+03:00") {
						// Second set of calculations
						if ($scope.isFirstTime) {
							// First time calculations
							dateObject.setHours(dateObject.getHours() - 4); // Subtract 4 hours for the first calculation
							dateObject.setHours(dateObject.getHours() + hourOffset);
							$scope.isFirstTime = false; // Set isFirstTime to false after the first calculation
						} else {
							// Second time calculations
							dateObject.setHours(dateObject.getHours() - 2); // Subtract 3 hours for the second calculation
							dateObject.setHours(dateObject.getHours() + hourOffset);
						}
					} else {
						// Default calculations
						dateObject.setHours(dateObject.getHours() - 4);
						dateObject.setHours(dateObject.getHours() + hourOffset);
					}


					var formattedNextDate4 = formatDate(dateObject);

					newRows[i + 1].eta = formattedNextDate4;
				}
				else {
					if (i != (len - 1)) {
						newRows[i].eta = formattedNextDate4;
					}
				}

				var nexteta = formattedNextDate4;

				var etanext = convertStringToDate(nexteta)

				//ETB take cal
				// Convert the hours to hour and minute
				var totalmin = pilotinhrs * 60;
				var hourpl = Math.floor(totalmin / 60);
				var minutepl = totalmin % 60;

				// Calculate the next date    
				var nextDay = etanext;
				nextDay.setHours(nextDay.getHours() + hourpl);
				nextDay.setMinutes(nextDay.getMinutes() + minutepl);

				var formattedNextDate5 = formatDate(nextDay);

				if (i != (len - 1)) {
					newRows[i + 1].etb = formattedNextDate5;
				}
				else {
					if (i != (len - 1)) {
						newRows[i].etb = formattedNextDate5;
					}
				}

				var currectetb = formattedNextDate5

				// Split the date and time parts
				var parts = currectetb.split(' ');
				var dateParts = parts[0].split('/');

				// Create a new Date object with the parts in "YYYY-MM-DD" format
				var date = new Date(dateParts[2], dateParts[1] - 1, dateParts[0]);

				// Assuming the time part is in the "hh:mm" format
				var timeParts = parts[1].split(':');
				date.setHours(timeParts[0]);
				date.setMinutes(timeParts[1]);

				// Get the day of the week (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
				var dayOfWeek = date.getDay();

				// Create an array of days of the week
				var daysOfWeek = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];

				// Get the day name using the dayOfWeek value
				var dayName = daysOfWeek[dayOfWeek];

				//$scope.rowCollection[index + 1].ETBWeeks = dayName;

				if (newRows[i + 1]) {
					newRows[i + 1].ETBWeeks = dayName;
				}

				var etdDate01 = convertStringToDate(currentetd);
				var etbDate01 = convertStringToDate(currentEtb);

				var timeDifferenceMilliseconds1 = etdDate01 - etbDate01;
				var timeDifferenceHours1 = timeDifferenceMilliseconds1 / (1000 * 60 * 60);

				var etanext = convertStringToDate(nexteta)
				var etdDate = convertStringToDate(currentetd);

				//ideletime
				var time = distance / vesselminspeed
				var timeDifferenceMilliseconds = etanext - etdDate;
				var timeDifferenceHours = timeDifferenceMilliseconds / (1000 * 60 * 60);

				if (newRows[i].simulatorPreVoy == "-") {

					if (time < timeDifferenceHours) {
						var idletime = (etanext - (etdDate.getTime() + (time) * 60 * 60 * 1000)) / (60 * 60 * 1000)
						idletime = Math.max(0, idletime);

					} else {
						idletime = 0;
					}
					//IF((W15/AB15)<((E16-K15)*24), (E16-(K15+(W15/AB15)/24))*24,0)
					//var idiletime = ((distance / vesselminspeed) < ((nexteta - cureta) * 24)) ? 0 : ((distance / vesselminspeed) - ((nexteta - cureta) * 24))

					newRows[i + 1].idletime = idletime.toFixed(2);
				}
				if (newRows[i].simulatorPreVoy == "+") {

					if (time < timeDifferenceHours) {
						var idletime = (etanext - (etdDate.getTime() + (time) * 60 * 60 * 1000)) / (60 * 60 * 1000)
						idletime = Math.max(0, idletime);

					} else {
						idletime = 0;
					}
					//IF((W15/AB15)<((E16-K15)*24), (E16-(K15+(W15/AB15)/24))*24,0)
					//var idiletime = ((distance / vesselminspeed) < ((nexteta - cureta) * 24)) ? 0 : ((distance / vesselminspeed) - ((nexteta - cureta) * 24))
					if (newRows[i + 1]) {
						newRows[i + 1].idletime = idletime.toFixed(2);
					}
				}
				if (newRows[i].simulatorPreVoy == "-") {
					var port_stay = timeDifferenceHours1 + parseFloat(newRows[i].pilot_in_hrs) + parseFloat(newRows[i].pilot_out_hrs);
					newRows[i].portstay = port_stay.toFixed(2);
				}
				if (newRows[i].simulatorPreVoy == "+") {
					var port_stay = timeDifferenceHours1 + parseFloat(newRows[i].pilot_in_hrs) + parseFloat(newRows[i].pilot_out_hrs);
					newRows[i].portstay = port_stay.toFixed(2);
				}
			}

			for (var i = 0; i < newRows.length; i++) {
				if (newRows[i].simulatorPreVoy === "-") {
					//$scope.totalberthProductivity1 += parseFloat(newRows[i].berthProductivity);
					$scope.totalPortStay1 += parseFloat(newRows[i].portstay);
					$scope.totalWindowshrs1 += parseFloat(newRows[i].window_hrs);
					totalidletime1 += parseFloat(newRows[i].idletime);
					$scope.totalMoves1 += parseFloat(newRows[i].moves);
				} else if (newRows[i].simulatorPreVoy === "+") {
					//$scope.totalberthProductivity2 += parseFloat(newRows[i].berthProductivity);
					$scope.totalPortStay2 += parseFloat(newRows[i].portstay);
					$scope.totalWindowshrs2 += parseFloat(newRows[i].window_hrs);
					totalidletime2 += parseFloat(newRows[i].idletime);
					$scope.totalMoves2 += parseFloat(newRows[i].moves);
				}
			}

			var totalberthProductivity1 = $scope.totalMoves1 / $scope.totalWindowshrs1;
			var totalberthProductivity2 = $scope.totalMoves2 / $scope.totalWindowshrs2;

			$scope.vesselPerf.totalberth1 = totalberthProductivity1.toFixed(2);
			$scope.vesselPerf.totalideltime1 = totalidletime1.toFixed(2);
			$scope.vesselPerf.totalPortStay1 = $scope.totalPortStay1.toFixed(2);

			$scope.vesselPerf.totalberth2 = totalberthProductivity2.toFixed(2);
			$scope.vesselPerf.totalideltime2 = totalidletime2.toFixed(2);
			$scope.vesselPerf.totalPortStay2 = $scope.totalPortStay2.toFixed(2);

			if ($scope.rowCollection[index].simulatorPreVoy == "-") {
				$scope.vesselPerf.totalberth1 = totalberthProductivity1.toFixed(2);
			}
			if ($scope.rowCollection[index].simulatorPreVoy == "+") {
				$scope.vesselPerf.totalberth2 = totalberthProductivity2.toFixed(2);
			}

		});
	}
	
	$scope.distancetonextportChanged= function(index) {
		$scope.$watchCollection('rowCollection', function(newRows, oldRows) {
			console.log('Row collection changed');
			console.log('New rows:', newRows);
			console.log('Old rows:', oldRows);
			$scope.totalbuffertime1 = 0;
			$scope.totalbuffertime2 = 0;
			$scope.totaldistance1 = 0;
			$scope.totaldistance2 = 0;
			for (var i = 0; i < newRows.length; i++) {
				var distance = parseInt(newRows[i].distancetonextport);
				var vesselminspeed = parseInt(newRows[i].vesselsminsp);
				var vesselmaxspeed = parseInt(newRows[i].vesselsmaxsp);
				
				var buffertime = (distance/vesselminspeed) - (distance/vesselmaxspeed);
				
				var pilotoutt = newRows[i].pilottimeout.toString();
				var curpilotout = convertStringToDate(pilotoutt);
				if (newRows[i + 1]) {
					var Nexteta = newRows[i+1].eta.toString();
					var curNexteta = convertStringToDate(Nexteta);
				}
				
				var timeDifferenceMilliseconds = curNexteta - curpilotout;
				var timeDifferenceHours = timeDifferenceMilliseconds / (1000 * 60 * 60);
				var plan = distance / timeDifferenceHours;
				if(index == i){
					newRows[i].plannedport = plan.toFixed(2);
				}
				
				newRows[i].buffertime = buffertime.toFixed(2);
					if (newRows[i].simulatorPreVoy == "-") {
						
						$scope.totalbuffertime1 += parseFloat(newRows[i].buffertime);
						$scope.vesselPerf.totalbuffertime1 = $scope.totalbuffertime1.toFixed(2);
						$scope.totaldistance1 += parseFloat(newRows[i].distancetonextport);
						$scope.vesselPerf.totaldistance1 = $scope.totaldistance1.toFixed(2);
						}
					if (newRows[i].simulatorPreVoy == "+") {
						
						$scope.totalbuffertime2 += parseFloat(newRows[i].buffertime);
						$scope.vesselPerf.totalbuffertime2 = $scope.totalbuffertime2.toFixed(2);
						$scope.totaldistance2 += parseFloat(newRows[i].distancetonextport);
						$scope.vesselPerf.totaldistance2 = $scope.totaldistance2.toFixed(2);
						}	
						
				}
				$scope.planChanged1(index);
			});
		}

	$scope.dateChanged2 = function(index) {
		$scope.$watchCollection('rowCollection', function(newRows, oldRows) {
			console.log('Row collection changed');
			console.log('New rows:', newRows);
			console.log('Old rows:', oldRows);

			var totalmoves1 = 0;
			var totalmoves2 = 0;
			var totalberthProductivity1 = 0;
			var totalberthProductivity2 = 0;
			$scope.totalWindowshrs1 = 0;
			$scope.totalWindowshrs2 = 0;
			// You can also iterate through newRows and oldRows to check for changes in specific properties
			for (var i = 0; i < newRows.length; i++) {
				/*var windowhrs = parseFloat(newRows[i].window_hrs);*/
				var windowHrs = newRows[i].window_hrs;
				var moves = newRows[i].moves;

				if (newRows[i].simulatorPreVoy == "-") {
					var tot = parseFloat(newRows[i].moves);
					totalmoves1 += tot;
					var BerthProductivity = moves / windowHrs;
					newRows[i].berthProductivity = BerthProductivity.toFixed(2);
					$scope.totalWindowshrs1 += parseFloat(newRows[i].window_hrs);
				}

				if (newRows[i].simulatorPreVoy == "+") {
					var tot = parseFloat(newRows[i].moves);
					totalmoves2 += tot;
					var BerthProductivity = moves / windowHrs;
					newRows[i].berthProductivity = BerthProductivity.toFixed(2);
					$scope.totalWindowshrs2 += parseFloat(newRows[i].window_hrs);
				}
			}

			totalberthProductivity1 = totalmoves1 / $scope.totalWindowshrs1;
			totalberthProductivity2 = totalmoves2 / $scope.totalWindowshrs2;

			$scope.vesselPerf.totalmoves1 = totalmoves1.toFixed(2);
			$scope.vesselPerf.totalberth1 = totalberthProductivity1.toFixed(2);

			$scope.vesselPerf.totalmoves2 = totalmoves2.toFixed(2);
			$scope.vesselPerf.totalberth2 = totalberthProductivity2.toFixed(2);
		});
	}
	
	$scope.dateChanged3 = function(index) {
		$scope.planChanged1(index);
	}
	

	$scope.planChanged1 = function(index) {
		$scope.$watchCollection('rowCollection', function(newRows, oldRows) {
			console.log('Row collection changed');
			console.log('New rows:', newRows);
			console.log('Old rows:', oldRows);

			$scope.check = 0;
			var min = parseInt(newRows[0].vesselsminsp);
			var max = parseInt(newRows[0].vesselsmaxsp);
			$scope.isFirstTime = true;
			//var oldplan = $scope.tempList[index].plannedport;
			for (var i = index; i < newRows.length; i++) {
				var tot = 0;
				var tot2 = 0;

				if (index == i) {
					if (newRows[i].simulatorPreVoy == "-") {
						if (parseFloat(newRows[i].plannedport) >= parseFloat(newRows[0].vesselsminsp) && parseFloat(newRows[i].plannedport) <= parseFloat(newRows[0].vesselsmaxsp)) {
							tot = parseFloat(newRows[i].plannedport);
						} else {
							logger.logWarning("Invalid plannedport range for item " + min + " between " + max + "..!");
							/*if(newRows[i].plannedport < parseFloat(newRows[0].vesselsminsp)){
								newRows[i].plannedport=oldplan;
							}else{
								newRows[i].plannedport=max;
							}*/

							/*var validCount = 0;
							var validCount0 = 0;
							angular.forEach($scope.tempList, function(row) {
								if (row.simulatorPreVoy === "-") {
									totalPlannedport1 += parseFloat(row.plannedport);
									validCount0++;
								} else if (row.simulatorPreVoy === "+") {
									totalPlannedport2 += parseFloat(row.plannedport);
									validCount++;
								}
							})
							if (newRows[i].simulatorPreVoy === "-") {
									var averagePlannedport1 = (totalPlannedport1 / validCount0).toFixed(2);
									$scope.vesselPerf.totalPlannedport1 = averagePlannedport1
								} else if (newRows[i].simulatorPreVoy === "+") {
									var averagePlannedport2 = (totalPlannedport2 / validCount).toFixed(2);
									$scope.vesselPerf.totalPlannedport2 = averagePlannedport2
								}*/
							break;
						}
					}
					if (newRows[i].simulatorPreVoy == "+") {
						if (parseFloat(newRows[i].plannedport) >= parseFloat(newRows[0].vesselsminsp) && parseFloat(newRows[i].plannedport) <= parseFloat(newRows[0].vesselsmaxsp)) {
							tot2 = parseFloat(newRows[i].plannedport);
						}
						else {
							logger.logWarning("Invalid plannedport range for item " + min + " between " + max + "..!");
							/*if(newRows[i].plannedport < parseFloat(newRows[0].vesselsminsp)){
								newRows[i].plannedport=oldplan;
							}else{
								newRows[i].plannedport=max;
							}*/

							/*var validCount = 0;
							var validCount0 = 0;
							angular.forEach($scope.tempList, function(row) {
								if (row.simulatorPreVoy === "-") {
									totalPlannedport1 += parseFloat(row.plannedport);
									validCount0++;
								} else if (row.simulatorPreVoy === "+") {
									totalPlannedport2 += parseFloat(row.plannedport);
									validCount++;
								}
							})
							if (newRows[i].simulatorPreVoy === "-") {
									var averagePlannedport1 = (totalPlannedport1 / validCount0).toFixed(2);
									$scope.vesselPerf.totalPlannedport1 = averagePlannedport1
								} else if (newRows[i].simulatorPreVoy === "+") {
									var averagePlannedport2 = (totalPlannedport2 / validCount).toFixed(2);
									$scope.vesselPerf.totalPlannedport2 = averagePlannedport2
								}*/
							break;
						}
					}
				}
				/*	if (newRows[i].simulatorPreVoy == "-") {
						tot = parseFloat(newRows[i].plannedport);
						totalPlannedport1 += tot;
						validCount0++;
					}
					if (newRows[i].simulatorPreVoy == "+") {
						tot2 = parseFloat(newRows[i].plannedport);
						totalPlannedport2 += tot2;
						validCount++;
					}*/
			}

			if ($scope.getvesselconsumption[index]) {
				var plannedfuel = 0;
				//var totalproformafue1=0;
				for (var j = 0; j < $scope.getvesselconsumption.length; j++) {
					var speed = parseFloat($scope.getvesselconsumption[j].speed);
					var mainengcons = parseFloat($scope.getvesselconsumption[j].main_eng_cons);
					var distance = parseInt(newRows[index].distancetonextport);
					var plannedspeed = parseFloat(newRows[index].plannedport);
					newRows[index].plannedfuel = 0;
					console.log(speed + "-" + plannedspeed)
					if (speed >= plannedspeed) {
						var streaming_hrs = distance / plannedspeed;
						var plannedfuel = (mainengcons * streaming_hrs) / 24;
						newRows[index].plannedfuel = plannedfuel.toFixed(2);
						//var tot1 = parseFloat(newRows[index].plannedport);
						$scope.totalpromofa(newRows);
						break;
					}
				}

				if (plannedfuel == 0) {
					for (var j = $scope.getvesselconsumption.length - 1; j < $scope.getvesselconsumption.length; j--) {
						var speed = parseFloat($scope.getvesselconsumption[j].speed);
						var mainengcons = parseFloat($scope.getvesselconsumption[j].main_eng_cons);
						var plannedspeed = parseFloat(newRows[index].plannedport);
						newRows[index].plannedfuel = 0;
						console.log(speed + "-" + plannedspeed)
						if (speed <= plannedspeed) {
							var streaming_hrs = distance / plannedspeed;
							var plannedfuel = (mainengcons * streaming_hrs) / 24;
							newRows[index].plannedfuel = plannedfuel.toFixed(2);
							//    var tot1 = parseFloat(newRows[index].plannedport);
							$scope.totalpromofa(newRows);
							break;
						}
					}
				}

			}

			/*if ($scope.rowCollection[index].simulatorPreVoy == "-") {
				var averagePlannedport1 = (totalPlannedport1 / validCount0).toFixed(2);
				$scope.vesselPerf.totalPlannedport1 = averagePlannedport1;
			}
			if ($scope.rowCollection[index].simulatorPreVoy == "+") {
				var averagePlannedport2 = (totalPlannedport2 / validCount).toFixed(2);
				$scope.vesselPerf.totalPlannedport2 = averagePlannedport2;
			}*/


			// You can also iterate through newRows and oldRows to check for changes in specific properties

			for (var i = index; i < newRows.length; i++) {

				var distance = parseInt(newRows[i].distancetonextport);

				var pilotinhrs = 0;
				var windowhrs = 0;
				var pilotouthrs = 0;

				var len = newRows.length;

				if (i != (len - 1)) {
					pilotinhrs = parseFloat(newRows[i + 1].pilot_in_hrs);
				} else {
					pilotinhrs = parseFloat(newRows[i].pilot_in_hrs);
				}

				if (i != (len - 1)) {
					windowhrs = parseFloat(newRows[i + 1].window_hrs);
				} else {
					windowhrs = parseFloat(newRows[i].window_hrs);
				}

				if (i != (len - 1)) {
					pilotouthrs = parseFloat(newRows[i + 1].pilot_out_hrs);
				} else {
					pilotouthrs = parseFloat(newRows[i].pilot_out_hrs);
				}

				var vesselminspeed = parseInt(newRows[0].vesselsminsp);

				var pilotoutt = newRows[i].pilottimeout.toString();
				var curpilotout = convertStringToDate(pilotoutt);


				var streaming_hrs = distance / newRows[i].plannedport;
				newRows[i].streaming_hrs = streaming_hrs;
				//streaming_hrs calculation 
				var totalmin = streaming_hrs * 60;
				var hour = Math.floor(totalmin / 60);
				var minute = totalmin % 60;

				var nextpilotout = curpilotout;
				nextpilotout.setHours(nextpilotout.getHours() + hour);
				nextpilotout.setMinutes(nextpilotout.getMinutes() + minute);

				var formattedNextDate4 = formatDate(nextpilotout);

				if (i != (len - 1)) {
					let a;
					if (newRows[i + 1].simulatorPreVoy == "-") {
						if (formattedNextDate4 >= newRows[i + 1].dstStartDate && formattedNextDate4 <= newRows[i + 1].dstEndDate) {
							a = newRows[i + 1].dst;
							var hourOffset = parseInt(a);
						} else {
							a = newRows[i + 1].std;
							var hourOffset = parseInt(a);
						}
					}
					if (newRows[i + 1].simulatorPreVoy == "+") {
						if (formattedNextDate4 >= newRows[i + 1].dstStartDate && formattedNextDate4 <= newRows[i + 1].dstEndDate) {
							a = newRows[i + 1].dst;
							var hourOffset = parseInt(a);
						} else {
							a = newRows[i + 1].std;
							var hourOffset = parseInt(a);
						}
					}
					// Parse the formatted date string into a JavaScript Date object
					let dateObject = new Date(
						parseInt(formattedNextDate4.substring(6, 10)),  // Year
						parseInt(formattedNextDate4.substring(3, 5)) - 1,  // Month (subtract 1 as months are zero-based)
						parseInt(formattedNextDate4.substring(0, 2)),  // Day
						parseInt(formattedNextDate4.substring(11, 13)),  // Hours
						parseInt(formattedNextDate4.substring(14, 16))  // Minutes
					);

					if (newRows[i + 1].dst === "+03:00" && newRows[i + 1].std === "+02:00") {
						// First set of calculations
						dateObject.setHours(dateObject.getHours() - 3); // Subtract 3 hours for the DST and an additional 1 hour
						dateObject.setHours(dateObject.getHours() + hourOffset);
					} else if (newRows[i + 1].dst === "+03:00" && newRows[i + 1].std === "+03:00") {
						// Second set of calculations
						if ($scope.isFirstTime) {
							// First time calculations
							dateObject.setHours(dateObject.getHours() - 4); // Subtract 4 hours for the first calculation
							dateObject.setHours(dateObject.getHours() + hourOffset);
							$scope.isFirstTime = false; // Set isFirstTime to false after the first calculation
						} else {
							// Second time calculations
							dateObject.setHours(dateObject.getHours() - 2); // Subtract 3 hours for the second calculation
							dateObject.setHours(dateObject.getHours() + hourOffset);
						}
					} else {
						// Default calculations
						dateObject.setHours(dateObject.getHours() - 4);
						dateObject.setHours(dateObject.getHours() + hourOffset);
					}


					var formattedNextDate4 = formatDate(dateObject);
					newRows[i + 1].eta = formattedNextDate4;
				}
				else {
					if (i != (len - 1)) {
						newRows[i].eta = formattedNextDate4;
					}
				}

				var nexteta = formattedNextDate4;

				var etanext = convertStringToDate(nexteta)

				//ETB take cal
				// Convert the hours to hour and minute
				var totalmin = pilotinhrs * 60;
				var hourpl = Math.floor(totalmin / 60);
				var minutepl = totalmin % 60;

				// Calculate the next date    
				var nextDay = etanext;
				nextDay.setHours(nextDay.getHours() + hourpl);
				nextDay.setMinutes(nextDay.getMinutes() + minutepl);

				var formattedNextDate5 = formatDate(nextDay);

				if (i != (len - 1)) {
					newRows[i + 1].etb = formattedNextDate5;
				}
				else {
					if (i != (len - 1)) {
						newRows[i].etb = formattedNextDate5;
					}
				}

				var currectetb = formattedNextDate5

				// Split the date and time parts
				var parts = currectetb.split(' ');
				var dateParts = parts[0].split('/');

				// Create a new Date object with the parts in "YYYY-MM-DD" format
				var date = new Date(dateParts[2], dateParts[1] - 1, dateParts[0]);

				// Assuming the time part is in the "hh:mm" format
				var timeParts = parts[1].split(':');
				date.setHours(timeParts[0]);
				date.setMinutes(timeParts[1]);

				// Get the day of the week (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
				var dayOfWeek = date.getDay();

				// Create an array of days of the week
				var daysOfWeek = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];

				// Get the day name using the dayOfWeek value
				var dayName = daysOfWeek[dayOfWeek];

				if (newRows[i + 1]) {
					newRows[i + 1].ETBWeeks = dayName;
				}

				var etbDate = convertStringToDate(currectetb);

				// Convert the hours to hour and minute
				var totalmin = windowhrs * 60;
				var hour = Math.floor(totalmin / 60);
				var minute = totalmin % 60;

				var nextetd = etbDate;
				nextetd.setHours(nextetd.getHours() + hour);
				nextetd.setMinutes(nextetd.getMinutes() + minute);

				var formattedNextDate2 = formatDate(nextetd);

				if (i != (len - 1)) {
					newRows[i + 1].etd = formattedNextDate2;
				}
				else {
					if (i != (len - 1)) {
						newRows[i].etd = formattedNextDate2;
					}
				}
				if (i != (len - 1)) {
					var currentetd1 = newRows[i].etd;
				}
				else {
					if (i != (len - 1)) {
						var currentetd1 = newRows[i + 1].etd;
					}

				}

				//pilot out time
				var currentetd = formattedNextDate2;
				var etdDate1 = convertStringToDate(currentetd1);

				var etdDate = convertStringToDate(currentetd);

				var nextpilot = etdDate;
				nextpilot.setHours(nextpilot.getHours() + pilotouthrs);

				var formattedNextDate3 = formatDate(nextpilot);

				if (i != (len - 1)) {
					newRows[i + 1].pilottimeout = formattedNextDate3;
				}
				else {
					if (i != (len - 1)) {
						newRows[i].pilottimeout = formattedNextDate3;
					}

				}
				//ideletime
				var time = distance / vesselminspeed
				var timeDifferenceMilliseconds = etanext - etdDate1;
				var timeDifferenceHours = timeDifferenceMilliseconds / (1000 * 60 * 60);

				if (newRows[i].simulatorPreVoy == "-") {
					if (time < timeDifferenceHours) {
						idletime = (etanext - (etdDate1.getTime() + (time) * 60 * 60 * 1000)) / (60 * 60 * 1000);
					} else {
						idletime = 0;
					}

					newRows[i + 1].idletime = idletime.toFixed(2);
				}

				if (newRows[i].simulatorPreVoy == "+") {
					if (time < timeDifferenceHours) {
						idletime = (etanext - (etdDate1.getTime() + (time) * 60 * 60 * 1000)) / (60 * 60 * 1000);
					} else {
						idletime = 0;
					}
					if (newRows[i + 1]) {
						newRows[i + 1].idletime = idletime.toFixed(2);
					}

				}
			}
			
			var totalPlannedport1 = 0;
			var totalPlannedport2 = 0;
			var totalidletime1 = 0;
			var totalidletime2 = 0;
			var validCount = 0;
			var validCount0 = 0;
			for (var i = 0; i < newRows.length; i++) {
				if (newRows[i].simulatorPreVoy === "-") {
					totalPlannedport1 += parseFloat(newRows[i].plannedport);
					validCount0++;
					totalidletime1 += parseFloat(newRows[i].idletime);
				} else if (newRows[i].simulatorPreVoy === "+") {
					totalPlannedport2 += parseFloat(newRows[i].plannedport);
					validCount++;
					totalidletime2 += parseFloat(newRows[i].idletime);	
				}
			}

				var averagePlannedport1 = (totalPlannedport1 / validCount0).toFixed(2);
				$scope.vesselPerf.totalPlannedport1 = averagePlannedport1
				$scope.vesselPerf.totalideltime1 = totalidletime1.toFixed(2);

				var averagePlannedport2 = (totalPlannedport2 / validCount).toFixed(2);
				$scope.vesselPerf.totalPlannedport2 = averagePlannedport2
				$scope.vesselPerf.totalideltime2 = totalidletime2.toFixed(2);
		});
	}

	/*$scope.totalpromofa = function(newRows) {
		var a = 0;
		var b = 0;
		var b1 = 0;
		var totalestimatedfuelcost1 = 0;
		var totalestimatedfuelcost2 = 0;
		angular.forEach(newRows, function(row, index) {
			if (newRows[index].simulatorPreVoy == "-") {
				b =  parseFloat(row.proformafuel) - parseFloat(row.plannedfuel);
				newRows[index].estimatedadditional = b.toFixed(2);
				var estimatedfuelcost = $scope.vesselPerf.fuelPrice * newRows[index].estimatedadditional;
				newRows[index].estimatedfuelcost = estimatedfuelcost.toFixed(2)
				b1 = b1 + parseFloat(row.estimatedadditional);
				a = a + parseFloat(row.plannedfuel);
				totalestimatedfuelcost1 = totalestimatedfuelcost1 + estimatedfuelcost;
			}
			if (newRows[index].simulatorPreVoy == "+") {
				b =  parseFloat(row.proformafuel) - parseFloat(row.plannedfuel);
				newRows[index].estimatedadditional = b.toFixed(2);
				var estimatedfuelcost = $scope.vesselPerf.fuelPrice * newRows[index].estimatedadditional;
				newRows[index].estimatedfuelcost = estimatedfuelcost.toFixed(2)
				b1 = b1 + parseFloat(row.estimatedadditional);
				a = a + parseFloat(row.plannedfuel);
				totalestimatedfuelcost2 = totalestimatedfuelcost2 + estimatedfuelcost;
			}
		});
		if (newRows[index].simulatorPreVoy == "-") {
		$scope.vesselPerf.totalPlannedfuel1 = a.toFixed(2);
		$scope.vesselPerf.totalEstimatedadditional1 = b1.toFixed(2);
		$scope.vesselPerf.totalestimatedfuelcost1 = totalestimatedfuelcost1.toFixed(2);
		}
		if (newRows[index].simulatorPreVoy == "+") {
		$scope.vesselPerf.totalPlannedfuel2 = a.toFixed(2);
		$scope.vesselPerf.totalEstimatedadditional2 = b1.toFixed(2);
		$scope.vesselPerf.totalestimatedfuelcost2 = totalestimatedfuelcost2.toFixed(2);
		}
	}*/
	
	$scope.totalpromofa = function(newRows) {
		var a1 = 0;
		var a2 = 0;
		var b1 = 0;
		var b2 = 0;
		var totalestimatedfuelcost1 = 0;
		var totalestimatedfuelcost2 = 0;

		angular.forEach(newRows, function(row, index) {
			var b = parseFloat(row.plannedfuel) - parseFloat(row.proformafuel);
			row.estimatedadditional = b.toFixed(2);
			var estimatedfuelcost = $scope.vesselPerf.fuelPrice * parseFloat(row.estimatedadditional);
			row.estimatedfuelcost = estimatedfuelcost.toFixed(2);

			if (row.simulatorPreVoy === "-") {
				b1 += parseFloat(row.estimatedadditional);
				a1 += parseFloat(row.plannedfuel);
				totalestimatedfuelcost1 += estimatedfuelcost;
			} else if (row.simulatorPreVoy === "+") {
				b2 += parseFloat(row.estimatedadditional);
				a2 += parseFloat(row.plannedfuel);
				totalestimatedfuelcost2 += estimatedfuelcost;
			}
		});

		$scope.vesselPerf.totalPlannedfuel1 = a1.toFixed(2);
		$scope.vesselPerf.totalEstimatedadditional1 = b1.toFixed(2);
		$scope.vesselPerf.totalestimatedfuelcost1 = totalestimatedfuelcost1.toFixed(2);

		$scope.vesselPerf.totalPlannedfuel2 = a2.toFixed(2);
		$scope.vesselPerf.totalEstimatedadditional2 = b2.toFixed(2);
		$scope.vesselPerf.totalestimatedfuelcost2 = totalestimatedfuelcost2.toFixed(2);
	};
	
	$scope.$watchCollection('vesselPerf.fuelPrice', function(newRows, oldRows) {
		var totalestimatedfuelcost2 = 0;

		for (var i = 0; i < $scope.rowCollection.length; i++) {
			if ($scope.rowCollection[i].simulatorPreVoy == "+") {
				var estimatedfuelcost = $scope.vesselPerf.fuelPrice * $scope.rowCollection[i].estimatedadditional;
				$scope.rowCollection[i].estimatedfuelcost = estimatedfuelcost.toFixed(2);
				totalestimatedfuelcost2 = totalestimatedfuelcost2 + estimatedfuelcost;
			}
		}

		// Update the scope variable directly after making changes
		$scope.vesselPerf.totalestimatedfuelcost2 = totalestimatedfuelcost2.toFixed(2);
	});

	$scope.$watchCollection('vesselPerf.fuelPrice', function(newRows, oldRows) {
		var totalestimatedfuelcost1 = 0;

		for (var i = 0; i < $scope.rowCollection.length; i++) {
			if ($scope.rowCollection[i].simulatorPreVoy == "-") {
				var estimatedfuelcost = $scope.vesselPerf.fuelPrice * $scope.rowCollection[i].estimatedadditional;
				$scope.rowCollection[i].estimatedfuelcost = estimatedfuelcost.toFixed(2);
				totalestimatedfuelcost1 = totalestimatedfuelcost1 + estimatedfuelcost;
			}
		}

		// Update the scope variable directly after making changes
		$scope.vesselPerf.totalestimatedfuelcost1 = totalestimatedfuelcost1.toFixed(2);
	});


	$scope.$watchCollection('vesselPerf.fuelPrice', function(newRows, oldRows) {
		var totalestimatedfuelcost = 0;

		for (var i = 0; i < $scope.searchList.length; i++) {
			if ($scope.searchList[i].simulatorPreVoy == "prevoy") {

				var estimatedfuelcost = $scope.vesselPerf.fuelPrice * $scope.searchList[i].estimatedadditional;
				$scope.searchList[i].estimatedfuelcost = estimatedfuelcost.toFixed(2);
				totalestimatedfuelcost = totalestimatedfuelcost + estimatedfuelcost;
			}
		}

		// Update the scope variable directly after making changes
		$scope.vesselPerf.totalestimatedfuelcost = totalestimatedfuelcost.toFixed(2);
	});


	function formatDate(date) {


		var dd = String(date.getDate()).padStart(2, '0');
		var mm = String(date.getMonth() + 1).padStart(2, '0');
		var yyyy = date.getFullYear();
		var hh = String(date.getHours()).padStart(2, '0');
		var mi = String(date.getMinutes()).padStart(2, '0');

		var formattedHour = hh;
		if (formattedHour === '00') {
			formattedHour = '24';
		}
		return dd + '/' + mm + '/' + yyyy + ' ' + hh + ':' + mi;
	}

	function convertStringToDate(dateTimeString) {

		var dateTimeParts = dateTimeString.split(' '); // Split date and time parts
		var dateParts = dateTimeParts[0].split('/'); // Split date into day, month, year
		var timeParts = dateTimeParts[1].split(':'); // Split time into hours, minutes

		var day = parseInt(dateParts[0], 10);
		var month = parseInt(dateParts[1], 10) - 1; // JavaScript months are zero-based
		var year = parseInt(dateParts[2], 10);
		var hours = parseInt(timeParts[0], 10);
		var minutes = parseInt(timeParts[1], 10);

		return new Date(year, month, day, hours, minutes);

	}






});

app.directive('initDateDirective', function() {
    return {
        require: 'ngModel',
        link: function(scope, element, attrs, ngModelCtrl) {
            // Specify the field name using the 'field' attribute on the directive
            var fieldName = attrs.field;

            // Check if the field name is provided
            if (!fieldName) {
                console.error('Field name not provided for initDateDirective.');
                return;
            }

            // Set the initial value for the specified field
            ngModelCtrl.$setViewValue(scope.objcur[fieldName]);
            ngModelCtrl.$render();
        }
    };
});

