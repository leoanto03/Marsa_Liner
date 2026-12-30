'use strict';
app.controller('bunkerPerfConCtrl', function(sharedProperties,validationService,toaster, $scope, $rootScope, $http, $location, $timeout, $state, $interval, logger, $log, ngDialog, $modal, utilsService, $window, $filter) {
  $scope.monthList=[];
  $scope.yearList=[];
  $scope.vesselList=[];
  $scope.graphList=[];
  
  $scope.bunkervessel='';
  $scope.bunkerYear='';
  $scope.bunkerMonth='';
  $scope.graphtype='';
  $scope.voyageList=[];
  $scope.bunkervoyage='';
  $scope.getYear = function() {
      $scope.lastyearList = [];
      for (var i = 0; i < 6; i++) {
          var data = {};
          var d = new Date();
          var year = d.getFullYear() - i;
          data['id'] = "" + year;
          data['text'] = "" + year;
          $scope.lastyearList.push(data);
      }
      return $scope.lastyearList;
  }
  $scope.graphType=function(){
      var list=[];
      var data = {};
      data['id'] = "column" ;
      data['text'] = "BAR";
      list.push(data);
      var data = {};
      data['id'] = "line" ;
      data['text'] = "LINE";
      list.push(data);
      
      return list;
      
      
      
  }
  var months = [ 'JAN', 'FEB', 'MAR', 'APR', 'MAY', 'JUN', 'JUL', 'AUG', 'SEP', 'OCT', 'NOV', 'DEC'];
  var monthsNum = [ '01','02','03','04','05','06','07','08','09','10','11','12'];
  $scope.colors = [ '#0000FF', '#800000', '#4682B4', '#D2691E', '#483D8B', '#B8860B', '#008080', '#B22222', '#C71585', '#4B0082', '#808000', '#00FFFF' ];
  $scope.getMonth = function() {
      $scope.lastMonList = [];
      for (var i = 0; i < months.length; i++) {
          var data = {};            
          data['id'] = "" + monthsNum[i];
          data['text'] = "" + months[i];
          $scope.lastMonList.push(data);
      }
      return $scope.lastMonList;
  }
  
  $scope.dropdownData = function() {
      $scope.monthList=$scope.getMonth();
      $scope.yearList=$scope.getYear();
      $scope.graphList=$scope.graphType();
      
      $scope.graphtype= $scope.graphList[0].id;
      
      
      
      //Get Vessel dropDown
      var formCode = $('#form_code_id').val();
      $http.post('portCosting/vessel', formCode).success(function(data) {
          $scope.vesselList = data.vesselList;
      });
  }
  $scope.dropdownData();
  $scope.$watch('bunkervessel', function(newValue, oldValue) {
      if (newValue != '' && newValue != undefined) {
          $http.post('app/salesreport/getVoyageData', newValue).success(function(datas) {
              $scope.voyageList = datas.lSalesReportBean;
            
              }).error(function(data) {

          });
                   
      } else {
          $scope.voyageList=[];
          $scope.bunkervoyage='';
        
      }

  });


$scope.showconsumption =function(){
            if (new validationService().checkFormValidity($scope.reportForm)) {
                $scope.reportconsumption();
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.reportForm.$validationSummary), 5500, 'trustedHtml');
            }
        }
        
        $scope.reportconsumption=function(){

            $scope.obj={
                    year:$scope.bunkerYear,
                    month:$scope.bunkerMonth,
                    vessel:$scope.bunkervessel,
                    voyage: $scope.bunkervoyage
            }
            $http.post('app/bunkerPerConsum/getBunkerCOnsumption', $scope.obj).success(function(datas) {
                $scope.data = datas.lBunkerPerVsConsumBean;
                $scope.dataVLSFO = datas.lBunkerPerVsConsumBeanVLSFO;
                $scope.dataGO = datas.lBunkerPerVsConsumBeanGO;
                $scope.dataLSMGO = datas.lBunkerPerVsConsumBeanLSMGO;
                
                $scope.labels = [];
                
                $scope.quantity = [];
                $scope.cost = [];
                $scope.category = [];
                
                $scope.quantityVLSFO = [];
                $scope.costVLSFO = [];
                $scope.categoryVLSFO = [];
                
                $scope.quantityGO = [];
                $scope.costGO = [];
                $scope.categoryGO = [];
                
                $scope.quantityLSMGO = [];
                $scope.costLSMGO = [];
                $scope.categoryLSMGO = [];
                
                angular.forEach($scope.data, function(row, idx) {
                    $scope.category.push(row.series);
                    $scope.cost.push(row.cost);
                    $scope.quantity.push(row.quantity);

                });
                
                $scope.chartdata = [ {
                    type : $scope.graphtype,
                    data : $scope.quantity,
                    name : 'Quantity',
                    color : $scope.colors[0],
                    dataLabels : {
                        enabled : true,
                        align : 'center',
                        style : {
                            fontWeight : 'bold',
                            fontSize: '13px',
                            fontFamily: 'Verdana, sans-serif'
                        },
                        color: '#FFFFFF',
                        verticalAlign : 'middle',
                        overflow : true,
                        crop : false,
                        
                    }
                }, {
                    type : $scope.graphtype,
                    data : $scope.cost,
                    name : 'Cost',
                    color : $scope.colors[1],
                    dataLabels : {
                        enabled : true,
                        align : 'center',
                        style : {
                            fontWeight : 'bold',
                            fontSize: '13px',
                            fontFamily: 'Verdana, sans-serif'
                        },
                        color: '#FFFFFF',
                        verticalAlign : 'middle',
                        overflow : true,
                        crop : false,
                      
                    }
                } ];

                
                angular.forEach($scope.dataVLSFO, function(row, idx) {
                    $scope.categoryVLSFO.push(row.series);
                    $scope.costVLSFO.push(row.cost);
                    $scope.quantityVLSFO.push(row.quantity);

                });
                
                $scope.chartdataVLSFO = [ {
                    type : $scope.graphtype,
                    data : $scope.quantityVLSFO,
                    name : 'Quantity',
                    color : $scope.colors[0],
                    dataLabels : {
                        enabled : true,
                        align : 'center',
                        style : {
                            fontWeight : 'bold',
                            fontSize: '13px',
                            fontFamily: 'Verdana, sans-serif'
                        },
                        color: '#FFFFFF',
                        verticalAlign : 'middle',
                        overflow : true,
                        crop : false,
                        
                    }
                }, {
                    type : $scope.graphtype,
                    data : $scope.costVLSFO,
                    name : 'Cost',
                    color : $scope.colors[1],
                    dataLabels : {
                        enabled : true,
                        align : 'center',
                        style : {
                            fontWeight : 'bold',
                            fontSize: '13px',
                            fontFamily: 'Verdana, sans-serif'
                        },
                        color: '#FFFFFF',
                        verticalAlign : 'middle',
                        overflow : true,
                        crop : false,
                      
                    }
                } ];

                
                angular.forEach($scope.dataGO, function(row, idx) {
                    $scope.categoryGO.push(row.series);
                    $scope.costGO.push(row.cost);
                    $scope.quantityGO.push(row.quantity);

                });
                
                $scope.chartdataGO = [ {
                    type : $scope.graphtype,
                    data : $scope.quantityGO,
                    name : 'Quantity',
                    color : $scope.colors[0],
                    dataLabels : {
                        enabled : true,
                        align : 'center',
                        style : {
                            fontWeight : 'bold',
                            fontSize: '13px',
                            fontFamily: 'Verdana, sans-serif'
                        },
                        color: '#FFFFFF',
                        verticalAlign : 'middle',
                        overflow : true,
                        crop : false,
                        
                    }
                }, {
                    type : $scope.graphtype,
                    data : $scope.costGO,
                    name : 'Cost',
                    color : $scope.colors[1],
                    dataLabels : {
                        enabled : true,
                        align : 'center',
                        style : {
                            fontWeight : 'bold',
                            fontSize: '13px',
                            fontFamily: 'Verdana, sans-serif'
                        },
                        color: '#FFFFFF',
                        verticalAlign : 'middle',
                        overflow : true,
                        crop : false,
                      
                    }
                } ];
                
                angular.forEach($scope.dataLSMGO, function(row, idx) {
                    $scope.categoryLSMGO.push(row.series);
                    $scope.costLSMGO.push(row.cost);
                    $scope.quantityLSMGO.push(row.quantity);

                });
                
                
                $scope.chartdataLSMGO = [ {
                    type : $scope.graphtype,
                    data : $scope.quantityLSMGO,
                    name : 'Quantity',
                    color : $scope.colors[0],
                    dataLabels : {
                        enabled : true,
                        align : 'center',
                        style : {
                            fontWeight : 'bold',
                            fontSize: '13px',
                            fontFamily: 'Verdana, sans-serif'
                        },
                        color: '#FFFFFF',
                        verticalAlign : 'middle',
                        overflow : true,
                        crop : false,
                        
                    }
                }, {
                    type : $scope.graphtype,
                    data : $scope.costLSMGO,
                    name : 'Cost',
                    color : $scope.colors[1],
                    dataLabels : {
                        enabled : true,
                        align : 'center',
                        style : {
                            fontWeight : 'bold',
                            fontSize: '13px',
                            fontFamily: 'Verdana, sans-serif'
                        },
                        color: '#FFFFFF',
                        verticalAlign : 'middle',
                        overflow : true,
                        crop : false,
                      
                    }
                } ];
               
                
                console.log($scope.chartdata);
                $scope.activityGraph($scope.chartdata, 'FO Qty & Cost', 'bunkerconsumDataFO', '',  $scope.graphtype, $scope.category, true);
               $scope.activityGraph($scope.chartdataVLSFO, 'VLSFO Qty & Cost', 'bunkerconsumDataVLSFO', '', $scope.graphtype, $scope.categoryVLSFO, true);
               $scope.activityGraph($scope.chartdataGO, 'GO Qty & Cost', 'bunkerconsumDataGO', '', $scope.graphtype, $scope.categoryGO, true);
               $scope.activityGraph($scope.chartdataLSMGO, 'LSMGO Qty & Cost', 'bunkerconsumDataLSMGO', '', $scope.graphtype, $scope.categoryLSMGO, true);
            }).error(function(data) {

            });
        
        }
        
      
        $scope.activityGraph = function(data, xaxis, id, yaxis, type, categories, enabled) {
            $('#' + id).highcharts({
                title : {
                    align : "center",
                    text : ''
                },
                chart : {
                    borderColor : '#000000',
                    borderWidth : 1,
                    type : type

                },
                yAxis : [ {
                    title : {
                        text : yaxis
                    },
                    lineWidth : 1,
                    lineColor : '#000000'
                } ],
                xAxis : {
                    categories : categories,
                    lineWidth : 1,
                    lineColor : '#000000',
                    labels : {
                        enabled : enabled
                    },
                    title : {
                        text : xaxis
                    }
                },
                plotOptions : {
                    column : { //not working
                        colors : [ '#2190C4', '#2B8C3F', '#80A900' ]
                    },
                    pie : { //working here
                        colors : [ '#2190C4', '#2B8C3F', '#80A900' ]
                    }
                },

                series : data
            });
        }

});