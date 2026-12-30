'use strict';
app.controller('foQtyBunkerReportCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties, $timeout) {

    $scope.bunkerReaport = {
        yearId : '',
        bunkerType : 'BT001',
        labelName : '',
        dubai : '',
        singapore : ''
    };

    $scope.bunkerSupplied = {
        yearId : '',
        bunkerType : 'BT001',
        labelName : ''
    };
    
   

    $scope.regionList = [ {
        "id" : "C0001",
        "text" : "DUBAI"
    }, {
        "id" : "C0028",
        "text" : "SINGAPORE"
    },{
        "id" : "C0017",
        "text" : "MALAYSIA"
    } ];

    $scope.vesselTypeList = [ {
        "id" : "S",
        "text" : "OWNED"
    }, {
        "id" : "C','J",
        "text" : "CHARTERED"
    } ];

   
	const startYear = 2016;
	const currentYear = new Date().getFullYear();
	$scope.yearList = [];

	for (let year = startYear; year <= currentYear; year++) {
		$scope.yearList.push({ id: year.toString(), text: year.toString() });
	}
     
     
	$scope.bunkerTypeList = [{"id" : "BT001","text" : "Fuel Oil (HS)"},{"id" : "BT012","text" : "Fuel Oil (VLS)"},{"id" : "BT010","text" : "LS MGO"}
							,{"id" : "BT013","text" : "Credit Note"},{"id" : "BT004","text" : "Miscellaneous"},{"id" : "BT015","text" : "Barging Fee"}];

	
    $scope.getPortList = function() {
        $http.get('app/commonUtility/getPortList').success(function(datas) {
            $scope.portList = datas;
            
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.      
                $("#lport").multiselect({
                    maxHeight: 200,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                      console.log(element);
                       var ct=""; 
                       if($scope.portList.length>0){   
                           $scope.bunkerVesselReport.port ='';
                          angular.forEach($scope.bunkerVesselReport.lport, function (item, key) {
                              if(ct==""){
                                  ct = "'"+item.id+"'";
                              }else{
                                  ct +=",'"+ item.id+"'";
                              }       
                              $scope.bunkerVesselReport.port = ct;
                          });
                       }
                    
                       else{
                           $scope.portList = [];
                           $scope.portList = 'Select';
                       }
                    }
                });
                $("#lport").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
            }, 2, false);     
            
        }).error(function(datas) {
        });
    }
 
    
    
    $scope.getPortISOList_port = function() {
        $http.get('app/commonUtility/getPortISO_portList').success(function(datas) {
            $scope.getPortISOList_port = datas;
       
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.      
                $("#lportISO").multiselect({
                    maxHeight: 200,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                      console.log(element);
                       var ct=""; 
                       if($scope.getPortISOList_port.length>0){   
                           $scope.bunkerVesselReport.portIso ='';
                          angular.forEach($scope.bunkerVesselReport.lportISO, function (item, key) {
                              if(ct==""){
                                  ct = "'"+item.id+"'";
                              }else{
                                  ct +=",'"+ item.id+"'";
                              }       
                              $scope.bunkerVesselReport.portIso = ct;
                          });
                       }
                    
                       else{
                           $scope.getPortISOList_port = [];
                           $scope.getPortISOList_port = 'Select';
                       }
                    }
                });
                $("#lportISO").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
            }, 2, false);     
            
        }).error(function(datas) {
        });
    }
    
    $scope.getPortList();
    $scope.getPortISOList_port();

    $scope.bunkerReaport.yearId = $scope.yearList[$scope.yearList.length - 1].id;
	$scope.bunkerSupplied.yearId = $scope.yearList[$scope.yearList.length - 1].id;
	let selectedBunkerOuter = $scope.bunkerTypeList.find(item => item.id === $scope.bunkerReaport.bunkerType);
	if (selectedBunkerOuter) {
		$scope.bunkerReaport.bunkerName = selectedBunkerOuter.text;
	}

    $scope.tab = 'foQty';
    $scope.tabclass = 'tab-pane active';
    $scope.SetIFrame = function(name) {
        $scope.tab = name;
        $scope.tabclass = 'tab-pane active';
	}
	$scope.$watchCollection('[bunkerReaport.yearId,bunkerReaport.bunkerType]', function(newVal, oldVal) {
		if (newVal[0] != null && newVal[0] != undefined && newVal[0] != '') {
			if (newVal[1] != null && newVal[1] != undefined && newVal[1] != '') {
				$http.get('app/bunkerReport/getBunkerRegionQtyValues?year=' + $scope.bunkerReaport.yearId + '&bunkerType=' + $scope.bunkerReaport.bunkerType).success(function(datas) {
					if (datas.success) {
						$scope.labelName = datas.chartBean.chartLabel;
						$scope.dubai = datas.chartBean.chartMeasures;
						$scope.singapore = datas.chartBean.secChartMeasures;
						$scope.malaysia = datas.chartBean.malChartMeasures;
						let selectedBunker = $scope.bunkerTypeList.find(item => item.id === $scope.bunkerReaport.bunkerType);
						if (selectedBunker) {
							console.log(selectedBunker.text); // This will log "Fuel Oil (HS)"
						}
						$scope.createLineChat(selectedBunker.text);
					}
				}).error(function(datas) {
					logger.logError("Error");
				});
			}
		}
	});
    $scope.$watch('bunkerReaport.yearId', function(newValue, oldValue) {
        if (newValue != '' && newValue != null) {
        }
    });

    $scope.createLineChat = function(bunkerTypeName) {

        var title = {
            text : bunkerTypeName + ' Bunker Quantity'
        };

        var subtitle = {
            text : [ $scope.bunkerReaport.yearId ]
        };

        var xAxis = {
            categories : [ 'Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec' ],
            crosshair : true
        };
        var yAxis = {
            title : {
                text : 'Total Quantity Bunkered for All Regions/Offices'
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
            name : 'Dubai',
            data : $scope.dubai
        }, {
            name : 'Singapore',
            data : $scope.singapore
        },{
            name : 'Malaysia',
            data : $scope.malaysia
        } ];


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

    // Bunker Rate VS platts report

    $scope.bunkerRateReport = {
            yearId : '',
            port : '',
            portIso : '',
            bunkerType : 'BT001',
            bunkerName : ''
    }
    
	$scope.$watch('bunkerRateReport.bunkerType', function(newValue, oldValue) {
		if (newValue != '' && newValue != null) {
			let selectedRateRptBunkerOuter = $scope.bunkerTypeList.find(item => item.id === $scope.bunkerRateReport.bunkerType);
			if (selectedRateRptBunkerOuter) {
				$scope.bunkerRateReport.bunkerName = selectedRateRptBunkerOuter.text;
			}
		}
	});
    $scope.bunkerRateReport.yearId = $scope.yearList[$scope.yearList.length - 1].id;
    $scope.fetchbunkerRate = function(bunkerRateReport) {
       
        
        if (($scope.bunkerRateReport.port == '' && $scope.bunkerRateReport.portIso == '') || ($scope.bunkerRateReport.port != '' && $scope.bunkerRateReport.portIso != ''))  {
            logger.logError("Select either port or port iso code ..!");
        } else if ($scope.bunkerRateReport.bunkerType == null || $scope.bunkerRateReport.bunkerType == '' || $scope.bunkerRateReport.bunkerType == undefined){  
            logger.logError("Select bunker type..!");
        }
        else{

        if ( $scope.bunkerRateReport.yearId != '') {

            $http.post('app/bunkerReport/getBunkerRateGarphValues?year=' + $scope.bunkerRateReport.yearId + '&port=' + $scope.bunkerRateReport.port+ '&portIsoCode=' + $scope.bunkerRateReport.portIso+ '&bunkerType=' + $scope.bunkerRateReport.bunkerType).success(function(datas) {

                $scope.labelName = datas.chartBean.chartLabel;
                $scope.ssfFixed = datas.chartBean.chartMeasures;
                $scope.platts = datas.chartBean.secChartMeasures;
                $scope.diff = datas.chartBean.thirdChartMeasures;

                var title = {
                    text : $scope.bunkerRateReport.bunkerName + ' Bunker Rate'
                };

                var subtitle = {
                    text : [ $scope.bunkerRateReport.port ] + ' MARSALINER Fixed v/s Platts rate ' + [ $scope.bunkerRateReport.yearId ]
                };
                var xAxis = {
                    categories : [ 'Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec' ],
                    crosshair : true
                };
                var yAxis = {
                    title : {
                        text : ' '
                    }
                };

                var tooltip = {
                    headerFormat : '<span style="font-size:10px">{point.key}</span><table>',
                    pointFormat : '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' + '<td style="padding:0"><b> US$ {point.y:.1f}</b></td></tr>',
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
                    name : 'MARSALINER Fixed',
                    data : $scope.ssfFixed
                }, {
                    name : 'Platts',
                    data : $scope.platts
                } ];
                var json = {};
                json.title = title;
                json.subtitle = subtitle;
                json.xAxis = xAxis;
                json.yAxis = yAxis;
                json.series = series;
                json.credits = credits;
                json.tooltip = tooltip;
                json.plotOptions = plotOptions;
                $('#bunkerRate').highcharts(json);

            }).error(function(datas) {
                logger.logError("Error");
            });

        } else {
            logger.logError("Select Year ..!");
        }
        } 
    }

    //third tab

    $scope.finalListQty = [];
    $scope.finalListRate = [];
    
    
	$scope.$watchCollection('[bunkerSupplied.yearId,bunkerSupplied.bunkerType]', function(newVal, oldVal) {
		if (newVal[0] != null && newVal[0] != undefined && newVal[0] != '') {
			if (newVal[1] != null && newVal[1] != undefined && newVal[1] != '') {
            $http.get('app/bunkerReport/getBunkerQtySupplierWise?year=' + newVal[0] + '&bunkerType=' + $scope.bunkerSupplied.bunkerType).success(function(datas) {
                if (datas.success) {
                    debugger;
                    var finalList = datas.chartBean.lFinalList;
                    $scope.finalListQty = finalList;

                    $scope.createSupplierWiseQtyChat();
                }
            }).error(function(datas) {
                logger.logError("Error");
            });

            $http.get('app/bunkerReport/getBunkerRateSupplierWise?year=' + newVal[0] + '&bunkerType=' + $scope.bunkerSupplied.bunkerType).success(function(datas) {
                if (datas.success) {
                    debugger;
                    var finalList = datas.chartBean.lFinalList;
                    $scope.finalListRate = finalList;

                    $scope.createSupplierWiseRateChat();
                }
            }).error(function(datas) {
                logger.logError("Error");
			});
				let selectedbunkerSupplied = $scope.bunkerTypeList.find(item => item.id === $scope.bunkerSupplied.bunkerType);
				if (selectedbunkerSupplied) {
					$scope.bunkerSupplied.bunkerName = selectedbunkerSupplied.text; // This will log "Fuel Oil (HS)"
				}
			}
		}
	});
    
    $scope.createSupplierWiseQtyChat = function() {

        $scope.janList = [];
        $scope.febList = [];
        $scope.marList = [];
        $scope.aprList = [];
        $scope.mayList = [];
        $scope.junList = [];
        $scope.julList = [];
        $scope.augList = [];
        $scope.sepList = [];
        $scope.octList = [];
        $scope.novList = [];
        $scope.decList = [];
        $scope.totalList = 0;
        console.log($scope.labelName);
        debugger;
        $scope.labelName = [];
        angular.forEach($scope.finalListQty, function(row, index) {
            debugger;
            $scope.labelName.push(row.supplierName);
            angular.forEach(row.lMonthRateList, function(row, index) {
                $scope.totalList += row.rate;
                if (index == 0) {
                    $scope.janList.push(row.rate);
                }
                if (index == 1) {
                    $scope.febList.push(row.rate);
                }
                if (index == 2) {
                    $scope.marList.push(row.rate);
                }
                if (index == 3) {
                    $scope.aprList.push(row.rate);
                }
                if (index == 4) {
                    $scope.mayList.push(row.rate);
                }
                if (index == 5) {
                    $scope.junList.push(row.rate);
                }
                if (index == 6) {
                    $scope.julList.push(row.rate);
                }
                if (index == 7) {
                    $scope.augList.push(row.rate);
                }
                if (index == 8) {
                    $scope.sepList.push(row.rate);
                }
                if (index == 9) {
                    $scope.octList.push(row.rate);
                }
                if (index == 10) {
                    $scope.novList.push(row.rate);
                }
                if (index == 11) {
                    $scope.decList.push(row.rate);
                }
            });

        });

        var chart = {
            type : 'column'
        };
        var title = {
            text : 'QUANTITY'
        };
        var xAxis = {

            categories : $scope.labelName,

            title : {
                text : 'Total Quantity ('+$scope.bunkerSupplied.bunkerName+ ') = ' + $scope.totalList.toFixed(2) + ' MT'
            },
            crosshair : true
        };
        var yAxis = {
            min : 0,
            title : {
                text : ''
            },
            stackLabels : {
                enabled : true,
                style : {
                    fontWeight : 'bold',
                    color : (Highcharts.theme && Highcharts.theme.textColor) || 'gray'
                }
            }
        };
        var legend = {
            align : 'right',
            x : -10,
            verticalAlign : 'top',
            y : 20,
            floating : true,
            backgroundColor : (Highcharts.theme && Highcharts.theme.background2) || 'white',
            borderColor : '#CCC',
            borderWidth : 1,
            shadow : false
        };
        /* var tooltip = {
            formatter: function () {
               return '<b>' + this.x + '</b><br/>' +
                  this.series.name + ': ' + this.y + '<br/>' +
                  'Total: ' + this.point.stackTotal;
            }
         };*/
        var tooltip = {
            headerFormat : '<span style="font-size:10px">{point.key}</span><table>',
            pointFormat : '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' + '<td style="padding:0"><b>{point.y:.1f} MT</b></td></tr>',
            footerFormat : '</table>',
            shared : true,
            useHTML : true
        };
        var plotOptions = {
            column : {
                stacking : 'normal',
                dataLabels : {
                    enabled : true,
                    color : (Highcharts.theme && Highcharts.theme.dataLabelsColor) || 'white',
                    style : {
                        textShadow : '0 2 5px black'
                    }
                }
            }
        };
        var credits = {
            enabled : false
        };
        var series = [ {
            name : 'JAN',
            data : $scope.janList
        }, {
            name : 'FEB',
            data : $scope.febList
        }, {
            name : 'MAR',
            data : $scope.marList
        }, {
            name : 'APR',
            data : $scope.aprList
        }, {
            name : 'MAY',
            data : $scope.mayList
        }, {
            name : 'JUN',
            data : $scope.junList
        }, {
            name : 'JUL',
            data : $scope.julList
        }, {
            name : 'AUG',
            data : $scope.augList
        }, {
            name : 'SEP',
            data : $scope.sepList
        }, {
            name : 'OCT',
            data : $scope.octList
        }, {
            name : 'NOV',
            data : $scope.novList
        }, {
            name : 'DEC',
            data : $scope.decList
        } ];

        var json = {};
        json.chart = chart;
        json.title = title;
        json.xAxis = xAxis;
        json.yAxis = yAxis;
        json.legend = legend;
        json.tooltip = tooltip;
        json.plotOptions = plotOptions;
        json.credits = credits;
        json.series = series;
        $('#supplierWiseQty').highcharts(json);

    };

    $scope.createSupplierWiseRateChat = function() {

        $scope.janList = [];
        $scope.febList = [];
        $scope.marList = [];
        $scope.aprList = [];
        $scope.mayList = [];
        $scope.junList = [];
        $scope.julList = [];
        $scope.augList = [];
        $scope.sepList = [];
        $scope.octList = [];
        $scope.novList = [];
        $scope.decList = [];
        $scope.totalList = 0;
        console.log($scope.labelName);
        debugger;
        $scope.labelName = [];
        angular.forEach($scope.finalListRate, function(row, index) {
            debugger;
            $scope.labelName.push(row.supplierName);
            angular.forEach(row.lMonthRateList, function(row, index) {
                $scope.totalList += row.rate;
                if (index == 0) {
                    $scope.janList.push(row.rate);
                }
                if (index == 1) {
                    $scope.febList.push(row.rate);
                }
                if (index == 2) {
                    $scope.marList.push(row.rate);
                }
                if (index == 3) {
                    $scope.aprList.push(row.rate);
                }
                if (index == 4) {
                    $scope.mayList.push(row.rate);
                }
                if (index == 5) {
                    $scope.junList.push(row.rate);
                }
                if (index == 6) {
                    $scope.julList.push(row.rate);
                }
                if (index == 7) {
                    $scope.augList.push(row.rate);
                }
                if (index == 8) {
                    $scope.sepList.push(row.rate);
                }
                if (index == 9) {
                    $scope.octList.push(row.rate);
                }
                if (index == 10) {
                    $scope.novList.push(row.rate);
                }
                if (index == 11) {
                    $scope.decList.push(row.rate);
                }
            });

        });

        var chart = {
            type : 'column'
        };
        var title = {
            text : 'VALUE ('+$scope.bunkerSupplied.bunkerName+')'
        };
        var xAxis = {

            categories : $scope.labelName,

            title : {
                text : 'Total Bunker Value ('+$scope.bunkerSupplied.bunkerName+') = USD ' + $scope.totalList.toFixed(2)
            },
            crosshair : true
        };
        var yAxis = {
            min : 0,
            title : {
                text : ''
            },
            stackLabels : {
                enabled : true,
                style : {
                    fontWeight : 'bold',
                    color : (Highcharts.theme && Highcharts.theme.textColor) || 'gray'
                }
            }
        };
        var legend = {
            align : 'right',
            x : -10,
            verticalAlign : 'top',
            y : 20,
            floating : true,
            backgroundColor : (Highcharts.theme && Highcharts.theme.background2) || 'White',
            borderColor : '#CCC',
            borderWidth : 1,
            shadow : false
        };
        /*  var tooltip = {
             formatter: function () {
                return '<b>' + this.x + '</b><br/>' +
                   this.series.name + ': ' + this.y + '<br/>' +
                   'Total: ' + this.point.stackTotal;
             }
          };*/
        var tooltip = {
            headerFormat : '<span style="font-size:10px">{point.key}</span><table>',
            pointFormat : '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' + '<td style="padding:0"><b> US$ {point.y:.1f}</b></td></tr>',
            footerFormat : '</table>',
            shared : true,
            useHTML : true
        };
        var plotOptions = {
            column : {
                stacking : 'normal',
                dataLabels : {
                    enabled : true,
                    color : (Highcharts.theme && Highcharts.theme.dataLabelsColor) || 'White',
                    style : {
                        textShadow : '0 2 5px black'
                    }
                }
            }
        };
        var credits = {
            enabled : false
        };
        var series = [ {
            name : 'JAN',
            data : $scope.janList
        }, {
            name : 'FEB',
            data : $scope.febList
        }, {
            name : 'MAR',
            data : $scope.marList
        }, {
            name : 'APR',
            data : $scope.aprList
        }, {
            name : 'MAY',
            data : $scope.mayList
        }, {
            name : 'JUN',
            data : $scope.junList
        }, {
            name : 'JUL',
            data : $scope.julList
        }, {
            name : 'AUG',
            data : $scope.augList
        }, {
            name : 'SEP',
            data : $scope.sepList
        }, {
            name : 'OCT',
            data : $scope.octList
        }, {
            name : 'NOV',
            data : $scope.novList
        }, {
            name : 'DEC',
            data : $scope.decList
        } ];

        var json = {};
        json.chart = chart;
        json.title = title;
        json.xAxis = xAxis;
        json.yAxis = yAxis;
        json.legend = legend;
        json.tooltip = tooltip;
        json.plotOptions = plotOptions;
        json.credits = credits;
        json.series = series;
        $('#supplierWiseRate').highcharts(json);

    };

    // fouth tab

    $scope.bunkerVesselReport = {
        yearId : '',
        vesselType : '',
        region : '',
        port : '',
        portIso :'',
        bunkerType : 'BT001'
    };
    $scope.bunkerVesselReport.yearId = $scope.yearList[$scope.yearList.length - 1].id;
    
	$scope.$watch('bunkerVesselReport.bunkerType', function(newValue, oldValue) {
		if (newValue != '' && newValue != null) {
			let selectedbunkerVesselReportOuter = $scope.bunkerTypeList.find(item => item.id === $scope.bunkerVesselReport.bunkerType);
			if (selectedbunkerVesselReportOuter) {
				$scope.bunkerVesselReport.bunkerName = selectedbunkerVesselReportOuter.text;
			}
		}
	});
	
    $scope.bunkerSuppliedVessels = function(bunkerVesselReport) {

        if ($scope.bunkerVesselReport.vesselType == "") {
            logger.logError("Select vessel type ..!");
        } else if ($scope.bunkerVesselReport.region == "" ) {
            logger.logError("Select vessel Region ..!");
        } else if (($scope.bunkerVesselReport.port == '' && $scope.bunkerVesselReport.portIso == '') || ($scope.bunkerVesselReport.port != '' && $scope.bunkerVesselReport.portIso != ''))  {
            logger.logError("Select either port or port iso code ..!");
        } else if ($scope.bunkerVesselReport.bunkerType == '')  {
            logger.logError("Select bunker type..!");
        }  
        else {
            $http.post('app/bunkerReport/bunkerVesselReportGraphVal', $scope.bunkerVesselReport).success(function(datas) {
                if (datas.success) {
                    debugger;
                    var finalList = datas.chartBean.lFinalList;
                    $scope.finalListQty = finalList;
                    $scope.createbunkerQtyVesselReport();
                }
            }).error(function(datas) {
                logger.logError("Error");
            });

            $http.post('app/bunkerReport/bunkerVesselFoRateGraph', $scope.bunkerVesselReport).success(function(datas) {
                if (datas.success) {
                    debugger;
                    var finalList = datas.chartBean.lFinalList;
                    $scope.finalListQty = finalList;
                    $scope.createbunkerFoRateVesselReport();
                }
            }).error(function(datas) {
                logger.logError("Error");
            });

            /*$http.post('app/bunkerReport/bunkerVesselRateGraph', $scope.bunkerVesselReport).success(function(datas) {
                if (datas.success) {
                    debugger;
                    var finalList = datas.chartBean.lFinalList;
                    $scope.finalListQty = finalList;
                    $scope.createbunkerFullRateVesselReport();
                }
            }).error(function(datas) {
                logger.logError("Error");
            });*/

            // theme

            /**
             * Dark theme for Highcharts JS
             * @author Torstein Honsi
             */

            // Load the fonts
            Highcharts.createElement('link', {
                href : 'https://fonts.googleapis.com/css?family=Unica+One',
                rel : 'stylesheet',
                type : 'text/css'
            }, null, document.getElementsByTagName('head')[0]);

            Highcharts.theme = {
                colors : [ "#2b908f", "#90ee7e", "#f45b5b", "#7798BF", "#aaeeee", "#ff0066", "#eeaaee", "#55BF3B", "#DF5353", "#7798BF", "#aaeeee" ],
                chart : {
                    backgroundColor : {
                        linearGradient : {
                            x1 : 0,
                            y1 : 0,
                            x2 : 1,
                            y2 : 1
                        },
                        stops : [ [ 0, '#2a2a2b' ], [ 1, '#3e3e40' ] ]
                    },
                    style : {
                        fontFamily : "'Unica One', sans-serif"
                    },
                    plotBorderColor : '#606063'
                },
                title : {
                    style : {
                        color : '#E0E0E3',
                        textTransform : 'uppercase',
                        fontSize : '20px'
                    }
                },
                subtitle : {
                    style : {
                        color : '#E0E0E3',
                        textTransform : 'uppercase'
                    }
                },
                xAxis : {
                    gridLineColor : '#707073',
                    labels : {
                        style : {
                            color : '#E0E0E3'
                        }
                    },
                    lineColor : '#707073',
                    minorGridLineColor : '#505053',
                    tickColor : '#707073',
                    title : {
                        style : {
                            color : '#A0A0A3'

                        }
                    }
                },
                yAxis : {
                    gridLineColor : '#707073',
                    labels : {
                        style : {
                            color : '#E0E0E3'
                        }
                    },
                    lineColor : '#707073',
                    minorGridLineColor : '#505053',
                    tickColor : '#707073',
                    tickWidth : 1,
                    title : {
                        style : {
                            color : '#A0A0A3'
                        }
                    }
                },
                tooltip : {
                    backgroundColor : 'rgba(0, 0, 0, 0.85)',
                    style : {
                        color : '#F0F0F0'
                    }
                },
                plotOptions : {
                    series : {
                        dataLabels : {
                            color : '#B0B0B3'
                        },
                        marker : {
                            lineColor : '#333'
                        }
                    },
                    boxplot : {
                        fillColor : '#505053'
                    },
                    candlestick : {
                        lineColor : 'white'
                    },
                    errorbar : {
                        color : 'white'
                    }
                },
                legend : {
                    itemStyle : {
                        color : '#E0E0E3'
                    },
                    itemHoverStyle : {
                        color : '#FFF'
                    },
                    itemHiddenStyle : {
                        color : '#606063'
                    }
                },
                credits : {
                    style : {
                        color : '#666'
                    }
                },
                labels : {
                    style : {
                        color : '#707073'
                    }
                },

                drilldown : {
                    activeAxisLabelStyle : {
                        color : '#F0F0F3'
                    },
                    activeDataLabelStyle : {
                        color : '#F0F0F3'
                    }
                },

                navigation : {
                    buttonOptions : {
                        symbolStroke : '#DDDDDD',
                        theme : {
                            fill : '#505053'
                        }
                    }
                },

                // scroll charts
                rangeSelector : {
                    buttonTheme : {
                        fill : '#505053',
                        stroke : '#000000',
                        style : {
                            color : '#CCC'
                        },
                        states : {
                            hover : {
                                fill : '#707073',
                                stroke : '#000000',
                                style : {
                                    color : 'white'
                                }
                            },
                            select : {
                                fill : '#000003',
                                stroke : '#000000',
                                style : {
                                    color : 'white'
                                }
                            }
                        }
                    },
                    inputBoxBorderColor : '#505053',
                    inputStyle : {
                        backgroundColor : '#333',
                        color : 'silver'
                    },
                    labelStyle : {
                        color : 'silver'
                    }
                },

                navigator : {
                    handles : {
                        backgroundColor : '#666',
                        borderColor : '#AAA'
                    },
                    outlineColor : '#CCC',
                    maskFill : 'rgba(255,255,255,0.1)',
                    series : {
                        color : '#7798BF',
                        lineColor : '#A6C7ED'
                    },
                    xAxis : {
                        gridLineColor : '#505053'
                    }
                },

                scrollbar : {
                    barBackgroundColor : '#808083',
                    barBorderColor : '#808083',
                    buttonArrowColor : '#CCC',
                    buttonBackgroundColor : '#606063',
                    buttonBorderColor : '#606063',
                    rifleColor : '#FFF',
                    trackBackgroundColor : '#404043',
                    trackBorderColor : '#404043'
                },

                // special colors for some of the
                legendBackgroundColor : 'rgba(0, 0, 0, 0.5)',
                background2 : '#505053',
                dataLabelsColor : '#B0B0B3',
                textColor : '#C0C0C0',
                contrastTextColor : '#F0F0F3',
                maskColor : 'rgba(255,255,255,0.3)'
            };

            // Apply the theme
            Highcharts.setOptions(Highcharts.theme);

        }
    }

    $scope.createbunkerQtyVesselReport = function() {

        $scope.janList = [];
        $scope.febList = [];
        $scope.marList = [];
        $scope.aprList = [];
        $scope.mayList = [];
        $scope.junList = [];
        $scope.julList = [];
        $scope.augList = [];
        $scope.sepList = [];
        $scope.octList = [];
        $scope.novList = [];
        $scope.decList = [];
        $scope.totalList = 0;
        console.log($scope.labelName);
        debugger;
        $scope.labelName = [];
        angular.forEach($scope.finalListQty, function(row, index) {
            debugger;
            console.log(row.vesselName);
            $scope.labelName.push(row.vesselName);
            angular.forEach(row.lMonthRateList, function(row, index) {
                $scope.totalList += row.rate;
                if (index == 0) {
                    $scope.janList.push(row.rate);
                }
                if (index == 1) {
                    $scope.febList.push(row.rate);
                }
                if (index == 2) {
                    $scope.marList.push(row.rate);
                }
                if (index == 3) {
                    $scope.aprList.push(row.rate);
                }
                if (index == 4) {
                    $scope.mayList.push(row.rate);
                }
                if (index == 5) {
                    $scope.junList.push(row.rate);
                }
                if (index == 6) {
                    $scope.julList.push(row.rate);
                }
                if (index == 7) {
                    $scope.augList.push(row.rate);
                }
                if (index == 8) {
                    $scope.sepList.push(row.rate);
                }
                if (index == 9) {
                    $scope.octList.push(row.rate);
                }
                if (index == 10) {
                    $scope.novList.push(row.rate);
                }
                if (index == 11) {
                    $scope.decList.push(row.rate);
                }
            });

        });

        var chart = {
            type : 'column'
        };
        var title = {
            text : 'QUANTITY - '+ $scope.bunkerVesselReport.bunkerName
        };
        var xAxis = {

            categories : $scope.labelName,

            title : {
                text : 'Total Quantity - ' + $scope.totalList.toFixed(2)
            },
            crosshair : true
        };
        var yAxis = {
            min : 0,
            title : {
                text : ''
            },
            stackLabels : {
                enabled : true,
                style : {
                    fontWeight : 'bold',
                    color : (Highcharts.theme && Highcharts.theme.textColor) || 'gray'
                }
            }
        };
        var legend = {
            align : 'right',
            x : -10,
            verticalAlign : 'top',
            y : 20,
            floating : true,
            backgroundColor : (Highcharts.theme && Highcharts.theme.background2) || 'White',
            borderColor : '#CCC',
            borderWidth : 1,
            shadow : false
        };
        /*  var tooltip = {
             formatter: function () {
                return '<b>' + this.x + '</b><br/>' +
                   this.series.name + ': ' + this.y + '<br/>' +
                   'Total: ' + this.point.stackTotal;
             }
          };*/
        var tooltip = {
            headerFormat : '<span style="font-size:10px">{point.key}</span><table>',
            pointFormat : '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' + '<td style="padding:0"><b> {point.y:.1f} MT</b></td></tr>',
            footerFormat : '</table>',
            shared : true,
            useHTML : true
        };
        var plotOptions = {
            column : {
                stacking : 'normal',
                dataLabels : {
                    enabled : true,
                    color : (Highcharts.theme && Highcharts.theme.dataLabelsColor) || 'White',
                    style : {
                        textShadow : '0 2 5px black'
                    }
                }
            }
        };
        var credits = {
            enabled : false
        };
        var series = [ {
            name : 'JAN',
            data : $scope.janList
        }, {
            name : 'FEB',
            data : $scope.febList
        }, {
            name : 'MAR',
            data : $scope.marList
        }, {
            name : 'APR',
            data : $scope.aprList
        }, {
            name : 'MAY',
            data : $scope.mayList
        }, {
            name : 'JUN',
            data : $scope.junList
        }, {
            name : 'JUL',
            data : $scope.julList
        }, {
            name : 'AUG',
            data : $scope.augList
        }, {
            name : 'SEP',
            data : $scope.sepList
        }, {
            name : 'OCT',
            data : $scope.octList
        }, {
            name : 'NOV',
            data : $scope.novList
        }, {
            name : 'DEC',
            data : $scope.decList
        } ];

        var json = {};
        json.chart = chart;
        json.title = title;
        json.xAxis = xAxis;
        json.yAxis = yAxis;
        json.legend = legend;
        json.tooltip = tooltip;
        json.plotOptions = plotOptions;
        json.credits = credits;
        json.series = series;
        $('#vesselWiseFoQty').highcharts(json);

    };

    $scope.createbunkerFoRateVesselReport = function() {

        $scope.janList = [];
        $scope.febList = [];
        $scope.marList = [];
        $scope.aprList = [];
        $scope.mayList = [];
        $scope.junList = [];
        $scope.julList = [];
        $scope.augList = [];
        $scope.sepList = [];
        $scope.octList = [];
        $scope.novList = [];
        $scope.decList = [];
        $scope.totalList = 0;
        console.log($scope.labelName);
        debugger;
        $scope.labelName = [];
        angular.forEach($scope.finalListQty, function(row, index) {
            debugger;
            console.log(row.vesselName);
            $scope.labelName.push(row.vesselName);
            angular.forEach(row.lMonthRateList, function(row, index) {
                $scope.totalList += row.rate;
                if (index == 0) {
                    $scope.janList.push(row.rate);
                }
                if (index == 1) {
                    $scope.febList.push(row.rate);
                }
                if (index == 2) {
                    $scope.marList.push(row.rate);
                }
                if (index == 3) {
                    $scope.aprList.push(row.rate);
                }
                if (index == 4) {
                    $scope.mayList.push(row.rate);
                }
                if (index == 5) {
                    $scope.junList.push(row.rate);
                }
                if (index == 6) {
                    $scope.julList.push(row.rate);
                }
                if (index == 7) {
                    $scope.augList.push(row.rate);
                }
                if (index == 8) {
                    $scope.sepList.push(row.rate);
                }
                if (index == 9) {
                    $scope.octList.push(row.rate);
                }
                if (index == 10) {
                    $scope.novList.push(row.rate);
                }
                if (index == 11) {
                    $scope.decList.push(row.rate);
                }
            });

        });

        var chart = {
            type : 'column'
        };
        var title = {
            text : 'VALUE - ' +$scope.bunkerVesselReport.bunkerName
        };
        var xAxis = {

            categories : $scope.labelName,

            title : {
                text : 'Total VALUE - ' + $scope.totalList.toFixed(2)
            },
            crosshair : true
        };
        var yAxis = {
            min : 0,
            title : {
                text : ''
            },
            stackLabels : {
                enabled : true,
                style : {
                    fontWeight : 'bold',
                    color : (Highcharts.theme && Highcharts.theme.textColor) || 'gray'
                }
            }
        };
        var legend = {
            align : 'right',
            x : -10,
            verticalAlign : 'top',
            y : 20,
            floating : true,
            backgroundColor : (Highcharts.theme && Highcharts.theme.background2) || 'White',
            borderColor : '#CCC',
            borderWidth : 1,
            shadow : false
        };
        /*  var tooltip = {
             formatter: function () {
                return '<b>' + this.x + '</b><br/>' +
                   this.series.name + ': ' + this.y + '<br/>' +
                   'Total: ' + this.point.stackTotal;
             }
          };*/
        var tooltip = {
            headerFormat : '<span style="font-size:10px">{point.key}</span><table>',
            pointFormat : '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' + '<td style="padding:0"><b>$ {point.y:.1f} </b></td></tr>',
            footerFormat : '</table>',
            shared : true,
            useHTML : true
        };
        var plotOptions = {
            column : {
                stacking : 'normal',
                dataLabels : {
                    enabled : true,
                    color : (Highcharts.theme && Highcharts.theme.dataLabelsColor) || 'RED',
                    style : {
                        textShadow : '3 2 5px black'
                    }
                }
            }
        };
        var credits = {
            enabled : false
        };
        var series = [ {
            name : 'JAN',
            data : $scope.janList
        }, {
            name : 'FEB',
            data : $scope.febList
        }, {
            name : 'MAR',
            data : $scope.marList
        }, {
            name : 'APR',
            data : $scope.aprList
        }, {
            name : 'MAY',
            data : $scope.mayList
        }, {
            name : 'JUN',
            data : $scope.junList
        }, {
            name : 'JUL',
            data : $scope.julList
        }, {
            name : 'AUG',
            data : $scope.augList
        }, {
            name : 'SEP',
            data : $scope.sepList
        }, {
            name : 'OCT',
            data : $scope.octList
        }, {
            name : 'NOV',
            data : $scope.novList
        }, {
            name : 'DEC',
            data : $scope.decList
        } ];

        var json = {};
        json.chart = chart;
        json.title = title;
        json.xAxis = xAxis;
        json.yAxis = yAxis;
        json.legend = legend;
        json.tooltip = tooltip;
        json.plotOptions = plotOptions;
        json.credits = credits;
        json.series = series;
        $('#vesselWiseFoRate').highcharts(json);

    };

    $scope.createbunkerFullRateVesselReport = function() {

        $scope.janList = [];
        $scope.febList = [];
        $scope.marList = [];
        $scope.aprList = [];
        $scope.mayList = [];
        $scope.junList = [];
        $scope.julList = [];
        $scope.augList = [];
        $scope.sepList = [];
        $scope.octList = [];
        $scope.novList = [];
        $scope.decList = [];
        $scope.totalList = 0;
        console.log($scope.labelName);
        debugger;
        $scope.labelName = [];
        angular.forEach($scope.finalListQty, function(row, index) {
            debugger;
            console.log(row.vesselName);
            $scope.labelName.push(row.vesselName);
            angular.forEach(row.lMonthRateList, function(row, index) {
                $scope.totalList += row.rate;
                if (index == 0) {
                    $scope.janList.push(row.rate);
                }
                if (index == 1) {
                    $scope.febList.push(row.rate);
                }
                if (index == 2) {
                    $scope.marList.push(row.rate);
                }
                if (index == 3) {
                    $scope.aprList.push(row.rate);
                }
                if (index == 4) {
                    $scope.mayList.push(row.rate);
                }
                if (index == 5) {
                    $scope.junList.push(row.rate);
                }
                if (index == 6) {
                    $scope.julList.push(row.rate);
                }
                if (index == 7) {
                    $scope.augList.push(row.rate);
                }
                if (index == 8) {
                    $scope.sepList.push(row.rate);
                }
                if (index == 9) {
                    $scope.octList.push(row.rate);
                }
                if (index == 10) {
                    $scope.novList.push(row.rate);
                }
                if (index == 11) {
                    $scope.decList.push(row.rate);
                }
            });

        });

        var chart = {
            type : 'column'
        };
        var title = {
            text : 'VALUE (All bunker grade)'
        };
        var xAxis = {

            categories : $scope.labelName,

            title : {
                text : 'Total Rate ' + $scope.totalList.toFixed(2)
            },
            crosshair : true
        };
        var yAxis = {
            min : 0,
            title : {
                text : ''
            },
            stackLabels : {
                enabled : true,
                style : {
                    fontWeight : 'bold',
                    color : (Highcharts.theme && Highcharts.theme.textColor) || 'gray'
                }
            }
        };
        var legend = {
            align : 'right',
            x : -10,
            verticalAlign : 'top',
            y : 20,
            floating : true,
            backgroundColor : (Highcharts.theme && Highcharts.theme.background2) || 'White',
            borderColor : '#CCC',
            borderWidth : 1,
            shadow : false
        };
        /*  var tooltip = {
             formatter: function () {
                return '<b>' + this.x + '</b><br/>' +
                   this.series.name + ': ' + this.y + '<br/>' +
                   'Total: ' + this.point.stackTotal;
             }
          };*/
        var tooltip = {
            headerFormat : '<span style="font-size:10px">{point.key}</span><table>',
            pointFormat : '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' + '<td style="padding:0"><b>$ {point.y:.1f} </b></td></tr>',
            footerFormat : '</table>',
            shared : true,
            useHTML : true
        };
        var plotOptions = {
            column : {
                stacking : 'normal',
                dataLabels : {
                    enabled : true,
                    color : (Highcharts.theme && Highcharts.theme.dataLabelsColor) || 'RED',
                    style : {
                        textShadow : '2 2 5px black'
                    }
                }
            }
        };
        var credits = {
            enabled : false
        };
        var series = [ {
            name : 'JAN',
            data : $scope.janList
        }, {
            name : 'FEB',
            data : $scope.febList
        }, {
            name : 'MAR',
            data : $scope.marList
        }, {
            name : 'APR',
            data : $scope.aprList
        }, {
            name : 'MAY',
            data : $scope.mayList
        }, {
            name : 'JUN',
            data : $scope.junList
        }, {
            name : 'JUL',
            data : $scope.julList
        }, {
            name : 'AUG',
            data : $scope.augList
        }, {
            name : 'SEP',
            data : $scope.sepList
        }, {
            name : 'OCT',
            data : $scope.octList
        }, {
            name : 'NOV',
            data : $scope.novList
        }, {
            name : 'DEC',
            data : $scope.decList
        } ];

        var json = {};
        json.chart = chart;
        json.title = title;
        json.xAxis = xAxis;
        json.yAxis = yAxis;
        json.legend = legend;
        json.tooltip = tooltip;
        json.plotOptions = plotOptions;
        json.credits = credits;
        json.series = series;
        $('#vesselWiseRate').highcharts(json);

    };
    
    
    $scope.bunkerConsumption = {
            vesselId : '',
            labelName : '',
            validFrom :'',
            validTo : ''
        };
 $scope.getDropdownvalue = function() {
        
        //Get Vessel dropDown
        var formCode = $('#form_code_id').val();
        var url = 'voyageCosting/vessel?formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
            $scope.vesselList = data.vesselList;
        });

    };
    
    $scope.getDropdownvalue();    
    
    $scope.clearData=function(obj){
        if(obj=='VESSEL'){
            $scope.voyageCosting.vesselId='';
            $('#vesselId .selectivityId').click();
        }
    }
    
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate : "01/01/2015"
    })
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate : "01/01/2015"
    })
    
     $scope.fetchbunkerConsumtion = function(bunkerConsumption) {
        debugger;
        $scope.bunkerConsumption.vesselId = bunkerConsumption.vesselId;
        $scope.bunkerConsumption.validFrom = $("#validFrom").val();
        $scope.bunkerConsumption.validTo = $("#validTo").val();
        
        
        if ($scope.bunkerConsumption.vesselId == '')  {
            logger.logError("Select Vessel ..!");
        }  else if($scope.bunkerConsumption.validFrom == ''){
            logger.logError("Select From Date ..!");
        } else if($scope.bunkerConsumption.validTo == ''){
            logger.logError("Select To Date ..!");
        }
        else{
            $http.post('app/bunkerReport/getBunkerConsumptionValues', $scope.bunkerConsumption).success(function(datas) {

                $scope.labelName = datas.chartBean.chartLabel;
                $scope.ssfFixed = datas.chartBean.chartMeasures;
                $scope.platts = datas.chartBean.secChartMeasures;
                $scope.diff = datas.chartBean.thirdChartMeasures;

                var title = {
                    text : 'FO Bunker Rate'
                };

                var subtitle = {
                    text : [ $scope.bunkerRateReport.port ] + ' MARSALINER Fixed v/s Platts rate ' + [ $scope.bunkerRateReport.yearId ]
                };
                var xAxis = {
                    categories : [ 'Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec' ],
                    crosshair : true
                };
                var yAxis = {
                    title : {
                        text : ' '
                    }
                };

                var tooltip = {
                    headerFormat : '<span style="font-size:10px">{point.key}</span><table>',
                    pointFormat : '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' + '<td style="padding:0"><b> US$ {point.y:.1f}</b></td></tr>',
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
                    name : 'MARSALINER Fixed',
                    data : $scope.ssfFixed
                }, {
                    name : 'Platts',
                    data : $scope.platts
                } ];
                var json = {};
                json.title = title;
                json.subtitle = subtitle;
                json.xAxis = xAxis;
                json.yAxis = yAxis;
                json.series = series;
                json.credits = credits;
                json.tooltip = tooltip;
                json.plotOptions = plotOptions;
                $('#bunkerRate').highcharts(json);

            }).error(function(datas) {
                logger.logError("Error");
            });

        } 
          
    }

});
