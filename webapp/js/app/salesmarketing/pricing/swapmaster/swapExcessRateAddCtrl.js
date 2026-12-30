app.controller('swapExcessRateAddCtrl', function($scope, $rootScope, $stateParams, $timeout, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService) {

	$scope.edit = false;

	$scope.swapExcess = {
		swapDec: '',
		swapType: '',
		cycleFrom: '',
		cycles: '',
		charges: [{
			gfssector: '',
			gfsPol: '',
			gfsPod: '',
			nongfssector: '',
			nongfsPol: '',
			nongfsPod: '',
			chargesDetails: [{
				rowheader: [],
				polList: [],
				handson: []
			}],
			chargesDetailsNew: [{
				rowheader: [],
				ppolList: [],
				handsonswap: []
			}]
		}]
	}

	$scope.sectorList = [];

	$scope.getswap = function() {

		$http.post('app/swapDecNew/getSwapListExcess?swapNo=' + $stateParams.swapNo).success(function(data) {

			$scope.swapExcess.swapDecId = $stateParams.swapNo;
			$scope.swapExcess.swapDec = $stateParams.swapDec;
			$scope.swapExcess.swapType = $stateParams.swapType;
			$scope.cyclefromList = data.swapDecBean.cycleList;
			$scope.cleardata('cycleFrom');
		});

	};

	$scope.getswap();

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

	$scope.generateSel('cycleFrom');


	$scope.swapList = [];

	$scope.getswapList = function() {

		$http.post('app/swapDecNew/getSwapList').success(function(data) {
			$scope.swapList = data;

		}).error(function(data) {
		});
	};
	$scope.getswapList();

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

	$scope.generateSel('cycleFrom');

	$http.post('app/commonUtility/getSectorForSwap?swapId=' + $stateParams.swapNo).success(function(data) {
		$scope.sectorList = data.secList;
		$scope.sectorListNew = data.secListNew;
	}).error(function(data) {
	});

	$scope.addRow = function() {

		var chargedata = [{
			gfssector: '',
			gfsPol: '',
			gfsPod: '',
			nongfssector: '',
			nongfsPol: '',
			nongfsPod: '',
			chargesDetails: [{
				rowheader: [],
				polList: [],
				handson: []
			}],
			chargesDetailsNew: [{
				rowheader: [],
				ppolList: [],
				handsonswap: []
			}]
		}]
		$scope.swapExcess.charges.push(chargedata);
		var len = $scope.swapExcess.charges.length;
		var ln = len - 1;
		$http.get('app/Quotation/handsonData').success(function(datas) {
			if (datas.success == true) {
				var data = datas.ldata;
				$scope.surcharge = data[0].surchargeDefault;
				$scope.surchargesData = data[0].surchargeDefault;
				$scope.surchargesDataSwap = angular.copy(data[0].surchargeDefault);
				$scope.defaultdata = angular.copy($scope.surchargesData);
				$scope.container = data[0].container;
				$scope.getSurchargeNOTDefault = data[0].surcharge;

				$http.get('app/Quotation/getPort').success(function(datas) {
					$scope.quotation.charges[ln].chargesDetails[0].polList = datas.lQuotationBean;
					$scope.quotation.charges[ln].chargesDetailsNew[0].ppolList = datas.lQuotationBean;
				}).error(function(data) {

				});

				hideActivePapers(ln, 'handsongfs', $scope.surchargesData, $scope.container);
				hideActivePapers1(ln, 'handsonswap', $scope.surchargesDataSwap, $scope.container);

			}
		}).error(function(data) {

		});

	}

	$scope.removeRow = function(table) {
		$scope.tablerow = [];
		angular.forEach($scope.swapExcess.charges, function(row, index) {
			var check = row.select;// $('#section' + index + ':checked').val();
			console.log(index);
			if (check == undefined || check == "") {
				$scope.tablerow.push(row);
			} else {

			}
		});
		$scope.swapExcess.charges = $scope.tablerow;
	};

	$scope.cancel = function() {
		$location.path("/swapdeclaration/list");
	}

	$scope.doubleshowTable = function(index, row) {

		var n = $("#handsondiv" + index).css("display");

		if (n == 'none') {
			$("#handsondiv" + index).css("display", "block");
			$("#handsondivswap" + index).css("display", "block");

			$scope.addindex = index;
		} else if (n == 'block') {

			$("#handsondiv" + index).css("display", "none");
			$("#handsondivswap" + index).css("display", "none");

		}
	}

	function hideActivePapers(index, handsontable, data, container) {

		var hot = $("#handsongfs" + index).handsontable({
			data: data,
			fillHandle: false,

			minSpareRows: 1,
			colHeaders: ["TYPE OF CHARGES", "M20", "M40", "D20", "D40", "NIL"],
			colWidths: [200, 50, 50, 50, 50, 100],
			columns: [{

				"data": "Type",
				"type": 'autocomplete',
				"source": $scope.getSurchargeNOTDefault,
				"strict": false
			}, {
				"data": "M20",
				"format": "0.000",
				"type": "numeric",
				"default": 0.0
			}, {
				"data": "M40",
				"format": "0.000",
				"type": "numeric"
			},
			/* {
				"data" : "M45",
				"format" : "0.000",
				"type" : "numeric"
			},*/
			{
				"data": "D20",
				"format": "0.000",
				"type": "numeric"
			}, {
				"data": "D40",
				"format": "0.000",
				"type": "numeric"
			},
			/* {
				"data" : "D45",
				"format" : "0.000",
				"type" : "numeric"
			},*/
			{

				"data": "nilvalues",
				"type": 'autocomplete',
				"source": ["NIL"],
				"strict": false
			}],
			autoWrapRow: true,
			contextMenu: true,

			afterChange: function(changes, source) {

				if (source === 'convert')
					return;

				var r, g, b, hex, i = 0, len, value;
				if (changes != null) {

					value = changes[i][3];
					console.log(i);
					var columnHeader = changes[i][1];
					var rownum = changes[i][0];
					if (columnHeader == 'Type' && changes.length == 1) {

						if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
							$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
							return;
						}
						if (changes[i][3] != changes[i][2]) {
							var data = $("#" + handsontable + "" + index).handsontable('getData');

							var vaild = false;
							angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {

								if (handsondata.trim() == changes[i][3].trim()) {
									vaild = true;
								}
							});

							if (!vaild) {
								$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

								logger.logError(changes[i][3] + " Surcharge not present in system");
								return;
							}
							var evaild = true;
							angular.forEach(data, function(handsondata, index) {
								if (index != rownum) {
									if (handsondata.Type == changes[i][3]) {
										evaild = false;
									}
								}

							});

							if (!evaild) {
								$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

								logger.logError(changes[i][3] + " Already exists");
								return;
							}

							for (var i = 1; i <= 6; i++) {
								$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
							}
						}

					}

					if (columnHeader == "M20") {
						$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
						// $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

					}

					if (columnHeader == "D20") {
						$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
						//$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

					}

				}

			}

		});

	}

	function hideActivePapers1(index, handsontable, data, container) {

		var hot = $("#handsonswap" + index).handsontable({
			data: data,
			fillHandle: false,

			minSpareRows: 1,
			colHeaders: ["TYPE OF CHARGES", "M20", "M40", "D20", "D40", "NIL"],
			colWidths: [200, 50, 50, 50, 50, 100],
			columns: [{

				"data": "Type",
				"type": 'autocomplete',
				"source": $scope.getSurchargeNOTDefault,
				"strict": false
			}, {
				"data": "M20",
				"format": "0.000",
				"type": "numeric",
				"default": 0.0
			}, {
				"data": "M40",
				"format": "0.000",
				"type": "numeric"
			},
			/* {
				"data" : "M45",
				"format" : "0.000",
				"type" : "numeric"
			},*/
			{
				"data": "D20",
				"format": "0.000",
				"type": "numeric"
			}, {
				"data": "D40",
				"format": "0.000",
				"type": "numeric"
			},
			/* {
				"data" : "D45",
				"format" : "0.000",
				"type" : "numeric"
			},*/
			{

				"data": "nilvalues",
				"type": 'autocomplete',
				"source": ["NIL"],
				"strict": false
			}],
			autoWrapRow: true,
			contextMenu: true,

			afterChange: function(changes, source) {

				if (source === 'convert')
					return;

				var r, g, b, hex, i = 0, len, value;
				if (changes != null) {

					value = changes[i][3];
					console.log(i);
					var columnHeader = changes[i][1];
					var rownum = changes[i][0];
					if (columnHeader == 'Type' && changes.length == 1) {

						if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
							$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
							return;
						}
						if (changes[i][3] != changes[i][2]) {
							var data = $("#" + handsontable + "" + index).handsontable('getData');

							var vaild = false;
							angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {

								if (handsondata.trim() == changes[i][3].trim()) {
									vaild = true;
								}
							});

							if (!vaild) {
								$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

								logger.logError(changes[i][3] + " Surcharge not present in system");
								return;
							}
							var evaild = true;
							angular.forEach(data, function(handsondata, index) {
								if (index != rownum) {
									if (handsondata.Type == changes[i][3]) {
										evaild = false;
									}
								}

							});

							if (!evaild) {
								$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

								logger.logError(changes[i][3] + " Already exists");
								return;
							}

							for (var i = 1; i <= 6; i++) {
								$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
							}
						}

					}

					if (columnHeader == "M20") {
						$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
						// $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

					}

					if (columnHeader == "D20") {
						$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
						//$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

					}

				}

			}

		});

	}


	$scope.onSubmit = function(swapExcessrateForm, swapExcess) {



		angular.forEach($scope.swapExcess.cycleFrom, function(row, index) {

			if ($scope.swapExcess.cycles == undefined || $scope.swapExcess.cycles == '') {
				$scope.swapExcess.cycles = row.id;
			} else {
				$scope.swapExcess.cycles = $scope.swapExcess.cycles + ',' + row.id;
			}

		});

		angular.forEach($scope.swapExcess.charges, function(row, index) {

			var gtdata = JSON.stringify($("#handsongfs" + index).handsontable("getData"));
			var gtJSON = JSON.parse(gtdata);
			row.chargesDetails[0].handson = gtJSON;

			var gtdata1 = JSON.stringify($("#handsonswap" + index).handsontable("getData"));
			var gtJSON1 = JSON.parse(gtdata1);
			row.chargesDetailsNew[0].handsonswap = gtJSON1;

		});

		$http.post('app/swapDecNew/swapDecExcessSave ', $scope.swapExcess).success(function(data) {

			if (data.success) {
				logger.logSuccess("Data Saved Successfully");
				$location.path('/swapdeclaration/list');
			} else {
				logger.logError("Error in Save!");
			}

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});


	}


});

app.controller('swapExcessRateEditCtrl', function($scope, $rootScope, $stateParams, $timeout, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService) {

	$scope.edit = true;

	$scope.swapExcess = {
		swapDec: '',
		swapType: '',
		cycleFrom: '',
		cycles: '',
		charges: []

	}
	
	$scope.sectorList = [];
	$scope.sectorListNew = [];
	
	 $scope.copyQuot = function(index, row,charges) {
       
        angular.forEach(charges,function(obj,cindex){
	var check = obj.select;
				console.log(cindex);
			if (check != undefined && check != "" && check != false) {
				$("#handsongfs" + index).handsontable("loadData", angular.copy($("#handsongfs" + cindex).handsontable("getData")));
				$("#handsonswap" + index).handsontable("loadData", angular.copy($("#handsonswap" + cindex).handsontable("getData")));
			} else {
				//logger.logError("Please select the sector for which the Voyage is going to be added!");
			}

		});
    }


	$scope.getswap = function() {

		$http.post('app/swapDecNew/getSwapListExcess?swapNo=' + $stateParams.swapNo).success(function(data) {

			$scope.swapExcess.swapDecId = $stateParams.swapNo;
			$scope.swapExcess.swapDec = data.swapDecBean.swapDec;
			$scope.swapExcess.swapType = data.swapDecBean.swapType;
			$scope.cyclefromList = data.swapDecBean.cycleList;
			if (data.swapDecBean.cycles != null && data.swapDecBean.cycles != "") {
				$scope.swapExcess.cycleFrom = data.swapDecBean.cycles.split(",");
			}
			$scope.cleardata('cycleFrom');
			
			$http.post('app/commonUtility/getSectorForSwap?swapId=' + $stateParams.swapNo).success(function(data) {
				$scope.sectorList = data.secList;
				$scope.sectorListNew = data.secListNew;
			}).error(function(data) {
			});

			angular.forEach(data.swapDecBean.charges, function(row, ln) {
				
				
						var tabledata = {
							select: '',
							gfssector: row.gfssector,
							gfsPol: row.gfsPol,
							gfsPod: row.gfsPod,
							nongfssector: row.nongfssector,
							nongfsPol: row.nongfsPol,
							nongfsPod: row.nongfsPod,
							chargesDetails: [{
								rowheader: [],
								polList: [],
								handson: row.chargesDetails[0].handson
							}],
							chargesDetailsNew: [{
								rowheader: [],
								ppolList: [],
								handsonswap: row.chargesDetailsNew[0].handsonswap
							}]
						}
						
						$scope.swapExcess.charges.push(tabledata);

				$http.get('app/Quotation/handsonData').success(function(datas) {
					if (datas.success == true) {
						var data = datas.ldata;
						$scope.surcharge = data[0].surchargeDefault;
						$scope.surchargesData = data[0].surchargeDefault;
						$scope.surchargesDataSwap = angular.copy(data[0].surchargeDefault);
						$scope.defaultdata = angular.copy($scope.surchargesData);
						$scope.container = data[0].container;
						$scope.getSurchargeNOTDefault = data[0].surcharge;

						$http.get('app/swapDecNew/getPortsForSwapExcess?swapId=' + $stateParams.swapNo +'&sector='+row.gfssector+'&refId='+'MARSALINER').success(function(datas) {
							row.chargesDetails[0].polList = datas.portList;
						}).error(function(data) {

						});
						
						$http.get('app/swapDecNew/getPortsForSwapExcess?swapId=' + $stateParams.swapNo +'&sector='+row.nongfssector+'&refId='+'NONGFS').success(function(datas) {
							row.chargesDetailsNew[0].ppolList = datas.portListNew;
						}).error(function(data) {

						});

						hideActivePapers(ln, 'handsongfs', row.chargesDetails[0].handson, $scope.container);
						hideActivePapers1(ln, 'handsonswap', row.chargesDetailsNew[0].handsonswap, $scope.container);


					}
				});
			});
		});

	};

	$scope.getswap();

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

	$scope.generateSel('cycleFrom');

	$http.post('app/commonUtility/getSectorForSwap?swapId=' + $stateParams.swapNo).success(function(data) {
		$scope.sectorList = data.secList;
		$scope.sectorListNew = data.secListNew;
	}).error(function(data) {
	});

	$scope.addRow = function() {

		var chargedata = {
			select: '',
			gfssector: '',
			gfsPol: '',
			gfsPod: '',
			nongfssector: '',
			nongfsPol: '',
			nongfsPod: '',
			chargesDetails: [{
				rowheader: [],
				polList: [],
				handson: []
			}],
			chargesDetailsNew: [{
				rowheader: [],
				ppolList: [],
				handsonswap: []
			}]
		}
		$scope.swapExcess.charges.push(chargedata);
		var len = $scope.swapExcess.charges.length;
		var ln = len - 1;
		$http.get('app/Quotation/handsonData').success(function(datas) {
			if (datas.success == true) {
				var data = datas.ldata;
				$scope.surcharge = data[0].surchargeDefault;
				$scope.surchargesData = data[0].surchargeDefault;
				$scope.surchargesDataSwap = angular.copy(data[0].surchargeDefault);
				$scope.defaultdata = angular.copy($scope.surchargesData);
				$scope.container = data[0].container;
				$scope.getSurchargeNOTDefault = data[0].surcharge;

				$http.get('app/Quotation/getPort').success(function(datas) {
					$scope.swapExcess.charges[ln].chargesDetails[0].polList = datas.lQuotationBean;
					$scope.swapExcess.charges[ln].chargesDetailsNew[0].ppolList = datas.lQuotationBean;
				}).error(function(data) {

				});

				hideActivePapers(ln, 'handsongfs', $scope.surchargesData, $scope.container);
				hideActivePapers1(ln, 'handsonswap', $scope.surchargesDataSwap, $scope.container);

			}
		}).error(function(data) {

		});

	}

	$scope.removeRow = function(table) {
		$scope.tablerow = [];
		angular.forEach($scope.swapExcess.charges, function(row, index) {
			var check = row.select;// $('#section' + index + ':checked').val();
			console.log(index);
			if (check == undefined || check == "") {
				$scope.tablerow.push(row);
			} else {

			}
		});
		$scope.swapExcess.charges = $scope.tablerow;
	};

	$scope.cancel = function() {
		$location.path("/swapdeclaration/list");
	}

	$scope.doubleshowTable = function(index, row) {

		var n = $("#handsondiv" + index).css("display");

		if (n == 'none') {
			$("#handsondiv" + index).css("display", "block");
			$("#handsondivswap" + index).css("display", "block");

			$scope.addindex = index;
		} else if (n == 'block') {

			$("#handsondiv" + index).css("display", "none");
			$("#handsondivswap" + index).css("display", "none");

		}
	}

	function hideActivePapers(index, handsontable, data, container) {

		var hot = $("#handsongfs" + index).handsontable({
			data: data,
			fillHandle: false,

			minSpareRows: 1,
			colHeaders: ["TYPE OF CHARGES", "M20", "M40", "D20", "D40"],
			colWidths: [200, 100, 100, 100, 100],
			columns: [{

				"data": "Type",
				"type": 'autocomplete',
				"source": $scope.getSurchargeNOTDefault,
				"strict": false
			}, {
				"data": "M20",
				"format": "0.000",
				"type": "numeric",
				"default": 0.0
			}, {
				"data": "M40",
				"format": "0.000",
				"type": "numeric"
			},
			/* {
				"data" : "M45",
				"format" : "0.000",
				"type" : "numeric"
			},*/
			{
				"data": "D20",
				"format": "0.000",
				"type": "numeric"
			}, {
				"data": "D40",
				"format": "0.000",
				"type": "numeric"
			}/*,
			 {
				"data" : "D45",
				"format" : "0.000",
				"type" : "numeric"
			},
			{

				"data": "nilvalues",
				"type": 'autocomplete',
				"source": ["NIL"],
				"strict": false
			}*/
			],
			autoWrapRow: true,
			contextMenu: true,

			afterChange: function(changes, source) {

				if (source === 'convert')
					return;

				var r, g, b, hex, i = 0, len, value;
				if (changes != null) {

					value = changes[i][3];
					console.log(i);
					var columnHeader = changes[i][1];
					var rownum = changes[i][0];
					if (columnHeader == 'Type' && changes.length == 1) {

						if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
							$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
							return;
						}
						if (changes[i][3] != changes[i][2]) {
							var data = $("#" + handsontable + "" + index).handsontable('getData');

							var vaild = false;
							angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {

								if (handsondata.trim() == changes[i][3].trim()) {
									vaild = true;
								}
							});

							if (!vaild) {
								$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

								logger.logError(changes[i][3] + " Surcharge not present in system");
								return;
							}
							var evaild = true;
							angular.forEach(data, function(handsondata, index) {
								if (index != rownum) {
									if (handsondata.Type == changes[i][3]) {
										evaild = false;
									}
								}

							});

							if (!evaild) {
								$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

								logger.logError(changes[i][3] + " Already exists");
								return;
							}

							for (var i = 1; i <= 6; i++) {
								$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
							}
						}

					}

					if (columnHeader == "M20") {
						$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
						// $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

					}

					if (columnHeader == "D20") {
						$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 4, 2 * value, 'convert');
						//$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

					}

				}

			}

		});

	}

	function hideActivePapers1(index, handsontable, data, container) {

		var hot = $("#handsonswap" + index).handsontable({
			data: data,
			fillHandle: false,

			minSpareRows: 1,
			colHeaders: ["TYPE OF CHARGES", "M20", "M40", "D20", "D40"],
			colWidths: [200, 100, 100, 100, 100],
			columns: [{

				"data": "Type",
				"type": 'autocomplete',
				"source": $scope.getSurchargeNOTDefault,
				"strict": false
			}, {
				"data": "M20",
				"format": "0.000",
				"type": "numeric",
				"default": 0.0
			}, {
				"data": "M40",
				"format": "0.000",
				"type": "numeric"
			},
			/* {
				"data" : "M45",
				"format" : "0.000",
				"type" : "numeric"
			},*/
			{
				"data": "D20",
				"format": "0.000",
				"type": "numeric"
			}, {
				"data": "D40",
				"format": "0.000",
				"type": "numeric"
			}/* ,
			{
				"data" : "D45",
				"format" : "0.000",
				"type" : "numeric"
			},
			{

				"data": "nilvalues",
				"type": 'autocomplete',
				"source": ["NIL"],
				"strict": false
			}*/
			],
			autoWrapRow: true,
			contextMenu: true,

			afterChange: function(changes, source) {

				if (source === 'convert')
					return;

				var r, g, b, hex, i = 0, len, value;
				if (changes != null) {

					value = changes[i][3];
					console.log(i);
					var columnHeader = changes[i][1];
					var rownum = changes[i][0];
					if (columnHeader == 'Type' && changes.length == 1) {

						if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
							$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
							return;
						}
						if (changes[i][3] != changes[i][2]) {
							var data = $("#" + handsontable + "" + index).handsontable('getData');

							var vaild = false;
							angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {

								if (handsondata.trim() == changes[i][3].trim()) {
									vaild = true;
								}
							});

							if (!vaild) {
								$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

								logger.logError(changes[i][3] + " Surcharge not present in system");
								return;
							}
							var evaild = true;
							angular.forEach(data, function(handsondata, index) {
								if (index != rownum) {
									if (handsondata.Type == changes[i][3]) {
										evaild = false;
									}
								}

							});

							if (!evaild) {
								$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

								logger.logError(changes[i][3] + " Already exists");
								return;
							}

							for (var i = 1; i <= 6; i++) {
								$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
							}
						}

					}

					if (columnHeader == "M20") {
						$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
						// $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

					}

					if (columnHeader == "D20") {
						$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 4, 2 * value, 'convert');
						//$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

					}

				}

			}

		});

	}


	$scope.onSubmit = function(swapExcessrateForm, swapExcess) {


		var ct = '';
		angular.forEach($scope.swapExcess.cycleFrom, function(row, index) {

			if (ct == '') {
				ct = row;
			} else {
				ct += ',' + row;
			}

		});

		$scope.swapExcess.cycles = ct;

		angular.forEach($scope.swapExcess.charges, function(row, index) {

			var gtdata = JSON.stringify($("#handsongfs" + index).handsontable("getData"));
			var gtJSON = JSON.parse(gtdata);
			row.chargesDetails[0].handson = gtJSON;

			var gtdata1 = JSON.stringify($("#handsonswap" + index).handsontable("getData"));
			var gtJSON1 = JSON.parse(gtdata1);
			row.chargesDetailsNew[0].handsonswap = gtJSON1;

		});

		$http.post('app/swapDecNew/swapDecExcessSave ', $scope.swapExcess).success(function(data) {

			if (data.success) {
				logger.logSuccess("Data Saved Successfully");
				$location.path('/swapdeclaration/list');
			} else {
				logger.logError("Error in Save!");
			}

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});


	}


});
app.controller('swapExcessRateDetailCtrl', function($scope, $rootScope, $stateParams, $timeout, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService) {

	$scope.$watch('swapExcess.charges[trIndex].gfssector', function(newValue, oldValue) {
		if (newValue != undefined && newValue != "") {
			
			$http.get('app/swapDecNew/getPortsForSwapExcess?swapId=' + $stateParams.swapNo +'&sector='+newValue+'&refId='+'MARSALINER').success(function(datas) {
							$scope.swapExcess.charges[$scope.$index].polList = datas.portList;
						}).error(function(data) {

						});
						
		/*	$http.post('app/Quotation/getServicePort', newValue).success(function(data) {
				$scope.swapExcess.charges[$scope.$index].polList = data;
				if ($scope.edit) {
					var obj = $filter('filter')($scope.swapExcess.charges[$scope.$index].polList, {
						id: $scope.swapExcess.charges[$scope.$index].gfsPol
					}, true);
					if (obj == undefined || obj.length <= 0) {
						$scope.swapExcess.charges[$scope.$index].polList.push({
							"id": $scope.swapExcess.charges[$scope.$index].gfsPol,
							"text": $scope.swapExcess.charges[$scope.$index].gfsPol
						})
					}

					var obj1 = $filter('filter')($scope.swapExcess.charges[$scope.$index].polList, {
						id: $scope.swapExcess.charges[$scope.$index].gfsPod
					}, true);
					if (obj1 == undefined || obj1.length <= 0) {
						$scope.swapExcess.charges[$scope.$index].polList.push({
							"id": $scope.swapExcess.charges[$scope.$index].gfsPod,
							"text": $scope.swapExcess.charges[$scope.$index].gfsPod
						})
					}
				}
			}).error(function(data) {
			});*/
		}
	});

	$scope.$watch('swapExcess.charges[trIndex].nongfssector', function(newValue, oldValue) {
		if (newValue != undefined && newValue != "") {



			$http.get('app/swapDecNew/getPortsForSwapExcess?swapId=' + $stateParams.swapNo + '&sector=' + newValue + '&refId=' + 'NONGFS').success(function(datas) {
				$scope.swapExcess.charges[$scope.$index].ppolList = datas.portListNew;
			}).error(function(data) {

			});

			/*$http.post('app/Quotation/getServicePort', newValue).success(function(data) {
				$scope.swapExcess.charges[$scope.$index].ppolList = data;
				if ($scope.edit) {
					var obj = $filter('filter')($scope.swapExcess.charges[$scope.$index].ppolList, {
						id: $scope.swapExcess.charges[$scope.$index].nongfsPol
					}, true);
					if (obj == undefined || obj.length <= 0) {
						$scope.swapExcess.charges[$scope.$index].ppolList.push({
							"id": $scope.swapExcess.charges[$scope.$index].nongfsPol,
							"text": $scope.swapExcess.charges[$scope.$index].nongfsPol
						})
					}

					var obj1 = $filter('filter')($scope.swapExcess.charges[$scope.$index].ppolList, {
						id: $scope.swapExcess.charges[$scope.$index].nongfsPod
					}, true);
					if (obj1 == undefined || obj1.length <= 0) {
						$scope.swapExcess.charges[$scope.$index].ppolList.push({
							"id": $scope.swapExcess.charges[$scope.$index].nongfsPod,
							"text": $scope.swapExcess.charges[$scope.$index].nongfsPod
						})
					}
				}
			}).error(function(data) {
			});*/
		}

	});

	$scope.$watch('swapExcess.charges[trIndex].gfsPol', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			var pol = newValue.split("-");
			var pod = $scope.swapExcess.charges[$scope.$index].gfsPod.split("-");
			if (pod != null && pod != '' && pod != undefined && pod != '') {
				if (parseFloat(pod[0]) == parseFloat(pol[0]) && pod[1] == pol[1]) {
					$scope.swapExcess.charges[$scope.$index].gfsPol = '';
					logger.logError("Please select different POL and POD!");
					return false;
				}else if(parseFloat(pod[0]) < parseFloat(pol[0])){
					$scope.swapExcess.charges[$scope.$index].gfsPol = '';
					logger.logError("Please select POD greater than POL!");
					return false;
				}

			}
		}
	});

	$scope.$watch('swapExcess.charges[trIndex].gfsPod', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			var pod = newValue.split("-");
			var pol = $scope.swapExcess.charges[$scope.$index].gfsPol.split("-");
			if (pol != null && pol != '' && pol != undefined && pol != '') {
				if (parseFloat(pod[0]) == parseFloat(pol[0]) && pod[1] == pol[1]) {
					$scope.swapExcess.charges[$scope.$index].gfsPod = '';
					logger.logError("Please select different POL and POD");
					return false;
				}else if(parseFloat(pod[0]) < parseFloat(pol[0])){
					$scope.swapExcess.charges[$scope.$index].gfsPod = '';
					logger.logError("Please select POD greater than POL!");
					return false;
				}

			}
		}
	});

	$scope.$watch('swapExcess.charges[trIndex].nongfsPol', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			var pol = newValue.split("-");
			var pod = $scope.swapExcess.charges[$scope.$index].nongfsPod.split("-");
			if (pod != null && pod != '' && pod != undefined && pod != '') {
				if (parseFloat(pod[0]) == parseFloat(pol[0]) && pod[1] == pol[1]) {
					$scope.swapExcess.charges[$scope.$index].nongfsPol = '';
					logger.logError("Please select different POL and POD");
					return false;
				}else if(parseFloat(pod[0]) < parseFloat(pol[0])){
					$scope.swapExcess.charges[$scope.$index].nongfsPol = '';
					logger.logError("Please select POD greater than POL!");
					return false;
				}

			}
		}
	});

	$scope.$watch('swapExcess.charges[trIndex].nongfsPod', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			var pod = newValue.split("-");
			var pol = $scope.swapExcess.charges[$scope.$index].nongfsPol.split("-");
			if (pol != null && pol != '' && pol != undefined && pol != '') {
				if (parseFloat(pod[0]) == parseFloat(pol[0]) && pod[1] == pol[1]) {
					$scope.swapExcess.charges[$scope.$index].nongfsPod = '';
					logger.logError("Please select different POL and POD");
					return false;
				}else if(parseFloat(pod[0]) < parseFloat(pol[0])){
					$scope.swapExcess.charges[$scope.$index].nongfsPod = '';
					logger.logError("Please select POD greater than POL!");
					return false;
				}

			}
		}
	});

});	