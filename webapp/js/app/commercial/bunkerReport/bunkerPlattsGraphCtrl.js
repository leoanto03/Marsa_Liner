'use strict';
app.controller('bunkerPlattsGraphCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties, $timeout) {

    $scope.bunkerReport = {
            dayWeekId : '',
			dayWeekIdBunkerWise : '',
			year : '',
            bunkerType : '',
            aefuj: '',
           	psa : '',
           	inmun : '',
           	sagt : '',
           	esalg : '',
           	gigib : '',
			port : '',
			portYear : ''
          
        };

   
   

    $scope.dayWeekList=[ 
    {
    id: 'Last 3 WEEKS',
    text:'Last 3 WEEKS'
    } 
    ];


    $scope.bunkerTypes=[ 
	{
    id: 'HSFO',
    text:'HSFO'
    }, 
    {
    id: 'MGO',
    text:'MGO'
    }, 
    {
    id: 'VLSFO',
    text:'VLSFO'
    }, 
    {
    id: 'LSMGO',
    text:'LSMGO'
    }, 
    {
    id: 'MOPS 0.5',
    text:'MOPS 0.5'
    } 
    ];

    $scope.bunkerTypesPort=[ 
	{
    id: 'HSFO',
    text:'HSFO'
    }, 
    {
    id: 'MGO',
    text:'MGO'
    }, 
    {
    id: 'VLSFO',
    text:'VLSFO'
    }, 
    {
    id: 'LSMGO',
    text:'LSMGO'
    }, 
    {
    id: 'MOPS 0.5',
    text:'MOPS 0.5'
    } 
    ];

    $scope.portList=[ 
	{
    id: 'AEFUJ',
    text:'FUJAIRAH'
    }, 
    {
    id: 'PSA',
    text:'SINGAPORE'
    }, 
    {
    id: 'INNSA',
    text:'MUMBAI'
    }, 
    {
    id: 'LKCMB',
    text:'COLOMBO'
    }, 
    {
    id: 'ESALG',
    text:'ALGECIRAS'
    }, 
    {
    id: 'GIGIB',
    text:'GIBRALTAR'
    } 
    ];

    $scope.yearList=[];

	function getLastFourYearsWithIdAndText() {
		const currentYear = new Date().getFullYear();
		const years = [];
		for (let i = 0; i < 4; i++) {
			const yearObject = {
				id: `${currentYear - i}`,
				text: `${currentYear - i}`
			};
			years.push(yearObject);
		}
		return years;
	}

	// Example usage:
	$scope.yearList = getLastFourYearsWithIdAndText(); 
	
    $scope.yearListPort=[];

	function getLastFourYearsWithIdAndText() {
		const currentYear = new Date().getFullYear();
		const years = [];
		for (let i = 0; i < 4; i++) {
			const yearObject = {
				id: `${currentYear - i}`,
				text: `${currentYear - i}`
			};
			years.push(yearObject);
		}
		return years;
	}

	// Example usage:
	$scope.yearListPort = getLastFourYearsWithIdAndText(); 
 
    $scope.bunkerReport.dayWeekId = $scope.dayWeekList[0].id;
	$scope.bunkerReport.dayWeekIdBunkerWise = $scope.dayWeekList[0].id;
    $scope.bunkerReport.bunkerType = $scope.bunkerTypes[2].id;
    $scope.bunkerReport.port = $scope.portList[0].id;

    $scope.bunkerReport.portYear = $scope.portList[0].id;
    $scope.bunkerReport.year = $scope.yearList[0].id;

    $scope.bunkerReport.yearPort = $scope.yearListPort[0].id;
    $scope.bunkerReport.bunkerTypePort = $scope.bunkerTypesPort[2].id;

    $scope.tab = 'foQty';
    $scope.tabclass = 'tab-pane active';
    $scope.SetIFrame = function(name) {
        $scope.tab = name;
        $scope.tabclass = 'tab-pane active';
    }


	$scope.$watchCollection('[bunkerReport.dayWeekId, bunkerReport.bunkerType]', function(newVal, oldVal) {
        $scope.labelNamedaily =[];
        $scope.aefujDaily = [];
        $scope.psaDaily = [];
        $scope.innsaDaily = [];
        $scope.lkcmbDaily = [];
        $scope.esalgDaily = [];
        $scope.gigibDaily = [];
        if($scope.bunkerReport.dayWeekId == "Last 3 WEEKS"){
		if (newVal != '' && newVal != undefined) {
 				$http.post('app/bunkerplats/getBunkerPlattsGraphValues', $scope.bunkerReport).success(function(datas) {
                if (datas.success) {
                    $scope.labelNameDaily = datas.chartBean.chartLabelDaily;
                    $scope.aefujDaily = datas.chartBean.chartMeasuresDaily;
                    $scope.psaDaily = datas.chartBean.secChartMeasuresDaily;    
                    $scope.innsaDaily = datas.chartBean.threeChartMeasuresDaily;    
                    $scope.lkcmbDaily = datas.chartBean.fourChartMeasuresDaily;    
                    $scope.esalgDaily = datas.chartBean.fiveChartMeasuresDaily;    
                    $scope.gigibDaily = datas.chartBean.sixChartMeasuresDaily;                 
                    $scope.d0 = 'No date';
                    $scope.d1 = 'No date';
                    $scope.d2 = 'No date';
                    $scope.d3 = 'No date';
                    $scope.d4 = 'No date';
                    $scope.d5 = 'No date';
                    $scope.d6= 'No date';
                    $scope.d7= 'No date';
                    $scope.d8= 'No date';
                    $scope.d9= 'No date';
                    $scope.d10= 'No date';
                    $scope.d11= 'No date';
                    $scope.d12= 'No date';
                    $scope.d13= 'No date';
                    $scope.d14= 'No date';
                    $scope.d15= 'No date';
                    $scope.d16= 'No date';
                    $scope.d17= 'No date';
                    $scope.d18= 'No date';
                    $scope.d19= 'No date';
                    $scope.d20= 'No date';

					if ($scope.labelNameDaily[0] != null) {
						$scope.d0 = $scope.labelNameDaily[0];
					}

					if ($scope.labelNameDaily[1] != null) {
						$scope.d1 = $scope.labelNameDaily[1];
					}

					if ($scope.labelNameDaily[2] != null) {
						$scope.d2 = $scope.labelNameDaily[2];
					}

					if ($scope.labelNameDaily[3] != null) {
						$scope.d3 = $scope.labelNameDaily[3];
					}

					if ($scope.labelNameDaily[4] != null) {
						$scope.d4 = $scope.labelNameDaily[4];
					}

					if ($scope.labelNameDaily[5] != null) {
						$scope.d5 = $scope.labelNameDaily[5];
					}

					if ($scope.labelNameDaily[6] != null) {
						$scope.d6 = $scope.labelNameDaily[6];
					}

					if ($scope.labelNameDaily[7] != null) {
						$scope.d7 = $scope.labelNameDaily[7];
					}

					if ($scope.labelNameDaily[8] != null) {
						$scope.d8 = $scope.labelNameDaily[8];
					}

					if ($scope.labelNameDaily[9] != null) {
						$scope.d9 = $scope.labelNameDaily[9];
					}

					if ($scope.labelNameDaily[10] != null) {
						$scope.d10 = $scope.labelNameDaily[10];
					}

					if ($scope.labelNameDaily[11] != null) {
						$scope.d11 = $scope.labelNameDaily[11];
					}

					if ($scope.labelNameDaily[12] != null) {
						$scope.d12 = $scope.labelNameDaily[12];
					}

					if ($scope.labelNameDaily[13] != null) {
						$scope.d13 = $scope.labelNameDaily[13];
					}

					if ($scope.labelNameDaily[14] != null) {
						$scope.d14 = $scope.labelNameDaily[14];
					}

					if ($scope.labelNameDaily[15] != null) {
						$scope.d15 = $scope.labelNameDaily[15];
					}

					if ($scope.labelNameDaily[16] != null) {
						$scope.d16 = $scope.labelNameDaily[16];
					}

					if ($scope.labelNameDaily[17] != null) {
						$scope.d17 = $scope.labelNameDaily[17];
					}

					if ($scope.labelNameDaily[18] != null) {
						$scope.d18 = $scope.labelNameDaily[18];
					}

					if ($scope.labelNameDaily[19] != null) {
						$scope.d19 = $scope.labelNameDaily[19];
					}

					if ($scope.labelNameDaily[20] != null) {
						$scope.d20 = $scope.labelNameDaily[20];
					}
                    $scope.createLineChartDaily();
                }
			}).error(function(data) {
			});
		}
		
        }
	});   
   
    $scope.createLineChartDaily = function() {
        var title = {
            text : 'Bunker Platts Last 3 WEEKS Quantity Graph'
        };
        var subtitle = {
            text : [ $scope.bunkerReport.dayWeekId]
        };
        var xAxis = {
                categories :[$scope.d0,$scope.d1,$scope.d2,$scope.d3,$scope.d4,$scope.d5,$scope.d6,$scope.d7,$scope.d8,$scope.d9,$scope.d10,
							$scope.d11,$scope.d12,$scope.d13,$scope.d14,$scope.d15,$scope.d16,$scope.d17,$scope.d18,$scope.d19,$scope.d20],
            crosshair : true
        };
        var yAxis = {
            title : {
                text : 'Bunker Platts Quantity'
            }
        };
        var tooltip = {
            headerFormat : '<span style="font-size:10px">{point.key}</span><table>',
            pointFormat : '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' + '<td style="padding:0"><b>{point.y:.1f} MT</b></td></tr>',
            footerFormat : '</table>',
            shared : true,
            useHTML : true
        };
        var credits = {
            enabled : true
        };
        var plotOptions = {
            line : {
                dataLabels : {
                    enabled : true
                },
                enableMouseTracking : true
            }
        };
        var series = [ {
            name : 'AEFUJ', 
            data : $scope.aefujDaily
        }, {
            name : 'PSA',
            data : $scope.psaDaily
        }, {
            name : 'INNSA',
            data : $scope.innsaDaily
        }, {
            name : 'LKCMB',
            data : $scope.lkcmbDaily
        }, {
            name : 'ESALG',
            data : $scope.esalgDaily
        }, {
            name : 'GIGIB',
            data : $scope.gigibDaily
        }
       ];

        var json = {};
        json.title = title;
        json.subtitle = subtitle;
        json.xAxis = xAxis;
        json.yAxis = yAxis;
        json.series = series;
        json.credits = credits;
        json.tooltip = tooltip;
        json.plotOptions = plotOptions;
        $('#container').highcharts(json);

    };

	$scope.$watchCollection('[bunkerReport.dayWeekIdBunkerWise, bunkerReport.port]', function(newVal, oldVal) {
        $scope.labelNamedaily =[];
        $scope.hsfoDaily = [];
        $scope.mgoDaily = [];
        $scope.lsmgoDaily = [];
        $scope.vlsfoDaily = [];
        $scope.mopsDaily = [];
        if($scope.bunkerReport.dayWeekId == "Last 3 WEEKS"){
		if (newVal != '' && newVal != undefined) {
 				$http.post('app/bunkerplats/getBunkerPlattsGraphValuesBunkerWise', $scope.bunkerReport).success(function(datas) {
                if (datas.success) {
                    $scope.labelNameDaily = datas.chartBean.chartLabelDaily;
                    $scope.hsfoDaily = datas.chartBean.chartMeasuresDaily;
                    $scope.mgoDaily = datas.chartBean.secChartMeasuresDaily;    
                    $scope.lsmgoDaily = datas.chartBean.threeChartMeasuresDaily;    
                    $scope.vlsfoDaily = datas.chartBean.fourChartMeasuresDaily;    
                    $scope.mopsDaily = datas.chartBean.fiveChartMeasuresDaily;                 
                    $scope.d0 = 'No date';
                    $scope.d1 = 'No date';
                    $scope.d2 = 'No date';
                    $scope.d3 = 'No date';
                    $scope.d4 = 'No date';
                    $scope.d5 = 'No date';
                    $scope.d6= 'No date';
                    $scope.d7= 'No date';
                    $scope.d8= 'No date';
                    $scope.d9= 'No date';
                    $scope.d10= 'No date';
                    $scope.d11= 'No date';
                    $scope.d12= 'No date';
                    $scope.d13= 'No date';
                    $scope.d14= 'No date';
                    $scope.d15= 'No date';
                    $scope.d16= 'No date';
                    $scope.d17= 'No date';
                    $scope.d18= 'No date';
                    $scope.d19= 'No date';
                    $scope.d20= 'No date';

					if ($scope.labelNameDaily[0] != null) {
						$scope.d0 = $scope.labelNameDaily[0];
					}

					if ($scope.labelNameDaily[1] != null) {
						$scope.d1 = $scope.labelNameDaily[1];
					}

					if ($scope.labelNameDaily[2] != null) {
						$scope.d2 = $scope.labelNameDaily[2];
					}

					if ($scope.labelNameDaily[3] != null) {
						$scope.d3 = $scope.labelNameDaily[3];
					}

					if ($scope.labelNameDaily[4] != null) {
						$scope.d4 = $scope.labelNameDaily[4];
					}

					if ($scope.labelNameDaily[5] != null) {
						$scope.d5 = $scope.labelNameDaily[5];
					}

					if ($scope.labelNameDaily[6] != null) {
						$scope.d6 = $scope.labelNameDaily[6];
					}

					if ($scope.labelNameDaily[7] != null) {
						$scope.d7 = $scope.labelNameDaily[7];
					}

					if ($scope.labelNameDaily[8] != null) {
						$scope.d8 = $scope.labelNameDaily[8];
					}

					if ($scope.labelNameDaily[9] != null) {
						$scope.d9 = $scope.labelNameDaily[9];
					}

					if ($scope.labelNameDaily[10] != null) {
						$scope.d10 = $scope.labelNameDaily[10];
					}

					if ($scope.labelNameDaily[11] != null) {
						$scope.d11 = $scope.labelNameDaily[11];
					}

					if ($scope.labelNameDaily[12] != null) {
						$scope.d12 = $scope.labelNameDaily[12];
					}

					if ($scope.labelNameDaily[13] != null) {
						$scope.d13 = $scope.labelNameDaily[13];
					}

					if ($scope.labelNameDaily[14] != null) {
						$scope.d14 = $scope.labelNameDaily[14];
					}

					if ($scope.labelNameDaily[15] != null) {
						$scope.d15 = $scope.labelNameDaily[15];
					}

					if ($scope.labelNameDaily[16] != null) {
						$scope.d16 = $scope.labelNameDaily[16];
					}

					if ($scope.labelNameDaily[17] != null) {
						$scope.d17 = $scope.labelNameDaily[17];
					}

					if ($scope.labelNameDaily[18] != null) {
						$scope.d18 = $scope.labelNameDaily[18];
					}

					if ($scope.labelNameDaily[19] != null) {
						$scope.d19 = $scope.labelNameDaily[19];
					}

					if ($scope.labelNameDaily[20] != null) {
						$scope.d20 = $scope.labelNameDaily[20];
					}
                    $scope.createLineChartBunkerWiseDaily();
                }
			}).error(function(data) {
			});
		}
		
        }
	});
    
    $scope.createLineChartBunkerWiseDaily = function() {
        var title = {
            text : 'Bunker Platts Last 3 WEEKS Quantity Graph'
        };
        var subtitle = {
            text : [ $scope.bunkerReport.dayWeekId]
        };
        var xAxis = {
                categories :[$scope.d0,$scope.d1,$scope.d2,$scope.d3,$scope.d4,$scope.d5,$scope.d6,$scope.d7,$scope.d8,$scope.d9,$scope.d10,
							$scope.d11,$scope.d12,$scope.d13,$scope.d14,$scope.d15,$scope.d16,$scope.d17,$scope.d18,$scope.d19,$scope.d20],
            crosshair : true
        };
        var yAxis = {
            title : {
                text : 'Bunker Platts Quantity'
            }
        };
        var tooltip = {
            headerFormat : '<span style="font-size:10px">{point.key}</span><table>',
            pointFormat : '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' + '<td style="padding:0"><b>{point.y:.1f} MT</b></td></tr>',
            footerFormat : '</table>',
            shared : true,
            useHTML : true
        };
        var credits = {
            enabled : true
        };
        var plotOptions = {
            line : {
                dataLabels : {
                    enabled : true
                },
                enableMouseTracking : true
            }
        };
        
        var series = [ {
            name : 'HSFO', 
            data : $scope.hsfoDaily
        }, {
            name : 'MGO',
            data : $scope.mgoDaily
        }, {
            name : 'LSMGO',
            data : $scope.lsmgoDaily
        }, {
            name : 'VLSFO',
            data : $scope.vlsfoDaily
        }, {
            name : 'MOPS 0.5',
            data : $scope.mopsDaily
        }
       ];

        var json = {};
        json.title = title;
        json.subtitle = subtitle;
        json.xAxis = xAxis;
        json.yAxis = yAxis;
        json.series = series;
        json.credits = credits;
        json.tooltip = tooltip;
        json.plotOptions = plotOptions;
        $('#containerBunkerWise').highcharts(json);

    };

	$scope.$watchCollection('[bunkerReport.year, bunkerReport.portYear]', function(newVal, oldVal) {
        $scope.labelNamedaily =[];
        $scope.hsfoDaily = [];
        $scope.mgoDaily = [];
        $scope.lsmgoDaily = [];
        $scope.vlsfoDaily = [];
        $scope.mopsDaily = [];
		if (newVal != '' && newVal != undefined) {
 				$http.post('app/bunkerplats/getBunkerPlattsGraphValuesYearly', $scope.bunkerReport).success(function(datas) {
                if (datas.success) {
                    $scope.labelNameDaily = datas.chartBean.chartLabelDaily;
                    $scope.hsfoDaily = datas.chartBean.chartMeasuresDaily;
                    $scope.mgoDaily = datas.chartBean.secChartMeasuresDaily;    
                    $scope.lsmgoDaily = datas.chartBean.threeChartMeasuresDaily;    
                    $scope.vlsfoDaily = datas.chartBean.fourChartMeasuresDaily;    
                    $scope.mopsDaily = datas.chartBean.fiveChartMeasuresDaily;      
                    $scope.createLineChartBunkerWiseYearly();
                }
			}).error(function(data) {
			});
		}
	});
	
    $scope.createLineChartBunkerWiseYearly = function() {
        var title = {
            text : 'Yearly Quantity Graph'
        };
        var subtitle = {
            text : $scope.bunkerReport.year+ " Year "
        };
        var xAxis = {
                categories :$scope.labelNameDaily,
            crosshair : true
        };
        var yAxis = {
            title : {
                text : 'Bunker Platts Quantity'
            }
        };
        var tooltip = {
            headerFormat : '<span style="font-size:10px">{point.key}</span><table>',
            pointFormat : '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' + '<td style="padding:0"><b>{point.y:.1f} MT</b></td></tr>',
            footerFormat : '</table>',
            shared : true,
            useHTML : true
        };
        var credits = {
            enabled : true
        };
        var plotOptions = {
            line : {
                dataLabels : {
                    enabled : false
                },
                enableMouseTracking : true
            }
        };
        
        var series = [ {
            name : 'HSFO', 
            data : $scope.hsfoDaily
        }, {
            name : 'MGO',
            data : $scope.mgoDaily
        }, {
            name : 'LSMGO',
            data : $scope.lsmgoDaily
        }, {
            name : 'VLSFO',
            data : $scope.vlsfoDaily
        }, {
            name : 'MOPS 0.5',
            data : $scope.mopsDaily
        }
       ];

        var json = {};
        json.title = title;
        json.subtitle = subtitle;
        json.xAxis = xAxis;
        json.yAxis = yAxis;
        json.series = series;
        json.credits = credits;
        json.tooltip = tooltip;
        json.plotOptions = plotOptions;
        $('#containerYearly').highcharts(json);

    };

	$scope.$watchCollection('[bunkerReport.yearPort, bunkerReport.bunkerTypePort]', function(newVal, oldVal) {
        $scope.labelNamedaily =[];
        $scope.hsfoDaily = [];
        $scope.mgoDaily = [];
        $scope.lsmgoDaily = [];
        $scope.vlsfoDaily = [];
        $scope.mopsDaily = [];
		if (newVal != '' && newVal != undefined) {
 				$http.post('app/bunkerplats/getBunkerPlattsGraphValuesYearlyPort', $scope.bunkerReport).success(function(datas) {
                if (datas.success) {
                    $scope.labelNameDaily = datas.chartBean.chartLabelDaily;
                    $scope.aefujDaily = datas.chartBean.chartMeasuresDaily;
                    $scope.psaDaily = datas.chartBean.secChartMeasuresDaily;    
                    $scope.innsaDaily = datas.chartBean.threeChartMeasuresDaily;    
                    $scope.lkcmbDaily = datas.chartBean.fourChartMeasuresDaily;    
                    $scope.esalgDaily = datas.chartBean.fiveChartMeasuresDaily;    
                    $scope.gigibDaily = datas.chartBean.sixChartMeasuresDaily;       
                    $scope.createLineChartPortWiseYearly();
                }
			}).error(function(data) {
			});
		}
	});
	
    $scope.createLineChartPortWiseYearly = function() {
        var title = {
            text : 'Yearly Quantity Graph'
        };
        var subtitle = {
            text : $scope.bunkerReport.year+ " Year "
        };
        var xAxis = {
                categories :$scope.labelNameDaily,
            crosshair : true
        };
        var yAxis = {
            title : {
                text : 'Bunker Platts Quantity'
            }
        };
        var tooltip = {
            headerFormat : '<span style="font-size:10px">{point.key}</span><table>',
            pointFormat : '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' + '<td style="padding:0"><b>{point.y:.1f} MT</b></td></tr>',
            footerFormat : '</table>',
            shared : true,
            useHTML : true
        };
        var credits = {
            enabled : true
        };
        var plotOptions = {
            line : {
                dataLabels : {
                    enabled : false
                },
                enableMouseTracking : true
            }
        };
        
        var series = [ {
            name : 'AEFUJ', 
            data : $scope.aefujDaily
        }, {
            name : 'PSA',
            data : $scope.psaDaily
        }, {
            name : 'INNSA',
            data : $scope.innsaDaily
        }, {
            name : 'LKCMB',
            data : $scope.lkcmbDaily
        }, {
            name : 'ESALG',
            data : $scope.esalgDaily
        }, {
            name : 'GIGIB',
            data : $scope.gigibDaily
        }
       ];

        var json = {};
        json.title = title;
        json.subtitle = subtitle;
        json.xAxis = xAxis;
        json.yAxis = yAxis;
        json.series = series;
        json.credits = credits;
        json.tooltip = tooltip;
        json.plotOptions = plotOptions;
        $('#containerPortYearly').highcharts(json);

    };
 
    $scope.createLineChartWeek = function() {
        var title = {
            text : 'Bunker Platts LS weekly Average Graph'
        };
        var subtitle = {
            text : [ $scope.bunkerReport.dayWeekId]
        };
        var xAxis = {
                
                categories : [$scope.W0, $scope.W1,$scope.W2, $scope.W3,$scope.W4,$scope.W5,$scope.W6,$scope.W7,$scope.W8,$scope.W9,$scope.W10,$scope.W11,$scope.W12,$scope.W13,$scope.W14,$scope.W15,$scope.W16,$scope.W17,$scope.W18,$scope.W19,$scope.W20,$scope.W21,$scope.W22,$scope.W23,$scope.W24,$scope.W25,$scope.W26,$scope.W27,$scope.W28,$scope.W29,$scope.W30,$scope.W31,$scope.W32,$scope.W33,$scope.W34,$scope.W35,$scope.W36,$scope.W37,$scope.W38,$scope.W39,$scope.W40,$scope.W41,$scope.W42,$scope.W43,$scope.W44,$scope.W45,$scope.W46,$scope.W47,$scope.W48,$scope.W49,$scope.W50,$scope.W51,$scope.W52],
                crosshair : true
            };
        var yAxis = {
            title : {
                text : 'Bunker Platts  LS Weekly Average  Quantity'
            }
        };
        var tooltip = {
            headerFormat : '<span style="font-size:10px">{point.key}</span><table>',
            pointFormat : '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' + '<td style="padding:0"><b>{point.y:.1f} MT</b></td></tr>',
            footerFormat : '</table>',
            shared : true,
            useHTML : true
        };
        var credits = {
            enabled : true
        };
        var plotOptions = {
            line : {
                dataLabels : {
                    enabled : false
                },
                enableMouseTracking : true
            }
        };
        
        var series = [ {
            name : 'AEFUJ',
            data : $scope.aefujWeekly
        }, {
            name : 'PSA',
            data : $scope.psaWeekly
        },
       ];


        var json = {};
        json.title = title;
        json.subtitle = subtitle;
        json.xAxis = xAxis;
        json.yAxis = yAxis;
        json.series = series;
        json.credits = credits;
        json.tooltip = tooltip;
        json.plotOptions = plotOptions;
        $('#container').highcharts(json);

    };

   
});
