app.controller('kpiDashboardCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,$timeout,validationService, toaster) {
    
    $scope.itemsByPage = 150;
    
    $scope.vesselPerf={
			bunkerPort:'',
            fromDate : '',
            toDate : '',
            waitingfromDate:'',
            waitingtoDate:'',
            prodfromDate:'',
            prodtoDate:'',
            bunkerfromDate:'',
            bunkertoDate:'',
            objSectorCodes : [],
            waitingobjSectorCodes:[],
            prodobjSectorCodes:[],
            bunkerobjSectorCodes:[],
            miscobjSectorCodes:[],
            portobjSectorCodes:[],
            charterobjSectorCodes:[],
            service:'',
            waitingService:'',
            prodService:'',
            bunkerService:'',
            charterService:'',
            portService:'',
            miscService:'',
            
            charterfromDate:'',
			chartertoDate:'',
			portfromDate:'',
			porttoDate:'' ,
			miscfromDate:'',
			misctoDate:'', 
	        charterHire:'' ,  
			portCost:'',
			miscCost:'',
			monthd:'',
			
			bunkerVessel:'',
			bunkerVoyage:'',			
			charterVessel:'',
			charterVoyage:'',
			portVessel:'',
			portVoyage:'',
			miscVessel:'',
			miscVoyage:''
			
			    }
    
    $scope.vesselList = [];
    $scope.voaygeList = [];
    $scope.rowCollection = [];
    $scope.chartData = [];
    $scope.serviceList=[];
    $scope.port=[];
    $scope.waitingTime=[];
    $scope.idleBerth=[];
    $scope.idlePostTime=[];
    $scope.idleUnBerth=[];
    $scope.terminalProd=[];
    $scope.berthProd=[];
    $scope.totLoad=[];
    $scope.totDischarge=[];
    $scope.loadtotal20=[];
    $scope.bmph=[];
    $scope.cmph=[];
    $scope.loadtotal40=[];
    $scope.dischargetotal20=[];
    $scope.dischargetotal40=[];
    $scope.berthingDelay=[];
    $scope.shiftingDelay=[];
    $scope.sectorValues = [];
    $scope.portStay = [];
    $scope.berthStay = [];
    $scope.totalMoves = [];
    $scope.loadteus = [];
    $scope.dischargeteus = [];
    $scope.totalTeus = [];
    $scope.loadtonnage = [];
    $scope.disctonnage = [];
   
    $scope.title = "";
    
    $scope.date = [];
    $scope.lowSulphur = [];
    $scope.highSulphur= [];
    $scope.mgoSulphur= [];
    $scope.mgoHighSulphur= [];
    $scope.mopsSulphur= [];
    
    
    $scope.bunkerMonth =[];
    
    $scope.orderAscending1 = true;
    $scope.orderAscending2 = true;
    $scope.orderAscending3 = true;
    $scope.orderAscending4 = true;
    $scope.orderAscending5 = true;
    $scope.orderAscending6 = true;
    
    $("#toggle1").hide(); 
    $("#toggle2").hide();
    $("#toggle3").hide();
    $("#toggle4").hide();
    $("#bunkerBack").hide();
	$("#bunkerCostBack").hide();
    $("#charterBack").hide();
    $("#portCostBack").hide();
    $("#miscCostBack").hide();
    $("#toggle5").hide();
    $("#toggle6").hide();
    
    
    $("#container1").hide();
    $("#waitingTime").hide();
    $("#productivty").hide();
    $("#bunker").hide();
    $("#bunkerCost").hide();
    $("#charter").hide();
    $("#portCost").hide();
    $("#miscCost").hide();
    
     
    
    $scope.xAxis = "";
    
    $scope.berthDelayPort = [];
    $scope.prodPort = [];
    $scope.sailingPort = [];
    $scope.idlePort = [];
    $scope.portStayPort = [];
    $scope.berthStayPort = [];
    $scope.teusPort = [];
    $scope.bunkerData = [];
    $scope.bunValue = [];
    $scope.bunMonth = [];
    $scope.charterMonth =[];
    $scope.charter = [];
    $scope.miscMonth =[];
    $scope.miscCostValue = [];
    
    
    $scope.berthDelayDrilldown = [];
    $scope.productivityDrilldown = [];
    $scope.sailingDrilldown = [];
    $scope.idleTimeDrilldown = [];
    $scope.portStayDrilldown = [];
    $scope.berthStayDrilldown = [];
    $scope.teusDrilldown = [];
    $scope.bunkerDataDrill  = [];
	$scope.bunkerTypeList = [
		{ id: 'BUNKER_CONSUMPTION', text: 'Bunker Consumption'},
		{ id: 'BUNKER_COST', text: 'Bunker Cost'}
	];
	$scope.bunkerType = '';
	
    $scope.dropDownList=function(){
        $http.post('app/operations/arrivalreport/vesselList').success(function(arrivalReportResultBean) {
            $scope.vesselList = arrivalReportResultBean.vesselList;
            $scope.optrList = arrivalReportResultBean.vslOptrList;
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
        
        
    };
    
    $scope.dropDownList();
    
    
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
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    
    $timeout(function() {
        $("#toDate").datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    
    $scope.vesselPerf.fromDate = today;  
    $scope.vesselPerf.toDate = today; 
    
    
    $timeout(function() {
        $("#waitingfromDate").datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    
    $timeout(function() {
        $("#waitingtoDate").datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    
    $scope.vesselPerf.waitingfromDate = today;  
    $scope.vesselPerf.waitingtoDate = today;
    
     
    
    $timeout(function() {
        $("#bunkerfromDate").datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    
    
    $timeout(function() {
        $("#bunkertoDate").datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    
    $scope.vesselPerf.bunkerfromDate = today;  
    $scope.vesselPerf.bunkertoDate = today;
    
    
      $timeout(function() {
        $("#prodfromDate").datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    
    $timeout(function() {
        $("#prodtoDate").datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    
    $scope.vesselPerf.prodfromDate = today;  
    $scope.vesselPerf.prodtoDate = today;
    
    
    
    $timeout(function() {
        $("#charterfromDate").datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    
    $timeout(function() {
        $("#chartertoDate").datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    
    $scope.vesselPerf.charterfromDate = today;  
    $scope.vesselPerf.chartertoDate = today;
    
    
    
     $timeout(function() {
        $("#portfromDate").datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    
    $timeout(function() {
        $("#porttoDate").datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    
    $scope.vesselPerf.portfromDate = today;  
    $scope.vesselPerf.porttoDate = today;
    
    $timeout(function() {
        $("#miscfromDate").datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    
    $timeout(function() {
        $("#misctoDate").datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    
    $scope.vesselPerf.miscfromDate = today;  
    $scope.vesselPerf.misctoDate = today;
    
    $scope.polList = [];
    $http.get('app/commonUtility/getPortList').success(function(datas) {
        $scope.polList = datas;
    });
    
    $scope.portISOList = [];
    $http.get('app/commonUtility/getPortISO_portList').success(function(datas) {
        $scope.portISOList = datas;
    }).error(function(datas) {
    });
     
    $scope.berthReset = function(){ 
        $scope.vesselPerf.toDate = today;  
        $scope.vesselPerf.fromDate = today;  
        $scope.vesselPerf.objSectorCodes = [];
        $scope.vesselPerf.service = '';
    }
 
    
     $scope.chartfunction1 = function(){ 
        $scope.title = "";
        $scope.sectorValues = [];
        $scope.vesselPerf.fromDate = $('#txtfromDate').val();
        $scope.vesselPerf.toDate = $('#txttoDate').val();
        $scope.title="<b>From Date:</b> " + $scope.vesselPerf.fromDate + ", "+"<b>To Date:</b> " + $scope.vesselPerf.toDate;
        if($scope.vesselPerf.fromDate!= "" && $scope.vesselPerf.toDate!= ""){
            $http.post('app/kpiDashboard/getberthDelayChart',$scope.vesselPerf).success(function(response) { 
                 
                 
                 
            if ($scope.vesselPerf.objSectorCodes.length != 0) {
				    $.each($scope.vesselPerf.objSectorCodes, function (index, value) {
				        $scope.sectorValues.push(value.sectorCode);
				    });
				
				    const maxDisplayedSectors = 10;
				
				    if ($scope.sectorValues.length <= maxDisplayedSectors) {
				        // Display all sectors if the length is less than or equal to 10
				        $scope.title = $scope.title + ", " + "<b>Service:</b> " + $scope.sectorValues.join(', ');
				    } else {
				        // Display the first 10 sectors followed by "(n+)"
				        const displayedSectors = $scope.sectorValues.slice(0, maxDisplayedSectors).join(', ');
				        const remainingSectorsCount = $scope.sectorValues.length - maxDisplayedSectors;
				        $scope.title = $scope.title + ", " + "<b>Service:</b> " + displayedSectors + " and (+" + remainingSectorsCount + ")";
				    }
			 }
                   
                
                console.log($scope.title);
                $scope.port=[];
                $scope.berthingDelay=[]; 
                $scope.berthDelayPort = [];
                
                 $scope.chartData = response.searchListdata;
                 $scope.xAxis = response.xAxisText;
                 $scope.tootip = ''; 
                 $scope.berthDelayDrilldown = [];
                 
                 if(response.searchListdata.length >0){
                    var colors = ['#FFA07A', '#98FB98', '#DDA0DD', '#87CEEB', '#FFD700', '#B0E0E6', '#FF6347', '#C71585', '#00FA9A', '#F08080'];
					var colorIndex = 0;
                     // berthing delay
                     for(i=0;i<response.searchList.length;i++){
                         var array = [];
                         for(j=0;j<response.searchListdata.length;j++){
                             if(response.searchList[i].portCode == response.searchListdata[j].portCode){
									
                                 array.push({
							                name: response.searchListdata[j].voyageCode,
							                y: response.searchListdata[j].berthingDelay1,
							                color: colors[colorIndex],
							                anchoredDate: response.searchListdata[j].anchored
							            });
							            
							     colorIndex = (colorIndex + 1) % colors.length; // Move to the next color, and loop if needed
                              }
                         } 
                      /* array.sort((a, b) => {
					        if (a.name !== b.name) {
					            return b.name.localeCompare(a.name);
					        } else {
					            return b.y - a.y;
					        }
					    });
					  */ 
					    console.log(array); 
					    
					     
                         $scope.berthDelayDrilldown.push({
                             name:response.searchList[i].portCode,
                             id:response.searchList[i].portCode,
                             data:array, 
                         })
                     } 
                       
                    
                  }
                 
                 
                 
                 // ---------------------------------------------------------------//
                   if(response.searchList.length >0){
                        
                     
                     ////////////////////////////////// berthing delay
                     var birthdelayAndPort = [];
                     $.each(response.searchList, function(index, value) {
                         birthdelayAndPort.push({
                             berthingDelay: value.berthingDelay1,
                             portCode: value.portCode
                         });
                     });
                     //
                     birthdelayAndPort.sort(function(a, b) {
                         return b.berthingDelay - a.berthingDelay;
                     });
                     //
                     $scope.berthDelayPort = birthdelayAndPort.map(function(item) {
                         return item.portCode;
                     });
                     $scope.berthingDelay = birthdelayAndPort.map(function(item) {
                         return item.berthingDelay;
                     });
                      
                     $("#container1").show();  
                     $("#toggle1").show(); 
                     $scope.chart1();
                 } 
            }).error(function(data) {
                //logger.logError("Error Please Try Again");
            }); 
            
        }else{
            logger.logError("Please select Sector");
        } 
    }
    
  
 $scope.toggleOrder1 = function () { 
   $scope.berthDelayPort.reverse();
   $scope.berthingDelay.reverse();    
   $scope.chart1();
 };
  
  
  $scope.toggleOrder2 = function () { 
         $scope.idlePort.reverse();
         $scope.idlePostTime.reverse();    
         $scope.idlePostChart();
  };
  
  $scope.toggleOrder3 = function () { 
    $scope.prodPort.reverse();
    $scope.berthProd.reverse();    
    $scope.prodChart();
};

 $scope.toggleOrder4 = function () { 
    $scope.charterMonth.reverse();
    $scope.charter.reverse();    
    $scope.charterChart();
};

$scope.toggleOrder5 = function () { 
    $scope.portCostMonth.reverse();
    $scope.portCostValue.reverse();    
    $scope.portCostChart();
};
     
  $scope.toggleOrder6 = function () { 
    $scope.miscCostMonth.reverse();
    $scope.miscCostValue.reverse();    
    $scope.miscCostChart();
};
    
    //container 1  
    $scope.chart1 = function() {
	
		Highcharts.setOptions({
			lang: {
		  	thousandsSep: ','
		  }
		})
        var Data = [];
        for (var i = 0; i < $scope.berthDelayPort.length; i++) {
            Data.push({
                name: $scope.berthDelayPort[i],
                y: $scope.berthingDelay[i],
                drilldown: $scope.berthDelayPort[i] 
            });
        }  
        Highcharts.chart('container1', {
            chart: {
                type: 'column'
            },
            title: {
                text: '<b>Berthing Delay</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            accessibility: {
                announceNewData: {
                    enabled: true
                }
            },
            xAxis: {
                type: 'category'
            },
            yAxis: {
                title: {
                    text: 'Hours'
                }

            },
            legend: {
                enabled: false
            },
            plotOptions: {
                series: {
                    borderWidth: 0,
                    dataLabels: {
                        enabled: true, 
                    }
                }
            },

            tooltip: {
                pointFormat: 'Berthing Delay: <b>{point.y:.1f} Hrs</b>'
            },

            series: [
                {
                    name: 'Berthing Delay',
                    colorByPoint: true,
                    data: Data
                }
            ],
            drilldown: {
                breadcrumbs: {
                    position: {
                        align: 'right'
                    }
                },
                series: $scope.berthDelayDrilldown
            }
        });
    }
    
     
   
    // ***************************************************  Waiting time  *************************************************
    
    
    
    
    
      $scope.waitingChart = function(){ 
        $scope.title = "";
        $scope.sectorValues = [];
        $scope.vesselPerf.waitingfromDate = $('#waitingtxtfromDate').val();
        $scope.vesselPerf.waitingtoDate = $('#waitingtxttoDate').val();
         $scope.title="<b>From Date:</b> " + $scope.vesselPerf.waitingfromDate + ", "+"<b>To Date:</b> " + $scope.vesselPerf.waitingtoDate;
        if($scope.vesselPerf.waitingfromDate!= "" && $scope.vesselPerf.waitingtoDate!= ""){
            $http.post('app/kpiDashboard/getWaitingChart',$scope.vesselPerf).success(function(response) { 
                 
                  
                if($scope.vesselPerf.waitingobjSectorCodes.length != 0){
                    $.each($scope.vesselPerf.waitingobjSectorCodes, function( index, value ) {
                        $scope.sectorValues.push(value.sectorCode);
                    });
                    const maxDisplayedSectors = 10;
                    if ($scope.sectorValues.length <= maxDisplayedSectors) {
				        // Display all sectors if the length is less than or equal to 10
				        $scope.title = $scope.title + ", " + "<b>Service:</b> " + $scope.sectorValues.join(', ');
				    } else {
				        // Display the first 10 sectors followed by "(n+)"
				        const displayedSectors = $scope.sectorValues.slice(0, maxDisplayedSectors).join(', ');
				        const remainingSectorsCount = $scope.sectorValues.length - maxDisplayedSectors;
				        $scope.title = $scope.title + ", " + "<b>Service:</b> " + displayedSectors + " and (+" + remainingSectorsCount + ")";
				    }
                }
                
                console.log($scope.title);
                $scope.port=[]; 
                $scope.idlePostTime=[];  
                $scope.idlePort = [];
                
                $scope.chartData = response.waitingTimeDrill;
                 $scope.xAxis = response.xAxisText;
                 $scope.tootip = ''; 
                 $scope.berthDelayDrilldown = [];
                 $scope.idleTimeDrilldown = [];
                  if(response.waitingTimeDrill.length >0){
                       
                  // idle Post Time  
                   var colors3 = ['#FFA07A', '#98FB98', '#DDA0DD', '#87CEEB', '#FFD700', '#B0E0E6', '#FF6347', '#C71585', '#00FA9A', '#F08080'];
					var colorIndex3 = 0;
                     for(i=0;i<response.waitingTimeData.length;i++){
                         var array = [];
                         for(j=0;j<response.waitingTimeDrill.length;j++){
                             if(response.waitingTimeData[i].portCode == response.waitingTimeDrill[j].portCode){
	
								array.push({
							                name: response.waitingTimeDrill[j].voyageCode,
							                y: response.waitingTimeDrill[j].idlePostTime,
							                color: colors3[colorIndex3]
							            });
							            
							     colorIndex3 = (colorIndex3 + 1) % colors3.length;
                               }
                         } 
 					     /*array.sort((a, b) => {
					        if (a.name !== b.name) {
					            return b.name.localeCompare(a.name);
					        } else {
					            return b.y - a.y;
					        }
					    });*/                        
                         $scope.idleTimeDrilldown.push({
                             name:response.waitingTimeData[i].portCode,
                             id:response.waitingTimeData[i].portCode,
                             data:array, 
                         })
                     } 
                    
                  }
                 
                 
                 
                 // ---------------------------------------------------------------//
                   if(response.waitingTimeData.length >0){
                       
                     ////////////////////////////////// idle post time
                     var idlePostTimeAndPort = [];
                     $.each(response.waitingTimeData, function(index, value) {
                         idlePostTimeAndPort.push({
                             idlePostTime: value.idlePostTime,
                             portCode: value.portCode
                         });
                     });
                     //
                     idlePostTimeAndPort.sort(function(a, b) {
                         return b.idlePostTime - a.idlePostTime;
                     });
                     //
                     $scope.idlePort = idlePostTimeAndPort.map(function(item) {
                         return item.portCode;
                     });
                     $scope.idlePostTime = idlePostTimeAndPort.map(function(item) {
                         return item.idlePostTime;
                     });
                      
                      
                     $("#waitingTime").show();  
                     $("#toggle2").show(); 
                     $scope.idlePostChart();
                 } 
            }).error(function(data) {
                //logger.logError("Error Please Try Again");
            }); 
            
        }else{
            logger.logError("Please select Sector");
        } 
    }
    
  
    
    
    
    $scope.idlePostChart= function(){
	
	Highcharts.setOptions({
			lang: {
		  	thousandsSep: ','
		  }
		})

        var Data = [];
        for (var i = 0; i < $scope.idlePort.length; i++) {
            Data.push({
                name: $scope.idlePort[i],
                y: $scope.idlePostTime[i],
                drilldown: $scope.idlePort[i] 
            });
        }  
        Highcharts.chart('waitingTime', {
            chart: {
                type: 'column'
            },
            title: {
                text: '<b>Waiting Time</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            accessibility: {
                announceNewData: {
                    enabled: true
                }
            },
            xAxis: {
                type: 'category'
            },
            yAxis: {
                title: {
                    text: 'Hours'
                }

            },
            legend: {
                enabled: false
            },
            plotOptions: {
                series: {
                    borderWidth: 0,
                    dataLabels: {
                        enabled: true, 
                    }
                }
            },

            tooltip: {
                pointFormat: 'Waiting Time: <b>{point.y:.1f} Hrs</b>'
            },

            series: [
                {
                    name: 'Waiting Time',
                    colorByPoint: true,
                    data: Data
                }
            ],
            drilldown: {
                breadcrumbs: {
                    position: {
                        align: 'right'
                    }
                },
                series: $scope.idleTimeDrilldown
            }
        });
    
    } 
    
    
    //////////////////////////////////////////////////////////// Productivity //////////////////////////////////////////////////////////
    
    
   
    
    $scope.ProductivityChart = function(){ 
        $scope.title = "";
        $scope.sectorValues = [];
        $scope.vesselPerf.prodfromDate = $('#prodtxtfromDate').val();
        $scope.vesselPerf.prodtoDate = $('#prodtxttoDate').val();
         $scope.title="<b>From Date:</b> " + $scope.vesselPerf.prodfromDate + ", "+"<b>To Date:</b> " + $scope.vesselPerf.prodtoDate;
        if($scope.vesselPerf.prodfromDate!= "" && $scope.vesselPerf.prodtoDate!= ""){
            $http.post('app/kpiDashboard/getProductivityChart',$scope.vesselPerf).success(function(response) { 
                 
                  
                if($scope.vesselPerf.prodobjSectorCodes.length != 0){
                    $.each($scope.vesselPerf.prodobjSectorCodes, function( index, value ) {
                        $scope.sectorValues.push(value.sectorCode);
                    });
                    const maxDisplayedSectors = 10;
                    if ($scope.sectorValues.length <= maxDisplayedSectors) {
				        // Display all sectors if the length is less than or equal to 10
				        $scope.title = $scope.title + ", " + "<b>Service:</b> " + $scope.sectorValues.join(', ');
				    } else {
				        // Display the first 10 sectors followed by "(n+)"
				        const displayedSectors = $scope.sectorValues.slice(0, maxDisplayedSectors).join(', ');
				        const remainingSectorsCount = $scope.sectorValues.length - maxDisplayedSectors;
				        $scope.title = $scope.title + ", " + "<b>Service:</b> " + displayedSectors + " and (+" + remainingSectorsCount + ")";
				    }
                }
                
                console.log($scope.title);
                $scope.port=[]; 
                $scope.idlePostTime=[];  
                $scope.idlePort = [];
                
                $scope.chartData = response.productivityDrill;
                 $scope.xAxis = response.xAxisText;
                 $scope.tootip = ''; 
                 $scope.berthDelayDrilldown = [];
                 $scope.idleTimeDrilldown = [];
                  if(response.productivityDrill.length >0){
                       
                   // productivity 
                     var colors1 = ['#FFA07A', '#98FB98', '#DDA0DD', '#87CEEB', '#FFD700', '#B0E0E6', '#FF6347', '#C71585', '#00FA9A', '#F08080'];
					var colorIndex1 = 0;
					var groupedData = {};
                     for(i=0;i<response.productivityData.length;i++){
                         var array = [];
                         for(j=0;j<response.productivityDrill.length;j++){
                             if(response.productivityData[i].portCode == response.productivityDrill[j].portCode){
	
										array.push({
							                name: response.productivityDrill[j].voyageCode,
							                y: response.productivityDrill[j].berthProd,
							                color: colors1[colorIndex1]
							            });
							            
							     colorIndex1 = (colorIndex1 + 1) % colors1.length;
                                 
                              }
                         } 
					     /*array.sort((a, b) => {
					        if (a.name !== b.name) {
					            return b.name.localeCompare(a.name);
					        } else {
					            return b.y - a.y;
					        }
					    });*/
                          $scope.productivityDrilldown.push({
                             name:response.productivityData[i].portCode,
                             id:response.productivityData[i].portCode,
                             data:array, 
                         })
                     } 
                 
                 }
                 
                 // ---------------------------------------------------------------//
                   if(response.productivityData.length >0){
                       
                      /////////////////////////////////// berth productivity
                     var productivityandPort = [];
                     $.each(response.productivityData, function(index, value) {
                         productivityandPort.push({
                             berthProd: value.berthProd,
                             portCode: value.portCode
                         });
                     });
                     //
                     productivityandPort.sort(function(a, b) {
                         return b.berthProd - a.berthProd;
                     });
                     //
                     $scope.prodPort = productivityandPort.map(function(item) {
                         return item.portCode;
                     });
                     $scope.berthProd = productivityandPort.map(function(item) {
                         return item.berthProd;
                     });
                      
                     $("#productivty").show();  
                     $("#toggle3").show(); 
                     $scope.prodChart();
                 } 
            }).error(function(data) {
                //logger.logError("Error Please Try Again");
            }); 
            
        }else{
            logger.logError("Please select Sector");
        } 
    }
    
    
    $scope.prodChart= function(){
	Highcharts.setOptions({
			lang: {
		  	thousandsSep: ','
		  }
		})

        var Data = [];
        for (var i = 0; i < $scope.prodPort.length; i++) {
            Data.push({
                name: $scope.prodPort[i],
                y: $scope.berthProd[i],
                drilldown: $scope.prodPort[i] 
            });
        }  
        Highcharts.chart('productivty', {
            chart: {
                type: 'column'
            },
            title: {
                text: '<b>Productivity</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            accessibility: {
                announceNewData: {
                    enabled: true
                }
            },
            xAxis: {
                type: 'category'
            },
            yAxis: {
                title: {
                    text: 'Mover Per Hr'
                }

            },
            legend: {
                enabled: false
            },
            plotOptions: {
                series: {
                    borderWidth: 0,
                    dataLabels: {
                        enabled: true, 
                    }
                }
            },

            tooltip: {
                pointFormat: 'Berth Productivity: <b>{point.y:.1f} Moves Per Hr</b>'
            },

            series: [
                {
                    name: 'Berth Productivity',
                    colorByPoint: true,
                    data: Data
                }
            ],
            drilldown: {
                breadcrumbs: {
                    position: {
                        align: 'right'
                    }
                },
                series: $scope.productivityDrilldown
            }
        });
    
    }
    
    
    ////////////////////////////////////////////////////////////   Bunker    //////////////////////////////////////////////////////////
    
    
    
     $scope.$watch('vesselPerf.bunkerVessel', function(newValue, oldValue) {
		if(newValue != null && newValue != ''){
			$http.post('app/kpiDashboard/voyageList?vesselCode='+$scope.vesselPerf.bunkerVessel).success(function(data) {
            $scope.voaygeList = data.voyageList;
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
		}else{
			$scope.vesselPerf.bunkerVoyage = '';
		}
        
    });
    
   $scope.rateDialog = function(chartContainerId) {
    ngDialog.close();

    // Delay chart initialization
    $timeout(function() {
        ngDialog.open({
            template: 'fileModal',
            scope: $scope
        });

        // Call the chart initialization function after the modal is rendered
        $rootScope.uploadVesselCharter(chartContainerId);
    }, 900); // Adjust the delay time as needed
};



  
  $rootScope.uploadVesselCharter =function(chartContainerId){
       
        $scope.title = "";
        $scope.xAxis = "";
       
        $scope.vesselPerf.bunkerfromDate = $('#bunkertxtfromDate').val();
        $scope.vesselPerf.bunkertoDate = $('#bunkertxttoDate').val();
        $scope.title="<b>From Date:</b> " + $scope.vesselPerf.bunkerfromDate + ", "+"<b>To Date:</b> " + $scope.vesselPerf.bunkertoDate;
        if($scope.vesselPerf.bunkerfromDate!= "" && $scope.vesselPerf.bunkertoDate!= ""){
            $http.post('app/kpiDashboard/getRateChart',$scope.vesselPerf).success(function(response) { 
                  
                console.log($scope.title);
                 $scope.date = []; 
                 $scope.lowSulphur = [];
				$scope.highSulphur= [];
				$scope.mgoSulphur= [];
				$scope.mgoHighSulphur= [];
				$scope.mopsSulphur= [];
                 
                 $scope.tootip = 'Rate';  
                 
                    if(response.rateData.length >0){
                      $scope.xAxis = "Date ~ Port";
                      
                    $.each(response.rateData, function( index, value ) {
                         $scope.date.push(value.monthd);
                    });
                    
                    $.each(response.rateData, function( index, value ) {
                         $scope.lowSulphur.push(value.lowSulphur);
                    });
                    
                    $.each(response.rateData, function( index, value ) {
                         $scope.highSulphur.push(value.highSulphur);
                    });
                    
                    $.each(response.rateData, function( index, value ) {
                         $scope.mgoSulphur.push(value.mgoSulphur);
                    });
                    
                    $.each(response.rateData, function( index, value ) {
                         $scope.mgoHighSulphur.push(value.mgoHighSulphur);
                    });
                    
                    $.each(response.rateData, function( index, value ) {
                         $scope.mopsSulphur.push(value.mopsSulphur);
                    });
                       
                     $scope.rateChart(chartContainerId);
                  }else{
						$scope.date = []; 
		                $scope.lowSulphur = [];
						$scope.highSulphur= [];
						$scope.mgoSulphur= [];
						$scope.mgoHighSulphur= [];
						$scope.mopsSulphur= [];
						$scope.rateChart(chartContainerId);
				 } 
            }).error(function(data) {
             });  
        }else{
            logger.logError("Please select Date Range");
        } 
     
   }
   $rootScope.closeDialog = function() {
      ngDialog.close();
   };
   
   
   
   $scope.rateChart= function(chartContainerId){ 
	
        Highcharts.chart(chartContainerId, {  
            title: {
                text: '<b>Rate Chart</b>',
                align: 'center'
            },
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            xAxis: {
                categories: $scope.date,
                align: 'center',
                title: {
                    text: $scope.xAxis,
                }
               
            },

            yAxis: {
                allowDecimals: false,
                min: 0,
                title: {
                    text: 'Rate'
                }
            },

            tooltip: {
                formatter: function () {
                    return '<b>'+ this.x + '</b><br/>' +
                        this.series.name + ': ' + this.y + '<br/>';
                }
            },

            plotOptions: {
                column: {
                    stacking: 'normal',
                        dataLabels: {
                            enabled: true,
                            style: {
                                fontSize: '10px'
                              }
                        } 
                }
            },

            series: [
             {
                name: 'Low Sulphur',
                data: $scope.lowSulphur,
             }, 
            {
                name: 'High Sulphur',
                data: $scope.highSulphur,
                
            },
             {
                name: 'MGO Sulphur',
                data: $scope.mgoSulphur,
                
            },  
            {
                name: 'MGO High Sulphur',
                data: $scope.mgoHighSulphur,
               
            }, {
                name: 'MOPS Sulphur',
                data: $scope.mopsSulphur,
             }, ]
        }); 
 }
     
    
    $scope.joinedVoyages = '';
    $scope.bunkerChartfun = function(chartType){ 
        $scope.title = "";
        $scope.xAxisTitle = "";
        $scope.sectorValues = [];
        $scope.vesselPerf.bunkerfromDate = $('#bunkertxtfromDate').val();
        $scope.vesselPerf.bunkertoDate = $('#bunkertxttoDate').val();
         $scope.title="<b>From Date:</b> " + $scope.vesselPerf.bunkerfromDate + ", "+"<b>To Date:</b> " + $scope.vesselPerf.bunkertoDate;
        if($scope.vesselPerf.bunkerfromDate!= "" && $scope.vesselPerf.bunkertoDate!= ""){
            $http.post('app/kpiDashboard/getBunkerChart',$scope.vesselPerf).success(function(response) { 
                 if($scope.vesselPerf.bunkerVessel !=""){
                    $scope.title = $scope.title +", " +"<b>Vessel:</b> "+$scope.vesselPerf.bunkerVessel;
                }
                if($scope.vesselPerf.bunkerVoyage !=""){
                    $scope.title = $scope.title +", " + "<b>Voyage:</b> "+$scope.vesselPerf.bunkerVoyage;
                }
                  
                if ($scope.vesselPerf.bunkerobjSectorCodes.length != 0) {
				    $.each($scope.vesselPerf.bunkerobjSectorCodes, function (index, value) {
				        $scope.sectorValues.push(value.sectorCode);
				    });
				
				    const maxDisplayedSectors = 10;
				
				    if ($scope.sectorValues.length <= maxDisplayedSectors) {
				        // Display all sectors if the length is less than or equal to 10
				        $scope.title = $scope.title + ", " + "<b>Service:</b> " + $scope.sectorValues.join(', ');
				    } else {
				        // Display the first 10 sectors followed by "(n+)"
				        const displayedSectors = $scope.sectorValues.slice(0, maxDisplayedSectors).join(', ');
				        const remainingSectorsCount = $scope.sectorValues.length - maxDisplayedSectors;
				        $scope.title = $scope.title + ", " + "<b>Service:</b> " + displayedSectors + " and (+" + remainingSectorsCount + ")";
				    }
			 }

                
                console.log($scope.title);
                $scope.port=[]; 
                $scope.idlePostTime=[];  
                $scope.idlePort = [];
                
                $scope.bunkerData = response.bunkerData;
				$scope.bunkerCostData = response.bunkerCostData;
                 $scope.xAxis = response.xAxisText;
                 $scope.tootip = ''; 
                  $scope.bunkerDataDrill = [];
                 $scope.bunkerMonth = [];
				 $scope.bunkerCostMonth = [];
				 
				 $scope.showBunkerConsumption = false;
				 $scope.showBunkerCost = false;
				 

				 if($scope.bunkerType == '') {
					
				 	$("#bunkerConsumptionChart").css("display", "block");
				 	$("#bunkerCostChart").css("display", "block");
					
					$("#bunkerConsumptionChart").removeClass();
					$("#bunkerCostChart").removeClass();
					
					$("#bunkerConsumptionChart").addClass("col-md-6");
					$("#bunkerCostChart").addClass("col-md-6");
					
				 } else if($scope.bunkerType == 'BUNKER_CONSUMPTION') {
					
					$("#bunkerConsumptionChart").css("display", "block");
				 	$("#bunkerCostChart").css("display", "none");
					
					$("#bunkerConsumptionChart").removeClass("col-md-6");
					$("#bunkerCostChart").removeClass("col-md-8");
					
					$("#bunkerConsumptionChart").addClass("col-md-8");
					$("#bunkerCostChart").addClass("col-md-6");
					
				 } else if ($scope.bunkerType == 'BUNKER_COST') {

					$("#bunkerConsumptionChart").css("display", "none");
					$("#bunkerCostChart").css("display", "block");
	
					$("#bunkerConsumptionChart").removeClass("col-md-8");
					$("#bunkerCostChart").removeClass("col-md-6");
	
					$("#bunkerConsumptionChart").addClass("col-md-6");
					$("#bunkerCostChart").addClass("col-md-8");

				 }
                 
                 // ---------------------------------------------------------------//
                   if(response.bunkerData.length >0 && (chartType == '' || chartType == 'BUNKER_CONSUMPTION') && ($scope.bunkerType == '' || $scope.bunkerType == 'BUNKER_CONSUMPTION')){
                       $scope.xAxisTitle = "Month and Year";
                    $.each(response.bunkerData, function( index, value ) {
                         $scope.bunkerMonth.push(value.monthd);
                    });
                      
 
                     $("#bunker").show();  
                     $("#bunkerBack").hide();
                     $scope.bunkerChart();
                 }
				 
				 if(($scope.bunkerType != '' && $scope.bunkerType != 'BUNKER_CONSUMPTION')) {
					$('#bunker').hide();
				 }
				 
				 if(response.bunkerCostData.length > 0 && (chartType == '' || chartType == 'BUNKER_COST') && ($scope.bunkerType == '' || $scope.bunkerType == 'BUNKER_COST')) {
					$scope.xAxisBunkerCostTitle = "Month and Year";
					$.each(response.bunkerCostData, function( index, value ) {
                        $scope.bunkerCostMonth.push(value.monthd);
                    });
					
					$("#bunkerCost").show();  
                    $("#bunkerCostBack").hide();
                    $scope.bunkerCostChart();
				 }

				if(($scope.bunkerType != '' && $scope.bunkerType != 'BUNKER_COST')) {
					$('#bunkerCost').hide();
				}

				 
            }).error(function(data) {
                //logger.logError("Error Please Try Again");
            }); 
            
        }else{
            logger.logError("Please select Sector");
        } 
    }
    
    
   $scope.bunkerChart = function () {
	
	Highcharts.setOptions({
			lang: {
		  	thousandsSep: ','
		  }
		})
		
    var fohs_consData = [];
    var go_consData = [];
    var fovls_consData = [];
    var lsmgo_consData = [];
    var proforma_fo_consData = [];
    var proforma_go_consData = [];
    var proforma_fovls_consData = [];
    var proforma_lsmgo_consData = [];

    for (var i = 0; i < $scope.bunkerData.length; i++) {
        var fohs_cons = $scope.bunkerData[i].fohs_cons;
        fohs_consData.push(fohs_cons);
    }
    for (var i = 0; i < $scope.bunkerData.length; i++) {
        var go_cons = $scope.bunkerData[i].go_cons;
        go_consData.push(go_cons);
    }
    for (var i = 0; i < $scope.bunkerData.length; i++) {
        var fovls_cons = $scope.bunkerData[i].fovls_cons;
        fovls_consData.push(fovls_cons);
    }
    for (var i = 0; i < $scope.bunkerData.length; i++) {
        var lsmgo_cons = $scope.bunkerData[i].lsmgo_cons;
        lsmgo_consData.push(lsmgo_cons);
    }
    for (var i = 0; i < $scope.bunkerData.length; i++) {
        var proforma_fo_cons = $scope.bunkerData[i].proforma_fo_cons;
        proforma_fo_consData.push(proforma_fo_cons);
    }
    for (var i = 0; i < $scope.bunkerData.length; i++) {
        var proforma_go_cons = $scope.bunkerData[i].proforma_go_cons;
        proforma_go_consData.push(proforma_go_cons);
    }
    for (var i = 0; i < $scope.bunkerData.length; i++) {
        var proforma_fovls_cons = $scope.bunkerData[i].proforma_fovls_cons;
        proforma_fovls_consData.push(proforma_fovls_cons);
    }
    for (var i = 0; i < $scope.bunkerData.length; i++) {
        var proforma_lsmgo_cons = $scope.bunkerData[i].proforma_lsmgo_cons;
        proforma_lsmgo_consData.push(proforma_lsmgo_cons);
    }

    Highcharts.chart('bunker', {
        chart: {
            type: 'column'
        },
        title: {
            text: '<b>Bunker Consumptions</b>',
            align: 'center'
        },
        subtitle: {
            text: $scope.title,
            align: 'center'
        },
        xAxis: {
            categories: $scope.bunkerMonth,
            crosshair: true,
            accessibility: {
                description: 'Voyages'
            },
            title: {
                text: $scope.xAxisTitle,
            }
        },
        yAxis: {
            min: 0,
            title: {
                text: 'MT'
            }
        },
        tooltip: {
            valueSuffix: ''
        },
        plotOptions: {
            column: {
                pointPadding: 0.2,
                borderWidth: 0, 
                events: {
                    click: function (event) {
                        // Access the clicked point's information
                        var point = event.point; 
                         $scope.bunkerDrill(point);
                    }
                }
            },
			series: {
				dataLabels: {
	                enabled: true,
	                inside: true
	            }
			}
        },
        series: [
            {
				stacking: true,
                name: 'FOHS cons',
                stack: 'A',
                data: fohs_consData,
				color: '#7cb5ec'
            },
            {
				stacking: true,
                name: 'GO cons',
                stack: 'A',
                data: go_consData,
				color: '#434348'
            },
            {
                stacking: true,
                name: 'FOVLS cons',
                stack: 'A',
                data: fovls_consData,
				color: '#90ed7d'
            },
            {
                stacking: true,
                stack: 'A',
                name: 'LSMGO cons',
                data: lsmgo_consData,
				color: '#f7a35c'
            },
            {
				stacking: true,
				stack:'B',
                name: 'Proforma FO cons',
                data: proforma_fo_consData,
                //color: '#e2ed4b'
				color: '#7cb5ec'
            },
            {
				stacking: true,
				stack:'B',
                name: 'Proforma GO cons',
                data: proforma_go_consData,
                //color: '#e2ed4b'
				color: '#434348'
            },
            {
				stacking: true,
				stack:'B',
                name: 'Proforma FOVLS cons',
                data: proforma_fovls_consData,
                //color: '#e2ed4b'
				color: '#90ed7d'
            },
            {
				stacking: true,
				stack:'B',
                name: 'Proforma LSMGO cons',
                data: proforma_lsmgo_consData,
                //color: '#e2ed4b'
				color: '#f7a35c'
            }
        ]
    });
	
	
		
		// --------------------------------------------------------------------------

    $scope.bunkerDrill = function(clickedPoint)  {
	 $scope.vesselPerf.monthd = clickedPoint.category;
	 $scope.bunkerData = [];
	 $scope.bunkerMonth =[];
	 $scope.xAxisTitle = "";
        $http.post('app/kpiDashboard/getBunkerDrill',$scope.vesselPerf).success(function(response) {  
                  
                    if(response.bunkerDataDrill.length >0){ 
						$scope.bunkerData = response.bunkerDataDrill;
						$scope.xAxisTitle = "Voyage /" + clickedPoint.category;
                    $.each(response.bunkerDataDrill, function( index, value ) {
                         $scope.bunkerMonth.push(value.voyage_no);
                    });
                      
 
                     $("#bunker").show();  
                     $("#bunkerBack").show(); 

                     $scope.bunkerChart();
                 } 
            }).error(function(data) {
                //logger.logError("Error Please Try Again");
            });
    }
}

	$scope.bunkerCostChart = function () {
		
		Highcharts.setOptions({
				lang: {
			  	thousandsSep: ','
			  }
			})
			
	    var fohsCostData = [];
	    var goCostData = [];
	    var fovlsCostData = [];
	    var lsmgoCostData = [];
	    var proformaFoCostData = [];
	    var proformaGoCostData = [];
	    var proformaFovlsCostData = [];
	    var proformaLsmgoCostData = [];
	
	    for (var i = 0; i < $scope.bunkerCostData.length; i++) {
	        var fohsCost = $scope.bunkerCostData[i].fohsCost;
	        fohsCostData.push(fohsCost);
	    }
	    for (var i = 0; i < $scope.bunkerCostData.length; i++) {
	        var goCost = $scope.bunkerCostData[i].goCost;
	        goCostData.push(goCost);
	    }
	    for (var i = 0; i < $scope.bunkerCostData.length; i++) {
	        var fovlsCost = $scope.bunkerCostData[i].fovlsCost;
	        fovlsCostData.push(fovlsCost);
	    }
	    for (var i = 0; i < $scope.bunkerCostData.length; i++) {
	        var lsmgoCost = $scope.bunkerCostData[i].lsmgoCost;
	        lsmgoCostData.push(lsmgoCost);
	    }
	    for (var i = 0; i < $scope.bunkerCostData.length; i++) {
	        var proformaFoCost = $scope.bunkerCostData[i].proformaFoCost;
	        proformaFoCostData.push(proformaFoCost);
	    }
	    for (var i = 0; i < $scope.bunkerCostData.length; i++) {
	        var proformaGoCost = $scope.bunkerCostData[i].proformaGoCost;
	        proformaGoCostData.push(proformaGoCost);
	    }
	    for (var i = 0; i < $scope.bunkerCostData.length; i++) {
	        var proformaFovlsCost = $scope.bunkerCostData[i].proformaFovlsCost;
	        proformaFovlsCostData.push(proformaFovlsCost);
	    }
	    for (var i = 0; i < $scope.bunkerCostData.length; i++) {
	        var proformaLsmgoCost = $scope.bunkerCostData[i].proformaLsmgoCost;
	        proformaLsmgoCostData.push(proformaLsmgoCost);
	    }
	
	    Highcharts.chart('bunkerCost', {
	        chart: {
	            type: 'column'
	        },
	        title: {
	            text: '<b>Bunker Cost</b>',
	            align: 'center'
	        },
	        subtitle: {
	            text: $scope.title,
	            align: 'center'
	        },
	        xAxis: {
	            categories: $scope.bunkerCostMonth,
	            crosshair: true,
	            accessibility: {
	                description: 'Voyages'
	            },
	            title: {
	                text: $scope.xAxisBunkerCostTitle,
	            }
	        },
	        yAxis: {
	            min: 0,
	            title: {
	                text: 'MT'
	            }
	        },
	        tooltip: {
	            valueSuffix: ''
	        },
	        plotOptions: {
	            column: {
	                pointPadding: 0.2,
	                borderWidth: 0, 
	                events: {
	                    click: function (event) {
	                        // Access the clicked point's information
	                        var point = event.point; 
	                         $scope.bunkerCostDrill(point);
	                    }
	                }
	            },
				series: {
					dataLabels: {
		                enabled: true,
		                inside: true
		            }
				}
	        },
	        series: [
	            {
					stacking: true,
	                name: 'FOHS cost',
	                stack: 'A',
	                data: fohsCostData,
					color: '#7cb5ec'
	            },
	            {
					stacking: true,
	                name: 'GO cost',
	                stack: 'A',
	                data: goCostData,
					color: '#434348'
	            },
	            {
	                stacking: true,
	                name: 'FOVLS cost',
	                stack: 'A',
	                data: fovlsCostData,
					color: '#90ed7d'
	            },
	            {
	                stacking: true,
	                stack: 'A',
	                name: 'LSMGO cost',
	                data: lsmgoCostData,
					color: '#f7a35c'
	            },
	            {
					stacking: true,
					stack:'B',
	                name: 'Proforma FO cost',
	                data: proformaFoCostData,
	                //color: '#e2ed4b'
					color: '#7cb5ec'
	            },
	            {
					stacking: true,
					stack:'B',
	                name: 'Proforma GO cost',
	                data: proformaGoCostData,
	                //color: '#e2ed4b'
					color: '#434348'
	            },
	            {
					stacking: true,
					stack:'B',
	                name: 'Proforma FOVLS cost',
	                data: proformaFovlsCostData,
	                //color: '#e2ed4b'
					color: '#90ed7d'
	            },
	            {
					stacking: true,
					stack:'B',
	                name: 'Proforma LSMGO cost',
	                data: proformaLsmgoCostData,
	                //color: '#e2ed4b'
					color: '#f7a35c'
	            }
	        ]
	    });
		
		
			
			// --------------------------------------------------------------------------
	
	    $scope.bunkerCostDrill = function(clickedPoint)  {
		 $scope.vesselPerf.monthd = clickedPoint.category;
		 $scope.bunkerCostData = [];
		 $scope.bunkerCostMonth =[];
		 $scope.xAxisBunkerCostTitle = "";
	        $http.post('app/kpiDashboard/getBunkerCostDrill',$scope.vesselPerf).success(function(response) {  
	                  
                    if(response.bunkerDataDrill.length >0){ 
						$scope.bunkerCostData = response.bunkerDataDrill;
						$scope.xAxisBunkerCostTitle = "Voyage /" + clickedPoint.category;
                    $.each(response.bunkerDataDrill, function( index, value ) {
                         $scope.bunkerCostMonth.push(value.voyage_no);
                    });
                      
					 $("#bunkerCost").show();  
					 $("#bunkerCostBack").show(); 
                     $scope.bunkerCostChart();
                 } 
            }).error(function(data) {
                //logger.logError("Error Please Try Again");
            });
	    }
	}

//*************************************************************************** Charter Chart ******************************************************************************
 		
 		
 		$scope.$watch('vesselPerf.charterVessel', function(newValue, oldValue) { 
		if(newValue != null && newValue != ''){
        $http.get('app/kpiDashboard/voyageList?vesselCode='+$scope.vesselPerf.charterVessel).success(function(arrivalReportResultBean) {
            $scope.voaygeList = arrivalReportResultBean.voyageList;
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
        }else{
			$scope.vesselPerf.charterVoyage = '';
		}
      });
 		 
 
 
	$scope.charterfunction = function() {
		$scope.title = "";
		$scope.sectorValues = [];
		$scope.vesselPerf.charterfromDate = $('#chartertxtfromDate').val();
		$scope.vesselPerf.chartertoDate = $('#chartertxttoDate').val();
		$scope.title = "<b>From Date:</b> " + $scope.vesselPerf.charterfromDate + ", " + "<b>To Date:</b> " + $scope.vesselPerf.chartertoDate;
		if ($scope.vesselPerf.charterfromDate != "" && $scope.vesselPerf.chartertoDate != "") {
			$http.post('app/kpiDashboard/getCharterChart', $scope.vesselPerf).success(function(response) {

				if ($scope.vesselPerf.charterVessel != "") {
					$scope.title = $scope.title + ", " + "<b>Vessel:</b> " + $scope.vesselPerf.charterVessel;
				}
				if ($scope.vesselPerf.charterVoyage != "") {
					$scope.title = $scope.title + ", " + "<b>Voyage:</b> " + $scope.vesselPerf.charterVoyage;
				}

				if ($scope.vesselPerf.charterobjSectorCodes.length != 0) {
					$.each($scope.vesselPerf.charterobjSectorCodes, function(index, value) {
						$scope.sectorValues.push(value.sectorCode);
					});

					const maxDisplayedSectors = 10;
					if ($scope.sectorValues.length <= maxDisplayedSectors) {
						// Display all sectors if the length is less than or equal to 10
						$scope.title = $scope.title + ", " + "<b>Service:</b> " + $scope.sectorValues.join(', ');
					} else {
						// Display the first 10 sectors followed by "(n+)"
						const displayedSectors = $scope.sectorValues.slice(0, maxDisplayedSectors).join(', ');
						const remainingSectorsCount = $scope.sectorValues.length - maxDisplayedSectors;
						$scope.title = $scope.title + ", " + "<b>Service:</b> " + displayedSectors + " and (+" + remainingSectorsCount + ")";
					}
				}

				console.log($scope.title);
				$scope.port = [];
				$scope.charter = [];
				$scope.charterMonth = [];



				$scope.charter = response.charterData;
				$scope.xAxis = response.xAxisText;
				$scope.tootip = '';
				//                  $scope.bunkerDataDrill = [];
				//                 $scope.bunkerMonth = [];

				// ---------------------------------------------------------------//
				if (response.charterData.length > 0) {
					$scope.xAxisTitle = "Month and Year";
					$.each(response.charterData, function(index, value) {
						$scope.charterMonth.push(value.monthd);
					});

					$("#charter").show();
					$("#charterBack").hide();
					$scope.charterChart();
				}


			}).error(function(data) {
				//logger.logError("Error Please Try Again");
			});

		} else {
			logger.logError("Please select Sector");
		}
    }
    
    $scope.charterChart = function () {
	
	Highcharts.setOptions({
			lang: {
		  	thousandsSep: ','
		  }
		})
		
    var actualcharter = [];
    var proformacharter = [];

    for (var i = 0; i < $scope.charter.length; i++) {
        var charterHire = $scope.charter[i].charterHire;
        actualcharter.push(charterHire);
    }
    for (var i = 0; i < $scope.charter.length; i++) {
        var proformaCharterCost = $scope.charter[i].proformaCharterCost;
        proformacharter.push(proformaCharterCost);
    }
    
    Highcharts.chart('charter', {
        chart: {
            type: 'column'
        },
        title: {
            text: '<b>Charter Cost</b>',
            align: 'center'
        },
        subtitle: {
            text: $scope.title,
            align: 'center'
        },
        xAxis: {
            categories: $scope.charterMonth,
            crosshair: true,
            accessibility: {
                description: 'Voyages'
            },
            title: {
                text: $scope.xAxisTitle,
            }
        },
        yAxis: {
            min: 0,
            title: {
                text: 'Amount'
            }
        },
        tooltip: {
            valueSuffix: ''
        },
        plotOptions: {
            column: {
                pointPadding: 0.2,
                borderWidth: 0, 
                events: {
                    click: function (event) {
                        // Access the clicked point's information
                        var point = event.point; 
                         $scope.charterDrill(point);
                    }
                }
            }
        },
        series: [ 
            {
                name: 'Actual',
                data: actualcharter
            },
            {
                name: 'Proforma',
                data: proformacharter,
                color: '#e2ed4b'
            }
        ]
    });

    $scope.charterDrill = function(clickedPoint)  {
	 $scope.vesselPerf.monthd = clickedPoint.category;
	 $scope.charter = [];
	 $scope.charterMonth =[];
	 $scope.xAxisTitle = "";
        $http.post('app/kpiDashboard/getCharterDrill',$scope.vesselPerf).success(function(response) {  
                  
                    if(response.charterDataDrill.length >0){ 
						$scope.charter = response.charterDataDrill;
						$scope.xAxisTitle = "Voyage /" + clickedPoint.category;
                    $.each(response.charterDataDrill, function( index, value ) {
                         $scope.charterMonth.push(value.voyage_no);
                    });
                      
 
                     $("#charter").show(); 
                     $("#charterBack").show(); 
                     $scope.charterChart();
                 } 
            }).error(function(data) {
                //logger.logError("Error Please Try Again");
            });
    }
}
     //container 1  
//    $scope.charterChart = function() {
//        var Data = [];
//        for (var i = 0; i < $scope.charterMonth.length; i++) {
//            Data.push({
//                name: $scope.charterMonth[i],
//                y: $scope.charter[i],
//                drilldown: $scope.charterMonth[i] 
//            });
//        }  
//        
//        Highcharts.setOptions({
//			lang: {
//		  	thousandsSep: ','
//		  }
//		})
//        Highcharts.chart('charter', {
//            chart: {
//                type: 'column'
//            },
//            title: {
//                text: '<b>Charter</b>',
//                align: 'center'
//            }, 
//            subtitle: {
//                text: $scope.title,
//                align: 'center'
//            },
//            accessibility: {
//                announceNewData: {
//                    enabled: true
//                }
//            },
//            xAxis: {
//                type: 'category'
//            },
//            yAxis: {
//                title: {
//                    text: 'Amount'
//                }
//
//            },
//            legend: {
//                enabled: false
//            },
//            plotOptions: {
//                series: {
//                    borderWidth: 0,
//                    dataLabels: {
//                        enabled: true, 
//                    }
//                }
//            },
//
//            tooltip: {
//                pointFormat: 'Charter: <b>{point.y:.0f} </b>'
//            },
//
//            series: [
//                {
//                    name: 'Charter',
//                    colorByPoint: true,
//                    data: Data
//                },{
//                name: 'Proforma Charter',
//                data: go_consData
//            }
//            ],
//            drilldown: {
//                breadcrumbs: {
//                    position: {
//                        align: 'right'
//                    }
//                },
//                series: $scope.charterDrilldown
//            }
//        });
//    }
    
    
    
//*************************************************************************** Port Cost Chart ******************************************************************************
 
	$scope.$watch('vesselPerf.portVessel', function(newValue, oldValue) {
		if (newValue != null && newValue != '') {
			$http.post('app/kpiDashboard/voyageList?vesselCode=' + $scope.vesselPerf.portVessel).success(function(data) {
				$scope.voaygeList = data.voyageList;
			}).error(function(data) {
				//logger.logError("Error Please Try Again");
			});
		} else {
			$scope.vesselPerf.portVoyage = '';
		}
		    });
 
 		
	$scope.portCostfunction = function() {
		$scope.title = "";
		$scope.sectorValues = [];
		$scope.vesselPerf.portfromDate = $('#porttxtfromDate').val();
		$scope.vesselPerf.porttoDate = $('#porttxttoDate').val();
		$scope.title = "<b>From Date:</b> " + $scope.vesselPerf.portfromDate + ", " + "<b>To Date:</b> " + $scope.vesselPerf.porttoDate;
		if ($scope.vesselPerf.portfromDate != "" && $scope.vesselPerf.porttoDate != "") {
			$http.post('app/kpiDashboard/getPortCostChart', $scope.vesselPerf).success(function(response) {

				if ($scope.vesselPerf.portVessel != "") {
					$scope.title = $scope.title + ", " + "<b>Vessel:</b> " + $scope.vesselPerf.portVessel;
				}
				if ($scope.vesselPerf.portVoyage != "") {
					$scope.title = $scope.title + ", " + "<b>Voyage:</b> " + $scope.vesselPerf.portVoyage;
				}

				if ($scope.vesselPerf.portobjSectorCodes.length != 0) {
					$.each($scope.vesselPerf.portobjSectorCodes, function(index, value) {
						$scope.sectorValues.push(value.sectorCode);
					});

					const maxDisplayedSectors = 10;
					if ($scope.sectorValues.length <= maxDisplayedSectors) {
						// Display all sectors if the length is less than or equal to 10
						$scope.title = $scope.title + ", " + "<b>Service:</b> " + $scope.sectorValues.join(', ');
					} else {
						// Display the first 10 sectors followed by "(n+)"
						const displayedSectors = $scope.sectorValues.slice(0, maxDisplayedSectors).join(', ');
						const remainingSectorsCount = $scope.sectorValues.length - maxDisplayedSectors;
						$scope.title = $scope.title + ", " + "<b>Service:</b> " + displayedSectors + " and (+" + remainingSectorsCount + ")";
					}
				}

				console.log($scope.title);
				$scope.port = [];
				$scope.portCostValue = [];
				$scope.portCostMonth = [];


				$scope.portCostValue = response.portCostData;
				$scope.xAxis = response.xAxisText;
				$scope.tootip = '';
				
				if (response.portCostData.length > 0) {
					$scope.xAxisTitle = "Month and Year";
					$.each(response.portCostData, function(index, value) {
						$scope.portCostMonth.push(value.monthd);
					});

					$("#portCost").show();
					$("#portCostBack").hide();
					$scope.portCostChart();
				}
				
			}).error(function(data) {
				//logger.logError("Error Please Try Again");
			});

		} else {
			logger.logError("Please select Sector");
		}
    }
    
    
     //container 1  
	$scope.portCostChart = function() {

		Highcharts.setOptions({
			lang: {
				thousandsSep: ','
			}
		})

		var actualportcost = [];
		var proformaportcost = [];

		for (var i = 0; i < $scope.portCostValue.length; i++) {
			var portCost = $scope.portCostValue[i].portCost;
			actualportcost.push(portCost);
		}
		for (var i = 0; i < $scope.portCostValue.length; i++) {
			var proformaPortCost = $scope.portCostValue[i].proformaPortCost;
			proformaportcost.push(proformaPortCost);
		}

		Highcharts.chart('portCost', {
			chart: {
				type: 'column'
			},
			title: {
				text: '<b>Port Cost</b>',
				align: 'center'
			},
			subtitle: {
				text: $scope.title,
				align: 'center'
			},
			xAxis: {
				categories: $scope.portCostMonth,
				crosshair: true,
				accessibility: {
					description: 'Voyages'
				},
				title: {
					text: $scope.xAxisTitle,
				}
			},
			yAxis: {
				min: 0,
				title: {
					text: 'Amount'
				}
			},
			tooltip: {
				valueSuffix: ''
			},
			plotOptions: {
				column: {
					pointPadding: 0.2,
					borderWidth: 0,
					events: {
						click: function(event) {
							// Access the clicked point's information
							var point = event.point;
							$scope.portCostDrill(point);
						}
					}
				}
			},
			series: [
				{
					name: 'Actual',
					data: actualportcost
				},
				{
					name: 'Proforma',
					data: proformaportcost,
					color: '#e2ed4b'
				}
			]
		});

		$scope.portCostDrill = function(clickedPoint) {
			$scope.vesselPerf.monthd = clickedPoint.category;
			$scope.portCostValue = [];
			$scope.portCostMonth = [];
			$scope.xAxisTitle = "";
			$http.post('app/kpiDashboard/getPortCostChartDrill', $scope.vesselPerf).success(function(response) {

				if (response.portCostDataDrill.length > 0) {
					$scope.portCostValue = response.portCostDataDrill;
					$scope.xAxisTitle = "Voyage /" + clickedPoint.category;
					$.each(response.portCostDataDrill, function(index, value) {
						$scope.portCostMonth.push(value.voyage_no);
					});


					$("#portCost").show();
					$("#portCostBack").show();
					$scope.portCostChart();
				}
			}).error(function(data) {
				//logger.logError("Error Please Try Again");
			});
		}

    }
    
    
    
    
    
    
//*************************************************************************** misc Chart ******************************************************************************
 
			 $scope.$watch('vesselPerf.miscVessel', function(newValue, oldValue) {
				if(newValue != null && newValue != ''){
			        $http.post('app/kpiDashboard/voyageList?vesselCode='+$scope.vesselPerf.miscVessel).success(function(data) {
			            $scope.voaygeList = data.voyageList;
			        }).error(function(data) {
			            //logger.logError("Error Please Try Again");
			        });
			        }else{
						$scope.vesselPerf.miscVoyage = '';
					}
			    });
			 
 		
	$scope.miscCostfunction = function() {
		$scope.title = "";
		$scope.sectorValues = [];
		$scope.vesselPerf.miscfromDate = $('#misctxtfromDate').val();
		$scope.vesselPerf.misctoDate = $('#misctxttoDate').val();
		$scope.title = "<b>From Date:</b> " + $scope.vesselPerf.miscfromDate + ", " + "<b>To Date:</b> " + $scope.vesselPerf.misctoDate;
		if ($scope.vesselPerf.miscfromDate != "" && $scope.vesselPerf.misctoDate != "") {
			$http.post('app/kpiDashboard/getMiscCostChart', $scope.vesselPerf).success(function(response) {

				
				

				
				if ($scope.vesselPerf.miscVessel != "") {
					$scope.title = $scope.title + ", " + "<b>Vessel:</b> " + $scope.vesselPerf.miscVessel;
				}
				if ($scope.vesselPerf.miscVoyage != "") {
					$scope.title = $scope.title + ", " + "<b>Voyage:</b> " + $scope.vesselPerf.miscVoyage;
				}

				if ($scope.vesselPerf.miscobjSectorCodes.length != 0) {
					$.each($scope.vesselPerf.miscobjSectorCodes, function(index, value) {
						$scope.sectorValues.push(value.sectorCode);
					});
					const maxDisplayedSectors = 10;
					if ($scope.sectorValues.length <= maxDisplayedSectors) {
						// Display all sectors if the length is less than or equal to 10
						$scope.title = $scope.title + ", " + "<b>Service:</b> " + $scope.sectorValues.join(', ');
					} else {
						// Display the first 10 sectors followed by "(n+)"
						const displayedSectors = $scope.sectorValues.slice(0, maxDisplayedSectors).join(', ');
						const remainingSectorsCount = $scope.sectorValues.length - maxDisplayedSectors;
						$scope.title = $scope.title + ", " + "<b>Service:</b> " + displayedSectors + " and (+" + remainingSectorsCount + ")";
					}
				}

				console.log($scope.title);
				$scope.misc = [];
				$scope.miscCostValue = [];
				$scope.miscMonth = [];

				$scope.xAxis = response.xAxisText;
				$scope.tootip = '';
				$scope.miscCostValue = response.miscCostData;

				if (response.miscCostData.length > 0) {
					$scope.xAxisTitle = "Month and Year";
					$.each(response.miscCostData, function(index, value) {
						$scope.miscMonth.push(value.monthd);
					});

					$("#miscCost").show();
					$("#miscCostBack").hide();
					$scope.miscCostChart();
				}
				

			}).error(function(data) {
				//logger.logError("Error Please Try Again");
			});

		} else {
			logger.logError("Please select Sector");
		}
    }
    
    
     //container 1  
    $scope.miscCostChart = function() {
	
		Highcharts.setOptions({
			lang: {
				thousandsSep: ','
			}
		})

		var actualmisccost = [];
		var proformamisccost = [];

		for (var i = 0; i < $scope.miscCostValue.length; i++) {
			var miscCost = $scope.miscCostValue[i].miscCost;
			actualmisccost.push(miscCost);
		}
		for (var i = 0; i < $scope.miscCostValue.length; i++) {
			var proformaMiscCost = $scope.miscCostValue[i].proformaMiscCost;
			proformamisccost.push(proformaMiscCost);
		}

		Highcharts.chart('miscCost', {
			chart: {
				type: 'column'
			},
			title: {
				text: '<b>Misc Cost</b>',
				align: 'center'
			},
			subtitle: {
				text: $scope.title,
				align: 'center'
			},
			xAxis: {
				categories: $scope.miscMonth,
				crosshair: true,
				accessibility: {
					description: 'Voyages'
				},
				title: {
					text: $scope.xAxisTitle,
				}
			},
			yAxis: {
				min: 0,
				title: {
					text: 'Amount'
				}
			},
			tooltip: {
				valueSuffix: ''
			},
			plotOptions: {
				column: {
					pointPadding: 0.2,
					borderWidth: 0,
					events: {
						click: function(event) {
							// Access the clicked point's information
							var point = event.point;
							$scope.miscCostDrill(point);
						}
					}
				}
			},
			series: [
				{
					name: 'Actual',
					data: actualmisccost
				},
				{
					name: 'Proforma',
					data: proformamisccost,
					color: '#e2ed4b'
				}
			]
		});

		$scope.miscCostDrill = function(clickedPoint) {
			$scope.vesselPerf.monthd = clickedPoint.category;
			$scope.miscCostValue = [];
			$scope.miscMonth = [];
			$scope.xAxisTitle = "";
			$http.post('app/kpiDashboard/getMiscCostChartDrill', $scope.vesselPerf).success(function(response) {

				if (response.miscCostDataDrill.length > 0 && clickedPoint.category.includes("~")) {
					$scope.miscCostValue = response.miscCostDataDrill;
					$scope.xAxisTitle = "Voyage /" + clickedPoint.category;
					$.each(response.miscCostDataDrill, function(index, value) {
						$scope.miscMonth.push(value.voyage_no);
					});


					$("#miscCost").show();
					$("#miscCostBack").show();
					$scope.miscCostChart();
				}
				
				if (response.miscCostDataDrill.length > 0  && !clickedPoint.category.includes("~")) {
					var breakdownData =[];
						for (k = 0; k < response.miscCostDataDrill.length; k++) {
							var voyageData =  response.miscCostDataDrill[k] ;
							breakdownData = [
								['Miscellaneous cost', voyageData.miscCost],
								['Agency Monitoring Fee', voyageData.agencyCost],
								['ITT Charges', voyageData.ittCharges],
								['Barging Fee', voyageData.bargingFee],
								['Lashing & unlashing Charges', voyageData.lashAndunlashChrg],
								['Dardanelles Charges', voyageData.dardanellesCharges],
								['Port Change Charges', voyageData.portChangeChrg],
								['Suez Canal Charges', voyageData.suezCanalCharges],
								['Restow Cost', voyageData.restowCost],
								['Reefer Cost', voyageData.reeferCost],
								['Hazardous Surcharge Cost', voyageData.hazardousSurCost],
								['Lashing Unlashing Cost', voyageData.lashAndunlashCost],
								['ITT Cost', voyageData.ittCost]
							];

						}
					console.log(breakdownData);
					$scope.miscCostChartVoyWise(breakdownData)
				}
			}).error(function(data) {
				//logger.logError("Error Please Try Again");
			});
		}
	
    }
    
    
    $scope.miscCostChartVoyWise = function(miscCostDataDrillPrm) {
        var Data = [];
        for (var i = 0; i < miscCostDataDrillPrm.length; i++) {
            Data.push({
                name: miscCostDataDrillPrm[i][0],
                y: miscCostDataDrillPrm[i][1]
            });
        }  
        console.log(Data)
        Highcharts.setOptions({
			lang: {
		  	thousandsSep: ','
		  }
		})
        Highcharts.chart('miscCost', {
            chart: {
                type: 'column'
            },
            title: {
                text: '<b>Miscellaneous cost</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            accessibility: {
                announceNewData: {
                    enabled: true
                }
            },
            xAxis: {
                type: 'category', 
            },
            yAxis: {
                title: {
                    text: 'Amount'
                }

            },
            legend: {
                enabled: false
            },
            plotOptions: {
                series: {
                    borderWidth: 0,
                    dataLabels: {
                        enabled: true, 
                    }
                }
            },

            tooltip: {
                pointFormat: 'Misc Cost: <b>{point.y:.0f} </b>'
            },

            series: [
                {
                    name: 'Misc Cost',
                    colorByPoint: true,
                    data: Data
                }
            ],
            drilldown: { 
                breadcrumbs: {
                    position: {
                        align: 'right'
                    }
                },
                series: $scope.miscCostDrilldown
            }
        });
    }
    
    ////////////////////////////////////////////////////  Sector services //////////////////////////////////////////////////////////
    
    
    //// bunker 
    
     $http.get('app/commonUtility/getSector').success(function(datas) {
        $scope.serviceList=[];
        $scope.serviceList = datas.commonUtilityBean;
        
        $timeout(function() { 
            $("#txtGroupCodebunker").multiselect({
                maxHeight: 400,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                    debugger;
                  var sectorCodes = "";
                  if($scope.vesselPerf.bunkerobjSectorCodes.length>0){
                      angular.forEach($scope.vesselPerf.bunkerobjSectorCodes, function (item, key) {
                          debugger;
                          if($scope.vesselPerf.bunkerobjSectorCodes.length>0){
                              debugger;
                              if($scope.vesselPerf.bunkerobjSectorCodes[key]!=undefined){
                                  
                                  var companyCode = item.id;
                                  
                                  if (sectorCodes == "") {
                                      sectorCodes = "" + item.id + "";
                                  } else {
                                      sectorCodes += "," + item.id + "";
                                  }
                                  $scope.vesselPerf.bunkerService = sectorCodes; 
                              }                             
                          }                              
                      });
                  }else{
                      $scope.vesselPerf.bunkerService = '';
                  }
                  console.log($scope.vesselPerf.bunkerService);
                }
              });
            $("#txtGroupCodebunker").multiselect('refresh');
            $("#txtGroupCodebunker").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
        }, 700, false);
        
     }).error(function(datas) {
    });
    
    
    /// charter sector
    
    $http.get('app/commonUtility/getSector').success(function(datas) {
        $scope.serviceList=[];
        $scope.serviceList = datas.commonUtilityBean;
        
        $timeout(function() { 
            $("#txtGroupCodecharter").multiselect({
                maxHeight: 400,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                    debugger;
                  var sectorCodes = "";
                  if($scope.vesselPerf.charterobjSectorCodes.length>0){
                      angular.forEach($scope.vesselPerf.charterobjSectorCodes, function (item, key) {
                          debugger;
                          if($scope.vesselPerf.charterobjSectorCodes.length>0){
                              debugger;
                              if($scope.vesselPerf.charterobjSectorCodes[key]!=undefined){
                                  
                                  var companyCode = item.id;
                                  
                                  if (sectorCodes == "") {
                                      sectorCodes = "" + item.id + "";
                                  } else {
                                      sectorCodes += "," + item.id + "";
                                  }
                                  $scope.vesselPerf.charterService = sectorCodes; 
                              }                             
                          }                              
                      });
                  }else{
                      $scope.vesselPerf.charterService = '';
                  }
                  console.log($scope.vesselPerf.charterService);
                }
              });
            $("#txtGroupCodecharter").multiselect('refresh');
            $("#txtGroupCodecharter").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
        }, 600, false);
        
     }).error(function(datas) {
    });
    
    // port cost 
    
    
    $http.get('app/commonUtility/getSector').success(function(datas) {
        $scope.serviceList=[];
        $scope.serviceList = datas.commonUtilityBean;
        
        $timeout(function() { 
            $("#txtGroupCodeport").multiselect({
                maxHeight: 400,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                    debugger;
                  var sectorCodes = "";
                  if($scope.vesselPerf.portobjSectorCodes.length>0){
                      angular.forEach($scope.vesselPerf.portobjSectorCodes, function (item, key) {
                          debugger;
                          if($scope.vesselPerf.portobjSectorCodes.length>0){
                              debugger;
                              if($scope.vesselPerf.portobjSectorCodes[key]!=undefined){
                                  
                                  var companyCode = item.id;
                                  
                                  if (sectorCodes == "") {
                                      sectorCodes = "" + item.id + "";
                                  } else {
                                      sectorCodes += "," + item.id + "";
                                  }
                                  $scope.vesselPerf.portService = sectorCodes; 
                              }                             
                          }                              
                      });
                  }else{
                      $scope.vesselPerf.portService = '';
                  }
                  console.log($scope.vesselPerf.portService);
                }
              });
            $("#txtGroupCodeport").multiselect('refresh');
            $("#txtGroupCodeport").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
        }, 500, false);
        
     }).error(function(datas) {
    });
    
    
    // Misc cost sector
    
    $http.get('app/commonUtility/getSector').success(function(datas) {
        $scope.serviceList=[];
        $scope.serviceList = datas.commonUtilityBean;
        
        $timeout(function() { 
            $("#txtGroupCodemisc").multiselect({
                maxHeight: 400,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                    debugger;
                  var sectorCodes = "";
                  if($scope.vesselPerf.miscobjSectorCodes.length>0){
                      angular.forEach($scope.vesselPerf.miscobjSectorCodes, function (item, key) {
                          debugger;
                          if($scope.vesselPerf.miscobjSectorCodes.length>0){
                              debugger;
                              if($scope.vesselPerf.miscobjSectorCodes[key]!=undefined){
                                  
                                  var companyCode = item.id;
                                  
                                  if (sectorCodes == "") {
                                      sectorCodes = "" + item.id + "";
                                  } else {
                                      sectorCodes += "," + item.id + "";
                                  }
                                  $scope.vesselPerf.miscService = sectorCodes; 
                              }                             
                          }                              
                      });
                  }else{
                      $scope.vesselPerf.miscService = '';
                  }
                  console.log($scope.vesselPerf.miscService);
                }
              });
            $("#txtGroupCodemisc").multiselect('refresh');
            $("#txtGroupCodemisc").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
        }, 400, false);
        
     }).error(function(datas) {
    });
    
    
    
    ///berthing delay sector
    
    
      $http.get('app/commonUtility/getSector').success(function(datas) {
        $scope.serviceList=[];
        $scope.serviceList = datas.commonUtilityBean;
        
        $timeout(function() { 
            $("#txtGroupCode").multiselect({
                maxHeight: 400,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                    debugger;
                  var sectorCodes = "";
                  if($scope.vesselPerf.objSectorCodes.length>0){
                      angular.forEach($scope.vesselPerf.objSectorCodes, function (item, key) {
                          debugger;
                          if($scope.vesselPerf.objSectorCodes.length>0){
                              debugger;
                              if($scope.vesselPerf.objSectorCodes[key]!=undefined){
                                  
                                  var companyCode = item.id;
                                  
                                  if (sectorCodes == "") {
                                      sectorCodes = "" + item.id + "";
                                  } else {
                                      sectorCodes += "," + item.id + "";
                                  }
                                  $scope.vesselPerf.service = sectorCodes; 
                              }                             
                          }                              
                      });
                  }else{
                      $scope.vesselPerf.service = '';
                  }
                  console.log($scope.vesselPerf.service);
                }
              });
            $("#txtGroupCode").multiselect('refresh');
            $("#txtGroupCode").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
        }, 300, false);
        
     }).error(function(datas) {
    }); 
    
    /////// waiting time sector
    
    $http.get('app/commonUtility/getSector').success(function(datas) {
        $scope.serviceList=[];
        $scope.serviceList = datas.commonUtilityBean;
        
        $timeout(function() { 
            $("#txtGroupCodeNew").multiselect({
                maxHeight: 400,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                    debugger;
                  var sectorCodes = "";
                  if($scope.vesselPerf.waitingobjSectorCodes.length>0){
                      angular.forEach($scope.vesselPerf.waitingobjSectorCodes, function (item, key) {
                          debugger;
                          if($scope.vesselPerf.waitingobjSectorCodes.length>0){
                              debugger;
                              if($scope.vesselPerf.waitingobjSectorCodes[key]!=undefined){
                                  
                                  var companyCode = item.id;
                                  
                                  if (sectorCodes == "") {
                                      sectorCodes = "" + item.id + "";
                                  } else {
                                      sectorCodes += "," + item.id + "";
                                  }
                                  $scope.vesselPerf.waitingService = sectorCodes; 
                              }                             
                          }                              
                      });
                  }else{
                      $scope.vesselPerf.waitingService = '';
                  }
                  console.log($scope.vesselPerf.waitingService);
                }
              });
            $("#txtGroupCodeNew").multiselect('refresh');
            $("#txtGroupCodeNew").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
        },200, false);
        
     }).error(function(datas) {
    }); 
    
    
    /// productivity sector
       $http.get('app/commonUtility/getSector').success(function(datas) {
        $scope.serviceList=[];
        $scope.serviceList = datas.commonUtilityBean;
        
        $timeout(function() { 
            $("#txtGroupCodeprod").multiselect({
                maxHeight: 400,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                    debugger;
                  var sectorCodes = "";
                  if($scope.vesselPerf.prodobjSectorCodes.length>0){
                      angular.forEach($scope.vesselPerf.prodobjSectorCodes, function (item, key) {
                          debugger;
                          if($scope.vesselPerf.prodobjSectorCodes.length>0){
                              debugger;
                              if($scope.vesselPerf.prodobjSectorCodes[key]!=undefined){
                                  
                                  var companyCode = item.id;
                                  
                                  if (sectorCodes == "") {
                                      sectorCodes = "" + item.id + "";
                                  } else {
                                      sectorCodes += "," + item.id + "";
                                  }
                                  $scope.vesselPerf.prodService = sectorCodes; 
                              }                             
                          }                              
                      });
                  }else{
                      $scope.vesselPerf.prodService = '';
                  }
                  console.log($scope.vesselPerf.prodService);
                }
              });
            $("#txtGroupCodeprod").multiselect('refresh');
            $("#txtGroupCodeprod").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
        }, 100, false);
        
     }).error(function(datas) {
    }); 
    
   ////////////////////////////////////////////////  Export excel functions  //////////////////////////////////////////////////// 
   
   	// bunker 
    $scope.bunkerExcel = function() { 
	    $scope.vesselPerf.bunkerfromDate = $('#bunkertxtfromDate').val();
        $scope.vesselPerf.bunkertoDate = $('#bunkertxttoDate').val();
 		console.log($scope.vesselPerf);
		$http.post("app/kpiDashboard/bunkerExcelNew", $scope.vesselPerf).success(function(response) { 
			if (response) { 
				$("#bunkerExport").bind('click', function() {
				});
				$('#bunkerExport').simulateClick('click');
				logger.logSuccess("Exported successfully!");
			} else {
				logger.logError("Failed to export");
			}

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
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
	
	
	// charter 
    $scope.charterExcel = function() { 
	    $scope.vesselPerf.charterfromDate = $('#chartertxtfromDate').val();
        $scope.vesselPerf.chartertoDate = $('#chartertxttoDate').val();
 		console.log($scope.vesselPerf);
		$http.post("app/kpiDashboard/charterExcel", $scope.vesselPerf).success(function(response) { 
			if (response) { 
				$("#charterExport").bind('click', function() {
				});
				$('#charterExport').simulateClick('click');
				logger.logSuccess("Exported successfully!");
			} else {
				logger.logError("Failed to export");
			}

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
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
	
	// port cost 
    $scope.portExcel = function() { 
	    $scope.vesselPerf.portfromDate = $('#porttxtfromDate').val();
        $scope.vesselPerf.porttoDate = $('#porttxttoDate').val();
 		console.log($scope.vesselPerf);
		$http.post("app/kpiDashboard/portExcel", $scope.vesselPerf).success(function(response) { 
			if (response) { 
				$("#portExport").bind('click', function() {
				});
				$('#portExport').simulateClick('click');
				logger.logSuccess("Exported successfully!");
			} else {
				logger.logError("Failed to export");
			}

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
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
	
	// Misc cost 
    $scope.miscExcel = function() { 
	    $scope.vesselPerf.miscfromDate = $('#misctxtfromDate').val();
        $scope.vesselPerf.misctoDate = $('#misctxttoDate').val();
 		console.log($scope.vesselPerf);
		$http.post("app/kpiDashboard/miscExcel", $scope.vesselPerf).success(function(response) { 
			if (response) { 
				$("#miscExport").bind('click', function() {
				});
				$('#miscExport').simulateClick('click');
				logger.logSuccess("Exported successfully!");
			} else {
				logger.logError("Failed to export");
			}

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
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



