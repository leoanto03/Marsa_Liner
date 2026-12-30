'use strict';
app.controller('tdrOnCompletionCtrl',  function($scope,toaster, $rootScope, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService) {
    $scope.portISOflag = false;
    $scope.portflag = true
    $("#speedometer").hide();
    $('#trdCompletionStats').hide();
    $("#container").hide();
    $('#tdrMonthWiseChart').hide();
    $scope.weekList = [ {
        id : '01',
        text : '01'
    }, {
        id : '02',
        text : '02'
    }, {
        id : '03',
        text : '03'
    } ];
    
    $scope.optionList = [ {
        id : 'Port',
        text : 'Port'
    }, {
        id : 'Sector',
        text : 'Sector'
    }, {
        id : 'Time Frame',
        text : 'Time Frame'
    } ];
    
     
     $scope.typeList = [ {
        id : 'A',
        text : 'All'
    }, {
        id : 'S',
        text : 'Own Vessel'
    }, {
        id : 'T',
        text : 'Third Party'
    } ];
    
    $scope.speed  = 0;
    $scope.weeklybill = {
            fromDate : '',
            toDate :'',
            sector  :'',
            port : '' ,
            portOption:'port',
            vesselType:'A'
    };
 
 
  $scope.polList = [];
    
    $scope.sector = function(){
    $http.get('app/commonUtility/getSector').success(function(datas) {
        $scope.serviceList=[];
        $scope.serviceList = datas.commonUtilityBean;
    
    });
    }
    $scope.sector(); 
    
    $scope.$watch('weeklybill.sector', function(newValue, oldValue) {
        if(newValue != undefined && newValue != ''){
            $scope.weeklybill.port = '';
        $http.get('app/dashboard/getPortbySector?sector='+newValue).success(function(datas) {
            $scope.portList = datas;
        });
        }
       else{
            $scope.weeklybill.port = '';
            $scope.portlistfun();
            
        }
    });
    
    $scope.portISOList = [];
    $http.get('app/commonUtility/getPortISO_portList').success(function(datas) {
        $scope.portISOList = datas;
    }).error(function(datas) {
    });
      
    $scope.showPortField =function(value){
         if(value == 'port'){
            $scope.portflag = true;
            $scope.portISOflag = false;
            $scope.speed = 0;
            $scope.weeklybill.port = '';
            $scope.weeklybill.sector = '';
            $scope.portlistfun() ;
            $scope.speedometer();
        }else{
            $scope.portISOflag = true;
            $scope.portflag = false;
            $scope.weeklybill.sector = '';
            $scope.weeklybill.port = '';
            $scope.speed = 0;
            $scope.portlistfun() ;
            $scope.speedometer();
        }
    }
    
    $scope.formreset = function(){
        $scope.weeklybill = {
                fromDate : '',
                toDate :'',
                sector  :'', 
                port:'',
                portOption:''
         };
        $scope.speed = 0;
        $scope.portlistfun() ;
        $scope.speedometer();
        
      
        
    }
    
    
    $scope.portlistfun = function(){
        $http.get('app/Quotation/getPort').success(function(datas) {
            $scope.portList = datas.lQuotationBean;
        }).error(function(data) {

        });
        }
    $scope.portlistfun();

    
    $scope.exportfile = function(weeklybill) {
        var option= $scope.weeklybill.portOption;
        var port= $scope.weeklybill.port;
        var sector= $scope.weeklybill.sector;
        var fromDate= $scope.weeklybill.fromDate;
        var toDate= $scope.weeklybill.toDate;
        console.log(weeklybill);
       if ( fromDate != '' && fromDate != null && fromDate != undefined && toDate != '' && toDate != null && toDate != undefined) {
           if ( option != null && option != '') {
               var url='app/dashboard/generateExcel?option='+option+'&port='+port+'&sector='+sector+'&fromDate='+fromDate+'&toDate='+toDate+'&vslType='+$scope.weeklybill.vesselType;

       $http.post(url).success(function(response) {

           if (response) {
               ;
               $("#ExportAnalysisid").bind('click', function() {
               });
               $('#ExportAnalysisid').simulateClick('click');
               logger.logSuccess("Exported successfully!");
           } else {
               logger.logError("Failed to export");
           }

       }).error(function(result) {
           logger.logError("Error Please Try Again");
       });
       } else {
               logger.logError("Please choose the Port Options");
           }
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
    
    $scope.onFilter=function(weeklybill){
        var option= $scope.weeklybill.portOption;
        var port= $scope.weeklybill.port;
        var sector= $scope.weeklybill.sector;
        var fromDate= $scope.weeklybill.fromDate;
        var toDate= $scope.weeklybill.toDate;
        
        if(fromDate != "" && toDate != ""){
            if ( option != null && option != '') {
            var url='app/dashboard/getSpeedoData?option='+option+'&port='+port+'&sector='+sector+'&fromDate='+fromDate+'&toDate='+toDate+'&vslType='+$scope.weeklybill.vesselType;
            $http.get(url).success(function(datas){
                console.log(datas);
                if (datas.speed === null || datas.speed === undefined || datas.speed.length === 0) { 
                        $scope.speed = 0;
                        $("#speedometer").show();
                        $('#trdCompletionStats').show();
                        $("#container").hide();
                        $('#tdrMonthWiseChart').hide();
                        $scope.speedometer();  
                    }else{
	 						$scope.speed = datas.speed; 
                            $("#speedometer").show();
                            $('#trdCompletionStats').show();
                            $("#container").hide();
                            $('#tdrMonthWiseChart').hide();
                            $scope.speedometer();
					} 
                    
//                    else{
//                        if (datas.speed[0].speed === null || datas.speed[0].speed === undefined) { 
//                            $scope.speed = 0;
//                            $("#speedometer").show();
//                            $("#container").hide();
//                            $scope.speedometer();  
//                        }else{
////                            $scope.speed = datas.speed[0].speed;
//                            $scope.speed = datas.speed; 
//                            $("#speedometer").show();
//                            $("#container").hide();
//                            $scope.speedometer();
//                        } 
//                    } 
                   
            }).error(function(datas){
                logger.logError("Error");
            });
            
            
				// Getting Piechart data
				// 4.
				var pieChartUrl = 'app/dashboard/getDgPieforTdrCompletion?fromDate=' + fromDate + '&toDate=' + toDate + '&sector=' + sector + '&port=' + port + '&option=' + option + '&vslType='+$scope.weeklybill.vesselType;
				$http.get(pieChartUrl).success(function(result) {

					$scope.tdrCompletionList = result.tdrCompletionStats;
					// Show chart on this method executed
					$scope.showTdrCompletionChart();

				}).error(function(datas) {
					logger.logError("Error");
				});
				
            }else{
                logger.logError("Please choose the Port Options");  
            }
         } else{
             logger.logError("Please select the date filters");
         }
    };
    
    
    $scope.tdrWorstPerformer = function(weeklybill){ 
       var option= $scope.weeklybill.portOption;
        var port= $scope.weeklybill.port;
        var sector= $scope.weeklybill.sector;
        var fromDate= $scope.weeklybill.fromDate;
        var toDate= $scope.weeklybill.toDate;
      $scope.worstPerfomers = [];
      if ( fromDate != '' && fromDate != null && fromDate != undefined && toDate != '' && toDate != null && toDate != undefined) {
              var url='app/dashboard/getTdrWorstPerData?option='+option+'&port='+port+'&sector='+sector+'&fromDate='+fromDate+'&toDate='+toDate+'&vslType='+$scope.weeklybill.vesselType

     $http.post(url).success(function(response) { 
              $scope.worstPerfomers = response;  
              $("#speedometer").hide();
              $('#trdCompletionStats').hide();
              $('#tdrMonthWiseChart').hide();
              $("#container").show();
              $scope.worstPerformersChart(); 
     }).error(function(result) {
         logger.logError("Error Please Try Again");
     }); 
         } else {
             logger.logError("Please select the date filters");
         }  
     
    }
    
    $scope.tdrWorstPerformerPortWise = function(weeklybill){ 
       var option= $scope.weeklybill.portOption;
        var port= $scope.weeklybill.port;
        var sector= $scope.weeklybill.sector;
        var fromDate= $scope.weeklybill.fromDate;
        var toDate= $scope.weeklybill.toDate;
      $scope.worstPerfomers = [];
      if ( fromDate != '' && fromDate != null && fromDate != undefined && toDate != '' && toDate != null && toDate != undefined) {
              var url='app/dashboard/getTdrWorstChartPortwise?option='+option+'&port='+port+'&sector='+sector+'&fromDate='+fromDate+'&toDate='+toDate+'&vslType='+$scope.weeklybill.vesselType

     $http.post(url).success(function(response) { 
              $scope.worstPerfomers = response;  
              $("#speedometer").hide();
              $('#trdCompletionStats').hide();
              $('#tdrMonthWiseChart').hide();
              $("#container").show();
              $scope.worstPerformersChartPortwise(); 
     }).error(function(result) {
         logger.logError("Error Please Try Again");
     }); 
         } else {
             logger.logError("Please select the date filters");
         }  
     
    }

	// worst performers user wise
	$scope.tdrWorstPerformerUserWise = function(weeklybill) {
		var option = $scope.weeklybill.portOption;
		var port = $scope.weeklybill.port;
		var sector = $scope.weeklybill.sector;
		var fromDate = $scope.weeklybill.fromDate;
		var toDate = $scope.weeklybill.toDate;
		$scope.worstPerfomers = [];
		if (fromDate != '' && fromDate != null && fromDate != undefined && toDate != '' && toDate != null && toDate != undefined) {
			// var url = 'app/dashboard/getTdrWorstChartPortwise?option=' + option + '&port=' + port + '&sector=' + sector + '&fromDate=' + fromDate + '&toDate=' + toDate + '&vslType=' + $scope.weeklybill.vesselType
		    var url = 'app/dashboard/getTdrWorstChartUserwise?option=' + option + '&port=' + port + '&sector=' + sector + '&fromDate=' + fromDate + '&toDate=' + toDate + '&vslType=' + $scope.weeklybill.vesselType

			$http.post(url).success(function(response) {
				$scope.worstPerfomers = response;
				$("#speedometer").hide();
				$('#trdCompletionStats').hide();
				$('#tdrMonthWiseChart').hide();
				$("#container").show();
				$scope.worstPerformersChartUserwise();
				//$scope.worstPerformersChartUserwise();
			}).error(function(result) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please select the date filters");
		}

	}
    
    // worst performers voyage~port wise
    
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
             text: '<b>Top 10 TDR Worst Performers</b>',
             align: 'center'
         }, 
         /*subtitle: {
             text: $scope.title,
             align: 'center'
         }, */
         xAxis: {
             type: 'category',
             title: {
                 text: 'Voyage ~ Port',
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
             } ,
             enableMouseTracking: true
         }]
     });
}


// worst performers port wise
 $scope.worstPerformersChartPortwise = function() {
         var Data = [];
         for (var i = 0; i < $scope.worstPerfomers.length; i++) {
             Data.push([$scope.worstPerfomers[i].voyage, parseFloat($scope.worstPerfomers[i].days)]); 
         }    
      Highcharts.chart('container', {
         chart: {
             type: 'column'
         },
         title: {
             text: '<b>Top 10 TDR Worst Performers</b>',
             align: 'center'
         }, 
         /*subtitle: {
             text: $scope.title,
             align: 'center'
         }, */
         xAxis: {
             type: 'category',
             title: {
                 text: 'Port',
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
             } ,
             enableMouseTracking: true
         }]
     });
}


	// worst performers User wise
	$scope.worstPerformersChartUserwise = function() {
		var Data = [];
		for (var i = 0; i < $scope.worstPerfomers.length; i++) {
			Data.push([$scope.worstPerfomers[i].person, parseFloat($scope.worstPerfomers[i].percentage)]);
		}
		Highcharts.chart('container', {
			chart: {
				type: 'column'
			},
			title: {
				text: '<b>Top 10 TDR Worst Performers</b>',
				align: 'center'
			},
			/*subtitle: {
				text: $scope.title,
				align: 'center'
			}, */
			xAxis: {
				type: 'category',
				title: {
					text: 'UserS',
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
				max: 100,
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
    
      
     $scope.speedometer = function(){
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
            text: 'TDR On Time Completion'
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
                format: 'TDR On Time Completion - {y}%',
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
     $scope.speedometer();
     
     
     // ----------- Added code for speedometer ----------------
     
     
	// 1. 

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
	$scope.tdrCompletionList = [];

     
     
    
	// 5.
	$scope.showTdrCompletionChart = function() {


		// Build the chart
		Highcharts.chart('trdCompletionStats', {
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
				text: '<b>TDR Completion Stats</b>',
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
				data: $scope.tdrCompletionList,
			}]

		});

	}
	
	
	// ----------- ADDED MONTH WISE TDR CHART =================
	
	$scope.tdrMonthWise = function(weeklybill) {
		var option = $scope.weeklybill.portOption;
		var port = $scope.weeklybill.port;
		var sector = $scope.weeklybill.sector;
		var fromDate = $scope.weeklybill.fromDate;
		var toDate = $scope.weeklybill.toDate;
		$scope.worstPerfomers = [];
		if (fromDate != '' && fromDate != null && fromDate != undefined && toDate != '' && toDate != null && toDate != undefined) {
			var url = 'app/dashboard/getTdrOnMonthWise?option=' + option + '&port=' + port + '&sector=' + sector + '&fromDate=' + fromDate + '&toDate=' + toDate + '&vslType=' + $scope.weeklybill.vesselType

			$http.post(url).success(function(response) {
				$scope.worstPerfomers = response;
				$("#speedometer").hide();
				$('#trdCompletionStats').hide();
				$("#container").hide();
				$('#tdrMonthWiseChart').show();
				$scope.worstPerformersMonthWise();
			}).error(function(result) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please select the date filters");
		}

	}
	
	
		// worst performers User wise
	$scope.worstPerformersMonthWise = function() {
		var Data = [];
		let month = ["Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"];
		for (var i = 0; i < $scope.worstPerfomers.length; i++) {
			let m = $scope.worstPerfomers[i].month;
			let y = $scope.worstPerfomers[i].year;
			Data.push([month[m - 1] + '-' + y, parseFloat($scope.worstPerfomers[i].percentage)]);
		}
		Highcharts.chart('tdrMonthWiseChart', {
		    chart: {
		        type: 'spline'
		    },
		    title: {
		        text: 'TDR Performance Monthly wise'
		    },
		    xAxis: {
		        type : 'category',
		        accessibility: {
		            description: 'TDR on time Percentage'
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
		        name: 'TDR On time Percentage',
		        marker: {
		            symbol: 'square'
		        },
		        data: Data
		
		    }]
		});

	}
});
