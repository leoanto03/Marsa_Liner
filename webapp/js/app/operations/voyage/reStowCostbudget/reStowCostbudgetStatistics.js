app.controller('reStowCostbudgetStatisticsCtrl', function($scope, $rootScope, $http, $location, logger,
	$log, ngDialog, $modal, utilsService, $filter, $window, $stateParams,
	$state, sharedProperties, toaster, validationService, $controller, $timeout) {

	$scope.sectorList = [];
	$scope.portList = [];
	const now = new Date();
	const currentYear = now.getFullYear();

	$scope.reStowstats = {

		opencnt: 0,
		aprcnt: 0,
		rejcnt: 0,
		pendcnt: 0,
		poacnt: 0,
		oarcnt: 0,
		splAvgTAT: '',
		tot: 0,
		folupcnt: 0,
		autocloseCnt: 0,
		avgMailperMonth: 0,
		mailpertkt: 0,
		month: '',
		year: "ALL",
		monthobj: [],
		sectorCode: '',
		portCode: '',
		openamt: 0,
		apramt: 0,
		rejamt: 0,
		tolamt: 0,
		cmOptolamt: 0,
		sttolamt: 0,
		planOttolamt: 0,
	}

	$scope.cleardata = function(id) {
		$timeout(function() {
			$("#" + id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}

	$scope.yearList = [

		{ id: '2023', text: '2023' },
		{ id: '2024', text: '2024' },
		{ id: '2025', text: '2025' },
		{ id: '2026', text: '2026' },
		{ id: '2027', text: '2027' },
		{ id: '2028', text: '2028' },
		{ id: '2029', text: '2029' },
		{ id: '2030', text: '2030' },
		{ id: 'ALL', text: 'ALL' }
	]


	$scope.oldmonthobj = [];

	$scope.monthList = [];

	var month = {};
	month.id = '01';
	month.text = 'JAN';
	$scope.monthList.push(month);
	month = {};
	month.id = '02';
	month.text = 'FEB';
	$scope.monthList.push(month);
	month = {};
	month.id = '03';
	month.text = 'MAR';
	$scope.monthList.push(month);
	month = {};
	month.id = '04';
	month.text = 'APR';
	$scope.monthList.push(month);
	month = {};
	month.id = '05';
	month.text = 'MAY';
	$scope.monthList.push(month);
	month = {};
	month.id = '06';
	month.text = 'JUN';
	$scope.monthList.push(month);
	month = {};
	month.id = '07';
	month.text = 'JUL';
	$scope.monthList.push(month);
	month = {};
	month.id = '08';
	month.text = 'AUG';
	$scope.monthList.push(month);
	month = {};
	month.id = '09';
	month.text = 'SEP';
	$scope.monthList.push(month);
	month = {};
	month.id = '10';
	month.text = 'OCT';
	$scope.monthList.push(month);
	month = {};
	month.id = '11';
	month.text = 'NOV';
	$scope.monthList.push(month);
	month = {};
	month.id = '12';
	month.text = 'DEC';
	$scope.monthList.push(month);//{


	$http.get('app/commonUtility/getSector').success(function(datas) {
		$scope.sectorList = datas.commonUtilityBean;
	}).error(function(datas) {
	});

	$scope.getDropdownvalueport = function() {
		$http.get("app/commonUtility/getPort").success(function(data) {
			$scope.cleardata('portListDropdown');
			$scope.portList = data.commonUtilityBean;
			generateSelectivity('portListDropdown');
		}).error(function(err) {
			console.log("Error while getting port list");
		});
	}
	$scope.getDropdownvalueport();

	function generateSelectivity(id) {

		$timeout(function() {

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

			$("#" + id).multiselect('refresh');
			$("#" + id).parent().find('.btn-group button').addClass('width_100 input-sm line-height-5');

		}, 0);
	};

	$timeout(function() {

		$("#txtmonth").multiselect({
			maxHeight: 400,
			includeSelectAllOption: true,
			selectAllText: 'Select All',
			enableFiltering: true,
			enableCaseInsensitiveFiltering: true,
			filterPlaceholder: 'Search',
			onChange: function(element, checked) {
				debugger;
				var groupCodes = "";
				var month = "";
				$scope.oldmonthobj = $scope.reStowstats.monthobj;
				if ($scope.reStowstats.monthobj.length > 0) {
					angular.forEach($scope.reStowstats.monthobj, function(item, key) {
						debugger;
						if ($scope.reStowstats.monthobj.length > 0) {
							debugger;
							if ($scope.reStowstats.monthobj[key] != undefined) {

								var companyCode = item;

								if (groupCodes == "") {
									groupCodes = item;
								} else {
									groupCodes += "," + item;
								}
								$scope.reStowstats.month = groupCodes;
							}
						}
					});
				} else {
					$scope.reStowstats.month = '';
				}
				console.log($scope.reStowstats.month);
			}
		});
		$("#txtmonth").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');

	}, 2, false);

	$scope.avgtat = 0;
	$scope.noofexceed24 = 0;
	$scope.apr_reject_data = [];
	$scope.avgtatperUsr = [];
	$scope.showavg = false;

	$scope.search = function() {

		$scope.allcounts();

		$scope.reStowstats.userName = "";

		/*if ($scope.reStowstats.portCode != '') {
			var portCode = $scope.reStowstats.portCode.join(",");
			$scope.reStowstats.portCode = portCode;
		}*/

		$http.post('app/reStowCostbudgetApprove/getreStowforAprRejStats', $scope.reStowstats).success(function(data) {
			console.log(data);
			//$scope.showavg = true;
			$scope.apr_reject_data1 = data.apr_reject_list;
			$scope.objrestow_port_performance = data.objrestowportperformance;

			// Extract opencnt values into an array
			$scope.objnotaprrejcnt = data.objnotaprrejcnt.map(item => item.opencnt);
			$scope.objaprcnt = data.objaprcnt.map(item => item.aprcnt);
			$scope.objrejcnt = data.objrejcnt.map(item => item.rejcnt);
			$scope.objrestowaprmonthyearcost = data.objrestowaprmonthyearcost;

			$scope.apr_rejectChart1();
			$scope.TotalCountChart();
			$scope.getworstPerformersPortWiseChart();
			$scope.get_restow_apr_month_year_cost();
		})


	}


	if ($scope.reStowstats.month == null || $scope.reStowstats.month == undefined) {

		$scope.reStowstats.month = "";
	}

	if ($scope.reStowstats.year == null || $scope.reStowstats.year == undefined) {

		$scope.reStowstats.year = "";
	}


	$http.post('app/reStowCostbudgetApprove/getreStowforAprRejStats', $scope.reStowstats).success(function(data) {
		console.log(data);
		//$scope.showavg = true;
		$scope.apr_reject_data1 = data.apr_reject_list;
		$scope.objrestow_port_performance = data.objrestowportperformance;

		// Extract opencnt values into an array
		$scope.objnotaprrejcnt = data.objnotaprrejcnt.map(item => item.opencnt);
		$scope.objaprcnt = data.objaprcnt.map(item => item.aprcnt);
		$scope.objrejcnt = data.objrejcnt.map(item => item.rejcnt);
		$scope.objrestowaprmonthyearcost = data.objrestowaprmonthyearcost;

		$scope.apr_rejectChart1();
		$scope.TotalCountChart();
		$scope.getworstPerformersPortWiseChart();
		$scope.get_restow_apr_month_year_cost();
	});


	$scope.allcounts = function() {

		/*$http.post('app/dangerousGoods/dgOnloadstatscnt', $scope.reStowstats).success(function(data) {
			$scope.reStowstats = data;
			$scope.TotaticketChart();
		})*/
		if ($scope.reStowstats.portCode != '' && $scope.reStowstats.portCode != null && $scope.reStowstats.portCode != undefined) {
			var portCode = $scope.reStowstats.portCode.join(",");
			$scope.reStowstats.portCode = portCode;
		}
		else {
			$scope.reStowstats.portCode = "";
		}

		$http.post('app/reStowCostbudgetApprove/reStowStatscnt', $scope.reStowstats).success(function(data) {
			$scope.reStowstats = data;
			$scope.TotaticketChart();
		})

	}
	$scope.allcounts();

	$scope.TotaticketChart = function() {


		Highcharts.setOptions({
			colors: ['#0ca918', '#ff0abf', '#ff1515']

		});

		// Build the chart
		Highcharts.chart('container', {
			chart: {
				plotBackgroundColor: null,
				plotBorderWidth: null,
				plotShadow: false,
				type: 'pie',
				height: (10 / 13 * 100) + '%'
			},
			credits: {
				enabled: false
			},
			title: {
				text: ''
			},
			tooltip: {
				shared: true,
			},
			accessibility: {
				point: {
					valueSuffix: ''
				}
			},
			plotOptions: {
				pie: {
					allowPointSelect: false,
					cursor: 'pointer',
					size: '125%',
					dataLabels: {
						enabled: false
					}
				},
				series: {
					states: {
						inactive: {
							opacity: 1,
						},
					},
				}
			},
			series: [{
				name: 'Count',
				data: [
					{ name: 'Not Yet Approved / Rejected', y: $scope.reStowstats.opencnt },
					{ name: 'HOD Approved', y: $scope.reStowstats.aprcnt },
					{ name: 'HOD Rejected', y: $scope.reStowstats.pendcnt },
					{ name: 'Total Not Yet Approved / Rejected Amount(USD)', y: $scope.reStowstats.openamt },
					{ name: 'HOD Total Approved Amount(USD)', y: $scope.reStowstats.apramt },
					{ name: 'HOD Total Rejected Amount(USD)', y: $scope.reStowstats.rejamt },
					{ name: 'Total Amount (USD)', y: $scope.reStowstats.tolamt },
					{ name: 'Commercial Optimization Total Amount (USD)', y: $scope.reStowstats.cmOptolamt },
					{ name: 'Stability requirement Total Amount (USD)', y: $scope.reStowstats.sttolamt },
					{ name: 'Planner mistake / Others Total Amount (USD)', y: $scope.reStowstats.planOttolamt },
				]
			}],
			navigation: {
				buttonOptions: {
					enabled: false
				}
			}
		});


	}

	$scope.resetButton = function() {
		$scope.cleardata('txtmonth');
		$scope.reStowstats.year = "ALL";
		$scope.reStowstats.sectorCode = '';
		$scope.reStowstats.portCode = '';
		$scope.allcounts();
		//$scope.showavg = false;
		$scope.search();
		$scope.getDropdownvalueport();
	}

	$scope.TotalCountChart = function() {
		Highcharts.chart('barchartcontainer', {
			chart: {
				type: 'bar'
			},
			title: {
				text: '<b>Statistics</b>',
				align: 'center'
			},
			xAxis: {
				categories: ['Commercial Optimization', 'Stability Requirement', 'Planner Mistake / Others'],
				title: {
					text: null
				},
				gridLineWidth: 1,
				lineWidth: 0,
				labels: {
					style: {
						fontWeight: 'bold',
						fontSize: '12px'
					}
				}
			},
			yAxis: {
				min: 0,
				labels: {
					overflow: 'justify'
				},
				gridLineWidth: 0
			},
			plotOptions: {
				bar: {
					borderRadius: 10,
					dataLabels: {
						enabled: true
					},
					groupPadding: 0.1,
				}
			},
			legend: {
				layout: 'horizontal',   // Make it inline
				align: 'right',         // Align to the right
				verticalAlign: 'top',   // Position at the top
				x: -20,                 // Adjust to move it closer to title
				y: 10,                  // Slightly below the title
				floating: false,        // Ensure it stays in position
				borderWidth: 0,         // Remove border
				backgroundColor: 'transparent', // Transparent background
				symbolPadding: 5,        // Space between legend symbols
				itemStyle: {
					fontWeight: 'bold',
					fontSize: '12px'
				}
			},
			credits: {
				enabled: false
			},
			series: [{
				name: 'Not Yet Approved/Rejected',
				color: '#000000',
				data: $scope.objnotaprrejcnt
			}, {
				name: 'Approved',
				color: '#008000',
				data: $scope.objaprcnt
			}
				/*, {
					name: 'Rejected',
					color: '#FF0000',
					data: $scope.objrejcnt
				}*/
			]
		});

	}

	$scope.apr_rejectChart1 = function() {

		(function(H) {
			H.seriesTypes.pie.prototype.animate = function(init) {
				const series = this,
					chart = series.chart,
					points = series.points,
					{
						animation
					} = series.options,
					{
						startAngleRad
					} = series;

				function fanAnimate(point, startAngleRad) {
					const graphic = point.graphic,
						args = point.shapeArgs;

					if (graphic && args) {

						graphic
							// Set inital animation values
							.attr({
								start: startAngleRad,
								end: startAngleRad,
								opacity: 1
							})
							// Animate to the final position
							.animate({
								start: args.start,
								end: args.end
							}, {
								duration: animation.duration / points.length
							}, function() {
								// On complete, start animating the next point
								if (points[point.index + 1]) {
									fanAnimate(points[point.index + 1], args.end);
								}
								// On the last point, fade in the data labels, then
								// apply the inner size
								if (point.index === series.points.length - 1) {
									series.dataLabelsGroup.animate({
										opacity: 1
									},
										void 0,
										function() {
											points.forEach(point => {
												point.opacity = 1;
											});
											series.update({
												enableMouseTracking: true
											}, false);
											chart.update({
												plotOptions: {
													pie: {
														innerSize: '40%',
														borderRadius: 10
													}
												}
											});
										});
								}
							});
					}
				}

				if (init) {
					// Hide points on init
					points.forEach(point => {
						point.opacity = 0;
					});
				} else {
					fanAnimate(points[0], startAngleRad);
				}
			};
		}(Highcharts));



		Highcharts.chart('container_pie', {
			chart: {
				type: 'pie'
			},
			title: {
				text: '<b>Number of requests handled per user (Approved and Not Yet Approved/Rejected)</b>', //Number of requests handled per user (Approved, Rejected and Not Yet Approved/Rejected)
				align: 'center'
			},
			tooltip: {
				headerFormat: '',
				pointFormat:
					'<span style="color:{point.color}">\u25cf</span> ' +
					'{point.name}: <br><b>{point.typec}</b>'
			},
			plotOptions: {
				pie: {
					allowPointSelect: true,
					borderWidth: 2,
					cursor: 'pointer',
					dataLabels: {
						enabled: true,
						format: '<b>{point.name}</b><br>{point.typec}',
						distance: 20
					},
					point: {
						events: {
							click: function() {
								let selectedUser = this.name;
								/*$scope.$apply(function() {
									updateBarChart(selectedUser);
								});*/

								if (this.selected) {
									// If already selected, unselect and reset userName
									selectedUser = "";
									$scope.$apply(function() {
										updateBarChart(selectedUser);// Function to get all details again
									});
								} else {
									// If not selected, update with selected user
									selectedUser = this.name;
									$scope.$apply(function() {
										updateBarChart(selectedUser);
									});
								}
							}
						}
					}
				}
			},
			series: [{
				enableMouseTracking: false,
				animation: {
					duration: 2000
				},
				colorByPoint: false, // Prevent default Highcharts colors
				data: $scope.apr_reject_data1.map(function(item, index) {
					return {
						name: item.name,
						y: item.y,
						typec: item.typec,
						color: generateUniqueColors($scope.apr_reject_data1.length)[index]
					};
				})
			}]
		});
	}

	function generateUniqueColors(count) {
		let colors = [];
		for (let i = 0; i < count; i++) {
			let hue = (i * 360 / count) % 360; // Ensures unique colors
			colors.push(`hsl(${hue}, 70%, 50%)`); // Creates different shades
		}
		return colors;
	}

	// Function to update bar chart dynamically
	function updateBarChart(user) {

		$scope.reStowstats.userName = user;

		$http.post('app/reStowCostbudgetApprove/getreStowforAprRejStats', $scope.reStowstats).success(function(data) {
			console.log(data);
			//$scope.showavg = true;

			$scope.objrestow_port_performance = data.objrestowportperformance;

			// Extract opencnt values into an array
			$scope.objnotaprrejcnt = data.objnotaprrejcnt.map(item => item.opencnt);
			$scope.objaprcnt = data.objaprcnt.map(item => item.aprcnt);
			$scope.objrejcnt = data.objrejcnt.map(item => item.rejcnt);
			$scope.objrestowaprmonthyearcost = data.objrestowaprmonthyearcost;

			$scope.TotalCountChart();
			$scope.getworstPerformersPortWiseChart();
			$scope.get_restow_apr_month_year_cost();
		})

	}

	// worst performers User wise
	$scope.getworstPerformersPortWiseChart = function() {
		/*var Data = [];
		for (var i = 0; i < $scope.worstPerfomersUserWise.length; i++) {
			// Data.push([$scope.worstPerfomersUserWise[i].voyage, parseFloat($scope.worstPerfomersUserWise[i].days)]);
			Data.push([$scope.worstPerfomersUserWise[i].person, parseFloat($scope.worstPerfomersUserWise[i].percentage)]);
		}*/
		Highcharts.chart('worstPerformersPortWise', {
			chart: {
				type: 'column'
			},
			title: {
				text: '<b>Restows from high to low on terminal level</b>',
				align: 'center'
			},
			/*subtitle: {
				text: $scope.title,
				align: 'center'
			}, */
			xAxis: {
				type: 'category',
				title: {
					text: 'Ports',
				},
				labels: {
					autoRotation: [-45, -90],
					style: {
						fontSize: '13px',
						fontFamily: 'Verdana, sans-serif'
					}
				}
			},
			yAxis: {
				min: 0,
				title: {
					text: 'high to low'
				}
			},
			legend: {
				enabled: false
			},
			tooltip: {
				pointFormat: '<b>{point.y:.1f}</b>'
			},
			series: [{
				colorByPoint: false,
				groupPadding: 0,
				data: $scope.objrestow_port_performance.map(function(item, index) {
					return {
						name: item.name,
						y: item.y,
						color: generateUniqueColors($scope.objrestow_port_performance.length)[index]
					};
				}),
				dataLabels: {
					enabled: true,
					style: {
						fontSize: '10px'
					}
				},
				enableMouseTracking: true
			}]
		});
	}

	/*$scope.formatINR = function(value) {
		if (value == null) return '$0.00';
		var amount = typeof value === 'number' ? value : parseFloat(value);
		return '$' + amount.toLocaleString('en-IN', {
			minimumFractionDigits: 2,
			maximumFractionDigits: 2
		});
	};*/


	$scope.formatUSD = function(value) {
		if (value == null || isNaN(value)) return '$0';
		var amount = typeof value === 'number' ? value : parseFloat(value);
		return '$' + Math.round(amount).toLocaleString('en-US');
	};

	/*$scope.get_restow_apr_month_year_cost = function() {
		Highcharts.chart('containerGraph', {

			title: {
				text: '<b>Graph Based on Approved Amounts</b>',
				align: 'center'
			},

			yAxis: {
				title: {
					text: 'Approved Amounts by Month and Year'
				}
			},

			xAxis: {
				categories: [
					'Jan 2024', 'Feb 2024', 'Mar 2024', 'Apr 2024', 'May 2024', 'Jun 2024',
					'Jul 2024', 'Aug 2024', 'Sep 2024', 'Oct 2024', 'Nov 2024', 'Dec 2024'
				],
				title: {
					text: 'Month-Year'
				}
			},

			legend: {
				layout: 'vertical',
				align: 'right',
				verticalAlign: 'middle'
			},

			plotOptions: {
				series: {
					label: {
						connectorAllowed: false
					}
				}
			},

			series: [{
				name: 'HOD total approved amount',
				data: [43934, 48656, 65165, 81827, 112143, 142383, 171533, 165174, 155157, 161454, 154610, 168960]
			}, {
				name: 'Commercial Optimization amount',
				data: [24916, 37941, 29742, 29851, 32490, 30282, 38121, 36885, 33726, 34243, 31050, 33099]
			}, {
				name: 'Stability requirement total',
				data: [11744, 30000, 16005, 19771, 20185, 24377, 32147, 30912, 29243, 29213, 25663, 28978]
			}, {
				name: 'Planner mistake',
				data: [null, null, null, null, null, null, null, null, 11164, 11218, 10077, 12530]
			}],

			responsive: {
				rules: [{
					condition: {
						maxWidth: 1000
					},
					chartOptions: {
						legend: {
							layout: 'horizontal',
							align: 'center',
							verticalAlign: 'bottom'
						}
					}
				}]
			}

		});

	}*/

	$scope.get_restow_apr_month_year_cost = function() {
		const dataList = $scope.objrestowaprmonthyearcost;

		// Step 1: Get unique sorted months
		const allMonths = Array.from(new Set(dataList.map(item => item.monthYear)))
			.sort((a, b) => new Date('1 ' + a) - new Date('1 ' + b));

		// Step 2: Initialize data arrays with raw numbers
		let hodApproved = [], commercialOpt = [], stabilityReq = [], plannerMistake = [];

		allMonths.forEach(month => {
			let a = dataList.find(item => item.monthYear === month && item.status === 'A');
			let c = dataList.find(item => item.monthYear === month && item.status === 'C');
			let s = dataList.find(item => item.monthYear === month && item.status === 'S');
			let p = dataList.find(item => item.monthYear === month && item.status === 'P');

			hodApproved.push(a ? a.totalAmt : 0);
			commercialOpt.push(c ? c.totalAmt : 0);
			stabilityReq.push(s ? s.totalAmt : 0);
			plannerMistake.push(p ? p.totalAmt : 0);
		});

		// Step 3: Render Highcharts
		Highcharts.chart('containerGraph', {
			title: {
				text: '<b>Monthly wise Approved Amounts</b>',
				align: 'center'
			},
			yAxis: {
				title: { text: '' },
				labels: {
					formatter: function() {
						return '$' + Highcharts.numberFormat(this.value, 0);
					}
				}
			},
			xAxis: {
				categories: allMonths,
				title: { text: 'Month-Year' }
			},
			legend: {
				layout: 'vertical',
				align: 'right',
				verticalAlign: 'middle'
			},
			plotOptions: {
				series: {
					label: { connectorAllowed: false }
				}
			},
			tooltip: {
				pointFormatter: function() {
					return '<span style="color:' + this.color + '">\u25CF</span> ' +
						this.series.name + ': <b>$' + Highcharts.numberFormat(this.y, 0) + '</b><br/>';
				}
			},
			series: [{
				name: 'HOD total approved amount',
				data: hodApproved
			}, {
				name: 'Commercial Optimization amount',
				data: commercialOpt
			}, {
				name: 'Stability requirement amount',
				data: stabilityReq
			}, {
				name: 'Planner mistake / Others amount',
				data: plannerMistake
			}],
			responsive: {
				rules: [{
					condition: { maxWidth: 1500 },
					chartOptions: {
						legend: {
							layout: 'horizontal',
							align: 'center',
							verticalAlign: 'bottom'
						}
					}
				}]
			}
		});
	};



});

