app.config([ '$routeProvider', function($routeProvider) {
	/** *****TRANSLATION******* */
	$routeProvider.when('/transhQuotList/list', {
		templateUrl : 'transhipmentQuotationList',
		controller : 'TransQuotListCtrl'
	}).when('/transhQuotList/add', {
		templateUrl : 'transhipmentQuotationadd',
		controller : 'TransQuotAddCtrl'
	});
} ]);

app.controller('TransQuotAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter) {
	$scope.transQuot = {
		currencyCode : '',
		exchangeRate : '',
		paymentMode : '',
		dataOfIssue : '',
		remarks : '',
		paymentTerms : '',
		mlo : '',
		mloCode : '',
		payerCode : '',
		transhipPort:'',
		tables : []
	}
	$scope.tables = [];
	$scope.container = [];
	$scope.surcharge = [];
	$scope.mloMaster = [];
	$scope.transQuot.currencyCode = "USD";
	$scope.transQuot.exchangeRate = "1";
	$scope.transQuot.paymentMode = "Day";
	$scope.transQuot.transhipPort = "1";
	$scope.sectorList = [];
	$scope.columnType = [];

	$scope.datepicker = function() {
		$scope.today = function() {
			$scope.transQuot.dataOfIssue = new Date();
		};
		$scope.today();

		$scope.disabled = function(date, mode) {
			return (mode === 'day' && (date.getDay() === 0 || date.getDay() === 6));
		};

		$scope.dateOptions = {
			formatYear : 'yy',
			startingDay : 1
		};

		$scope.formats = [ 'dd-MM-yyyy' ];
		$scope.format = $scope.formats[0];
	}

	$scope.datepicker();
	$scope.opentime = function($event, value) {
		$event.preventDefault();
		$event.stopPropagation();

		$scope[value] = true;

	};

	$scope.open = function($event, value) {

		$event.preventDefault();
		$event.stopPropagation();

		$scope.opened['subValidfrom0'] = true;

		// log this to check if its setting the log
		console.log($scope.opened);

	};

	$scope.doubleshowTable = function(index) {
		var n = $("#example" + index).css("display");
		if (n == 'none')
			$("#example" + index).css("display", "block");
		else if (n == 'block')
			$("#example" + index).css("display", "none");
	}

	$scope.loadTable = function() {
		var table = {};
		table.row = [ {
			select : '',
			service : '',
			pol : '',
			pot : '',
			fpod : '',
			subValidfrom : new Date(),
			subValidTo : new Date(),
			dateFrom : 'subValidfrom0',
			dateTo : 'subValidTo0',
			handson : [],
			rowheader : []
		} ];

		$scope.transQuot.tables.push(table);
		$http.get('app/TransQuot/getSurcharge').success(function(datas) {
			$scope.surcharge = datas;
			console.log($scope.surcharge);

			$http.get('app/TransQuot/getContainer').success(function(datas) {
				$scope.container = datas;
				console.log($scope.container);
				$http.get('app/TransQuot/getColumnType').success(function(datas) {
					$scope.columnType = datas;
					console.log($scope.columnType);

					$timeout(function() {
						hideActivePapers(0);
						$scope.$apply();
					}, 1000);
				}).error(function(data) {

				});

			}).error(function(data) {

			});
		}).error(function(data) {

		});

		$http.get('app/TransQuot/getMloMaster').success(function(datas) {
			$scope.mloMaster = datas;
		}).error(function(data) {

		});

		$http.get('app/commonUtility/getSector').success(function(datas) {
			$scope.sectorList = datas.commonUtilityBean;
		}).error(function(data) {

		});

	}

	$scope.loadTable();
	$scope.onSelectPart = function($item, $model, $label) {
		$scope.transQuot.payerName = $item.payername;

	};
	$scope.onSubmit = function(trandQuot) {
		console.log(trandQuot);

		angular.forEach(trandQuot.tables[0].row, function(row, index) {

			var gtdata = JSON.stringify($("#example" + index).handsontable("getData"));
			var gtJSON = JSON.parse(gtdata);

			row.handson = gtJSON;
			var rowHeaderList = $("#example" + index).handsontable("getRowHeader"); // for
																					// row
																					// headers
			var colHeaderList = $("#example" + index).handsontable("getColHeader"); // for
																					// column
																					// headers

			row.subValidTo = $filter('date')(row.subValidTo, 'dd-MM-yyyy');
			row.subValidfrom = $filter('date')(row.subValidfrom, 'dd-MM-yyyy');

			row.rowheader = colHeaderList;

		});
		trandQuot.mloCode = trandQuot.mloObj.mloCode;
		trandQuot.payerCode = trandQuot.mloObj.payerCode;
		trandQuot.dataOfIssue = $filter('date')(trandQuot.dataOfIssue, 'dd-MM-yyyy');

		console.log(trandQuot);

		if (trandQuot.paymentTerms == "") {
			alert("Please enter numbers for payment terms");
			return false;
		}
		
		  $http.post('app/TransQuot/saveQuotation',
		  trandQuot).success(function(data) {
		  
		  }).error(function(data) { logger.logError("Error Please Try Again");
		  });
		 
	}
	$scope.onChangeService = function(service, index) {
		console.log(service);
		console.log(index);
		$http.post('app/TransQuot/getServicePort', service).success(function(data) {
			console.log(data);
			$scope['polList' + index] = data;
			$scope['potList' + index] = data;
			$scope['fpodList' + index] = data;
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	}
	
	$scope.copy=function(index){
		 var value=index-1;
		 var gtdata = $("#example" + value).handsontable("getData");		
		$("#example" + index).handsontable("loadData",gtdata);		
		var test = JSON.stringify($("#example" + index).handsontable("getData"));		
	}
	function hideActivePapers(index) {

		function rgbToHex(r, g, b) {
			return '#' + ((1 << 24) + (r << 16) + (g << 8) + (b | 0)).toString(16).slice(1);
		}

		// Convert #hex to rgb value
		function hexToRgb(hex) {
			hex = hex.slice(1);
			return {
				r : parseInt(hex.substr(0, 2), 16),
				g : parseInt(hex.substr(2, 2), 16),
				b : parseInt(hex.substr(4, 2), 16)
			};
		}

		// Gey YIQ contrast for #hex color
		function getContrastYIQ(hex) {
			hex = hexToRgb(hex);
			var yiq = ((hex.r * 299) + (hex.g * 587) + (hex.b * 114)) / 1000;
			return (yiq >= 128) ? 'black' : 'white';
		}

		function hexRenderer(instance, td, row, col, prop, value, cellProperties) {
			Handsontable.TextCell.renderer.apply(this, arguments);

			var style = td.style;

			// Apply new styles
			style.background = value;
			style.color = getContrastYIQ(value);

		}

		
		var hot = $("#example" + index).handsontable({
			data : $scope.surcharge,
			fillHandle : false,
			minSpareCols : 0,
			minSpareRows : 0,
			colHeaders : $scope.container,
		  colWidths : [ 300, 70, 70, 70, 70, 70, 70, 70, 70, 70, 70, 70, 70, 70 ],
			
			columns :  $scope.columnType,
			afterChange : function(changes, source) {
				console.log(source);
				if (source === 'convert')
					return;

				var r, g, b, hex, i = 0, len, value;
				if (changes != null) {
					// for (i = 0, len = changes.length; i < len; i++) {
					// var columnHeader=hot.getColHeader(changes[i][1]);
					// firstrow = hot.getDataAtCell(rownum, 0);
					// g = hot.getDataAtCell(rownum, 1);
					// b = hot.getDataAtCell(rownum, 2);
					// var rowHeader=hot.getRowHeader(changes[i][0]);
					value = changes[i][3];
					console.log(i);
					var columnHeader = changes[i][1];

					var rownum = changes[i][0];
					var columnnum = $("#example" + index).handsontable("colToProp", changes[i][1])

					var rowHeader = $("#example" + index).handsontable("getDataAtCell", rownum, 0);

					var newval = changes[i][3];

					if (columnHeader == "M20") {
						$("#example" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
						$("#example" + index).handsontable("setDataAtCell", rownum, 3,  2 * value, 'convert');
						if (rowHeader == "1st LEG OF") {
							var col = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 1)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 1)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 1)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 1));
							$("#example" + index).handsontable("setDataAtCell", 2, 1, col, 'convert');
							var col = 2 * value + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 2)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 2));
							$("#example" + index).handsontable("setDataAtCell", 2, 2, col, 'convert');
							var col = 2 * value + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 3)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 3));
							$("#example" + index).handsontable("setDataAtCell", 2, 3, col, 'convert');
						} else if (rowHeader == "2nd LEG OF") {
							var col = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 1)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 1)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 1)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 1));
							$("#example" + index).handsontable("setDataAtCell", 2, 1, col, 'convert');
							var col = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 2)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 2)) + 2 * value;
							$("#example" + index).handsontable("setDataAtCell", 2, 2, col, 'convert');
							var col = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 3)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 3)) + 2 * value;
							$("#example" + index).handsontable("setDataAtCell", 2, 3, col, 'convert');
						}
					}

					if (columnHeader == "D20") {
						$("#example" + index).handsontable("setDataAtCell", rownum,5, 2 * value, 'convert');
						$("#example" + index).handsontable("setDataAtCell", rownum,6, 2 * value, 'convert');
						// hot.setDataAtCell(rownum,columnum+1,2*value);
						if (rowHeader == "1st LEG OF") {
							var col = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 4)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 4)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 4)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 4));
							$("#example" + index).handsontable("setDataAtCell", 2, 4, col, 'convert');
							var col = 2 * value + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 5)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 5));
							$("#example" + index).handsontable("setDataAtCell", 2, 5, col, 'convert');
							var col = 2 * value + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 6)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 6));
							$("#example" + index).handsontable("setDataAtCell", 2, 6, col, 'convert');

						} else if (rowHeader == "2nd LEG OF") {
							var col = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 4)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 4)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 4)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 4));
							$("#example" + index).handsontable("setDataAtCell", 2, 4, col, 'convert');
							var col = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 5)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 5)) + 2 * value;
							$("#example" + index).handsontable("setDataAtCell", 2, 5, col, 'convert');
							var col = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 6)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 6)) + 2 * value;
							$("#example" + index).handsontable("setDataAtCell", 2, 6, col, 'convert');

						}
					}

					if (columnHeader == "R20") {
						$("#example" + index).handsontable("setDataAtCell", rownum, 8, 2 * value, 'convert');
						if (rowHeader == "1st LEG OF") {

							var col = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 7)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 7)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 7)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 7));
							$("#example" + index).handsontable("setDataAtCell", 2, 7, col, 'convert');
							var col = 2 * value + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 8)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 8));
							$("#example" + index).handsontable("setDataAtCell", 2, 8, col, 'convert');

						} else if (rowHeader == "2nd LEG OF") {
							var col = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 7)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 7)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 7)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 7));
							$("#example" + index).handsontable("setDataAtCell", 2, 7, col, 'convert');
							var col = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 8)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 8)) + 2 * value;
							$("#example" + index).handsontable("setDataAtCell", 2, 8, col, 'convert');

						}
					}

					if (columnHeader == "OOG20") {
						$("#example" + index).handsontable("setDataAtCell", rownum, 10, 2 * value, 'convert');
						if (rowHeader == "1st LEG OF") {
							var col1 = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 9)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 9)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 9)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 9));
							$("#example" + index).handsontable("setDataAtCell", 2, 9, col1, 'convert');
							var col = 2 * value + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 10)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 10));
							$("#example" + index).handsontable("setDataAtCell", 2, 10, col, 'convert');

						} else if (rowHeader == "2nd LEG OF") {
							var col = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 9)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 9)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 9)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 9));
							$("#example" + index).handsontable("setDataAtCell", 2, 9, col, 'convert');
							var col = 2 * value + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 10)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 10));
							$("#example" + index).handsontable("setDataAtCell", 2, 10, col, 'convert');

						}
					}
					if (columnHeader == "RI20") {
						$("#example" + index).handsontable("setDataAtCell", rownum, 12, 2 * value, 'convert');

						if (rowHeader == "1st LEG OF") {
							var col1 = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 11)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 11)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 11)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 11));
							$("#example" + index).handsontable("setDataAtCell", 2, 11, col1, 'convert');
							var col = 2 * value + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 12)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 12));
							$("#example" + index).handsontable("setDataAtCell", 2, 12, col, 'convert');

						} else if (rowHeader == "2nd LEG OF") {
							var col = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 11)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 11)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 11)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 11));
							$("#example" + index).handsontable("setDataAtCell", 2, 11, col, 'convert');
							var col = 2 * value + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 12)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 12));
							$("#example" + index).handsontable("setDataAtCell", 2, 12, col, 'convert');

						}
					}

					if (columnHeader == "M40" || columnHeader == "M45" || columnHeader == "D40" || columnHeader == "D45" || columnHeader == "R40" || columnHeader == "OOG40" || columnHeader == "RI40") {

						var col2 = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 2)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 2)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 2)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 2));
						var col3 = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 3)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 3)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 3)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 3));

						var col5 = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 5)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 5)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 5)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 5));
						var col6 = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 6)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 6)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 6)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 6));

						var col8 = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 8)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 8)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 8)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 8));

						var col10 = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 10)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 10)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 10)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 10));

						var col12 = 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 0, 12)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 0, 12)) + 1 * (isNaN($("#example" + index).handsontable("getDataAtCell", 1, 12)) ? 0 : $("#example" + index).handsontable("getDataAtCell", 1, 12));

						$("#example" + index).handsontable("setDataAtCell", 2, 2, col2, 'convert');
						$("#example" + index).handsontable("setDataAtCell", 2, 3, col3, 'convert');
						$("#example" + index).handsontable("setDataAtCell", 2, 5, col5, 'convert');
						$("#example" + index).handsontable("setDataAtCell", 2, 6, col6, 'convert');
						$("#example" + index).handsontable("setDataAtCell", 2, 8, col8, 'convert');
						$("#example" + index).handsontable("setDataAtCell", 2, 10, col10, 'convert');
						$("#example" + index).handsontable("setDataAtCell", 2, 12, col12, 'convert');

					}

				}

			},
			cells : function(r, c, prop) {
				var cellProperties = {};
				if (r === 2)
					cellProperties.readOnly = true;
				return cellProperties;
			}

		});

		// var hot = $("#example"+index).handsontable('getInstance');

	}

	$scope.addRow = function(tables) {

		var len = tables.row.length;
		var table = {
			select : '',
			service : '',
			pol : '',
			pot : '',
			fpod : '',
			subValidfrom : new Date(),
			subValidTo : new Date(),
			dateFrom : 'subValidfrom' + len,
			dateTo : 'subValidTo' + len,
			handson : [],
			rowheader : []
		};
		tables.row.push(table);
		// hideActivePapers(len);
		$http.get('app/TransQuot/getSurcharge').success(function(datas) {
			$scope.surcharge = datas;
			console.log($scope.surcharge);

			$http.get('app/TransQuot/getContainer').success(function(datas) {
				$scope.container = datas;
				console.log($scope.container);
				$http.get('app/TransQuot/getColumnType').success(function(datas) {
					$scope.columnType = datas;
					console.log($scope.columnType);

					$timeout(function() {
						hideActivePapers(len);
						$scope.$apply();
					}, 1000);
				}).error(function(data) {

				});
			}).error(function(data) {

			});
		}).error(function(data) {

		});

	};

	$scope.removeRow = function(table) {
		$scope.tablerow=[];
		angular.forEach(table.row, function(row, index) {
			var check =row.select;// $('#section' + index + ':checked').val();
			console.log(index);
			if (check == undefined || check == "" ) {
				$scope.tablerow.push(row);
			}else{
				
			}
		});
		table.row=$scope.tablerow;
	};

	$scope.cancel = function() {
		$location.path("/transhQuotList/list");

	};

});

app.controller('TransQuotListCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter) {

	$scope.quotation = [];
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.mlomaster = [];
	$scope.transQuot = {
		quotationNo : '',
		mloshtname : '',
		validFrom : '',
		pod : '',
		pol : '',
		mlo : '',
		validTo : ''
	};

	$scope.getTranslationListUtil = function(limit, offset) {
		var url = 'app/TransQuot/list?limit=' + limit + '&offset=' + offset;
		$http.get(url).success(function(data) {
			if (data.success == true) {
				$scope.pushTranslationListUtil(data);
				$scope.dataLoopCount++;
			} else {
				if ($scope.dataLoopCount == 0) {
					$scope.showEmptyLabel = true;
				}
				logger.logError("Error Please Try Again");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		pushTranslationListUtil
	};

	$scope.pushTranslationListUtil = function(data) {
		if (angular.isUndefinedOrNull(data.lTransQuotBean)) {

			$scope.showEmptyLabel = true;

		} else {

			$scope.rowCollection = $scope.rowCollection.concat(data.lTransQuotBean);

		}
	};

	$scope.getDropdownvalue = function() {
		$http.get('app/TransQuot/getQuotation').success(function(datas) {
			$scope.quotation = datas;
		}).error(function(data) {

		});
		$http.get('app/commonUtility/mlomaster').success(function(datas) {
			$scope.mlomaster = datas.commonUtilityBean;
		}).error(function(data) {

		});

		$http.get('app/TransQuot/getPort').success(function(datas) {
			$scope.port = datas;
		}).error(function(data) {

		});
	}

	$scope.doMloShortName = function(mloName) {
		$scope.transQuot.mlo = mloName;
	};

	$scope.doMloName = function(mloName) {
		$scope.transQuot.mloshtname = mloName;

	};

	$scope.datepicker = function() {
		$scope.today = function() {
			$scope.dt = new Date();
		};
		$scope.today();

		$scope.disabled = function(date, mode) {
			return (mode === 'day' && (date.getDay() === 0 || date.getDay() === 6));
		};

		$scope.dateOptions = {
			formatYear : 'yy',
			startingDay : 1
		};

		$scope.formats = [ 'dd-MM-yyyy' ];
		$scope.format = $scope.formats[0];
	}

	$scope.opentime = function($event, value) {
		$event.preventDefault();
		$event.stopPropagation();

		$scope[value] = true;
	};

	$scope.search = function(transQuot) {
		console.log(transQuot);
		$scope.searchObject = {
			quotationNo : '',
			mloshtname : '',
			validFrom : '',
			pod : '',
			pol : '',
			mlo : '',
			validTo : ''
		};
		$scope.rowCollection = [];
		if (transQuot.mloshtname != '' && transQuot.mloshtname != null)
			$scope.searchObject.mloshtname = transQuot.mloshtname.mloName;

		if (transQuot.quotationNo != '' && transQuot.quotationNo != null)
			$scope.searchObject.quotationNo = transQuot.quotationNo.quotationNo;

		if (transQuot.pod != '' && transQuot.pod != null)
			$scope.searchObject.pod = transQuot.pod.portCode;

		if (transQuot.pol != '' && transQuot.pol != null)
			$scope.searchObject.pol = transQuot.pol.portCode;

		if (transQuot.validTo != '' && transQuot.validTo != null)
			$scope.searchObject.validTo = $filter('date')(transQuot.validTo, 'dd-MM-yyyy');

		if (transQuot.validFrom != '' && transQuot.validFrom != null)
			$scope.searchObject.validFrom = $filter('date')(transQuot.validFrom, 'dd-MM-yyyy');

		console.log($scope.searchObject);
		$http.post('app/TransQuot/searchTransQuot', $scope.searchObject).success(function(data) {
			if (data.success == true) {
				$scope.pushTranslationListUtil(data);
			} else {

				$scope.showEmptyLabel = true;

				logger.logError("Error Please Try Again");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	}

	$scope.getTranslationList = function() {

		$scope.showEmptyLabel = false;
		$scope.offsetCount = 0;
		$scope.limitCount = 1000;
		$scope.rowCollection = [];
		var url = 'app/TransQuot/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.get(url).success(function(data) {
			if (data.success == true) {
				$scope.pushTranslationListUtil(data);
			} else {

				$scope.showEmptyLabel = true;

				logger.logError("Error Please Try Again");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

		console.log($scope.quotation);
	};

	$scope.getTranslationList();
	$scope.getDropdownvalue();
	$scope.datepicker();

	/** ********Add,Edit and Delete******** */

	$scope.deleteRow = function(standardCodeId, codeStandardId, $index) {

		var modalInstance = $modal.open({
			templateUrl : 'views/layout/deleteModel',
			controller : ModalInstanceCtrl
		});

		modalInstance.result.then(function() {
			$http({
				method : "post",
				url : 'app/codestandard/delete/' + codeStandardId
			}).then(function(result) {
				if (result.data.success == true) {
					$scope.rowCollection = $scope.rowCollection.filter(function(obj) {
						return obj.standardCodeId !== standardCodeId;
					});
				}
				logger.logGeneric(result.data.message, result.data.type);
			}, function(result) {
				logger.logError("Some error occured");
			});
		}, function() {
			$log.info('Modal dismissed at: ' + new Date());
		});
	};

	$scope.items = [ 'item1', 'item2', 'item3' ];

	var ModalInstanceCtrl = function($scope, $modalInstance) {

		$scope.ok = function() {
			$modalInstance.close();
		};

		$scope.cancel = function() {
			$modalInstance.dismiss('cancel');
		};
	};

	$scope.addMode = false;
	$scope.addData = function() {
		$location.path("/transhQuotList/add");
	};

	$scope.editRowData = {
		codeStandardId : 0,
		codeName : '',
		description : ''
	};

	$scope.editOrder = function editOrder(row) {
		console.log(row);
		$scope.editRowData = row.entity;
	};

	$scope.submitForm = function(editRowData) {
		if ($scope.editMode) {
			$scope.update(editRowData);
		} else {
			$scope.add(editRowData);
		}
	};

	$scope.addMode = false;

	$scope.addScreen = function() {
		$scope.addMode = true;
	};

	$scope.add = function(editRowData) {
		$http.post('app/codestandard/add', editRowData).success(function(result) {
			if (result.returnval > 0) {
				logger.logError("Code standard already exists");
			} else {
				logger.logSuccess("Code standard added successfully");
			}
		}).error(function(data) {
			console.log(data);
		});
	};

	$scope.update = function(editRowData) {
		$http.post('app/codestandard/update', editRowData).success(function(result) {
			if (result.returnval > 0) {
				logger.logError("Code standard already exists");
			} else {
				logger.logSuccess("Code standard added successfully");
			}
		}).error(function(data) {
			console.log(data);
		});
	};

	$scope.open = function(size) {

		var modalInstance = $modal.open({
			templateUrl : 'transhipment.html',
			controller : 'ModalInstanceCtrl',
			size : size,
			resolve : {
				items : function() {
					return $scope.rowCollection;
				}
			}
		});
		modalInstance.result.then(function(selectedItem) {
			$scope.selected = selectedItem;
		}, function() {
			$log.info('Modal dismissed at: ' + new Date());
		});
	};
	
	$scope.quotationSummary = function(quotationNo) {
		$http.post('app/TransQuot/getQuotationDetails', quotationNo).success(function(result) {
			console.log(result);
			
		}).error(function(data) {
			console.log(data);
		});
	}
	
});

app.controller('ModalInstanceCtrl', function($scope, $modalInstance, items) {

	$scope.items = items;
	$scope.selected = {
		item : $scope.items[0]
	};

	$scope.ok = function() {
		$modalInstance.close($scope.selected.item);
	};

	$scope.cancel = function() {
		$modalInstance.dismiss('cancel');
	};
});
