'use strict';
app.controller('rvcSpeedometerCtrl', function($scope, toaster, $rootScope, $http, $location, logger, utilsService, $state,
	sharedProperties, $window, validationService) {



	$scope.portISOflag = false;
	$scope.portflag = true
	$scope.worstPerfomers = [];
	$scope.weekList = [{
		id: '01',
		text: '01'
	}, {
		id: '02',
		text: '02'
	}, {
		id: '03',
		text: '03'
	}];

	$scope.optionList = [{
		id: 'Port',
		text: 'Port'
	}, {
		id: 'Sector',
		text: 'Sector'
	}, {
		id: 'Time Frame',
		text: 'Time Frame'
	}];

	$scope.typeList = [{
		id: 'A',
		text: 'All'
	}, {
		id: 'S',
		text: 'Own Vessel'
	}, {
		id: 'T',
		text: 'Third Party'
	}];
	$scope.speed = 0;
	$scope.weeklybill = {
		fromDate: '',
		toDate: '',
		sector: '',
		range: '1',
		vesselType: 'A'
	};


	$scope.polList = [];

	$scope.sector = function() {
		$http.get('app/commonUtility/getSector').success(function(datas) {
			$scope.serviceList = [];
			$scope.serviceList = datas.commonUtilityBean;

		});
	}
	$scope.sector();

	/* $scope.$watch('weeklybill.sector', function(newValue, oldValue) {
		 if(newValue != undefined && newValue != ''){
			 $scope.weeklybill.port = '';
		 $http.get('app/dashboard/getPortbySector?sector='+newValue).success(function(datas) {
			 $scope.portList = datas;
		 });
		 }
		else{
			 $scope.weeklybill.port = '';
			  
		 }
	 });*/

	$scope.portISOList = [];
	$http.get('app/commonUtility/getPortISO_portList').success(function(datas) {
		$scope.portISOList = datas;
	}).error(function(datas) {
	});

	$scope.formreset = function() {
		$scope.weeklybill = {
			fromDate: '',
			toDate: '',
			sector: '',
			range: '1'
		};
		$scope.speed = 0;
		$scope.speedometer();
		$scope.apr_reject_data = [];
		
		Highcharts.chart('dgAprRejstat', {
			series: [{
				data: $scope.apr_reject_data,
			}]
		});

	}

	$scope.rvcWorstPerformer = function(weeklybill) {
		var sector = $scope.weeklybill.sector;
		var fromDate = $scope.weeklybill.fromDate;
		var toDate = $scope.weeklybill.toDate;
		var range = $scope.weeklybill.range;
		$scope.worstPerfomers = [];
		if (fromDate != '' && fromDate != null && fromDate != undefined && toDate != '' && toDate != null && toDate != undefined) {
			var url = 'app/dashboard/getRVCWorstPerformers?sector=' + sector + '&fromDate=' + fromDate + '&toDate=' + toDate + '&range=' + range + '&vslType=' + $scope.weeklybill.vesselType;

			$http.post(url).success(function(response) {
				$scope.worstPerfomers = response;
				$("#speedometer").hide();
				$('#dgAprRejstat').hide();
				$('#rvcWorstPerformersUserWise').hide();
				$('#rvcMonthWiseChart').hide();
				$("#container").show();
				$scope.worstPerformersChart();
			}).error(function(result) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please select the date filters");
		}

	}
	
	// worst performers user wise
	$scope.rvcWorstPerformerUserWise = function(weeklybill) {
		var sector = $scope.weeklybill.sector;
		var fromDate = $scope.weeklybill.fromDate;
		var toDate = $scope.weeklybill.toDate;
		var range = $scope.weeklybill.range;
		$scope.worstPerfomers = [];
		
		if (fromDate != '' && fromDate != null && fromDate != undefined && toDate != '' && toDate != null && toDate != undefined) {
			var url = 'app/dashboard/getRVCWorstPerformersUserWise?sector=' + sector + '&fromDate=' + fromDate + '&toDate=' + toDate + '&range=' + range + '&vslType=' + $scope.weeklybill.vesselType;
			// var url = 'app/dashboard/getRVCWorstPerformersUserWise?sector=' + sector + '&fromDate=' + fromDate + '&toDate=' + toDate + '&range=' + range + '&vslType=' + $scope.weeklybill.vesselType;

			$http.post(url).success(function(response) {
				$scope.worstPerfomersUserWise = response;
				$("#speedometer").hide();
				$('#dgAprRejstat').hide();
				$("#container").hide();
				$('#rvcMonthWiseChart').hide();
				$('#rvcWorstPerformersUserWise').show();
				$scope.worstPerformersUserWiseChart();
			}).error(function(result) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please select the date filters");
		}
	}


	// -- ADDED --  worst performers month wise
	$scope.rvcMonthWise = function(weeklybill) {
		var sector = $scope.weeklybill.sector;
		var fromDate = $scope.weeklybill.fromDate;
		var toDate = $scope.weeklybill.toDate;
		var range = $scope.weeklybill.range;
		$scope.worstPerfomers = [];
		
		if (fromDate != '' && fromDate != null && fromDate != undefined && toDate != '' && toDate != null && toDate != undefined) {
			var url = 'app/dashboard/getRVCMonthWiseStat?sector=' + sector + '&fromDate=' + fromDate + '&toDate=' + toDate + '&range=' + range + '&vslType=' + $scope.weeklybill.vesselType;
			// var url = 'app/dashboard/getRVCWorstPerformersUserWise?sector=' + sector + '&fromDate=' + fromDate + '&toDate=' + toDate + '&range=' + range + '&vslType=' + $scope.weeklybill.vesselType;

			$http.post(url).success(function(response) {
				$scope.worstPerfomersMonthWise = response;
				$("#speedometer").hide();
				$('#dgAprRejstat').hide();
				$("#container").hide();
				$('#rvcWorstPerformersUserWise').hide();
				$('#rvcMonthWiseChart').show();
				$scope.rvcMonthWiseChart();
			}).error(function(result) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please select the date filters");
		}
	}

	$scope.exportfile = function(weeklybill) {
		var sector = $scope.weeklybill.sector;
		var fromDate = $scope.weeklybill.fromDate;
		var toDate = $scope.weeklybill.toDate;
		var range = $scope.weeklybill.range;
		console.log(weeklybill);
		if (fromDate != '' && fromDate != null && fromDate != undefined && toDate != '' && toDate != null && toDate != undefined) {
			var url = 'app/dashboard/generateRVCSpeedoExcel?sector=' + sector + '&fromDate=' + fromDate + '&toDate=' + toDate + '&range=' + range + '&vslType=' + $scope.weeklybill.vesselType;

			$http.post(url).success(function(response) {

				if (response) {
					;
					$("#ExportRVC").bind('click', function() {
					});
					$('#ExportRVC').simulateClick('click');
					logger.logSuccess("Exported successfully!");
				} else {
					logger.logError("Failed to export");
				}

			}).error(function(result) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please select the date filters");
		}

		$.fn.simulateClick = function() {
			return this.each(function() {
				if ('createEvent' in document) {
					var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
					evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
					this.dispatchEvent(evt);
				} else {
					this.click();
				}
			});
		}
	}

	$scope.onFilter = function(weeklybill) {
		var range = $scope.weeklybill.range;
		var sector = $scope.weeklybill.sector;
		var fromDate = $scope.weeklybill.fromDate;
		var toDate = $scope.weeklybill.toDate;
		$scope.title = "RVC On Time Completion";
		if (fromDate != "" && toDate != "") {
			if (range != null && range != '') {


				// Getting speedometer data
				var url = 'app/dashboard/getRVCSpeedoData?range=' + range + '&sector=' + sector + '&fromDate=' + fromDate + '&toDate=' + toDate + '&vslType=' + $scope.weeklybill.vesselType;
				$http.get(url).success(function(datas) {
					console.log(datas);
					if ($scope.weeklybill.range == "1") {
						$scope.title = $scope.title + "(" + "<b>24 Hrs</b>" + ")";
					}
					if ($scope.weeklybill.range == "2") {
						$scope.title = $scope.title + "(" + "<b>48 Hrs</b>" + ")";
					}
					if ($scope.weeklybill.range == "3") {
						$scope.title = $scope.title + "(" + "<b>72 Hrs</b>" + ")";
					}
					if (datas.speed === null || datas.speed === undefined || datas.speed === '') {
						$scope.speed = 0;
						$scope.speedometer();
					} else {
						$scope.speed = datas.speed;
						$("#speedometer").show();
						$("#dgAprRejstat").show();
						$("#container").hide();
						$('#rvcWorstPerformersUserWise').hide();
						$('#rvcMonthWiseChart').hide();
						$scope.speedometer();
					}

				}).error(function(datas) {
					logger.logError("Error");
				});


				// Getting Piechart data
				// 4.
				var pieChartUrl = 'app/RVCdailyReport/getDgPieforAprRejStats?range=' + range + '&sector=' + sector + '&fromDate=' + fromDate + '&toDate=' + toDate + '&vslType=' + $scope.weeklybill.vesselType;
				$http.post(pieChartUrl, $scope.dgstats).success(function(data) {

					$scope.apr_reject_data = data.apr_reject_list;
					console.log("RETURNED DATA IS : ", $scope.apr_reject_data);
					console.log("DATA TYPE IS : ", typeof $scope.apr_reject_data);


					// Show chart on this method executed
					$scope.apr_rejectChart();


				})



			} else {
				logger.logError("Please choose the Range option");
			}
		} else {
			logger.logError("Please select the date filters");
		}

	};


	$scope.speedometer = function() {
		Highcharts.chart('speedometer', {

			chart: {
				type: 'gauge',
				plotBackgroundColor: null,
				plotBackgroundImage: null,
				plotBorderWidth: 0,
				plotShadow: false,
				height: '80%'
			},

			title: {
				text: $scope.title
			},

			pane: {
				startAngle: -90,
				endAngle: 89.9,
				background: null,
				center: ['50%', '75%'],
				size: '100%'
			},

			// the value axis
			yAxis: {
				min: 0,
				max: 100,
				tickPixelInterval: 72,
				tickPosition: 'inside',
				tickColor: Highcharts.defaultOptions.chart.backgroundColor || '#FFFFFF',
				tickLength: 20,
				tickWidth: 2,
				minorTickInterval: null,
				labels: {
					distance: 20,
					style: {
						fontSize: '14px'
					}
				},
				lineWidth: 0,
				plotBands: [{
					from: 0,
					to: 40,
					color: '#DF5353', // green
					thickness: 20
				}, {
					from: 40,
					to: 70,
					color: '#DDDF0D', // yellow
					thickness: 20
				}, {
					from: 70,
					to: 100,
					color: '#55BF3B', // red
					thickness: 20
				}]
			},

			series: [{
				name: '',
				data: [$scope.speed],
				tooltip: {
					valueSuffix: ' %'
				},
				dataLabels: {
					format: '{y}% RVC Completed On Time',
					borderWidth: 0,
					color: (
						Highcharts.defaultOptions.title &&
						Highcharts.defaultOptions.title.style &&
						Highcharts.defaultOptions.title.style.color
					) || '#333333',
					style: {
						fontSize: '16px'
					}
				},
				dial: {
					radius: '80%',
					backgroundColor: 'gray',
					baseWidth: 12,
					baseLength: '0%',
					rearLength: '0%'
				},
				pivot: {
					backgroundColor: 'gray',
					radius: 6
				}

			}]

		});

	}

	//container 1 
	$scope.worstPerformersChart = function() {
		var Data = [];
		for (var i = 0; i < $scope.worstPerfomers.length; i++) {
			Data.push([$scope.worstPerfomers[i].voyage, parseFloat($scope.worstPerfomers[i].days)]);
		}
		Highcharts.chart('container', {
			chart: {
				type: 'column'
			},
			title: {
				text: '<b>Top 10 RVC Worst Performers</b>',
				align: 'center'
			},
			/*subtitle: {
				text: $scope.title,
				align: 'center'
			}, */
			xAxis: {
				type: 'category',
				title: {
					text: 'Voyage',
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
					text: 'Days'
				}
			},
			legend: {
				enabled: false
			},
			tooltip: {
				pointFormat: 'Days: <b>{point.y:.1f}</b>'
			},
			series: [{
				colorByPoint: true,
				groupPadding: 0,
				data: Data,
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



	// -- worst performers user wise --
	
		// worst performers User wise
	$scope.worstPerformersUserWiseChart = function() {
		var Data = [];
		for (var i = 0; i < $scope.worstPerfomersUserWise.length; i++) {
			// Data.push([$scope.worstPerfomersUserWise[i].voyage, parseFloat($scope.worstPerfomersUserWise[i].days)]);
			Data.push([$scope.worstPerfomersUserWise[i].person, parseFloat($scope.worstPerfomersUserWise[i].percentage)]);
		}
		Highcharts.chart('rvcWorstPerformersUserWise', {
			chart: {
				type: 'column'
			},
			title: {
				text: '<b>Top 10 RVC Worst Performers Userwise</b>',
				align: 'center'
			},
			/*subtitle: {
				text: $scope.title,
				align: 'center'
			}, */
			xAxis: {
				type: 'category',
				title: {
					text: 'Users',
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
					text: 'Percentage'
				}
			},
			legend: {
				enabled: false
			},
			tooltip: {
				pointFormat: 'Delayed %: <b>{point.y:.1f}%</b>'
			},
			series: [{
				colorByPoint: true,
				groupPadding: 0,
				data: Data,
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
	
	
	
	// ----------------------------------



	// --------------- Pie chart code -----------------

	$scope.dgstats = {

		opencnt: 0,
		aprcnt: 0,
		rejcnt: 0,
		pendcnt: 0,
		tot: 0,
		folupcnt: 0,
		month: '',
		year: "ALL",
		monthobj: []
	}


	// 2. 
	$scope.apr_reject_data = [];


	// 3.
	$scope.search = function() {


		$scope.allcounts();

		$http.post('app/RVCdailyReport/getDgPieforAprRejStats', $scope.dgstats).success(function(data) {
			$scope.apr_reject_data = data.apr_reject_list;
			$scope.apr_rejectChart();

		})

	}


	$scope.allcounts = function() {

		$http.post('app/RVCdailyReport/dgOnloadstatscnt', $scope.dgstats).success(function(data) {
			$scope.dgstats = data;
			$scope.TotaticketChart();
		})

	}


	// 5.
	$scope.apr_rejectChart = function() {


		// Build the chart
		Highcharts.chart('dgAprRejstat', {
			chart: {
				plotBackgroundColor: null,
				plotBorderWidth: null,
				plotShadow: false,
				type: 'pie',
				height: '80%'
			},
			exporting: {
				buttons: {
					contextButton: {
						menuItems: Highcharts.defaultOptions.exporting.buttons.contextButton.menuItems.slice(0, 7)
					}
				}
			},
			title: {
				text: '<b>RVC handled per user</b>',
				align: 'center'
			},
			tooltip: {
				pointFormat: '{point.typec}'
			},
			accessibility: {
				point: {
					valueSuffix: '%'
				}
			},
			plotOptions: {
				pie: {
					allowPointSelect: true,
					cursor: 'pointer',
					dataLabels: {
						enabled: false
					},
					showInLegend: true
				}

			},
			series: [{
				name: 'Appprove & Reject',
				colorByPoint: true,
				// 4.  
				data: $scope.apr_reject_data,
			}]

		});

	}
	
	
	// ------------- RVC Worst Performers Month Wise ----------------------
	
	$scope.rvcMonthWiseChart = function() {
		var Data = [];
		let month = ["Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"];
		for (var i = 0; i < $scope.worstPerfomersMonthWise.length; i++) {
			let m = $scope.worstPerfomersMonthWise[i].month;
			let y = $scope.worstPerfomersMonthWise[i].year;
			Data.push([month[m - 1] + "-" + y, parseFloat($scope.worstPerfomersMonthWise[i].percentage)]);
		}
		Highcharts.chart('rvcMonthWiseChart', {
		    chart: {
		        type: 'spline'
		    },
		    title: {
		        text: 'RVC Performance Monthly wise'
		    },
		    xAxis: {
		        type : 'category',
		        accessibility: {
		            description: 'RVC on time Percentage'
		        }
		    },
		    yAxis: {
		        title: {
		            text: 'Percentage'
		        },
		        labels: {
		            format: '{value}%'
		        }
		    },
		    tooltip: {
				pointFormat: 'On Time : <b>{point.y:.0f}%</b>',
		        crosshairs: true,
		        shared: true
		    },
		    plotOptions: {
		        spline: {
		            marker: {
		                radius: 4,
		                lineColor: '#666666',
		                lineWidth: 1
		            }
		        }
		    },
		    series: [{
		        name: 'RVC On time Percentage',
		        marker: {
		            symbol: 'square'
		        },
		        data: Data
		
		    }]
		});
	}
	


});
