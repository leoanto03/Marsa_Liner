app.controller('SwapmasterAddCtrl', function($scope, $rootScope, $stateParams, $timeout, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService) {


	$scope.swapmaster = {
		swapDec: '',
		partners: '',
		lpartners: '',
		swapType: '',
		cycles: '',
		swapMasterList: [{
			gfsCycleFrom: '',
					masterCycle: '',
			gfsCycleId: 1,
			cycleFrom: 1,
			cycleTo: '',
			showMaster: true,
			tabList: [{
				title: 'MASTER CYCLE - 1'
			}],
			charges: [{
				chargesDetails: [{
					select: '',
					gfssector: '',
					gfsallocation: '',
					gfsPartners: '',
					gfscon45: '',
					gfscustPay:'',
					vesselDet: [{
						selectVessel: '',
						gfsteus: 0,
						gfston: 0,
						gfsperTeu: 0,
						gfsVessel: '',
						gfsVesselCap: 0
					}],
					polPodList: [{
						selectPol: '',
						gfspol: '',
						gfspod: '',
						gfsPortList: []
					}],
					gfsCycleFrom: '',
					gfsCycleTo: '',
					rowheader: []
				}],
				chargesDetailsNew: [{
					select: '',
					nongfssector: '',
					nongfsallocation: '',
					nongfsPartners: '',
					nongfscon45: '',
					nongfscustPay:'',
					vesselDetNew: [{
						selectVessel: '',
						nongfsteus: 0,
						nongfston: 0,
						nongfsperTeu: 0,
						nongfsVessel: '',
						nongfsVesselCap: 0
					}],
					polPodListNew: [{
						selectPol: '',
						nongfspol: '',
						nongfspod: '',
						nongfsPortList: []
					}],
					nongfsCycleFrom: '',
					nongfsCycleTo: '',
					rowheader: []
				}]
			}]
		}]
	}

	$scope.edit = false;

	$scope.vesselOperList = [];
	$scope.slotList = [];
	$scope.payerList = []
	$scope.swaptypeList = [];
	$scope.sectorList = [];
	$scope.allocationList = [];
	$scope.polList = [];
	$scope.con45List = [];
	$scope.vesselList = [];
	$scope.nonvesselList = [];


	$scope.dropdown = function() {
		$scope.slot = [];
		$http.post('app/swapdeclaration/mloslot').success(function(data) {
			$scope.slotList = data.lSwapDeclarationBean;
			$scope.cleardata('partners');
		}).error(function(data) {
		});

		$http.post('voyage/planVoyage/getVesselOperator').success(function(data) {
			$scope.vesselOperList = data.mloShortNameList;

		}).error(function(data) {

		});

		$http.post('app/swapdeclaration/getSectorList').success(function(data) {
			$scope.sectorList = data.lSwapDeclarationBean;
		}).error(function(data) {
		});

		$http.post('app/swapmaster/getPort').success(function(data) {
			$scope.polList = data.portList;
		}).error(function(data) {
		});

		$scope.getAllocation = function() {

			var data = {};
			data["id"] = "ROB";
			data["text"] = "ROB";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "POL-POD WISE";
			data["text"] = "POL-POD WISE";
			$scope.allocationList.push(data);
		}

		$scope.getTypeList = function() {

			var data = {};
			data["id"] = "RVC";
			data["text"] = "RVC";
			$scope.swaptypeList.push(data);
			data = {};
			data["id"] = "TEU WISE";
			data["text"] = "TEU WISE";
			$scope.swaptypeList.push(data);
		}

		$scope.getConList = function() {

			var data = {};
			data["id"] = "2";
			data["text"] = "2";
			$scope.con45List.push(data);
			data = {};
			data["id"] = "2.25";
			data["text"] = "2.25";
			$scope.con45List.push(data);
			data = {};
			data["id"] = "2.5";
			data["text"] = "2.5";
			$scope.con45List.push(data);
			data = {};
			data["id"] = "3";
			data["text"] = "3";
			$scope.con45List.push(data);
		}

		$scope.getConList();
		$scope.getAllocation();
		$scope.getTypeList();
	}

	$scope.dropdown();
	
	$scope.parseMasterCycle = function(item) {
  // Extract the number after the hyphen and convert it to an integer
  return parseInt(item.gfsCycleId, 10);
};

	$scope.cleardata = function(id) {
		$timeout(function() {
			//  $("#"+id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}

	$scope.generateSel = function(id) {
		$("#" + id).multiselect({
			maxHeight: 200,
			includeSelectAllOption: true,
			disableIfEmpty: true,
			enableCaseInsensitiveFiltering: true,
			onDropdownHide: function(event) {

			}
		});
	}

	$scope.generateSel('partners');


	var len = 0;
	$scope.addCycle = function() {

		debugger;
		$scope.show = true;

		if ($scope.swapmaster.swapDec != undefined && $scope.swapmaster.swapDec != '' && $scope.swapmaster.swapType != undefined && $scope.swapmaster.swapType != '') {

			if ($scope.swapmaster.swapMasterList[0].gfsCycleFrom == undefined || $scope.swapmaster.swapMasterList[0].gfsCycleFrom == '') {
				$scope.swapmaster.swapMasterList[0].gfsCycleFrom = 'CYCLE - 1';
				$scope.swapmaster.swapMasterList[0].masterCycle = $scope.swapmaster.swapMasterList[0].tabList[0].title;
			} else {

				if (len == 0) {
					len = $scope.swapmaster.swapMasterList[0].tabList.length + 1;
					var numLbl = '' + ((len > 9) ? '' : '') + String(len);

					/*var swapDeclarobj = {
						gfsCycleFrom: '',
						gfsCycleId: numLbl,
						cycleFrom: '',
						cycleTo: '',
						tabList: [{
							title: 'CYCLE - ' + numLbl + ''
						}],
						charges: [{
							chargesDetails: [{
								select: '',
								gfssector: '',
								gfsallocation: '',
								gfsPartners: '',
								gfscon45: '',
								vesselDet: [{
									selectVessel: '',
									gfsteus: 0,
									gfston: 0,
									gfsperTeu: 0,
									gfsVessel: '',
									gfsVesselCap: 0
								}],
								polPodList: [{
									selectPol:'',
									gfspol: '',
									gfspod: '',
									gfsPortList: []
								}],
								gfsCycleFrom: '',
								gfsCycleTo: '',
								rowheader: []
							}],
							chargesDetailsNew: [{
								select: '',
								nongfssector: '',
								nongfsallocation: '',
								nongfsPartners: '',
								nongfscon45: '',
								vesselDetNew: [{
									selectVessel: '',
									nongfsteus: 0,
									nongfston: 0,
									nongfsperTeu: 0,
									nongfsVessel: '',
									nongfsVesselCap: 0
								}],
								polPodListNew: [{
									selectPol:'',
									nongfspol: '',
									nongfspod: '',
									nongfsPortList:[]
								}],
								nongfsCycleFrom: '',
								nongfsCycleTo: '',
								rowheader: []
							}]
						}]
					};*/

				var swapDeclarobj = {};
			if ($scope.swapmaster.swapMasterList[0].cycleTo != 'NaN') {
				swapDeclarobj = {
					gfsCycleFrom: '',
					masterCycle: '',
					gfsCycleId: numLbl,
					cycleFrom: parseInt($scope.swapmaster.swapMasterList[0].cycleTo) + 1,
					cycleTo: '',
					showMaster: true,
					tabList: [{
						title: 'MASTER CYCLE - ' + numLbl + ''
					}],
					charges: angular.copy($scope.swapmaster.swapMasterList[0].charges)
				};
			} else {
				swapDeclarobj = {
					gfsCycleFrom: '',
					masterCycle: '',
					gfsCycleId: numLbl,
					cycleFrom: '',
					cycleTo: '',
					showMaster: true,
					tabList: [{
						title: 'MASTER CYCLE - ' + numLbl + ''
					}],
					charges: angular.copy($scope.swapmaster.swapMasterList[0].charges)
				};
			}

			$scope.swapmaster.swapMasterList.unshift(swapDeclarobj);
			$scope.swapmaster.swapMasterList[0].gfsCycleFrom = 'CYCLE - ' + numLbl + '';
			$scope.swapmaster.swapMasterList[0].masterCycle = $scope.swapmaster.swapMasterList[0].tabList[0].title;

				} else {

					len = len + 1;
					var numLbl = '' + ((len > 9) ? '' : '') + String(len);

					/*var swapDeclarobj = {
						gfsCycleFrom: '',
						gfsCycleId: numLbl,
						cycleFrom: '',
						cycleTo: '',
						tabList: [{
							title: 'CYCLE - ' + numLbl + ''
						}],
						charges: [{
							chargesDetails: [{
								select: '',
								gfssector: '',
								gfsallocation: '',
								gfsPartners: '',
								gfscon45: '',
								vesselDet: [{
									selectVessel: '',
									gfsteus: 0,
									gfston: 0,
									gfsperTeu: 0,
									gfsVessel: '',
									gfsVesselCap: 0
								}],
								polPodList: [{
									selectPol: '',
									gfspol: '',
									gfspod: '',
									gfsPortlist: []
								}],
								gfsCycleFrom: '',
								gfsCycleTo: '',
								rowheader: []
							}],
							chargesDetailsNew: [{
								select: '',
								nongfssector: '',
								nongfsallocation: '',
								nongfsPartners: '',
								nongfscon45: '',
								vesselDetNew: [{
									selectVessel: '',
									nongfsteus: 0,
									nongfston: 0,
									nongfsperTeu: 0,
									nongfsVessel: '',
									nongfsVesselCap: 0
								}],
								polPodListNew: [{
									selectPol: '',
									nongfspol: '',
									nongfspod: '',
									nongfsPortList: []
								}],
								nongfsCycleFrom: '',
								nongfsCycleTo: '',
								rowheader: []
							}]
						}]
					};

					$scope.swapmaster.swapMasterList.unshift(swapDeclarobj);
					$scope.swapmaster.swapMasterList[0].gfsCycleFrom = $scope.swapmaster.swapMasterList[0].tabList[0].title;*/
					
					var swapDeclarobj = {};
			if ($scope.swapmaster.swapMasterList[0].cycleTo != 'NaN') {
				swapDeclarobj = {
					gfsCycleFrom: '',
					masterCycle: '',
					gfsCycleId: numLbl,
					cycleFrom: parseInt($scope.swapmaster.swapMasterList[0].cycleTo) + 1,
					cycleTo: '',
					showMaster: true,
					tabList: [{
						title: 'MASTER CYCLE - ' + numLbl + ''
					}],
					charges: angular.copy($scope.swapmaster.swapMasterList[0].charges)
				};
			} else {
				swapDeclarobj = {
					gfsCycleFrom: '',
					masterCycle: '',
					gfsCycleId: numLbl,
					cycleFrom: '',
					cycleTo: '',
					showMaster: true,
					tabList: [{
						title: 'MASTER CYCLE - ' + numLbl + ''
					}],
					charges: angular.copy($scope.swapmaster.swapMasterList[0].charges)
				};
			}

			$scope.swapmaster.swapMasterList.unshift(swapDeclarobj);
			$scope.swapmaster.swapMasterList[0].gfsCycleFrom = 'CYCLE - ' + numLbl + '';
			$scope.swapmaster.swapMasterList[0].masterCycle = $scope.swapmaster.swapMasterList[0].tabList[0].title;

				}
			}
		} else {
			logger.logError("Please select Swap and its type!");
		}

	};


	$scope.addRow = function(tables) {
		var table = {
			select: '',
			gfssector: '',
			gfsallocation: '',
			gfsPartners: '',
			gfscon45: '',
			gfscustPay:'',
			vesselDet: [{
				selectVessel: '',
				gfsteus: 0,
				gfston: 0,
				gfsperTeu: 0,
				gfsVessel: '',
				gfsVesselCap: 0
			}],
			polPodList: [{
				selectPol: '',
				gfspol: '',
				gfspod: '',
				gfsPortList: []
			}],
			gfsCycleFrom: '',
			gfsCycleTo: '',
			rowheader: []
		};
		tables.chargesDetails.push(table);

	}

	$scope.addRowNew = function(tables) {
		var table = {
			select: '',
			nongfssector: '',
			nongfsallocation: '',
			nongfsPartners: '',
			nongfscon45: '',
			nongfscustPay:'',
			vesselDetNew: [{
				selectVessel: '',
				nongfsteus: 0,
				nongfston: 0,
				nongfsperTeu: 0,
				nongfsVessel: '',
				nongfsVesselCap: 0
			}],
			polPodListNew: [{
				selectPol: '',
				nongfspol: '',
				nongfspod: '',
				nongfsPortlist: []
			}],
			nongfsCycleFrom: '',
			nongfsCycleTo: '',
			rowheader: []
		};
		tables.chargesDetailsNew.push(table);
	}

	$scope.addPol = function(row) {
		var table = {
			selectPol: '',
			gfspol: '',
			gfspod: '',
			gfsPortList: []
		};

		$http.post('app/swapmaster/getPort?service=' + row.gfssector).success(function(data) {
			table.gfsPortList = data.portList;
		}).error(function(data) {
		});
		row.polPodList.push(table);

	}

	$scope.addPolNew = function(row) {
		var table = {
			selectPol: '',
			nongfspol: '',
			nongfspod: '',
			nongfsPortList: []
		};

		$http.post('app/swapmaster/getPort?service=' + row.nongfssector).success(function(data) {
			table.nongfsPortList = data.portList;
		}).error(function(data) {
		});

		row.polPodListNew.push(table);
	}

	$scope.addVesselDet = function(trxIndex, trIndex, row, refID) {

		if (refID == 'MARSALINER') {

			var len = row.vesselDet.length;

			var charTable = {
				selectVessel: '',
				gfsteus: 0,
				gfston: 0,
				gfsperTeu: 0,
				gfsVessel: '',
				gfsVesselCap: 0
			}

			row.vesselDet[len] = charTable;

		} else {

			var len = row.vesselDetNew.length;

			var charTable = {
				selectVessel: '',
				nongfsteus: 0,
				nongfston: 0,
				nongfsperTeu: 0,
				nongfsVessel: '',
				nongfsVesselCap: 0
			}

			row.vesselDetNew[len] = charTable;

		}
	};

	$scope.removeVesselDet = function(trxIndex, trIndex, row, refID) {

		$scope.tablerow = [];

		if (refID == 'MARSALINER') {

			angular.forEach(row.vesselDet, function(obj, index) {

				var check = obj.selectVessel;
				if (check == undefined || check == "" || check == false) {
					$scope.tablerow.push(obj);
				} else {
					//logger.logError("Please select any one of the checkboxes provided for selecting partners!");
				}
			});

			row.vesselDet = $scope.tablerow;

		} else {

			angular.forEach(row.vesselDetNew, function(obj, index) {

				var check = obj.selectVessel;
				if (check == undefined || check == "" || check == false) {
					$scope.tablerow.push(obj);
				} else {
					//logger.logError("Please select any one of the checkboxes provided for selecting partners!");
				}
			});

			row.vesselDetNew = $scope.tablerow;

		}
	};


	$scope.onSubmit = function(quotationForm, swapDeclar) {

		var ct = "";
		angular.forEach($scope.swapmaster.lpartners, function(item, key) {
			if (ct == "") {
				ct = "'" + item + "'";
			} else {
				ct += ",'" + item + "'";
			}
			$scope.swapmaster.partners = ct;
		});

		angular.forEach($scope.swapmaster.swapMasterList, function(row, index) {

			if ($scope.swapmaster.cycles == undefined || $scope.swapmaster.cycles == '') {
				$scope.swapmaster.cycles = row.gfsCycleFrom;
			} else {
				$scope.swapmaster.cycles = $scope.swapmaster.cycles + ',' + row.gfsCycleFrom;
			}
			
			if(row.cycleTo == undefined || row.cycleTo == null || isNaN(row.cycleTo)){
				row.cycleTo = '';
			}
			
		});

		if ($scope.swapmaster.swapDec == undefined || $scope.swapmaster.swapDec == '') {
			logger.logError("Please Input Swap Name!");
		} else if ($scope.swapmaster.partners == undefined || $scope.swapmaster.partners == '') {
			logger.logError("Please select Partners!");
		} else if ($scope.swapmaster.swapType == undefined || $scope.swapmaster.swapType == '') {
			logger.logError("Please select Swap Type!");
		} else {
			$http.post('app/swapmaster/saveSwap ', $scope.swapmaster).success(function(data) {

				if (data) {
					logger.logSuccess("Data Saved Successfully");
					$location.path('/swapmaster');
				} else {
					logger.logError("Error in Save!");
				}

			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		}


	}

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}

	$scope.cancel = function() {
		$location.path("/swapmaster");

	};

	$scope.removeRow = function(table) {
		$scope.tablerow = [];
		angular.forEach(table.chargesDetails, function(row, index) {
			var check = row.select;// $('#section' + index + ':checked').val();
			console.log(index);
			if (check == undefined || check == "" || check == false) {
				$scope.tablerow.push(row);
			} else {

			}
		});
		table.chargesDetails = $scope.tablerow;
	};

	$scope.removeRowNew = function(table) {
		$scope.tablerow = [];
		angular.forEach(table.chargesDetailsNew, function(row, index) {
			var check = row.select;// $('#section' + index + ':checked').val();
			console.log(index);
			if (check == undefined || check == "" || check == false) {
				$scope.tablerow.push(row);
			} else {

			}
		});
		table.chargesDetailsNew = $scope.tablerow;
	};

	$scope.removePol = function(row) {
		$scope.tablerow = [];
		angular.forEach(row.polPodList, function(obj, index) {
			var check = obj.selectPol;// $('#section' + index + ':checked').val();
			console.log(index);
			if (check == undefined || check == "" || check == false) {
				$scope.tablerow.push(obj);
			} else {

			}
		});
		row.polPodList = $scope.tablerow;
	};

	$scope.removePolNew = function(row) {
		$scope.tablerow = [];
		angular.forEach(row.polPodListNew, function(obj, index) {
			var check = obj.selectPol;// $('#section' + index + ':checked').val();
			console.log(index);
			if (check == undefined || check == "" || check == false) {
				$scope.tablerow.push(obj);
			} else {

			}
		});
		row.polPodListNew = $scope.tablerow;
	};
	
	$scope.removeMasterCycle = function(trxind,objBean){
		$scope.tablerow = [];
		angular.forEach($scope.swapmaster.swapMasterList, function(obj, index) {
			console.log(index);
			if (trxind < index) {
				$scope.tablerow.push(obj);
			} else {

			}
		});
		$scope.swapmaster.swapMasterList = $scope.tablerow;		
	}

});
app.controller('swapMasterEditCtrl', function($scope, $rootScope, $stateParams, $timeout, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService) {
	
	$scope.swapmaster = {
		swapDec: '',
		partners: '',
		lpartners: '',
		swapType: '',
		cycles: '',
		swapMasterList: [{
			gfsCycleFrom: '',
			masterCycle: '',
			gfsCycleId: 1,
			cycleFrom: '',
			cycleTo: '',
			showMaster:true,
			tabList: [{
				title: 'CYCLE - 1'
			}],
			charges: []
		}]
	}

	$scope.edit = true;
	$scope.show = true;

	$scope.vesselOperList = [];
	$scope.slotList = [];
	$scope.swaptypeList = [];
	$scope.sectorList = [];
	$scope.allocationList = [];
	$scope.polList = [];
	$scope.con45List = [];
	$scope.vesselList = [];
	$scope.nonvesselList = [];
	
	$scope.parseMasterCycle = function(item) {
  // Extract the number after the hyphen and convert it to an integer
  return parseInt(item.gfsCycleId, 10);
};


	$scope.dropdown = function() {
		$scope.slot = [];
		$http.post('app/swapdeclaration/mloslot').success(function(data) {
			$scope.slotList = data.lSwapDeclarationBean;
		}).error(function(data) {
		});

		$http.post('voyage/planVoyage/getVesselOperator').success(function(data) {
			$scope.vesselOperList = data.mloShortNameList;

		}).error(function(data) {

		});

		$http.post('app/swapdeclaration/getSectorList').success(function(data) {
			$scope.sectorList = data.lSwapDeclarationBean;
		}).error(function(data) {
		});



		$scope.getAllocation = function() {

			var data = {};
			data["id"] = "ROB";
			data["text"] = "ROB";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "POL-POD WISE";
			data["text"] = "POL-POD WISE";
			$scope.allocationList.push(data);
		}

		$scope.getTypeList = function() {

			var data = {};
			data["id"] = "RVC";
			data["text"] = "RVC";
			$scope.swaptypeList.push(data);
			data = {};
			data["id"] = "TEU WISE";
			data["text"] = "TEU WISE";
			$scope.swaptypeList.push(data);
		}

		$scope.getConList = function() {

			var data = {};
			data["id"] = "2";
			data["text"] = "2";
			$scope.con45List.push(data);
			data = {};
			data["id"] = "2.25";
			data["text"] = "2.25";
			$scope.con45List.push(data);
			data = {};
			data["id"] = "2.5";
			data["text"] = "2.5";
			$scope.con45List.push(data);
			data = {};
			data["id"] = "3";
			data["text"] = "3";
			$scope.con45List.push(data);
		}

		$scope.getConList();
		$scope.getAllocation();
		$scope.getTypeList();
	}

	$scope.dropdown();

	$scope.cleardata = function(id) {
		$timeout(function() {
			//  $("#"+id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}

	$scope.generateSel = function(id) {

		$("#" + id).multiselect({
			maxHeight: 200,
			includeSelectAllOption: true,
			selectAllText: 'Select All',
			enableFiltering: true,
			enableCaseInsensitiveFiltering: true,
			filterPlaceholder: 'Search',
			onDropdownHide: function(event) {

			}
		});
	}

	$scope.generateSel('partners');

	$scope.addRow = function(tables) {
		var table = {
			select: '',
			gfssector: '',
			gfsallocation: '',
			gfsPartners: '',
			gfscon45: '',
			gfscustPay:'',
			vesselDet: [{
				selectVessel: '',
				gfsteus: 0,
				gfston: 0,
				gfsperTeu: 0,
				gfsVessel: '',
				gfsVesselCap: 0
			}],
			polPodList: [{
				selectPol: '',
				gfspol: '',
				gfspod: '',
				gfsPortList: []
			}],
			gfsCycleFrom: '',
			gfsCycleTo: '',
			rowheader: []
		};
		tables.chargesDetails.push(table);

	}

	$scope.addRowNew = function(tables) {
		var table = {
			select: '',
			nongfssector: '',
			nongfsallocation: '',
			nongfsPartners: '',
			nongfscon45: '',
			nongfscustPay:'',
			vesselDetNew: [{
				selectVessel: '',
				nongfsteus: 0,
				nongfston: 0,
				nongfsperTeu: 0,
				nongfsVessel: '',
				nongfsVesselCap: 0
			}],
			polPodListNew: [{
				selectPol: '',
				nongfspol: '',
				nongfspod: '',
				nongfsPortList: []
			}],
			nongfsCycleFrom: '',
			nongfsCycleTo: '',
			rowheader: []
		};
		tables.chargesDetailsNew.push(table);
	}

	$scope.addPol = function(row) {
		var table = {
			selectPol: '',
			gfspol: '',
			gfspod: '',
			gfsPortList: []
		};

		$http.post('app/swapmaster/getPort?service=' + row.gfssector).success(function(data) {
			table.gfsPortList = data.portList;
		}).error(function(data) {
		});
		row.polPodList.push(table);

	}

	$scope.addPolNew = function(row) {
		var table = {
			selectPol: '',
			nongfspol: '',
			nongfspod: '',
			nongfsPortList: []
		};

		$http.post('app/swapmaster/getPort?service=' + row.nongfssector).success(function(data) {
			table.nongfsPortList = data.portList;
		}).error(function(data) {
		});

		row.polPodListNew.push(table);
	}

	$scope.addVesselDet = function(trxIndex, trIndex, row, refID) {

		if (refID == 'MARSALINER') {

			var len = row.vesselDet.length;

			var charTable = {
				selectVessel: '',
				gfsteus: 0,
				gfston: 0,
				gfsperTeu: 0,
				gfsVessel: '',
				gfsVesselCap: 0
			}

			row.vesselDet[len] = charTable;

		} else {

			var len = row.vesselDetNew.length;

			var charTable = {
				selectVessel: '',
				nongfsteus: 0,
				nongfston: 0,
				nongfsperTeu: 0,
				nongfsVessel: '',
				nongfsVesselCap: 0
			}

			row.vesselDetNew[len] = charTable;

		}
	};

	$scope.removeVesselDet = function(trxIndex, trIndex, row, refID) {

		$scope.tablerow = [];

		if (refID == 'MARSALINER') {

			angular.forEach(row.vesselDet, function(obj, index) {

				var check = obj.selectVessel;
				if (check == undefined || check == "" || check == false) {
					$scope.tablerow.push(obj);
				} else {
					//logger.logError("Please select any one of the checkboxes provided for selecting partners!");
				}
			});

			row.vesselDet = $scope.tablerow;

		} else {

			angular.forEach(row.vesselDetNew, function(obj, index) {

				var check = obj.selectVessel;
				if (check == undefined || check == "" || check == false) {
					$scope.tablerow.push(obj);
				} else {
					//logger.logError("Please select any one of the checkboxes provided for selecting partners!");
				}
			});

			row.vesselDetNew = $scope.tablerow;

		}
	};

	$scope.addCycle = function() {

		if (($scope.swapmaster.swapDec != undefined && $scope.swapmaster.swapDec != '' && $scope.swapmaster.swapType != undefined && $scope.swapmaster.swapType != '')) {

			var len = $scope.swapmaster.swapMasterList.length + 1;
			var numLbl = '' + ((len > 9) ? '' : '') + String(len);

			/*var swapDeclarobj = {
				gfsCycleFrom: '',
				gfsCycleId: numLbl,
				cycleFrom: '',
				cycleTo: '',
				tabList: [{
					title: 'CYCLE - ' + numLbl + ''
				}],
				charges: [{
					chargesDetails: [{
						select: '',
						gfssector: '',
						gfsallocation: '',
						gfsPartners: '',
						gfscon45: '',
						vesselDet: [{
							selectVessel: '',
							gfsteus: 0,
							gfston: 0,
							gfsperTeu: 0,
							gfsVessel: '',
							gfsVesselCap: 0
						}],
						polPodList: [{
							selectPol: '',
							gfspol: '',
							gfspod: '',
							gfsPortList: []
						}],
						gfsCycleFrom: '',
						gfsCycleTo: '',
						rowheader: []
					}],
					chargesDetailsNew: [{
						select: '',
						nongfssector: '',
						nongfsallocation: '',
						nongfsPartners: '',
						nongfscon45: '',
						vesselDetNew: [{
							selectVessel: '',
							nongfsteus: 0,
							nongfston: 0,
							nongfsperTeu: 0,
							nongfsVessel: '',
							nongfsVesselCap: 0
						}],
						polPodListNew: [{
							selectPol: '',
							nongfspol: '',
							nongfspod: '',
							nongfsPortList: []
						}],
						nongfsCycleFrom: '',
						nongfsCycleTo: '',
						rowheader: []
					}]
				}]
			};*/
			var swapDeclarobj = {};
			if ($scope.swapmaster.swapMasterList[0].cycleTo != 'NaN') {
				swapDeclarobj = {
					gfsCycleFrom: '',
					masterCycle: '',
					gfsCycleId: numLbl,
					cycleFrom: parseInt($scope.swapmaster.swapMasterList[0].cycleTo) + 1,
					cycleTo: '',
					showMaster: true,
					tabList: [{
						title: 'MASTER CYCLE - ' + numLbl + ''
					}],
					charges: angular.copy($scope.swapmaster.swapMasterList[0].charges)
				};
			} else {
				swapDeclarobj = {
					gfsCycleFrom: '',
					masterCycle: '',
					gfsCycleId: numLbl,
					cycleFrom: '',
					cycleTo: '',
					showMaster: true,
					tabList: [{
						title: 'MASTER CYCLE - ' + numLbl + ''
					}],
					charges: angular.copy($scope.swapmaster.swapMasterList[0].charges)
				};
			}

			$scope.swapmaster.swapMasterList.unshift(swapDeclarobj);
			$scope.swapmaster.swapMasterList[0].gfsCycleFrom = 'CYCLE - ' + numLbl + '';
			$scope.swapmaster.swapMasterList[0].masterCycle = $scope.swapmaster.swapMasterList[0].tabList[0].title;

		} else {
			logger.logError("Please select Swap and its type!");
		}

	};


	var swapId = $location.search().swapId;
	$scope.editlist = function() {
		$http.post('app/swapmaster/editSwap?swapId=' + swapId).success(function(data) {
			$scope.swap = data.masterBean;
			$scope.swapmaster = {
				swapDec: '',
				partners: '',
				lpartners: '',
				swapType: '',
				cycles: '',
				swapMasterList: []
			}
			$scope.swapmaster.swapDec = $scope.swap.swapDec;
			$scope.swapmaster.swapType = $scope.swap.swapType;
			$scope.swapmaster.lpartners = $scope.swap.partners.split(",");
			$scope.cleardata('partners');
			$http.post('app/swapdeclaration/mloslot').success(function(data) {
				$scope.slotList = data.lSwapDeclarationBean;
			}).error(function(data) {
			});

			$scope.swapmaster.viewpartners = $scope.swap.partners.split(",").map(function(id) {
					var found = $scope.slotList.find(function(item) {
						return item.id === id;
					});
					return found ? found.text : null;
				}).filter(function(text) {
					return text !== null;
				}).join(",");

			angular.forEach($scope.swap.swapMasterList, function(swapM, index) {

				const [firstPart, secondPart] = swapM.gfsCycleFrom.split('-');

				var chargetable = {
					gfsCycleFrom: swapM.gfsCycleFrom,
					masterCycle: 'MASTER ' + swapM.gfsCycleFrom + '',
					gfsCycleId: secondPart,
					cycleFrom: parseFloat(swapM.cycleFrom),
					cycleTo: parseFloat(swapM.cycleTo),
					showMaster: false,
					tabList: [{
						title: 'MASTER ' + swapM.gfsCycleFrom + ''
					}],
					charges: [{
						chargesDetails: [],
						chargesDetailsNew: []
					}]
				}

				angular.forEach(swapM.charges[0].chargesDetails, function(chargesDetail, tindex) {

					var table = {
						select: '',
						gfssector: chargesDetail.gfssector,
						gfsallocation: chargesDetail.gfsallocation,
						gfsPartners: chargesDetail.gfsPartners,
						gfscon45: chargesDetail.gfscon45.toString(),
						gfscustPay:chargesDetail.gfscustPay,
						vesselDet: [],
						polPodList: []
					}



					angular.forEach(chargesDetail.vesselDet, function(chargesDet, cindex) {

						var charTable = {
							selectVessel: '',
							gfsteus: chargesDet.gfsteus,
							gfston: chargesDet.gfston,
							gfsperTeu: chargesDet.gfsperTeu,
							gfsVessel: chargesDet.gfsVessel,
							gfsVesselCap: chargesDet.gfsVesselCap
						}
						table.vesselDet.push(charTable);

					});

					angular.forEach(chargesDetail.polPodList, function(chargesDet, pindex) {

						var charTablePol = {
							selectPol: '',
							gfspol: chargesDet.gfspol,
							gfspod: chargesDet.gfspod,
							gfsPortList: $scope.polList
						}

						$http.post('app/swapmaster/getPort?service=' + chargesDetail.gfssector).success(function(data) {
							charTablePol.gfsPortList = data.portList;
						}).error(function(data) {
						});

						table.polPodList.push(charTablePol);

					});

					chargetable.charges[0].chargesDetails.push(table);

				});

				angular.forEach(swapM.charges[0].chargesDetailsNew, function(chargesDetail, tindex) {

					var table = {
						select: '',
						nongfssector: chargesDetail.nongfssector,
						nongfsallocation: chargesDetail.nongfsallocation,
						nongfsPartners: chargesDetail.nongfsPartners,
						nongfscon45: chargesDetail.nongfscon45.toString(),
						nongfscustPay:chargesDetail.nongfscustPay,
						vesselDetNew: [],
						polPodListNew: []
					}



					angular.forEach(chargesDetail.vesselDetNew, function(chargesDet, cindex) {

						var charTable = {
							selectVessel: '',
							nongfsteus: chargesDet.nongfsteus,
							nongfston: chargesDet.nongfston,
							nongfsperTeu: chargesDet.nongfsperTeu,
							nongfsVessel: chargesDet.nongfsVessel,
							nongfsVesselCap: chargesDet.nongfsVesselCap
						}
						table.vesselDetNew.push(charTable);

					});

					angular.forEach(chargesDetail.polPodListNew, function(chargesDet, pindex) {

						var charTablePol = {
							selectPol: '',
							nongfspol: chargesDet.nongfspol,
							nongfspod: chargesDet.nongfspod,
							nongfsPortList: $scope.polList
						}

						$http.post('app/swapmaster/getPort?service=' + chargesDetail.nongfssector).success(function(data) {
							charTablePol.nongfsPortList = data.portList;
						}).error(function(data) {
						});

						table.polPodListNew.push(charTablePol);

					});

					chargetable.charges[0].chargesDetailsNew.push(table);

				});

				$scope.swapmaster.swapMasterList.push(chargetable);

			});
		});
	};

	setTimeout($scope.editlist(), 5000);

	$scope.onSubmit = function(SwapMasterCompForm, swapmaster) {

		//$scope.swapmaster.partners = $scope.checkundefined($scope.swapmaster.partners) ? '' : $scope.swapmaster.partners.join(",");
		$scope.swapmaster.swapId = $location.search().swapId;

		var ct = "";
		angular.forEach($scope.swapmaster.lpartners, function(item, key) {
			if (ct == "") {
				ct = "'" + item + "'";
			} else {
				ct += ",'" + item + "'";
			}
			$scope.swapmaster.partners = ct;
		});

		angular.forEach($scope.swapmaster.swapMasterList, function(row, index) {

			if ($scope.swapmaster.cycles == undefined || $scope.swapmaster.cycles == '') {
				$scope.swapmaster.cycles = row.gfsCycleFrom;
			} else {
				$scope.swapmaster.cycles = $scope.swapmaster.cycles + ',' + row.gfsCycleFrom;
			}
			
			
			if(row.cycleTo == undefined || row.cycleTo == null || isNaN(row.cycleTo)){
				row.cycleTo = '';
			}
			

		});

		if ($scope.swapmaster.swapDec == undefined || $scope.swapmaster.swapDec == '') {
			logger.logError("Please Input Swap Name!");
		} else if ($scope.swapmaster.partners == undefined || $scope.swapmaster.partners == '') {
			logger.logError("Please select Partners!");
		} else if ($scope.swapmaster.swapType == undefined || $scope.swapmaster.swapType == '') {
			logger.logError("Please select Swap Type!");
		} else {
			$http.post('app/swapmaster/updateSwap ', $scope.swapmaster).success(function(data) {

				if (data) {
					logger.logSuccess("Data Updated Successfully");
					$location.path('/swapmaster');
				} else {
					logger.logError("Error in Update!");
				}

			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		}


	}

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}

	$scope.cancel = function() {
		$location.path("/swapmaster");

	};

	$scope.removeRow = function(table) {
		$scope.tablerow = [];
		angular.forEach(table.chargesDetails, function(row, index) {
			var check = row.select;// $('#section' + index + ':checked').val();
			console.log(index);
			if (check == undefined || check == "" || check == false) {
				$scope.tablerow.push(row);
			} else {

			}
		});
		table.chargesDetails = $scope.tablerow;
	};

	$scope.removeRowNew = function(table) {
		$scope.tablerow = [];
		angular.forEach(table.chargesDetailsNew, function(row, index) {
			var check = row.select;// $('#section' + index + ':checked').val();
			console.log(index);
			if (check == undefined || check == "" || check == false) {
				$scope.tablerow.push(row);
			} else {

			}
		});
		table.chargesDetailsNew = $scope.tablerow;
	};

	$scope.removePol = function(row) {
		$scope.tablerow = [];
		angular.forEach(row.polPodList, function(obj, index) {
			var check = obj.selectPol;// $('#section' + index + ':checked').val();
			console.log(index);
			if (check == undefined || check == "" || check == false) {
				$scope.tablerow.push(obj);
			} else {

			}
		});
		row.polPodList = $scope.tablerow;
	};

	$scope.removePolNew = function(row) {
		$scope.tablerow = [];
		angular.forEach(row.polPodListNew, function(obj, index) {
			var check = obj.selectPol;// $('#section' + index + ':checked').val();
			console.log(index);
			if (check == undefined || check == "" || check == false) {
				$scope.tablerow.push(obj);
			} else {

			}
		});
		row.polPodListNew = $scope.tablerow;
	};
	
	$scope.removeMasterCycle = function(trxind,objBean){
		$scope.tablerow = [];
		angular.forEach($scope.swapmaster.swapMasterList, function(obj, index) {
			console.log(index);
			if (trxind < index) {
				$scope.tablerow.push(obj);
			} else {

			}
		});
		$scope.swapmaster.swapMasterList = $scope.tablerow;		
	}
	
	

});
app.controller('swapMasterdectableCtrl', function($scope, $rootScope, $stateParams, $timeout, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService) {


	$scope.vesselList = [];
	$scope.nonvesselList = []

	$scope.$watch('swapmaster.swapMasterList[trxIndex].charges[tIndex].chargesDetailsNew[trIndex].nongfssector', function(newVal, oldVal) {

		$http.post('app/commonUtility/getSectorVesselSwap?sectorCode=' + newVal).success(function(data) {
			$scope.vesselListNew = data;

		}).error(function(data) {

		});

		$http.post('app/swapmaster/getPort?service=' + newVal).success(function(data) {
			$scope.swapmaster.swapMasterList[$scope.trxIndex].charges[$scope.tIndex].chargesDetailsNew[$scope.trIndex].polPodListNew[0].nongfsPortList = data.portList;
		}).error(function(data) {
		});

	});

	$scope.$watch('swapmaster.swapMasterList[trxIndex].charges[tIndex].chargesDetails[trIndex].gfssector', function(newVal, oldVal) {

		$http.post('app/commonUtility/getSectorVesselSwap?sectorCode=' + newVal).success(function(data) {
			$scope.vesselList = data;

		}).error(function(data) {

		});

		$http.post('app/swapmaster/getPort?service=' + newVal).success(function(data) {
			$scope.swapmaster.swapMasterList[$scope.trxIndex].charges[$scope.tIndex].chargesDetails[$scope.trIndex].polPodList[0].gfsPortList = data.portList;
		}).error(function(data) {
		});


	});

	$scope.$watch('swapmaster.swapMasterList[trxIndex].charges[tIndex].chargesDetails[trIndex].gfsallocation', function(newVal, oldVal) {

		if (newVal == 'POL-POD WISE') {

			var sector = $scope.swapmaster.swapMasterList[$scope.trxIndex].charges[$scope.tIndex].chargesDetails[$scope.trIndex].gfssector

			$http.post('app/swapmaster/getPort?service=' + sector).success(function(data) {
				$scope.swapmaster.swapMasterList[$scope.trxIndex].charges[$scope.tIndex].chargesDetails[$scope.trIndex].polPodList[0].gfsPortList = data.portList;
			}).error(function(data) {
			});

		}

	});

	$scope.$watch('swapmaster.swapMasterList[trxIndex].charges[tIndex].chargesDetailsNew[trIndex].nongfsallocation', function(newVal, oldVal) {

		if (newVal == 'POL-POD WISE') {

			var sector = $scope.swapmaster.swapMasterList[$scope.trxIndex].charges[$scope.tIndex].chargesDetailsNew[$scope.trIndex].nongfssector

			$http.post('app/swapmaster/getPort?service=' + sector).success(function(data) {
				$scope.swapmaster.swapMasterList[$scope.trxIndex].charges[$scope.tIndex].chargesDetailsNew[$scope.trIndex].polPodListNew[0].nongfsPortList = data.portList;
			}).error(function(data) {
			});

		}

	});
	
	$scope.$watch('swapmaster.swapMasterList[trxIndex].charges[tIndex].chargesDetails[trIndex].gfsPartners', function(newVal, oldVal) {

		$http.post('app/swapmaster/getPayerList?cust=' + newVal).success(function(data) {
			$scope.payerList = data.payerList;

		}).error(function(data) {

		});

	});
	
	$scope.$watch('swapmaster.swapMasterList[trxIndex].charges[tIndex].chargesDetails[trIndex].gfsPartners', function(newVal, oldVal) {

		$http.post('app/swapmaster/getVendorList?cust=' + newVal).success(function(data) {
			$scope.vendorList = data.vendorList;

		}).error(function(data) {

		});

	});

});

app.controller('vesseltableCtrl', function($scope, $rootScope, $stateParams, $timeout, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService) {

	$scope.getCapacity = function(trxIndex, tIndex, trIndex, cIndex, newVal) {

		$http.post('app/swapmaster/getVesselCapacity?vessel=' + newVal).success(function(data) {

			$scope.swapmaster.swapMasterList[trxIndex].charges[tIndex].chargesDetails[trIndex].vesselDet[cIndex].gfsVesselCap = data;


		}).error(function(data) {

		});

	};

	$scope.getPerteu = function(trxIndex, tIndex, trIndex, cIndex) {

		$scope.swapmaster.swapMasterList[trxIndex].charges[tIndex].chargesDetails[trIndex].vesselDet[cIndex].gfston = (($scope.swapmaster.swapMasterList[trxIndex].charges[tIndex].chargesDetails[trIndex].vesselDet[cIndex].gfsperTeu) * ($scope.swapmaster.swapMasterList[trxIndex].charges[tIndex].chargesDetails[trIndex].vesselDet[cIndex].gfsteus)).toFixed(2);

	};

});

app.controller('vesseltableCtrlNew', function($scope, $rootScope, $stateParams, $timeout, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService) {

	$scope.getCapacity = function(trxIndex, tIndex, trIndex, cIndex, newVal) {

		$http.post('app/swapmaster/getVesselCapacity?vessel=' + newVal).success(function(data) {

			$scope.swapmaster.swapMasterList[trxIndex].charges[tIndex].chargesDetailsNew[trIndex].vesselDetNew[cIndex].nongfsVesselCap = data;

		}).error(function(data) {

		});

	};

	$scope.getPerteu = function(trxIndex, tIndex, trIndex, cIndex) {

		$scope.swapmaster.swapMasterList[trxIndex].charges[tIndex].chargesDetailsNew[trIndex].vesselDetNew[cIndex].nongfston = (($scope.swapmaster.swapMasterList[trxIndex].charges[tIndex].chargesDetailsNew[trIndex].vesselDetNew[cIndex].nongfsperTeu) * ($scope.swapmaster.swapMasterList[trxIndex].charges[tIndex].chargesDetailsNew[trIndex].vesselDetNew[cIndex].nongfsteus)).toFixed(2);

	};


});