'use strict';
app.controller('serviceReportFormataddCtrl', function($scope, $rootScope, $injector, $filter, $http, $location, logger, utilsService, $state, sharedProperties, $window, $stateParams, toaster, validationService, ngDialog) {

	$scope.isEdit = false;
	$scope.viewHide = false;
	$scope.serviceHide = false;

	$scope.vesselHide = false;

	$scope.service = {
		serviceNo: '',
		isEdit: false,
		serviceCode: '',
		vesselId: '',
		serviceName: '',
		voyageNo: '',
		portName: '',
		fuelCost: '',
		ewriCost: '',
		miscCost: '',
		totalCost: '',
		slotperTeus: '',
		ttlportCost: '',
		mdtonPort: '',
		ifotonPort: '',
		rvcharterHire: '',
		mgoport: '',
		ifoport: '',
		effectivecapacity: '',
		porttimeDays: '',
		distanceIn: '',
		speed: '',
		loa: '',
		dwt: '',
		grt: '',
		agencyFee: '',
		guardCode: '',
		postCost: '',
		charterhireCost: '',
		bunkerCost: '',
		mdconsumptiontonport: '',
		ifoconsumptiontonSea: '',
		chireDays: '',
		mgosea: '',
		ifosea: '',
		nominalcapacity: '',
		seatimeDays: '',
		beam: '',
		draft: '',
		reefer: '',
		nrt: '',
		voyageDays: '',
		teusUtilization: '',
		mdrateperton: '',
		iforateperton: '',
		seaCons: 0,
		portCons: 0,
		clcover: '',
		crewbonus: '',
		suezcanaltool: '',
		daradanellesnbsb: '',
		portCodes: [{
			sequence: 1,
			port: '',
			nextvoyage: false
		}],
		portfromto: [],
	};

	$scope.addRow = function(serviceBean) {
		var len = serviceBean.length;
		var table = {
			sequence: 1,
			port: '',
			nextvoyage: false

		};
		table.sequence = len + 1;
		serviceBean.push(table);

	};

	$scope.checkFlag = false;
	$scope.removeRow = function(serviceBean) {
		$scope.tablerow = [];
		angular.forEach(serviceBean, function(row, index) {
			var check = row.select;
			console.log(index);
			if (check == undefined || check == "") {

				if (index != 0 && $scope.checkFlag) {
					var len = $scope.tablerow.length;
					row.sequence = len + 1;
				}
				$scope.tablerow.push(row);
			} else {
				$scope.checkFlag = true;
			}
		});
		$scope.service.portCodes = $scope.tablerow;

	};

	if ($stateParams.serviceName != null && $stateParams.serviceName != '') {
		$scope.service.serviceName = $stateParams.serviceName;
		$scope.service.serviceCode = $stateParams.serviceCode;
		$scope.serviceHide = true;
	}

	$scope.getvesselconsumption = [];

	$scope.tempList = [];

	$scope.tempList1 = [];

	$scope.bmId = [];

	$scope.bmId = sharedProperties.getObject();

	//$scope.service.vesselconcheck = false;
	$scope.service.vesselconcheckalert = false;

	$scope.$watch('service.vesselId', function(newValue, oldValue) {
		if (!$scope.service.isEdit) {
			for (var i = 0; i < $scope.vesselList.length; i++) {
				if ($scope.service.vesselId == $scope.vesselList[i]) {
					if (newValue != '' && newValue != undefined) {

						$http.get('app/portrotation/getvesseldetails?vesselCode=' + $scope.service.vesselId).success(function(data) {
							console.log(data);
							//$scope.service.vesselId = newValue;
							$scope.service.grt = data.grt;
							$scope.service.nrt = data.nrt;
							$scope.service.reefer = data.reefer;
							$scope.service.dwt = data.dwt;
							$scope.service.draft = data.draft;
							$scope.service.loa = data.loa;
							$scope.service.beam = data.beam;
							//$scope.service.speed = data.speed;
							$scope.service.effectivecapacity = data.effectivecapacity;
							$scope.service.teusUtilization = data.effectivecapacity;
							$scope.service.nominalcapacity = data.nominalcapacity;

							if (data.getvesselconsumption && data.getvesselconsumption.length > 0) {
								$scope.getvesselconsumption = data.getvesselconsumption;
								$scope.tempList = angular.copy($scope.getvesselconsumption);
								//$scope.service.vesselconcheck = false;
								$scope.service.vesselconcheckalert = false;
								$scope.service.vesselconDraft = 'NO';
							} else {
								$scope.getvesselconsumption = '';
								//$scope.service.vesselconcheck = true;
								$scope.service.vesselconcheckalert = true;
								$scope.service.vesselconDraft = 'YES';
							}
							$scope.service.chireDays = data.chireDays.toFixed(2);
							$scope.service.ewriCost = data.ewriCost.toFixed(2);
							$scope.service.guardCode = data.guardCode.toFixed(2);
							$scope.service.miscCost = data.miscCost.toFixed(2);

							$scope.service.crewbonus = data.crewbonus.toFixed(2);
							$scope.service.clcover = data.clcover.toFixed(2);
							$scope.service.suezcanaltool = data.suezcanaltool.toFixed(2);
							$scope.service.daradanellesnbsb = data.daradanellesnbsb.toFixed(2);
						}).error(function(data) {
						});

					}
				}
			}
		} else {
			for (var i = 0; i < $scope.vesselList.length; i++) {
				if ($scope.service.vesselId == $scope.vesselList[i]) {
					if (newValue != '' && newValue != undefined) {
						$http.get('app/portrotation/getvesseldetails?vesselCode=' + $scope.service.vesselId).success(function(data) {
							if (data.getvesselconsumption && data.getvesselconsumption.length > 0) {
								$scope.getvesselconsumption = data.getvesselconsumption;
								$scope.tempList = angular.copy($scope.getvesselconsumption);
								//$scope.service.vesselconcheck = false;
								$scope.service.vesselconcheckalert = false;
								$scope.service.vesselconDraft = 'YES';

								for (var j = 0; j < $scope.getvesselconsumption.length; j++) {
									//var servicespeed = parseFloat($scope.service.speed);
									var speed = parseFloat($scope.getvesselconsumption[j].speed);
									var mainengcons = parseFloat($scope.getvesselconsumption[j].main_eng_cons);
									var auxengcons = parseFloat($scope.getvesselconsumption[j].aux_eng_cons);
									var min = parseFloat($scope.getvesselconsumption[0].speed);
									var max = parseFloat($scope.getvesselconsumption[$scope.getvesselconsumption.length - 1].speed);

									if (parseFloat($scope.service.speed) >= min && parseFloat($scope.service.speed) <= max) {
										$scope.service.speed = parseFloat($scope.service.speed).toFixed(2);
									}
									else {
										if (parseFloat($scope.service.speed) <= min) {
											$scope.service.speedmin = min;
										} else if (parseFloat($scope.service.speed) >= max) {
											$scope.service.speedmax = max;
										}
									}
									if (parseFloat($scope.service.speed) % 1 >= 0.5 || parseFloat($scope.service.speedmin) % 1 >= 0.5 || parseFloat($scope.service.speedmax) % 1 >= 0.5) {
										var servicespeed = Math.ceil(parseFloat($scope.service.speed));
										var servicespeedmin = Math.ceil(parseFloat($scope.service.speedmin));
										var servicespeedmax = Math.ceil(parseFloat($scope.service.speedmax));
										//$scope.service.speed =servicespeed.toFixed(2);
									} else {
										var servicespeed = parseFloat($scope.service.speed);
										var servicespeedmin = Math.ceil(parseFloat($scope.service.speedmin));
										var servicespeedmax = Math.ceil(parseFloat($scope.service.speedmax));
										//$scope.service.speed =servicespeed.toFixed(2);
									}
									//var streaming_hrs = $scope.service.distanceIn / $scope.service.speed;
									if (speed <= servicespeed || speed <= servicespeedmin || speed <= servicespeedmax) {
										var IFOConsumptionatSea = mainengcons + auxengcons;
										//var IFOConsumptionatPortIdle = (auxengcons * parseFloat($scope.service.porttimeDays)) / 24;
										var ifoseaAuto = parseFloat(IFOConsumptionatSea);
										//$scope.service.ifoport = IFOConsumptionatPortIdle.toFixed(2);
									}
								}

								if (ifoseaAuto === parseFloat($scope.service.ifosea)) {
									$scope.service.vesselconEntry = 'A'
								} else {
									$scope.service.vesselconEntry = 'M'
								}
							} else {
								$scope.getvesselconsumption = '';
								//$scope.service.vesselconcheck = true;
								$scope.service.vesselconcheckalert = true;
								$scope.service.vesselconDraft = 'NO';
							}
						}).error(function(data) {
						});
					}
				}
			}
		}

	});

	//View
	$scope.viewprojectDetails = function(ServiceReportForm, service) {
		if ($scope.viewHide == false) {
			$scope.viewHide = true;
			$scope.index = 0;
			$scope.tables = [];
			var test = service.serviceCode;

			$http.post('app/portrotation/edit', test).success(function(result) {
				$scope.surestest = result;


			}).error(function(data) {
				console.log("data" + data);
			})


		} else if ($scope.viewHide == true) {
			$scope.viewHide = false;

		}

	}

	$scope.customerList = [];
	$scope.portList = [];
	$scope.proformadetails = [];
	$scope.vesselList = [];
	$scope.service.portcostlist = [];


	$scope.test = function() {


		$http.get('app/portrotation/getvessel').success(function(datas) {
			console.log("vessel");
			console.log(datas);
			$scope.vesselList = datas.listString;
		}).error(function(data) {
		});



		$http.get('app/portrotation/getsector').success(function(datas) {

			$scope.serviceList = datas.listString;
		}).error(function(data) {
		});

	}
	$scope.test();

	/*$scope.$watchCollection('service.portName', function(newVal, oldVal) {

		if ($scope.service.portName != '' && $scope.service.portName != '') {
			$http.get('app/portTariffDetails/getportCostAmt?port=' + $scope.service.portName + '&vesselID=' + $scope.service.vesselId).success(function(data) {
				console.log(data);
				$scope.service.ttlportCost = data.total;
			}).error(function(data) {
			});
		}
	});*/

	$scope.currentURL = $location.protocol() + '://' + $location.host() + ':' + $location.port() + "/#" + $location.path();
	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}

	$http.post('app/dashboard/getUserObj').success(function(datas) {
		$scope.userDetails = datas;
	}).error(function(datas) {
	});



	//edit
	var serviceNo = $stateParams.serviceNo;
	if (serviceNo != null) {

		$http.post('app/portrotation/edit', serviceNo).success(function(result) {
			if (result.isEdit == false) {
				logger.logError("Please Try Again");
			} else {
				console.log(result);

				$scope.service = result;

				$scope.tempList1 = angular.copy(result);

				$scope.service.proformadetails = result.proformadetails;
				$scope.service.portcostlist = result.portcostlist;
				var isFirstTime = true;
				var totalsteaming = 0;
				var totalportstay = 0;
				angular.forEach($scope.service.proformadetails, function(row, index) {
					totalportstay += row.portstay;
					totalsteaming += row.steaming_hour;
				});
				$scope.service.portstay = totalportstay.toFixed(2);
				$scope.service.steaminghr = totalsteaming.toFixed(2);
				angular.forEach($scope.service.proformadetails, function(row, index) {
					if (isFirstTime && (row.distance == 0 || row.speed == 0 || row.portstay == 0 || row.steaming_hour == 0)) {
						$scope.service.zerocheck = true;
						isFirstTime = false;
						return;
					}
				});
				if (isFirstTime) {
					$scope.service.zerocheck = false;
				}
				$scope.service.portCodes = result.portcode.map(port => {
					return {
						sequence: port.sequence,
						port: port.port,
						nextvoyage: port.nextvoyage === "true"
					};
				});
				$scope.service.portfromto = [];

				angular.forEach($scope.service.portCodes, function(row, index) {
					if (index < $scope.service.portCodes.length - 1) {
						$scope.service.portfromto.push({
							fromport: row.port,
							toport: $scope.service.portCodes[index + 1].port
						});
					}

				});

				$scope.service.isEdit = true;

			}
		}).error(function(data) {
			console.log("data" + data);
		});
	} else if (!$scope.bmId.addcheckhide && $scope.bmId.addcheckhide != undefined) {

		$scope.service = $scope.bmId;

		$scope.tempList1 = angular.copy($scope.bmId);

		$scope.service.proformadetails = $scope.bmId.proformadetails;
		$scope.service.portcostlist = $scope.bmId.portcostlist;
		var isFirstTime = true;
		var totalsteaming = 0;
		var totalportstay = 0;
		angular.forEach($scope.service.proformadetails, function(row, index) {
			totalportstay += row.portstay;
			totalsteaming += row.steaming_hour;
		});
		$scope.service.portstay = totalportstay.toFixed(2);
		$scope.service.steaminghr = totalsteaming.toFixed(2);
		angular.forEach($scope.service.proformadetails, function(row, index) {
			if (isFirstTime && (row.distance == 0 || row.speed == 0 || row.portstay == 0 || row.steaming_hour == 0)) {
				$scope.service.zerocheck = true;
				isFirstTime = false;
				return;
			}
		});
		if (isFirstTime) {
			$scope.service.zerocheck = false;
		}
		$scope.service.portCodes = $scope.bmId.portcode.map(port => {
			return {
				sequence: port.sequence,
				port: port.port,
				nextvoyage: port.nextvoyage === "true"
			};
		});
		$scope.service.portfromto = [];

		angular.forEach($scope.service.portCodes, function(row, index) {
			if (index < $scope.service.portCodes.length - 1) {
				$scope.service.portfromto.push({
					fromport: row.port,
					toport: $scope.service.portCodes[index + 1].port
				});
			}

		});

		//$scope.service.isEdit = true;

		$http.get('app/portrotation/getvesseldetails?vesselCode=' + $scope.bmId.vesselId).success(function(data) {
			if (data.getvesselconsumption && data.getvesselconsumption.length > 0) {
				$scope.getvesselconsumption = data.getvesselconsumption;
				$scope.tempList = angular.copy($scope.getvesselconsumption);
				//$scope.service.vesselconcheck = false;
				$scope.service.vesselconcheckalert = false;
				$scope.service.vesselconDraft = 'YES';

				for (var j = 0; j < $scope.getvesselconsumption.length; j++) {
					//var servicespeed = parseFloat($scope.service.speed);
					var speed = parseFloat($scope.getvesselconsumption[j].speed);
					var mainengcons = parseFloat($scope.getvesselconsumption[j].main_eng_cons);
					var auxengcons = parseFloat($scope.getvesselconsumption[j].aux_eng_cons);
					var min = parseFloat($scope.getvesselconsumption[0].speed);
					var max = parseFloat($scope.getvesselconsumption[$scope.getvesselconsumption.length - 1].speed);

					if (parseFloat($scope.service.speed) >= min && parseFloat($scope.service.speed) <= max) {
						$scope.service.speed = parseFloat($scope.service.speed).toFixed(2);
					}
					else {
						if (parseFloat($scope.service.speed) <= min) {
							$scope.service.speedmin = min;
						} else if (parseFloat($scope.service.speed) >= max) {
							$scope.service.speedmax = max;
						}
					}
					if (parseFloat($scope.service.speed) % 1 >= 0.5 || parseFloat($scope.service.speedmin) % 1 >= 0.5 || parseFloat($scope.service.speedmax) % 1 >= 0.5) {
						var servicespeed = Math.ceil(parseFloat($scope.service.speed));
						var servicespeedmin = Math.ceil(parseFloat($scope.service.speedmin));
						var servicespeedmax = Math.ceil(parseFloat($scope.service.speedmax));
						//$scope.service.speed =servicespeed.toFixed(2);
					} else {
						var servicespeed = parseFloat($scope.service.speed);
						var servicespeedmin = Math.ceil(parseFloat($scope.service.speedmin));
						var servicespeedmax = Math.ceil(parseFloat($scope.service.speedmax));
						//$scope.service.speed =servicespeed.toFixed(2);
					}
					//var streaming_hrs = $scope.service.distanceIn / $scope.service.speed;
					if (speed <= servicespeed || speed <= servicespeedmin || speed <= servicespeedmax) {
						var IFOConsumptionatSea = mainengcons + auxengcons;
						//var IFOConsumptionatPortIdle = (auxengcons * parseFloat($scope.service.porttimeDays)) / 24;
						var ifoseaAuto = parseFloat(IFOConsumptionatSea);
						//$scope.service.ifoport = IFOConsumptionatPortIdle.toFixed(2);
					}
				}

				if (ifoseaAuto === parseFloat($scope.service.ifosea)) {
					$scope.service.vesselconEntry = 'A'
				} else {
					$scope.service.vesselconEntry = 'M'
				}
			} else {
				$scope.getvesselconsumption = '';
				//$scope.service.vesselconcheck = true;
				$scope.service.vesselconcheckalert = true;
				$scope.service.vesselconDraft = 'NO';
			}
		}).error(function(data) {
		});
	}

	$scope.addPorts = function(service) {
		ngDialog.close();
		ngDialog.open({
			template: 'port_addition',
			scope: $scope
		});
		$http.get('app/commonUtility/getPort').success(function(data) {
			$scope.portList = data.lCommonUtilityBean;
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	}



	$scope.adddetails = function(service) {
		ngDialog.close();
		ngDialog.open({
			template: 'Proforma_details',
			scope: $scope
		});
	}
	$scope.service.zerocheck = false;

	$scope.saveportcost = function(serviceBean) {
		ngDialog.close();
		var ct = '';
		$scope.service.portfromto = [];
		/*$http.post('app/portrotation/saveportdetails', $scope.service).success(function(data) {
			console.log("result" + data);

		}).error(function(data) {
			console.log("data" + data);
		});*/

		angular.forEach(serviceBean.portCodes, function(row, index) {
			if (row.nextvoyage == false) {
				if (ct == "") {
					ct = "" + row.port + "";
				} else {
					ct += "-" + row.port + "";
				}
				$scope.service.portName = ct;
			}

			// Set from_port and to_port based on sequence
			if (index < serviceBean.portCodes.length - 1) {
				$scope.service.portfromto.push({
					fromport: row.port,
					toport: serviceBean.portCodes[index + 1].port
				});
			}
		});
		$http.post('app/portrotation/getproformadetails', $scope.service).success(function(data) {
			$scope.service.proformadetails = data.lServiceBean;

			for (var i = 0; i < data.lServiceBean.length; i++) {
				var distanceculc = parseFloat(data.lServiceBean[i].distance);
				var speedculc = parseFloat(data.lServiceBean[i].speed);
				var steaminghour = distanceculc / speedculc;
				if (steaminghour === Infinity || isNaN(steaminghour)) {
					data.lServiceBean[i].steaming_hour = 0;
				} else {
					data.lServiceBean[i].steaming_hour = parseFloat(steaminghour.toFixed(2));
				}

			}

			var totaldistance = 0;
			var totalsteaming = 0;
			var totalportstay = 0;
			for (var i = 0; i < data.lServiceBean.length; i++) {
				totaldistance += data.lServiceBean[i].distance;
				totalsteaming += data.lServiceBean[i].steaming_hour;
				totalportstay += data.lServiceBean[i].portstay;
			}
			var time = totalsteaming / 24;
			var speed = totaldistance / totalsteaming;
			var portstay = totalportstay / 24;

			var roundvoydays = time + portstay;

			$scope.service.seatimeDays = time.toFixed(2);
			$scope.service.porttimeDays = portstay.toFixed(2);
			$scope.service.voyageDays = roundvoydays.toFixed(2);
			$scope.service.distanceIn = totaldistance;
			if (steaminghour === Infinity || isNaN(steaminghour)) {
				$scope.service.speed = '';
			} else {
				$scope.service.speed = speed.toFixed(2);
			}

			$scope.service.ifosea = 0

			$scope.service.portstay = totalportstay.toFixed(2);
			$scope.service.steaminghr = totalsteaming.toFixed(2);

			for (var j = 0; j < $scope.getvesselconsumption.length; j++) {
				var servicespeed = parseFloat($scope.service.speed);
				var speed = parseFloat($scope.getvesselconsumption[j].speed);
				var mainengcons = parseFloat($scope.getvesselconsumption[j].main_eng_cons);
				var auxengcons = parseFloat($scope.getvesselconsumption[j].aux_eng_cons);
				//var streaming_hrs = time;
				if (speed <= servicespeed) {
					var IFOConsumptionatSea = mainengcons + auxengcons;
					//var IFOConsumptionatPortIdle = (auxengcons * parseFloat($scope.service.porttimeDays)) / 24;
					$scope.service.ifosea = IFOConsumptionatSea.toFixed(2);
					//$scope.service.ifoport = IFOConsumptionatPortIdle.toFixed(2);
				}
			}
			//Sea Time in Days * IFO Consumption at Sea
			$scope.service.seaCons = ($scope.service.ifosea * $scope.service.seatimeDays).toFixed(2);
			//$scope.service.portCons = ($scope.service.ifoport * $scope.service.porttimeDays).toFixed(2);

			//Round Voyage Days * CHARTER HIRE / DAY
			$scope.service.rvcharterHire = ($scope.service.voyageDays * $scope.service.chireDays).toFixed(2);

			angular.forEach($scope.service.proformadetails, function(row, index) {
				if (row.distance == 0 || row.speed == 0 || row.portstay == 0 || row.steaming_hour == 0) {
					$scope.service.zerocheck = true;
				}
			});

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});


		$scope.$watch('service.portName', function(newValue, oldValue) {
			if (newValue != '' && newValue != undefined) {
				$http.get('app/portrotation/getPortCostDetails?portCodes=' + newValue).success(function(data) {
					console.log(data);
					$scope.service.ttlportCost = data.ttlportCost;
					$scope.service.ttlportCostmanual = data.ttlportCost;
					$scope.service.portcostlist = data.portlist;
					angular.forEach($scope.service.portcostlist, function(row, index) {
						if(row.portCost){
							row.portCostmanual = row.portCost;
						}else{
							row.portCostmanual = 1;
						}
						$scope.portCostmulChanged(index);
					});
				}).error(function(data) {
				});
			}
		});
	}

	$scope.chargesInfo = function(row) {
		ngDialog.close();
		ngDialog.open({
			template: 'chargesInfo',
			scope: $scope
		});
	};

	$scope.closeDialog = function() {
		ngDialog.close();
	};

	$scope.saveprofo = function(serviceBean) {
		ngDialog.close();
		//$scope.service.proformadetails = serviceBean;

		var isFirstTime = true;
		angular.forEach($scope.service.proformadetails, function(row, index) {
			if (isFirstTime && (row.distance == 0 || row.speed == 0 || row.portstay == 0 || row.steaming_hour == 0)) {
				$scope.service.zerocheck = true;
				isFirstTime = false;
				return;
			}
		});
		if (isFirstTime) {
			$scope.service.zerocheck = false;
		}
	}

	$scope.saveportcostdetail = function(serviceBean) {
		ngDialog.close();

		//$scope.service.portcostlist = serviceBean;
		/*$http.post('app/portrotation/saveportcostlist', $scope.service).success(function(data) {
			console.log("result" + data);
			
		}).error(function(data) {
			console.log("data" + data);
		});*/

	}

	//save
	$scope.save = function(ServiceReportForm, service) {
		//	$scope.service.serviceCode = $stateParams.serviceCode;
		if (service.addcheckhide) {

			if (service.serviceName != '') {
				if (service.vesselId != '') {
					if (service.portName != '') {
						if (service.speed != '') {
							$http.post('app/portrotation/add', service).success(function(result) {
								console.log("result" + result);
								if (result.success == true) {
									$scope.service.serviceNo = result.serviceNo;
									$scope.service.serviceCode = result.serviceCode;

									$http.post('app/portrotation/saveportdetails', $scope.service).success(function(data) {
										console.log("result" + data);
										$http.post('app/portrotation/saveprofodetails', $scope.service).success(function(data) {
											console.log("result" + data);
											$http.post('app/portrotation/saveportcostlist', $scope.service).success(function(data) {
												console.log("result" + data);
												logger.logSuccess("Saved successfully!");
												$state.go('app.master.general.projectdeclaration');

											}).error(function(data) {
												console.log("data" + data);
											});
										}).error(function(data) {
											console.log("data" + data);
										});

									}).error(function(data) {
										console.log("data" + data);
									});
								} else {
									logger.logError("Unable to save");

								}
							}).error(function(result) {
								console.log("data" + result);
							});
						} else {
							logger.logError("Service speed is requried");
						}
					} else {
						logger.logError("Ports rotation is requried");
					}
				} else {
					logger.logError("Vessel is requried");
				}
			} else {
				logger.logError("Service name is requried");
			}
		} else {
			logger.logError("No values were updated after the copy operation. The record will be saved as a duplicate. Please change at least one entry.");
		}
	};



	//cancel
	$scope.cancel = function() {
		$state.go('app.master.general.projectdeclaration');
	}

	//update
	$scope.update = function(ServiceReportForm, service) {
		//	$scope.service.serviceCode = $stateParams.serviceCode;
		if (service.serviceName != '') {
			if (service.vesselId != '') {
				if (service.portName != '') {
					if (service.speed != '') {
						$http.post('app/portrotation/update', service).success(function(result) {
							if (result.success == true) {
								$scope.service.serviceNo = result.serviceNo;
								$scope.service.serviceCode = result.serviceCode;
								$http.post('app/portrotation/saveportdetails', $scope.service).success(function(data) {
									console.log("result" + data);
									$http.post('app/portrotation/saveprofodetails', $scope.service).success(function(data) {
										console.log("result" + data);
										$http.post('app/portrotation/saveportcostlist', $scope.service).success(function(data) {
											console.log("result" + data);
											logger.logSuccess("Updated successfully!");
											$state.go('app.master.general.projectdeclaration');
										}).error(function(data) {
											console.log("data" + data);
										});
									}).error(function(data) {
										console.log("data" + data);
									});

								}).error(function(data) {
									console.log("data" + data);
								});
							} else {
								logger.logError("Not Updated!");
							}
						}).error(function(data) {
							console.log("data" + data);
						});
					} else {
						logger.logError("Service speed is requried");
					}
				} else {
					logger.logError("Ports rotation is requried");
				}
			} else {
				logger.logError("Vessel is requried");
			}
		} else {
			logger.logError("Service name is requried");
		}
	}

	//Saveascopy
	$scope.Saveascopy = function(ServiceReportForm, service) {
		service.isEdit = false;
		sharedProperties.setObject(service);
		$state.go('app.master.general.projectdeclaration-add');
	}

	$scope.distanceChanged = function(index) {
		$scope.$watchCollection('service.proformadetails', function(newRows, oldRows) {
			for (var i = 0; i < newRows.length; i++) {
				if (i == index) {
					var distanceculc = parseFloat(newRows[i].distance);
					var speedculc = parseFloat(newRows[i].speed);
					var steaminghour = distanceculc / speedculc;
					newRows[i].steaming_hour = steaminghour.toFixed(2);
				}
			}

			var totaldistance = 0;
			var totalsteaming = 0;
			var totalportstay = 0;
			for (var i = 0; i < newRows.length; i++) {
				totaldistance += parseFloat(newRows[i].distance);
				totalsteaming += parseFloat(newRows[i].steaming_hour);
				totalportstay += parseFloat(newRows[i].portstay);
			}

			var time = totalsteaming / 24;
			var speed = totaldistance / totalsteaming;
			var portstay = totalportstay / 24;

			var roundvoydays = time + portstay;

			$scope.service.seatimeDays = time.toFixed(2);
			$scope.service.voyageDays = roundvoydays.toFixed(2);
			$scope.service.distanceIn = totaldistance;
			$scope.service.speed = speed.toFixed(2);

			$scope.service.steaminghr = totalsteaming.toFixed(2);

			for (var j = 0; j < $scope.getvesselconsumption.length; j++) {
				//var servicespeed = parseFloat($scope.service.speed);
				var speed = parseFloat($scope.getvesselconsumption[j].speed);
				var mainengcons = parseFloat($scope.getvesselconsumption[j].main_eng_cons);
				var auxengcons = parseFloat($scope.getvesselconsumption[j].aux_eng_cons);
				var min = parseFloat($scope.getvesselconsumption[0].speed);
				var max = parseFloat($scope.getvesselconsumption[$scope.getvesselconsumption.length - 1].speed);

				if (parseFloat($scope.service.speed) >= min && parseFloat($scope.service.speed) <= max) {
					$scope.service.speed = parseFloat($scope.service.speed).toFixed(2);
				}
				else {
					if (parseFloat($scope.service.speed) <= min) {
						$scope.service.speed = min;
					} else if (parseFloat($scope.service.speed) >= max) {
						$scope.service.speed = max;
					}
				}
				if (parseFloat($scope.service.speed) % 1 >= 0.5) {
					var servicespeed = Math.ceil(parseFloat($scope.service.speed));
					//$scope.service.speed =servicespeed.toFixed(2);
				} else {
					var servicespeed = parseFloat($scope.service.speed);
					//$scope.service.speed =servicespeed.toFixed(2);
				}
				//var streaming_hrs = $scope.service.distanceIn / $scope.service.speed;
				if (speed <= servicespeed) {
					var IFOConsumptionatSea = mainengcons + auxengcons;
					//var IFOConsumptionatPortIdle = (auxengcons * parseFloat($scope.service.porttimeDays)) / 24;
					$scope.service.ifosea = IFOConsumptionatSea.toFixed(2);
					//$scope.service.ifoport = IFOConsumptionatPortIdle.toFixed(2);
				}
			}

			//Sea Time in Days * IFO Consumption at Sea
			$scope.service.seaCons = ($scope.service.ifosea * $scope.service.seatimeDays).toFixed(2);
			//$scope.service.portCons = ($scope.service.ifoport * $scope.service.porttimeDays).toFixed(2);
			$scope.service.rvcharterHire = ($scope.service.voyageDays * $scope.service.chireDays).toFixed(2);

			$scope.ProjectDccalc($scope.service.ifosea, $scope.service.seatimeDays, $scope.service.mgosea, $scope.service.mdrateperton,
				$scope.service.mdconsumptiontonport, $scope.service.mdtonPort, $scope.service.ifoport, $scope.service.porttimeDays,
				$scope.service.mgoport, $scope.service.iforateperton, $scope.service.ifoconsumptiontonSea, $scope.service.ifotonPort)

		});
	}

	$scope.speedChanged = function(index) {
		$scope.$watchCollection('service.proformadetails', function(newRows, oldRows) {

			for (var i = 0; i < newRows.length; i++) {
				if (i == index) {
					var distanceculc = parseFloat(newRows[i].distance);
					var speedculc = parseFloat(newRows[i].speed);
					var steaminghour = distanceculc / speedculc;
					newRows[i].steaming_hour = steaminghour.toFixed(2);
				}
			}

			var totaldistance = 0;
			var totalsteaming = 0;
			var totalportstay = 0;
			for (var i = 0; i < newRows.length; i++) {
				totaldistance += parseFloat(newRows[i].distance);
				totalsteaming += parseFloat(newRows[i].steaming_hour);
				totalportstay += parseFloat(newRows[i].portstay);
			}

			var time = totalsteaming / 24;
			var speed = totaldistance / totalsteaming;
			var portstay = totalportstay / 24;

			var roundvoydays = time + portstay;

			$scope.service.seatimeDays = time.toFixed(2);
			$scope.service.voyageDays = roundvoydays.toFixed(2);
			$scope.service.distanceIn = totaldistance;
			$scope.service.speed = speed.toFixed(2);

			$scope.service.steaminghr = totalsteaming.toFixed(2);

			for (var j = 0; j < $scope.getvesselconsumption.length; j++) {
				//var servicespeed = parseFloat($scope.service.speed);
				var speed = parseFloat($scope.getvesselconsumption[j].speed);
				var mainengcons = parseFloat($scope.getvesselconsumption[j].main_eng_cons);
				var auxengcons = parseFloat($scope.getvesselconsumption[j].aux_eng_cons);
				var min = parseFloat($scope.getvesselconsumption[0].speed);
				var max = parseFloat($scope.getvesselconsumption[$scope.getvesselconsumption.length - 1].speed);

				if (parseFloat($scope.service.speed) >= min && parseFloat($scope.service.speed) <= max) {
					$scope.service.speed = parseFloat($scope.service.speed).toFixed(2);
				}
				else {
					if (parseFloat($scope.service.speed) <= min) {
						$scope.service.speed = min;
					} else if (parseFloat($scope.service.speed) >= max) {
						$scope.service.speed = max;
					}
				}
				if (parseFloat($scope.service.speed) % 1 >= 0.5) {
					var servicespeed = Math.ceil(parseFloat($scope.service.speed));
					//$scope.service.speed =servicespeed.toFixed(2);
				} else {
					var servicespeed = parseFloat($scope.service.speed);
					//$scope.service.speed =servicespeed.toFixed(2);
				}
				//var streaming_hrs = $scope.service.distanceIn / $scope.service.speed;
				if (speed <= servicespeed) {
					var IFOConsumptionatSea = mainengcons + auxengcons;
					//var IFOConsumptionatPortIdle = (auxengcons * parseFloat($scope.service.porttimeDays)) / 24;
					$scope.service.ifosea = IFOConsumptionatSea.toFixed(2);
					//$scope.service.ifoport = IFOConsumptionatPortIdle.toFixed(2);
				}
			}

			//Sea Time in Days * IFO Consumption at Sea
			$scope.service.seaCons = ($scope.service.ifosea * $scope.service.seatimeDays).toFixed(2);
			//$scope.service.portCons = ($scope.service.ifoport * $scope.service.porttimeDays).toFixed(2);
			$scope.service.rvcharterHire = ($scope.service.voyageDays * $scope.service.chireDays).toFixed(2);

			$scope.ProjectDccalc($scope.service.ifosea, $scope.service.seatimeDays, $scope.service.mgosea, $scope.service.mdrateperton,
				$scope.service.mdconsumptiontonport, $scope.service.mdtonPort, $scope.service.ifoport, $scope.service.porttimeDays,
				$scope.service.mgoport, $scope.service.iforateperton, $scope.service.ifoconsumptiontonSea, $scope.service.ifotonPort)



		});
	}

	$scope.portstayChanged = function(index) {
		$scope.$watchCollection('service.proformadetails', function(newRows, oldRows) {

			var totalsteaming = 0;
			var totalportstay = 0;
			for (var i = 0; i < newRows.length; i++) {
				totalsteaming += parseFloat(newRows[i].steaming_hour);
				totalportstay += parseFloat(newRows[i].portstay);
			}

			var time = totalsteaming / 24;
			var portstay = totalportstay / 24;

			var roundvoydays = time + portstay;

			$scope.service.porttimeDays = portstay.toFixed(2);
			$scope.service.voyageDays = roundvoydays.toFixed(2);
			$scope.service.portstay = totalportstay.toFixed(2);

			//Round Voyage Days * CHARTER HIRE / DAY
			$scope.service.rvcharterHire = ($scope.service.voyageDays * $scope.service.chireDays).toFixed(2);

			$scope.ProjectDccalc($scope.service.ifosea, $scope.service.seatimeDays, $scope.service.mgosea, $scope.service.mdrateperton,
				$scope.service.mdconsumptiontonport, $scope.service.mdtonPort, $scope.service.ifoport, $scope.service.porttimeDays,
				$scope.service.mgoport, $scope.service.iforateperton, $scope.service.ifoconsumptiontonSea, $scope.service.ifotonPort)

		});
	}


	$scope.portCostmulChanged = function(index) {
		$scope.$watchCollection('service.portcostlist', function(newRows, oldRows) {
			var totalportCostmanual = 0;
			for (var i = 0; i < newRows.length; i++) {
				totalportCostmanual += parseFloat(newRows[i].portCostmanual);
			}
			$scope.service.ttlportCostmanual = totalportCostmanual.toFixed(2);
		});
	}

	/*$scope.steaminghanged = function(index) {
		$scope.$watchCollection('service.proformadetails', function(newRows, oldRows) {

			var totaldistance = 0;
			var totalsteaming = 0;
			var totalportstay = 0;
			for (var i = 0; i < newRows.length; i++) {
				totaldistance += parseFloat(newRows[i].distance);
				totalsteaming += parseFloat(newRows[i].steaming_hour);
				totalportstay += parseFloat(newRows[i].portstay);
			}

			var time = totalsteaming / 24;
			var speed = totaldistance / totalsteaming;
			var portstay = totalportstay / 24;

			var roundvoydays = time + portstay;


			$scope.service.seatimeDays = time.toFixed(2);
			$scope.service.voyageDays = roundvoydays.toFixed(2);
			$scope.service.speed = speed.toFixed(2);

			for (var j = 0; j < $scope.getvesselconsumption.length; j++) {
				var servicespeed = parseFloat($scope.service.speed);
				var speed = parseFloat($scope.getvesselconsumption[j].speed);
				var mainengcons = parseFloat($scope.getvesselconsumption[j].main_eng_cons);
				//var auxengcons = parseFloat($scope.getvesselconsumption[j].aux_eng_cons);
				//var streaming_hrs = $scope.service.distanceIn / $scope.service.speed;
				if (speed <= servicespeed) {
					var IFOConsumptionatSea = mainengcons;
					//var IFOConsumptionatPortIdle = (auxengcons * parseFloat($scope.service.porttimeDays)) / 24;
					$scope.service.ifosea = IFOConsumptionatSea.toFixed(2);
					//$scope.service.ifoport = IFOConsumptionatPortIdle.toFixed(2);
				}
			}

			//Sea Time in Days * IFO Consumption at Sea
			$scope.service.seaCons = ($scope.service.ifosea * $scope.service.seatimeDays).toFixed(2);
			//$scope.service.portCons = ($scope.service.ifoport * $scope.service.porttimeDays).toFixed(2);

			//Round Voyage Days * CHARTER HIRE / DAY
			$scope.service.rvcharterHire = ($scope.service.voyageDays * $scope.service.chireDays).toFixed(2);

			$scope.ProjectDccalc($scope.service.ifosea, $scope.service.seatimeDays, $scope.service.mgosea, $scope.service.mdrateperton,
				$scope.service.mdconsumptiontonport, $scope.service.mdtonPort, $scope.service.ifoport, $scope.service.porttimeDays,
				$scope.service.mgoport, $scope.service.iforateperton, $scope.service.ifoconsumptiontonSea, $scope.service.ifotonPort)


		});

	}*/

	/*$scope.speedculc = function(value1,value2){
		var speedservice  =value1;
		var totaldistance = value2;
		
		for (var j = 0; j < $scope.getvesselconsumption.length; j++) {
			var servicespeed = parseFloat(speedservice);
			var speed = parseFloat($scope.getvesselconsumption[j].speed);
			var mainengcons = parseFloat($scope.getvesselconsumption[j].main_eng_cons);
			var streaming_hrs = totaldistance / speed;
			if (speed <= servicespeed) {
				var IFOConsumptionatSea = (mainengcons * streaming_hrs) / 24;
				$scope.service.ifosea = IFOConsumptionatSea.toFixed(2);
				$scope.service.vesselmainengcons = mainengcons.toFixed(2);
			}
		}
	}*/


	///////////////////////////////////////////////////////////////////////////////////Calc//////////////////////////////////////////////////////////////////////////////
	//suresh did

	$scope.ProjectDccalc = function(value1, value2, value3, value4, value5, value6, value7, value8, value9, value10, value11, value12) {
		$scope.$watchCollection('service.ifosea', function(newVal, oldVal) {

			if ($scope.service.ifosea === '' || $scope.service.ifosea === 0) {
				$scope.service.vesselconcheckalert = true;
				$scope.service.vesselconDraft = 'YES';
			} else {
				$scope.service.vesselconcheckalert = false;
				$scope.service.vesselconDraft = 'NO';
				if ($scope.getvesselconsumption.length === 0) {
					$scope.service.vesselconcheckalert = true;
				}
			}

			for (var j = 0; j < $scope.getvesselconsumption.length; j++) {
				//var servicespeed = parseFloat($scope.service.speed);
				var speed = parseFloat($scope.getvesselconsumption[j].speed);
				var mainengcons = parseFloat($scope.getvesselconsumption[j].main_eng_cons);
				var auxengcons = parseFloat($scope.getvesselconsumption[j].aux_eng_cons);
				var min = parseFloat($scope.getvesselconsumption[0].speed);
				var max = parseFloat($scope.getvesselconsumption[$scope.getvesselconsumption.length - 1].speed);

				if (parseFloat($scope.service.speed) >= min && parseFloat($scope.service.speed) <= max) {
					$scope.service.speed = parseFloat($scope.service.speed).toFixed(2);
				}
				else {
					if (parseFloat($scope.service.speed) <= min) {
						$scope.service.speedmin = min;
					} else if (parseFloat($scope.service.speed) >= max) {
						$scope.service.speedmax = max;
					}
				}
				if (parseFloat($scope.service.speed) % 1 >= 0.5 || parseFloat($scope.service.speedmin) % 1 >= 0.5 || parseFloat($scope.service.speedmax) % 1 >= 0.5) {
					var servicespeed = Math.ceil(parseFloat($scope.service.speed));
					var servicespeedmin = Math.ceil(parseFloat($scope.service.speedmin));
					var servicespeedmax = Math.ceil(parseFloat($scope.service.speedmax));
					//$scope.service.speed =servicespeed.toFixed(2);
				} else {
					var servicespeed = parseFloat($scope.service.speed);
					var servicespeedmin = Math.ceil(parseFloat($scope.service.speedmin));
					var servicespeedmax = Math.ceil(parseFloat($scope.service.speedmax));
					//$scope.service.speed =servicespeed.toFixed(2);
				}
				//var streaming_hrs = $scope.service.distanceIn / $scope.service.speed;
				if (speed <= servicespeed || speed <= servicespeedmin || speed <= servicespeedmax) {
					var IFOConsumptionatSea = mainengcons + auxengcons;
					//var IFOConsumptionatPortIdle = (auxengcons * parseFloat($scope.service.porttimeDays)) / 24;
					var ifoseaAuto = parseFloat(IFOConsumptionatSea);
					//$scope.service.ifoport = IFOConsumptionatPortIdle.toFixed(2);
				}
			}

			if (ifoseaAuto === parseFloat($scope.service.ifosea)) {
				$scope.service.vesselconEntry = 'A'
			} else {
				$scope.service.vesselconEntry = 'M'
			}

		});
		if (value1 != null && value2 != null && value1 != '' && value2 != '') {
			$scope.service.seaCons = (value1 * value2).toFixed(2);
		} else {
			$scope.service.seaCons = 0;
		}

		if (value7 != null && value8 != null && value7 != '' && value8 != '') {
			$scope.service.portCons = (value7 * value8).toFixed(2);
		}
		else {
			$scope.service.portCons = 0;
		}

		if (value2 != null && value3 != null && value4 != null && value2 != '' && value3 != '' && value4 != '') {
			$scope.service.mdconsumptiontonport = (value2 * value3 * value4).toFixed(2);
		}
		else {
			$scope.service.mdconsumptiontonport = 0;
		}

		if (value4 != null && value8 != null && value9 != null && value4 != '' && value8 != '' && value9 != '') {
			$scope.service.mdtonPort = (value8 * value9 * value4).toFixed(2);
		}
		else {
			$scope.service.mdtonPort = 0;
		}

		if (value1 != null && value2 != null && value10 != null && value1 != '' && value2 != '' && value10 != '') {
			$scope.service.ifoconsumptiontonSea = (value1 * value2 * value10).toFixed(2);
		}
		else {
			$scope.service.ifoconsumptiontonSea = 0;
		}

		if (value7 != null && value8 != null && value10 != null && value7 != '' && value8 != '' && value10 != '') {
			$scope.service.ifotonPort = (value7 * value8 * value10).toFixed(2);
		}
		else {
			$scope.service.ifotonPort = 0;
		}

	}

	$scope.charterhireCalc = function(value1, value2) {

		if (value1 != null && value2 != null && value1 != '' && value2 != '') {

			$scope.service.rvcharterHire = (value1 * value2).toFixed(2);

		} else if (value1 != null && value1 != '' && (value2 == null || value2 == '')) {

			$scope.service.chireDays = 0;
			$scope.service.rvcharterHire = (value1 * $scope.service.chireDays).toFixed(2);

		} else if (value2 != null && value2 != '' && (value1 == null || value1 == '')) {

			$scope.service.voyageDays = 0;
			$scope.service.rvcharterHire = (value2 * $scope.service.voyageDays).toFixed(2);

		}

	}

	$scope.$watchCollection('[service.mdconsumptiontonport,service.mdtonPort,service.ifoconsumptiontonSea,service.ifotonPort]', function(newVal, oldVal) {

		if ($scope.service.mdconsumptiontonport != '' || $scope.service.mdtonPort != '' || $scope.service.ifoconsumptiontonSea != '' || $scope.service.ifotonPort != '') {
			$scope.service.bunkerCost = (parseFloat($scope.checkIsNaN(parseFloat($scope.service.mdconsumptiontonport))) + parseFloat($scope.checkIsNaN(parseFloat($scope.service.mdtonPort)))
				+ parseFloat($scope.checkIsNaN(parseFloat($scope.service.ifoconsumptiontonSea))) + parseFloat($scope.checkIsNaN(parseFloat($scope.service.ifotonPort)))).toFixed(2);
		}
	});



	//total
	$scope.$watchCollection('[service.postCost,service.fuelCost,service.rvcharterHire,service.bunkerCost,service.ttlportCostmanual,service.guardCode,service.agencyFee,service.ewriCost,service.miscCost,service.crewbonus,service.clcover,service.suezcanaltool,service.daradanellesnbsb]', function(newVal, oldVal) {

		if ($scope.service.fuelCost != '' || $scope.service.rvcharterHire != '' || $scope.service.bunkerCost != '' || $scope.service.ttlportCost != '' || $scope.service.guardCode != '' || $scope.service.agencyFee != '' || $scope.service.ewriCost != '' || $scope.service.miscCost != '' || $scope.service.crewbonus != '' || $scope.service.clcover != '' || $scope.service.suezcanaltool != '' || $scope.service.daradanellesnbsb != '') {

			$scope.service.totalCost = (parseFloat($scope.checkIsNaN(parseFloat($scope.service.rvcharterHire)))
				+ parseFloat($scope.checkIsNaN(parseFloat($scope.service.bunkerCost))) + parseFloat($scope.checkIsNaN(parseFloat($scope.service.ttlportCostmanual)))
				+ parseFloat($scope.checkIsNaN(parseFloat($scope.service.guardCode))) + parseFloat($scope.checkIsNaN(parseFloat($scope.service.agencyFee)))
				+ parseFloat($scope.checkIsNaN(parseFloat($scope.service.ewriCost))) + parseFloat($scope.checkIsNaN(parseFloat($scope.service.miscCost))) + parseFloat($scope.checkIsNaN(parseFloat($scope.service.crewbonus))) + parseFloat($scope.checkIsNaN(parseFloat($scope.service.clcover))) + parseFloat($scope.checkIsNaN(parseFloat($scope.service.suezcanaltool))) + parseFloat($scope.checkIsNaN(parseFloat($scope.service.daradanellesnbsb)))).toFixed(2);
		}

	});

	$scope.show = true;
	$scope.hide = false;
	$scope.service.addcheckhide = true;
	$scope.$watchCollection('[service.serviceName,service.vesselId,service.portName,service.speed,service.chireDays,service.ifoport,service.mdrateperton,service.mgosea,service.mgoport,service.iforateperton,service.ttlportCost,service.ttlportCostmanual,service.guardCode,service.crewbonus,service.clcover,service.agencyFee,service.suezcanaltool,service.daradanellesnbsb,service.ewriCost,service.miscCost,service.totalCost,service.teusUtilization,service.slotperTeus,service.nrt,service.reefer,service.draft,service.beam,service.nominalcapacity,service.grt,service.dwt,service.loa,service.effectivecapacity,service.voyageDays,service.distanceIn,service.ifosea,service.seatimeDays,service.seaCons,service.porttimeDays,service.portCons,service.rvcharterHire,service.bunkerCost,service.mdconsumptiontonport,service.mdtonPort,service.ifoconsumptiontonSea,service.ifotonPort  ]', function(newVal, oldVal) {
		$scope.show = false;
		/*if(newVal != oldVal){		
		}*//*
		if($scope.tempList1.serviceName != $scope.service.serviceName || $scope.tempList1.vesselId != $scope.service.vesselId || service.portName,service.speed,service.chireDays,service.ifoport,service.mdrateperton,service.mgosea,service.mgoport,service.iforateperton,service.ttlportCost,service.ttlportCostmanual,service.guardCode,service.crewbonus,service.clcover,service.agencyFee,service.suezcanaltool,service.daradanellesnbsb,service.ewriCost,service.miscCost,service.totalCost,service.teusUtilization,service.slotperTeus,service.nrt,service.reefer,service.draft,service.beam,service.nominalcapacity,service.grt,service.dwt,service.loa,service.effectivecapacity,service.voyageDays,service.distanceIn,service.ifosea,service.seatimeDays,service.seaCons,service.porttimeDays,service.portCons,service.rvcharterHire,service.bunkerCost,service.mdconsumptiontonport,service.mdtonPort,service.ifoconsumptiontonSea,service.ifotonPort){
			$scope.hide = true;
		}*/

		if ($scope.tempList1.serviceName != $scope.service.serviceName || $scope.tempList1.vesselId != $scope.service.vesselId || $scope.tempList1.portName != $scope.service.portName ||
			$scope.tempList1.speed != $scope.service.speed || $scope.tempList1.chireDays != $scope.service.chireDays || $scope.tempList1.ifoport != $scope.service.ifoport ||
			$scope.tempList1.mdrateperton != $scope.service.mdrateperton || $scope.tempList1.mgosea != $scope.service.mgosea || $scope.tempList1.mgoport != $scope.service.mgoport ||
			$scope.tempList1.iforateperton != $scope.service.iforateperton || $scope.tempList1.ttlportCostmanual != $scope.service.ttlportCostmanual ||
			$scope.tempList1.guardCode != $scope.service.guardCode || $scope.tempList1.crewbonus != $scope.service.crewbonus || $scope.tempList1.clcover != $scope.service.clcover ||
			$scope.tempList1.agencyFee != $scope.service.agencyFee || $scope.tempList1.suezcanaltool != $scope.service.suezcanaltool || $scope.tempList1.daradanellesnbsb != $scope.service.daradanellesnbsb ||
			$scope.tempList1.ewriCost != $scope.service.ewriCost || $scope.tempList1.miscCost != $scope.service.miscCost || $scope.tempList1.totalCost != $scope.service.totalCost ||
			$scope.tempList1.teusUtilization != $scope.service.teusUtilization || $scope.tempList1.slotperTeus != $scope.service.slotperTeus || $scope.tempList1.nrt != $scope.service.nrt ||
			$scope.tempList1.reefer != $scope.service.reefer || $scope.tempList1.draft != $scope.service.draft || $scope.tempList1.beam != $scope.service.beam || $scope.tempList1.nominalcapacity != $scope.service.nominalcapacity ||
			$scope.tempList1.grt != $scope.service.grt || $scope.tempList1.dwt != $scope.service.dwt || $scope.tempList1.loa != $scope.service.loa || $scope.tempList1.effectivecapacity != $scope.service.effectivecapacity ||
			$scope.tempList1.voyageDays != $scope.service.voyageDays || $scope.tempList1.distanceIn != $scope.service.distanceIn || $scope.tempList1.ifosea != $scope.service.ifosea ||
			$scope.tempList1.seatimeDays != $scope.service.seatimeDays || $scope.tempList1.seaCons != $scope.service.seaCons || $scope.tempList1.porttimeDays != $scope.service.porttimeDays ||
			$scope.tempList1.portCons != $scope.service.portCons || $scope.tempList1.rvcharterHire != $scope.service.rvcharterHire || $scope.tempList1.bunkerCost != $scope.service.bunkerCost ||
			$scope.tempList1.mdconsumptiontonport != $scope.service.mdconsumptiontonport || $scope.tempList1.mdtonPort != $scope.service.mdtonPort || $scope.tempList1.ifoconsumptiontonSea != $scope.service.ifoconsumptiontonSea ||
			$scope.tempList1.ifotonPort != $scope.service.ifotonPort) {
			$scope.hide = true;
			$scope.service.addcheckhide = true;
		} else {
			$scope.hide = false;
			$scope.service.addcheckhide = false;
		}
		
		//|| $scope.tempList1.ttlportCost != $scope.service.ttlportCost 

		for (var j = 0; j < $scope.getvesselconsumption.length; j++) {
			//var servicespeed = parseFloat($scope.service.speed);
			var speed = parseFloat($scope.getvesselconsumption[j].speed);
			var mainengcons = parseFloat($scope.getvesselconsumption[j].main_eng_cons);
			var auxengcons = parseFloat($scope.getvesselconsumption[j].aux_eng_cons);
			var min = parseFloat($scope.getvesselconsumption[0].speed);
			var max = parseFloat($scope.getvesselconsumption[$scope.getvesselconsumption.length - 1].speed);

			if (parseFloat($scope.service.speed) >= min && parseFloat($scope.service.speed) <= max) {
				$scope.service.speed = parseFloat($scope.service.speed).toFixed(2);
			}
			else {
				if (parseFloat($scope.service.speed) <= min) {
					$scope.service.speedmin = min;
				} else if (parseFloat($scope.service.speed) >= max) {
					$scope.service.speedmax = max;
				}
			}
			if (parseFloat($scope.service.speed) % 1 >= 0.5 || parseFloat($scope.service.speedmin) % 1 >= 0.5 || parseFloat($scope.service.speedmax) % 1 >= 0.5) {
				var servicespeed = Math.ceil(parseFloat($scope.service.speed));
				var servicespeedmin = Math.ceil(parseFloat($scope.service.speedmin));
				var servicespeedmax = Math.ceil(parseFloat($scope.service.speedmax));
				//$scope.service.speed =servicespeed.toFixed(2);
			} else {
				var servicespeed = parseFloat($scope.service.speed);
				var servicespeedmin = Math.ceil(parseFloat($scope.service.speedmin));
				var servicespeedmax = Math.ceil(parseFloat($scope.service.speedmax));
				//$scope.service.speed =servicespeed.toFixed(2);
			}
			//var streaming_hrs = $scope.service.distanceIn / $scope.service.speed;
			if (speed <= servicespeed || speed <= servicespeedmin || speed <= servicespeedmax) {
				var IFOConsumptionatSea = mainengcons + auxengcons;
				//var IFOConsumptionatPortIdle = (auxengcons * parseFloat($scope.service.porttimeDays)) / 24;
				var ifoseaAuto = parseFloat(IFOConsumptionatSea);
				//$scope.service.ifoport = IFOConsumptionatPortIdle.toFixed(2);
			}
		}

		if (ifoseaAuto === parseFloat($scope.service.ifosea)) {
			$scope.service.vesselconEntry = 'A'
		} else {
			$scope.service.vesselconEntry = 'M'
		}

	});

	$scope.$watchCollection('[service.totalCost,service.teusUtilization]', function(newVal, oldVal) {
		if ($scope.service.totalCost != '' || $scope.service.teusUtilization != '') {
			$scope.service.slotperTeus = (parseFloat($scope.checkIsNaN(parseFloat($scope.service.totalCost))) / parseFloat($scope.checkIsNaN(parseFloat($scope.service.teusUtilization)))).toFixed(2);
		}
	});

	$scope.checkIsNaN = function(value) {
		if (isNaN(value))
			value = 0

		return value;
	}

	//Refersh Con.
	$scope.refershCon = function(Vessel) {

		$http.get('app/portrotation/getvesseldetails?vesselCode=' + Vessel).success(function(data) {
			if (data.getvesselconsumption && data.getvesselconsumption.length > 0) {
				$scope.getvesselconsumption = data.getvesselconsumption;
				$scope.tempList = angular.copy($scope.getvesselconsumption);
				//$scope.service.vesselconcheck = false;
				$scope.service.vesselconcheckalert = false;
				$scope.service.vesselconDraft = 'YES';

				for (var j = 0; j < $scope.getvesselconsumption.length; j++) {
					//var servicespeed = parseFloat($scope.service.speed);
					var speed = parseFloat($scope.getvesselconsumption[j].speed);
					var mainengcons = parseFloat($scope.getvesselconsumption[j].main_eng_cons);
					var auxengcons = parseFloat($scope.getvesselconsumption[j].aux_eng_cons);
					var min = parseFloat($scope.getvesselconsumption[0].speed);
					var max = parseFloat($scope.getvesselconsumption[$scope.getvesselconsumption.length - 1].speed);

					if (parseFloat($scope.service.speed) >= min && parseFloat($scope.service.speed) <= max) {
						$scope.service.speed = parseFloat($scope.service.speed).toFixed(2);
					}
					else {
						if (parseFloat($scope.service.speed) <= min) {
							$scope.service.speedmin = min;
						} else if (parseFloat($scope.service.speed) >= max) {
							$scope.service.speedmax = max;
						}
					}
					if (parseFloat($scope.service.speed) % 1 >= 0.5 || parseFloat($scope.service.speedmin) % 1 >= 0.5 || parseFloat($scope.service.speedmax) % 1 >= 0.5) {
						var servicespeed = Math.ceil(parseFloat($scope.service.speed));
						var servicespeedmin = Math.ceil(parseFloat($scope.service.speedmin));
						var servicespeedmax = Math.ceil(parseFloat($scope.service.speedmax));
						//$scope.service.speed =servicespeed.toFixed(2);
					} else {
						var servicespeed = parseFloat($scope.service.speed);
						var servicespeedmin = Math.ceil(parseFloat($scope.service.speedmin));
						var servicespeedmax = Math.ceil(parseFloat($scope.service.speedmax));
						//$scope.service.speed =servicespeed.toFixed(2);
					}
					//var streaming_hrs = $scope.service.distanceIn / $scope.service.speed;
					if (speed <= servicespeed || speed <= servicespeedmin || speed <= servicespeedmax) {
						var IFOConsumptionatSea = mainengcons + auxengcons;
						//var IFOConsumptionatPortIdle = (auxengcons * parseFloat($scope.service.porttimeDays)) / 24;
						$scope.service.ifosea = IFOConsumptionatSea.toFixed(2);
						//$scope.service.ifoport = IFOConsumptionatPortIdle.toFixed(2);
					}
				}

				//Sea Time in Days * IFO Consumption at Sea
				$scope.service.seaCons = ($scope.service.ifosea * $scope.service.seatimeDays).toFixed(2);
				//$scope.service.portCons = ($scope.service.ifoport * $scope.service.porttimeDays).toFixed(2);
				$scope.service.rvcharterHire = ($scope.service.voyageDays * $scope.service.chireDays).toFixed(2);

				$scope.ProjectDccalc($scope.service.ifosea, $scope.service.seatimeDays, $scope.service.mgosea, $scope.service.mdrateperton,
					$scope.service.mdconsumptiontonport, $scope.service.mdtonPort, $scope.service.ifoport, $scope.service.porttimeDays,
					$scope.service.mgoport, $scope.service.iforateperton, $scope.service.ifoconsumptiontonSea, $scope.service.ifotonPort)


			} else {
				$scope.getvesselconsumption = '';
				//$scope.service.vesselconcheck = true;
				$scope.service.vesselconcheckalert = true;
				$scope.service.vesselconDraft = 'NO';
			}
		}).error(function(data) {
		});


	}


	//Calc


	//Export Excel
	$scope.exportExcel = function(ServiceReportForm, service) {


		var test = service.serviceNo;
		//var port = service.portName;

		$http.post('app/portrotation/exportExcel?sNo=' + test + '&port=' + $scope.service.portName).success(function(result) {

			if (result.filePath != null) {
				$scope.fileUrl = result.filePath;
				$scope.downloadFilePath = result.filePath.split("/");
				$scope.actualLength = $scope.downloadFilePath.length;
				$scope.fileLength = $scope.actualLength - 1;
				$scope.downloadFile = $scope.downloadFilePath[$scope.fileLength];
				console.log($scope.downloadFile)

				logger.logSuccess("Exported successfully!");
				$('#projectDeclarationDetail').attr('href', 'filePath/' + $scope.downloadFile);
				$("#projectDeclarationDetail").bind('click', function() {
				});
				$('#projectDeclarationDetail').simulateClick('click');
			}

		}).error(function(data) {
			logger.logError("Unable to fetch");
		});

	}

	$.fn.simulateClick = function() {
		return this.each(function() {
			if ('createEvent' in document) {
				var doc = this.ownerDocument, evt = doc
					.createEvent('MouseEvents');
				evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0,
					0, 0, 0, false, false, false, false, 0, null);
				this.dispatchEvent(evt);
			} else {
				this.click(); // IE
			}
		});
	}

});