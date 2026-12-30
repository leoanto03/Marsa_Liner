app.controller('utilizationReportCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,$timeout,validationService, toaster) {
    
    $scope.itemsByPage = 150;
    
    $scope.vesselPerf={
            fromDate : '',
            toDate : '',
            vesselCode : '',
            voyageCode : '',
            portCode : '',
            portISO : '',
            portCodeISO : '',
            objSectorCodes : [],
            service:''
    }
    
    $scope.vesselList = [];
    $scope.voaygeList = [];
    $scope.rowCollection = [];
    $scope.chartData = [];
    $scope.serviceList=[];
    $scope.wboundtues=[];
    $scope.wboundtons=[];
    $scope.eboundtues=[];
    $scope.eboundtons=[];
    $scope.sboundtues=[];
    $scope.sboundtons=[];
    $scope.nboundtues=[];
    $scope.nboundtons=[];
    $scope.vessel=[];
    $scope.title = "";
    $("#container1").hide();
    $("#container2").hide();
    $("#container3").hide();
    $("#container4").hide();
    $scope.tootip = '';
    $scope.excelName =''; 
    $scope.xAxis = "";
    
    
    $scope.dropDownList=function(){
        $http.post('app/utilizationReport/vesselList').success(function(arrivalReportResultBean) {
            $scope.vesselList = arrivalReportResultBean.vesselList;
            $scope.optrList = arrivalReportResultBean.vslOptrList;
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
        
        
    };
    
    $scope.dropDownList();
    
    $scope.$watch('vesselPerf.vesselCode', function(newValue, oldValue) {
        $http.post('app/utilizationReport/voyageList',$scope.vesselPerf).success(function(arrivalReportResultBean) {
            $scope.voaygeList = arrivalReportResultBean.voyageList;
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
    });
    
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
    
    $scope.polList = [];
    $http.get('app/commonUtility/getPortList').success(function(datas) {
        $scope.polList = datas;
    });
    
    $scope.portISOList = [];
    $http.get('app/commonUtility/getPortISO_portList').success(function(datas) {
        $scope.portISOList = datas;
    }).error(function(datas) {
    });
    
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
                                      sectorCodes = "'" + item.id + "'";
                                  } else {
                                      sectorCodes += ",'" + item.id + "'";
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
        }, 2, false);
        
     }).error(function(datas) {
    });

    $scope.$watch('vesselPerf.portISO',function(newValue,oldValue){
        $scope.vesselPerf.portCodeISO = '';
        if(newValue != '' && newValue != null){
            angular.forEach($scope.portISOList, function (item, key){
                if(newValue == item.id)
                    $scope.vesselPerf.portCodeISO = item.text;
                    
            });
        }
    });
    
    
    //vessel by port 
    $scope.$watch('vesselPerf.portCode',function(newValue,oldValue){ 
        
        if(newValue != '' && newValue != null){
            var url='app/utilizationReport/vesselListByPort?port='+newValue; 
           $http.get(url).success(function(data) {
               $scope.vesselList = data.vesselList;
            }).error(function(data) {
            });
       }
   });
    
    $scope.$watch('vesselPerf.vesselId',function(newValue,oldValue){
        if(newValue!=''&&newValue!=null){
            $scope.vesselPerfChartData();
        }
    });
    
    $scope.reset = function(){
        $scope.vesselPerf.toDate="";  
        $scope.vesselPerf.fromDate=""; 
        $scope.vesselPerf.service="";
        $scope.wboundtues=[];
        $scope.wboundtons=[];
        $scope.eboundtues=[];
        $scope.eboundtons=[];
        
        $scope.sboundtues=[];
        $scope.sboundtons=[];
        $scope.nboundtues=[];
        $scope.nboundtons=[];
        $scope.vessel = [];
        $("#container1").hide();
        $("#container2").hide();
        $("#container3").hide();
        $("#container4").hide();
    }

    $scope.search = function(vesselPerfForm){
        $scope.vesselPerf.fromDate = $('#txtfromDate').val();
        $scope.vesselPerf.toDate = $('#txttoDate').val();
        if($scope.vesselPerf.fromDate!= "" && $scope.vesselPerf.toDate!= ""){
            if(($scope.vesselPerf.portCode != "")&&($scope.vesselPerf.portISO != ""))
                logger.logError("Please select either Port or Port ISO");
            else{
            //if (new validationService().checkFormValidity($scope.vesselPerfForm)) {
                $scope.CompiledChartfunction();
                $http.post('app/utilizationReport/search',$scope.vesselPerf).success(function(arrivalReportResultBean) {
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
        }else{
            logger.logError("Please select From Date and To Date");
        }
       
    }
    
    
    $scope.chartfunction = function(){
        $scope.title = "";
        $scope.sectorValues = [];
        $scope.vesselPerf.fromDate = $('#txtfromDate').val();
        $scope.vesselPerf.toDate = $('#txttoDate').val();
        $scope.title="<b>From Date:</b> " + $scope.vesselPerf.fromDate + ", "+"<b>To Date:</b> " + $scope.vesselPerf.toDate; 
        if($scope.vesselPerf.fromDate!= "" && $scope.vesselPerf.toDate!= ""){
            if($scope.vesselPerf.service != "" && $scope.vesselPerf.service!= ""){
            $http.post('app/utilizationReport/chartSearch',$scope.vesselPerf).success(function(response) { 
                if($scope.vesselPerf.service !=""){
                    $scope.title = $scope.title +", " + "<b>Service:</b> "+$scope.vesselPerf.service;
                }
                 $scope.wboundtues=[];
                $scope.wboundtons=[];
                $scope.eboundtues=[];
                $scope.eboundtons=[];
                
                $scope.sboundtues=[];
                $scope.sboundtons=[];
                $scope.nboundtues=[];
                $scope.nboundtons=[];
                $scope.vessel = [];
                 
                  if(response.wbound.length >0){
                     $.each(response.wbound, function( index, value ) {
                         $scope.wboundtues.push(value.wbUtilizationTeus);
                     });
                     
                     $.each(response.wbound, function( index, value ) {
                         $scope.wboundtons.push(value.wbUtilizationTons);
                     }); 
                     
                     $.each(response.wbound, function( index, value ) {
                         $scope.vessel.push(value.vessel +"/"+ value.voyage);
                     });
                     $("#container1").show();
                     $("#container3").hide();
                     $scope.linechart1();
                 } 
                  if(response.ebound.length >0){
                      $.each(response.ebound, function( index, value ) {
                          $scope.eboundtues.push(value.ebUtilizationTeus);
                      });
                      
                      $.each(response.ebound, function( index, value ) {
                          $scope.eboundtons.push(value.ebUtilizationTons);
                      }); 
                      
                      $.each(response.ebound, function( index, value ) {
                          $scope.vessel.push(value.vessel+"/"+ value.voyage);
                      }); 
                     $("#container2").show(); 
                     $("#container4").hide();
                     $scope.linechart2(); 
                  } 
                  if(response.sbound.length >0){
                      $.each(response.sbound, function( index, value ) {
                          $scope.sboundtues.push(value.sbUtilizationTeus);
                      });
                      
                      $.each(response.sbound, function( index, value ) {
                          $scope.sboundtons.push(value.sbUtilizationTons);
                      }); 
                      
                      $.each(response.sbound, function( index, value ) {
                          $scope.vessel.push(value.vessel+"/"+ value.voyage);
                      }); 
                     $("#container3").show(); 
                     $("#container1").hide();
                     $scope.linechart3(); 
                  } 
                
                  if(response.nbound.length >0){
                      $.each(response.nbound, function( index, value ) {
                          $scope.nboundtues.push(value.nbUtilizationTeus);
                      });
                      
                      $.each(response.nbound, function( index, value ) {
                          $scope.nboundtons.push(value.nbUtilizationTons);
                      }); 
                      
                      $.each(response.nbound, function( index, value ) {
                          $scope.vessel.push(value.vessel+"/"+ value.voyage);
                      }); 
                     $("#container4").show(); 
                     $("#container2").hide();
                     $scope.linechart4(); 
                  } 
                 
                
            }).error(function(data) {
                //logger.logError("Error Please Try Again");
            }); 
            }else{
                logger.logError("Please select the service");
            }
        }else{
            logger.logError("Please select From Date and To Date");
        }
        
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
    
    
    $scope.loadMove= function(){
        var selectedSeries = ['Load 20', 'Load 40', 'Total Load', 'Total Discharge','Total Moves'];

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
                formatter: function () {
                    return '<b>'+ $scope.tootip + this.x + '</b><br/>' +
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
                        } ,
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
                                            
                                        },{
                                            name: 'Total Discharge',
                                            data: $scope.totDischarge,
                                           
                                        },{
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
                
            },{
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
    
    
    
    $scope.exportExcelForRef = function(){
        $scope.vesselPerf.fromDate = $('#txtfromDate').val();
        $scope.vesselPerf.toDate = $('#txttoDate').val();
        if(($scope.vesselPerf.service == ""))
            logger.logError("Please select Service");
        else{
            $http.post('app/utilizationReport/exportExcelForRef',$scope.vesselPerf).success(function(data) {
                if(data){
                    debugger;
					if ($scope.vesselPerf.service == "IMS") {
						$("#excelForRefIMS").bind('click', function() {
						});
						$('#excelForRefIMS').simulateClick('click');
					} else if($scope.vesselPerf.service == "JJS"){
						$("#excelForRefJJS").bind('click', function() {
						});
						$('#excelForRefJJS').simulateClick('click');
					} else {
						$("#excelForRef").bind('click', function() {
						});
						$('#excelForRef').simulateClick('click');
					}
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logError("Failed to export");
                }
            });
        }
    }
    
});
