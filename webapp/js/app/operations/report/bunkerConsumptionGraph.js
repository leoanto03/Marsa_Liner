
app.controller('bunkerConsumptionGraph', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter,$timeout) {
    
    $scope.tabclass = 'tab-pane active';
    $scope.SetIFrame = function(name) {
        $scope.tab = name;
        $scope.tabclass = 'tab-pane active';
    }
    $scope.bunkerConsumption = {
            vesselId : '',
            labelName : '',
            validFrom :'',
            validTo : '',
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
    
   $scope.priceSlider = {
     
    }
    
    $(document).ready(function () {
        $("#slider1").slider({
            range: "min",
            animate: true,
            value: 1,
            min: 0,
            max: 100,
            step: 1,
            slide: function (event, ui) {
                update(1, ui.value); //changed
            }
        });
        //Added, set initial value.
        $("#amount1").val(0);
        $("#amount-label1").text(0);
        update();
    });
    
    $(document).ready(function () {
        $("#slider2").slider({
            range: "min",
            animate: true,
            value: 1,
            min: 0,
            max: 100,
            step: 1,
            slide: function (event, ui) {
                update(2, ui.value); //changed
            }
        });
        //Added, set initial value.
        $("#amount2").val(0);
        $("#amount-label2").text(0);
        update();
    });
    
    $(document).ready(function () {
        $("#slider3").slider({
            range: "min",
            animate: true,
            value: 1,
            min: 0,
            max: 100,
            step: 1,
            slide: function (event, ui) {
                update(3, ui.value); //changed
            }
        });
        //Added, set initial value.
        $("#amount3").val(0);
        $("#amount-label3").text(0);
        update();
    });
    
    $(document).ready(function () {
        $("#slider4").slider({
            range: "min",
            animate: true,
            value: 1,
            min: 0,
            max: 100,
            step: 1,
            slide: function (event, ui) {
                update(4, ui.value); //changed
            }
        });
        //Added, set initial value.
        $("#amount4").val(0);
        $("#amount-label4").text(0);
        update();
    });

    //changed. now with parameter
    function update(slider, val) {
        //changed. Now, directly take value from ui.value. if not set (initial, will use current value.)
        if (slider == undefined) {
            var $amount = 0;
        } else if( slider == 1){
            var $amount = slider == 1 ? val : $("#amount1").val();
        }else if( slider == 2){
            var $amount = slider == 2 ? val : $("#amount2").val();
        }else if( slider == 3){
            var $amount = slider == 3 ? val : $("#amount3").val();
        }else if( slider == 4){
            var $amount = slider == 4 ? val : $("#amount4").val();
        }
        
        if (slider == undefined) {
            for( var i=0;i<5;i++){
                $("#amount"+i).val($amount);
                $("#amount-label"+i).text($amount); 
                $('#slider'+i+' a').html('<label>' + $amount + '</label><div class="ui-slider-label-inner"></div>');
            }
        }else{
        $("#amount"+slider).val($amount);
        $("#amount-label"+slider).text($amount);
        $('#slider'+slider+' a').html('<label>' + $amount + '</label><div class="ui-slider-label-inner"></div>');
        }

    }
    
    $scope.eventGroupList = [ {"id" : "All","text" : "All"}];
    
//     $scope.fetchbunkerConsumtion = function(bunkerConsumption) {
//        debugger;
//        $scope.bunkerConsumption.vesselId = bunkerConsumption.vesselId;
//        $scope.bunkerConsumption.validFrom = $("#validFrom").val();
//        $scope.bunkerConsumption.validTo = $("#validTo").val();
//        
//        var xAxis= {
//                min: -0.5,
//                max: 5.5
//            };
//            var yAxis= {
//                min: 0
//            };
//            var  title= {
//                text: 'Bunker Consumption Chart'
//            };
//        var  series= [{
//            type: 'Avg ME (MT/24 hrs)',
//             name: 'Regression Line', 
//            data: [[0, 1.11], [5, 4.51]],
//            marker: {
//                enabled: false
//            },
//            states: {
//                hover: {
//                    lineWidth: 0
//                }
//            },
//            enableMouseTracking: false
//        }, {
//            type: 'Perf Speed Knots',
//             name: 'Observations', 
//            data: [1, 1.5, 2.8, 3.5, 3.9, 4.2],
//            marker: {
//                radius: 4
//            }
//        }]
//        
//        var json = {};
//        json.title = title;
//       /* json.subtitle = subtitle;*/
//        json.xAxis = xAxis;
//        json.yAxis = yAxis;
//        json.series = series;
//      /*  json.credits = credits;
//        json.tooltip = tooltip;
//        json.plotOptions = plotOptions;*/
//        $('#bunkerRate').highcharts(json);
//        
//       /* if ($scope.bunkerConsumption.vesselId == '')  {
//            logger.logError("Select Vessel ..!");
//        }  else if($scope.bunkerConsumption.validFrom == ''){
//            logger.logError("Select From Date ..!");
//        } else if($scope.bunkerConsumption.validTo == ''){
//            logger.logError("Select To Date ..!");
//        }
//        else{
//            
//         //   $scope.createbunkerConsumptionReport();
//            $http.post('app/bunkerReport/getBunkerConsumptionValues', $scope.bunkerConsumption).success(function(datas) {
//debugger;
//var finalList = datas.chartBean.lFinalList;
//$scope.finalListQty = finalList;
//$scope.createbunkerConsumptionReport();
//             
//        }).error(function(datas) {
//            logger.logError("Error");
//        });
//            
//            var xAxis= {
//                    min: -0.5,
//                    max: 5.5
//                };
//                var yAxis= {
//                    min: 0
//                };
//                var  title= {
//                    text: 'Bunker Consumption Chart'
//                };
//            var  series= [{
//                type: 'Avg ME (MT/24 hrs)',
//                 name: 'Regression Line', 
//                data: [[0, 1.11], [5, 4.51]],
//                marker: {
//                    enabled: false
//                },
//                states: {
//                    hover: {
//                        lineWidth: 0
//                    }
//                },
//                enableMouseTracking: false
//            }, {
//                type: 'Perf Speed Knots',
//                 name: 'Observations', 
//                data: [1, 1.5, 2.8, 3.5, 3.9, 4.2],
//                marker: {
//                    radius: 4
//                }
//            }]
//            
//            var json = {};
//            json.title = title;
//            json.subtitle = subtitle;
//            json.xAxis = xAxis;
//            json.yAxis = yAxis;
//            json.series = series;
//            json.credits = credits;
//            json.tooltip = tooltip;
//            json.plotOptions = plotOptions;
//            $('#bunkerRate').highcharts(json);
//            
//        }*/
//    }
    
    
    
//    $scope.createbunkerConsumptionReport = function() {
//
//        $scope.speedList = [];
//        debugger;
//        $scope.labelName = [];
//       /* angular.forEach($scope.finalListQty, function(row, index) {
//            debugger;
//            console.log(row.vesselName);
//            $scope.labelName.push(row.vesselName);
//                    $scope.speedList.push(parseFloat(row.avg_spd));
//        });*/
//
//
//        var xAxis= {
//             min: -0.5,
//             max: 5.5
//         };
//         var yAxis= {
//             min: 0
//         };
//         var  title= {
//             text: 'Bunker Consumption Chart'
//         };
//     /*    var subtitle ={
//                 
//         };
//         var credits = {
//                 
//         };
//         var tooltip ={
//                 
//         };
//         var plotOptions={
//                 
//         };*/
//         var  series= [{
//             type: 'Avg ME (MT/24 hrs)',
//              name: 'Regression Line', 
//             data: [[0, 1.11], [5, 4.51]],
//             marker: {
//                 enabled: false
//             },
//             states: {
//                 hover: {
//                     lineWidth: 0
//                 }
//             },
//             enableMouseTracking: false
//         }, {
//             type: 'Perf Speed Knots',
//              name: 'Observations', 
//             data: [1, 1.5, 2.8, 3.5, 3.9, 4.2],
//             marker: {
//                 radius: 4
//             }
//         }]
//         
//         var json = {};
//         json.title = title;
//        /* json.subtitle = subtitle;*/
//         json.xAxis = xAxis;
//         json.yAxis = yAxis;
//         json.series = series;
//       /*  json.credits = credits;
//         json.tooltip = tooltip;
//         json.plotOptions = plotOptions;*/
//         $('#bunkerRate').highcharts(json);
//        } 
          

    
    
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
            debugger;
            var finalList = datas.chartBean.lFinalList;
            $scope.finalListQty = finalList;
            $scope.createbunkerConsumptionReport();
                         
                    }).error(function(datas) {
                        logger.logError("Error");
                    });
              
   
    }
    }
    
    
    $scope.createbunkerConsumptionReport=function(){
        $scope.speedList = [];
        $scope.consumptionList = [];
        
        $scope.minspeedList = [];
        $scope.maxspeedList = [];
        $scope.minconsumptionList = [];
        $scope.maxconsumptionList = [];
      debugger;
      $scope.labelName = [];
     angular.forEach($scope.finalListQty, function(row, index) {
         
                  $scope.speedList.push(parseFloat(row.avg_spd).toFixed(2));
                  $scope.consumptionList.push(parseFloat(row.avg).toFixed(2));
                  
                  $scope.minspeedList.push(parseFloat(row.minavg_spd).toFixed(2));
                  $scope.maxspeedList.push(parseFloat(row.maxavg_spd).toFixed(2));
                  $scope.minconsumptionList.push(parseFloat(row.minavg).toFixed(2));
                  $scope.maxconsumptionList.push(parseFloat(row.maxavg).toFixed(2));
      });
      
     var minspeed = parseFloat($scope.minspeedList[0]);
     var maxspeed = parseFloat($scope.maxspeedList[0]);
     var minconsumptionList = parseFloat($scope.minconsumptionList[0]);
     var maxconsumptionList = parseFloat($scope.maxconsumptionList[0]);
     
     var tmp1 = [];
     var tmp2 = [];
      
     var array1 =[];
     tmp1.push(minspeed);
     tmp1.push(minconsumptionList);
     tmp2.push(maxspeed);
     tmp2.push(maxconsumptionList);
     array1.push(tmp1);
     array1.push(tmp2);
     
         var array = [];
         for(var i=0; i<$scope.speedList.length; i++) {
             for(var j=0; j<$scope.consumptionList.length; j++) {
                 if(i === j) {
                     var tmp = [];
                     tmp.push(parseFloat($scope.speedList[i]));
                     tmp.push(parseFloat($scope.consumptionList[i]));
                     array.push(tmp);
                 }
             }
         }
         
     debugger;
        console.log(array);
      /*  Highcharts.chart('bunkerRate', {*/
            var xAxis= {
                min: minspeed,
              /*  max: maxspeed,*/
                title : {
                    text : 'Perf. Speed (Knots) '
                },
                stackLabels : {
                    enabled : true,
                    style : {
                        fontWeight : 'bold',
                        color : (Highcharts.theme && Highcharts.theme.textColor) || 'red'
                    }
                }
                
                
            };
            var yAxis= {
                min: minconsumptionList,
                title : {
                    text : 'Avg ME (MT/24 hrs )'
                },
                stackLabels : {
                    enabled : true,
                    style : {
                        fontWeight : 'bold',
                        color : (Highcharts.theme && Highcharts.theme.textColor) || 'blue'
                    }
                }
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
                    enabled : true
                };
           var title= {
                text: 'Bunker Consumption Graph'
            };
             var  series= [{
                type: 'line',
                name: 'Regression Line',
                 data: array1,
                marker: {
                    enabled: true
                },
                states: {
                    hover: {
                        lineWidth: 0
                    }
                },
                enableMouseTracking: true
            }, {
                type: 'scatter',
                name: 'Observations',
                data:  array ,
                marker: {
                    radius: 4
                }
            }];  
            
                    
                 
            
            var json = {};
            //json.chart = chart;
            json.title = title;
            json.xAxis = xAxis;
            json.yAxis = yAxis;
           // json.legend = legend;
          //  json.tooltip = tooltip;
            json.plotOptions = plotOptions;
            json.credits = credits;
            json.series = series;
            $('#bunkerRate').highcharts(json);
    };
 });

 
