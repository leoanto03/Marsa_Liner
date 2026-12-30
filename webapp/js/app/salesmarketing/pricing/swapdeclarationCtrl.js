'use strict';
app.controller('SwapdeclarationListCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $timeout, $filter, utilsService, $state) {

	$scope.hideAddIcon = true;

	$scope.getTranslationList = function() {
		$scope.showEmptyLabel = false;
		$scope.rowCollection = [];
		var url = 'app/swapDecNew/list';
		$http.get(url).success(function(data) {
			if (data.success == true) {
				$scope.rowCollection = data.swapDecList;
				angular.forEach($scope.rowCollection, function(row, index) {
					if (row.cycles == undefined || row.cycles == null || row.cycles == '') {
						row.showAdd = true;
					} else {
						row.showAdd = false;
					}

				});

			} else {
				$scope.showEmptyLabel = true;
				logger.logError("Error Please Try Again");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	};

	$scope.getTranslationList();

	$scope.addSwapDec = function(objBean) {
		$state.go('app.finance.controlscreen.swap.swapdeclarationAdd', { swapId: objBean.swapId, swapType: objBean.swapType });
	};

	$scope.EditRow = function(objBean) {
		$state.go('app.finance.controlscreen.swap.swapdeclarationedit', { swapNo: objBean });
	};
	
	$scope.ViewRow = function(objBean) {
		$state.go('app.finance.controlscreen.swap.swapdeclarationview', { swapNo: objBean });
	};

	$scope.addSwapDecExcessRate = function(objBean) {
		$state.go('app.finance.controlscreen.swap.swapexcessrateadd', { swapNo: objBean.swapDecId, swapDec: objBean.swapDec, swapType: objBean.swapType });
	}

	$scope.editSwapDecExcessRate = function(objBean) {
		$state.go('app.finance.controlscreen.swap.swapexcessrateedit', { swapNo: objBean });
	}

	$scope.deleteRow = function(swapNo, index) {

		ngDialog.openConfirm().then(function() {
			var myURL = 'app/swapDecNew/deleteSwap';
			$http({
				url: myURL,
				data: swapNo,
				method: 'post',
				dataType: 'json',
				headers: {
					'Accept': 'application/json',
					'Content-Type': 'application/json'
				}
			}).success(function(data) {
				if (data.success) {
					logger.logSuccess("Swap Declaration Deleted Successfully");
					$state.reload();
				} else {
					logger.logError("Swap Declaration Delete Unsuccessful!");
				}
			}).error(function(data) {
				logger.logSuccess("Error in Delete Swap Declaration!");
			});
		}, function(reason) {
			console.log('Modal promise rejected. Reason: ', reason);
		});

	};
});
/*app.controller('SwapDecDetailCtrl', ['$scope', function($scope) {

	var gfsswaptot = 0;
	var gfsteustot = 0;
	var partnerteustot = 0;
	var partnerswaptot = 0;
	var gfsamt = 0;
	var nongfsamt = 0;

	$scope.$watch('chargesDetails[cIndex].gfswapValue', function(newValue, oldValue) {

		angular.forEach($scope.swapDeclar.swapDeclarList, function(swapDet, tIndex) {

			gfsswaptot = 0;
			gfsteustot = 0;

			angular.forEach(swapDet.charges[0].gfscharges, function(chargeDet, index) {
				angular.forEach(chargeDet.chargesDetails, function(charge, index) {
					gfsteustot = charge.gfsteus + gfsteustot;
					gfsswaptot = parseFloat(charge.gfswapValue) + gfsswaptot;
				});
			});

			$scope.swapDeclar.swapDeclarList[tIndex].charges[0].gfsTotTeus = gfsteustot;
			$scope.swapDeclar.swapDeclarList[tIndex].charges[0].gfsTotSwap = gfsswaptot;

			if (swapDet.charges[0].nongfsTotSwap != undefined && swapDet.charges[0].nongfsTotSwap != null && swapDet.charges[0].nongfsTotSwap != '') {
				swapDet.charges[0].totDiff = swapDet.charges[0].gfsTotSwap - swapDet.charges[0].nongfsTotSwap;
			}

		});

	});

	$scope.$watch('objBean.charges[0].partnerscharges[trIndex].nongfswapValue', function(newValue, oldValue) {



		angular.forEach($scope.swapDeclar.swapDeclarList, function(swapDet, tIndex) {

			partnerteustot = 0;
			partnerswaptot = 0;

			angular.forEach(swapDet.charges[0].partnerscharges, function(chargeDet, index) {
				angular.forEach(chargeDet.chargesDetailsNew, function(charge, index) {
					partnerteustot = charge.nongfsteus + partnerteustot;
					partnerswaptot = parseFloat(charge.nongfswapValue) + partnerswaptot;
				});
			});

			$scope.swapDeclar.swapDeclarList[tIndex].charges[0].nongfsTotTeus = partnerteustot;
			$scope.swapDeclar.swapDeclarList[tIndex].charges[0].nongfsTotSwap = partnerswaptot;

			if ($scope.swapDeclar.swapDeclarList[tIndex].charges[0].gfsTotSwap != undefined && $scope.swapDeclar.swapDeclarList[tIndex].charges[0].gfsTotSwap != null && $scope.swapDeclar.swapDeclarList[tIndex].charges[0].gfsTotSwap != '') {
				$scope.swapDeclar.swapDeclarList[tIndex].charges[0].totDiff = $scope.swapDeclar.swapDeclarList[tIndex].charges[0].gfsTotSwap - $scope.swapDeclar.swapDeclarList[tIndex].charges[0].nongfsTotSwap;
			}

		});


	});

	$scope.$watch('objBean.charges[0].chargesDetails[trIndex].gfsamount', function(newValue, oldValue) {

		angular.forEach($scope.swapDeclar.swapDeclarList, function(swapDet, tIndex) {

			gfsamt = 0;

			angular.forEach(swapDet.charges[0].chargesDetails, function(chargeDet, index) {
				gfsamt = parseFloat(chargeDet.gfsamount) + gfsamt;
			});

			if (gfsamt != 0) {
				$scope.swapDeclar.swapDeclarList[tIndex].charges[0].gfsTotSwap = $scope.swapDeclar.swapDeclarList[tIndex].charges[0].gfsTotSwap + gfsamt;
			}

		});

	});

	$scope.$watch('objBean.charges[0].chargesDetailsNew[trIndex].nongfsamount', function(newValue, oldValue) {

		angular.forEach($scope.swapDeclar.swapDeclarList, function(swapDet, tIndex) {

			nongfsamt = 0;

			angular.forEach(swapDet.charges[0].chargesDetailsNew, function(chargeDet, index) {
				nongfsamt = parseFloat(chargeDet.nongfsamount) + nongfsamt;
			});

			if (nongfsamt != 0) {
				$scope.swapDeclar.swapDeclarList[tIndex].charges[0].nongfsTotSwap = $scope.swapDeclar.swapDeclarList[tIndex].charges[0].nongfsTotSwap + nongfsamt;
			}

		});
	});




}]);*/
app.controller('SwapdeclarationAddCtrl', function($scope, $rootScope, $stateParams, $timeout, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService) {

	$scope.show = false;
	$scope.partnersListGfs = [];

	$scope.swapDeclar = {
		swapType: $stateParams.swapType,
		swapDec: $stateParams.swapId,
		cycles: '',
		rowind: '',
		swapDeclarList: [{
			gfsCycleFrom: '',
			gfsCycleId:1,
			newCycle:true,
			showDeclar: true,
			tabList: [{
				title: 'CYCLE - 1'
			}],
			charges: [{
				gfscharges: [],
				partnerscharges: []
			}],
			gfsTotTeus: 0,
			gfsTotSwap: 0,
			gfsTotComp: 0,
			nongfsTotTeus: 0,
			nongfsTotSwap: 0,
			nongfsTotComp: 0,
			totDiff: 0
		}]
	};

	$scope.edit = false;
	$scope.swaptypeList = [];
	$scope.ssfVoyageList = [];
	$scope.swapList = [];

	$scope.getswap = function() {

		$http.post('app/swapDecNew/getSwapList').success(function(data) {
			$scope.swapList = data;

		}).error(function(data) {
		});

	};
	$scope.getswap();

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
	$scope.getTypeList();
	
	$scope.parseMasterCycle = function(item) {
		// Extract the number after the hyphen and convert it to an integer
		return parseInt(item.gfsCycleId, 10);
	};


	var len = 0;
	$scope.addCycle = function() {

		debugger;
		$scope.show = true;

		if ($scope.swapDeclar.swapDec != undefined && $scope.swapDeclar.swapDec != '' && $scope.swapDeclar.swapType != undefined && $scope.swapDeclar.swapType != '') {

			if ($scope.swapDeclar.swapDeclarList[0].gfsCycleFrom == undefined || $scope.swapDeclar.swapDeclarList[0].gfsCycleFrom == '') {
				$scope.swapDeclar.swapDeclarList[0].gfsCycleFrom = $scope.swapDeclar.swapDeclarList[0].tabList[0].title;
				$scope.getSwapDet(1, $scope.swapDeclar.swapDeclarList[0].gfsCycleFrom);
			} else {

				if (len == 0) {
					len = $scope.swapDeclar.swapDeclarList[0].tabList.length + 1;
					var numLbl = '' + ((len > 50) ? '' : '') + String(len);

					$http.post('app/swapDecNew/getCycleTo?swapId=' + $scope.swapDeclar.swapDec + '&cycleNo=' + len).success(function(data) {
						if (data.cycleTo == '-') {
							logger.logError("Master Data for cycles are valid upto cycle " + parseFloat(len - 1) + ". Please add another master cycle or update the master to add new declaration cycle.")
						} else {

							var swapDeclarobj = {
								gfsCycleFrom: '',
								gfsCycleId: numLbl,
								newCycle: true,
								showDeclar: true,
								tabList: [{
									title: 'CYCLE - ' + numLbl + ''
								}],
								charges: [{
									gfscharges: [],
									partnerscharges: []
								}],
								gfsTotTeus: 0,
								gfsTotSwap: 0,
								gfsTotComp: 0,
								nongfsTotTeus: 0,
								nongfsTotSwap: 0,
								nongfsTotComp: 0,
								totDiff: 0
							};

							$scope.swapDeclar.swapDeclarList.unshift(swapDeclarobj);
							$scope.swapDeclar.swapDeclarList[0].gfsCycleFrom = $scope.swapDeclar.swapDeclarList[0].tabList[0].title;
							$scope.getSwapDet(len, data.cycleTo);
						}

					}).error(function(data) {
					});


				} else {

					len = len + 1;
					var numLbl = '' + ((len > 50) ? '' : '') + String(len);

					$http.post('app/swapDecNew/getCycleTo?swapId=' + $scope.swapDeclar.swapDec + '&cycleNo=' + len).success(function(data) {
						if (data.cycleTo == '-') {
							logger.logError("Master Data for cycles are valid upto cycle " + parseFloat(len - 1) + ". Please add another master cycle or update the master to add new declaration cycle.")
						} else {

							var swapDeclarobj = {
								gfsCycleFrom: '',
								gfsCycleId: numLbl,
								newCycle: true,
								showDeclar: true,
								tabList: [{
									title: 'CYCLE - ' + numLbl + ''
								}],
								charges: [{
									gfscharges: [],
									partnerscharges: []
								}],
								gfsTotTeus: 0,
								gfsTotSwap: 0,
								gfsTotComp: 0,
								nongfsTotTeus: 0,
								nongfsTotSwap: 0,
								nongfsTotComp: 0,
								totDiff: 0
							};

							$scope.swapDeclar.swapDeclarList.unshift(swapDeclarobj);
							$scope.swapDeclar.swapDeclarList[0].gfsCycleFrom = $scope.swapDeclar.swapDeclarList[0].tabList[0].title;
							$scope.getSwapDet(len, data.cycleTo);
						}

					}).error(function(data) {
					});

				}


			}
		} else {
			logger.logError("Please select Swap and its type!");
		}

	};

	$scope.getSwapDet = function(ind, cycle) {

		var sDec = $scope.swapDeclar.swapDec;
		var sType = $scope.swapDeclar.swapType;
		$scope.list = [];

		$http.post('app/swapmaster/getSwap?swapdec=' + sDec + '&swaptype=' + sType + '&cycle=' + ind).success(function(data) {
			$scope.swap = data.masterBean;
			console.log($scope.swap);
			angular.forEach($scope.swap.charges[0].gfscharges, function(chargesDetail, index) {

				var table = {
					gfsPartners: chargesDetail.gfsPartners,
					decGfsPartner: chargesDetail.decGfsPartner,
					gfsallocation: chargesDetail.gfsallocation,
					gfsProformaTot: 0,
					gfsActualTot: 0,
					gfsswapValueTot: 0,
					chargesDetails: []
				}

				//if (ind == 0) {
				$scope.swapDeclar.swapDeclarList[0].charges[0].gfscharges.push(table);
				//} else {
				//	$scope.swapDeclar.swapDeclarList[ind - 1].charges[0].gfscharges.push(table);
				//}

				angular.forEach(chargesDetail.chargesDetails, function(obj, index) {

					if (obj.gfssector != null && obj.gfssector != "") {

						var charTable = {
							select: '',
							gfssector: obj.gfssector,
							gfsVessel: obj.gfsVessel,
							gfsVesselCap: obj.gfsVesselCap,
							gfsteus: obj.gfsteus,
							voyageDetails: [{
								selectVessel: '',
								gfsvoyage: '',
								gfsproformaCost: 0,
								gfsactualCost: 0,
								gfsswapValue: 0,
								gfsamount: 0,
								gfscomments: '',
								BlankVoyage: false
							}],
							gfspol: obj.gfspol,
							gfspod: obj.gfspod,
							voyageList: [],
							gfsvesselList: obj.gfsvesselList
						}

						$http.post('app/commonUtility/getVoyageServiceSwap?service=' + obj.gfssector + '&vessel=' + obj.gfsVessel).success(function(data) { //+ '&refId=' + 'MARSALINER'
							$scope.ssfVoyageList = data;
							charTable.voyageList = data;
						}).error(function(data) {
						});


						//if (ind == 0) {
						var gfschar = $scope.swapDeclar.swapDeclarList[0].charges[0].gfscharges.length;
						if (gfschar == 0) {
							$scope.swapDeclar.swapDeclarList[0].charges[0].gfscharges[0].chargesDetails.push(charTable);
						} else {
							$scope.swapDeclar.swapDeclarList[0].charges[0].gfscharges[gfschar - 1].chargesDetails.push(charTable);
						}

						/*	} else {
								var gfschar = $scope.swapDeclar.swapDeclarList[ind - 1].charges[0].gfscharges.length;
								if (gfschar == 0) {
									$scope.swapDeclar.swapDeclarList[ind - 1].charges[0].gfscharges[0].chargesDetails.push(charTable);
								} else {
									$scope.swapDeclar.swapDeclarList[ind - 1].charges[0].gfscharges[gfschar - 1].chargesDetails.push(charTable);
								}
							}*/
					}
				});
			});

			angular.forEach($scope.swap.charges[0].partnerscharges, function(chargesDetail, index) {

				var table = {
					nongfsPartners: chargesDetail.nongfsPartners,
					decNonGfsPartner: chargesDetail.decNonGfsPartner,
					nongfsallocation: chargesDetail.nongfsallocation,
					nongfsswapValueTot: 0,
					chargesDetailsNew: []
				}

				//if (ind == 0) {
				$scope.swapDeclar.swapDeclarList[0].charges[0].partnerscharges.push(table);
				//} else {
				//	$scope.swapDeclar.swapDeclarList[ind - 1].charges[0].partnerscharges.push(table);
				//}

				angular.forEach(chargesDetail.chargesDetailsNew, function(obj, index) {

					if (obj.nongfssector != null && obj.nongfssector != "") {

						var charTable = {
							select: '',
							nongfssector: obj.nongfssector,
							nongfsVessel: obj.nongfsVessel,
							nongfsVesselCap: obj.nongfsVesselCap,
							nongfsteus: obj.nongfsteus,
							voyageDetailsNew: [{
								selectVessel: '',
								nongfsvoyage: '',
								nongfsproformaCost: 0,
								nongfsactualCost: 0,
								nongfsswapValue: 0,
								nongfsamount: 0,
								nongfscomments: '',
								BlankVoyage: false
							}],
							nongfspol: chargesDetail.nongfspol,
							nongfspod: chargesDetail.nongfspod,
							voyageListNew: [],
							vesselList: obj.vesselList
						}

						$http.post('app/commonUtility/getVoyageServiceSwap?service=' + obj.nongfssector + '&vessel=' + obj.nongfsVessel).success(function(data) {
							$scope.ssfVoyageList1 = data;
							charTable.voyageListNew = data;
						}).error(function(data) {
						});


						//	if (ind == 0) {
						var gfschar = $scope.swapDeclar.swapDeclarList[0].charges[0].partnerscharges.length;
						if (gfschar == 0) {
							$scope.swapDeclar.swapDeclarList[0].charges[0].partnerscharges[0].chargesDetailsNew.push(charTable);
						} else {
							$scope.swapDeclar.swapDeclarList[0].charges[0].partnerscharges[gfschar - 1].chargesDetailsNew.push(charTable);
						}

						//} else {
						//	var gfschar = $scope.swapDeclar.swapDeclarList[ind - 1].charges[0].partnerscharges.length;
						//	if (gfschar == 0) {
						//		$scope.swapDeclar.swapDeclarList[ind - 1].charges[0].partnerscharges[0].chargesDetailsNew.push(charTable);
						//	} else {
						//		$scope.swapDeclar.swapDeclarList[ind - 1].charges[0].partnerscharges[gfschar - 1].chargesDetailsNew.push(charTable);
						//	}
						//}
					}
				});
			});

			$scope.calculateGFSExcess();
			$scope.calculateNONGFSExcess();
			console.log($scope.swapDeclar);


		}).error(function(data) {

		});

	};

	$scope.addVoyageDet = function(trIndex, cIndex, vIndex, obj, refID) {

		if (refID == 'MARSALINER') {

			var len = obj.voyageDetails.length;

			var charTable = {
				selectVessel: '',
				gfsvoyage: '',
				gfsproformaCost: 0,
				gfsactualCost: 0,
				gfsswapValue: 0,
				gfsamount: 0,
				gfscomments: '',
				BlankVoyage: false
			}

			obj.voyageDetails[len] = charTable;

		} else {

			var len = obj.voyageDetailsNew.length;

			var charTable = {
				selectVessel: '',
				nongfsvoyage: '',
				nongfsproformaCost: 0,
				nongfsactualCost: 0,
				nongfsswapValue: 0,
				nongfsamount: 0,
				nongfscomments: '',
				BlankVoyage: false
			}

			obj.voyageDetailsNew[len] = charTable;

		}
	};

	$scope.removeVoyageDet = function(trIndex, cIndex, vIndex, obj, refID) {

		$scope.tablerow = [];
		if (refID == 'MARSALINER') {

			angular.forEach(obj.voyageDetails, function(objvoy, index) {

				var check = objvoy.selectVessel;
				if (check == undefined || check == "" || check == false) {
					$scope.tablerow.push(objvoy);
				} else {
					//logger.logError("Please select any one of the checkboxes provided for selecting partners!");
				}
			});

			obj.voyageDetails = $scope.tablerow;

		} else {

			angular.forEach(obj.voyageDetailsNew, function(objvoy, index) {

				var check = objvoy.selectVessel;
				if (check == undefined || check == "" || check == false) {
					$scope.tablerow.push(objvoy);
				} else {
					//logger.logError("Please select any one of the checkboxes provided for selecting partners!");
				}
			});

			obj.voyageDetailsNew = $scope.tablerow;

		}
		$scope.calculateGFSExcess();
		$scope.calculateNONGFSExcess();
		$scope.calculateTot();
	};

	$scope.addVesselDet = function(trIndex, cIndex, row, refID) {

		if (refID == 'MARSALINER') {

			var len = row.chargesDetails.length;

			angular.forEach(row.chargesDetails, function(objvoy, index) {

				var check = objvoy.select;
				if (check == true) {
					row.chargesDetails[len] = angular.copy(row.chargesDetails[index]);
					row.chargesDetails[index].select = false;
					row.chargesDetails[len].select = false;
				} else {
					logger.logError("Please select any one of the checkboxes provided near to the Sector for adding Vessels!");
				}
			});

		} else {

			var len = row.chargesDetailsNew.length;

			angular.forEach(row.chargesDetailsNew, function(objvoy, index) {

				var check = objvoy.select;
				if (check == true) {
					row.chargesDetailsNew[len] = angular.copy(row.chargesDetailsNew[index]);
					row.chargesDetailsNew[index].select = false;
					row.chargesDetailsNew[len].select = false;
				} else {
					logger.logError("Please select any one of the checkboxes provided near to the Sector for adding Vessels!");
				}
			});

		}
	};

	$scope.removeVesselDet = function(trIndex, cIndex, row, refID) {

		$scope.tablerow = [];
		if (refID == 'MARSALINER') {

			angular.forEach(row.chargesDetails, function(objvoy, index) {

				var check = objvoy.select;
				if (check == undefined || check == "" || check == false) {
					$scope.tablerow.push(objvoy);
				} else {
					//logger.logError("Please select any one of the checkboxes provided for selecting partners!");
				}
			});

			row.chargesDetails = $scope.tablerow;

		} else {

			angular.forEach(row.chargesDetailsNew, function(objvoy, index) {

				var check = objvoy.select;
				if (check == undefined || check == "" || check == false) {
					$scope.tablerow.push(objvoy);
				} else {
					//logger.logError("Please select any one of the checkboxes provided for selecting partners!");
				}
			});

			row.chargesDetailsNew = $scope.tablerow;

		}
		$scope.calculateGFSExcess();
		$scope.calculateNONGFSExcess();
		$scope.calculateTot();
	};

	$scope.fetchVesselDet = function(trxIndex, objBean, cIndex, obj, partner) {

		$http.post('app/swapmaster/getVesselDet?swapdec=' + $stateParams.swapId + '&vessel=' + obj.gfsVessel + '&cycle=' + objBean.gfsCycleFrom + '&partner=' + partner).success(function(data) {
			obj.gfsVesselCap = data.gfsVesselCap;
			obj.gfsteus = data.gfsteus;
		});

		$http.post('app/commonUtility/getVoyageServiceSwap?service=' + obj.gfssector + '&vessel=' + obj.gfsVessel).success(function(data) {
			$scope.ssfVoyageList = data;
			obj.voyageList = data;
		}).error(function(data) {
		});

	}

	$scope.fetchVesselDetNew = function(trxIndex, objBean, cIndex, obj, partner) {

		$http.post('app/swapmaster/getVesselDetNew?swapdec=' + $stateParams.swapId + '&vessel=' + obj.nongfsVessel + '&cycle=' + objBean.gfsCycleFrom + '&partner=' + partner).success(function(data) {
			obj.nongfsVesselCap = data.nongfsVesselCap;
			obj.nongfsteus = data.nongfsteus;
		});

		$http.post('app/commonUtility/getVoyageServiceSwap?service=' + obj.nongfssector + '&vessel=' + obj.nongfsVessel).success(function(data) {
			$scope.ssfVoyageList1 = data;
			obj.voyageListNew = data;
		}).error(function(data) {
		});

	}
	
	$scope.fetchtot = function(tIndex, table,trIndex, row,cIndex, obj,vIndex,objVoy, refId){
		
		//$scope.fetchProformaActual(tIndex, table,trIndex, row,cIndex, obj,vIndex,objVoy, refId);
		
	}


	var swapCost = 0;
	var vesselcap = 0;
	var teustot = 0;
	var partnerref = '';
	var temp = '';
	var swapCosttemp = 0;
	var vesselcaptemp = 0;
	var teustottemp = 0;
	var temp1 = '';
	var swapCosttemp1 = 0;
	var vesselcaptemp1 = 0;
	var teustottemp1 = 0;
	var nonGfsteustot = 0;

	$scope.fetchProformaActual = function(tIndex, table, trIndex, objrow, cIndex, row, vIndex, objVoy, refId) {


		if (refId == 'MARSALINER') {
			if (row.voyageDetails[vIndex].gfsvoyage == 'BLANK VOYAGE') {

				var swap = 0;
				var cap = 0;
				row.voyageDetails[vIndex].BlankVoyage = true;
				row.voyageDetails[vIndex].gfsproformaCost = 0;
				row.voyageDetails[vIndex].gfsactualCost = 0;
				row.voyageDetails[vIndex].gfsswapValue = 0;

				angular.forEach(objrow.chargesDetails, function(rowdet, ind) {
					angular.forEach(rowdet.voyageDetails, function(voydet, vind) {
						if (voydet.gfsswapValue != 0) {
							swap = swap + parseFloat(voydet.gfsswapValue);
							cap = cap + rowdet.gfsteus;
						}

					});
				});

				angular.forEach(table.partnerscharges, function(rowdet, index) {
					if (index == trIndex) {
						angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
							angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {
								if (swap != 0 && cap != 0) {
									if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
										voydet.nongfsswapValue = ((swap / cap) * rowdetnew.nongfsteus).toFixed(2);
									} else {
										voydet.nongfsswapValue = 0;
									}
								} else {
									voydet.nongfsswapValue = 0;
								}
							});
						});

					}
				});

				$scope.calculateGFSExcess();
				$scope.calculateNONGFSExcess();

			} else {

				if (objrow.gfsallocation == 'POL-POD WISE') {

					row.voyageDetails[vIndex].gfsswapValue = 0;
					row.voyageDetails[vIndex].BlankVoyage = false;
					row.voyageDetails[vIndex].gfsamount = 0;
					row.voyageDetails[vIndex].gfscomments = '';
					row.voyageDetails[vIndex].gfsproformaCost = 0;
					row.voyageDetails[vIndex].gfsactualCost = 0;

					$scope.calculateGFSExcess();
					$scope.calculateNONGFSExcess();

				} else {
					if (objrow.chargesDetails.length <= 1) {

						$http.post('app/swapDecNew/getPartnerSwapProAct?voyage=' + row.voyageDetails[vIndex].gfsvoyage).success(function(data) {

							row.voyageDetails[vIndex].BlankVoyage = false;
							row.voyageDetails[vIndex].gfsamount = 0;
							row.voyageDetails[vIndex].gfscomments = '';
							if (row.voyageDetails[vIndex].gfsproformaCost == undefined || row.voyageDetails[vIndex].gfsproformaCost == 0) {
								row.voyageDetails[vIndex].gfsproformaCost = data.gfsproformaCost;
							}
							row.voyageDetails[vIndex].gfsactualCost = data.gfsactualCost;


							if (data.voyageClose == true) {
								row.voyageDetails[vIndex].gfsswapValue = ((row.voyageDetails[vIndex].gfsactualCost / row.gfsVesselCap) * row.gfsteus).toFixed(2);

								angular.forEach(table.partnerscharges, function(rowdet, index) {
									if (index == trIndex) {

										nonGfsteustot = 0;

										angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
											angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

												if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
													nonGfsteustot = nonGfsteustot + rowdetnew.nongfsteus;
												}

											});
										});

										angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
											angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

												if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
													voydet.nongfsswapValue = ((row.voyageDetails[vIndex].gfsswapValue / nonGfsteustot) * rowdetnew.nongfsteus).toFixed(2);
												}

											});
										});

									}
								});

							} else {
								row.voyageDetails[vIndex].gfsswapValue = ((row.voyageDetails[vIndex].gfsproformaCost / row.gfsVesselCap) * row.gfsteus).toFixed(2);

								angular.forEach(table.partnerscharges, function(rowdet, index) {
									if (index == trIndex) {

										nonGfsteustot = 0;

										angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
											angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

												if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
													nonGfsteustot = nonGfsteustot + rowdetnew.nongfsteus;
												}

											});
										});

										angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
											angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

												if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
													voydet.nongfsswapValue = ((row.voyageDetails[vIndex].gfsswapValue / nonGfsteustot) * rowdetnew.nongfsteus).toFixed(2);
												}

											});
										});

									}
								});

							}
							$scope.calculateGFSExcess();
							$scope.calculateNONGFSExcess();

						}).error(function(data) {
						});

					} else {

						$http.post('app/swapDecNew/getPartnerSwapProAct?voyage=' + row.voyageDetails[vIndex].gfsvoyage).success(function(data) {

							if (objrow.gfsPartners != partnerref) {

								if (temp == objrow.gfsPartners) {
									swapCost = swapCosttemp;
									vesselcap = vesselcaptemp;
									teustot = teustottemp;

								} else if (temp1 == objrow.gfsPartners) {
									swapCost = swapCosttemp1;
									vesselcap = vesselcaptemp1;
									teustot = teustottemp1;
								} else {
									swapCost = 0;
									vesselcap = 0;
									teustot = 0;
								}
							}

							row.voyageDetails[vIndex].BlankVoyage = false;
							row.voyageDetails[vIndex].gfsamount = 0;
							row.voyageDetails[vIndex].gfscomments = '';
							if (row.voyageDetails[vIndex].gfsproformaCost == undefined || row.voyageDetails[vIndex].gfsproformaCost == 0) {
								row.voyageDetails[vIndex].gfsproformaCost = data.gfsproformaCost;
							}
							row.voyageDetails[vIndex].gfsactualCost = data.gfsactualCost;
							vesselcap = vesselcap + row.gfsVesselCap;
							teustot = teustot + row.gfsteus;

							if (data.voyageClose == true) {

								row.voyageDetails[vIndex].gfsswapValue = ((row.voyageDetails[vIndex].gfsactualCost / row.gfsVesselCap) * row.gfsteus).toFixed(2);
								swapCost = swapCost + parseFloat(row.voyageDetails[vIndex].gfsswapValue);

							} else {

								row.voyageDetails[vIndex].gfsswapValue = ((row.voyageDetails[vIndex].gfsproformaCost / row.gfsVesselCap) * row.gfsteus).toFixed(2);
								swapCost = swapCost + parseFloat(row.voyageDetails[vIndex].gfsswapValue);

							}

							angular.forEach(table.partnerscharges, function(rowdet, index) {
								if (index == trIndex) {

									nonGfsteustot = 0;

									angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
										angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

											if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
												nonGfsteustot = nonGfsteustot + rowdetnew.nongfsteus;
											}

										});
									});

									angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
										angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

											if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
												voydet.nongfsswapValue = ((swapCost / nonGfsteustot) * rowdetnew.nongfsteus).toFixed(2);
											}

										});
									});

								}
							});

							$scope.calculateGFSExcess();
							$scope.calculateNONGFSExcess();
							partnerref = objrow.gfsPartners;

							if (temp == '') {
								temp = partnerref;
								swapCosttemp = swapCost;
								vesselcaptemp = vesselcap;
								teustottemp = teustot;
							} else {
								temp1 = partnerref;
								swapCosttemp1 = swapCost;
								vesselcaptemp1 = vesselcap;
								teustottemp1 = teustot;
							}

						}).error(function(data) {
						});

					}
				}
			}
		} else {
			if (row.voyageDetailsNew[vIndex].nongfsvoyage == 'BLANK VOYAGE') {
				row.voyageDetailsNew[vIndex].BlankVoyage = true;
				row.voyageDetailsNew[vIndex].nongfsproformaCost = 0;
				row.voyageDetailsNew[vIndex].nongfsactualCost = 0;
				row.voyageDetailsNew[vIndex].nongfsswapValue = 0;

			} else {

				if (objrow.nongfsallocation == 'POL-POD WISE') {
					row.voyageDetailsNew[vIndex].BlankVoyage = false;
					row.voyageDetailsNew[vIndex].nongfsswapValue = 0;
					row.voyageDetailsNew[vIndex].nongfsproformaCost = 0;
					row.voyageDetailsNew[vIndex].nongfsactualCost = 0;
					row.voyageDetailsNew[vIndex].nongfsamount = 0;
					row.voyageDetailsNew[vIndex].nongfscomments = '';

				} else {
					row.voyageDetailsNew[vIndex].BlankVoyage = false;
					row.voyageDetailsNew[vIndex].nongfsproformaCost = 0;
					row.voyageDetailsNew[vIndex].nongfsactualCost = 0;
					row.voyageDetailsNew[vIndex].nongfsamount = 0;
					row.voyageDetailsNew[vIndex].nongfscomments = '';
				}
			}

			$scope.calculateGFSExcess();
			$scope.calculateNONGFSExcess();

		}
		$scope.calculateTot();

	}

	$scope.calculateGFSExcess = function() {

		var gfsswaptot = 0;
		var gfsteustot = 0;
		var gfscomptot = 0;

		angular.forEach($scope.swapDeclar.swapDeclarList, function(swapDet, tIndex) {

			gfsswaptot = 0;
			gfsteustot = 0;
			gfscomptot = 0;

			angular.forEach(swapDet.charges[0].gfscharges, function(chargeDet, index) {
				angular.forEach(chargeDet.chargesDetails, function(charge, trindex) {
					angular.forEach(charge.voyageDetails, function(objcharge, vindex) {

						gfsswaptot = parseFloat(objcharge.gfsswapValue) + gfsswaptot;

						if (objcharge.gfsamount != undefined && objcharge.gfsamount != '') {
							gfscomptot = gfscomptot + parseFloat(objcharge.gfsamount);
						}
					});

					gfsteustot = charge.gfsteus + gfsteustot;

				});
			});

			$scope.swapDeclar.swapDeclarList[tIndex].gfsTotTeus = gfsteustot;
			$scope.swapDeclar.swapDeclarList[tIndex].gfsTotSwap = gfsswaptot.toFixed(2);
			$scope.swapDeclar.swapDeclarList[tIndex].gfsTotComp = gfscomptot;

			//if (swapDet.nongfsTotSwap != undefined && swapDet.nongfsTotSwap != null && swapDet.nongfsTotSwap != '') {
			//	swapDet.totDiff = swapDet.gfsTotSwap - swapDet.nongfsTotSwap;
			//}

		});

	}

	$scope.calculateNONGFSExcess = function() {

		var partnerteustot = 0;
		var partnerswaptot = 0;
		var nongfscomptot = 0;

		angular.forEach($scope.swapDeclar.swapDeclarList, function(swapDet, tIndex) {

			partnerteustot = 0;
			partnerswaptot = 0;
			nongfscomptot = 0;

			angular.forEach(swapDet.charges[0].partnerscharges, function(chargeDet, index) {
				angular.forEach(chargeDet.chargesDetailsNew, function(charge, index) {
					angular.forEach(charge.voyageDetailsNew, function(objcharge, index) {
						
						if (objcharge.nongfsvoyage == 'BLANK VOYAGE') {
							//partnerswaptot = 0;
						} else {
							partnerswaptot = parseFloat(objcharge.nongfsswapValue) + partnerswaptot;
						}

						if (objcharge.nongfsamount != undefined && objcharge.nongfsamount != '') {
							nongfscomptot = nongfscomptot + parseFloat(objcharge.nongfsamount);
						}

					});

					partnerteustot = charge.nongfsteus + partnerteustot;

				});
			});

			$scope.swapDeclar.swapDeclarList[tIndex].nongfsTotTeus = partnerteustot;
			$scope.swapDeclar.swapDeclarList[tIndex].nongfsTotSwap = partnerswaptot.toFixed(2);
			$scope.swapDeclar.swapDeclarList[tIndex].nongfsTotComp = nongfscomptot;
			
			/*if($scope.swapDeclar.swapDeclarList[tIndex].nongfsTotComp != undefined && $scope.swapDeclar.swapDeclarList[tIndex].nongfsTotComp != null && $scope.swapDeclar.swapDeclarList[tIndex].nongfsTotComp > 0){
				$scope.swapDeclar.swapDeclarList[tIndex].gfsTotSwap = ($scope.swapDeclar.swapDeclarList[tIndex].gfsTotSwap - $scope.swapDeclar.swapDeclarList[tIndex].nongfsTotComp).toFixed(2);
			}*/

			//if ($scope.swapDeclar.swapDeclarList[tIndex].gfsTotSwap != undefined && $scope.swapDeclar.swapDeclarList[tIndex].gfsTotSwap != null && $scope.swapDeclar.swapDeclarList[tIndex].gfsTotSwap != '') {
			$scope.swapDeclar.swapDeclarList[tIndex].totDiff = $scope.swapDeclar.swapDeclarList[tIndex].gfsTotSwap - $scope.swapDeclar.swapDeclarList[tIndex].nongfsTotSwap;
			//}

		});

	}

	$scope.calculateTot = function() {

		var gfslen = 0;
		var nongfslen = 0;

		angular.forEach($scope.swapDeclar.swapDeclarList, function(swapDet, tIndex) {
			gfslen = 0;
			angular.forEach(swapDet.charges[0].gfscharges, function(chargeDet, index) {
				angular.forEach(chargeDet.chargesDetails, function(charge, cindex) {
					angular.forEach(charge.voyageDetails, function(objcharge, vindex) {

						if (index == gfslen) {

							if (objcharge.gfsvoyage != 'BLANK VOYAGE') {

								chargeDet.gfsProformaTot = parseFloat(chargeDet.gfsProformaTot + parseFloat(objcharge.gfsproformaCost)).toFixed(2);
								chargeDet.gfsActualTot = parseFloat(chargeDet.gfsActualTot + parseFloat(objcharge.gfsactualCost)).toFixed(2);
								chargeDet.gfsswapValueTot = parseFloat(chargeDet.gfsswapValueTot + parseFloat(objcharge.gfsswapValue)).toFixed(2);
							}
						}
					});
				});
				gfslen++;
			});
		});

		angular.forEach($scope.swapDeclar.swapDeclarList, function(swapDet, tIndex) {
			nongfslen = 0;
			angular.forEach(swapDet.charges[0].partnerscharges, function(chargeDet, index) {
				angular.forEach(chargeDet.chargesDetailsNew, function(charge, cindex) {
					angular.forEach(charge.voyageDetailsNew, function(objcharge, vindex) {

						if (index == nongfslen) {

							if (objcharge.nongfsvoyage != 'BLANK VOYAGE') {
								chargeDet.nongfsswapValueTot = parseFloat(chargeDet.nongfsswapValueTot + parseFloat(objcharge.nongfsswapValue)).toFixed(2);
							}

						}

					});
				});
				nongfslen++;
			});
		});


	}

	$scope.onSubmit = function(quotationForm, swapDeclar) {

		var alert = '';
		$scope.gfsflag = true;
		$scope.nongfsflag = true;

		angular.forEach($scope.swapDeclar.swapDeclarList, function(row, index) {

			if ($scope.swapDeclar.cycles == undefined || $scope.swapDeclar.cycles == '') {
				$scope.swapDeclar.cycles = row.gfsCycleFrom;
			} else {
				$scope.swapDeclar.cycles = $scope.swapDeclar.cycles + ',' + row.gfsCycleFrom;
			}

			angular.forEach(row.charges[0].gfscharges, function(chargeDet, index) {
				angular.forEach(chargeDet.chargesDetails, function(charge, trindex) {
					angular.forEach(charge.voyageDetails, function(objcharge, vindex) {

						if (objcharge.gfsvoyage == 'BLANK VOYAGE') {
							if (objcharge.gfsamount != null && objcharge.gfsamount != 0 && objcharge.gfsamount != '') {
								$scope.gfsflag = true;
							} else {
								$scope.gfsflag = false;
								alert += 'Please provide Compensation amount for Blank Voyages on MARSALINER!'
							}
						}

					});
				});
			});

			angular.forEach(row.charges[0].partnerscharges, function(chargeDet, index) {
				angular.forEach(chargeDet.chargesDetailsNew, function(charge, index) {
					angular.forEach(charge.voyageDetailsNew, function(objcharge, index) {

						if (objcharge.nongfsvoyage == 'BLANK VOYAGE') {
							if (objcharge.nongfsamount != null && objcharge.nongfsamount != 0 && objcharge.nongfsamount != '') {
								$scope.nongfsflag = true;
							} else {
								$scope.nongfsflag = false;
								alert += 'Please provide Compensation amount for Blank Voyages on Partners Side!'
							}
						}

					});
				});
			});

		});

		if ($scope.swapDeclar.swapDec == undefined || $scope.swapDeclar.swapDec == '') {
			logger.logError("Please select Swap!");
		} else if ($scope.swapDeclar.swapType == undefined || $scope.swapDeclar.swapType == '') {
			logger.logError("Please select Swap Type!");
		} else {

			if ($scope.gfsflag && $scope.nongfsflag && alert == '') {
				$http.post('app/swapDecNew/swapDecSave ', $scope.swapDeclar).success(function(data) {

					if (data.success) {
						logger.logSuccess("Data Saved Successfully");
						$location.path('/swapdeclaration/list');
					} else {
						logger.logError("Error in Save!");
					}

				}).error(function(data) {
					logger.logError("Error Please Try Again");
				});
			} else {
				logger.logError(alert);
				$scope.swapDeclar.cycles = '';
			}
		}
	}

	$scope.cancel = function() {
		$location.path("/swapdeclaration/list");

	};

	$scope.removeDeclarCycle = function(trxind, objBean) {
		$scope.tablerow = [];
		angular.forEach($scope.swapDeclar.swapDeclarList, function(obj, index) {
			console.log(index);
			if (trxind < index) {
				$scope.tablerow.push(obj);
			} else {

			}
		});
		$scope.swapDeclar.swapDeclarList = $scope.tablerow;
	}

});

app.controller('SwapdeclarationEditCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $stateParams,$controller) {

	$scope.show = false;
	$scope.partnersListGfs = [];
	$scope.compamt = false;


	$scope.swapDeclar = {
		swapType: '',
		swapDec: '',
		cycles: '',
		jvCycle: '',
		jvDate:'',		
		rowind: '',
		swapDeclarList: []
	};

	$scope.edit = true;
	$scope.swaptypeList = [];
	$scope.ssfVoyageList = [];
	$scope.swapList = [];

	$scope.getswap = function() {

		$http.post('app/swapDecNew/getSwapList').success(function(data) {
			$scope.swapList = data;

		}).error(function(data) {
		});

	};
	$scope.getswap();
	
	$scope.parseMasterCycle = function(item) {
		// Extract the number after the hyphen and convert it to an integer
		return parseInt(item.gfsCycleId, 10);
	};


	var cycleFrom = '';
	$scope.getswapEdit = function() {

		$http.post('app/swapDecNew/getSwapEditList?swapNo=' + $stateParams.swapNo).success(function(data) {
			if (data.success) {
				$scope.swapDec = data.swapDecBean;

				$scope.swapDeclar = {
					swapType: '',
					swapDec: '',
					cycles: '',
					jvCycle: '',
					jvDate: '',
					rowind: '',
					swapDeclarList: []
				}
				$scope.swapDeclar.swapDecId = $stateParams.swapNo;
				$scope.swapDeclar.swapDec = $scope.swapDec.swapDec;
				$scope.swapDeclar.swapType = $scope.swapDec.swapType;


				angular.forEach($scope.swapDec.swapDeclarList, function(swapDetail, index) {

					const [firstPart, secondPart] = swapDetail.gfsCycleFrom.split('-');

					var table = {
						gfsCycleFrom: swapDetail.gfsCycleFrom,
						newCycle: swapDetail.newCycle,
						gfsCycleId: secondPart,
						showDeclar: false,
						tabList: [{
							title: swapDetail.gfsCycleFrom
						}],
						charges: [{
							gfscharges: [],
							partnerscharges: []
						}],
						gfsTotTeus: swapDetail.gfsTotTeus,
						gfsTotSwap: swapDetail.gfsTotSwap,
						gfsTotComp: swapDetail.gfsTotComp,
						nongfsTotTeus: swapDetail.nongfsTotTeus,
						nongfsTotSwap: swapDetail.nongfsTotSwap,
						nongfsTotComp: swapDetail.nongfsTotComp,
						totDiff: swapDetail.totDiff,
						allocationDet: swapDetail.allocationDet,
						amtDiffFlag: swapDetail.amtDiffFlag,
						compamt:swapDetail.compamt
					}

					angular.forEach(swapDetail.charges[0].gfscharges, function(objtable, tIndex) {

						var ttabgfs = {
							gfsPartners: objtable.gfsPartners,
							gfsallocation: objtable.gfsallocation,
							gfsProformaTot: 0,
							gfsActualTot: 0,
							gfsswapValueTot: 0,
							chargesDetails: []
						}


						angular.forEach(objtable.chargesDetails, function(obj, trIndex) {

							if (obj.gfssector != null && obj.gfssector != "") {

								var charTablegfs = {
									select: '',
									gfssector: obj.gfssector,
									gfsVessel: obj.gfsVessel,
									gfsVesselCap: obj.gfsVesselCap,
									gfsteus: obj.gfsteus,
									voyageDetails: [],
									gfspol: obj.gfspol,
									gfspod: obj.gfspod,
									voyageList: [],
									gfsvesselList: obj.gfsvesselList,
									teustotgfs: 0
								}

								$http.post('app/commonUtility/getVoyageServiceSwap?service=' + obj.gfssector + '&vessel=' + obj.gfsVessel).success(function(data) {
									$scope.ssfVoyageList = data;
									charTablegfs.voyageList = data;
								}).error(function(data) {
								});


								angular.forEach(obj.voyageDetails, function(objvoy, index) {

									var charTableDet = {
										selectVessel: '',
										gfsvoyage: objvoy.gfsvoyage,
										gfsproformaCost: objvoy.gfsproformaCost,
										gfsactualCost: objvoy.gfsactualCost,
										oldgfsswapValue:objvoy.oldgfsswapValue,
										gfsswapValue: objvoy.gfsswapValue,
										gfsamount: objvoy.gfsamount,
										gfscomments: objvoy.gfscomments,
										BlankVoyage: false,
										voyageClose:objvoy.voyageClose,
										buttonFlag:objvoy.buttonFlag,
										gfsjv:objvoy.gfsjv,
										amtDiffFlag:objvoy.jvAmtDiff
									}

									if (objvoy.gfsvoyage == 'BLANK VOYAGE') {
										charTableDet.BlankVoyage = true;
									}

									charTablegfs.voyageDetails.push(charTableDet);


								});

								ttabgfs.chargesDetails.push(charTablegfs);

							}

						});

						table.charges[0].gfscharges.push(ttabgfs);

					});


					angular.forEach(swapDetail.charges[0].partnerscharges, function(objtable, tIndex) {

						var ttab = {
							nongfsPartners: objtable.nongfsPartners,
							nongfsallocation: objtable.nongfsallocation,
							nongfsswapValueTot: 0,
							chargesDetailsNew: []
						}

						angular.forEach(objtable.chargesDetailsNew, function(obj, trIndex) {

							if (obj.nongfssector != null && obj.nongfssector != "") {

								var charTable = {
									select: '',
									nongfssector: obj.nongfssector,
									nongfsVessel: obj.nongfsVessel,
									nongfsVesselCap: obj.nongfsVesselCap,
									nongfsteus: obj.nongfsteus,
									voyageDetailsNew: [],
									nongfspol: obj.nongfspol,
									nongfspod: obj.nongfspod,
									voyageListNew: [],
									vesselList: obj.vesselList
								}

								$http.post('app/commonUtility/getVoyageServiceSwap?service=' + obj.nongfssector + '&vessel=' + obj.nongfsVessel).success(function(data) {
									$scope.ssfVoyageList1 = data;
									charTable.voyageListNew = data;
								}).error(function(data) {
								});

								angular.forEach(obj.voyageDetailsNew, function(objVoy, index) {

									var charTableDet = {
										selectVessel: '',
										nongfsvoyage: objVoy.nongfsvoyage,
										nongfsproformaCost: objVoy.nongfsproformaCost,
										nongfsactualCost: objVoy.nongfsactualCost,
										nongfsswapValue: objVoy.nongfsswapValue,
										nongfsamount: objVoy.nongfsamount,
										nongfscomments: objVoy.nongfscomments,
										BlankVoyage: false,
										voyageClose:objVoy.voyageClose,
										buttonFlag:objVoy.buttonFlag,
										nongfsjv:objVoy.nongfsjv,
										amtDiffFlag:objVoy.jvAmtDiff
									}

									if (objVoy.nongfsvoyage == 'BLANK VOYAGE') {
										charTableDet.BlankVoyage = true;
									}

									charTable.voyageDetailsNew.push(charTableDet);

									//$scope.fetchProformaActual(0, swapDetail.charges, tIndex, objtable, trIndex, obj, index, objVoy, 'NONGFS');

								});
								ttab.chargesDetailsNew.push(charTable);

							}

						});

						table.charges[0].partnerscharges.push(ttab);

					});

					$scope.swapDeclar.swapDeclarList.unshift(table);

				});
				$scope.show = true;

				angular.forEach($scope.swapDeclar.swapDeclarList, function(objBean, trxIndex) {
					angular.forEach(objBean.charges, function(table, tIndex) {
						angular.forEach(table.gfscharges, function(objrow, trIndex) {
							angular.forEach(objrow.chargesDetails, function(row, cIndex) {
								angular.forEach(row.voyageDetails, function(objVoy, vIndex) {

									//$scope.fetchProformaActual(tIndex, table,trIndex, row,cIndex, obj,vIndex,objVoy, 'MARSALINER');
									//$scope.fetchProformaActual = function(tIndex, table, trIndex, objrow, cIndex, row, vIndex, objVoy, refId)


									if (row.voyageDetails[vIndex].gfsvoyage == 'BLANK VOYAGE') {

										var swap = 0;
										var cap = 0;
										row.voyageDetails[vIndex].BlankVoyage = true;
										row.voyageDetails[vIndex].gfsproformaCost = 0;
										row.voyageDetails[vIndex].gfsactualCost = 0;
										row.voyageDetails[vIndex].gfsswapValue = 0;

										angular.forEach(objrow.chargesDetails, function(rowdet, ind) {
											angular.forEach(rowdet.voyageDetails, function(voydet, vind) {
												if (voydet.gfsswapValue != 0) {
													swap = swap + parseFloat(voydet.gfsswapValue);
													cap = cap + rowdet.gfsteus;
												}

											});
										});

										angular.forEach(table.partnerscharges, function(rowdet, index) {
											if (index == trIndex) {
												angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
													angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {
														if (swap != 0 && cap != 0) {
															if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
																voydet.nongfsswapValue = ((swap / cap) * rowdetnew.nongfsteus).toFixed(2);
															} else {
																voydet.nongfsswapValue = 0;
															}
														} else {
															voydet.nongfsswapValue = 0;
														}
													});
												});

											}
										});

										$scope.calculateGFSExcess();
										$scope.calculateNONGFSExcess();

									} else {

										if (objrow.gfsallocation == 'POL-POD WISE') {

											row.voyageDetails[vIndex].BlankVoyage = false;
											row.voyageDetails[vIndex].gfsamount = 0;
											row.voyageDetails[vIndex].gfscomments = '';
											row.voyageDetails[vIndex].gfsproformaCost = 0;
											row.voyageDetails[vIndex].gfsactualCost = 0;

											$scope.calculateGFSExcess();
											$scope.calculateNONGFSExcess();

										} else {
											if (objrow.chargesDetails.length <= 1) {

												$http.post('app/swapDecNew/getPartnerSwapProAct?voyage=' + row.voyageDetails[vIndex].gfsvoyage).success(function(data) {

													row.voyageDetails[vIndex].BlankVoyage = false;
													row.voyageDetails[vIndex].gfsamount = 0;
													row.voyageDetails[vIndex].gfscomments = '';
													if(row.voyageDetails[vIndex].gfsproformaCost == data.gfsproformaCost){
													row.voyageDetails[vIndex].gfsproformaCost = data.gfsproformaCost;
													}
													//row.voyageDetails[vIndex].oldgfsswapValue = data.oldgfsswapValue;
													row.voyageDetails[vIndex].gfsactualCost = data.gfsactualCost;


													if (data.voyageClose == true) {
														row.voyageDetails[vIndex].gfsswapValue = ((row.voyageDetails[vIndex].gfsactualCost / row.gfsVesselCap) * row.gfsteus).toFixed(2);

														angular.forEach(table.partnerscharges, function(rowdet, index) {
															if (index == trIndex) {

																nonGfsteustot = 0;

																angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
																	angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

																		if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
																			nonGfsteustot = nonGfsteustot + rowdetnew.nongfsteus;
																		}

																	});
																});

																angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
																	angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

																		if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
																			voydet.nongfsswapValue = ((row.voyageDetails[vIndex].gfsswapValue / nonGfsteustot) * rowdetnew.nongfsteus).toFixed(2);
																		}

																	});
																});

															}
														});

													} else {
														row.voyageDetails[vIndex].gfsswapValue = ((row.voyageDetails[vIndex].gfsproformaCost / row.gfsVesselCap) * row.gfsteus).toFixed(2);

														angular.forEach(table.partnerscharges, function(rowdet, index) {
															if (index == trIndex) {

																nonGfsteustot = 0;

																angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
																	angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

																		if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
																			nonGfsteustot = nonGfsteustot + rowdetnew.nongfsteus;
																		}

																	});
																});

																angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
																	angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

																		if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
																			voydet.nongfsswapValue = ((row.voyageDetails[vIndex].gfsswapValue / nonGfsteustot) * rowdetnew.nongfsteus).toFixed(2);
																		}

																	});
																});

															}
														});

													}
													$scope.calculateGFSExcess();
													$scope.calculateNONGFSExcess();

												}).error(function(data) {
												});

											} else {

												var frmData = new FormData();
												frmData.append("voyage", row.voyageDetails[vIndex].gfsvoyage);
												console.log("frmData:::::::::");
												console.log(frmData);
												$.ajax({
													type: "POST",
													url: "app/swapDecNew/getPartnerSwapProAct",
													data: frmData,
													contentType: false,
													processData: false,
													async: false,
													success: function(data) {

														if (objrow.gfsPartners != partnerref && objBean.gfsCycleFrom == cycleFrom) {

															if (temp == objrow.gfsPartners) {
																swapCost = swapCosttemp;
																vesselcap = vesselcaptemp;
																teustot = teustottemp;

															} else if (temp1 == objrow.gfsPartners) {
																swapCost = swapCosttemp1;
																vesselcap = vesselcaptemp1;
																teustot = teustottemp1;
															} else {
																swapCost = 0;
																vesselcap = 0;
																teustot = 0;
															}
														} else if (objBean.gfsCycleFrom != cycleFrom) {
															swapCost = 0;
															vesselcap = 0;
															teustot = 0;
															temp = '';
															temp1 = '';
														}

														row.voyageDetails[vIndex].BlankVoyage = false;
														row.voyageDetails[vIndex].gfsamount = 0;
														row.voyageDetails[vIndex].gfscomments = '';
														if (row.voyageDetails[vIndex].gfsproformaCost == data.gfsproformaCost) {
															row.voyageDetails[vIndex].gfsproformaCost = data.gfsproformaCost;
														}
														row.voyageDetails[vIndex].gfsactualCost = data.gfsactualCost;
														//row.voyageDetails[vIndex].oldgfsswapValue = data.oldgfsswapValue;
														vesselcap = vesselcap + row.gfsVesselCap;
														teustot = teustot + row.gfsteus;

														if (data.voyageClose == true) {

															row.voyageDetails[vIndex].gfsswapValue = ((row.voyageDetails[vIndex].gfsactualCost / row.gfsVesselCap) * row.gfsteus).toFixed(2);
															swapCost = swapCost + parseFloat(row.voyageDetails[vIndex].gfsswapValue);

														} else {

															row.voyageDetails[vIndex].gfsswapValue = ((row.voyageDetails[vIndex].gfsproformaCost / row.gfsVesselCap) * row.gfsteus).toFixed(2);
															swapCost = swapCost + parseFloat(row.voyageDetails[vIndex].gfsswapValue);

														}

														angular.forEach(table.partnerscharges, function(rowdet, index) {
															if (index == trIndex) {

																nonGfsteustot = 0;

																angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
																	angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

																		if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
																			nonGfsteustot = nonGfsteustot + rowdetnew.nongfsteus;
																		}

																	});
																});

																angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
																	angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

																		if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
																			voydet.nongfsswapValue = ((swapCost / nonGfsteustot) * rowdetnew.nongfsteus).toFixed(2);
																		}

																	});
																});

															}
														});
														$scope.calculateGFSExcess();
														$scope.calculateNONGFSExcess();
														partnerref = objrow.gfsPartners;
														cycleFrom = objBean.gfsCycleFrom;

														if (temp == '') {
															temp = partnerref;
															swapCosttemp = swapCost;
															vesselcaptemp = vesselcap;
															teustottemp = teustot;
														} else if (temp1 == '' && temp != partnerref) {
															temp1 = partnerref;
															swapCosttemp1 = swapCost;
															vesselcaptemp1 = vesselcap;
															teustottemp1 = teustot;
														}

													}
												});

											}
										}
									}


								});
							});
						});

						angular.forEach(table.partnerscharges, function(objrow, trIndex) {
							angular.forEach(objrow.chargesDetailsNew, function(row, cIndex) {
								angular.forEach(row.voyageDetailsNew, function(objVoy, vIndex) {

									//$scope.fetchProformaActual(tIndex, table,trIndex, row,cIndex, obj,vIndex,objVoy, 'NONGFS');

									if (row.voyageDetailsNew[vIndex].nongfsvoyage == 'BLANK VOYAGE') {
										row.voyageDetailsNew[vIndex].BlankVoyage = true;
										row.voyageDetailsNew[vIndex].nongfsproformaCost = 0;
										row.voyageDetailsNew[vIndex].nongfsactualCost = 0;
										row.voyageDetailsNew[vIndex].nongfsswapValue = 0;

									} else {


										row.voyageDetailsNew[vIndex].BlankVoyage = false;
										row.voyageDetailsNew[vIndex].nongfsproformaCost = 0;
										row.voyageDetailsNew[vIndex].nongfsactualCost = 0;
										row.voyageDetailsNew[vIndex].nongfsamount = 0;
										row.voyageDetailsNew[vIndex].nongfscomments = '';

									}

									$scope.calculateGFSExcess();
									$scope.calculateNONGFSExcess();

								});
							});
						});
					});
				});

				$scope.calculateGFSExcess();
				$scope.calculateNONGFSExcess();
				$scope.calculateTot();
			} else {
				logger.logError("Error in fetching Edit List!");
			}

		}).error(function(data) {
		});

	};
	$scope.getswapEdit();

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
	$scope.getTypeList();



	$scope.addCycle = function() {

		debugger;
		$scope.show = true;

		if ($scope.swapDeclar.swapDec != undefined && $scope.swapDeclar.swapDec != '' && $scope.swapDeclar.swapType != undefined && $scope.swapDeclar.swapType != '') {

			var len = parseInt($scope.swapDeclar.swapDeclarList[0].gfsCycleId) + 1;
			var numLbl = '' + ((len > 50) ? '' : '') + String(len);

			$http.post('app/swapDecNew/getCycleTo?swapId=' + $scope.swapDeclar.swapDec + '&cycleNo=' + len).success(function(data) {
				if (data.cycleTo == '-') {
					logger.logError("Master Data for cycles are valid upto cycle " + parseFloat(len - 1) + ". Please add another master cycle or update the master to add new declaration cycle.")
				} else {

					var swapDeclarobj = {
						gfsCycleFrom: '',
						newCycle:true,
						gfsCycleId: numLbl,
						showDeclar: true,
						tabList: [{
							title: 'CYCLE - ' + numLbl + ''
						}],
						charges: [{
							gfscharges: [],
							partnerscharges: []
						}],
						gfsTotTeus: 0,
						gfsTotSwap: 0,
						gfsTotComp: 0,
						nongfsTotTeus: 0,
						nongfsTotSwap: 0,
						nongfsTotComp: 0,
						totDiff: 0,
						amtDiffFlag: false,
						compamt:false
					};

					$scope.swapDeclar.swapDeclarList.unshift(swapDeclarobj);
					$scope.swapDeclar.swapDeclarList[0].gfsCycleFrom = $scope.swapDeclar.swapDeclarList[0].tabList[0].title;
					$scope.getSwapDet(len, data.cycleTo);
				}

			}).error(function(data) {
			});

		} else {
			logger.logError("Please select Swap and its type!");
		}

	};

	$scope.getSwapDet = function(ind, cycle) {

		var sDec = $scope.swapDeclar.swapDec;
		var sType = $scope.swapDeclar.swapType;
		$scope.list = [];

		$http.post('app/swapmaster/getSwap?swapdec=' + sDec + '&swaptype=' + sType + '&cycle=' + ind).success(function(data) {
			$scope.swap = data.masterBean;
			console.log($scope.swap);
			angular.forEach($scope.swap.charges[0].gfscharges, function(chargesDetail, index) {

				var table = {
					gfsPartners: chargesDetail.gfsPartners,
					decGfsPartner: chargesDetail.decGfsPartner,
					gfsallocation: chargesDetail.gfsallocation,
					gfsProformaTot: 0,
					gfsActualTot: 0,
					gfsswapValueTot: 0,
					chargesDetails: []
				}

				//if (ind == 0) {
				$scope.swapDeclar.swapDeclarList[0].charges[0].gfscharges.push(table);
				//} else {
				//	$scope.swapDeclar.swapDeclarList[ind - 1].charges[0].gfscharges.push(table);
				//}

				angular.forEach(chargesDetail.chargesDetails, function(obj, index) {


					if (obj.gfssector != null && obj.gfssector != "") {

						var charTable = {
							select: '',
							gfssector: obj.gfssector,
							gfsVessel: obj.gfsVessel,
							gfsVesselCap: obj.gfsVesselCap,
							gfsteus: obj.gfsteus,
							voyageDetails: [{
								selectVessel: '',
								gfsvoyage: '',
								gfsproformaCost: 0,
								gfsactualCost: 0,
								gfsswapValue: 0,
								oldgfsswapValue:0,
								gfsamount: 0,
								gfscomments: '',
								BlankVoyage: false,
								voyageClose:false,
								buttonFlag:false,
								gfsjv: '',
								amtDiffFlag:false
							}],
							gfspol: obj.gfspol,
							gfspod: obj.gfspod,
							voyageList: [],
							gfsvesselList: obj.gfsvesselList,
							teustotgfs: 0
						}

						$http.post('app/commonUtility/getVoyageServiceSwap?service=' + obj.gfssector + '&vessel=' + obj.gfsVessel).success(function(data) {
							$scope.ssfVoyageList = data;
							charTable.voyageList = data;
						}).error(function(data) {
						});

						//if (ind == 0) {
						var gfschar = $scope.swapDeclar.swapDeclarList[0].charges[0].gfscharges.length;
						if (gfschar == 0) {
							$scope.swapDeclar.swapDeclarList[0].charges[0].gfscharges[0].chargesDetails.push(charTable);
						} else {
							$scope.swapDeclar.swapDeclarList[0].charges[0].gfscharges[gfschar - 1].chargesDetails.push(charTable);
						}

						/*	} else {
								var gfschar = $scope.swapDeclar.swapDeclarList[ind - 1].charges[0].gfscharges.length;
								if (gfschar == 0) {
									$scope.swapDeclar.swapDeclarList[ind - 1].charges[0].gfscharges[0].chargesDetails.push(charTable);
								} else {
									$scope.swapDeclar.swapDeclarList[ind - 1].charges[0].gfscharges[gfschar - 1].chargesDetails.push(charTable);
								}
							}*/
					}
				});
			});

			angular.forEach($scope.swap.charges[0].partnerscharges, function(chargesDetail, index) {

				var table = {
					nongfsPartners: chargesDetail.nongfsPartners,
					decNonGfsPartner: chargesDetail.decNonGfsPartner,
					nongfsallocation: chargesDetail.nongfsallocation,
					nongfsswapValueTot: 0,
					chargesDetailsNew: []
				}

				//if (ind == 0) {
				$scope.swapDeclar.swapDeclarList[0].charges[0].partnerscharges.push(table);
				//	} else {
				//		$scope.swapDeclar.swapDeclarList[ind - 1].charges[0].partnerscharges.push(table);
				//	}

				angular.forEach(chargesDetail.chargesDetailsNew, function(obj, index) {

					if (obj.nongfssector != null && obj.nongfssector != "") {

						var charTable = {
							select: '',
							nongfssector: obj.nongfssector,
							nongfsVessel: obj.nongfsVessel,
							nongfsVesselCap: obj.nongfsVesselCap,
							nongfsteus: obj.nongfsteus,
							voyageDetailsNew: [{
								selectVessel: '',
								nongfsvoyage: '',
								nongfsproformaCost: 0,
								nongfsactualCost: 0,
								nongfsswapValue: 0,
								nongfsamount: 0,
								nongfscomments: '',
								BlankVoyage: false,
								voyageClose:false,
								buttonFlag: false,
								nongfsjv: '',
								amtDiffFlag:false
							}],
							nongfspol: chargesDetail.nongfspol,
							nongfspod: chargesDetail.nongfspod,
							voyageListNew: [],
							vesselList: obj.vesselList
						}

						$http.post('app/commonUtility/getVoyageServiceSwap?service=' + obj.nongfssector + '&vessel=' + obj.nongfsVessel).success(function(data) {
							$scope.ssfVoyageList1 = data;
							charTable.voyageListNew = data;
						}).error(function(data) {
						});

						//	if (ind == 0) {
						var gfschar = $scope.swapDeclar.swapDeclarList[0].charges[0].partnerscharges.length;
						if (gfschar == 0) {
							$scope.swapDeclar.swapDeclarList[0].charges[0].partnerscharges[0].chargesDetailsNew.push(charTable);
						} else {
							$scope.swapDeclar.swapDeclarList[0].charges[0].partnerscharges[gfschar - 1].chargesDetailsNew.push(charTable);
						}

						/*	} else {
								var gfschar = $scope.swapDeclar.swapDeclarList[ind - 1].charges[0].partnerscharges.length;
								if (gfschar == 0) {
									$scope.swapDeclar.swapDeclarList[ind - 1].charges[0].partnerscharges[0].chargesDetailsNew.push(charTable);
								} else {
									$scope.swapDeclar.swapDeclarList[ind - 1].charges[0].partnerscharges[gfschar - 1].chargesDetailsNew.push(charTable);
								}
							}*/
					}
				});
			});

			$scope.calculateGFSExcess();
			$scope.calculateNONGFSExcess();
			console.log($scope.swapDeclar);


		}).error(function(data) {

		});

	};

	$scope.addVesselDet = function(trIndex, cIndex, row, refID) {

		if (refID == 'MARSALINER') {

			var len = row.chargesDetails.length;

			angular.forEach(row.chargesDetails, function(objvoy, index) {

				var check = objvoy.select;
				if (check == true) {
					row.chargesDetails[len] = angular.copy(row.chargesDetails[index]);
					row.chargesDetails[index].select = false;
					row.chargesDetails[len].select = false;
				} else {
					logger.logError("Please select any one of the checkboxes provided near to the Sector for adding Vessels!");
				}
			});

		} else {

			var len = row.chargesDetailsNew.length;

			angular.forEach(row.chargesDetailsNew, function(objvoy, index) {

				var check = objvoy.select;
				if (check == true) {
					row.chargesDetailsNew[len] = angular.copy(row.chargesDetailsNew[index]);
					row.chargesDetailsNew[index].select = false;
					row.chargesDetailsNew[len].select = false;
				} else {
					logger.logError("Please select any one of the checkboxes provided near to the Sector for adding Vessels!");
				}
			});

		}
	};

	$scope.removeVesselDet = function(trIndex, cIndex, row, refID) {

		$scope.tablerow = [];
		if (refID == 'MARSALINER') {

			angular.forEach(row.chargesDetails, function(objvoy, index) {

				var check = objvoy.select;
				if (check == undefined || check == "" || check == false) {
					$scope.tablerow.push(objvoy);
				} else {
					//logger.logError("Please select any one of the checkboxes provided for selecting partners!");
				}
			});

			row.chargesDetails = $scope.tablerow;


		} else {

			angular.forEach(row.chargesDetailsNew, function(objvoy, index) {

				var check = objvoy.select;
				if (check == undefined || check == "" || check == false) {
					$scope.tablerow.push(objvoy);
				} else {
					//logger.logError("Please select any one of the checkboxes provided for selecting partners!");
				}
			});

			row.chargesDetailsNew = $scope.tablerow;

		}

		$scope.calculateGFSExcess();
		$scope.calculateNONGFSExcess();
		$scope.calculateTot();
	};

	$scope.fetchVesselDet = function(trxIndex, objBean, cIndex, obj, partner) {

		$http.post('app/swapmaster/getVesselDet?swapdec=' + $scope.swapDeclar.swapDec + '&vessel=' + obj.gfsVessel + '&cycle=' + objBean.gfsCycleFrom + '&partner=' + partner).success(function(data) {
			obj.gfsVesselCap = data.gfsVesselCap;
			obj.gfsteus = data.gfsteus;
		});

		$http.post('app/commonUtility/getVoyageServiceSwap?service=' + obj.gfssector + '&vessel=' + obj.gfsVessel).success(function(data) {
			$scope.ssfVoyageList = data;
			obj.voyageList = data;
		}).error(function(data) {
		});

	}

	$scope.fetchVesselDetNew = function(trxIndex, objBean, cIndex, obj, partner) {

		$http.post('app/swapmaster/getVesselDetNew?swapdec=' + $scope.swapDeclar.swapDec + '&vessel=' + obj.nongfsVessel + '&cycle=' + objBean.gfsCycleFrom + '&partner=' + partner).success(function(data) {
			obj.nongfsVesselCap = data.nongfsVesselCap;
			obj.nongfsteus = data.nongfsteus;
		});

		$http.post('app/commonUtility/getVoyageServiceSwap?service=' + obj.nongfssector + '&vessel=' + obj.nongfsVessel).success(function(data) {
			$scope.ssfVoyageList1 = data;
			obj.voyageListNew = data;
		}).error(function(data) {
		});

	}
	
	
	$scope.fetchtot = function(tInd, table, trIndex, objrow, cIndex, row, vIndex, objVoy, refId) {
		
		$http.post('app/swapDecNew/getPartnerSwapProAct?voyage=' + row.voyageDetails[vIndex].gfsvoyage).success(function(data) {

							row.voyageDetails[vIndex].BlankVoyage = false;
							row.voyageDetails[vIndex].gfsamount = 0;
							row.voyageDetails[vIndex].gfscomments = '';
			if (row.voyageDetails[vIndex].gfsproformaCost == undefined || row.voyageDetails[vIndex].gfsproformaCost == 0) {
				row.voyageDetails[vIndex].gfsproformaCost = data.gfsproformaCost;
			}
			row.voyageDetails[vIndex].gfsactualCost = data.gfsactualCost;


							if (data.voyageClose == true) {
								row.voyageDetails[vIndex].gfsswapValue = ((row.voyageDetails[vIndex].gfsactualCost / row.gfsVesselCap) * row.gfsteus).toFixed(2);

								angular.forEach(table.partnerscharges, function(rowdet, index) {
									if (index == trIndex) {

										nonGfsteustot = 0;

										angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
											angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

												if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
													nonGfsteustot = nonGfsteustot + rowdetnew.nongfsteus;
												}

											});
										});

										angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
											angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

												if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
													voydet.nongfsswapValue = ((row.voyageDetails[vIndex].gfsswapValue / nonGfsteustot) * rowdetnew.nongfsteus).toFixed(2);
												}

											});
										});

									}
								});

							} else {
								row.voyageDetails[vIndex].gfsswapValue = ((row.voyageDetails[vIndex].gfsproformaCost / row.gfsVesselCap) * row.gfsteus).toFixed(2);

								angular.forEach(table.partnerscharges, function(rowdet, index) {
									if (index == trIndex) {

										nonGfsteustot = 0;

										angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
											angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

												if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
													nonGfsteustot = nonGfsteustot + rowdetnew.nongfsteus;
												}

											});
										});

										angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
											angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

												if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
													voydet.nongfsswapValue = ((row.voyageDetails[vIndex].gfsswapValue / nonGfsteustot) * rowdetnew.nongfsteus).toFixed(2);
												}

											});
										});

									}
								});

							}
							$scope.calculateGFSExcess();
							$scope.calculateNONGFSExcess();

						}).error(function(data) {
						});

		var gfslen = 0;
		var nongfslen = 0;

		var marsa = 0;
		var nongfs = 0;
		var gfspro = 0;
		var gfsact = 0;
		var gfsswap = 0;
		var nongfsswap = 0;

		angular.forEach($scope.swapDeclar.swapDeclarList, function(swapDet, tIndex) {
			angular.forEach(swapDet.charges[0].gfscharges, function(chargeDet, index) {
				gfspro = 0;
				gfsact = 0;
				gfsswap = 0;
				angular.forEach(chargeDet.chargesDetails, function(charge, cindex) {
					angular.forEach(charge.voyageDetails, function(objcharge, vindex) {

						if (tIndex == marsa) {

							if (index == gfslen) {

								if (objcharge.gfsvoyage != 'BLANK VOYAGE') {

									gfspro = gfspro + parseFloat(objcharge.gfsproformaCost);
									gfsact = gfsact + parseFloat(objcharge.gfsactualCost);
									gfsswap = gfsswap + parseFloat(objcharge.gfsswapValue);
									
									chargeDet.gfsProformaTot = gfspro;
									chargeDet.gfsActualTot = gfsact;
									chargeDet.gfsswapValueTot = gfsswap;
									
								}
							}
						} else {
							gfslen = 0;
							if (index == gfslen) {

								if (objcharge.gfsvoyage != 'BLANK VOYAGE') {

									gfspro = gfspro + parseFloat(objcharge.gfsproformaCost);
									gfsact = gfsact + parseFloat(objcharge.gfsactualCost);
									gfsswap = gfsswap + parseFloat(objcharge.gfsswapValue);
									
									chargeDet.gfsProformaTot = gfspro;
									chargeDet.gfsActualTot = gfsact;
									chargeDet.gfsswapValueTot = gfsswap;
								}
							}
							marsa = tIndex;
						}
					});
				});
				gfslen++;
			});
		});

		angular.forEach($scope.swapDeclar.swapDeclarList, function(swapDet, tIndex) {
			angular.forEach(swapDet.charges[0].partnerscharges, function(chargeDet, index) {
				nongfsswap = 0;
				angular.forEach(chargeDet.chargesDetailsNew, function(charge, cindex) {
					angular.forEach(charge.voyageDetailsNew, function(objcharge, vindex) {

						if (tIndex == nongfs) {

							if (index == nongfslen) {

								if (objcharge.nongfsvoyage != 'BLANK VOYAGE') {
									nongfsswap = nongfsswap + parseFloat(objcharge.nongfsswapValue);
									chargeDet.nongfsswapValueTot = nongfsswap;
								}

							}
						} else {
							nongfslen = 0;

							if (index == nongfslen) {

								if (objcharge.nongfsvoyage != 'BLANK VOYAGE') {
									nongfsswap = nongfsswap + parseFloat(objcharge.nongfsswapValue);
									chargeDet.nongfsswapValueTot = nongfsswap;
								}

							}
							nongfs = tIndex;

						}

					});
				});
				nongfslen++;
			});
		});

	}

	$scope.addVoyageDet = function(trIndex, cIndex, vIndex, obj, refID) {

		if (refID == 'MARSALINER') {

			var len = obj.voyageDetails.length;

			var charTable = {
				selectVessel: '',
				gfsvoyage: '',
				gfsproformaCost: 0,
				gfsactualCost: 0,
				gfsswapValue: 0,
			    oldgfsswapValue:0,
				gfsamount: 0,
				gfscomments: '',
				BlankVoyage: false,
				voyageClose:false,
				buttonFlag:false,
				gfsjv: '',
				amtDiffFlag: false
			}

			obj.voyageDetails[len] = charTable;

		} else {

			var len = obj.voyageDetailsNew.length;

			var charTable = {
				selectVessel: '',
				nongfsvoyage: '',
				nongfsproformaCost: 0,
				nongfsactualCost: 0,
				nongfsswapValue: 0,
				nongfsamount: 0,
				nongfscomments: '',
				BlankVoyage: false,
				voyageClose: false,
				buttonFlag: false,
				nongfsjv: '',
				amtDiffFlag: false
			}

			obj.voyageDetailsNew[len] = charTable;

		}
	};

	$scope.removeVoyageDet = function(trIndex, cIndex, vIndex, obj, refID) {

		$scope.tablerow = [];
		if (refID == 'MARSALINER') {

			angular.forEach(obj.voyageDetails, function(objvoy, index) {

				var check = objvoy.selectVessel;
				if (check == undefined || check == "" || check == false) {
					$scope.tablerow.push(objvoy);
				} else {
					//logger.logError("Please select any one of the checkboxes provided for selecting partners!");
				}
			});

			obj.voyageDetails = $scope.tablerow;

		} else {

			angular.forEach(obj.voyageDetailsNew, function(objvoy, index) {

				var check = objvoy.selectVessel;
				if (check == undefined || check == "" || check == false) {
					$scope.tablerow.push(objvoy);
				} else {
					//logger.logError("Please select any one of the checkboxes provided for selecting partners!");
				}
			});

			obj.voyageDetailsNew = $scope.tablerow;

		}

		$scope.calculateGFSExcess();
		$scope.calculateNONGFSExcess();
	};

	var swapCost = 0;
	var vesselcap = 0;
	var teustot = 0;
	var partnerref = '';
	var temp = '';
	var swapCosttemp = 0;
	var vesselcaptemp = 0;
	var teustottemp = 0;
	var temp1 = '';
	var swapCosttemp1 = 0;
	var vesselcaptemp1 = 0;
	var teustottemp1 = 0;
	var nonGfsteustot = 0;

	$scope.fetchProformaActual = function(tIndex, table, trIndex, objrow, cIndex, row, vIndex, objVoy, refId) {

		swapCost = 0;
		vesselcap = 0;
		teustot = 0;
		partnerref = '';
		temp = '';
		swapCosttemp = 0;
		vesselcaptemp = 0;
		teustottemp = 0;
		temp1 = '';
		swapCosttemp1 = 0;
		vesselcaptemp1 = 0;
		teustottemp1 = 0;
		nonGfsteustot = 0;


		if (refId == 'MARSALINER') {
			if (row.voyageDetails[vIndex].gfsvoyage == 'BLANK VOYAGE') {

				var swap = 0;
				var cap = 0;
				row.voyageDetails[vIndex].BlankVoyage = true;
				row.voyageDetails[vIndex].gfsproformaCost = 0;
				row.voyageDetails[vIndex].gfsactualCost = 0;
				row.voyageDetails[vIndex].gfsswapValue = 0;

				angular.forEach(objrow.chargesDetails, function(rowdet, ind) {
					angular.forEach(rowdet.voyageDetails, function(voydet, vind) {
						if (voydet.gfsswapValue != 0) {
							swap = swap + parseFloat(voydet.gfsswapValue);
							cap = cap + rowdet.gfsteus;
						}

					});
				});

				angular.forEach(table.partnerscharges, function(rowdet, index) {
					if (index == trIndex) {
						angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
							angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {
								if (swap != 0 && cap != 0) {
									if (voydet.nongfsVoyage != 'BLANK VOYAGE' && voydet.nongfsswapValue != 0) {
										voydet.nongfsswapValue = ((swap / cap) * rowdetnew.nongfsteus).toFixed(2);
									} else {
										voydet.nongfsswapValue = 0;
									}
								} else {
									voydet.nongfsswapValue = 0;
								}
							});
						});

					}
				});

				$scope.calculateGFSExcess();
				$scope.calculateNONGFSExcess();

			} else {

				if (objrow.gfsallocation == 'POL-POD WISE') {

					row.voyageDetails[vIndex].gfsswapValue = 0;
					row.voyageDetails[vIndex].BlankVoyage = false;
					row.voyageDetails[vIndex].gfsamount = 0;
					row.voyageDetails[vIndex].gfscomments = '';
					row.voyageDetails[vIndex].gfsproformaCost = 0;
					row.voyageDetails[vIndex].gfsactualCost = 0;

					$scope.calculateGFSExcess();
					$scope.calculateNONGFSExcess();

				} else {
					if (objrow.chargesDetails.length <= 1) {

						$http.post('app/swapDecNew/getPartnerSwapProAct?voyage=' + row.voyageDetails[vIndex].gfsvoyage).success(function(data) {

							row.voyageDetails[vIndex].BlankVoyage = false;
							row.voyageDetails[vIndex].gfsamount = 0;
							row.voyageDetails[vIndex].gfscomments = '';
							if (row.voyageDetails[vIndex].gfsproformaCost == undefined || row.voyageDetails[vIndex].gfsproformaCost == 0) {
								row.voyageDetails[vIndex].gfsproformaCost = data.gfsproformaCost;
							}
							row.voyageDetails[vIndex].gfsactualCost = data.gfsactualCost;


							if (data.voyageClose == true) {
								row.voyageDetails[vIndex].gfsswapValue = ((row.voyageDetails[vIndex].gfsactualCost / row.gfsVesselCap) * row.gfsteus).toFixed(2);

								angular.forEach(table.partnerscharges, function(rowdet, index) {
									if (index == trIndex) {

										nonGfsteustot = 0;

										angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
											angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

												if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
													nonGfsteustot = nonGfsteustot + rowdetnew.nongfsteus;
												}

											});
										});

										angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
											angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

												if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
													voydet.nongfsswapValue = ((row.voyageDetails[vIndex].gfsswapValue / nonGfsteustot) * rowdetnew.nongfsteus).toFixed(2);
												}

											});
										});

									}
								});

							} else {
								row.voyageDetails[vIndex].gfsswapValue = ((row.voyageDetails[vIndex].gfsproformaCost / row.gfsVesselCap) * row.gfsteus).toFixed(2);

								angular.forEach(table.partnerscharges, function(rowdet, index) {
									if (index == trIndex) {

										nonGfsteustot = 0;

										angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
											angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

												if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
													nonGfsteustot = nonGfsteustot + rowdetnew.nongfsteus;
												}

											});
										});

										angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
											angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

												if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
													voydet.nongfsswapValue = ((row.voyageDetails[vIndex].gfsswapValue / nonGfsteustot) * rowdetnew.nongfsteus).toFixed(2);
												}

											});
										});

									}
								});

							}
							$scope.calculateGFSExcess();
							$scope.calculateNONGFSExcess();

						}).error(function(data) {
						});

					} else {

						$http.post('app/swapDecNew/getPartnerSwapProAct?voyage=' + row.voyageDetails[vIndex].gfsvoyage).success(function(data) {

							swapCost = 0;
							vesselcap = 0;
							teustot = 0;

							angular.forEach(table.gfscharges, function(rowdet, index) {
								if (index == trIndex) {
									angular.forEach(rowdet.chargesDetails, function(rowdetnew, ind) {
										angular.forEach(rowdetnew.voyageDetails, function(voydet, vind) {

											if (voydet.gfsVoyage != 'BLANK VOYAGE') {
												swapCost = swapCost + parseFloat(voydet.gfsswapValue);
												vesselcap = vesselcap + rowdetnew.gfsVesselCap;
												teustot = teustot + rowdetnew.gfsteus;
											}

										});
									});
								}
							});


							row.voyageDetails[vIndex].BlankVoyage = false;
							row.voyageDetails[vIndex].gfsamount = 0;
							row.voyageDetails[vIndex].gfscomments = '';
							if (row.voyageDetails[vIndex].gfsproformaCost == undefined || row.voyageDetails[vIndex].gfsproformaCost == 0) {
								row.voyageDetails[vIndex].gfsproformaCost = data.gfsproformaCost;
							}
							row.voyageDetails[vIndex].gfsactualCost = data.gfsactualCost;
							
							vesselcap = vesselcap + row.gfsVesselCap;
							teustot = teustot + row.gfsteus;

							if (data.voyageClose == true) {

								row.voyageDetails[vIndex].gfsswapValue = ((row.voyageDetails[vIndex].gfsactualCost / row.gfsVesselCap) * row.gfsteus).toFixed(2);
								swapCost = swapCost + parseFloat(row.voyageDetails[vIndex].gfsswapValue);

							} else {

								row.voyageDetails[vIndex].gfsswapValue = ((row.voyageDetails[vIndex].gfsproformaCost / row.gfsVesselCap) * row.gfsteus).toFixed(2);
								swapCost = swapCost + parseFloat(row.voyageDetails[vIndex].gfsswapValue);

							}

							angular.forEach(table.partnerscharges, function(rowdet, index) {
								if (index == trIndex) {

									nonGfsteustot = 0;

									angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
										angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

											if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
												nonGfsteustot = nonGfsteustot + rowdetnew.nongfsteus;
											}

										});
									});

									angular.forEach(rowdet.chargesDetailsNew, function(rowdetnew, ind) {
										angular.forEach(rowdetnew.voyageDetailsNew, function(voydet, vind) {

											if (voydet.nongfsVoyage != 'BLANK VOYAGE') {
												voydet.nongfsswapValue = ((swapCost / nonGfsteustot) * rowdetnew.nongfsteus).toFixed(2);
											}

										});
									});

								}
							});

							$scope.calculateGFSExcess();
							$scope.calculateNONGFSExcess();

						}).error(function(data) {
						});

					}
				}
			}
		} else {
			if (row.voyageDetailsNew[vIndex].nongfsvoyage == 'BLANK VOYAGE') {
				row.voyageDetailsNew[vIndex].BlankVoyage = true;
				row.voyageDetailsNew[vIndex].nongfsproformaCost = 0;
				row.voyageDetailsNew[vIndex].nongfsactualCost = 0;
				row.voyageDetailsNew[vIndex].nongfsswapValue = 0;

			} else {

				if (objrow.nongfsallocation == 'POL-POD WISE') {
					row.voyageDetailsNew[vIndex].BlankVoyage = false;
					row.voyageDetailsNew[vIndex].nongfsswapValue = 0;
					row.voyageDetailsNew[vIndex].nongfsproformaCost = 0;
					row.voyageDetailsNew[vIndex].nongfsactualCost = 0;
					row.voyageDetailsNew[vIndex].nongfsamount = 0;
					row.voyageDetailsNew[vIndex].nongfscomments = '';

				} else {
					row.voyageDetailsNew[vIndex].BlankVoyage = false;
					row.voyageDetailsNew[vIndex].nongfsproformaCost = 0;
					row.voyageDetailsNew[vIndex].nongfsactualCost = 0;
					row.voyageDetailsNew[vIndex].nongfsamount = 0;
					row.voyageDetailsNew[vIndex].nongfscomments = '';
				}
			}

			$scope.calculateGFSExcess();
			$scope.calculateNONGFSExcess();

		}
		$scope.calculateTot();

	}

	$scope.calculateTot = function() {

		var gfslen = 0;
		var nongfslen = 0;

		var marsa = 0;
		var nongfs = 0;
		
		var proamt = 0;
		var actamt = 0;
		var gfsswaptamt = 0;
		var nongfsswapamt = 0;
		

		angular.forEach($scope.swapDeclar.swapDeclarList, function(swapDet, tIndex) {
			angular.forEach(swapDet.charges[0].gfscharges, function(chargeDet, index) {
				angular.forEach(chargeDet.chargesDetails, function(charge, cindex) {
					angular.forEach(charge.voyageDetails, function(objcharge, vindex) {

						if (tIndex == marsa) {

							if (index == gfslen) {

								if (objcharge.gfsvoyage != 'BLANK VOYAGE') {

									proamt = proamt + parseFloat(objcharge.gfsproformaCost);
									actamt = actamt + parseFloat(objcharge.gfsactualCost);
									gfsswaptamt = gfsswaptamt + parseFloat(objcharge.gfsswapValue);
									
								}
							}
						} else {
							gfslen = 0;
							if (index == gfslen) {

								if (objcharge.gfsvoyage != 'BLANK VOYAGE') {

									proamt = proamt + parseFloat(objcharge.gfsproformaCost);
									actamt = actamt + parseFloat(objcharge.gfsactualCost);
									gfsswaptamt = gfsswaptamt + parseFloat(objcharge.gfsswapValue);
								}
							}
							marsa = tIndex;
						}
						chargeDet.gfsProformaTot = parseFloat(proamt).toFixed(2);
						chargeDet.gfsActualTot = parseFloat(actamt).toFixed(2);
						chargeDet.gfsswapValueTot = parseFloat(gfsswaptamt).toFixed(2);
					});
				});
				gfslen++;
				proamt = 0;
				actamt = 0;
				gfsswaptamt = 0;
			});
		});

		angular.forEach($scope.swapDeclar.swapDeclarList, function(swapDet, tIndex) {
			angular.forEach(swapDet.charges[0].partnerscharges, function(chargeDet, index) {
				angular.forEach(chargeDet.chargesDetailsNew, function(charge, cindex) {
					angular.forEach(charge.voyageDetailsNew, function(objcharge, vindex) {

						if (tIndex == nongfs) {

							if (index == nongfslen) {

								if (objcharge.nongfsvoyage != 'BLANK VOYAGE') {
									nongfsswapamt = nongfsswapamt +  parseFloat(objcharge.nongfsswapValue);
								}

							}
						} else {
							nongfslen = 0;

							if (index == nongfslen) {

								if (objcharge.nongfsvoyage != 'BLANK VOYAGE') {
									nongfsswapamt = nongfsswapamt +  parseFloat(objcharge.nongfsswapValue);
								}

							}
							nongfs = tIndex;

						}
						chargeDet.nongfsswapValueTot = parseFloat(nongfsswapamt).toFixed(2);

					});
				});
				nongfslen++;
				nongfsswapamt = 0;
			});
		});


	}

	$scope.calculateGFSExcess = function() {

		var gfsswaptot = 0;
		var gfsteustot = 0;
		var gfscomptot = 0;

		angular.forEach($scope.swapDeclar.swapDeclarList, function(swapDet, tIndex) {

			gfsswaptot = 0;
			gfsteustot = 0;
			gfscomptot = 0;

			angular.forEach(swapDet.charges[0].gfscharges, function(chargeDet, index) {
				angular.forEach(chargeDet.chargesDetails, function(charge, trindex) {
					angular.forEach(charge.voyageDetails, function(objcharge, vindex) {

						gfsswaptot = parseFloat(objcharge.gfsswapValue) + gfsswaptot;

						if (objcharge.gfsamount != undefined && objcharge.gfsamount != '') {
							gfscomptot = gfscomptot + parseFloat(objcharge.gfsamount);
						}
					});

					gfsteustot = charge.gfsteus + gfsteustot;

				});
			});

			$scope.swapDeclar.swapDeclarList[tIndex].gfsTotTeus = gfsteustot;
			$scope.swapDeclar.swapDeclarList[tIndex].gfsTotSwap = gfsswaptot.toFixed(2);
			$scope.swapDeclar.swapDeclarList[tIndex].gfsTotComp = gfscomptot;

			//if (swapDet.nongfsTotSwap != undefined && swapDet.nongfsTotSwap != null && swapDet.nongfsTotSwap != '') {
			//	swapDet.totDiff = swapDet.gfsTotSwap - swapDet.nongfsTotSwap;
			//}

		});

	}

	$scope.calculateNONGFSExcess = function() {

		var partnerteustot = 0;
		var partnerswaptot = 0;
		var nongfscomptot = 0;

		angular.forEach($scope.swapDeclar.swapDeclarList, function(swapDet, tIndex) {

			partnerteustot = 0;
			partnerswaptot = 0;
			nongfscomptot = 0;

			angular.forEach(swapDet.charges[0].partnerscharges, function(chargeDet, index) {
				angular.forEach(chargeDet.chargesDetailsNew, function(charge, index) {
					angular.forEach(charge.voyageDetailsNew, function(objcharge, index) {

						if (objcharge.nongfsvoyage == 'BLANK VOYAGE') {
							//partnerswaptot = 0;
						} else {
							partnerswaptot = parseFloat(objcharge.nongfsswapValue) + partnerswaptot;
						}

						if (objcharge.nongfsamount != undefined && objcharge.nongfsamount != '') {
							nongfscomptot = nongfscomptot + parseFloat(objcharge.nongfsamount);
						}

					});

					partnerteustot = charge.nongfsteus + partnerteustot;

				});
			});

			$scope.swapDeclar.swapDeclarList[tIndex].nongfsTotTeus = partnerteustot;
			$scope.swapDeclar.swapDeclarList[tIndex].nongfsTotSwap = partnerswaptot.toFixed(2);
			$scope.swapDeclar.swapDeclarList[tIndex].nongfsTotComp = nongfscomptot;
			
			/*if($scope.swapDeclar.swapDeclarList[tIndex].nongfsTotComp != undefined && $scope.swapDeclar.swapDeclarList[tIndex].nongfsTotComp != null && $scope.swapDeclar.swapDeclarList[tIndex].nongfsTotComp > 0){
				$scope.swapDeclar.swapDeclarList[tIndex].gfsTotSwap = ($scope.swapDeclar.swapDeclarList[tIndex].gfsTotSwap - $scope.swapDeclar.swapDeclarList[tIndex].nongfsTotComp).toFixed(2);
			}*/

			//if ($scope.swapDeclar.swapDeclarList[tIndex].gfsTotSwap != undefined && $scope.swapDeclar.swapDeclarList[tIndex].gfsTotSwap != null && $scope.swapDeclar.swapDeclarList[tIndex].gfsTotSwap != '') {
			$scope.swapDeclar.swapDeclarList[tIndex].totDiff = $scope.swapDeclar.swapDeclarList[tIndex].gfsTotSwap - $scope.swapDeclar.swapDeclarList[tIndex].nongfsTotSwap;
			//}

		});

	}

	$scope.onSubmit = function(quotationForm, swapDeclar) {

		var alert = '';
		$scope.gfsflag = true;
		$scope.nongfsflag = true;

		angular.forEach($scope.swapDeclar.swapDeclarList, function(row, index) {

			if ($scope.swapDeclar.cycles == undefined || $scope.swapDeclar.cycles == '') {
				$scope.swapDeclar.cycles = row.gfsCycleFrom;
			} else {
				$scope.swapDeclar.cycles = $scope.swapDeclar.cycles + ',' + row.gfsCycleFrom;
			}

			angular.forEach(row.charges[0].gfscharges, function(chargeDet, index) {
				angular.forEach(chargeDet.chargesDetails, function(charge, trindex) {
					angular.forEach(charge.voyageDetails, function(objcharge, vindex) {

						if (objcharge.gfsvoyage == 'BLANK VOYAGE') {
							if (objcharge.gfsamount != null && objcharge.gfsamount != 0 && objcharge.gfsamount != '') {
								$scope.gfsflag = true;
							} else {
								$scope.gfsflag = false;
								alert += 'Please provide Compensation amount for Blank Voyages on MARSALINER!';
							}
						}

					});
				});
			});

			angular.forEach(row.charges[0].partnerscharges, function(chargeDet, index) {
				angular.forEach(chargeDet.chargesDetailsNew, function(charge, index) {
					angular.forEach(charge.voyageDetailsNew, function(objcharge, index) {

						if (objcharge.nongfsvoyage == 'BLANK VOYAGE') {
							if (objcharge.nongfsamount != null && objcharge.nongfsamount != 0 && objcharge.nongfsamount != '') {
								$scope.nongfsflag = true;
							} else {
								$scope.nongfsflag = false;
								alert += 'Please provide Compensation amount for Blank Voyages on Partners Side!';
							}
						}

					});
				});
			});

		});

		if ($scope.swapDeclar.swapDec == undefined || $scope.swapDeclar.swapDec == '') {
			logger.logError("Please select Swap!");
		} else if ($scope.swapDeclar.swapType == undefined || $scope.swapDeclar.swapType == '') {
			logger.logError("Please select Swap Type!");
		} else {

			if ($scope.gfsflag && $scope.nongfsflag && alert == '') {
				$http.post('app/swapDecNew/swapDecUpdate ', $scope.swapDeclar).success(function(data) {

					if (data.success) {
						logger.logSuccess("Data Updated Successfully");
						$location.path('/swapdeclaration/list');
					} else {
						logger.logError("Error in Update!");
					}

				}).error(function(data) {
					logger.logError("Error Please Try Again");
				});
			} else {
				logger.logError(alert);
				$scope.swapDeclar.cycles = '';
			}
		}
	}

	$scope.cancel = function() {
		$location.path("/swapdeclaration/list");

	};


	$scope.compJvPost = function() {

		$scope.checkFlag = false;
		$scope.noncheckFlag = false;

		angular.forEach($scope.swapDeclar.swapDeclarList, function(row, index) {
			angular.forEach(row.charges[0].gfscharges, function(chargeDet, index) {
				angular.forEach(chargeDet.chargesDetails, function(charge, trindex) {
					angular.forEach(charge.voyageDetails, function(objcharge, vindex) {
						if (objcharge.gfsvoyage == 'BLANK VOYAGE') {
							if (objcharge.gfsamount != null && objcharge.gfsamount != 0 && objcharge.gfsamount != '') {
								$scope.checkFlag = true;
							} else {
								$scope.checkFlag = false;
							}
						}
					});
				});
			});

			angular.forEach(row.charges[0].partnerscharges, function(chargeDet, index) {
				angular.forEach(chargeDet.chargesDetailsNew, function(charge, index) {
					angular.forEach(charge.voyageDetailsNew, function(objcharge, index) {
						if (objcharge.nongfsvoyage == 'BLANK VOYAGE') {
							if (objcharge.nongfsamount != null && objcharge.nongfsamount != 0 && objcharge.nongfsamount != '') {
								$scope.noncheckFlag = true;
							} else {
								$scope.noncheckFlag = false;
							}
						}
					});
				});
			});
		});

		//if($scope.checkFlag && $scope.noncheckFlag){
		$http.post('app/swapDecNew/compJvPost', $scope.swapDeclar).success(function(data) {
			if (data.success) {
				logger.logSuccess("Compensation amount JV posted Successfully!");
				$location.path('/swapdeclaration/list');
			} else {
				logger.logError("Error while posting Compensation amount JV!");
			}
		}).error(function(data) {
		});
		//}else{
		//	logger.logError("There is no Compensation amount present for posting JV!");
		//}

	};
	
	 $scope.openPopup = function(trxIndex, objBean,trIndex, row,cIndex, obj,vIndex,objVoy,cycle){
		 $scope.poplist = {
			 jvcycle: cycle,
			 trxInd: trxIndex,
			 rowInd: trIndex,
			 voyInd:vIndex,
			 cind:cIndex,
			 jvDate:''
		 }; 
         $('#approvebutton').attr('disabled', true);
              ngDialog.open({
                scope : $scope,
                template : 'estimateacctposting',
                controller : $controller('swapJVpopupCtrl', {
                    $scope : $scope
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
         }
         
	$scope.openPopupPartner = function(trxIndex, objBean, trIndex, row,cIndex, obj, vIndex, objVoy, cycle) {
		$scope.poplist = {
			jvcycle: cycle,
			trxInd: trxIndex,
			rowInd: trIndex,
			voyInd: vIndex,
			 cind:cIndex,
			jvDate: ''
		};
		$('#approvebutton').attr('disabled', true);
		ngDialog.open({
			scope: $scope,
			template: 'estimateacctposting',
			controller: $controller('swapPartnerJVpopupCtrl', {
				$scope: $scope
			}),
			className: 'ngdialog-theme-plain',
			showClose: false,
			closeByDocument: false,
			closeByEscape: false,
			preCloseCallback: $scope.getList
		});
	}
	
	 $scope.openDatePopup = function(trxIndex, objBean, cycle){
		 $scope.poplist = {
			 jvcycle: cycle,
			 trxInd: trxIndex,
			 rowInd: '',
			  voyInd:'',
			 jvDate:''
		 }; 
         $('#approvebutton').attr('disabled', true);
              ngDialog.open({
                scope : $scope,
                template : 'estimateacctposting',
                controller : $controller('swapJVpopupCtrlOld', {
                    $scope : $scope
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
         }
         
         $scope.openDateCompPopup = function(trxIndex, objBean, cycle){
		 $scope.popComplist = {
			 jvcycle: cycle,
			 trxInd: trxIndex,
			 rowInd: '',
			  voyInd:'',
			 jvDate:''
		 }; 
         $('#approvebutton').attr('disabled', true);
              ngDialog.open({
                scope : $scope,
                template : 'estimateacctposting',
                controller : $controller('compJVpopupCtrl', {
                    $scope : $scope
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
         }


	

	$scope.removeDeclarCycle = function(trxind, objBean) {
		$scope.tablerow = [];
		angular.forEach($scope.swapDeclar.swapDeclarList, function(obj, index) {
			console.log(index);
			if (trxind < index) {
				$scope.tablerow.push(obj);
			} else {

			}
		});
		$scope.swapDeclar.swapDeclarList = $scope.tablerow;
	}

});
app.controller('SwapdeclarationViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, $stateParams,$controller) {
	var swapNo = $stateParams.swapNo;

	$scope.lSwapDeclarationBeanobjs = [];
	$http.post('app/swapdeclaration/view', swapNo).success(function(data) {
		$scope.lSwapDeclarationBeanobj = data.lSwapDeclarationBeanView;
	}).error(function(data) {
		logger.logError("Error Please Try Again");
	});

	$scope.cancel = function() {
		$location.path("/swapdeclaration/list");

	};

});
app.controller('swapJVpopupCtrlOld', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,ngDialog, $timeout) {
    $timeout(function() {
        $('#estimate_approve_Date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        }, 500);
    
   $scope.confirm = function(){
        $scope.poplist.jvDate=$('#approvedDt').val();
        if( $scope.poplist.jvDate=='' ||  $scope.poplist.jvDate==null){
            logger.logError("Please select date.");
        }
		else {
			var res = $scope.poplist.jvDate.split("/");
			$scope.jvPost($scope.poplist.trxInd,$scope.poplist.jvDate,$scope.poplist.jvcycle,$scope.poplist.voyInd,$scope.poplist.rowInd);
			ngDialog.close();
                 }
            
        }
    
    
    $scope.jvPost = function(trxIndex, jvDate, cycle,voyindx,rowInd) {

		$scope.checkJVFlag = false;
		$scope.noncheckJVFlag = false;
		$scope.swapDeclar.jvCycle = cycle;
		$scope.swapDeclar.jvDate = jvDate;
		$scope.swapDeclar.rowInd = rowInd;

		angular.forEach($scope.swapDeclar.swapDeclarList, function(row, index) {
			if (trxIndex == index) {
				angular.forEach(row.charges[0].gfscharges, function(chargeDet, cindex) {
					angular.forEach(chargeDet.chargesDetails, function(charge, trindex) {
						angular.forEach(charge.voyageDetails, function(objcharge, vindex) {
							if (objcharge.gfsvoyage == 'BLANK VOYAGE') {

							} else {
								if (objcharge.gfsswapValue != null && objcharge.gfsswapValue != 0 && objcharge.gfsswapValue != '') {
									$scope.checkJVFlag = true;
								} else {
									$scope.checkJVFlag = false;
								}
							}
						});
					});
					
				});
			}
		});

		if ($scope.checkJVFlag) {
			$http.post('app/swapDecNew/swapJvPostOld', $scope.swapDeclar).success(function(data) {
				if (data.success) {
					logger.logSuccess("JV posted Successfully! " + data.jvNo);
					$location.path('/swapdeclaration/list');
				} else {
					if(data.message != ''){
						logger.logError(data.message);
					}else{
					logger.logError("Error while posting JV!");
					}
				}
			}).error(function(data) {
			});
		} else {
			logger.logError("Please check whether the Voyage is Closed in the system! (or) that any of the swap value is zero or empty before posting JV!");
		}

	};
	
	
    $scope.closePopup = function(){
        ngDialog.close();
        $('#approvebutton').attr('disabled', false);
    }
});
app.controller('swapJVpopupCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,ngDialog, $timeout) {
    $timeout(function() {
        $('#estimate_approve_Date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        }, 500);
    
   $scope.confirm = function(){
        $scope.poplist.jvDate=$('#approvedDt').val();
        if( $scope.poplist.jvDate=='' ||  $scope.poplist.jvDate==null){
            logger.logError("Please select date.");
        }
		else {
			var res = $scope.poplist.jvDate.split("/");
			$scope.jvPost($scope.poplist.trxInd,$scope.poplist.jvDate,$scope.poplist.jvcycle,$scope.poplist.voyInd,$scope.poplist.rowInd,$scope.poplist.cind);
			ngDialog.close();
                 }
            
        }
    
    
    $scope.jvPost = function(trxIndex, jvDate, cycle,voyindx,rowInd,cind) {

		$scope.checkJVFlag = false;
		$scope.noncheckJVFlag = false;
		$scope.swapDeclar.jvCycle = cycle;
		$scope.swapDeclar.jvDate = jvDate;
		$scope.swapDeclar.rowInd = rowInd;

		angular.forEach($scope.swapDeclar.swapDeclarList, function(row, index) {
			if (trxIndex == index) {
				angular.forEach(row.charges[0].gfscharges, function(chargeDet, cindex) {
					if(rowInd == cindex){
					angular.forEach(chargeDet.chargesDetails, function(charge, trindex) {
						if(cind == trindex){
						angular.forEach(charge.voyageDetails, function(objcharge, vindex) {
							if(voyindx == vindex){
							if (objcharge.gfsvoyage == 'BLANK VOYAGE') {

							} else {
								if (objcharge.gfsswapValue != null && objcharge.gfsswapValue != 0 && objcharge.gfsswapValue != '') {
									if(objcharge.voyageClose){
									$scope.checkJVFlag = true;
									objcharge.buttonFlag = true;
									}else{
										$scope.checkJVFlag = false;
										objcharge.buttonFlag = false;
									}
								} else {
									$scope.checkJVFlag = false;
								}
							}
							}else{
								objcharge.buttonFlag = false;
							}
						});
						}
					});
					}
				});
			}
		});

		if ($scope.checkJVFlag) {
			$http.post('app/swapDecNew/swapJvPost', $scope.swapDeclar).success(function(data) {
				if (data.success) {
					logger.logSuccess("JV posted Successfully! " + data.jvNo);
					$location.path('/swapdeclaration/list');
				} else {
					if(data.message != ''){
						logger.logError(data.message);
					}else{
					logger.logError("Error while posting JV!");
					}
				}
			}).error(function(data) {
			});
		} else {
			logger.logError("Please check whether the Voyage is Closed in the system! (or) that any of the swap value is zero or empty before posting JV!");
		}

	};
	
	
    $scope.closePopup = function(){
        ngDialog.close();
        $('#approvebutton').attr('disabled', false);
    }
});
app.controller('swapPartnerJVpopupCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,ngDialog, $timeout) {
    $timeout(function() {
        $('#estimate_approve_Date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        }, 500);
    
   $scope.confirm = function(){
        $scope.poplist.jvDate=$('#approvedDt').val();
        if( $scope.poplist.jvDate=='' ||  $scope.poplist.jvDate==null){
            logger.logError("Please select date.");
        }
		else {
			var res = $scope.poplist.jvDate.split("/");
			$scope.jvPost($scope.poplist.trxInd,$scope.poplist.jvDate,$scope.poplist.jvcycle,$scope.poplist.voyInd,$scope.poplist.rowInd,$scope.poplist.cind);
			ngDialog.close();
                 }
            
        }
    
    
    $scope.jvPost = function(trxIndex, jvDate, cycle,voyindx,rowInd,cind) {

		$scope.checkJVFlag = false;
		$scope.noncheckJVFlag = false;
		$scope.swapDeclar.jvCycle = cycle;
		$scope.swapDeclar.jvDate = jvDate;
		$scope.swapDeclar.rowInd = rowInd;

		angular.forEach($scope.swapDeclar.swapDeclarList, function(row, index) {
			if (trxIndex == index) {
				angular.forEach(row.charges[0].partnerscharges, function(chargeDet, cindex) {
					if(rowInd == cindex){
					angular.forEach(chargeDet.chargesDetailsNew, function(charge, trindex) {
						if(cind == trindex){
						angular.forEach(charge.voyageDetailsNew, function(objcharge, vindex) {
							if(voyindx == vindex){
							if (objcharge.nongfsvoyage == 'BLANK VOYAGE') {

							} else {
								if (objcharge.nongfsswapValue != null && objcharge.nongfsswapValue != 0 && objcharge.nongfsswapValue != 0.0 && objcharge.nongfsswapValue != '') {
									//if(objcharge.voyageClose){
									$scope.checkJVFlag = true;
									objcharge.buttonFlag = true;
//									}else{
//										$scope.checkJVFlag = false;
//										objcharge.buttonFlag = false;
//									}
								} else {
									$scope.checkJVFlag = false;
								}
							}
							}else{
								objcharge.buttonFlag = false;
							}
						});
						}
					});
					}
				});
			}
		});

		if ($scope.checkJVFlag) {
			$http.post('app/swapDecNew/pertnersswapJvPost', $scope.swapDeclar).success(function(data) {
				if (data.success) {
					logger.logSuccess("JV posted Successfully! " + data.jvNo);
					$location.path('/swapdeclaration/list');
				} else {
					if(data.message != ''){
						logger.logError(data.message);
					}else{
					logger.logError("Error while posting JV!");
					}
				}
			}).error(function(data) {
			});
		} else {
			logger.logError("Please check whether the Voyage is Closed in the system! (or) that any of the swap value is zero or empty before posting JV!");
		}

	};
	
	
    $scope.closePopup = function(){
        ngDialog.close();
        $('#approvebutton').attr('disabled', false);
    }
});
app.controller('compJVpopupCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,ngDialog, $timeout) {
    $timeout(function() {
        $('#estimate_approve_Date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        }, 500);
    
   $scope.confirm = function(){
        $scope.popComplist.jvDate=$('#approvedDt').val();
        if( $scope.popComplist.jvDate=='' ||  $scope.popComplist.jvDate==null){
            logger.logError("Please select date.");
        }
		else {
			var res = $scope.popComplist.jvDate.split("/");
			$scope.jvPost($scope.popComplist.trxInd,$scope.popComplist.jvDate,$scope.popComplist.jvcycle);
			ngDialog.close();
                 }
            
        }
    
    
    $scope.jvPost = function(trxIndex, jvDate, cycle) {

		$scope.checkJVFlag = false;
		$scope.noncheckJVFlag = false;
		$scope.swapDeclar.jvCycle = cycle;
		$scope.swapDeclar.jvDate = jvDate;

		angular.forEach($scope.swapDeclar.swapDeclarList, function(row, index) {
			if (trxIndex == index) {
				angular.forEach(row.charges[0].gfscharges, function(chargeDet, cindex) {
					angular.forEach(chargeDet.chargesDetails, function(charge, trindex) {
						angular.forEach(charge.voyageDetails, function(objcharge, vindex) {
							if (objcharge.gfsvoyage == 'BLANK VOYAGE') {
								if (objcharge.gfsamount != null && objcharge.gfsamount != 0 && objcharge.gfsamount != '') {
									$scope.checkJVFlag = true;
								} else {
									$scope.checkJVFlag = false;
								}
							} 
						});
					});
				});
				
				if(!$scope.checkJVFlag){
				angular.forEach(row.charges[0].partnerscharges, function(chargeDet, cindex) {
					angular.forEach(chargeDet.chargesDetailsNew, function(charge, trindex) {
						angular.forEach(charge.voyageDetailsNew, function(objcharge, vindex) {
							if (objcharge.nongfsvoyage == 'BLANK VOYAGE') {
								if (objcharge.nongfsamount != null && objcharge.nongfsamount != 0 && objcharge.nongfsamount != '') {
									$scope.noncheckJVFlag = true;
								} else {
									$scope.noncheckJVFlag = false;
								}
							}
						});
					});
				});
				}
			}
		});

		if ($scope.checkJVFlag || $scope.noncheckJVFlag) {
			$http.post('app/swapDecNew/compJvPost', $scope.swapDeclar).success(function(data) {
				if (data.success) {
					logger.logSuccess("Compensation JV posted Successfully! - "+ data.jvNo);
					var url = 'app/journalVoucher/print?journalNo=' + data.jvNo;
					var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
					wnd.print();
					$location.path('/swapdeclaration/list');
				} else {
					logger.logError("Error while posting JV!");
				}
			}).error(function(data) {
			});
		} else {
			logger.logError("Please check that any of the swap value is zero or empty before posting JV!");
		}

	};
	
	
    $scope.closePopup = function(){
        ngDialog.close();
        $('#approvebutton').attr('disabled', false);
    }
});


