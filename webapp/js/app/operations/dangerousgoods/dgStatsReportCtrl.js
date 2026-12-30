app.controller('dgStatsReportCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,$timeout,validationService, toaster) {
    
    $scope.itemsByPage = 150;
 
 
 
   $scope.dgstats={
    month:'',
	year:"ALL",
	monthobj:[],
	sheetcheck:'yes',
	user:''
    }
    
    
    $scope.defaultUser ="";
    
    $scope.dguserslist =[];
    
      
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
                
                
     $http.get('app/dangerousGoods/getDgUsersList').success(function(data) {
			$scope.dguserslist = data;
 	});
		
		
 /*$scope.$watch('dgstats.user', function(newValue, oldValue) {
        if (newValue == '' || newValue == undefined || newValue == null) {
 
        $http.get('app/dangerousGoods/getDgUsersList').success(function(data) {
			 
			$scope.dgstats.user = data[0].id;
 	     });
 	
          } 
    });
    
    */
	 
       $scope.changeView = function() {
		       
  		     if ($scope.dgstats.sheetcheck =='yes') {
	
 			    $scope.searchOverall();
 			    
		        }else {
			
			    $scope.searchusers();
			  
	        	}
		      
		    }
		    
		    
    
    
    
     $scope.searchOverall = function(){
	
	
	if ($scope.dgstats.month == null || $scope.dgstats.month ==  undefined){
			
			$scope.dgstats.month = "";
		}
		
		if ($scope.dgstats.year == null || $scope.dgstats.year ==  undefined){
			
			$scope.dgstats.year = "";
		}
	 
              $http.post('app/dangerousGoods/getDGstatsLineGraph',$scope.dgstats).success(function(data) {
                console.log(data);
                
                if(data.dgSatsLineGrp.length>0){
	
		         var data1 = [];//x axis
          	     var data2 = [];// charge
          	     var data3 = [];//y axis
	         
	          for(var i=0;i<data.dgSatsLineGrp.length;i++){
    	       $scope.rowCollection = data.dgSatsLineGrp;
	
			   data1.push(data.dgSatsLineGrp[i].yrMonthRng);
			   data3.push(data.dgSatsLineGrp[i].valcnt);
			   data2.push(data.dgSatsLineGrp[i].status);
 			 }
 			 
 			   var series1 = generateData(data1, data2, data3);
            
            function generateData(cats, names, points) {
                var ret = {},
                    ps = [],
                    series = [],
                    len = cats.length;

                //concat to get points
                for (var i = 0; i < len; i++) {
                    ps[i] = [cats[i],points[i],names[i]];

                }
                names = [];
                //generate series and split points
                for (i = 0; i < len; i++) {
                    var p = ps[i],
                        sIndex = $.inArray(p[2], names);

                    if (sIndex < 0) {
                        sIndex = names.push(p[2]) - 1;
                        series.push({
                            name: p[2],
                            data: []
                        });
                    }
                    series[sIndex].data.push(p);
                   
                }
                console.log(series);
                return series;
            }
            
            
                      var title = {
                text : 'Month-Year  Wise DG Ticket Summary'
            };

            var subtitle = {
                text : []
            };
            
            var chart = {
                type: 'line'
            };

            var xAxis = {
            		 type: 'category',
            	        labels: {
            	            rotation: -45,
            	            style: {
            	                fontSize: '13px',
            	                fontFamily: 'Verdana, sans-serif'
            	            }
            	        },
                title : {
                    text : 'Status'
                }
            };
            var yAxis = {
                title : {
                    text : 'Ticket Counts/Avg TAT(Mins)'
                }
            };
    var tooltip = {
    headerFormat: '<span style="font-size:10px"></span><table>',
    pointFormatter: function() {
        var intervalOrCount;
        if (this.series.name.includes('TAT')) {
            intervalOrCount = convertToInterval(this.y);
        } else {
            intervalOrCount = this.y;
        }
        return '<tr><td style="color:' + this.series.color + ';padding:0">' + this.series.name + ': </td>' +
               '<td style="padding:0"><b>' + intervalOrCount + '</b></td></tr>';
    },
    footerFormat: '</table>',
    shared: true,
    useHTML: true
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
            var series =series1;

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

            }else{
            	logger.logError("No Data Found!!");
            }
                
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
     
     
       function convertToMinutes(interval) {
                var parts = interval.split(':');
                return parseInt(parts[0], 10) * 60 + parseInt(parts[1], 10);
            }
     
    
     $scope.searchusers = function(){
	
	
	if ($scope.dgstats.month == null || $scope.dgstats.month ==  undefined){
			
			$scope.dgstats.month = "";
		}
		
		if ($scope.dgstats.year == null || $scope.dgstats.year ==  undefined){
			
			$scope.dgstats.year = "";
		}
	 
		
		
	  if ($scope.dgstats.user == null || $scope.dgstats.user ==  undefined || $scope.dgstats.user == ""){
			
			return logger.logError("Please  choose the DG user field  to get the User based Graph...");
		}
 	 
              $http.post('app/dangerousGoods/getDGstatsLineGraph',$scope.dgstats).success(function(data) {
                console.log(data);
                
                if(data.dgSatsUserGrp.length>0){
	
		         var data1 = [];//x axis
          	     var data2 = [];// charge
          	     var data3 = [];//y axis
	         
	          for(var i=0;i<data.dgSatsUserGrp.length;i++){
    	       $scope.rowCollection = data.dgSatsUserGrp;
	
			   data1.push(data.dgSatsUserGrp[i].yrMonthRng);
			   
			   if (data.dgSatsUserGrp[i].status.includes('TAT')) {
					 
					  data3.push( convertToMinutes(data.dgSatsUserGrp[i].tat));
					   
 				
				} else {
					   data3.push(data.dgSatsUserGrp[i].valcnt);
 				}
				
				 
			   data2.push(data.dgSatsUserGrp[i].status);
 			 }
 			 
 			   var series1 = generateData(data1, data2, data3);
            
            function generateData(cats, names, points) {
                var ret = {},
                    ps = [],
                    series = [],
                    len = cats.length;

                //concat to get points
                for (var i = 0; i < len; i++) {
                    ps[i] = [cats[i],points[i],names[i]];

                }
                names = [];
                //generate series and split points
                for (i = 0; i < len; i++) {
                    var p = ps[i],
                        sIndex = $.inArray(p[2], names);

                    if (sIndex < 0) {
                        sIndex = names.push(p[2]) - 1;
                        series.push({
                            name: p[2],
                            data: []
                        });
                    }
                    series[sIndex].data.push(p);
                   
                }
                console.log(series);
                return series;
            }
            
            
                      var title = {
                text : ' User Based  DG Ticket Summary'
            };

            var subtitle = {
                text : []
            };
            
            var chart = {
                type: 'line'
            };

            var xAxis = {
            		 type: 'category',
            	        labels: {
            	            rotation: -45,
            	            style: {
            	                fontSize: '13px',
            	                fontFamily: 'Verdana, sans-serif'
            	            }
            	        },
                title : {
                    text : 'MONTH - YEAR'
                }
            };
            var yAxis = {
                title : {
                    text : 'TAT/Per User Count'
                }
            };
var tooltip = {
    headerFormat: '<span style="font-size:10px"></span><table>',
    pointFormatter: function() {
        var intervalOrCount;
        if (this.series.name.includes('TAT')) {
            intervalOrCount = convertToInterval(this.y);
        } else {
            intervalOrCount = this.y;
        }
        return '<tr><td style="color:' + this.series.color + ';padding:0">' + this.series.name + ': </td>' +
               '<td style="padding:0"><b>' + intervalOrCount + '</b></td></tr>';
    },
    footerFormat: '</table>',
    shared: true,
    useHTML: true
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
            var series =series1;

	            var json = {};
            json.title = title;
            json.subtitle = subtitle;
            json.xAxis = xAxis;
            json.yAxis = yAxis;
            json.series = series;
            json.credits = credits;
            json.tooltip = tooltip;
            json.plotOptions = plotOptions;
            $('#containerUser').highcharts(json);

            }else{
            	logger.logError("No Data Found!!");
            }
                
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
     function convertToInterval(minutes) {
    var hours = Math.floor(minutes / 60);
    var mins = minutes % 60;
    return hours + 'hr ' + mins + 'm';
}
     
    
    
});
