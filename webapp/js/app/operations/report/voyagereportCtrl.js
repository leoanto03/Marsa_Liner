'use strict';
app.controller('voyagereportCtrl', function(sharedProperties,$scope, $rootScope, $http, $location,$timeout,$state,$interval, logger, $log, ngDialog, $modal, utilsService, $window,$filter){
    
    $scope.tab='planner';
    $scope.tabclass='tab-pane active';
    $scope.tabfunc=function(name){      
        $scope.tab=name;
        $scope.tabclass='tab-pane active';
    }
    
    $scope.covertDate = function(date) {
        var changeformat = "";
        var str1 = date.split(" ");
        if (str1.length == 2) {
            var str2 = str1[0].split("/");
            if (str2.length == 3) {
                changeformat = str2[1] + "/" + str2[0] + "/" + str2[2];
            }
            changeformat = changeformat + " " + str1[1];
        }

        return changeformat;
    }
    
    
    var date1 = new Date();
    
    for(var i=0;i<5;i++){
      
    }
    $scope.plannergrid=[{port:'USOAK',graph:[65, 59, 80, 81, 56, 55, 40],nopfMoves:2349,avgRestows:56},
    {port:'USOAK',graph:[65, 59, 80, 81, 56, 55, 40],nopfMoves:2349,avgRestows:56}];
    var html="";
    for(var i=0;i<$scope.plannergrid.length;i++){
        
        html=html+"<tr><td>"+$scope.plannergrid[i].port+"</td>"+
           " <td>254</td>"+
            " <td data-sparkline="+$scope.plannergrid[i].graph+"/>"+
            " <td>296</td></tr>";
        
        console.log(html);
        
    }
  // console.log( $('#tbody-sparkline').html());
  //  $('#tbody-sparkline').html(html);
    $scope.labels = ["January", "February", "March", "April", "May", "June", "July"];
    $scope.series = ['Series A', 'Series B'];
    $scope.options = {
                scaleShowLabels : false,
                scaleShowLine : false,
                scaleShowHorizontalLines: true,
                scaleBackdropPaddingX : 0,
                scaleBackdropPaddingY : 0,
                omitXLabels: false,
                omitYLabels: true,
                segmentStrokeColor: "#000000",
                scaleGridLineWidth:0,
                showXAxisLabel:false
                
        };
    $scope.colours= [{ // default
        "fillColor": "rgba(224, 108, 112, 1)",
        "strokeColor": "rgba(207,100,103,1)",
        "pointColor": "rgba(220,220,220,1)",
        "pointStrokeColor": "#fff",
        "pointHighlightFill": "#fff",
        "pointHighlightStroke": "rgba(151,187,205,0.8)",
       
      }];
    $scope.onClick = function (points, evt) {
      console.log(points, evt);
    };
    
   
    $scope.get_chart= function(type,data) {
     //   console.log(JSON.stringify(data));
         var result={ 
            chart:{
                renderTo: 'container',
                margin:[0, 0, 0, 0],
                backgroundColor:'transparent'
            },
            title:{
            text:''
        },
        credits:{
            enabled:false
        },
        xAxis:{
        //    categories: ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec'],
            labels:{
                enabled:false
            }
        },
        yAxis:{
            maxPadding:0,
            minPadding:0,
            gridLineWidth: 0,
            endOnTick:false,
            labels:{
                enabled:false
            }
        },
        legend:{
            enabled:false
        },
       
        plotOptions:{
            series:{
                cursor: 'pointer',
                point: {
                    events: {
                        click: function() {
                            alert ('Category: '+ this.category +', value: '+ this.y);
                        }
                    }
                }
            }
        },
        series: [{type:type,
            lineColor: '#0000FF',//#000080
            fillColor: 'white',
            data:data,
            marker: {
                fillColor: '#C71585',
                lineWidth:0,
                lineColor: Highcharts.getOptions().colors[0]
            }
        }]};
     
         return result;
     };
   
     $http.get('app/voyageReport/getLineChart').success(function(datas) {
         $scope.linechart  = datas.lVoyageReport;
         console.log( $scope.linechart);
         $scope.labels = [];
         $scope.data = [];
         
         angular.forEach($scope.linechart, function(list, index) {
             $scope.colorsold = ['#C71585','#0000FF','#8A2BE2','#FF7F50','#008B8B','#FF69B4','#483D8B','#2F4F4F','#1E90FF','#FFD700','#4B0082','#00FFFF'];
             
             $scope.colors = ['#0000FF','#800000','#4682B4','#D2691E','#483D8B','#B8860B','#008080','#B22222','#C71585','#4B0082','#808000','#00FFFF'];
        /*   var data=  {
                 value: list.noofmoves,
                 color:'#F7464A',
                 highlight: '#FF5A5E',
                 label: 'Red'
               }*/
             $scope.data.push(list.noofmoves);
             
             $scope.labels.push(list.port);
           
         });
         
     }).error(function(data) {

     });
     
     $scope.linechart
  

  
});


