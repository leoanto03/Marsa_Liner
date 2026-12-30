app.controller('dpwtransCtrl', function($scope, $rootScope, sharedProperties, validationService, toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {
	$scope.dpwtrans = {
		port: '',
		year: '',
		fromDate: '',
		fromCount: '',
		toDate: '',
		yearlybudget: 0,
		monthlybudget: 0
	}
	$scope.lastyearList = [];
	$scope.portList = [];
	$scope.getYear = function() {
		$scope.lastyearList = [];
		var d = new Date();

		for (var i = 15; i >= 1; i--) {
			var data = {};
			var year = d.getFullYear() - i;
			data['id'] = "" + year;
			data['text'] = "" + year;
			$scope.lastyearList.push(data);
		}
		var data = {};
		var year = d.getFullYear();
		data['id'] = "" + year;
		data['text'] = "" + year;
		$scope.lastyearList.push(data);

		for (var i = 1; i < 5; i++) {
			var data = {};
			var year = d.getFullYear() + i;
			data['id'] = "" + year;
			data['text'] = "" + year;
			$scope.lastyearList.push(data);
		}
		$scope.dpwtrans.year = d.getFullYear();

		return $scope.lastyearList;
	}
	$scope.getYear();
	var d = new Date();
	$scope.dpwtrans.year = "" + d.getFullYear();

	$http.post('app/dashboard/getUserObj').success(function(datas) {
		$scope.userDetails = datas;
	}).error(function(datas) {
	});

	$http.get('app/customerRateRequest/polport').success(function(datas) {
		$scope.portList = datas.commonUtilityBean;

	}).error(function(data) {

	});
	$scope.checkhandson = false;
	$scope.reset = function() {
		$scope.dpwtrans = {
			port: '',
			year: ''
		}
	}
	$scope.save = function() {

	}
	function firstRowRenderer(instance, td, row, col, prop, value, cellProperties) {
		Handsontable.renderers.TextRenderer.apply(this, arguments);
		td.style.fontWeight = 'bold';
		td.style.color = '#ffffff';
		td.style.background = '#EE2C2C';
	}

	function emptyRowRenderer(instance, td, row, col, prop, value, cellProperties) {
		Handsontable.renderers.TextRenderer.apply(this, arguments);
		td.style.fontWeight = 'bold';
		td.style.background = '#ffffff';
	}
	var hot;
	var hot1;
	var flag = false;
	$scope.show = function() {
		var msg = '';
		if (!angular.isDefined($scope.dpwtrans.port) || $scope.dpwtrans.port == '') {
			msg = msg + "<li>PORT :Field is required.</li>";
		} if (!angular.isDefined($scope.dpwtrans.fromDate) || $scope.dpwtrans.fromDate == '' && !angular.isDefined($scope.dpwtrans.toDate) || $scope.dpwtrans.toDate == '') {
			msg = msg + "<li>From and To Date :Field is required.</li>";
		}



		// Assuming $scope.dpwtrans.fromDate and $scope.dpwtrans.toDate are in 'MM/DD/YYYY' format
		var inputStartDate = $scope.dpwtrans.fromDate;  // dynamic start date from input
		var inputEndDate = $scope.dpwtrans.toDate;      // dynamic end date from input

		// Convert the input strings to Date objects
		var startDate = new Date(inputStartDate);  // Convert the input start date to Date
		var endDate = new Date(inputEndDate);      // Convert the input end date to Date

		// Parse the dates to check if they are within the valid range
		var fromDate = new Date($scope.dpwtrans.fromDate);
		var toDate = new Date($scope.dpwtrans.toDate);

		// Check if fromDate and toDate are within the range (startDate to endDate)
		if (fromDate < startDate || fromDate > endDate) {
			msg = msg + "<li>From DATE must be within the range " + inputStartDate + " to " + inputEndDate + ".</li>";
		}

		if (toDate < startDate || toDate > endDate) {
			msg = msg + "<li>To DATE must be within the range " + inputStartDate + " to " + inputEndDate + ".</li>";
		}

		// Check if the date range between fromDate and toDate does not exceed one year
		var timeDiff = toDate - fromDate; // Difference in milliseconds
		var daysDiff = timeDiff / (1000 * 3600 * 24); // Convert milliseconds to days

		/*// If the difference is greater than 365 days (i.e., more than a year)
		if (daysDiff > 365) {
			msg = msg + "<li>The date range between From DATE and To DATE must not exceed one year.</li>";
		}*/

		// Optionally check if toDate is earlier than fromDate
		if (toDate < fromDate) {
			msg = msg + "<li>To DATE cannot be earlier than From DATE.</li>";
		}


		if (msg != '') {
			logger.logError(msg);
		} else {
			$scope.checkhandson = true;



			$http.get('app/customerRateRequest/polport').success(function(datas) {
				$scope.portList = datas.commonUtilityBean;

			}).error(function(data) {

			});

			let parts = $scope.dpwtrans.fromDate.split("/"); // ["30", "04", "2025"]
			let month = parseInt(parts[1]); // 4
			var startYear = parseInt(parts[2]); // 4

			$scope.dpwtrans.fromCount = month;
			var startMonthIndex = parseInt($scope.dpwtrans.fromCount); // 6 for JUL
			var monthCounter = 1;

			$http.post('app/transModify/dpwTrans', $scope.dpwtrans).success(function(data) {
				$('.LoadingIndicator').show();
				$scope.rowCollection = data.list;
				var dpwdata = [["", "", "Discharge-transhipment", "", "", "", "Load-transhipment", "", "", "", "CONSOLIDATED LADEN", "", "CONSOLIDATED EMPTY"],
				["", "", "20ft", "", "40ft", "", "20ft", "", "40ft", "", "20ft", "40ft", "20ft", "40ft", "Consolidated Total Moves", "OTHER CALCULATION"],
				["", "", "Laden", "Mty", "Laden", "Mty", "Laden", "Mty", "Laden", "Mty", "Discharge & Load", "Discharge & Load", "Discharge & Load", "Discharge & Load", "", "Month Budget", "Cumulative Moves", "Pending Target", "Monthly Variance"]];
				if (angular.isDefined($scope.rowCollection) && $scope.rowCollection.length > 0) {
					angular.forEach($scope.rowCollection, function(handsondata, index) {

						dpwdata.push(handsondata);
					});
				} else {
					var arr = { 1: "JAN", 2: "FEB", 3: "MAR", 4: "APR", 5: "MAY", 6: "JUN", 7: "JUL", 8: "AUG", 9: "SEP", 10: "OCT", 11: "NOV", 12: "DEC" };

					for (var i = 0; i < 12; i++) {  // Start from i = 0 and loop 12 times
						var index = ((startMonthIndex - 1 + i) % 12) + 1;  // Adjust the month calculation

						var displayYear = (startMonthIndex - 1 + i >= 12) ? startYear + 1 : startYear;

						var displayMonth = arr[index];
						var monthWithYear = displayMonth + "-" + displayYear;

						dpwdata.push([monthCounter, monthWithYear, 0, 0, 0, 0, 0, 0, 0, 0.0, 0, 0, 0]);
						monthCounter++;
					}

				}
				var j = 15;
				var lastDataRow = dpwdata.slice(3).filter(row => !isNaN(parseInt(row[0]))); // Exclude headers (first 3 rows)
				var lastSerial = lastDataRow.length > 0 ? parseInt(lastDataRow[lastDataRow.length - 1][0]) : 0;
				
				var maxcolumn = lastSerial;
				
				dpwdata.push([lastSerial+1, "Total", '', '', '', '', '', '', '', '', '', '', '', '', '', '', '', '', '']);

				/*dpwdata.push(["","TARGET MOVES ACHIEVED",' ',' ',' ',' ',' ',' ',' ',' ','',' ',' ',' ',' ','','','','']);
			    
				dpwdata.push(["","EXCESS / SHORTFALL",' ',' ',' ',' ',' ',' ',' ',' ','',' ','',' ','','','','','']);*/

				var hot = $("#example1").handsontable({
					data: dpwdata,
					colWidths: [20, 80, 80, 80, 80, 80, 80, 80, 80, 80, 80, 80, 80, 80, 80, 80, 80, 80, 80],
					rowHeaders: false,
					colHeaders: false,
					contextMenu: false,
					formulas: false,
					allowRemoveRow: false,
					allowInsertRow: false,
					minSpareRows: 0,
					minSpareCols: 0,
					mergeCells: [
						{ row: 0, col: 2, rowspan: 1, colspan: 4 },
						{ row: 0, col: 6, rowspan: 1, colspan: 4 },
						{ row: 0, col: 10, rowspan: 1, colspan: 2 },
						{ row: 0, col: 12, rowspan: 1, colspan: 2 },
						{ row: 1, col: 2, rowspan: 1, colspan: 2 },
						{ row: 1, col: 4, rowspan: 1, colspan: 2 },
						{ row: 1, col: 6, rowspan: 1, colspan: 2 },
						{ row: 1, col: 8, rowspan: 1, colspan: 2 },
						{ row: 1, col: 14, rowspan: 2, colspan: 1 },
						{ row: 1, col: 15, rowspan: 1, colspan: 4 },
						{ row: 16, col: 1, rowspan: 1, colspan: 9 },
						{ row: 16, col: 10, rowspan: 1, colspan: 3 },
						{ row: 17, col: 1, rowspan: 1, colspan: 9 },
						{ row: 17, col: 10, rowspan: 1, colspan: 3 }
					],
					hiddenColumns: {
						columns: [0],
						indicators: true
					},
					cells: function(row, col, prop) {
						var cellProperties = {};

						if (row == 1 || row == 2 || row == 0 || col == 1 || col == 0) {
							cellProperties.readOnly = true;
							cellProperties.className = "htCenter";
						} else {
							cellProperties.className = "htRight";
						}
						let lastColumnIndex = dpwdata.length - 1;

						if ((parseInt(lastColumnIndex) < 0) && col === lastColumnIndex) {
							cellProperties.renderer = firstRowRenderer;
						}

						return cellProperties;
					}, onChange: function(changes, source) {
						if (source === 'convert' || source === 'paste')
							return;

						$scope.sumofhandson();
						source = 'convert';


					}, afterChange: function(changes, source) {
						if (source === 'convert')
							return;

						var r, g, b, hex, i = 0, len, value;
						if (changes != null) {
							var columnHeader = changes[i][1];
							var rownum = changes[i][0];
							if (columnHeader == 2 || columnHeader == 3 || columnHeader == 4 || columnHeader == 5 ||
								columnHeader == 6 || columnHeader == 7 || columnHeader == 8 || columnHeader == 9) {
								var j = 15;

								$scope.sumofhandson();



							}

						}

					}

				});
				$('.LoadingIndicator').hide();
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		}
	}
	$scope.sumofhandson = function() {
		$('.LoadingIndicator').show();
		var data = $("#example1").handsontable('getData');
		
		let lastColumnIndex = data.length - 1;

		var dis_lad_20 = 0, dis_lad_40 = 0, load_lad_20 = 0, load_lad_40 = 0,
			dis_emp_20 = 0, dis_emp_40 = 0, load_emp_20 = 0, load_emp_40 = 0,
			con_dis_laden_load_laden_20 = 0, con_dis_laden_load_laden_40 = 0, con_dis_empty_load_empty_20 = 0, con_dis_empty_load_empty__40 = 0,
			moves = 0, burget = 0, burget = 0, cumulativeMoves = 0, pendingtarget = 0, remainingBudget = 0;
		var condition = '';
		var rownumber = [];
		const yearlyBudget = parseFloat($scope.dpwtrans.yearlybudget || 0);
		const monthlyBudget = parseFloat($scope.dpwtrans.monthlybudget || 0);

		for (var i = 3; i < data.length - 1; i++) {
			let disLad20 = parseInt(data[i][2]) || 0;
			let disEmp20 = parseInt(data[i][3]) || 0;
			let disLad40 = parseInt(data[i][4]) || 0;
			let disEmp40 = parseInt(data[i][5]) || 0;

			let loadLad20 = parseInt(data[i][6]) || 0;
			let loadEmp20 = parseInt(data[i][7]) || 0;
			let loadLad40 = parseInt(data[i][8]) || 0;
			let loadEmp40 = parseInt(data[i][9]) || 0;

			dis_lad_20 += disLad20;
			dis_emp_20 += disEmp20;
			dis_lad_40 += disLad40;
			dis_emp_40 += disEmp40;

			load_lad_20 += loadLad20;
			load_emp_20 += loadEmp20;
			load_lad_40 += loadLad40;
			load_emp_40 += loadEmp40;

			let totalLad20 = disLad20 + loadLad20;
			let totalLad40 = disLad40 + loadLad40;
			let totalEmp20 = disEmp20 + loadEmp20;
			let totalEmp40 = disEmp40 + loadEmp40;

			$("#example1").handsontable("setDataAtCell", i, 10, totalLad20, 'convert');
			$("#example1").handsontable("setDataAtCell", i, 11, totalLad40, 'convert');
			$("#example1").handsontable("setDataAtCell", i, 12, totalEmp20, 'convert');
			$("#example1").handsontable("setDataAtCell", i, 13, totalEmp40, 'convert');

			con_dis_laden_load_laden_20 += totalLad20;
			con_dis_laden_load_laden_40 += totalLad40;
			con_dis_empty_load_empty_20 += totalEmp20;
			con_dis_empty_load_empty__40 += totalEmp40;

			let moves = disLad20 + disEmp20 + disLad40 + disEmp40 + loadLad20 + loadEmp20 + loadLad40 + loadEmp40;
			cumulativeMoves += moves;
			let pendingTarget = yearlyBudget - cumulativeMoves;

			$("#example1").handsontable("setDataAtCell", i, 14, moves, 'convert');

			if (moves === 0) {
				$("#example1").handsontable("setDataAtCell", i, 15, 0, 'convert'); // Month Budget
				$("#example1").handsontable("setDataAtCell", i, 16, 0, 'convert'); // Cumulative Moves
				$("#example1").handsontable("setDataAtCell", i, 17, 0, 'convert'); // Pending Target
				$("#example1").handsontable("setDataAtCell", i, 18, 0, 'convert'); // Monthly Variance
			} else {
				let budget;
				if (i == 3) {
					budget = monthlyBudget;
				} else {
					budget = Math.round((parseInt(data[i - 1][17]) || 0) / (12 - (parseInt(data[i][0]) - 1)));
				}

				$("#example1").handsontable("setDataAtCell", i, 15, budget, 'convert');
				$("#example1").handsontable("setDataAtCell", i, 16, cumulativeMoves, 'convert');
				$("#example1").handsontable("setDataAtCell", i, 17, pendingTarget, 'convert');
				$("#example1").handsontable("setDataAtCell", i, 18, moves - budget, 'convert');
			}

			if (flag) {
				$scope.dpwtrans.yearlybudget = yearlyBudget;
				$scope.dpwtrans.monthlybudget = monthlyBudget;
			} else {
				$scope.dpwtrans.yearlybudget = parseInt(data[i][19]) || 0;
				$scope.dpwtrans.monthlybudget = parseInt(data[i][20]) || 0;
			}

			if (data[i][21] === null || data[i][21] === '' || data[i][21] === 'null' || data[i][21] === undefined) {
				$scope.dpwtrans.fromDate = $scope.dpwtrans.fromDate;
				$scope.dpwtrans.toDate = $scope.dpwtrans.toDate;
			} else {
				$scope.dpwtrans.fromDate = $scope.dpwtrans.fromDate;
				$scope.dpwtrans.toDate = $scope.dpwtrans.toDate;
			}
		}



		$("#example1").handsontable("setDataAtCell", lastColumnIndex, 2, dis_lad_20, 'convert');
		$("#example1").handsontable("setDataAtCell", lastColumnIndex, 3, dis_emp_20, 'convert');
		$("#example1").handsontable("setDataAtCell", lastColumnIndex, 4, dis_lad_40, 'convert');
		$("#example1").handsontable("setDataAtCell", lastColumnIndex, 5, dis_emp_40, 'convert');
		$("#example1").handsontable("setDataAtCell", lastColumnIndex, 6, load_lad_20, 'convert');
		$("#example1").handsontable("setDataAtCell", lastColumnIndex, 7, load_emp_20, 'convert');
		$("#example1").handsontable("setDataAtCell", lastColumnIndex, 8, load_lad_40, 'convert');
		$("#example1").handsontable("setDataAtCell", lastColumnIndex, 9, load_emp_40, 'convert');

		$("#example1").handsontable("setDataAtCell", lastColumnIndex, 10, con_dis_laden_load_laden_20, 'convert');
		$("#example1").handsontable("setDataAtCell", lastColumnIndex, 11, con_dis_laden_load_laden_40, 'convert');
		$("#example1").handsontable("setDataAtCell", lastColumnIndex, 12, con_dis_empty_load_empty_20, 'convert');
		$("#example1").handsontable("setDataAtCell", lastColumnIndex, 13, con_dis_empty_load_empty__40, 'convert');

		$("#example1").handsontable("setDataAtCell", lastColumnIndex, 14, cumulativeMoves, 'convert');
		/* $("#example1").handsontable("setDataAtCell", 15,15, moves-burget, 'convert');
		 $("#example1").handsontable("setDataAtCell", 15,16, moves, 'convert');
		 $("#example1").handsontable("setDataAtCell", 15,17, moves-burget, 'convert');*/

		/*moves=dis_lad_20+dis_emp_20+dis_lad_40+dis_emp_40+load_lad_20+load_emp_20+load_lad_40+load_emp_40;
		$("#example1").handsontable("setDataAtCell", 15, 14,moves, 'convert');
		$("#example1").handsontable("setDataAtCell", 16, 15,moves, 'convert');
		$("#example1").handsontable("setDataAtCell", 17, 16,moves-yearlyBudget, 'convert');*/

		//$("#example1").handsontable("setDataAtCell", 15, 11,burget, 'convert');
		//$("#example1").handsontable("setDataAtCell", 15, 12,moves-burget, 'convert');
		//$("#example1").handsontable("setDataAtCell", 16, 10,moves, 'convert');
		//$("#example1").handsontable("setDataAtCell", 17, 10,moves-burget, 'convert');
		$('.LoadingIndicator').hide();
	}


	$scope.showNew = function() {
		var msg = '';
		if (!angular.isDefined($scope.dpwtrans.port) || $scope.dpwtrans.port == '') {
			msg = msg + "<li>PORT :Field is required.</li>";
		} if (!angular.isDefined($scope.dpwtrans.fromDate) || $scope.dpwtrans.fromDate == '' && !angular.isDefined($scope.dpwtrans.toDate) || $scope.dpwtrans.toDate == '') {
			msg = msg + "<li>From and To Date :Field is required.</li>";
		}



		// Assuming $scope.dpwtrans.fromDate and $scope.dpwtrans.toDate are in 'MM/DD/YYYY' format
		var inputStartDate = $scope.dpwtrans.fromDate;  // dynamic start date from input
		var inputEndDate = $scope.dpwtrans.toDate;      // dynamic end date from input

		// Convert the input strings to Date objects
		var startDate = new Date(inputStartDate);  // Convert the input start date to Date
		var endDate = new Date(inputEndDate);      // Convert the input end date to Date

		// Parse the dates to check if they are within the valid range
		var fromDate = new Date($scope.dpwtrans.fromDate);
		var toDate = new Date($scope.dpwtrans.toDate);

		// Check if fromDate and toDate are within the range (startDate to endDate)
		if (fromDate < startDate || fromDate > endDate) {
			msg = msg + "<li>From DATE must be within the range " + inputStartDate + " to " + inputEndDate + ".</li>";
		}

		if (toDate < startDate || toDate > endDate) {
			msg = msg + "<li>To DATE must be within the range " + inputStartDate + " to " + inputEndDate + ".</li>";
		}

		// Check if the date range between fromDate and toDate does not exceed one year
		var timeDiff = toDate - fromDate; // Difference in milliseconds
		var daysDiff = timeDiff / (1000 * 3600 * 24); // Convert milliseconds to days

		/*// If the difference is greater than 365 days (i.e., more than a year)
		if (daysDiff > 365) {
			msg = msg + "<li>The date range between From DATE and To DATE must not exceed one year.</li>";
		}*/

		// Optionally check if toDate is earlier than fromDate
		if (toDate < fromDate) {
			msg = msg + "<li>To DATE cannot be earlier than From DATE.</li>";
		}


		if (msg != '') {
			logger.logError(msg);
		} else {
			$scope.checkhandson = true;



			$http.get('app/customerRateRequest/polport').success(function(datas) {
				$scope.portList = datas.commonUtilityBean;

			}).error(function(data) {

			});

			let parts = $scope.dpwtrans.fromDate.split("/"); // ["30", "04", "2025"]
			let month = parseInt(parts[1]); // 4
			var startYear = parseInt(parts[2]); // 4

			$scope.dpwtrans.fromCount = month;
			var startMonthIndex = parseInt($scope.dpwtrans.fromCount); // 6 for JUL
			var monthCounter = 1;

			$http.post('app/transModify/dpwTransNew', $scope.dpwtrans).success(function(data) {
				$scope.rowCollection = data.list;
				var dpwdata = [["", "", "Discharge-transhipment", "", "", "", "Load-transhipment", "", "", "", ""],
				["", "", "20ft", "", "40ft", "", "20ft", "", "40ft", "", "Total"],
				["", "", "Laden", "Mty", "Laden", "Mty", "Laden", "Mty", "Laden", "Mty", "Consolidated Total Moves"]];
				if (angular.isDefined($scope.rowCollection) && $scope.rowCollection.length > 0) {
					angular.forEach($scope.rowCollection, function(handsondata, index) {

						dpwdata.push(handsondata);
					});
				} else {
					var arr = { 1: "JAN", 2: "FEB", 3: "MAR", 4: "APR", 5: "MAY", 6: "JUN", 7: "JUL", 8: "AUG", 9: "SEP", 10: "OCT", 11: "NOV", 12: "DEC" };

					for (var i = 0; i < 12; i++) {  // Start from i = 0 and loop 12 times
						var index = ((startMonthIndex - 1 + i) % 12) + 1;  // Adjust the month calculation

						var displayYear = (startMonthIndex - 1 + i >= 12) ? startYear + 1 : startYear;

						var displayMonth = arr[index];
						var monthWithYear = displayMonth + "-" + displayYear;

						dpwdata.push([monthCounter, monthWithYear, 0, 0, 0, 0, 0, 0, 0, 0.0, 0, 0, 0]);
						monthCounter++;
					}

				}
				var j = 15;
				
				var lastDataRow = dpwdata.slice(3).filter(row => !isNaN(parseInt(row[0]))); // Exclude headers (first 3 rows)
				var lastSerial = lastDataRow.length > 0 ? parseInt(lastDataRow[lastDataRow.length - 1][0]) : 0;
				
				dpwdata.push([lastSerial+1, "Total", '', '', '', '', '', '', '', '', '']);

				/*dpwdata.push(["", "TARGET MOVES ACHIEVED", ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '', ' ', ' ']);

				dpwdata.push(["", "EXCESS / SHORTFALL", ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '', ' ', '']);*/

				var hot1 = $("#example2").handsontable({
					data: dpwdata,
					colWidths: [50, 100, 100, 100, 100, 100, 100, 100, 100, 100, 150],
					rowHeaders: false,
					colHeaders: false,
					contextMenu: false,
					formulas: false,
					allowRemoveRow: false,
					allowInsertRow: false,
					minSpareRows: 0,
					minSpareCols: 0,
					mergeCells: [
						{ row: 0, col: 2, rowspan: 1, colspan: 4 },
						{ row: 0, col: 6, rowspan: 1, colspan: 4 },
						{ row: 1, col: 2, rowspan: 1, colspan: 2 },
						{ row: 1, col: 4, rowspan: 1, colspan: 2 },
						{ row: 1, col: 6, rowspan: 1, colspan: 2 },
						{ row: 1, col: 8, rowspan: 1, colspan: 2 },
						{ row: 16, col: 1, rowspan: 1, colspan: 9 },
						{ row: 16, col: 10, rowspan: 1, colspan: 3 },
						{ row: 17, col: 1, rowspan: 1, colspan: 9 },
						{ row: 17, col: 10, rowspan: 1, colspan: 3 }
					],
					hiddenColumns: {
						columns: [0],
						indicators: true
					},
					cells: function(row, col, prop) {
						var cellProperties = {};

						if (row == 1 || row == 2 || row == 0 || col == 1 || col == 0) {
							cellProperties.readOnly = true;
							cellProperties.className = "htCenter";
						} else {
							cellProperties.className = "htRight";
						}
						let lastColumnIndex = dpwdata.length - 1;

						if ((parseInt(lastColumnIndex) < 0) && col === lastColumnIndex) {
							cellProperties.renderer = firstRowRenderer;
						}

						return cellProperties;
					}, onChange: function(changes, source) {
						if (source === 'convert' || source === 'paste')
							return;

						$scope.sumofhandsonNew();
						source = 'convert';


					}, afterChange: function(changes, source) {
						if (source === 'convert')
							return;

						var r, g, b, hex, i = 0, len, value;
						if (changes != null) {
							var columnHeader = changes[i][1];
							var rownum = changes[i][0];
							if (columnHeader == 2 || columnHeader == 3 || columnHeader == 4 || columnHeader == 5 ||
								columnHeader == 6 || columnHeader == 7 || columnHeader == 8 || columnHeader == 9) {
								var j = 15;

								$scope.sumofhandsonNew();
							}

						}

					}

				});
				$('.LoadingIndicator').hide();
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		}
	}

	$scope.sumofhandsonNew = function() {
		var data = $("#example2").handsontable('getData');
		let lastColumnIndex = data.length - 1;

		var dis_lad_20 = 0, dis_lad_40 = 0, load_lad_20 = 0, load_lad_40 = 0,
			dis_emp_20 = 0, dis_emp_40 = 0, load_emp_20 = 0, load_emp_40 = 0, moves = 0, burget = 0;

		for (var i = 3; i < data.length - 1; i++) {
			dis_lad_20 += parseInt(data[i][2]) || 0;
			dis_emp_20 += parseInt(data[i][3]) || 0;
			dis_lad_40 += parseInt(data[i][4]) || 0;
			dis_emp_40 += parseInt(data[i][5]) || 0;
			load_lad_20 += parseInt(data[i][6]) || 0;
			load_emp_20 += parseInt(data[i][7]) || 0;
			load_lad_40 += parseInt(data[i][8]) || 0;
			load_emp_40 += parseInt(data[i][9]) || 0;
			burget += parseInt(data[i][11]) || 0;

			moves = (parseInt(data[i][2]) || 0) + (parseInt(data[i][3]) || 0) + (parseInt(data[i][4]) || 0) +
				(parseInt(data[i][5]) || 0) + (parseInt(data[i][6]) || 0) + (parseInt(data[i][7]) || 0) +
				(parseInt(data[i][8]) || 0) + (parseInt(data[i][9]) || 0);

			$("#example2").handsontable("setDataAtCell", i, 10, moves, 'convert');
		}

		// Setting totals for the last row (index 15)
		$("#example2").handsontable("setDataAtCell", lastColumnIndex, 2, dis_lad_20, 'convert');
		$("#example2").handsontable("setDataAtCell", lastColumnIndex, 3, dis_emp_20, 'convert');
		$("#example2").handsontable("setDataAtCell", lastColumnIndex, 4, dis_lad_40, 'convert');
		$("#example2").handsontable("setDataAtCell", lastColumnIndex, 5, dis_emp_40, 'convert');
		$("#example2").handsontable("setDataAtCell", lastColumnIndex, 6, load_lad_20, 'convert');
		$("#example2").handsontable("setDataAtCell", lastColumnIndex, 7, load_emp_20, 'convert');
		$("#example2").handsontable("setDataAtCell", lastColumnIndex, 8, load_lad_40, 'convert');
		$("#example2").handsontable("setDataAtCell", lastColumnIndex, 9, load_emp_40, 'convert');

		moves = dis_lad_20 + dis_emp_20 + dis_lad_40 + dis_emp_40 + load_lad_20 + load_emp_20 + load_lad_40 + load_emp_40;
		$("#example2").handsontable("setDataAtCell", lastColumnIndex, 10, moves, 'convert');

		// Uncomment if you need to set the budget-related cells as well
		// $("#example2").handsontable("setDataAtCell", 15, 11, burget, 'convert');
		// $("#example2").handsontable("setDataAtCell", 15, 12, moves - burget, 'convert');
	}








	$scope.$watch('dpwtrans.yearlybudget', function(newValue, oldValue) {
		if (newValue) {
			$scope.dpwtrans.monthlybudget = (parseFloat(newValue) / 12).toFixed(0);
			$scope.show();
			flag = true;
		} else {
			$scope.dpwtrans.monthlybudget = 0;
			$scope.dpwtrans.monthlybudget = 0;
			$scope.show();
			flag = false;
		}
	});

	$scope.save = function() {
		$('#savebutton').attr('disabled', true);

		var msg = '';
		if (!angular.isDefined($scope.dpwtrans.port) || $scope.dpwtrans.port == '') {
			msg = msg + "<li>PORT :Field is required.</li>";
		} if (!angular.isDefined($scope.dpwtrans.fromDate) || $scope.dpwtrans.fromDate == '' && !angular.isDefined($scope.dpwtrans.toDate) || $scope.dpwtrans.toDate == '') {
			msg = msg + "<li>From and To Date :Field is required.</li>";
		}
		/*if (!angular.isDefined($scope.dpwtrans.yearlybudget) || $scope.dpwtrans.yearlybudget == '' || $scope.dpwtrans.yearlybudget == 0) {
			msg = msg + "<li>Yearly budget :Field is required.</li>";
		}*/



		// Assuming $scope.dpwtrans.fromDate and $scope.dpwtrans.toDate are in 'MM/DD/YYYY' format
		var inputStartDate = $scope.dpwtrans.fromDate;  // dynamic start date from input
		var inputEndDate = $scope.dpwtrans.toDate;      // dynamic end date from input

		// Convert the input strings to Date objects
		var startDate = new Date(inputStartDate);  // Convert the input start date to Date
		var endDate = new Date(inputEndDate);      // Convert the input end date to Date

		// Parse the dates to check if they are within the valid range
		var fromDate = new Date($scope.dpwtrans.fromDate);
		var toDate = new Date($scope.dpwtrans.toDate);

		// Check if fromDate and toDate are within the range (startDate to endDate)
		if (fromDate < startDate || fromDate > endDate) {
			msg = msg + "<li>From DATE must be within the range " + inputStartDate + " to " + inputEndDate + ".</li>";
		}

		if (toDate < startDate || toDate > endDate) {
			msg = msg + "<li>To DATE must be within the range " + inputStartDate + " to " + inputEndDate + ".</li>";
		}

		// Check if the date range between fromDate and toDate does not exceed one year
		var timeDiff = toDate - fromDate; // Difference in milliseconds
		var daysDiff = timeDiff / (1000 * 3600 * 24); // Convert milliseconds to days

		/*// If the difference is greater than 365 days (i.e., more than a year)
		if (daysDiff > 365) {
			msg = msg + "<li>The date range between From DATE and To DATE must not exceed one year.</li>";
		}*/

		// Optionally check if toDate is earlier than fromDate
		if (toDate < fromDate) {
			msg = msg + "<li>To DATE cannot be earlier than From DATE.</li>";
		}




		if (msg != '') {
			logger.logError(msg);
			$('#savebutton').attr('disabled', false);
		} else {

			$scope.obj = {
				list: $("#example1").handsontable('getData'),
				bean: $scope.dpwtrans
			}

			$http.post('app/transModify/insertDpw', $scope.obj).success(function(datas) {
				if (datas.success == true) {
					logger.logSuccess("Data saved successfully");
				} else {
					logger.logError(datas.message);
				}
				$('#savebutton').attr('disabled', false);
			}).error(function(data) {

			});

		}
	}




	$scope.saveNew = function() {
		$('#savebutton').attr('disabled', true);

		var msg = '';
		if (!angular.isDefined($scope.dpwtrans.port) || $scope.dpwtrans.port == '') {
			msg = msg + "<li>PORT :Field is required.</li>";
		} if (!angular.isDefined($scope.dpwtrans.fromDate) || $scope.dpwtrans.fromDate == '' && !angular.isDefined($scope.dpwtrans.toDate) || $scope.dpwtrans.toDate == '') {
			msg = msg + "<li>From and To Date :Field is required.</li>";
		}
		// Assuming $scope.dpwtrans.fromDate and $scope.dpwtrans.toDate are in 'MM/DD/YYYY' format
		var inputStartDate = $scope.dpwtrans.fromDate;  // dynamic start date from input
		var inputEndDate = $scope.dpwtrans.toDate;      // dynamic end date from input

		// Convert the input strings to Date objects
		var startDate = new Date(inputStartDate);  // Convert the input start date to Date
		var endDate = new Date(inputEndDate);      // Convert the input end date to Date

		// Parse the dates to check if they are within the valid range
		var fromDate = new Date($scope.dpwtrans.fromDate);
		var toDate = new Date($scope.dpwtrans.toDate);

		// Check if fromDate and toDate are within the range (startDate to endDate)
		if (fromDate < startDate || fromDate > endDate) {
			msg = msg + "<li>From DATE must be within the range " + inputStartDate + " to " + inputEndDate + ".</li>";
		}

		if (toDate < startDate || toDate > endDate) {
			msg = msg + "<li>To DATE must be within the range " + inputStartDate + " to " + inputEndDate + ".</li>";
		}

		// Check if the date range between fromDate and toDate does not exceed one year
		var timeDiff = toDate - fromDate; // Difference in milliseconds
		var daysDiff = timeDiff / (1000 * 3600 * 24); // Convert milliseconds to days

		/*// If the difference is greater than 365 days (i.e., more than a year)
		if (daysDiff > 365) {
			msg = msg + "<li>The date range between From DATE and To DATE must not exceed one year.</li>";
		}*/

		// Optionally check if toDate is earlier than fromDate
		if (toDate < fromDate) {
			msg = msg + "<li>To DATE cannot be earlier than From DATE.</li>";
		}

		if (msg != '') {
			logger.logError(msg);
			$('#savebutton').attr('disabled', false);
		} else {

			$scope.obj = {
				list: $("#example2").handsontable('getData'),
				bean: $scope.dpwtrans
			}

			$http.post('app/transModify/insertDpwNew', $scope.obj).success(function(datas) {
				if (datas.success == true) {
					logger.logSuccess("Data saved successfully");
				} else {
					logger.logError(datas.message);
				}
				$('#savebutton').attr('disabled', false);
			}).error(function(data) {

			});

		}
	}



});