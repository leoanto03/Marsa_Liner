'use strict';



app.controller('performanceCtrl', function(sharedProperties,   validationService,toaster, $scope, $rootScope, $http, $location, $timeout, $state, $interval, logger, $log, ngDialog, $modal, utilsService, $window, $filter) {
	
    $scope.colors = [ '#0000FF', '#800000', '#4682B4', '#D2691E', '#483D8B', '#B8860B', '#008080', '#B22222', '#C71585', '#4B0082', '#808000', '#00FFFF' ];
	$scope.yearList=[];
	$scope.monthList=[];
	$scope.bunkerMonth=[];
	$scope.bunkerYear=[];
	$scope.portstayYear='';
	$scope.portstayMonth='';
	$scope.berthstayYear='';
	$scope.berthstayMonth='';
	$scope.numbMoveYear='';
	$scope.numbMovevoyage='';
	$scope.vesslspeedsector='';
	$scope.vesslspeedvessel='';
	$scope.vesselList=[];
	$scope.sectorList=[];
	$scope.berthProYear='';
	$scope.costofvoyageYear='';
	$scope.costofvoyageVoyage='';
	$scope.bunkerYear='';
	$scope.roundvoyagevessel='';
	$scope.bunkerMonth='';
	$scope.berthProvessel='';
	 $scope.tab = 'bunkerconsumption';
	    $scope.tabclass = 'tab-pane active';
	    $scope.SetIFrame = function(name) {
	        $scope.tab = name;
	        $scope.tabclass = 'tab-pane active';
	    }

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
	    $scope.voyageList=[];
	    $scope.sectorList=[];
	    $scope.portstayvessel='';
	   
	    $scope.bunkervessel='';
	    var months = [ 'JAN', 'FEB', 'MAR', 'APR', 'MAY', 'JUN', 'JUL', 'AUG', 'SEP', 'OCT', 'NOV', 'DEC'];
	    var monthsNum = [ '01','02','03','04','05','06','07','08','09','10','11','12'];
	    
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
	    $scope.yearList= $scope.getYear();
	    $scope.monthList= $scope.getMonth();
	    $scope.bunkerYear=$scope.yearList.length > 0 ? $scope.yearList[0].id : '';
	    $scope.portstayYear=$scope.yearList.length > 0 ? $scope.yearList[0].id : '';
	    $scope.berthstayYear=$scope.yearList.length > 0 ? $scope.yearList[0].id : '';
	    $scope.bunkerMonth=$scope.monthList.length > 0 ? $scope.monthList[0].id : '';
	    $scope.portstayMonth=$scope.monthList.length > 0 ? $scope.monthList[0].id : '';
	    $scope.berthstayMonth=$scope.monthList.length > 0 ? $scope.monthList[0].id : '';
	    $scope.roundvoyagetimeYear=$scope.yearList.length > 0 ? $scope.yearList[0].id : '';
	    $scope.roundvoyagetimeMonth=$scope.monthList.length > 0 ? $scope.monthList[0].id : '';
	    $scope.numbMoveYear=$scope.yearList.length > 0 ? $scope.yearList[0].id : '';
	    $scope.vesslspeedYear=$scope.yearList.length > 0 ? $scope.yearList[0].id : '';
	    $scope.berthProYear=$scope.yearList.length > 0 ? $scope.yearList[0].id : '';
	    $scope.costofvoyageYear=$scope.yearList.length > 0 ? $scope.yearList[0].id : '';
	  
	    
	    $http.get('app/salesreport/geNoofMoveVoyage').success(function(datas) {
            $scope.voyageList = datas.lSalesReportBean;         
            $scope.numbMovevoyage=$scope.voyageList.length > 0 ? $scope.voyageList[0].id : '';
            $scope.costofvoyageVoyage=$scope.voyageList.length > 0 ? $scope.voyageList[0].id : '';
        }).error(function(data) {

        });
	    
	    $http.get('app/salesreport/getVesselData?formCode='+$('#form_code_id').val()).success(function(datas) {
	        debugger;
            $scope.vesselList = datas.lSalesReportBean;         
            $scope.vesslspeedvessel=$scope.vesselList.length > 0 ? $scope.vesselList[0].id : '';
            $scope.bunkervessel=$scope.vesselList.length > 0 ? $scope.vesselList[0].id : '';
            $scope.portstayvessel=$scope.vesselList.length > 0 ? $scope.vesselList[0].id : '';
            $scope.berthstayvessel=$scope.vesselList.length > 0 ? $scope.vesselList[0].id : '';
            $scope.roundvoyagevessel=$scope.vesselList.length > 0 ? $scope.vesselList[0].id : '';
            $scope.berthProvessel=$scope.vesselList.length > 0 ? $scope.vesselList[0].id : '';
        }).error(function(data) {

        });
	    }
	    
	    $scope.$watch('vesslspeedvessel', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                $http.post('app/salesreport/getVesselSectorData',newValue).success(function(datas) {
                      $scope.sectorList = datas.lSalesReportBean;            
                      $scope.vesslspeedsector=$scope.sectorList.length > 0 ? $scope.sectorList[0].id : '';
                  }).error(function(data) {

                  });
            }else{
                $scope.sectorList=[];
                $scope.costperSector='';
            }
      });
	    $scope.costofvoyageYear='';
	    $scope.costofvoyageVoyage='';
	    $scope.dropdownData();
	  
	   
	    
	    $scope.showcostofteus =function(){
            if (new validationService().checkFormValidity($scope.salesReportcostofteusForm)) {
                $scope.reportcostofteus();
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportcostofteusForm.$validationSummary), 5500, 'trustedHtml');
            }
        }
        
        
        $scope.reportcostofteus=function(){

            
            $scope.resBody = {
                    voyage : $scope.costofvoyageVoyage,
                    year : $scope.costofvoyageYear
                }
           
           $http.post('app/salesreport/getCostPerTeu',  $scope.resBody).success(function(datas) {
               $scope.data = datas.lSalesReportBean;
               $scope.labels = [];
               $scope.series = [];
               $scope.ctdata = [];
               $scope.chartdata = [];
            
               $scope.category=[];
               $scope.cost=[];
               angular.forEach($scope.data, function(row, idx) {
                   $scope.category.push(row.series);
                   $scope.cost.push(row.cost);
                 

               });
               $scope.chartdata = [ {
                   type : 'column',
                   data : $scope.cost,
                   name : 'POL',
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
               } ];

               console.log($scope.chartdata);
               $scope.activityGraph($scope.chartdata, '', 'costofvoyageData', 'Cost Per Teus', 'column', $scope.category, true);

               
             //  $scope.activityGraph($scope.chartdata, newValue, 'costofvoyageData', 'Cost Per Teus', 'column', [], false);

           }).error(function(data) {

           });
       
        }

            
	    
	    $scope.showberthProduct =function(){
            if (new validationService().checkFormValidity($scope.salesReportberthProductForm)) {
                $scope.reportberthProduct();
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportberthProductForm.$validationSummary), 5500, 'trustedHtml');
            }
        }
        
        
        $scope.reportberthProduct=function(){

            $scope.obj={
                    year:$scope.berthProYear,
                    vessel:$scope.berthProvessel
            }
            
            $http.post('app/salesreport/getBerthProd', $scope.obj).success(function(datas) {
                $scope.data = datas.lSalesReportBean;
                $scope.labels = [];
                $scope.series = [];
                $scope.ctdata = [];
                $scope.chartdata = [];
               
                $scope.category=[];
                $scope.cost=[];
                angular.forEach($scope.data, function(row, idx) {
                    $scope.category.push(row.series);
                    $scope.cost.push(row.cost);
                  

                });
                $scope.chartdata = [ {
                    type : 'column',
                    data : $scope.cost,
                    name : 'Vessel',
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
                } ];

                console.log($scope.chartdata);
                $scope.activityGraph($scope.chartdata, '', 'berthProData', 'Productivity', 'column', $scope.category, true);

                

            }).error(function(data) {

            });
        
        }
	    
	    $scope.showvoyagespeed =function(){
            if (new validationService().checkFormValidity($scope.salesReportvesselspeedForm)) {
                $scope.reportvoyagespeed();
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportvesselspeedForm.$validationSummary), 5500, 'trustedHtml');
            }
        }
	    
	    
        $scope.reportvoyagespeed=function(){

            

            $scope.obj={
                    vessel:$scope.vesslspeedvessel,
                    year:$scope.vesslspeedYear,
                    sector:$scope.vesslspeedsector
            }
            $http.post('app/salesreport/getVesselSpeed', $scope.obj).success(function(datas) {
                $scope.data = datas.lSalesReportBean;
                $scope.avgspeed = [];
                $scope.minspeed = [];
                $scope.maxspped = [];
                $scope.projectWeight = [];
                $scope.category = [];
                angular.forEach($scope.data, function(row, idx) {
                    $scope.category.push(row.port);
                    $scope.avgspeed.push(row.avgspeed);
                    $scope.minspeed.push(row.minspeed);
                    $scope.maxspped.push(row.maxspeed);
                   

                });
                $scope.chartdata = [ {
                    type : 'column',
                    data : $scope.avgspeed,
                    name : 'Avg Speed',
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
                    type : 'column',
                    data : $scope.minspeed,
                    name : 'Min Speed',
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
                },{
                    type : 'column',
                    data : $scope.maxspped,
                    name : 'Max Speed',
                    color : $scope.colors[2],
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
                $scope.activityGraph($scope.chartdata, '', 'voyagspeedData', 'Speed', 'column', $scope.category, true);


            }).error(function(data) {

            });
        
          
      
        }
        

	    $scope.shownoofmove =function(){
            if (new validationService().checkFormValidity($scope.salesReportnoofmoveForm)) {
                $scope.reportnoofmove();
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportnoofmoveForm.$validationSummary), 5500, 'trustedHtml');
            }
        }
        
        $scope.reportnoofmove=function(){

            $scope.obj={
                    year:$scope.numbMoveYear,
                    voyage:$scope.numbMovevoyage
            }
            $http.post('app/salesreport/getNoOfMoves', $scope.obj).success(function(datas) {
                $scope.data = datas.lSalesReportBean;
                $scope.actualteus = [];
                $scope.projectTeus = [];
                $scope.actualWeight = [];
                $scope.projectWeight = [];
                $scope.category = [];
                angular.forEach($scope.data, function(row, idx) {
                    $scope.category.push(row.port);
                    $scope.actualteus.push(row.actualTeus);
                    $scope.projectTeus.push(row.projectTeus);
                   

                });
                $scope.chartdata = [ {
                    type : 'column',
                    data : $scope.actualteus,
                    name : 'Total Moves',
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
                    type : 'column',
                    data : $scope.projectTeus,
                    name : 'Hours',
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
                $scope.activityGraph($scope.chartdata, '', 'numbMoveData', 'Total Moves', 'column', $scope.category, true);


            }).error(function(data) {

            });
        
        }
	    $scope.showRoundvoyage =function(){
            if (new validationService().checkFormValidity($scope.salesReportroundvoyageForm)) {
                $scope.reportRoundvoyage();
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportroundvoyageForm.$validationSummary), 5500, 'trustedHtml');
            }
        }
        
        $scope.reportRoundvoyage=function(){

            $scope.obj={
                    year:$scope.roundvoyagetimeYear,
                    month:$scope.roundvoyagetimeMonth,
                    vessel:$scope.roundvoyagevessel
            }
            $http.post('app/salesreport/getRoundVoyage', $scope.obj).success(function(datas) {
                $scope.data = datas.lSalesReportBean;
                $scope.labels = [];
                $scope.series = [];
                $scope.ctdata = [];
                $scope.chartdata = [];
              
                $scope.category = [];
                $scope.percentsage=[];
                angular.forEach($scope.data, function(row, idx) {
                    $scope.category.push(row.label);
                    $scope.percentsage.push(row.cost);

                });
                $scope.chartdata = [ {
                    type : 'column',
                    data : $scope.percentsage,
                    name : 'Vessel',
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
                } ];

                console.log($scope.chartdata);
                $scope.activityGraph($scope.chartdata, '', 'roundvoyagetimeData', 'Hrs', 'column', $scope.category, true);

               
              
               
               

            }).error(function(data) {

            });
        
        }
	    
	    $scope.showBerthStay =function(){
            if (new validationService().checkFormValidity($scope.salesReportberthStayForm)) {
                $scope.reportBerthStay();
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportberthStayForm.$validationSummary), 5500, 'trustedHtml');
            }
        }
        
        $scope.reportBerthStay=function(){

            $scope.obj={
                    year:$scope.berthstayYear,
                    month:$scope.berthstayMonth,
                    vessel:$scope.berthstayvessel
            }
            $http.post('app/salesreport/getBerthStay', $scope.obj).success(function(datas) {
                $scope.data = datas.lSalesReportBean;
                $scope.labels = [];
                $scope.series = [];
                $scope.ctdata = [];
                $scope.chartdata = [];
            
                $scope.category = [];
                $scope.percentsage=[];
                angular.forEach($scope.data, function(row, idx) {
                    $scope.category.push(row.label);
                    $scope.percentsage.push(row.cost);

                });
                $scope.chartdata = [ {
                    type : 'column',
                    data : $scope.percentsage,
                    name : 'Vessel',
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
                        crop : false
                       
                    }
                } ];

                console.log($scope.chartdata);
                $scope.activityGraph($scope.chartdata, '', 'berthstayData', 'Total', 'column', $scope.category, true);

               
              

            }).error(function(data) {

            });
        
        }
	    $scope.showPortStay =function(){
            if (new validationService().checkFormValidity($scope.salesReportportStayForm)) {
                $scope.reportPortStay();
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportportStayForm.$validationSummary), 5500, 'trustedHtml');
            }
        }
        
        $scope.reportPortStay=function(){
            
                $scope.obj={
                        year:$scope.portstayYear,
                        month:$scope.portstayMonth,
                        vessel:$scope.portstayvessel
                }
                $http.post('app/salesreport/getPortStay', $scope.obj).success(function(datas) {
                    $scope.data = datas.lSalesReportBean;
                    $scope.labels = [];
                    $scope.series = [];
                    $scope.ctdata = [];
                    $scope.chartdata = [];
                   
                    
                    $scope.category = [];
                    $scope.percentsage=[];
                    angular.forEach($scope.data, function(row, idx) {
                        $scope.category.push(row.label);
                        $scope.percentsage.push(row.cost);

                    });
                    $scope.chartdata = [ {
                        type : 'column',
                        data : $scope.percentsage,
                        name : 'Vessel',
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
                    } ];

                    console.log($scope.chartdata);
                    $scope.activityGraph($scope.chartdata, '', 'portstayData', 'Hrs', 'column', $scope.category, true);

                   
                 

                }).error(function(data) {

                });
           

        }

      

	    
	    
	    
	    $scope.showconsumption =function(){
            if (new validationService().checkFormValidity($scope.salesReportconsumptionForm)) {
                $scope.reportconsumption();
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportconsumptionForm.$validationSummary), 5500, 'trustedHtml');
            }
        }
        
        $scope.reportconsumption=function(){

            $scope.obj={
                    year:$scope.bunkerYear,
                    month:$scope.bunkerMonth,
                    vessel:$scope.bunkervessel
            }
            $http.post('app/salesreport/getBunkerCOnsumption', $scope.obj).success(function(datas) {
                $scope.data = datas.lSalesReportBean;
                $scope.labels = [];
                $scope.category = [];
                $scope.ctdata = [];
                $scope.chartdata = [];
                $scope.category = [];
                $scope.percentsage=[];
                angular.forEach($scope.data, function(row, idx) {
                    $scope.category.push(row.label);
                    $scope.percentsage.push(row.cost);

                });
                $scope.chartdata = [ {
                    type : 'column',
                    data : $scope.percentsage,
                    name : 'Vessel',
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
                } ];

                console.log($scope.chartdata);
                $scope.activityGraph($scope.chartdata, '', 'bunkerconsumData', 'Quantity', 'column', $scope.category, true);

            //    $scope.activityGraph($scope.chartdata, newValue, 'bunkerconsumData', 'Quantity', 'column', [], false);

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


app.controller('costCtrl', function(sharedProperties,validationService,toaster, $scope, $rootScope, $http, $location, $timeout, $state, $interval, logger, $log, ngDialog, $modal, utilsService, $window, $filter) {

    $scope.vesselList=[];
    $scope.yearList=[];
    $scope.hirevessel='';
    $scope.hirelastyear='';
    $scope.bunkerYear='';
    $scope.monthList=[];
    $scope.bunkerMonth='';
    $scope.portagentmonth='';
    $scope.portAgentyear='';
    $scope.portagentvessel='';
    
    $scope.miscellaneousmonth='';
    $scope.miscellaneousyear='';
    $scope.miscellaneousvessel='';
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
    
    
    var months = [ 'JAN', 'FEB', 'MAR', 'APR', 'MAY', 'JUN', 'JUL', 'AUG', 'SEP', 'OCT', 'NOV', 'DEC'];
    var monthsNum = [ "01","02","03","04","05","06","07","08","09","10","11","12"];
    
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

    $scope.tab = 'hire';
    $scope.tabclass = 'tab-pane active';
    $scope.SetIFrame = function(name) {
        $scope.tab = name;
        $scope.tabclass = 'tab-pane active';
    }
    

        $scope.dropdownData = function() {
        $scope.yearList = $scope.getYear();
        $scope.monthList=$scope.getMonth();
        $scope.hirelastyear = $scope.yearList.length > 0 ? $scope.yearList[0].id : '';
        $scope.bunkerYear = $scope.yearList.length > 0 ? $scope.yearList[0].id : '';
        $scope.bunkerMonth = $scope.monthList.length > 0 ? $scope.monthList[0].id : '';
        
        $scope.portagentmonth=$scope.monthList.length > 0 ? $scope.monthList[0].id : '';
        $scope.portAgentyear=$scope.yearList.length > 0 ? $scope.yearList[0].id : '';
        
        $scope.miscellaneousmonth=$scope.monthList.length > 0 ? $scope.monthList[0].id : '';
        $scope.miscellaneousyear=$scope.yearList.length > 0 ? $scope.yearList[0].id : '';
       
        
        $http.get('app/salesreport/getVesselData?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.vesselList = datas.lSalesReportBean;
            $scope.hirevessel = $scope.vesselList.length > 0 ? $scope.vesselList[0].id : '';
            $scope.portagentvessel=$scope.vesselList.length > 0 ? $scope.vesselList[0].id : '';
            $scope.miscellaneousvessel=$scope.vesselList.length > 0 ? $scope.vesselList[0].id : '';
            $scope.reporthire();
            $scope.reportBunker();
            $scope.reportmiscell();
            $scope.reportportAgent();
        }).error(function(data) {

        });

    }
        $scope.dropdownData();
        

        $scope.colors = [ '#0000FF', '#800000', '#4682B4', '#D2691E', '#483D8B', '#B8860B', '#008080', '#B22222', '#C71585', '#4B0082', '#808000', '#00FFFF' ];

        $scope.showhire =function(){
            if (new validationService().checkFormValidity($scope.salesReporthireForm)) {
                $scope.reporthire();
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReporthireForm.$validationSummary), 5500, 'trustedHtml');
            }
        }
        
        $scope.reporthire=function(){
            $scope.obj={
                    vessel:$scope.hirevessel,
                    year:$scope.hirelastyear
            }
            $http.post('app/salesreport/getChartHireCost', $scope.obj).success(function(datas) {
                $scope.data = datas.lSalesReportBean;
                $scope.labels = [];
                $scope.series = [];
                $scope.ctdata = [];
                $scope.chartdata = [];
                
                $scope.category = [];
               angular.forEach($scope.data, function(row, idx) {
                    $scope.labels.push(row.label);
                    $scope.ctdata.push(row.cost);
                    $scope.series.push(row.series);
                    $scope.category.push(row.series);

                    
                    var seriesdata = {
                            name : row.series,
                            color : $scope.colors[idx],
                            data : [ {
                                name : row.series,
                                color : $scope.colors[idx],
                                y : row.cost,
                                dataLabels : {
                                    enabled : true,
                                    align : 'left',
                                    style : {
                                        fontWeight : 'bold',
                                        fontSize: '13px',
                                        fontFamily: 'Verdana, sans-serif'
                                    },

                                    verticalAlign : 'middle',
                                    overflow : true,
                                    crop : false
                                }
                            } ],
                            marker : {
                                fillColor : $scope.colors[idx],
                                lineWidth : 0,
                                lineColor : Highcharts.getOptions().colors[0]
                            }
                        }

                        $scope.chartdata.push(seriesdata);
                //        $scope.activityGraph($scope.chartdata, '', 'hireGridData', 'Cost', 'column', [], false);
               /*         
                   var seriesdata = {
                        name : row.series,
                        color : $scope.colors[0],
                        data : [ {
                            name : row.series,
                            color : $scope.colors[0],
                            y : 10,
                            dataLabels : {
                                enabled : true,
                                align : 'left',
                                style: {
                                    fontSize: '13px',
                                    fontFamily: 'Verdana, sans-serif'
                                },
                                color: '#FFFFFF',
                                verticalAlign : 'middle',
                                overflow : true,
                                crop : false
                            }
                        } ],
                        marker : {
                            fillColor : $scope.colors[0],
                            lineWidth : 0,
                            lineColor : Highcharts.getOptions().colors[0]
                        }
                    }

                    $scope.chartdata.push(seriesdata);*/

                });
               
               console.log($scope.chartdata);
              
           //     $scope.activityGraph($scope.chartdata, '', 'hireGridData', 'Total Moves', 'column', $scope.category, false);            }).error(function(data) {
//
             
               $scope.chartdata = [ {
                   type : 'column',
                   data :  $scope.ctdata,
                   name : 'Vessel',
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
               } ];

               console.log($scope.chartdata);
               $scope.activityGraph($scope.chartdata, '', 'hireGridtestData', 'Total Moves', 'column', $scope.category, false);
            });
        }
        
       

        $scope.showbunker =function(){
            if (new validationService().checkFormValidity($scope.salesReportbunkerForm)) {
                $scope.reportBunker();
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportbunkerForm.$validationSummary), 5500, 'trustedHtml');
            }
        }
        $scope.reportBunker=function(){

            $scope.obj={
                    year:$scope.bunkerYear,
                    month:$scope.bunkerMonth
            }
            $http.post('app/salesreport/getBunkerCost', $scope.obj).success(function(datas) {
                $scope.data = datas.lSalesReportBean;
                $scope.labels = [];
                $scope.category = [];
                $scope.ctdata = [];
                $scope.chartdata = [];
             
                $scope.percentsage=[];
                angular.forEach($scope.data, function(row, idx) {
                    $scope.category.push(row.series);
                    $scope.percentsage.push(row.cost);

                });
                $scope.chartdata = [ {
                    type : 'column',
                    data : $scope.percentsage,
                    name : 'Vessel',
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
                } ];

                console.log($scope.chartdata);
                $scope.activityGraph($scope.chartdata, '', 'bunkerCostData', 'Amount', 'column', $scope.category, true);

               
              //  $scope.activityGraph($scope.chartdata, '', 'bunkerCostData', 'Amount', 'column', [], false);

            }).error(function(data) {

            });
        
        }
        $scope.showportAgent =function(){
            if (new validationService().checkFormValidity($scope.salesReportportAgencyForm)) {
                $scope.reportportAgent();
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportportAgencyForm.$validationSummary), 5500, 'trustedHtml');
            }
        }
        $scope.reportportAgent=function(){

            $scope.obj={
                    vessel:$scope.portagentvessel,
                    year:$scope.portAgentyear,
                    month:$scope.portagentmonth
            }
            $http.post('app/salesreport/getPortandAgentCost', $scope.obj).success(function(datas) {
                $scope.dataport = datas.lSalesReportBean;
                $scope.labels = [];
                $scope.series = [];
                $scope.ctdata = [];
                $scope.chartdata = [];
               
                $scope.percentsage=[];
                $scope.category=[];
                angular.forEach($scope.dataport, function(row, idx) {
                    console.log(row);
                    $scope.category.push(row.label);
                    $scope.percentsage.push(row.cost);

                });
                $scope.chartdata = [ {
                    type : 'column',
                    data : $scope.percentsage,
                    name : 'Port',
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
                $scope.activityGraph($scope.chartdata, '', 'portagentData', 'Amount', 'column', $scope.category, true);

               
              

            }).error(function(data) {

            });
        
        }
        
        $scope.showmiscell =function(){
            if (new validationService().checkFormValidity($scope.salesReportmiscellForm)) {
                $scope.reportmiscell();
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportmiscellForm.$validationSummary), 5500, 'trustedHtml');
            }
        }
        
        $scope.reportmiscell=function(){

            $scope.obj={
                    vessel:$scope.miscellaneousvessel,
                    year:$scope.miscellaneousyear,
                    month:$scope.miscellaneousmonth
            }
            $http.post('app/salesreport/getMiscellaneCost', $scope.obj).success(function(datas) {
                $scope.datamis = datas.lSalesReportBean;
                $scope.labels = [];
                $scope.series = [];
                $scope.ctdata = [];
                $scope.chartdata = [];
             
                

                $scope.percentsage=[];
                $scope.category=[];
                angular.forEach($scope.datamis, function(row, idx) {
                    console.log(row);
                    $scope.category.push(row.label);
                    $scope.percentsage.push(row.cost);

                });
                $scope.chartdata = [ {
                    type : 'column',
                    data : $scope.percentsage,
                    name : 'Port',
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
                $scope.activityGraph($scope.chartdata, '', 'miscellaneousData', 'Amount', 'column', $scope.category, true);

               
               
             //   $scope.activityGraph($scope.chartdata, $scope.miscellaneousvessel, 'miscellaneousData', 'Amount', 'column', $scope.labels, true);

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
app.controller('punctualityCtrl', function(sharedProperties,validationService,toaster, $scope, $rootScope, $http, $location, $timeout, $state, $interval, logger, $log, ngDialog, $modal, utilsService, $window, $filter) {
    $scope.vesselList = [];
    $scope.lastyearList = [];
    $scope.actvessel = '';
    $scope.actlastyear = '';
    $scope.supplier = '';
    $scope.supplierList = '';
    $scope.supplierYearList = [];
    $scope.supplieryear = '';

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

    $scope.tab = 'vessel';
    $scope.tabclass = 'tab-pane active';
    $scope.SetIFrame = function(name) {
        $scope.tab = name;
        $scope.tabclass = 'tab-pane active';
    }

    $scope.dropdownData = function() {
        $scope.supplierYearList = $scope.getYear();
        $scope.lastyearList = $scope.getYear();

        $scope.actlastyear = $scope.lastyearList.length > 0 ? $scope.lastyearList[0].id : '';
        $scope.supplieryear = $scope.supplierYearList.length > 0 ? $scope.supplierYearList[0].id : '';

        $http.get('app/salesreport/getVesselData?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.vesselList = datas.lSalesReportBean;

            $scope.actvessel = $scope.vesselList.length > 0 ? $scope.vesselList[0].id : '';
            $scope.reportves();
        }).error(function(data) {

        });

        $http.get('app/salesreport/getVendorData').success(function(datas) {
            console.log(datas.lSalesReportBean);
            $scope.supplierList = datas.lSalesReportBean;

            $scope.supplier = $scope.supplierList.length > 0 ? $scope.supplierList[0].id : '';
            $scope.reportsup();
        }).error(function(data) {

        });

    }
    $scope.dropdownData();
    $scope.colors = [ '#0000FF', '#800000', '#4682B4', '#D2691E', '#483D8B', '#B8860B', '#008080', '#B22222', '#C71585', '#4B0082', '#808000', '#00FFFF' ];
    
    $scope.showves =function(){
        if (new validationService().checkFormValidity($scope.salesReportForm)) {
            $scope.reportves();
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportForm.$validationSummary), 5500, 'trustedHtml');
        }
    }
    
    $scope.showsup =function(){
        if (new validationService().checkFormValidity($scope.salesReportForm1)) {
            $scope.reportsup();
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportForm1.$validationSummary), 5500, 'trustedHtml');
        }
    }
    $scope.reportves=function(){

        $scope.resBody = {
            vessel : $scope.actvessel,
            year : $scope.actlastyear
        }
        $http.post('app/salesreport/getVesselPunctual', $scope.resBody).success(function(datas) {
            $scope.data = datas.lSalesReportBean;
            $scope.percentsage = [];

            $scope.category = [];
            angular.forEach($scope.data, function(row, idx) {
                $scope.category.push(row.port);
                $scope.percentsage.push(row.percentsage);

            });
            $scope.chartdata = [ {
                type : 'column',
                data : $scope.percentsage,
                name : 'Port',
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
            } ];

            console.log($scope.chartdata);
            $scope.activityGraph($scope.chartdata, '', 'vesselPunctualityData', '%(Percentage)', 'column', $scope.category, true);

        }).error(function(data) {

        });
    
    }
    $scope.reportsup=function(){

        $scope.resBody = {
            supplier : $scope.supplier,
            year : $scope.supplieryear
        }
        $http.post('app/salesreport/getBunkerPunctual', $scope.resBody).success(function(datas) {
            $scope.data = datas.lSalesReportBean;
            $scope.percentsage = [];

            $scope.category = [];
            angular.forEach($scope.data, function(row, idx) {
                $scope.category.push(row.port);
                $scope.percentsage.push(row.percentsage);

            });
            $scope.chartdata = [ {
                type : 'column',
                data : $scope.percentsage,
                name : 'Port',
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
            $scope.activityGraph($scope.chartdata, '', 'bunkerPuncData', '%(Percentage)', 'column', $scope.category, true);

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
                lineColor : '#000000',
                min: 0, max: 100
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
app.controller('costOfVoyageCtrl', function(sharedProperties,validationService,toaster, $scope, $rootScope, $http, $location, $timeout, $state, $interval, logger, $log, ngDialog, $modal, utilsService, $window, $filter) {
    $scope.costofvoyageList = [];
    $scope.costofvoyage = '';
    $scope.costofvessel = '';
    $scope.vesselList = [];
    $scope.colors = [ '#0000FF', '#800000', '#4682B4', '#D2691E', '#483D8B', '#B8860B', '#008080', '#B22222', '#C71585', '#4B0082', '#808000', '#00FFFF' ];
    $scope.sectorList=[];
    $scope.sector='';
    
    $scope.dropdownData = function() {

        $http.get('app/salesreport/getVesselData?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.vesselList = datas.lSalesReportBean;

            $scope.costofvessel = $scope.vesselList.length > 0 ? $scope.vesselList[0].id : '';

        }).error(function(data) {

        });
    }
    $scope.dropdownData();
    
    $scope.$watch('costofvoyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
         
            
            var obj = $filter('filter')($scope.costofvoyageList, {
                id : newValue
            });
            $scope.sector=obj[0].sector;
        } else {
      
            $scope.sectorList=[];
            $scope.sector='';
        }

    });

    $scope.$watch('costofvessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/salesreport/getVoyageData', newValue).success(function(datas) {
                $scope.costofvoyageList = datas.lSalesReportBean;
                $scope.costofvoyage = $scope.costofvoyageList.length > 0 ? $scope.costofvoyageList[0].id : '';
                $scope.report();
            }).error(function(data) {

            });
            
            $http.post('app/salesreport/getVesselSectorData', newValue).success(function(datas) {
                $scope.sectorList = datas.lSalesReportBean;
            
            }).error(function(data) {

            });
        } else {
            $scope.costofvoyageList=[];
            $scope.costofvoyage='';
            $scope.sectorList=[];
            $scope.sector='';
        }

    });

    
    $scope.show =function(){
        if (new validationService().checkFormValidity($scope.salesReportForm)) {
            $scope.report();
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportForm.$validationSummary), 5500, 'trustedHtml');
        }
    }
    $scope.report=function(){

        $http.post('app/salesreport/getCostofvoyage', $scope.costofvoyage).success(function(datas) {
            $scope.data = datas.lSalesReportBean;
            $scope.chartdataCstvoy = [];
            angular.forEach($scope.costofseries, function(row, idx) {

                var seriesdata = {
                    name : $scope.costofseries[idx],
                    color : $scope.colors[idx],
                    data : [ {
                        name : $scope.costofseries[idx],
                        color : $scope.colors[idx],
                        y : $scope.data[0][$scope.beandata[idx]],
                        dataLabels : {
                            enabled : true,
                            align : 'left',
                            style : {
                                fontWeight : 'bold',
                                fontSize: '13px',
                                fontFamily: 'Verdana, sans-serif'
                            },

                            verticalAlign : 'middle',
                            overflow : true,
                            crop : false
                        }
                    } ],
                    marker : {
                        fillColor : $scope.colors[idx],
                        lineWidth : 0,
                        lineColor : Highcharts.getOptions().colors[0]
                    }
                }

                $scope.chartdataCstvoy.push(seriesdata);
                $scope.activityGraph($scope.chartdataCstvoy, $scope.costofvoyage, 'costofvoyagegraph', 'Cost', 'column', [], false);
            });
        }).error(function(data) {

        });
    
    }
    
    $scope.costofseries = [ 'CHARTER HIRE', 'FO', 'DO', 'PORT AGENCY', 'LIABLTY', 'AWRP', 'EWRI', 'KR', 'LOH', 'ARMED GUARD', 'CEV' ];
    $scope.beandata = [ 'charterHireCost', 'foCost', 'doCost', 'portAgencyCost', 'liabltyCost', 'awrpCost', 'ewriCost', 'krCost', 'lohCost', 'armedGuardCost', 'cevCost' ];
   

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
app.controller('PAPerformanceCtrl', function(sharedProperties, validationService,toaster,$scope, $rootScope, $http, $location, $timeout, $state, $interval, logger, $log, ngDialog, $modal, utilsService, $window, $filter) {

    $scope.lastyearList = [];
    $scope.actvessel = '';
    $scope.actlastyear = '';
    $scope.vesselList = [];
    $scope.getYear = function() {
        var lastyearList = [];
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

    $scope.tab = 'teus';
    $scope.tabclass = 'tab-pane active';
    $scope.SetIFrame = function(name) {
        $scope.tab = name;
        $scope.tabclass = 'tab-pane active';
    }
    $scope.actsector='';
    $scope.sectorList=[];
    
    $scope.$watch('actvessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/salesreport/getVesselSectorData',newValue).success(function(datas) {
                  $scope.sectorList = datas.lSalesReportBean;            
               //   $scope.actsector=$scope.sectorList.length > 0 ? $scope.sectorList[0].id : '';
              }).error(function(data) {

              });
        }else{
            $scope.sectorList=[];
            $scope.actsector='';
        }
  });

    $scope.dropdownData = function() {
        $scope.getYear();

        $scope.actlastyear = $scope.lastyearList.length > 0 ? $scope.lastyearList[0].id : '';

        $http.get('app/salesreport/getVesselData?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.vesselList = datas.lSalesReportBean;

            $scope.actvessel = $scope.vesselList.length > 0 ? $scope.vesselList[0].id : '';
            $scope.report();
        }).error(function(data) {

        });
    }
    $scope.dropdownData();
    
    $scope.show =function(){
        if (new validationService().checkFormValidity($scope.salesReportForm)) {
            $scope.report();
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportForm.$validationSummary), 5500, 'trustedHtml');
        }
    }
    
    $scope.colors = [ '#0000FF', '#800000', '#4682B4', '#D2691E', '#483D8B', '#B8860B', '#008080', '#B22222', '#C71585', '#4B0082', '#808000', '#00FFFF' ];
    
    $scope.report=function(){

        $scope.resBody = {
            vessel : $scope.actvessel,
            year : $scope.actlastyear,
            sector:$scope.actsector
        }
        $http.post('app/salesreport/getActualProject', $scope.resBody).success(function(datas) {
            $scope.data = datas.lSalesReportBean;
            $scope.actualteus = [];
            $scope.projectTeus = [];
            $scope.actualWeight = [];
            $scope.projectWeight = [];
            $scope.category = [];
            angular.forEach($scope.data, function(row, idx) {
                $scope.category.push(row.voyage);
                $scope.actualteus.push(row.actualTeus);
                $scope.projectTeus.push(row.projectTeus);
                $scope.actualWeight.push(row.actualWeight);
                $scope.projectWeight.push(row.projectWeight);

            });
            $scope.chartdata = [ {
                type : 'line',
                data : $scope.projectTeus,
                name : 'Projection TEUS',
                color : $scope.colors[0]
            }, {
                type : 'line',
                data : $scope.actualteus,
                name : 'Actual TEUS',
                color : $scope.colors[1]
            } ];

            console.log($scope.chartdata);
            $scope.activityGraph($scope.chartdata, '', 'projecttuesData', 'TUES', 'line', $scope.category, true);

            $scope.chartdata1 = [ {

                type : 'line',
                data : $scope.projectWeight,
                name : 'Projection WEIGHT',
                color : $scope.colors[2]
            }, {
                type : 'line',
                data : $scope.actualWeight,
                name : 'Actual WEIGHT',
                color : $scope.colors[3]
            } ];

            console.log($scope.chartdata1);
            $scope.activityGraph($scope.chartdata1, '', 'projectWeightData', 'WEIGHT', 'line', $scope.category, true);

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

app.controller('activitiesCtrl', function(sharedProperties,validationService,toaster, $scope, $rootScope, $http, $location, $timeout, $state, $interval, logger, $log, ngDialog, $modal, utilsService, $window, $filter) {
    $scope.bocdataList = [];
    $scope.bocCodepro = '';
    $scope.sectorList=[];
    $scope.sector='';
    $scope.lastyearList=[];
    $scope.year='';
    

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
$scope.graphList=[];
$scope.graphtype='';
$scope.dropdownData = function() {
        $scope.lastyearList=$scope.getYear();
        $scope.graphList=  $scope.graphType();
        $scope.graphtype=$scope.graphList.length > 0 ? $scope.graphList[0].id : '';

        $http.get('app/salesreport/getBocData').success(function(datas) {
            $scope.bocdataList = datas.lSalesReportBean;
            $scope.bocCodepro = $scope.bocdataList.length > 0 ? $scope.bocdataList[0].id : '';
            $scope.report($scope.bocCodepro);
        }).error(function(data) {

        });
        
        $http.get('app/salesreport/getSectorData').success(function(datas) {
            $scope.sectorList = datas.lSalesReportBean;               
        }).error(function(data) {

        });
       
    }
    $scope.dropdownData();

    $scope.show =function(){
    	if (new validationService().checkFormValidity($scope.salesReportForm)) {
            $scope.report();
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportForm.$validationSummary), 5500, 'trustedHtml');
        }
    }
    
    $scope.colors = [ 'rgb(140, 54, 79)', 'rgb(81, 68, 75)', 'rgb(33, 144, 196)', 'rgb(184, 149, 95)', 'rgb(43, 140, 63)', 'rgb(49, 131, 61)', 'rgb(211, 19, 110)', '#B22222', '#C71585', '#4B0082', '#808000', '#00FFFF' ];
    
    $scope.report=function(){

        $scope.obj={
                bocData:$scope.bocCodepro,
                year:$scope.year,
                sector:$scope.sector
        }
        
        $http.post('app/salesreport/getBocCountData', $scope.obj).success(function(datas) {
            $scope.data = datas.lSalesReportBean;
            $scope.labels = [];
            $scope.series = [];
            $scope.ctdata = [];
            $scope.category=[];
            $scope.chartdata = [];
            angular.forEach($scope.data, function(row, idx) {
                

                $scope.labels.push(row.label);
                $scope.ctdata.push(row.cost);
                $scope.series.push(row.series);
                $scope.category.push(row.series);


            });
            
            $scope.chartdata = [ {
                type : $scope.graphtype,
                data : $scope.ctdata,
                name : $scope.bocCodepro,
                color : {
                    linearGradient: { x1: 0, x2: 0, y1: 0, y2: 1 },
                    stops: [
                        [0, '#CC0066'],
                        [1, '#FF6666'],
                        [2,'#CC6699']
                    ]
                },//$scope.colors[0],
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

          //$scope.bocCodepro
            
            $scope.activityGraph($scope.chartdata, '', 'activityBocData', 'Total TEUS', $scope.graphtype, $scope.category, true);
         //   $scope.activityGraph($scope.chartdata,'' , 'activityBocData', 'Total TEUS', 'column', $scope.series, true);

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

app.controller('salesReportCtrl', function(sharedProperties, $scope, $rootScope, $http, $location, $timeout, $state, $interval, logger, $log, ngDialog, $modal, utilsService, $window, $filter) {
    $scope.bocdataList = [];
    $scope.vesselList = [];
    $scope.lastyearList = [];
    $scope.costofvoyageList = [];
    $scope.supplierList = [];
    $scope.monthList = [];
    $scope.bocCodepro = '';
    $scope.actvessel = '';
    $scope.actlastyear = '';
    $scope.costofvessel = '';
    $scope.costofvoyage = '';
    $scope.bunkersupplier = '';
    $scope.bunkerYear = '';
    $scope.punctyear = '';
    $scope.punctvessel = '';

    var bocdata = '';

    $scope.tab = 'Activities';
    $scope.tabclass = 'tab-pane active';
    $scope.SetIFrame = function(name) {
        $scope.tab = name;
        $scope.tabclass = 'tab-pane active';
    }

    $scope.getYear = function() {
        var lastyearList = [];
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

    $scope.getMonth = function() {
        var monthNames = [ "JAN", "FEB", "MAR", "APR", "MAY", "JUN", "JUL", "AUG", "SEP", "OCT", "NOV", "DEC" ];

        for (var i = 0; i < monthNames.length; i++) {
            var data = {};
            var mon = monthNames[i];
            data['id'] = "" + mon;
            data['text'] = "" + mon;
            $scope.monthList.push(data);
        }
        return $scope.monthList;
    }

    $scope.dropdownData = function() {
        $scope.getYear();
        $scope.getMonth();
        $scope.actlastyear = $scope.lastyearList.length > 0 ? $scope.lastyearList[0].id : '';
        $http.get('app/salesreport/getBocData').success(function(datas) {
            $scope.bocdataList = datas.lSalesReportBean;
            $scope.bocCodepro = $scope.bocdataList.length > 0 ? $scope.bocdataList[0].id : '';

        }).error(function(data) {

        });
        $http.get('app/salesreport/getVesselData?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.vesselList = datas.lSalesReportBean;

            $scope.actvessel = $scope.vesselList.length > 0 ? $scope.vesselList[0].id : '';
            $scope.costofvessel = $scope.vesselList.length > 0 ? $scope.vesselList[0].id : '';

        }).error(function(data) {

        });
    }

    $scope.colors = [ '#0000FF', '#800000', '#4682B4', '#D2691E', '#483D8B', '#B8860B', '#008080', '#B22222', '#C71585', '#4B0082', '#808000', '#00FFFF' ];
    $scope.$watch('bocCodepro', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/salesreport/getBocCountData', newValue).success(function(datas) {
                $scope.data = datas.lSalesReportBean;
                $scope.labels = [];
                $scope.series = [];
                $scope.ctdata = [];
                $scope.chartdata = [];
                angular.forEach($scope.data, function(row, idx) {
                    $scope.labels.push(row.label);
                    $scope.ctdata.push(row.cost);
                    $scope.series.push(row.series);

                    var seriesdata = {
                        name : row.series,
                        color : $scope.colors[idx],
                        data : [ {
                            name : row.label,
                            color : $scope.colors[idx],
                            y : row.cost,
                            dataLabels : {
                                enabled : true,
                                align : 'left',
                                style : {
                                    fontWeight : 'bold',
                                    fontSize: '13px',
                                    fontFamily: 'Verdana, sans-serif'
                                },

                                verticalAlign : 'middle',
                                overflow : true,
                                crop : false
                            }
                        } ],
                        marker : {
                            fillColor : $scope.colors[idx],
                            lineWidth : 0,
                            lineColor : Highcharts.getOptions().colors[0]
                        }
                    }

                    $scope.chartdata.push(seriesdata);

                });
                // $scope.chartdata.push($scope.ctdata)
                console.log($scope.labels);
                console.log($scope.chartdata);
                console.log($scope.series);
                $scope.activityGraph($scope.chartdata, newValue, 'activityBocData', 'Total TEUS', 'column', [], false);

                // $scope.labels= ["ASX,BOCS01:715516", "IGI,BOCS01:1142897", "NMG,BOCS01:1409898"];
                // $scope.chartdata= [[715516, 1142897, 1409898]];
                //  $scope.series= ["ASX", "IGI", "NMG"];
            }).error(function(data) {

            });
        } else {

        }

    });

    $scope.$watch('actvessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined && $scope.actlastyear != '' && $scope.actlastyear != undefined) {
            $scope.resBody = {
                vessel : newValue,
                year : $scope.actlastyear
            }
            $http.post('app/salesreport/getActualProject', $scope.resBody).success(function(datas) {
                $scope.data = datas.lSalesReportBean;
                $scope.actualteus = [];
                $scope.projectTeus = [];
                $scope.actualWeight = [];
                $scope.projectWeight = [];
                $scope.category = [];
                angular.forEach($scope.data, function(row, idx) {
                    $scope.category.push(row.voyage);
                    $scope.actualteus.push(row.actualTeus);
                    $scope.projectTeus.push(row.projectTeus);
                    $scope.actualWeight.push(row.actualWeight);
                    $scope.projectWeight.push(row.projectWeight);

                });
                $scope.chartdata = [ {
                    type : 'line',
                    data : $scope.projectTeus,
                    name : 'Projection TEUS',
                    color : $scope.colors[0]
                }, {
                    type : 'line',
                    data : $scope.actualteus,
                    name : 'Actual TEUS',
                    color : $scope.colors[1]
                } ];

                console.log($scope.chartdata);
                $scope.activityGraph($scope.chartdata, '', 'projecttuesData', 'TUES', 'line', $scope.category, true);

                $scope.chartdata1 = [ {

                    type : 'line',
                    data : $scope.projectWeight,
                    name : 'Projection WEIGHT',
                    color : $scope.colors[2]
                }, {
                    type : 'line',
                    data : $scope.actualWeight,
                    name : 'Actual WEIGHT',
                    color : $scope.colors[3]
                } ];

                console.log($scope.chartdata1);
                $scope.activityGraph($scope.chartdata1, '', 'projectWeightData', 'WEIGHT', 'line', $scope.category, true);

            }).error(function(data) {

            });
        } else {

        }

    });
    $scope.$watch('actlastyear', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined && $scope.actvessel != '' && $scope.actvessel != undefined) {
            $scope.resBody = {
                vessel : $scope.actvessel,
                year : newValue
            }
            $http.post('app/salesreport/getActualProject', $scope.resBody).success(function(datas) {
                $scope.data = datas.lSalesReportBean;
                $scope.actualteus = [];
                $scope.projectTeus = [];
                $scope.actualWeight = [];
                $scope.projectWeight = [];
                $scope.category = [];
                angular.forEach($scope.data, function(row, idx) {
                    $scope.category.push(row.voyage);
                    $scope.actualteus.push(row.actualTeus);
                    $scope.projectTeus.push(row.projectTeus);
                    $scope.actualWeight.push(row.actualWeight);
                    $scope.projectWeight.push(row.projectWeight);

                });
                $scope.chartdata = [ {
                    type : 'line',
                    data : $scope.projectTeus,
                    name : 'Projection TEUS',
                    color : $scope.colors[0]
                }, {
                    type : 'line',
                    data : $scope.actualteus,
                    name : 'Actual TEUS',
                    color : $scope.colors[1]
                } ];

                console.log($scope.chartdata);
                $scope.activityGraph($scope.chartdata, '', 'projecttuesData', 'TUES', 'line', $scope.category, true);

                $scope.chartdata1 = [ {

                    type : 'line',
                    data : $scope.projectWeight,
                    name : 'Projection WEIGHT',
                    color : $scope.colors[2]
                }, {
                    type : 'line',
                    data : $scope.actualWeight,
                    name : 'Actual WEIGHT',
                    color : $scope.colors[3]
                } ];

                console.log($scope.chartdata1);
                $scope.activityGraph($scope.chartdata1, '', 'projectWeightData', 'WEIGHT', 'line', $scope.category, true);

            }).error(function(data) {

            });
        } else {

        }

    });

    $scope.$watch('costofvessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/salesreport/getVoyageData', newValue).success(function(datas) {
                $scope.costofvoyageList = datas.lSalesReportBean;
                $scope.costofvoyage = $scope.costofvoyageList.length > 0 ? $scope.costofvoyageList[0].id : '';
            }).error(function(data) {

            });
        } else {

        }

    });
    $scope.costofseries = [ 'CHARTER HIRE', 'FO', 'DO', 'PORT AGENCY', 'LIABLTY', 'AWRP', 'EWRI', 'KR', 'LOH', 'ARMED GUARD', 'CEV' ];
    $scope.beandata = [ 'charterHireCost', 'foCost', 'doCost', 'portAgencyCost', 'liabltyCost', 'awrpCost', 'ewriCost', 'krCost', 'lohCost', 'armedGuardCost', 'cevCost' ];
    $scope.$watch('costofvoyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/salesreport/getCostofvoyage', newValue).success(function(datas) {
                $scope.data = datas.lSalesReportBean;
                $scope.chartdataCstvoy = [];
                angular.forEach($scope.costofseries, function(row, idx) {

                    var seriesdata = {
                        name : $scope.costofseries[idx],
                        color : $scope.colors[idx],
                        data : [ {
                            name : $scope.costofseries[idx],
                            color : $scope.colors[idx],
                            y : $scope.data[0][$scope.beandata[idx]],
                            dataLabels : {
                                enabled : true,
                                align : 'left',
                                style : {
                                    fontWeight : 'bold',
                                    fontSize: '13px',
                                    fontFamily: 'Verdana, sans-serif'
                                },

                                verticalAlign : 'middle',
                                overflow : true,
                                crop : false
                            }
                        } ],
                        marker : {
                            fillColor : $scope.colors[idx],
                            lineWidth : 0,
                            lineColor : Highcharts.getOptions().colors[0]
                        }
                    }

                    $scope.chartdataCstvoy.push(seriesdata);
                    $scope.activityGraph($scope.chartdataCstvoy, newValue, 'costofvoyagegraph', 'Cost', 'column', [], false);
                });
            }).error(function(data) {

            });
        } else {

        }

    });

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

    $scope.dropdownData();

});
