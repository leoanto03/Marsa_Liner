app.controller('proformaVsActualCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $timeout, validationService, toaster) {

	$scope.itemsByPage = 150;

	$scope.vesselPerf = {
		vesselCode: '',
		voyageCode: '',
		formDate: '',
		toDate: '',
		sector :'',
		portPair :'',
		voyageCodes : []
	}

	$scope.vesselList = [];
	$scope.voaygeList = [];
	$scope.rowCollection = [];
	$scope.chartData = [];
	$scope.serviceList = [];
	$scope.proforma = [];
	$scope.actual = [];
	$scope.voyageAndPort = [];
	$scope.portPairList = [];
	$scope.title = "";
	$("#container").hide();
	$scope.tootip = '';
	$scope.xAxis = "";
	$scope.excelName = '';
	$scope.xAxis = "";

	$scope.dropDownList = function() {
		$http.post('app/operations/arrivalreport/vesselList').success(function(arrivalReportResultBean) {
			$scope.vesselList = arrivalReportResultBean.vesselList;
			$scope.optrList = arrivalReportResultBean.vslOptrList;
			$scope.tempvesselist = arrivalReportResultBean.vesselList;
		}).error(function(data) {
			//logger.logError("Error Please Try Again");
		});


	};
	$scope.dropDownList();

	$scope.portPairListCall = function(voyprm) {
		$http.post('app/commonUtility/portPairList?voyage=' + voyprm).success(function(data) {
			$scope.portPairList = data;
		}).error(function(data) {
			//logger.logError("Error Please Try Again");
		});


	};
	$scope.portPairListCall();
	
	
	$scope.cleardata = function(id) {
		$timeout(function() {
			$("#" + id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 3, false);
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

	$scope.$watch('vesselPerf.vesselCode', function(newValue, oldValue) {
		$scope.vesselPerf.voyageCode = "";
		if (newValue != '' && newValue != undefined) {
			$http.post('app/operations/arrivalreport/voyageListbyTimeframe', $scope.vesselPerf).success(function(arrivalReportResultBean) {
				$scope.voaygeList = arrivalReportResultBean.voyageList;
				$scope.cleardata('sector_id');

			}).error(function(data) {
				//logger.logError("Error Please Try Again");
			});
		}else{
			$scope.portPairList = [];
			$scope.voaygeList = [];
			$scope.vesselPerf.voyageCode = '';
			$scope.portPairListCall();
		}

	});

	$scope.generateSel('fpod_id');
	var today = new Date();
	var dd = today.getDate();
	var mm = today.getMonth() + 1; // January is 0!

	var yyyy = today.getFullYear();
	if (dd < 10) {
		dd = '0' + dd
	}
	if (mm < 10) {
		mm = '0' + mm
	}
	var today = dd + '/' + mm + '/' + yyyy;

	$timeout(function() {
		$("#fromDate").datetimepicker({
			format: 'DD/MM/YYYY',
			pickTime: false
		})
	}, 500);

	$timeout(function() {
		$("#toDate").datetimepicker({
			format: 'DD/MM/YYYY',
			pickTime: false
		})
	}, 500);



	$scope.polList = [];
	$http.get('app/commonUtility/getPortList').success(function(datas) {
		$scope.polList = datas;
	});

	$scope.portISOList = [];
	$http.get('app/commonUtility/getPortISO_portList').success(function(datas) {
		$scope.portISOList = datas;
	}).error(function(datas) {
	});

	
	$scope.$watch('vesselPerf.voyageCodes', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) { 
				var ct=""; 
                       if($scope.vesselPerf.voyageCodes.length>0){   
                          angular.forEach($scope.vesselPerf.voyageCodes, function (item, key) {
                              if(ct==""){
                                  ct = item;
                              }else{
                                  ct +=","+ item ;
                              }       
                              $scope.vesselPerf.voyageCode = ct;
                          });
                       }
		} else {
			$scope.vesselPerf.voyageCode = '';
		}
	});
	
	$scope.$watch('vesselPerf.voyageCode', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$scope.portPairListCall(newValue);
		} else {
			$scope.portPairListCall('');
		}
	});
	
	$scope.$watch('vesselPerf.sector', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			var url = 'app/commonUtility/getSectorVessel?sectorCode=' + newValue;
			$scope.vesselist = [];
			$http.post(url).success(function(data) {
				$scope.vesselList = data;
			});
		} else {
			$scope.vesselList = angular.copy($scope.tempvesselist);
			$scope.vesselPerf.vesselCode = '';
			$scope.vesselPerf.voyageCode = '';
			$scope.vesselPerf.portPair = '';
		}
	});

	$http.get('app/commonUtility/getSector').success(function(datas) {
		$scope.serviceList = [];
		$scope.serviceList = datas.commonUtilityBean;
	}).error(function(datas) {
	});

	$scope.$watch('vesselPerf.portISO', function(newValue, oldValue) {
		$scope.vesselPerf.portCodeISO = '';
		if (newValue != '' && newValue != null) {
			angular.forEach($scope.portISOList, function(item, key) {
				if (newValue == item.id)
					$scope.vesselPerf.portCodeISO = item.text;

			});
		}
	});


	//vessel by port 
	$scope.$watch('vesselPerf.portCode', function(newValue, oldValue) {

		if (newValue != '' && newValue != null) {
			var url = 'app/utilizationReport/vesselListByPort?port=' + newValue;
			$http.get(url).success(function(data) {
				$scope.vesselList = data.vesselList;
			}).error(function(data) {
			});
		}
	});

	$scope.$watch('vesselPerf.vesselId', function(newValue, oldValue) {
		if (newValue != '' && newValue != null) {
			$scope.vesselPerfChartData();
			
			$timeout(function() { 
            
            $("#sector_id").multiselect({
                maxHeight: 400,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                    debugger;
                 
                  
                }
              });
            
            $("#multiselect-button").addClass("width_75 input-sm line-height-5");
            
            
            
            }, 2, false);
        
        $timeout(function() {
            $('#sector_id').multiselect('deselectAll', false);
            $('#sector_id').multiselect('updateButtonText');
            $("#sector_id").multiselect('rebuild');
        
        }, 2, false);
       
       
		}else{
			$scope.vesselPerf.voyageCode = '';
			$scope.vesselPerf.portPair = '';
		}
	});

	$scope.reset = function() {
		$scope.vesselPerf.vesselCode = "";
		$scope.vesselPerf.voyageCode = "";
		$scope.vesselPerf.fromDate = "";
		$scope.vesselPerf.toDate = "";
		$scope.proforma = [];
		$scope.actual = [];
		$scope.xAxis = "";
		$("#container").hide();
	}

	$scope.search = function(vesselPerfForm) {
		$scope.vesselPerf.fromDate = $('#txtfromDate').val();
		$scope.vesselPerf.toDate = $('#txttoDate').val();
		if ($scope.vesselPerf.fromDate != "" && $scope.vesselPerf.toDate != "") {
			if (($scope.vesselPerf.portCode != "") && ($scope.vesselPerf.portISO != ""))
				logger.logError("Please select either Port or Port ISO");
			else {
				//if (new validationService().checkFormValidity($scope.vesselPerfForm)) {
				$scope.CompiledChartfunction();
				$http.post('app/utilizationReport/search', $scope.vesselPerf).success(function(arrivalReportResultBean) {
					console.log("&&&&&&&&&&&&&")
					console.log(arrivalReportResultBean)
					$scope.rowCollection = arrivalReportResultBean.searchList;
				}).error(function(data) {
					//logger.logError("Error Please Try Again");
				});
				/* }else {
					 toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.vesselPerfForm.$validationSummary), 555000, 'trustedHtml');
				 }*/
			}
		} else {
			logger.logError("Please select From Date and To Date");
		}

	}


	$scope.chartfunction = function() {
		$scope.sectorValues = [];
		$scope.title = "";

		if ($scope.vesselPerf.vesselCode != "" || $scope.vesselPerf.fromDate != undefined && $scope.vesselPerf.fromDate != ""
			&& $scope.vesselPerf.toDate != undefined && $scope.vesselPerf.toDate != "") {


			$http.post('app/utilizationReport/proformaVsActualSearch', $scope.vesselPerf).success(function(response) {
				if ($scope.vesselPerf.fromDate != undefined && $scope.vesselPerf.fromDate != ""
					&& $scope.vesselPerf.toDate != undefined && $scope.vesselPerf.toDate != "") {
					$scope.title = "<b>From Date:</b> " + $scope.vesselPerf.fromDate + "<b>To Date:</b> " + $scope.vesselPerf.toDate + ", ";
				}
				if ($scope.vesselPerf.vesselCode != "") {
					$scope.title = $scope.title + "<b>Vessel:</b> " + $scope.vesselPerf.vesselCode;
				} if ($scope.vesselPerf.voyageCode != "") {
					$scope.title = $scope.title + ", " + "<b>Voyage:</b> " + $scope.vesselPerf.voyageCode;
				}
				$scope.proforma = [];
				$scope.actual = [];
				$scope.voyageAndPort = [];
				$scope.xAxis = "";
				if (response.searchList != null || response.searchListdata != null) {

					if (response.searchList != null && response.searchList.length > 0) {
						$.each(response.searchList, function(index, value) {
							$scope.voyageAndPort.push(value.voyage);
						});

						$.each(response.searchList, function(index, value) {
							$scope.actual.push(value.actualspeed);
						});

						$.each(response.searchList, function(index, value) {
							$scope.proforma.push(value.proformaspeed);
						});
						$("#container").show();
						$scope.xAxis = "Voyage"
						$scope.chart();
					} else {
						$.each(response.searchListdata, function(index, value) {
							$scope.voyageAndPort.push(value.port);
						});

						$.each(response.searchListdata, function(index, value) {
							$scope.actual.push(value.actualspeed);
						});

						$.each(response.searchListdata, function(index, value) {
							$scope.proforma.push(value.proformaspeed);
						});
						$("#container").show();
						$scope.xAxis = "Port"
						$scope.chart();
					}
				} else {
					logger.logError("No results to display");
					$("#container").hide();
				}

			}).error(function(data) {
				//logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please select vessel or From and To date");
		}

	}


	$scope.chart = function() {

		Highcharts.chart('container', {
			chart: {
				type: 'column'
			},
			title: {
				text: 'Speed - Proforma VS Actual'
			},
			xAxis: {
				categories: $scope.voyageAndPort,
				align: 'center',
				title: {
					text: $scope.xAxis,
				}
			},
			yAxis: {
				allowDecimals: false,
				title: {
					text: 'Kn'
				}
			},
			subtitle: {
				text: $scope.title,
				align: 'center'
			},
			series: [{
				name: 'Proforma Speed',
				data: $scope.proforma,
				color: '#551fbd'
			},
			{
				name: 'Actual Speed',
				data: $scope.actual,
				color: '#7689de'
			}
			],

			responsive: {
				rules: [{
					condition: {
						maxWidth: 500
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
	}


	//container 1 
	$scope.linechart1 = function() {
		var selectedSeries = ['Teus', 'Tons'];

		var chart = Highcharts.chart('container1', {
			title: {
				text: getChartTitle(selectedSeries),
				align: 'center'
			},
			yAxis: {
				title: {
					text: 'Hours'
				}
			},
			xAxis: {
				categories: $scope.vessel,
				align: 'center',
			},
			legend: {
				layout: 'horizontal',
				align: 'center',
				verticalAlign: 'bottom'
			},
			subtitle: {
				text: $scope.title,
				align: 'center'
			},
			tooltip: {
				formatter: function() {
					return '<b>' + $scope.tootip + this.x + '</b><br/>' +
						this.series.name + ': ' + this.y + ' Hrs<br/>';
				}
			},
			plotOptions: {
				line: {
					dataLabels: {
						enabled: true,
						style: {
							fontSize: '10px'
						}
					},
					enableMouseTracking: true,
					events: {
						legendItemClick: function() {
							var seriesName = this.name;
							var index = selectedSeries.indexOf(seriesName);
							if (index !== -1) {
								selectedSeries.splice(index, 1);
							} else {
								selectedSeries.push(seriesName);
							}
							chart.update({
								title: {
									text: getChartTitle(selectedSeries)
								},
								series: [{
									name: 'Tues',
									data: $scope.wboundtues,
								},
								{
									name: 'Tons',
									data: $scope.wboundtons,
								}
								]
							});
						}
					}
				}
			},
			series: [{
				name: 'Tues',
				data: $scope.wboundtues,
			},
			{
				name: 'Tons',
				data: $scope.wboundtons,
			}
			],
			responsive: {
				rules: [{
					condition: {
						maxWidth: 500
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

		// Function to get the chart title based on selected series names
		function getChartTitle(selectedSeries) {
			//             if (selectedSeries.length === 0) {
			//                 return '<b>WEST BOUND</b>';
			//             } else if (selectedSeries.length === 5) {
			//                 return '<b>WEST BOUND</b>';
			//             } else {
			//                 return '<b>WEST BOUND:</b> ' + selectedSeries.join(', ');
			//             }
			return '<b>Last 8 Voyages - WEST BOUND</b>';
		}
	}


	$scope.linechart2 = function() {
		var selectedSeries = ['Teus', 'Tons',];

		var chart = Highcharts.chart('container2', {
			title: {
				text: getChartTitle(selectedSeries),
				align: 'center'
			},
			yAxis: {
				title: {
					text: 'Hours'
				}
			},
			xAxis: {
				categories: $scope.vessel,
				align: 'center',
			},
			legend: {
				layout: 'horizontal',
				align: 'center',
				verticalAlign: 'bottom'
			},
			subtitle: {
				text: $scope.title,
				align: 'center'
			},
			tooltip: {
				formatter: function() {
					return '<b>' + $scope.tootip + this.x + '</b><br/>' +
						this.series.name + ': ' + this.y + ' Hrs<br/>';
				}
			},
			plotOptions: {
				line: {
					dataLabels: {
						enabled: true,
						style: {
							fontSize: '10px'
						}
					},
					enableMouseTracking: true,
					events: {
						legendItemClick: function() {
							var seriesName = this.name;
							var index = selectedSeries.indexOf(seriesName);
							if (index !== -1) {
								selectedSeries.splice(index, 1);
							} else {
								selectedSeries.push(seriesName);
							}
							chart.update({
								title: {
									text: getChartTitle(selectedSeries)
								},
								series: [{
									name: 'Tues',
									data: $scope.eboundtues,
								},
								{
									name: 'Tons',
									data: $scope.eboundtons,
								}
								]
							});
						}
					}
				}
			},
			series: [{
				name: 'Tues',
				data: $scope.eboundtues,
			},
			{
				name: 'Tons',
				data: $scope.eboundtons,
			}
			],
			responsive: {
				rules: [{
					condition: {
						maxWidth: 500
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

		// Function to get the chart title based on selected series names
		function getChartTitle(selectedSeries) {
			//             if (selectedSeries.length === 0) {
			//                 return '<b>EAST BOUND</b>';
			//             } else if (selectedSeries.length === 2) {
			//                 return '<b>EAST BOUND</b>';
			//             } else {
			//                 return '<b>EAST BOUND:</b> ' + selectedSeries.join(', ');
			//             }
			return '<b>Last 8 Voyages - EAST BOUND</b>';
		}
	}


	//// South bound


	$scope.linechart3 = function() {
		var selectedSeries = ['Teus', 'Tons',];

		var chart = Highcharts.chart('container3', {
			title: {
				text: getChartTitle(selectedSeries),
				align: 'center'
			},
			yAxis: {
				title: {
					text: 'Hours'
				}
			},
			xAxis: {
				categories: $scope.vessel,
				align: 'center',
			},
			legend: {
				layout: 'horizontal',
				align: 'center',
				verticalAlign: 'bottom'
			},
			subtitle: {
				text: $scope.title,
				align: 'center'
			},
			tooltip: {
				formatter: function() {
					return '<b>' + $scope.tootip + this.x + '</b><br/>' +
						this.series.name + ': ' + this.y + ' Hrs<br/>';
				}
			},
			plotOptions: {
				line: {
					dataLabels: {
						enabled: true,
						style: {
							fontSize: '10px'
						}
					},
					enableMouseTracking: true,
					events: {
						legendItemClick: function() {
							var seriesName = this.name;
							var index = selectedSeries.indexOf(seriesName);
							if (index !== -1) {
								selectedSeries.splice(index, 1);
							} else {
								selectedSeries.push(seriesName);
							}
							chart.update({
								title: {
									text: getChartTitle(selectedSeries)
								},
								series: [{
									name: 'Tues',
									data: $scope.sboundtues,
								},
								{
									name: 'Tons',
									data: $scope.sboundtons,
								}
								]
							});
						}
					}
				}
			},
			series: [{
				name: 'Tues',
				data: $scope.sboundtues,
			},
			{
				name: 'Tons',
				data: $scope.sboundtons,
			}
			],
			responsive: {
				rules: [{
					condition: {
						maxWidth: 500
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

		// Function to get the chart title based on selected series names
		function getChartTitle(selectedSeries) {
			//             if (selectedSeries.length === 0) {
			//                 return '<b>EAST BOUND</b>';
			//             } else if (selectedSeries.length === 2) {
			//                 return '<b>EAST BOUND</b>';
			//             } else {
			//                 return '<b>EAST BOUND:</b> ' + selectedSeries.join(', ');
			//             }
			return '<b>Last 8 Voyages - SOUTH BOUND</b>';
		}
	}

	//// South bound


	$scope.linechart4 = function() {
		var selectedSeries = ['Teus', 'Tons',];

		var chart = Highcharts.chart('container4', {
			title: {
				text: getChartTitle(selectedSeries),
				align: 'center'
			},
			yAxis: {
				title: {
					text: 'Hours'
				}
			},
			xAxis: {
				categories: $scope.vessel,
				align: 'center',
			},
			legend: {
				layout: 'horizontal',
				align: 'center',
				verticalAlign: 'bottom'
			},
			subtitle: {
				text: $scope.title,
				align: 'center'
			},
			tooltip: {
				formatter: function() {
					return '<b>' + $scope.tootip + this.x + '</b><br/>' +
						this.series.name + ': ' + this.y + ' Hrs<br/>';
				}
			},
			plotOptions: {
				line: {
					dataLabels: {
						enabled: true,
						style: {
							fontSize: '10px'
						}
					},
					enableMouseTracking: true,
					events: {
						legendItemClick: function() {
							var seriesName = this.name;
							var index = selectedSeries.indexOf(seriesName);
							if (index !== -1) {
								selectedSeries.splice(index, 1);
							} else {
								selectedSeries.push(seriesName);
							}
							chart.update({
								title: {
									text: getChartTitle(selectedSeries)
								},
								series: [{
									name: 'Tues',
									data: $scope.nboundtues,
								},
								{
									name: 'Tons',
									data: $scope.nboundtons,
								}
								]
							});
						}
					}
				}
			},
			series: [{
				name: 'Tues',
				data: $scope.nboundtues,
			},
			{
				name: 'Tons',
				data: $scope.nboundtons,
			}
			],
			responsive: {
				rules: [{
					condition: {
						maxWidth: 500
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

		// Function to get the chart title based on selected series names
		function getChartTitle(selectedSeries) {
			//             if (selectedSeries.length === 0) {
			//                 return '<b>EAST BOUND</b>';
			//             } else if (selectedSeries.length === 2) {
			//                 return '<b>EAST BOUND</b>';
			//             } else {
			//                 return '<b>EAST BOUND:</b> ' + selectedSeries.join(', ');
			//             }
			return '<b>Last 8 Voyages - NORTH BOUND</b>';
		}
	}


	$scope.loadMove = function() {
		var selectedSeries = ['Load 20', 'Load 40', 'Total Load', 'Total Discharge', 'Total Moves'];

		var chart = Highcharts.chart('container2', {

			title: {
				text: '<b>LOAD MOVES</b>',
				align: 'center'
			},
			subtitle: {
				text: $scope.title,
				align: 'center'
			},
			yAxis: {
				title: {
					text: 'Moves'
				}
			},

			xAxis: {
				categories: $scope.week,
				align: 'center',
				title: {
					text: $scope.xAxis,
				}
			},

			legend: {
				layout: 'horizontal',
				align: 'center',
				verticalAlign: 'bottom'
			},
			tooltip: {
				formatter: function() {
					return '<b>' + $scope.tootip + this.x + '</b><br/>' +
						this.series.name + ': ' + this.y + ' Moves<br/>';
				}
			},

			plotOptions: {
				line: {
					dataLabels: {
						enabled: true,
						style: {
							fontSize: '10px'
						}
					},
					enableMouseTracking: true,
					events: {
						legendItemClick: function() {
							var seriesName = this.name;
							var index = selectedSeries.indexOf(seriesName);
							if (index !== -1) {
								selectedSeries.splice(index, 1);
							} else {
								selectedSeries.push(seriesName);
							}
							chart.update({
								title: {
									text: getChartTitle(selectedSeries)
								},
								series: [
									{
										name: 'Load 20',
										data: $scope.loadtotal20,

									},
									{
										name: 'Load 40',
										data: $scope.loadtotal40,

									},
									{
										name: 'Total Load',
										data: $scope.totLoad,

									}, {
										name: 'Total Discharge',
										data: $scope.totDischarge,

									}, {
										name: 'Total Moves',
										data: $scope.totalMoves,

									}]
							});
						}
					}
				}
			},

			series: [
				{
					name: 'Load 20',
					data: $scope.loadtotal20,

				},
				{
					name: 'Load 40',
					data: $scope.loadtotal40,

				},
				{
					name: 'Total Load',
					data: $scope.totLoad,

				},
				{
					name: 'Total Discharge',
					data: $scope.totDischarge,

				}, {
					name: 'Total Moves',
					data: $scope.totalMoves,

				}],

			responsive: {
				rules: [{
					condition: {
						maxWidth: 500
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

		// Function to get the chart title based on selected series names
		function getChartTitle(selectedSeries) {
			if (selectedSeries.length === 0) {
				return '<b>LOAD MOVES</b>';
			} else if (selectedSeries.length === 5) {
				return '<b>LOAD MOVES</b>';
			} else {
				return '<b>LOAD MOVES:</b> ' + selectedSeries.join(', ');
			}
		}

	}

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



	$scope.exportExcelForRef = function() {
		$scope.vesselPerf.fromDate = $('#txtfromDate').val();
		$scope.vesselPerf.toDate = $('#txttoDate').val();
		if (($scope.vesselPerf.service == ""))
			logger.logError("Please select Service");
		else {
			$http.post('app/utilizationReport/exportExcelForRef', $scope.vesselPerf).success(function(data) {
				if (data) {
					debugger;
					$("#excelForRef").bind('click', function() {
					});
					$('#excelForRef').simulateClick('click');
					logger.logSuccess("Exported successfully!");
				} else {
					logger.logError("Failed to export");
				}
			});
		}
	}
	
	$scope.exportfile = function() {
		if ($scope.vesselPerf.fromDate != '' && $scope.vesselPerf.fromDate != null && $scope.vesselPerf.fromDate!= undefined && $scope.vesselPerf.fromDate!= '' && $scope.vesselPerf.fromDate!= null && $scope.vesselPerf.fromDate!= undefined) {
			var url = 'app/dashboard/generateSpeedExcel?sector=' + $scope.vesselPerf.sector + '&vessel=' + $scope.vesselPerf.vesselCode + '&voyage=' + $scope.vesselPerf.voyageCode + '&fromDate=' + $scope.vesselPerf.fromDate + '&toDate=' + $scope.vesselPerf.toDate+'&portPair='+$scope.vesselPerf.portPair;
			$http.post(url).success(function(response) {
				if (response.success) {
					$("#Exportatt").bind('click', function() {
					});
					$('#Exportatt').simulateClick('click');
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

});
