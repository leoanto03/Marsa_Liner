'use strict';
app.controller('milahaCtrl', function(sharedProperties, $scope, $rootScope, $http, $location, $timeout, $state, $interval, logger, $log, ngDialog, $modal, utilsService, $window, $filter) {

	 $scope.monthList = [];
	 $scope.yearList = [];
	
	 $scope.colors = [ '#0000FF', '#800000', '#4682B4', '#D2691E', '#483D8B', '#B8860B', '#008080', '#B22222', '#C71585', '#4B0082', '#808000', '#00FFFF' ];
		 var months = [ 'JAN', 'FEB', 'MAR', 'APR', 'MAY', 'JUN', 'JUL', 'AUG', 'SEP', 'OCT', 'NOV', 'DEC'];
		    var monthsNum = [ 1,2,3,4,5,6,7,8,9,10,11,12];
		    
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
		    $scope.feetYear='';
		    $scope.feetSector='';
		    $scope.feetVoyage='';
		    $scope.feetMonth1='';
		    $scope.feetMonth2='';
		    
		    $scope.dropdownData = function() {
				
				$scope.monthList=	$scope.getMonth();
				$scope.yearList=	$scope.getYear();
			    $http.get('app/salesreport/getSectorData').success(function(datas) {
		            $scope.sectorList = datas.lSalesReportBean;		          
		        }).error(function(data) {

		        });
			    var formCode = $('#form_code_id').val();
			    $http.get('app/salesreport/getVesselData?formCode='+$('#form_code_id').val()).success(function(datas) {
		            $scope.vesselList = datas.lSalesReportBean;		          
		        }).error(function(data) {

		        });
			}
		    $scope.voyageList=[];
		    $scope.sectorList=[];
		    
		    $scope.vesselList=[];
		    $scope.$watch('feetSector', function(newValue, oldValue) {
		    	  if (newValue != '' && newValue != undefined) {
		    		  $http.post('app/salesreport/getSectorVoyageData',newValue).success(function(datas) {
				            $scope.voyageList = datas.lSalesReportBean;		          
				        }).error(function(data) {

				        });
		    	  }else{
		    		  $scope.voyageList=[];
		    		  $scope.feetVoyage='';
		    	  }
		    });
		    $scope.$watch('capacityVessel', function(newValue, oldValue) {
		    	  if (newValue != '' && newValue != undefined) {
		    		  $http.post('app/salesreport/getVesselSectorData',newValue).success(function(datas) {
				            $scope.sectorList = datas.lSalesReportBean;		          
				        }).error(function(data) {

				        });
		    	  }else{
		    		  $scope.sectorList=[];
		    		  $scope.capacitySector='';
		    	  }
		    });
		    
		    
		    $scope.$watch('ladenVessel', function(newValue, oldValue) {
		    	  if (newValue != '' && newValue != undefined) {
		    		  $http.post('app/salesreport/getVesselSectorData',newValue).success(function(datas) {
				            $scope.sectorList = datas.lSalesReportBean;		          
				        }).error(function(data) {

				        });
		    	  }else{
		    		  $scope.sectorList=[];
		    		  $scope.ladenSector='';
		    	  }
		    });
		    
		    $scope.$watch('costperVessel', function(newValue, oldValue) {
		    	  if (newValue != '' && newValue != undefined) {
		    		  $http.post('app/salesreport/getVesselSectorData',newValue).success(function(datas) {
				            $scope.sectorList = datas.lSalesReportBean;		          
				        }).error(function(data) {

				        });
		    	  }else{
		    		  $scope.sectorList=[];
		    		  $scope.costperSector='';
		    	  }
		    });
		    
		    
			$scope.dropdownData();
			
		    $scope.capacityYear='';
		    $scope.capacitySector='';
		    $scope.capacityVessel='';
		    $scope.capacityMonth1='';
		    $scope.capacityMonth2='';
		    
		    $scope.ladenYear='';
		    $scope.ladenSector='';
		    $scope.ladenVessel='';
		    $scope.ladenMonth1='';
		    $scope.ladenMonth2='';
			
		    $scope.tab = 'feetavail';
		    $scope.tabclass = 'tab-pane active';
		    $scope.SetIFrame = function(name) {
		        $scope.tab = name;
		        $scope.tabclass = 'tab-pane active';
		    }
		    
		    
		    
		    $scope.costperYear='';
		    $scope.costperSector='';
		    $scope.costperVessel='';
		    $scope.costperMonth1='';
		    $scope.costperMonth2='';
			
		    
		    $scope.costperGridDataFunc=function(){


				$scope.obj = {
					year : $scope.costperYear,
					sector : $scope.costperSector,
					vessl :$scope.costperVessel,
					month1:$scope.costperMonth1,
					month2:$scope.costperMonth2
					
				}
				
				
				$http.post('app/salesreport/getCostPerTeusMilaha', $scope.obj).success(function(datas) {
					$scope.data = datas.lSalesReportBean;
					
					$scope.avgScro = [];
					$scope.actualteu = [];
					
					$scope.category = [];
					angular.forEach($scope.data, function(row, idx) {
						
						$scope.actualteu.push(row.actualutili);
						$scope.avgScro.push(row.avgValue);
						$scope.category.push(row.label);
					});
					$scope.chartdata = [ {
						type : 'line',
						data : $scope.avgScro,
						name : 'Budget Cost per TEUS Lifted',
						color : $scope.colors[0]
					}, {
						type : 'line',
						data : $scope.actualteu,
						name : 'Actual Cost per TEUS Lifted',
						color : $scope.colors[1]
					} ];

					console.log($scope.chartdata);
					$scope.activityGraph($scope.chartdata, '', 'costperGridData', 'TEUS', 'line', $scope.category, true);

				}).error(function(data) {

				});

			
			}
			$scope.ladenGridDataFunc=function(){


				$scope.obj = {
					year : $scope.ladenYear,
					sector : $scope.ladenSector,
					vessl :$scope.ladenVessel,
					month1:$scope.ladenMonth1,
					month2:$scope.ladenMonth2
					
				}
				
				
				$http.post('app/salesreport/getLadenAvail', $scope.obj).success(function(datas) {
					$scope.data = datas.lSalesReportBean;
					
					$scope.avgScro = [];
					$scope.actualteu = [];
					
					$scope.category = [];
					angular.forEach($scope.data, function(row, idx) {
						
						$scope.actualteu.push(row.actualutili);
						$scope.avgScro.push(row.avgValue);
						$scope.category.push(row.label);
					});
					$scope.chartdata = [ {
						type : 'line',
						data : $scope.avgScro,
						name : 'Average Value',
						color : $scope.colors[0]
					}, {
						type : 'line',
						data : $scope.actualteu,
						name : 'Actual Utlilzed',
						color : $scope.colors[1]
					} ];

					console.log($scope.chartdata);
					$scope.activityGraph($scope.chartdata, '', 'ladenGridData', 'Average', 'line', $scope.category, true);

				}).error(function(data) {

				});

			
			}

		    $scope.capacityGridDataFunc=function(){


				$scope.obj = {
					year : $scope.capacityYear,
					sector : $scope.capacitySector,
					vessel :$scope.capacityVessel,
					month1:$scope.capacityMonth1,
					month2:$scope.capacityMonth2
					
				}
				debugger;
				
				$http.post('app/salesreport/getCapacityAvail', $scope.obj).success(function(datas) {
				    console.log(datas);
					$scope.data = datas.lSalesReportBean;
					
					$scope.avgScro = [];
					$scope.actualteu = [];
					
					$scope.category = [];
					angular.forEach($scope.data, function(row, idx) {
						
						$scope.actualteu.push(row.actualutili);
						$scope.avgScro.push(row.avgValue);
                        if(row.typeID==1){
                            $scope.category.push(row.vessel);
                        }else if(row.typeID==4){
                            $scope.category.push(row.sector);
                        }else if(row.typeID==3){
                            $scope.category.push(row.label);
                        }else{
                            $scope.category.push(row.label);
                        }
					});
					$scope.chartdata = [ {
						type : 'line',
						data : $scope.avgScro,
						name : 'Average Value',
						color : $scope.colors[0]
					}, {
						type : 'line',
						data : $scope.actualteu,
						name : 'Actual Utlilzed',
						color : $scope.colors[1]
					} ];

					console.log($scope.chartdata);
					$scope.activityGraph($scope.chartdata, '', 'capacityGridData', 'Average', 'line', $scope.category, true);

				}).error(function(data) {

				});

			
			}
			
			$scope.feetGridDataFunc=function(){


				$scope.obj = {
					year : $scope.feetYear,
					sector : $scope.feetSector,
					voyage :$scope.feetVoyage,
					month1:$scope.feetMonth1,
					month2:$scope.feetMonth2
					
				}
				
				
				$http.post('app/salesreport/getFeetAvail', $scope.obj).success(function(datas) {
					$scope.data = datas.lSalesReportBean;
					
					$scope.avgScro = [];
					$scope.actualteu = [];
					
					$scope.category = [];
					angular.forEach($scope.data, function(row, idx) {
						
						$scope.actualteu.push(row.actualutili);
						$scope.avgScro.push(row.avgValue);
						$scope.category.push(row.label);
					});
					$scope.chartdata = [ {
						type : 'line',
						data : $scope.avgScro,
						name : 'Average Value',
						color : $scope.colors[0]
					}, {
						type : 'line',
						data : $scope.actualteu,
						name : 'Actual Utlilzed',
						color : $scope.colors[1]
					} ];

					console.log($scope.chartdata);
					$scope.activityGraph($scope.chartdata, '', 'feetGridData', 'Average', 'line', $scope.category, true);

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

app.controller('teusCtrl', function(sharedProperties, $scope, $rootScope, $http, $location, $timeout, $state, $interval, logger, $log, ngDialog, $modal, utilsService, $window, $filter) {
	 $scope.monthList = [];
	 $scope.yearList = [];
	
		 
		 var months = [ 'JAN', 'FEB', 'MAR', 'APR', 'MAY', 'JUN', 'JUL', 'AUG', 'SEP', 'OCT', 'NOV', 'DEC'];
		    var monthsNum = [ 1,2,3,4,5,6,7,8,9,10,11,12];
		    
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
		    $scope.month='';
		    $scope.year='';
		    
		    $scope.dropdownData = function() {
				
				$scope.monthList=	$scope.getMonth();
				$scope.yearList=	$scope.getYear();
				
			}
			
			$scope.dropdownData();
			
			$scope.datafunction=function(){
				
				$scope.obj={
						year:$scope.year,
						month:$scope.month
				}
				 $scope.labels = [];
                $scope.data = [];
				$http.post('app/salesreport/getTopTeus',$scope.obj).success(function(datas) {
			         $scope.linechart  = datas.lSalesReportBean;
			        
			        
			         
			         angular.forEach($scope.linechart, function(list, index) {
			             $scope.colorsold = ['#C71585','#0000FF','#8A2BE2','#FF7F50','#008B8B','#FF69B4','#483D8B','#2F4F4F','#1E90FF','#FFD700','#4B0082','#00FFFF'];
			             
			             $scope.colors = ['#0000FF','#800000','#4682B4','#D2691E','#483D8B','#B8860B','#008080','#B22222','#C71585','#4B0082','#808000','#00FFFF'];
			        /*   var data=  {
			                 value: list.noofmoves,
			                 color:'#F7464A',
			                 highlight: '#FF5A5E',
			                 label: 'Red'
			               }*/
			             $scope.data.push(list.amount);
			             
			             $scope.labels.push(list.voyage);
			           
			         });
			         
			     }).error(function(data) {

			     });
			}
});

app.controller('scoringCtrl', function(sharedProperties, $scope, $rootScope, $http, $location, $timeout, $state, $interval, logger, $log, ngDialog, $modal, utilsService, $window, $filter) {
 $scope.monthList = [];
 $scope.yearList = [];
 $scope.customerList = [];
	 
	 var months = [ 'JAN', 'FEB', 'MAR', 'APR', 'MAY', 'JUN', 'JUL', 'AUG', 'SEP', 'OCT', 'NOV', 'DEC'];
	    var monthsNum = [ 1,2,3,4,5,6,7,8,9,10,11,12];
	    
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
		   $scope.colors = [ '#0000FF', '#800000', '#4682B4', '#D2691E', '#483D8B', '#B8860B', '#008080', '#B22222', '#C71585', '#4B0082', '#808000', '#00FFFF' ];


	    $scope.year='';
	    $scope.month='';
	    $scope.customer='';
	$scope.datafunction=function(){


		$scope.obj = {
			year : $scope.year,
			month : $scope.month,
			customer :$scope.customer
		}
		
		
		$http.post('app/salesreport/getScroing', $scope.obj).success(function(datas) {
			$scope.data = datas.lSalesReportBean;
			
			$scope.teusranking = '';
			$scope.teustotal = '';
			$scope.incomeranking = '';
			$scope.incometotal = '';
			$scope.outstandingranking = '';
			$scope.outstandingtotal = '';
			
			$scope.category = [];
			$scope.teusrankinga = [];
			$scope.teustotala = [];
			$scope.incomerankinga = [];
			$scope.incometotala = [];
			$scope.outstandingrankinga = [];
			$scope.outstandingtotala = [];
			angular.forEach($scope.data, function(row, idx) {
				
				$scope.teusranking = row.teusRanking;
				$scope.teustotal = row.teusTotal;
				$scope.incomeranking = row.incomeRanking;
				$scope.incometotal = row.incomeTotal;
				$scope.outstandingranking =row.outstandRanking;
				$scope.outstandingtotal = row.outstandTotal;
				
				$scope.teusrankinga.push(row.teusRanking);
				$scope.teustotala.push(row.teusTotal);
				$scope.incomerankinga.push(row.incomeRanking);
				$scope.incometotala.push(row.incomeTotal);
				$scope.outstandingrankinga.push(row.outstandRanking);
				$scope.outstandingtotala.push(row.outstandTotal);
				
			});
			$scope.chartdata = [ {
				type : 'column',
				data : $scope.teustotala,
				name : 'TEUS TOTAL',
				color : $scope.colors[0]
			}, {
				type : 'column',
				data : $scope.incometotala,
				name : 'INCOME TOTAL',
				color : $scope.colors[1]
			}, {
				type : 'column',
				data : $scope.outstandingtotala,
				name : 'OUTSTANDING TOTAL',
				color : $scope.colors[2]
			} ];

			console.log($scope.chartdata);
			$scope.activityGraph($scope.chartdata, '', 'chartData', 'Total', 'column', $scope.category, true);

		}).error(function(data) {

		});

	
	}
	
	
	$scope.dropdownData = function() {
		
		$scope.monthList=	$scope.getMonth();
		$scope.yearList=	$scope.getYear();
		$http.get('app/salesreport/getCustomerData').success(function(datas) {
			$scope.customerList = datas.lSalesReportBean;
		}).error(function(data) {

		});
		
	}
	
	$scope.dropdownData();
	
	

});
app.controller('systemUpdateCtrl', function(sharedProperties, $scope, $rootScope, $http, $location, $timeout, $state, $interval, logger, $log, ngDialog, $modal, utilsService, $window, $filter) {

	$scope.tab = 'billingper';
	$scope.tabclass = 'tab-pane active';
	$scope.SetIFrame = function(name) {
		$scope.tab = name;
		$scope.tabclass = 'tab-pane active';
	}
	
	 $scope.monthList = [];
	 
	 var months = [ 'JAN', 'FEB', 'MAR', 'APR', 'MAY', 'JUN', 'JUL', 'AUG', 'SEP', 'OCT', 'NOV', 'DEC'];
	    var monthsNum = [ 1,2,3,4,5,6,7,8,9,10,11,12];
	    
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

	$scope.getYear = function() {
		$scope.lastyearList = [];
		for (var i = 0; i < 10; i++) {
			var data = {};
			var d = new Date();
			var year = d.getFullYear() - i;
			data['id'] = "" + year;
			data['text'] = "" + year;
			$scope.lastyearList.push(data);
		}
		return $scope.lastyearList;

	}
	$scope.vesselList=[];
	$scope.companyList=[];
	$scope.expenseList=[];
	$scope.incomeList=[];
	$scope.userList=[];

	$scope.dropdownData = function() {
		$scope.yearList = $scope.getYear();
		 $scope.monthList=$scope.getMonth();
		   var formCode = $('#form_code_id').val();
		$http.get('app/salesreport/getVesselData?formCode='+$('#form_code_id').val()).success(function(datas) {
			$scope.vesselList = datas.lSalesReportBean;

		}).error(function(data) {

		});

		$http.get('app/salesreport/getCompanyData').success(function(datas) {
			$scope.companyList = datas.lSalesReportBean;

		}).error(function(data) {

		});
		
		$http.get('app/salesreport/getUserData').success(function(datas) {
			$scope.userList = datas.lSalesReportBean;

		}).error(function(data) {

		});
		
		$http.get('app/salesreport/getIncomeAccountCode').success(function(datas) {
			$scope.incomeList = datas.lSalesReportBean;

		}).error(function(data) {

		});
		
		
		$http.get('app/salesreport/getExpenseAccountCode').success(function(datas) {
			$scope.expenseList = datas.lSalesReportBean;

		}).error(function(data) {

		});
		

		
	}
	
	$scope.tdrcompany='';
	$scope.tdrYear='';
	$scope.tdrvessel='';
	
	$scope.flscompany='';
	$scope.flsYear='';
	$scope.flsvessel='';
	
	$scope.billUser='';
	$scope.billYear='';
	
	$scope.flsapproveYear='';
	$scope.flsapproveMonth='';
	$scope.flsapproveApproved='';
	$scope.flsapproveUnlocked='';
	
	$scope.incomesummaryYear='';
	$scope.incomesummaryMonth='';
	$scope.incomesummaryAccount='';
	
	
	$scope.expensesummaryYear='';
	$scope.expensesummaryMonth='';
	$scope.expensesummaryAccount='';
	
	$scope.expensefunction = function() {

		$scope.obj = {
			year : $scope.expensesummaryYear,
			month : $scope.expensesummaryMonth,
			account :$scope.expensesummaryAccount
		}
		
		
		$http.post('app/salesreport/getExPenseData', $scope.obj).success(function(datas) {
			$scope.data = datas.lSalesReportBean;
			
			$scope.amount = [];

			$scope.category = [];
			angular.forEach($scope.data, function(row, idx) {
				$scope.category.push(row.label);
				$scope.amount.push(row.amount);
				
			});
			$scope.chartdata = [ {
				type : 'column',
				data : $scope.amount,
				name : 'CODE',
				color : $scope.colors[0]
			} ];

			console.log($scope.chartdata);
			$scope.activityGraph($scope.chartdata, '', 'expensechartData', 'Total Amount', 'column', $scope.category, true);

		}).error(function(data) {

		});

	}

	
	
	$scope.incomefunction = function() {

		$scope.obj = {
			year : $scope.incomesummaryYear,
			month : $scope.incomesummaryMonth,
			account :$scope.incomesummaryAccount
		}
		
		
		$http.post('app/salesreport/getIncomeData', $scope.obj).success(function(datas) {
			$scope.data = datas.lSalesReportBean;
			
			$scope.amount = [];

			$scope.category = [];
			angular.forEach($scope.data, function(row, idx) {
				$scope.category.push(row.label);
				$scope.amount.push(row.amount);
				
			});
			$scope.chartdata = [ {
				type : 'column',
				data : $scope.amount,
				name : 'CODE',
				color : $scope.colors[0]
			} ];

			console.log($scope.chartdata);
			$scope.activityGraph($scope.chartdata, '', 'incomechartData', 'Total Amount', 'column', $scope.category, true);

		}).error(function(data) {

		});

	}
	$scope.flsApprovalUnlock = function() {

		$scope.obj = {
			year : $scope.flsapproveYear,
			month : $scope.flsapproveMonth,
			approval :$scope.flsapproveApproved,
			unlock:$scope.flsapproveUnlocked
		}
		
		
		$http.post('app/salesreport/getflsApprovalUnlock', $scope.obj).success(function(datas) {
			$scope.data = datas.lSalesReportBean;
			$scope.approve = [];
			$scope.unlock = [];

			$scope.category = [];
			angular.forEach($scope.data, function(row, idx) {
				$scope.category.push(row.year);
				$scope.approve.push(row.approvalAmount);
				$scope.unlock.push(row.unlockAmount);

			});
			$scope.chartdata = [ {
				type : 'column',
				data : $scope.approve,
				name : 'Approved',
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
			},{
				type : 'column',
				data : $scope.unlock,
				name : 'Unlocked',
				color : $scope.colors[1],
                dataLabels : {
                    enabled : true,
                    align : 'center',
                    style : {
                        fontWeight : 'bold', fontSize: '13px',
                        fontFamily: 'Verdana, sans-serif'
                    },
                    color: '#FFFFFF',
                    verticalAlign : 'middle',
                    overflow : true,
                    crop : false,
                   
                }
			} ];

			console.log($scope.chartdata);
			$scope.activityGraph($scope.chartdata, '', 'flsApprovalUnlockData', '%(Percentage)', 'column', $scope.category, true);

		}).error(function(data) {

		});

	}
	
	
	$scope.flsPerformance = function() {

		$scope.obj = {
			year : $scope.tdrYear,
			company : $scope.tdrcompany,
			vessel:$scope.tdrvessel
		}
		
		
		$http.post('app/salesreport/getflsPerformance', $scope.obj).success(function(datas) {
			$scope.data = datas.lSalesReportBean;
			$scope.total = [];

			$scope.category = [];
			angular.forEach($scope.data, function(row, idx) {
				$scope.category.push(row.port);
				$scope.total.push(row.amount);

			});
			$scope.chartdata = [ {
				type : 'column',
				data : $scope.total,
				name : 'PORT',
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
			$scope.activityGraph($scope.chartdata, '', 'flsperformanceData', '%(Percentage)', 'column', $scope.category, true);

		}).error(function(data) {

		});

	}

	
	$scope.flsPerformance = function() {

		$scope.obj = {
			year : $scope.tdrYear,
			company : $scope.tdrcompany,
			vessel:$scope.tdrvessel
		}
		
		
		$http.post('app/salesreport/getflsPerformance', $scope.obj).success(function(datas) {
			$scope.data = datas.lSalesReportBean;
			$scope.total = [];

			$scope.category = [];
			angular.forEach($scope.data, function(row, idx) {
				$scope.category.push(row.year);
				$scope.total.push(row.amount);

			});
			$scope.chartdata = [ {
				type : 'column',
				data : $scope.total,
				name : 'PORT',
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
			$scope.activityGraph($scope.chartdata, '', 'flsperformanceData', '%(Percentage)', 'column', $scope.category, true);

		}).error(function(data) {

		});

	}

	
	$scope.tdrPerformance = function() {

		$scope.obj = {
			year : $scope.tdrYear,
			company : $scope.tdrcompany,
			vessel:$scope.tdrvessel
		}
		
		
		$http.post('app/salesreport/getTdrPerformance', $scope.obj).success(function(datas) {
			$scope.data = datas.lSalesReportBean;
			$scope.total = [];

			$scope.category = [];
			angular.forEach($scope.data, function(row, idx) {
				$scope.category.push(row.year);
				$scope.total.push(row.amount);

			});
			$scope.chartdata = [ {
				type : 'column',
				data : $scope.total,
				name : 'PORT',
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
			$scope.activityGraph($scope.chartdata, '', 'tdrperformanceData', '%(Percentage)', 'column', $scope.category, true);

		}).error(function(data) {

		});

	}

	
	$scope.billingPerbut = function() {

		$scope.obj = {
			year : $scope.billYear,
			user : $scope.billUser
		}
		
		
		$http.post('app/salesreport/getBillPerformance', $scope.obj).success(function(datas) {
			$scope.data = datas.lSalesReportBean;
			$scope.total = [];

			$scope.category = [];
			angular.forEach($scope.data, function(row, idx) {
				$scope.category.push(row.year);
				$scope.total.push(row.amount);

			});
			$scope.chartdata = [ {
				type : 'column',
				data : $scope.total,
				name : 'Average Delay',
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
			$scope.activityGraph($scope.chartdata, '', 'billingPerData', 'Hours', 'column', $scope.category, true);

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
	   $scope.colors = [ '#0000FF', '#800000', '#4682B4', '#D2691E', '#483D8B', '#B8860B', '#008080', '#B22222', '#C71585', '#4B0082', '#808000', '#00FFFF' ];


	$scope.dropdownData();



});
app.controller('salesCtrl', function(sharedProperties, validationService,toaster,$scope, $rootScope, $http, $location, $timeout, $state, $interval, logger, $log, ngDialog, $modal, utilsService, $window, $filter) {

	$scope.tab = 'porttoport';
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

	$scope.getDirection = function() {
		$scope.List = [];
		var data={};

		data['id'] = "E";
		data['text'] = "EAST";
		$scope.List.push(data);
		data={};
		data['id'] = "W";
		data['text'] = "WEST";
		$scope.List.push(data);

		return $scope.List;

	}

	$scope.porttoporPod = '';
	$scope.porttoporPol = '';
	$scope.yearList = [];
	$scope.portList = [];
	$scope.customerList = [];
	$scope.porttoportyear = '';
	$scope.directionList = [];
	$scope.companyList = [];
	$scope.porttoporCustomer='';

	$scope.dropdownData = function() {
		$scope.yearList = $scope.getYear();
		$scope.directionList = $scope.getDirection();

		$http.get('app/salesreport/getPortData').success(function(datas) {
			$scope.portList = datas.lSalesReportBean;

		}).error(function(data) {

		});

		$http.get('app/salesreport/getCustomerData').success(function(datas) {
			$scope.customerList = datas.lSalesReportBean;

		}).error(function(data) {

		});
		  var formCode = $('#form_code_id').val();
		$http.get('app/salesreport/getVesselData?formCode='+$('#form_code_id').val()).success(function(datas) {
			$scope.vesselList = datas.lSalesReportBean;

		}).error(function(data) {

		});

		$http.get('app/salesreport/getCompanyData').success(function(datas) {
			$scope.companyList = datas.lSalesReportBean;

		}).error(function(data) {

		});

	}

	$scope.dropdownData();

	$scope.mloporttoporPol = '';
	$scope.mloporttoporPod = '';
	$scope.mloporttoportyear = '';
	$scope.mloporttoporCustomer = '';

	$('#sailEndDate').datetimepicker({
		format : 'DD/MM/YYYY',
        pickTime : false
	})
	$('#sailStartDate').datetimepicker({
		format : 'DD/MM/YYYY',
		 pickTime : false
	})
	$scope.ratevsteusPol = '';
	$scope.ratevsteusPod = '';
	$scope.ratevsteusCustomer = '';
	$scope.tuesutilVessel = '';
	$scope.tuesutilYear = '';
	$scope.teusewtutildirection = '';
	$scope.teusewtutilYear = '';
	$scope.teusewutilVessel = '';
	$scope.ewweightutilVessel = '';
	$scope.ewweightutilYear = '';
	$scope.ewweightutildirection = '';

	$scope.custPerCompany = '';
	$scope.custPerYear = '';

	$scope.custSupCompany = '';
	$scope.custSupYear = '';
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
	   $scope.colors = [ '#0000FF', '#800000', '#4682B4', '#D2691E', '#483D8B', '#B8860B', '#008080', '#B22222', '#C71585', '#4B0082', '#808000', '#00FFFF' ];
	$scope.custSupRate = function() {

		$scope.obj = {
			year : $scope.custSupYear,
			company : $scope.custSupCompany
		}
		
		
		$http.post('app/salesreport/getCustomSupport', $scope.obj).success(function(datas) {
			$scope.data = datas.lSalesReportBean;
			$scope.total = [];

			$scope.category = [];
			angular.forEach($scope.data, function(row, idx) {
				$scope.category.push(row.customer);
				$scope.total.push(row.amount);

			});
			$scope.chartdata = [ {
				type : 'column',
				data : $scope.total,
				name : 'Total',
				color : $scope.colors[0]
			} ];

			console.log($scope.chartdata);
			$scope.activityGraph($scope.chartdata, '', 'custSupData', '%(Percentage)', 'column', $scope.category, true);

		}).error(function(data) {

		});

	}

	$scope.custPerRate = function() {

		$scope.obj = {
			year : $scope.custPerYear,
			company : $scope.custPerCompany
		}
		$http.post('app/salesreport/getCustomPerform', $scope.obj).success(function(datas) {
			$scope.data = datas.lSalesReportBean;
			$scope.total = [];

			$scope.category = [];
			angular.forEach($scope.data, function(row, idx) {
				$scope.category.push(row.customer);
				$scope.total.push(row.amount);

			});
			$scope.chartdata = [ {
				type : 'column',
				data : $scope.total,
				name : 'Total',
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
			$scope.activityGraph($scope.chartdata, '', 'custPerData', 'Total', 'column', $scope.category, true);

		}).error(function(data) {

		});

	}

	$scope.ewweightutilRate = function() {

		$scope.obj = {
			year : $scope.ewweightutilYear,
			vessel : $scope.ewweightutilVessel,
			direction : $scope.ewweightutildirection
		}
		$http.post('app/salesreport/getEWUtilization', $scope.obj).success(function(datas) {
			$scope.data = datas.lSalesReportBean;
			$scope.weightutili = [];
			$scope.totalweight = [];

			$scope.category = [];
			angular.forEach($scope.data, function(row, idx) {
				$scope.category.push(row.voyage);
				$scope.weightutili.push(row.totalweight);
				$scope.totalweight.push(row.totalteus);

			});
			$scope.chartdata = [ {
				type : 'column',
				data : $scope.totalweight,
				name : 'Total WEIGHT',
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
				data : $scope.weightutili,
				name : 'WEIGHT UTILIZED',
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
			$scope.activityGraph($scope.chartdata, '', 'ewweightutilData', 'WEIGHT', 'column', $scope.category, true);

		}).error(function(data) {

		});

	}

	$scope.teusEwutilRate = function() {

		$scope.obj = {
			year : $scope.teusewtutilYear,
			vessel : $scope.teusewutilVessel,
			direction : $scope.teusewtutildirection
		}
		$http.post('app/salesreport/getEWUtilization', $scope.obj).success(function(datas) {
			$scope.data = datas.lSalesReportBean;
			$scope.teusutili = [];
			$scope.totalteus = [];

			$scope.category = [];
			angular.forEach($scope.data, function(row, idx) {
				$scope.category.push(row.voyage);
				$scope.teusutili.push(row.teusutili);
				$scope.totalteus.push(row.totalteus);

			});
			$scope.chartdata = [ {
				type : 'column',
				data : $scope.totalteus,
				name : 'Total TEUS',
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
				data : $scope.teusutili,
				name : 'TEUS UTILIZED',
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
			$scope.activityGraph($scope.chartdata, '', 'teusewtutilData', 'TEUS', 'column', $scope.category, true);

		}).error(function(data) {

		});

	}

	$scope.tuesutilRate = function() {

		$scope.obj = {
			year : $scope.tuesutilYear,
			vessel : $scope.tuesutilVessel
		}
		$http.post('app/salesreport/getTeusUtilization', $scope.obj).success(function(datas) {
			$scope.data = datas.lSalesReportBean;
			$scope.teusutili = [];
			$scope.totalteus = [];

			$scope.category = [];
			angular.forEach($scope.data, function(row, idx) {
				$scope.category.push(row.voyage);
				$scope.teusutili.push(row.teusutili);
				$scope.totalteus.push(row.totalteus);

			});
			$scope.chartdata = [ {
				type : 'column',
				data : $scope.totalteus,
				name : 'Total TEUS',
				color : $scope.colors[0]
			}, {
				type : 'column',
				data : $scope.teusutili,
				name : 'TEUS UTILIZED',
				color : $scope.colors[1]
			} ];

			console.log($scope.chartdata);
			$scope.activityGraph($scope.chartdata, '', 'tuesutilData', 'TEUS', 'column', $scope.category, true);

		}).error(function(data) {

		});

	}
	$scope.weightutilVessel = '';
	$scope.weightutilYear = '';

	$scope.weightutilRate = function() {

		$scope.obj = {
			year : $scope.weightutilYear,
			vessel : $scope.weightutilVessel
		}
		$http.post('app/salesreport/getTeusUtilization', $scope.obj).success(function(datas) {
			$scope.data = datas.lSalesReportBean;
			$scope.weightutili = [];
			$scope.totalweight = [];

			$scope.category = [];
			angular.forEach($scope.data, function(row, idx) {
				$scope.category.push(row.voyage);
				$scope.weightutili.push(row.totalweight);
				$scope.totalweight.push(row.totalteus);

			});
			$scope.chartdata = [ {
				type : 'column',
				data : $scope.totalweight,
				name : 'Total WEIGHT',
				color : $scope.colors[0]
			}, {
				type : 'column',
				data : $scope.weightutili,
				name : 'WEIGHT UTILIZED',
				color : $scope.colors[1]
			} ];

			console.log($scope.chartdata);
			$scope.activityGraph($scope.chartdata, '', 'weightutilData', 'WEIGHT', 'column', $scope.category, true);

		}).error(function(data) {

		});

	}
	
	 $scope.ratevsteusRate =function(){
         if (new validationService().checkFormValidity($scope.salesReportrateteusForm)) {
             $scope.reportratevsteusRate();
         } else {
             toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportrateteusForm.$validationSummary), 5500, 'trustedHtml');
         }
     }
	 
	$scope.reportratevsteusRate = function() {

		$scope.obj = {
			pol : $scope.ratevsteusPol,
			pod : $scope.ratevsteusPod,
			fromDate : $('#sailStartDate').val(),
			toDate : $('#sailEndDate').val(),
			customer : $scope.ratevsteusCustomer

		}
		$http.post('app/salesreport/getRateandTeus', $scope.obj).success(function(datas) {
			$scope.data = datas.lSalesReportBean;
			$scope.rate = [];
			$scope.teus = [];

			$scope.category = [];
			angular.forEach($scope.data, function(row, idx) {
				$scope.category.push(row.customer);
				$scope.rate.push(row.rate);
				$scope.teus.push(row.amount);

			});
			$scope.chartdata = [ {
				type : 'column',
				data : $scope.teus,
				name : 'No Of Teus',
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
				type : 'line',
				data : $scope.rate,
				name : 'Rate',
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
			$scope.activityGraph($scope.chartdata, '', 'ratevstusData', 'Rate Vs Teus', 'column', $scope.category, true);

		}).error(function(data) {

		});

	}

	 $scope.mloportPortRate =function(){
	        if (new validationService().checkFormValidity($scope.salesReportmloportportForm)) {
	            $scope.reportportPortRate();
	        } else {
	            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportmloportportForm.$validationSummary), 5500, 'trustedHtml');
	        }
	    }
	 
	$scope.reportportPortRate = function() {

		$scope.obj = {
			pol : $scope.mloporttoporPol,
			pod : $scope.mloporttoporPod,
			year : $scope.mloporttoportyear,
			customer : $scope.mloporttoporCustomer

		}
		$http.post('app/salesreport/getMloPortToPortStay', $scope.obj).success(function(datas) {
			$scope.data = datas.lSalesReportBean;
			$scope.rate = [];

			$scope.category = [];
			angular.forEach($scope.data, function(row, idx) {
				$scope.category.push(row.customer);
				$scope.rate.push(row.rate);

			});
			$scope.chartdata = [ {
				type : 'column',
				data : $scope.rate,
				name : 'Amount',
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
				type : 'line',
				data : $scope.rate,
				name : 'Customer',
				color : $scope.colors[1] ,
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
			$scope.activityGraph($scope.chartdata, '', 'mloporttoportData', 'Port To Port Rate', 'column', $scope.category, true);

		}).error(function(data) {

		});

	}
    $scope.showporttopor =function(){
        if (new validationService().checkFormValidity($scope.salesReportportportForm)) {
            $scope.reportporttopor();
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salesReportportportForm.$validationSummary), 5500, 'trustedHtml');
        }
    }
    
    
    $scope.reportporttopor=function(){


        $scope.obj = {
            pol : $scope.porttoporPol,
            pod : $scope.porttoporPod,
            year : $scope.porttoportyear,
            customer:$scope.porttoporCustomer

        }
        $http.post('app/salesreport/getPortToPortStay', $scope.obj).success(function(datas) {
            $scope.data = datas.lSalesReportBean;
            $scope.rate = [];

            $scope.category = [];
            angular.forEach($scope.data, function(row, idx) {
                $scope.category.push(row.customer);
                $scope.rate.push(row.rate);

            });
            $scope.chartdata = [ {
                type : 'column',
                data : $scope.rate,
                name : 'Amount',
                color : $scope.colors[0]
            }, {
                type : 'line',
                data : $scope.rate,
                name : 'Customer',
                color : $scope.colors[1]
            } ];

            console.log($scope.chartdata);
            $scope.activityGraph($scope.chartdata, '', 'porttoportData', 'Port To Port Rate', 'column', $scope.category, true);

        }).error(function(data) {

        });

    
    }
	

	

});
