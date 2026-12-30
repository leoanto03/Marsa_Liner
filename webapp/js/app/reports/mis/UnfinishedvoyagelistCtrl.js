
app.controller('unfinisedvoyagelistCtrl', function($scope,$filter, $window, $modal, $http, $stateParams,$rootScope,$timeout,$location,ngDialog,logger, $injector,sharedProperties,toaster,$controller, $state ) {
  
    $scope.hideUploadIcon = true;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;
    $scope.revandcost=false;
    $scope.searchList = [];
    $scope.costList=[];
    $scope.bean = { fromDate:'', toDate : '', filePath: '',fileName:'' }
    $scope.showContainerTable = [];
    $scope.unfinised = {
            month : '',
            year : '',
            
                filePath:'',
                fileName:'',
                    closeDate:'',
                    unfinised:'',
                    company:'',
                   flag:false,
                   revenueflag:false
    }
    
   /* $('#closeDateTime').datetimepicker({
        format : 'DD/MM/YYYY'
    })*/
    
     /*$('#closeDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false,
        
    });*/
    
    $scope.monthList = [];
    $scope.costPeriod=[];
    $scope.cmrevebillData=[];
    $scope.cmreveaccuData=[];
    $scope.dfcmrevebillData=[];
    $scope.dfcmreveaccuData=[];
    $scope.chartercostDat=[];
    $scope.bunkerData=[];
    $scope.insuranceData=[];
    $scope.portcostData=[];
    $scope.agencycostData=[];
    $scope.sharejvData=[];
    $scope.slocostData=[];
  
    var month = {};
    month.id = 1;
    month.text = 'Month';
    $scope.monthList.push(month);

    month = {};
    month.id = 2;
    month.text = 'Year';
    $scope.monthList.push(month);
    
    $scope.closedatechange=function(closeDate){
        if(closeDate!=''&&closeDate!=null&&closeDate!=undefined){
        $scope.revandcost=false;
        }
    }
    
    $scope.monyerchange=function(month){
        if(month!=''&&month!=null&&month!=undefined){
        $scope.revandcost=false;
        }
    }

   /* month = {};
    month.id = 3;
    month.text = 'March';
    $scope.monthList.push(month);

    month = {};
    month.id = 4;
    month.text = 'April';
    $scope.monthList.push(month);

    month = {};
    month.id = 5;
    month.text = 'May';
    $scope.monthList.push(month);
    
    month = {};
    month.id = 6;
    month.text = 'June';
    $scope.monthList.push(month);
    
    month = {};
    month.id = 7;
    month.text = 'July';
    $scope.monthList.push(month);
    
    month = {};
    month.id = 8;
    month.text = 'August';
    $scope.monthList.push(month);
    
    month = {};
    month.id = 9;
    month.text = 'September';
    $scope.monthList.push(month);
    
    month = {};
    month.id = 10;
    month.text = 'October';
    $scope.monthList.push(month);
    
    month = {};
    month.id = 11;
    month.text = 'November';
    $scope.monthList.push(month);
    
    month = {};
    month.id = 12;
    month.text = 'December';
    $scope.monthList.push(month);*/
    
    
    $scope.yearList = [];
    for (var i = 2015; i <= 2025; i++) {
        var year = {};
        year.id = i;
        year.text = '' + i;
        $scope.yearList.push(year);
    }
    
    /*$scope.$watch('unfinised.closeDate',function(newValue, oldValue){
        if(newValue!=''&&newValue!=null&&newValue!=undefined){
            $scope.revandcost=false;
            }
        
    });*/
    $scope.$watch('unfinised.month',function(newValue, oldValue){
        if(newValue!=''&&newValue!=null&&newValue!=undefined){
            $scope.revandcost=false;
            }
        
    });
 
    

    
    $http.post('app/unfinisedvoyagereport/barValues', $scope.unfinised).success(function(data) {
        
        if(data.cmrevebill.length >0){
            $.each(data.cmrevebill, function( index, value ) {
                $scope.cmrevebillData.push(parseInt(value.cmrevbill));
            });
        }
        
        if(data.cmreveaccu.length >0){
            $.each(data.cmreveaccu, function( index, value ) {
                $scope.cmreveaccuData.push(parseInt(value.cmrevaccu));
            });
        }
        
        if(data.dfcmrevebill.length >0){
            $.each(data.dfcmrevebill, function( index, value ) {
                $scope.dfcmrevebillData.push(parseInt(value.dfcmrvebill));
            });
        }
        
        if(data.dfcmreveaccu.length >0){
            $.each(data.dfcmreveaccu, function( index, value ) {
                $scope.dfcmreveaccuData.push(parseInt(value.dfcmrveacc));
            });
        }
        
        $scope.container1();  
        
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
 
    
    $http.post('app/unfinisedvoyagereport/barValuescost', $scope.unfinised).success(function(data) {
        
        if(data.chartercost.length >0){
            $.each(data.chartercost, function( index, value ) {
                $scope.chartercostData.push(parseInt(value.charter_cost));
            });
        }
        
        if(data.bunker.length >0){
            $.each(data.bunker, function( index, value ) {
                $scope.bunkerData.push(parseInt(value.bunkers));
            });
        }
        
        if(data.insurance.length >0){
            $.each(data.insurance, function( index, value ) {
                $scope.insuranceData.push(parseInt(value.insurence));
            });
        }
        
        if(data.portcost.length >0){
            $.each(data.portcost, function( index, value ) {
                $scope.portcostData.push(parseInt(value.port_cost));
            });
        }
        
        if(data.agencycost.length >0){
            $.each(data.agencycost, function( index, value ) {
                $scope.agencycostData.push(parseInt(value.agency_cost));
            });
        }
        
        if(data.sharejv.length >0){
            $.each(data.sharejv, function( index, value ) {
                $scope.sharejvData.push(parseInt(value.sharejvs));
            });
        }
        
        if(data.slocost.length >0){
            $.each(data.slocost, function( index, value ) {
                $scope.slocostData.push(parseInt(value.slocosts));
            });
        }
        
        $scope.container2();  
        
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    $scope.flag=false;
    $scope.revenueflag=false;
    $scope.$watchCollection('[unfinised.closeDate,unfinised.company]', function(value, oldValue) {
    	$http.post('app/unfinisedvoyagereport/flagcheck',$scope.unfinised).success(function(data) {
    		$scope.unfinised.flag=data.flag
    		$scope.flag=data.flag
    		$scope.unfinised.revenueflag=data.revenueflag
    		$scope.revenueflag=data.revenueflag
    		
    	 });
    });
    //cost_period for revenue chart 
    $http.post('app/unfinisedvoyagereport/yearandmonth',$scope.unfinised).success(function(data) {
        
        
        $.each(data.showyearandmonth, function( index, value ) {
            $scope.costPeriod.push(value.mmdisp);    
            
        });  
        console.log($scope.costPeriod);
         $scope.container1(); 
         $scope.container2(); 
    });

    $scope.container1 = function() {
        Highcharts.setOptions({
            lang: {
              thousandsSep: ','
            }
          });
    
         var data1 = $scope.cmrevebillData;
         var data2 = $scope.cmreveaccuData;
         var data3 = $scope.dfcmrevebillData;
         var data4 = $scope.dfcmreveaccuData;
         
         
         
         
         
         var sums = Object.keys(data1).map(i => {
           return data1[i] + data2[i] + data3[i] + data4[i];
         });

         //sums.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",");

        
              
              
                   Highcharts.chart('container1', {
                           chart: {    
                                
                               type: 'column'
                                   
                           },
                           title: {
                               x: 20,
                               y:5,
                               text: 'ROB REVENUE',
                              style:{
                                    
                                   fontWeight: 'bold',
                                   fontSize: "20px",
                               }
                           },
                          credits: {
                               enabled: false
                             },
                           xAxis: {
                              // categories: ['OCT20','NOV20','DEC20','JAN21','FEB21','MAR21','APR21','MAY21','JUN21','JUL21','AUG21','SEP21']
                               categories :$scope.costPeriod
                           },

                          yAxis: { // Primary yAxis
                               labels: {
                                    formatter:function() {
                                       var dollarIndianLocale = Intl.NumberFormat('USD');
                                         return dollarIndianLocale.format(this.value);
                                       },
                                   style: {
                                       color: Highcharts.getOptions().colors[1]
                                   } 
                               },
                               min: 0,
                               tickInterval: 20000,
                               title: {
                                   text: 'USD',
                                  fontWeight: 'bold',
                                   style: {
                                       color: Highcharts.getOptions().colors[1]
                                   }
                               },
                            //tickPositions: [0,20000,40000,60000,80000,100000,120000,140000,160000,180000,200000,]

                           },
                               
                           legend: {
                               align: 'left',
                               verticalAlign: 'top',
                               x:20,
                               floating: true,
                               backgroundColor:
                               Highcharts.defaultOptions.legend.backgroundColor ,
                               borderColor: '#CCC',
                               borderWidth: 0,
                               shadow: false,                  
                              marker: {
                                   symbol: 'square'
                               }
                           },
                           
                            tooltip: {
                            /*  headerFormat: '<b>{point.x}</b><br/>',
                              thousandsSep: ',',
                               pointFormat: '{series.name}:{point.y:,.0f}<br/>Total:{point.total}' ,*/
                               /* shared: true,
                               formatter: function() {
                                 return `
                                       <table>
                                       <tr>
                                           <td>{points.series.name}:</td><td>${this.points[0].y}</td>
                                       </tr>
                                        
                                       <tr>
                                           <td><b>Total0:</b></td><td>${this.points[0].total }</td>
                                       </tr>
                                       <tr>
                                           <td><b>Total1:</b></td><td>${this.points[1].total}</td>
                                       </tr>
                                        <tr>
                                           <td><b>Total2:</b></td><td>${this.points[2].total }</td>
                                       </tr>
                                       <tr>
                                           <td><b>Total3:</b></td><td>${this.points[3].total}</td>
                                       </tr>
                                     </table>`
                               }, 
                                useHTML: true*/
                               headerFormat: '<b> {point.x}</b><br/>',
                                thousandsSep: ',',
                               pointFormat: '{point.y:,.0f}',
                              pointFormatter: function () {
                                return this.series.name + ': ' + this.y.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",");
                              }
                             
                           } ,  
                         /* tooltip: {
                               formatter: function() {
                                   var s = '<b>'+ this.x +'</b>',
                                       sum = 0;
                                   
                                   $.each(this.points, function(i, point) {
                                       s += '<br/>'+ point.series.name +': '+
                                           point.y ;
                                       sum += point.y;
                                   });
                                   
                                   s += '<br/>Total: '+sum
                                   
                                   return s;
                               },
                               shared: true
                           }, */
                           plotOptions: {
                               column: {
                                   stacking: 'normal',
                                   dataLabels: {
                                       enabled: false
                                   }
                               },
                               series: {
                                   
                               } 
                               
                           },
                           series: [{                                  
                               name: 'CM RevenueBilled',
                            cursor: 'pointer',
                                allowPointSelect: false,
                               events: {
                                   click: function(e) {
                                       $("#container1").hide();
                                       $("#containerTable").show();
                                       
                                        $http.post('app/unfinisedvoyagereport/showContainerTable1',$scope.unfinised).success(function(response) {
                                            
                                              $scope.showContainerTable1 = response.showContainerTable1;
                                         });
                                        
                                   }
                               }, 
                               data:data1
                               
                              
                           }, {
                               name: 'CM Accural',
                        cursor: 'pointer',
                                allowPointSelect: false,
                               events: {
                                   click: function(e) {
                                       $("#container1").hide();
                                       $("#containerTable1").show();
                                       
                                        $http.post('app/unfinisedvoyagereport/showContainerTable2',$scope.unfinised).success(function(response) {
                                            
                                              $scope.showContainerTable2 = response.showContainerTable2;
                                         });
                                   }
                               }, 
                            
                               data:data2 
                           }, {
                               name: 'DFCM RevenueBilled',
                              cursor: 'pointer',
                                allowPointSelect: false,
                               events: {
                                   click: function(e) {
                                       $("#container1").hide();
                                       $("#containerTable2").show();
                                       
                                        $http.post('app/unfinisedvoyagereport/showContainerTable3',$scope.unfinised).success(function(response) {
                                            
                                              $scope.showContainerTable3 = response.showContainerTable3;
                                         });
                                   }
                               }, 
                               data: data3
                           },{
                               name: 'DFCM RevenueAccural',
                              cursor: 'pointer',
                                allowPointSelect: false,
                               events: {
                                   click: function(e) {
                                       $("#container1").hide();
                                       $("#containerTable3").show();
                                       
                                        $http.post('/app/unfinisedvoyagereport/showContainerTable4',$scope.unfinised).success(function(response) {
                                            
                                              $scope.showContainerTable4 = response.showContainerTable4;
                                         });
                                   }
                               },
                               data:data4
                           }
                           ]
                       }); 
    
       
    }
    
    $scope.chartercostData=[];
    $scope.bunkerData=[];
    $scope.insuranceData=[];
    $scope.portcostData=[];
    $scope.agencycostData=[];
    $scope.sharejvData=[];
    $scope.slocostData=[];
    
    $scope.container2 = function() {
        Highcharts.setOptions({
            lang: {
              thousandsSep: ','
            }
          });
    
         var data1 = $scope.chartercostDat;
         var data2 = $scope.bunkerData;
         var data3 = $scope.insuranceData;
         var data4 = $scope.portcostData;
         var data5 = $scope.agencycostData;
         var data6 = $scope.sharejvData;
         var data7 = $scope.slocostData;
         
         
         
         
         var sums = Object.keys(data1).map(i => {
           return data1[i] + data2[i] + data3[i] + data4[i]+data5[i]+data6[i]+data7[i];
         });

         //sums.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",");

        
              
              
                   Highcharts.chart('container2', {
                           chart: {    
                                
                               type: 'column'
                                   
                           },
                           title: {
                               x: 20,
                               y:5,
                               text: 'ROB COST',
                              style:{
                                    
                                   fontWeight: 'bold',
                                   fontSize: "20px",
                               }
                           },
                          credits: {
                               enabled: false
                             },
                           xAxis: {
                              // categories: ['OCT20','NOV20','DEC20','JAN21','FEB21','MAR21','APR21','MAY21','JUN21','JUL21','AUG21','SEP21']
                               categories :$scope.costPeriod
                           },

                          yAxis: { // Primary yAxis
                               labels: {
                                    formatter:function() {
                                       var dollarIndianLocale = Intl.NumberFormat('USD');
                                         return dollarIndianLocale.format(this.value);
                                       },
                                   style: {
                                       color: Highcharts.getOptions().colors[1]
                                   } 
                               },
                               min: 0,
                               tickInterval: 20000,
                               title: {
                                   text: 'USD',
                                  fontWeight: 'bold',
                                   style: {
                                       color: Highcharts.getOptions().colors[1]
                                   }
                               },
                            //tickPositions: [0,20000,40000,60000,80000,100000,120000,140000,160000,180000,200000,]

                           },
                               
                           legend: {
                               align: 'left',
                               verticalAlign: 'top',
                               x:14,
                               floating: true,
                               backgroundColor:
                               Highcharts.defaultOptions.legend.backgroundColor ,
                               borderColor: '#CCC',
                               borderWidth: 0,
                               shadow: false,                  
                              marker: {
                                   symbol: 'square'
                               }
                           },
                           
                            tooltip: {
                            /*  headerFormat: '<b>{point.x}</b><br/>',
                              thousandsSep: ',',
                               pointFormat: '{series.name}:{point.y:,.0f}<br/>Total:{point.total}' ,*/
                               /* shared: true,
                               formatter: function() {
                                 return `
                                       <table>
                                       <tr>
                                           <td>{points.series.name}:</td><td>${this.points[0].y}</td>
                                       </tr>
                                        
                                       <tr>
                                           <td><b>Total0:</b></td><td>${this.points[0].total }</td>
                                       </tr>
                                       <tr>
                                           <td><b>Total1:</b></td><td>${this.points[1].total}</td>
                                       </tr>
                                        <tr>
                                           <td><b>Total2:</b></td><td>${this.points[2].total }</td>
                                       </tr>
                                       <tr>
                                           <td><b>Total3:</b></td><td>${this.points[3].total}</td>
                                       </tr>
                                     </table>`
                               }, 
                                useHTML: true*/
                               headerFormat: '<b> {point.x}</b><br/>',
                                thousandsSep: ',',
                               pointFormat: '{point.y:,.0f}',
                              pointFormatter: function () {
                                return this.series.name + ': ' + this.y.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",");
                              }
                             
                           } ,  
                         /* tooltip: {
                               formatter: function() {
                                   var s = '<b>'+ this.x +'</b>',
                                       sum = 0;
                                   
                                   $.each(this.points, function(i, point) {
                                       s += '<br/>'+ point.series.name +': '+
                                           point.y ;
                                       sum += point.y;
                                   });
                                   
                                   s += '<br/>Total: '+sum
                                   
                                   return s;
                               },
                               shared: true
                           }, */
                           plotOptions: {
                               column: {
                                   stacking: 'normal',
                                   dataLabels: {
                                       enabled: false
                                   }
                               },
                               series: {
                                   
                               } 
                               
                           },
                           series: [{                                  
                               name: 'Charter Cost',
                            cursor: 'pointer',
                                allowPointSelect: false,
                               events: {
                                   click: function(e) {
                                       $("#container2").hide();
                                       $("#showContainerTablecost1").show();
                                       
                                        $http.post('app/unfinisedvoyagereport/showContainerTablecost1',$scope.unfinised).success(function(response) {
                                            
                                              $scope.showContainerTablecostcharter = response.showContainerTablecostcharter;
                                         });
                                        
                                   }
                               }, 
                               data:data1
                               
                              
                           }, {
                               name: 'Bunker',
                        cursor: 'pointer',
                                allowPointSelect: false,
                               events: {
                                   click: function(e) {
                                       $("#container2").hide();
                                       $("#showContainerTablecost2").show();
                                       
                                        $http.post('app/unfinisedvoyagereport/showContainerTablecost2',$scope.unfinised).success(function(response) {
                                            
                                              $scope.showContainerTablebunker = response.showContainerTablebunker;
                                         });
                                   }
                               }, 
                            
                               data:data2 
                           }, {
                               name: 'Insurance',
                              cursor: 'pointer',
                                allowPointSelect: false,
                               events: {
                                   click: function(e) {
                                       $("#container2").hide();
                                       $("#showContainerTablecost3").show();
                                       
                                        $http.post('app/unfinisedvoyagereport/showContainerTablecost3',$scope.unfinised).success(function(response) {
                                            
                                              $scope.showContainerTableinsurance = response.showContainerTableinsurance;
                                         });
                                   }
                               }, 
                               data: data3
                           },{
                               name: 'PortCost',
                              cursor: 'pointer',
                                allowPointSelect: false,
                               events: {
                                   click: function(e) {
                                       $("#container2").hide();
                                       $("#showContainerTablecost4").show();
                                       
                                        $http.post('/app/unfinisedvoyagereport/showContainerTablecost4',$scope.unfinised).success(function(response) {
                                            
                                              $scope.showContainerTableport = response.showContainerTableport;
                                         });
                                   }
                               },
                               data:data4
                           },
                           {
                               name: 'AgencyCost',
                              cursor: 'pointer',
                                allowPointSelect: false,
                               events: {
                                   click: function(e) {
                                       $("#container2").hide();
                                       $("#showContainerTablecost5").show();
                                       
                                        $http.post('/app/unfinisedvoyagereport/showContainerTablecost5',$scope.unfinised).success(function(response) {
                                            
                                              $scope.showContainerTableagency = response.showContainerTableagency;
                                         });
                                   }
                               },
                               data:data5
                           },
                           {
                               name: 'ShareJv',
                              cursor: 'pointer',
                                allowPointSelect: false,
                               events: {
                                   click: function(e) {
                                       $("#container2").hide();
                                       $("#showContainerTablecost6").show();
                                       
                                        $http.post('/app/unfinisedvoyagereport/showContainerTablecost6',$scope.unfinised).success(function(response) {
                                            
                                              $scope.showContainerTablesharejv = response.showContainerTablesharejv;
                                         });
                                   }
                               },
                               data:data6
                           },
                           {
                               name: 'SlotCost',
                              cursor: 'pointer',
                                allowPointSelect: false,
                               events: {
                                   click: function(e) {
                                       $("#container2").hide();
                                       $("#showContainerTablecost7").show();
                                       
                                        $http.post('/app/unfinisedvoyagereport/showContainerTablecost7',$scope.unfinised).success(function(response) {
                                            
                                              $scope.showContainerTableslot = response.showContainerTableslot;
                                         });
                                   }
                               },
                               data:data7
                           }
                       
                           ]
                       }); 
    
       
    }

    $scope.viewReport = function(){
       // $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy 23:59');
        if ($scope.unfinised.closeDate != null && $scope.unfinised.closeDate != '' && $scope.unfinised.closeDate != undefined) {
            $http.post('app/unfinisedvoyagereport/viewReport', $scope.unfinised).success(function(datas) {
                    if (datas.listBean != null && datas.listBean.length > 0) {
                        $scope.searchList = datas.listBean; 
                        $scope.costList = datas.costBean; 
                        $scope.revandcost=true;
                    }
                   }).error(function(datas) {
                       logger.logError("Error Please Try Again");
               });
        }else {
            logger.logError("Please select the ClosingDate");
        }
    }
    
    
    $scope.exportunfinisedvoyagereportuf = function(unfinised) {
        
        // $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy');
         
       //  $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy 23:59');

         if ($scope.unfinised.closeDate != null && $scope.unfinised.closeDate != '' && $scope.unfinised.closeDate != undefined) {

             $http.post('app/unfinisedvoyagereport/generateExcelReportuf', $scope.unfinised).success(function(data) {
                 if (data.success == true) {
                     logger.logSuccess("Report Exported successfully!");
                     $scope.unfinised.filePath = "filePath/" + data.fileName;
                     $scope.unfinised.fileName = data.fileName;
                     $timeout(function() {
                         $('#excelExportunfinised').simulateClick('click')
                     }, 100);
                 }
             }).error(function(data) {
                 logger.logError("Error Please Try Again");
             });
         } else {
             logger.logError("Please select the ClosingDate");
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
    
  
    
    $scope.exportunfinisedvoyagereport = function(unfinised) {
        
       // $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy');
        
      //  $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy 23:59');

        if ($scope.unfinised.closeDate != null && $scope.unfinised.closeDate != '' && $scope.unfinised.closeDate != undefined) {

            $http.post('app/unfinisedvoyagereport/generateExcelReport', $scope.unfinised).success(function(data) {
                if (data.success == true) {
                    logger.logSuccess("Report Exported successfully!");
                    $scope.unfinised.filePath = "filePath/" + data.fileName;
                    $scope.unfinised.fileName = data.fileName;
                    $timeout(function() {
                        $('#excelExportunfinised').simulateClick('click')
                    }, 100);
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {
            logger.logError("Please select the ClosingDate");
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
    
    $scope.exportunfinisedvoyagesummaryreport = function(unfinised) {
        
        // $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy');
         
       //  $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy 23:59');

         if ($scope.unfinised.closeDate != null && $scope.unfinised.closeDate != '' && $scope.unfinised.closeDate != undefined) {
             
             $http.post('app/unfinisedvoyagereport/generateExcelSummaryReport', $scope.unfinised).success(function(data) {
                 if (data.success == true) {
                     logger.logSuccess("Report Exported successfully!");
                     $scope.unfinised.filePath = "filePath/" + data.fileName;
                     $scope.unfinised.fileName = data.fileName;
                     $timeout(function() {
                         $('#excelExportunfinisedsummary').simulateClick('click')
                     }, 100);
                 }
             }).error(function(data) {
                 logger.logError("Error Please Try Again");
             });
         } else {
             logger.logError("Please select the ClosingDate");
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
     
     $scope.exportunfinisedvoyagesummaryreportrevenue = function(unfinised) {
         
         // $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy');
          
        //  $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy 23:59');

          if ($scope.unfinised.closeDate != null && $scope.unfinised.closeDate != '' && $scope.unfinised.closeDate != undefined) {
              
              $http.post('app/unfinisedvoyagereport/generateExcelrevenuesummary', $scope.unfinised).success(function(data) {
                  if (data.success == true) {
                      logger.logSuccess("Report Exported successfully!");
                      $scope.unfinised.filePath = "filePath/" + data.fileName;
                      $scope.unfinised.fileName = data.fileName;
                      $timeout(function() {
                          $('#excelExportunfinisedsummaryrevenue').simulateClick('click')
                      }, 100);
                  }
              }).error(function(data) {
                  logger.logError("Error Please Try Again");
              });
          } else {
              logger.logError("Please select the ClosingDate");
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
      
      $scope.viewReportrevenuesummary = function(){
          // $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy 23:59');
           $scope.unfinised.groupCode="'40%','70%'";
           if ($scope.unfinised.closeDate != null && $scope.unfinised.closeDate != '' && $scope.unfinised.closeDate != undefined) {
               $http.post('app/unfinisedvoyagereport/viewReportrevenuesummary', $scope.unfinised).success(function(datas) {
                       if (datas.costBean != null && datas.costBean.length > 0) {
                           $scope.searchList = datas.costBean; 
                          
                         $("#opExpensesGridrevenue").jqGrid('clearGridData'); 
                        //   $("#opExpensesGridcost").jqGrid('clearGridData'); 
                           $scope.OPExpensesGridrevenue(datas.costBean);
                           if(datas.closeDate!=$scope.unfinised.closeDate){
                               $scope.rev=true;
                           }else{
                               $scope.rev=false; 
                               logger.logError("The JV is already posted "+datas.jvnumber);
                           }
                           $scope.cost=false;
                       }else{
                           $scope.searchList='';
                           $("#opExpensesGridrevenue").jqGrid('clearGridData'); 
                       }
                      }).error(function(datas) {
                          logger.logError("Error Please Try Again");
                  });
           }else {
               logger.logError("Please select the ClosingDate");
           }
       }
      
      $scope.viewReportcostsummary = function(){
          // $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy 23:59');
           $scope.unfinised.groupCode="'40%','70%'";
           if ($scope.unfinised.closeDate != null && $scope.unfinised.closeDate != '' && $scope.unfinised.closeDate != undefined) {
               $http.post('app/unfinisedvoyagereport/viewReportcostsummary', $scope.unfinised).success(function(datas) {
                       if (datas.cost1Bean != null && datas.cost1Bean.length > 0) {
                           $scope.costList = datas.cost1Bean; 
                               if(datas.closeDate!=$scope.unfinised.closeDate){
                                   $scope.cost=true;
                               }else{
                                   $scope.cost=false;
                                   logger.logError("The JV is already posted "+datas.jvnumber);
                               }
                               $scope.rev=false; 
                               $("#opExpensesGridcost").jqGrid('clearGridData'); 
                               $scope.OPExpensesGridcost(datas.cost1Bean);
                       }else{
                           $("#opExpensesGridcost").jqGrid('clearGridData'); 
                       }
                      }).error(function(datas) {
                          logger.logError("Error Please Try Again");
                  });
           }else {
               logger.logError("Please select the ClosingDate");
           }
       }
      
      
      $scope.saverevenuesum=function(values){
          
          if($scope.unfinised.company!=null && $scope.unfinised.company!='' && $scope.unfinised.company!=undefined){
              $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+$scope.unfinised.closeDate+"&company="+$scope.unfinised.company).success(function(datas) {
                  if(datas){
                      var res =$scope.unfinised.closeDate.split("/");
                      logger.logError("Account closed for year"+'\n'+ res[2]);
                      $scope.unfinised.closeDate = '';
                  }else{
                      var resd =$scope.unfinised.closeDate;
                      var res =$scope.unfinised.closeDate.split("/");
                      var year = (new Date).getFullYear();
                      if(res[2]>year){
                          logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                          $scope.unfinised.closeDate = '';
                      }   else{
                          var abc = {
                                  closeDate:$scope.unfinised.closeDate,
                                  listBean : $scope.searchList,
                                  company:$scope.unfinised.company
                          }
                       console.log(abc)
                       
                    
                      $http.post('app/unfinisedvoyagereport/saverevenuesum',abc).success(function(data) {
                              console.log("data")
                              console.log(data)
                              $scope.success=data.success;
                              if(data.message==''){
                              logger.logSuccess("JV Created Successfully");
                              }else{
                            	  logger.logError(data.message); 
                              }
                             // $state.go('app.finance.controlscreen.closingaccounts');
                          }).error(function(data) {

                          });
                          
                          }
                  }
              })
          }
          
       
      }
      
      
  $scope.savecossum=function(values){
          
          if($scope.unfinised.company!=null && $scope.unfinised.company!='' && $scope.unfinised.company!=undefined){
              $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+$scope.unfinised.closeDate+"&company="+$scope.unfinised.company).success(function(datas) {
                  if(datas){
                      var res =$scope.unfinised.closeDate.split("/");
                      logger.logError("Account closed for year"+'\n'+ res[2]);
                      $scope.unfinised.closeDate = '';
                  }else{
                      var resd =$scope.unfinised.closeDate;
                      var res =$scope.unfinised.closeDate.split("/");
                      var year = (new Date).getFullYear();
                      if(res[2]>year){
                          logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                          $scope.unfinised.closeDate = '';
                      }else{
                          var abc = {
                                  closeDate:$scope.unfinised.closeDate,
                                  listBean : $scope.costList,
                                  company:$scope.unfinised.company
                          }
                       console.log(abc)
                       
                    
                      $http.post('app/unfinisedvoyagereport/savecossum',abc).success(function(data) {
                              console.log("data")
                              console.log(data)
                              $scope.success=data.success;
                              if(data.message==''){
                              logger.logSuccess("JV Created Successfully");
                              }else{
                            	  logger.logError(data.message); 
                              }
                             // $state.go('app.finance.controlscreen.closingaccounts');
                          }).error(function(data) {

                          });
                          
                          }
                      
                  }
              })
          }
          
       
      }
      
      
      $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
          $scope.companyList = datas;
          console.log("Kathir Check Data")
          console.log(datas);
         // var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
         // $scope.unfinised.company=foundItemDest.id;
          }).error(function(datas) {
      }); 
      
      $scope.OPExpensesGridrevenue = function(sgListData){
          debugger;
          var data=[];
          $("#opExpensesGridrevenue").jqGrid({
              data: sgListData,
              datatype: "local",
              multiboxonly: true,
              autowidth: true,
              height: '100%',
              rowNum:100,
              rowList: [100,200,300],
              multiselect: false,
              loadonce: true,
              gridview:true,
              
              colNames : ['Voyage','Sector','CM Revenue Billed','CM Revenue Accural','DF Revenue Billed','DF Reveneue Accural'],
              colModel:[
                  {name:'voyage_id',index:'voyage_id', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                  {name:'sector_id',index:'sector_id', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                  {name:'cmrevenuebilled',index:'cmrevenuebilled', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                  {name:'cmrevenueaccrual',index:'cmrevenueaccrual', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                  {name:'dfcmrevenuebilled',index:'dfcmrevenuebilled', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                  {name:'dfcmrevenueaccrual',index:'dfcmrevenueaccrual', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                  ], 
              pager: "#opExpensesPage",
              viewrecords: true,
              ignoreCase: true,
              subGrid: false,
              footerrow: true,
              subGridOptions: {
                  "plusicon" : 'ui-icon-plus',
                  "minusicon" : 'ui-icon-minus'
              },
              loadComplete : function(){
                 var $grid = $('#opExpensesGridrevenue');
                var credit = $grid.jqGrid('getCol', 'cmrevenuebilled', false, 'sum');
                  var debit = $grid.jqGrid('getCol', 'cmrevenueaccrual', false, 'sum');
                  var credit1 = $grid.jqGrid('getCol', 'dfcmrevenuebilled', false, 'sum');
                  var debit1 = $grid.jqGrid('getCol', 'dfcmrevenueaccrual', false, 'sum');
                  credit = credit.toFixed(2);
                  debit=debit.toFixed(2);
                  credit1 = credit1.toFixed(2);
                  debit1=debit1.toFixed(2);
                  var bal=debit-credit;
                  $(this).jqGrid('footerData','set',{ accountName:'Total', cmrevenuebilled:credit,cmrevenueaccrual:debit,dfcmrevenuebilled:credit1,dfcmrevenueaccrual:debit1});
                  
              },
              /*subGridRowExpanded: function(subgrid_id, row_id) {
                  debugger;
                  var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                  pager_id = "p_"+subgrid_table_id;
                  var rowData = jQuery('#opExpensesGridrevenue').jqGrid ('getRowData', row_id);
                  $scope.unfinised.voyageId =rowData.voyageId;
                  var Ahurl ='';
                  $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                  $http.post('app/unfinisedvoyagereport/getSubReportrevenue',$scope.unfinised).success(function(data) {
                   if(data.success){
                       debugger;
                       var glAHlevelDataList =data.subReportrevenue;
                       $("#"+subgrid_table_id).jqGrid({
                       datatype: "local",
                       data: glAHlevelDataList,
                       colNames : [ 'Account Code', 'Account Name','USD Debit','USD Credit','Balance'],
                       colModel:[
                           {name:'accountNo',index:'accountNo', width:80, align:"left",searchoptions:{sopt:['cn']},classes: 'level_class1'},
                           {name:'accountName',index:'accountName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                           {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                           {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                           {name:'balance',index:'balance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                           ],
                       
                           autowidth: true,
                           height: '100%',
                           pager: pager_id,
                           sortname: 'num',
                           sortorder: "asc",
                           // transaction level
                           subGrid: true,
                           subGridOptions: {
                               "plusicon" : 'ui-icon-plus',
                               "minusicon" : 'ui-icon-minus'
                           },

                       footerrow: true,
                  
                  
                  subGridRowExpanded: function(subgrid_child_id, row_id) {
                      debugger;
                      var subgridchild_table_id, pager_id; subgridchild_table_id = subgrid_child_id+"_t";
                      pager_id = "p_"+subgridchild_table_id;
                      var rowData = jQuery('#'+subgrid_table_id).jqGrid ('getRowData', row_id);
                      $scope.unfinised.accountNo =rowData.accountNo;
                      $("#"+subgrid_child_id).html("<table id='"+subgridchild_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                      $http.post('app/unfinisedvoyagereport/getSubReportuf',$scope.unfinised).success(function(data) {
                       if(data.success){
                           debugger;
                           var tbAHlevelDataLists =data.subReport;
                           $("#"+subgridchild_table_id).jqGrid({
                           datatype: "local",
                           data: tbAHlevelDataLists,
                           colNames:['Voucher Date','Voucher No','Description',"Payer Name",'USD Debit','USD Cr','Vessel','Voyage','Pol','Pod'],
                           colModel:[
                                  {name:'voucherDate',index:'voucherDate', width:100, align:"left",searchoptions:{sopt:['cn']},classes: 'level_class2'},
                                  {name:'voucherNo',index:'voucherNo', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                  {name:'description',index:'description', width:400,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                  {name:'payerName',index:'payerName', width:400,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                  {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                  {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                  {name:'vesselCode',index:'vesselCode', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                  {name:'voyageId',index:'voyageId', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                  {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                  {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                              ],
                              onCellSelect: function(rowid, iCol)
                              {
                                  debugger;
                                   Row Click Based Event ******************** Start 
                                  var cm = jQuery("#"+subgrid_table_id).jqGrid("getGridParam", "colModel");
                                  var voucherNoCell = jQuery("#"+subgrid_table_id).jqGrid("getCell", rowid, "voucherNo");
                                  var colName = cm[iCol];
                                  console.log(colName);
                                  if(colName.name=="voucherNo"){
                                      utilsService.reportVoucherPrint(voucherNoCell);
                                  }
                                  //jqGridRowClickBasedEvent('productMasterGrid',rowid,'viewRow','editrow',iCol,colName.name);
                                   Row Click Based Event ******************** Endss  
                              },
                           autowidth: true,
                           height: '100%',
                           pager: pager_id,
                           sortname: 'num',
                           sortorder: "asc",
                           // transaction level
                           subGrid: false,
                           subGridOptions: {
                               "plusicon" : 'ui-icon-plus',
                               "minusicon" : 'ui-icon-minus'
                           },

                           }).jqGrid('setGridParam', { data : tbAHlevelDataLists }).trigger("reloadGrid");
                       }
                      
                      }).error(function(tbAHlevelDataList) {
                      });
                   } }).jqGrid('setGridParam', { data : glAHlevelDataList }).trigger("reloadGrid");
                   }
                       
                  
                  }).error(function(tbAHlevelDataList) {
                  });
              }*/
          }).jqGrid('setGridParam', { data : sgListData }).trigger("reloadGrid");

          $("#opExpensesGridrevenue").jqGrid('navGrid','#opExpensesPage',{edit:false,add:false,del:false,search:false,refresh:false});
          
      }
      
      $scope.OPExpensesGridcost = function(sgListData){
          debugger;
          var data=[];
          $("#opExpensesGridcost").jqGrid({
              data: sgListData,
              datatype: "local",
              multiboxonly: true,
              autowidth: true,
              height: '100%',
              rowNum:100,
              rowList: [100,200,300],
              multiselect: false,
              loadonce: true,
              gridview:true,
              
              colNames : ['Voyage','Vessel operator','Sector','Activity','Commence date','Completion date','Charter hire','Bunker','Insurance','Port dues','Slot frt','Share jv','Agency fees','Total Cost'],
              colModel:[
                  {name:'voyage_id',index:'voyage_id', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                  {name:'vesseloptr',index:'vesseloptr', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                  {name:'sector',index:'sector', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                  {name:'activityname',index:'activityname', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                  {name:'commencedate',index:'commencedate', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                  {name:'completiondate',index:'completiondate', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                  {name:'charter_cost',index:'charter_cost', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                  {name:'bunker_cy',index:'bunker_cy', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                  {name:'insurance_cost',index:'insurance_cost', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                  {name:'port_cost',index:'port_cost', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                  {name:'slotcost',index:'slotcost', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                  {name:'sharejv',index:'sharejv', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                  {name:'agency_cost',index:'agency_cost', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                  {name:'total_cost',index:'agency_cost', width:100,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                  ],
              pager: "#opExpensesPage",
              viewrecords: true,
              ignoreCase: true,
              subGrid: false,
              footerrow: true,
              subGridOptions: {
                  "plusicon" : 'ui-icon-plus',
                  "minusicon" : 'ui-icon-minus'
              },
              loadComplete : function(){
                 var $grid = $('#opExpensesGridcost');
                var credit = $grid.jqGrid('getCol', 'charter_cost', false, 'sum');
                  var debit = $grid.jqGrid('getCol', 'bunker_cy', false, 'sum');
                  var debit1 = $grid.jqGrid('getCol', 'insurance_cost', false, 'sum');
                  var debit2 = $grid.jqGrid('getCol', 'port_cost', false, 'sum');
                  var debit3 = $grid.jqGrid('getCol', 'slotcost', false, 'sum');
                  var debit4 = $grid.jqGrid('getCol', 'sharejv', false, 'sum');
                  var debit5 = $grid.jqGrid('getCol', 'agency_cost', false, 'sum');
                  var debit6 = $grid.jqGrid('getCol', 'total_cost', false, 'sum');

                  credit = credit.toFixed(2);
                  debit=debit.toFixed(2);
                  debit2=debit2.toFixed(2);
                  debit3=debit3.toFixed(2);
                  debit4=debit4.toFixed(2);
                  debit5=debit5.toFixed(2);
                  debit6=debit6.toFixed(2);
                  var bal=debit-credit;
                  $(this).jqGrid('footerData','set',{ voyage_id:'Total',charter_cost:credit,bunker_cy:debit,insurance_cost:debit1,port_cost:debit2,slotcost:debit3,sharejv:debit4,agency_cost:debit5,total_cost:debit6});
                  
              },
              /*subGridRowExpanded: function(subgrid_id, row_id) {
                  debugger;
                  var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                  pager_id = "p_"+subgrid_table_id;
                  var rowData = jQuery('#opExpensesGridrevenue').jqGrid ('getRowData', row_id);
                  $scope.unfinised.voyageId =rowData.voyageId;
                  var Ahurl ='';
                  $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                  $http.post('app/unfinisedvoyagereport/getSubReportrevenue',$scope.unfinised).success(function(data) {
                   if(data.success){
                       debugger;
                       var glAHlevelDataList =data.subReportrevenue;
                       $("#"+subgrid_table_id).jqGrid({
                       datatype: "local",
                       data: glAHlevelDataList,
                       colNames : [ 'Account Code', 'Account Name','USD Debit','USD Credit','Balance'],
                       colModel:[
                           {name:'accountNo',index:'accountNo', width:80, align:"left",searchoptions:{sopt:['cn']},classes: 'level_class1'},
                           {name:'accountName',index:'accountName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                           {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                           {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                           {name:'balance',index:'balance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class1'},
                           ],
                       
                           autowidth: true,
                           height: '100%',
                           pager: pager_id,
                           sortname: 'num',
                           sortorder: "asc",
                           // transaction level
                           subGrid: true,
                           subGridOptions: {
                               "plusicon" : 'ui-icon-plus',
                               "minusicon" : 'ui-icon-minus'
                           },

                       footerrow: true,
                  
                  
                  subGridRowExpanded: function(subgrid_child_id, row_id) {
                      debugger;
                      var subgridchild_table_id, pager_id; subgridchild_table_id = subgrid_child_id+"_t";
                      pager_id = "p_"+subgridchild_table_id;
                      var rowData = jQuery('#'+subgrid_table_id).jqGrid ('getRowData', row_id);
                      $scope.unfinised.accountNo =rowData.accountNo;
                      $("#"+subgrid_child_id).html("<table id='"+subgridchild_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                      $http.post('app/unfinisedvoyagereport/getSubReportuf',$scope.unfinised).success(function(data) {
                       if(data.success){
                           debugger;
                           var tbAHlevelDataLists =data.subReport;
                           $("#"+subgridchild_table_id).jqGrid({
                           datatype: "local",
                           data: tbAHlevelDataLists,
                           colNames:['Voucher Date','Voucher No','Description',"Payer Name",'USD Debit','USD Cr','Vessel','Voyage','Pol','Pod'],
                           colModel:[
                                  {name:'voucherDate',index:'voucherDate', width:100, align:"left",searchoptions:{sopt:['cn']},classes: 'level_class2'},
                                  {name:'voucherNo',index:'voucherNo', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                  {name:'description',index:'description', width:400,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                  {name:'payerName',index:'payerName', width:400,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                  {name:'usdDebit',index:'usdDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                  {name:'usdCredit',index:'usdCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                  {name:'vesselCode',index:'vesselCode', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                  {name:'voyageId',index:'voyageId', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                  {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                                  {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false,classes: 'level_class2'},
                              ],
                              onCellSelect: function(rowid, iCol)
                              {
                                  debugger;
                                   Row Click Based Event ******************** Start 
                                  var cm = jQuery("#"+subgrid_table_id).jqGrid("getGridParam", "colModel");
                                  var voucherNoCell = jQuery("#"+subgrid_table_id).jqGrid("getCell", rowid, "voucherNo");
                                  var colName = cm[iCol];
                                  console.log(colName);
                                  if(colName.name=="voucherNo"){
                                      utilsService.reportVoucherPrint(voucherNoCell);
                                  }
                                  //jqGridRowClickBasedEvent('productMasterGrid',rowid,'viewRow','editrow',iCol,colName.name);
                                   Row Click Based Event ******************** Endss  
                              },
                           autowidth: true,
                           height: '100%',
                           pager: pager_id,
                           sortname: 'num',
                           sortorder: "asc",
                           // transaction level
                           subGrid: false,
                           subGridOptions: {
                               "plusicon" : 'ui-icon-plus',
                               "minusicon" : 'ui-icon-minus'
                           },

                           }).jqGrid('setGridParam', { data : tbAHlevelDataLists }).trigger("reloadGrid");
                       }
                      
                      }).error(function(tbAHlevelDataList) {
                      });
                   } }).jqGrid('setGridParam', { data : glAHlevelDataList }).trigger("reloadGrid");
                   }
                       
                  
                  }).error(function(tbAHlevelDataList) {
                  });
              }*/
          }).jqGrid('opExpensesGridcost', { data : sgListData }).trigger("reloadGrid");

          $("#opExpensesGridcost").jqGrid('navGrid','#opExpensesPage',{edit:false,add:false,del:false,search:false,refresh:false});
          
      }
      
      $scope.exportunfinisedvoyagesummaryreportcost = function(unfinised) {
          
          // $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy');
           
         //  $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy 23:59');

           if ($scope.unfinised.closeDate != null && $scope.unfinised.closeDate != '' && $scope.unfinised.closeDate != undefined) {
               
               $http.post('app/unfinisedvoyagereport/generateExcelcostsummary', $scope.unfinised).success(function(data) {
                   if (data.success == true) {
                       logger.logSuccess("Report Exported successfully!");
                       $scope.unfinised.filePath = "filePath/" + data.fileName;
                       $scope.unfinised.fileName = data.fileName;
                       $timeout(function() {
                           $('#excelExportunfinisedsummarycost').simulateClick('click')
                       }, 100);
                   }
               }).error(function(data) {
                   logger.logError("Error Please Try Again");
               });
           } else {
               logger.logError("Please select the ClosingDate");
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
     
     
     $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
         $scope.companyList = datas;
         console.log("Kathir Check Data")
         console.log(datas);
         var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
         $scope.unfinised.company=foundItemDest.id;
         }).error(function(datas) {
     });   
     
    
    
    $scope.formreset = function() {
        $scope.unfinised.month ='';
        $scope.unfinised.year = '';
        $scope.unfinised.closeDate = '';
        
        
    }
            
 });
