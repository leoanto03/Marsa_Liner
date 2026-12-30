 app.controller('dgstaticsCtrl', function($scope, $rootScope, $http, $location, logger, 
        $log, ngDialog, $modal, utilsService, $filter, $window, $stateParams,
        $state, sharedProperties, toaster, validationService,$controller, $timeout) {

    $scope.sectorList = [];
    $scope.portList = [];
   const now = new Date();
    const currentYear = now.getFullYear();
 
 $scope.dgstats =  {
	
	opencnt:0,
	aprcnt:0,
	rejcnt:0,
	pendcnt:0,
	poacnt:0,
	oarcnt:0,
	splAvgTAT:'',
	tot:0,
	folupcnt:0,
	autocloseCnt:0,
	avgMailperMonth:0,
	mailpertkt:0,
	month:'',
	year:"ALL",
	monthobj:[]
}
  
   $scope.cleardata = function(id) {
            $timeout(function() {
                $("#" + id).multiselect('deselectAll', false);
                $("#" + id).multiselect('updateButtonText');
                $("#" + id).multiselect('rebuild');

            }, 2, false);
        }
        
    $scope.yearList=[
        
        { id: '2023', text: '2023' },
        { id: '2024', text: '2024' },
        { id: '2025', text: '2025' },
       { id: '2026', text: '2026' },
        { id: '2027', text: '2027' },
         { id: '2028', text: '2028' },
          { id: '2029', text: '2029' },
          { id: '2030', text: '2030' },
           { id: 'ALL', text: 'ALL' }
  ]
  
  
  $scope.oldmonthobj = [];
  
 $scope.monthList = [];
        
        var month = {};
        month.id = '01';
        month.text = 'JAN';
        $scope.monthList.push(month);
        month = {};
        month.id = '02';
        month.text = 'FEB';
        $scope.monthList.push(month);
        month = {};
        month.id = '03';
        month.text = 'MAR';
        $scope.monthList.push(month);
        month = {};
        month.id = '04';
        month.text = 'APR';
        $scope.monthList.push(month);
        month = {};
        month.id = '05';
        month.text = 'MAY';
        $scope.monthList.push(month);
        month = {};
        month.id = '06';
        month.text = 'JUN';
        $scope.monthList.push(month);
        month = {};
        month.id = '07';
        month.text = 'JUL';
        $scope.monthList.push(month);
        month = {};
        month.id = '08';
        month.text = 'AUG';
        $scope.monthList.push(month);
        month = {};
        month.id = '09';
        month.text = 'SEP';
        $scope.monthList.push(month);
        month = {};
        month.id = '10';
        month.text = 'OCT';
        $scope.monthList.push(month);
        month = {};
        month.id = '11';
        month.text = 'NOV';
        $scope.monthList.push(month);
        month = {};
        month.id = '12';
        month.text = 'DEC';
        $scope.monthList.push(month);//{
           
            
            $timeout(function() { 
                
                $("#txtmonth").multiselect({
                    maxHeight: 400,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                        debugger;
                      var groupCodes = "";
                      var month = "";
                      $scope.oldmonthobj = $scope.dgstats.monthobj;
                      if($scope.dgstats.monthobj.length>0){
                          angular.forEach($scope.dgstats.monthobj, function (item, key) {
                              debugger;
                              if($scope.dgstats.monthobj.length>0){
                                  debugger;
                                  if($scope.dgstats.monthobj[key]!=undefined){
                                      
                                      var companyCode = item;
                                      
                                      if(groupCodes==""){
                                          groupCodes = item;
                                      }else{
                                          groupCodes +=","+ item;
                                      }       
                                      $scope.dgstats.month = groupCodes;
                                   }                             
                              }                              
                          });
                      }else{
                          $scope.dgstats.month = '';
                      }
                      console.log($scope.dgstats.month);
                    }
                  });
                $("#txtmonth").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                
                }, 2, false);
            
      $scope.avgtat = 0;      
      $scope.noofexceed24 = 0;
    $scope.apr_reject_data = [];      
    $scope.avgtatperUsr = [];  
    $scope.showavg =  false;
    $scope.search = function(){
	
	
	if ($scope.dgstats.month == null || $scope.dgstats.month ==  undefined){
			
			$scope.dgstats.month = "";
		}
		
		if ($scope.dgstats.year == null || $scope.dgstats.year ==  undefined){
			
			$scope.dgstats.year = "";
		}
		
		
	
	$scope.allcounts();
	 
              $http.post('app/dangerousGoods/getDgPieforAprRejStats',$scope.dgstats).success(function(data) {
                console.log(data);
                 $scope.showavg =  true;
  	                 $scope.apr_reject_data = data.apr_reject_list ;
 	                  $scope.avgtat = data.avgtat;
 	                   $scope.noofexceed24 = data.noofexceed24;
 	                  $scope.avgtatperUsr = data.avgtatperUsr;
   	                  $scope.apr_rejectChart ();
 	                 
 
                     var groupCodes = "";
                      var month = "";
                      $scope.dgstats.monthobj =  $scope.oldmonthobj;
                      if($scope.dgstats.monthobj.length>0){
                          angular.forEach($scope.dgstats.monthobj, function (item, key) {
                              debugger;
                              if($scope.dgstats.monthobj.length>0){
                                  debugger;
                                  if($scope.dgstats.monthobj[key]!=undefined){
                                      
                                      var companyCode = item;
                                      
                                      if(groupCodes==""){
                                          groupCodes = item;
                                      }else{
                                          groupCodes +=","+ item;
                                      }       
                                      $scope.dgstats.month = groupCodes;
                                   }                             
                              }                              
                          });
                      }else{
                          $scope.dgstats.month = '';
                      }
                
              })
              
              
     }
     
     
     if ($scope.dgstats.month == null || $scope.dgstats.month ==  undefined){
			
			$scope.dgstats.month = "";
		}
		
		if ($scope.dgstats.year == null || $scope.dgstats.year ==  undefined){
			
			$scope.dgstats.year = "";
		}
		
		
              $http.post('app/dangerousGoods/getDgPieforAprRejStats',$scope.dgstats).success(function(data) {
                console.log(data);
                 $scope.showavg =  true;
  	                 $scope.apr_reject_data = data.apr_reject_list ;
 	                  $scope.avgtat = data.avgtat;
 	                   $scope.noofexceed24 = data.noofexceed24;
 	                  $scope.avgtatperUsr = data.avgtatperUsr;
   	                  $scope.apr_rejectChart ();
 	                 
 
                
              })
            
         
 $scope.allcounts = function (){
	
               $http.post('app/dangerousGoods/dgOnloadstatscnt',$scope.dgstats).success(function(data) {
  	           $scope.dgstats  =  data;
   	            $scope.TotaticketChart();
                 })
                 
}
 $scope.allcounts();
                 
                 $scope.TotaticketChart  =  function (){
	
            
                   Highcharts.setOptions({
	                    colors: [ '#0ca918', '#ff0abf' ,'#ff1515']
	                 
	                });

	                // Build the chart
	                Highcharts.chart('container', {
	                    chart: {
	                    plotBackgroundColor: null,
			            plotBorderWidth: null,
			            plotShadow: false,
			            type: 'pie',
			            height: (10 / 13 * 100) + '%' 
	                    },
	                    credits: {
	                        enabled: false
	                      },
	                    title: {
	                        text: ''
	                    },
	                    tooltip: { 
		                shared: true,
	                     },
	                    accessibility: {
	                        point: {
	                            valueSuffix: ''
	                        }
	                    },
	                    plotOptions: {
	                        pie: {
	                            allowPointSelect: false,
	                            cursor: 'pointer',
	                            size: '125%',
	                            dataLabels: {
	                                enabled: false
	                            }
	                        },
	                        series: {
	                            states: {
	                                inactive: {
	                                    opacity: 1,
	                                },
	                            },
	                        }
	                    },
	                    series: [{
	                        name: 'Count',
	                        data: [
			                { name: 'Open Tickets', y: $scope.dgstats.opencnt },
 			                { name: 'Approved Tickets', y: $scope.dgstats.aprcnt },
			                { name: 'Pending Tickets', y: $scope.dgstats.pendcnt }
	                          
	                        ]
	                    }],
	                    navigation: {
	                        buttonOptions: {
	                            enabled: false
	                        }
	                    }
	                });
			 
     
}
     
     
     
   $scope.apr_rejectChart  =  function (){
	
	
	  // Build the chart
	                Highcharts.chart('dgAprRejstat', {
	                 chart: {
                plotBackgroundColor: null,
                plotBorderWidth: null,
                plotShadow: false,
                type: 'pie'
            },
	                     exporting: {
        buttons: {
            contextButton: {
                menuItems: Highcharts.defaultOptions.exporting.buttons.contextButton.menuItems.slice(0,7)
            }
        }
    },
	          title: {
                text: '<b>Number of requests handled per user (rejected and approved)</b>',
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
                data: $scope.apr_reject_data ,
             }] 
             
	                });
			 
     }
     
      
      $scope.resetButton = function () {
	
	 $scope.cleardata('txtmonth');
	 $scope.dgstats.year = "ALL"; 
	 $scope.allcounts();
	  $scope.showavg =  false;
	   $scope.search();
}

$scope.countPopup =  function (type, count,year,month){
	
	$scope.dgstatus = type;
	$scope.dgcount = count;
	$scope.dgyear = year;
	$scope.dgmonth = month;
	 $scope.dgCountist = [];
	 if (count != 0){
		
		if ($scope.dgmonth == null || $scope.dgmonth ==  undefined){
			
			$scope.dgmonth = "";
		}
		
		if ($scope.dgyear == null || $scope.dgyear ==  undefined){
			
			$scope.dgyear = "";
		}
		
	
		
	
	   $http.get('app/dangerousGoods/getCountDetails?status='+$scope.dgstatus+'&month='+$scope.dgmonth+'&year='+$scope.dgyear)
	   .success(function(data) {
                  
                $scope.dgCountist=data.countList;
            }).error(function(datas) {
    });
            
             $scope.itemsByPage = 150;
            
	  ngDialog.open({
         scope : $scope,
          template : 'views/operations/dangerousgoods/DgstatsCountpop.jsp',
          controller : $controller('dgStatsCountCtrl', {
          $scope : $scope,
        }),
            className : 'ngdialog-theme-plain',
              showClose : false,
                  closeByDocument : false,
                   closeByEscape : true
           });
	
		
	}else {
		
		  logger.logError("No Record Found...");
	}
}
   

 
});

app.controller('dgStatsCountCtrl', function($scope, $http, ngDialog, logger,toaster, $rootScope,$filter,$timeout){
     
    $scope.popupCancel = function() {
        ngDialog.close();
     };
    
    
    $scope.dgtktCnt = {
	
	year:$scope.year,
	month:$scope.dgmonth,
	status:$scope.dgstatus,
	statsCount:$scope.dgcount,
	filePath:'',
	fileName:''
}
    
    
 $scope.exportExcel = function() {
               
  if ( $scope.dgtktCnt.year ==  null ||  $scope.dgtktCnt.year== undefined){
	 
	 $scope.dgtktCnt.year = "";
	
    }

if ( $scope.dgtktCnt.month ==  null ||  $scope.dgtktCnt.month== undefined){
	$scope.dgtktCnt.month = "";
	
    }

            $http.post('app/dangerousGoods/generateCountDetailsExcel', $scope.dgtktCnt).success(function(data) {
                if (data.success == true) {
                    logger.logSuccess("Report Exported successfully!");
                    $scope.dgtktCnt.filePath="filePath/"+data.fileName;
                    $scope.dgtktCnt.fileName=data.fileName;
                    $timeout(function(){
	                $('#excelExportDG').simulateClick('click')
	   },100);
                }
           }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
              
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
    
    
    
});
 
