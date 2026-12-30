'use strict';

app.controller('salescallreportCtrl', function($scope, $timeout, $stateParams,sharedProperties,toaster,
		$filter, $rootScope, $http, $location, logger, $state, ngDialog,$controller,$injector) {
	 $scope.dummy = '';
	 $scope.dummy1 = '';
	 $scope.dummy2 = '';
	 $scope.dummy3 = '';


    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $scope.vesselList = [];
	$scope.voyageList = [];
	$scope.polList = [];
	$scope.podList = [];
	$scope.blList = [];
	$scope.containerList = [];
	$scope.containerTypeList =[];
	$scope.weekList =[];

    $scope.bookingReport = {
    		   
    		salesPersonId : '',
    		weekId : null,
    		fromDate : '',
    		toDate : '',
    		region:'',
    		country:'',
    		location:'',
    		formCode :'F6205',
    		agentCode:'',
			userId:'',
			propertyCode:''
    		
    }
    
    /*$http.get($stateParams.tenantid+ '/salesPlan/getSelectivity').success(function(datas) {
				$scope.salespersonList = datas.selectivitybeanAgentList;
			})*/
			
	for (var i = 1; i <= 52; i++) {
            var week = {};
            if (i < 10) {
                week.id = '0' + i;
            } else {
                week.id = '' + i;
            }
            week.text = '' + i;
            $scope.weekList.push(week);
        }		
    
    
    //Region List  
    $scope.regionlist =[];
    $http.get('app/commonUtility/regionList').success(function(datas) {
	   	console.log(datas);
	    $scope.regionlist = datas.regionlCommonUtilityBean;
	 });
    
    //Country List
    $scope.countryList =[];
    $scope.$watch('bookingReport.region',function(newValue, oldValue) {
	  if (newValue != ''&& newValue != undefined) {
		$http.get('app/territory/countryList?region='+ newValue).success(function(datas) {
			$scope.regionval = newValue;
			$scope.countryList = datas;

					})
		  } 
	   });
	   
	///Location List
	  $scope.portList =[];
      $scope.$watch('bookingReport.country',function(newValue, oldValue) {
		if (newValue != ''&& newValue != undefined) {
			
			if($scope.propertyCode!='TC'&&$scope.propertyCode!='LC'){
			$http.get( 'app/territory/portListRegBased?region='+$scope.regionval +'&country='+newValue).success(function(datas) {
			  if($scope.propertyCode!='AC'){
					$scope.portList = datas.portList;
				}
				
		   })
		}
		 } 
	 });
    
    ///Sales Person List     
	$scope.salespersonList=[]; 
	$scope.$watch('bookingReport.location',function(newValue, oldValue) {
	  if (newValue != ''&& newValue != undefined) {
		  
		//  if($scope.propertyCode!='TC'){
		$http.get('app/territory/territoryLocation?location='+ newValue).success(function(datas) {
				$scope.salespersonList = datas;
            })	
		 // }
	   } 
   });  
	   

	 $scope.empId = $('#empId').val();
	  $scope.bookingReport.userId = $scope.empId ;
	  
	  
	  
	  $scope.popuplist= [];
	    var formCode= $("#form_code_id").val();
	    
	    
	    
	    $scope.view = function(){
			
			$http.post( 'app/commonUtility/getManualLogic',formCode).success(function(data) {
				$scope.popuplist = data;
				if($scope.popuplist != null && $scope.popuplist.length >0){
		   			
		   			ngDialog.open({
						template : '/views/UserManualPopup.jsp',
						scope : $scope
					});
		   			
				}else{
			   		logger.logError("No Details to View..");
			   	}
				
			});
			
			
		  };
		   
		
		  $scope.closePop = function() {
	 			ngDialog.close();
	 		}	 
	

	   $scope.getList = function() {
		   
			 $http.post('api/salesCallReports/searchonhireDtl', $scope.bookingReport).success(function(response) {
		         	console.log(response.searchList.length);

		               if(response.searchList.length==0){
		                   logger.logError("No Records Found")
		                   $scope.rowCollection=[];
		               
		               }else{
		                  $scope.rowCollection=response.searchList;
		                  for(var i=0;i<$scope.rowCollection.length;i++){
							$scope.rowCollection[i].slno =+ 1+i;  
						 }
		               }
		           }); 
		   
	    	
				$http.post('app/territory/listTerritoryUsers', $scope.bookingReport).success(function(response) {
					
					if(response.success){
						
						$scope.bookingReport.region=response.userInfoBean.region;
						$scope.propertyCode=response.propertycode;
						$scope.bookingReport.propertyCode=response.propertycode;
						 $scope.regionval = response.userInfoBean.region;
						if(response.propertycode=='TC'){
							 $scope.TCFlag=true;
							 
							 $scope.bookingReport.salesPersonId=response.userInfoBean.territoryCode;
							 $scope.bookingReport.country=response.userInfoBean.country;
							 $scope.bookingReport.location=response.userInfoBean.location;
							 $scope.portList =response.portList;
							
							 
						}
						else if(response.propertycode=='LC'){
							 $scope.LCFlag=true;
							
							 $scope.bookingReport.country=response.userInfoBean.country;
							 $scope.bookingReport.location=response.userInfoBean.location;
							 //$scope.plancalen.proTerritoryCode=response.userInfoBean.territoryCode;
							 $scope.portList =response.portList;
						}
						else if (response.propertycode=='CC'){
								
							 $scope.CCFlag=true;
							
							$scope.bookingReport.country=response.userInfoBean.country;
	 						//$scope.territory.location=response.userInfoBean.location;
	 						//$scope.territory.territoryCode=response.userInfoBean.territoryCode;
							
							$http.post($stateParams.tenantid+'/app/territory/countryListProperty', $scope.bookingReport).success(function(response) {
								
								if(response.success==true){
									
									$scope.countryList = response.conPropList;
								}
							
							});
							

							
						}
						else if (response.propertycode=='AC'){
								
							 $scope.ACFlag=true;
							
							$scope.bookingReport.country=response.userInfoBean.country;
							$scope.bookingReport.agentCode=response.userInfoBean.agentCode;
							
							$http.post($stateParams.tenantid+'/app/territory/agentLocList', $scope.bookingReport).success(function(response) {
							
							if(response.success==true){
							
								$scope.portList = response.agentLocList;
							}
								
							})
							
							
						}
						else if(response.propertycode=='RC'){
							
							 $scope.RCFlag=true;
							  							 
	 							$http.post($stateParams.tenantid+'/app/territory/regList', $scope.bookingReport).success(function(response) {
	 								
	 								if(response.success==true){
	 								
	 									$scope.regionlist = response.regPropList;
	 								}
	 						})
						}
						
						
						
						 $http.post('api/salesCallReports/searchonhireDtl', $scope.bookingReport).success(function(response) {
					         	console.log(response.searchList.length);

					               if(response.searchList.length==0){
					                   logger.logError("No Records Found")
					                   $scope.rowCollection=[];
					               
					               }else{
					                  $scope.rowCollection=response.searchList;
					                  for(var i=0;i<$scope.rowCollection.length;i++){
										$scope.rowCollection[i].slno =+ 1+i;  
									 }
					               }
					           }); 
					}
					
				});
			
	       
	   };
	        
	   
	   $scope.getList();
        
        $scope.searchList =[];

        $scope.drplist =function(){
            $http.get('api/salesCallReports/getDrpdownlist').success(function(datas) {
                console.log(datas);
                $scope.companyList = datas.companyList;
                $scope.departmentList = datas.departmentList;
                $scope.empList = datas.empList; 
                $scope.positionList = datas.positionList;  
                }).error(function(datas) {
            });
                 
            }
            $scope.drplist();
  
        

      //Search
	      $scope.getSearch = function(){
	    	  
	    	 /* if($scope.bookingReport.salesPersonId!='' && $scope.bookingReport.salesPersonId!=null){*/
	        	
	        	 $http.post('api/salesCallReports/searchonhireDtl', $scope.bookingReport).success(function(response) {
	           	console.log(response.searchList.length);

	                 if(response.searchList.length==0){
	                     logger.logError("No Records Found")
	                     $scope.rowCollection=[];
	                 
	                 }else{
	                     $scope.rowCollection=response.searchList;
	                     for(var i=0;i<$scope.rowCollection.length;i++){
					       $scope.rowCollection[i].slno =+ 1+i;  
				          }
	                   }
	             }); 
	        	 
	    	  /*}else{
	    		  logger.logError("Pls select Sales Person");
	    	  }*/
	          
	         }
	      
	      
	      $scope.genderList = [{id:'M',text:'Male'},
	          {id:'F',text:'Female'}
	      ];
	      
	      $scope.ageGrpList = [{id:'1',text:'18-30'},
	          {id:'2',text:'30-40'},
	          {id:'3',text:'40-50'},
	          {id:'4',text:'50-60'},
	          {id:'5',text:'Above +60'}
	      ];
	      
	      $scope.typeList = [{id:'1',text:'Branch Wise'},
	          {id:'2',text:'Department Wise'},
	          {id:'3',text:'Position Wise'},
	          {id:'4',text:'Gender Wise'},
	          {id:'5',text:'Employment Wise'},
	          {id:'6',text:'Status Wise'}
	      ];
	      
	      $scope.statusList = [{id:'Y',text:'Active'},
	          {id:'N',text:'In Active'}
	      ];
	      
	      $scope.getEmpType = function() {
	          $http.get('hrms/master/employeeAdminMaster/getEmpType').success(function(datas) {
	              $scope.empTypeList = datas.empTypeList;

	          }).error(function(data) {

	          });
	      }
	      $scope.getEmpType();
	         
		   
		   $scope.reset = function() {
			   $scope.bookingReport = {
					   salesPersonId : '',
			    		weekId : null,
			    		fromDate : '',
			    		toDate : ''
			    };
      	    	
		        $scope.getList();

      	    }
		   
		    //Excel Export	
		  	 $scope.exportExcel = function(){
		  		 
		  		/*if($scope.bookingReport.salesPersonId!='' && $scope.bookingReport.salesPersonId!=null){*/
		  	   	 $http.post('api/salesCallReports/ExportExcel', $scope.bookingReport).success(function(response) {

		  	                if(response){
		  	                    ;
		  	                    $("#bookingreport").bind('click', function() {
		  	                    });
		  	                    $('#bookingreport').simulateClick('click');
		  	                    logger.logSuccess("Exported successfully!");
		  	                }else{
		  	                    logger.logError("Failed to export");
		  	                }
		  	                
		  	            }).error(function(response) {
		  	                logger.logError("Error Please Try Again");
		  	            });
		  		/*}else{
		    		  logger.logError("Pls select Sales Person");
		    	  }*/
		  	    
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
		  	  
		  	  
		  	//print
		  	  
		      
		      $scope.print=function(){
		    	 /* if($scope.bookingReport.salesPersonId!='' && $scope.bookingReport.salesPersonId!=null){*/
		    		    
		      		
		      	$http.post("api/salesCallReports/searchonhireDtl", $scope.bookingReport).success(function(response) {
		              $scope.rowCollection = response.searchList;
		                  
		              $scope.printRowCollection=$scope.rowCollection;

		  	           $scope.printPL();

		      }).error(function(result) {
		          logger.logError("Error Please Try Again");
		      });
		      	
		    	  /*}else{
		    		  logger.logError("Pls select Sales Person");
		    	  }*/	
		      	
		      }
		      
		      
		      
		      $scope.printPL=function(){
		        var printContents = document.getElementById('printableTableId').innerHTML;
		    	  var popupWin = window.open('', '_blank', 'height=700,width=850,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
		    	  popupWin.document.open();
		    	  popupWin.document.write('<html><head><link rel="stylesheet" type="text/css" href="style.css" />'+
		    			  '<style>table{font-size:12px;}body{font-family: "Open Sans";}table, th, td {border: 1px solid black;border-collapse: collapse;}'+
		    			  'table>thead>tr>th{background-color:#34b7e8;}</style>'+
		    			  '</head><body onload="window.print()">' + printContents + '</body></html>');
		    	  popupWin.document.close();
		      }
		      
		      
		      
		    //Donut Chart Master
		      
		      $scope.getViewChart=function(){
		      $http.post('api/salesCallReports/donutList', $scope.bookingReport).success(function(datas) {
		    	  $scope.donutList=[];
			      var donut = [];
		          console.log(datas);
		          for(var i=0;i<datas.length;i++){
		          	brightness = 0.2 - (i / datas.length) / 5;
		          	$scope.donutList.push({
		                   name: datas[i].type,
		                   y: Number(datas[i].count)
		                 });
		          }
		         
		          $scope.graphEdit();
		          console.log($scope.donutList);
		      	 }).error(function(datas) {
		          	//logger.logError("Error Please Try Again");
		      });
		      
		    //Donut start
		      var colors = Highcharts.getOptions().colors,
		        categories = [
		          "Return from Shipper",
		          "On Hire",
		          "Release to Shipper",
		          "Empty Container"
		        ],
		        data = [
		          {
		            "y": 10,
		            "color": colors[2],
		            "drilldown": {
		              "name": "Return from Shipper",
		              "categories": [
		                "Container Boarded Count"
		              ],
		              "data": [
		                10
		              ]
		            }
		          }, {
		              "y": 1,
		              "color": colors[5],
		              "drilldown": {
		                "name": "On Hire",
		                "categories": [
		                  "Container Boarded Count"
		                ],
		                "data": [
		                  1
		                ]
		              }
		            },
		          {
		            "y": 2,
		            "color": colors[11],
		            "drilldown": {
		              "name": "Release to Shipper",
		              "categories": [
		                "Release to Ship"
		              ],
		              "data": [
		                2
		              ]
		            }
		          },
		          {
		            "y": 7,
		            "color": colors[3],
		            "drilldown": {
		              "name": "Empty Container",
		              "categories": [
		                "Damaged Containers"
		              ],
		              "data": [
		                7
		              ]
		            }
		          }
		        ],
		        browserData = [],
		        versionsData = [],
		        i,
		        j,
		        dataLen = data.length,
		        drillDataLen,
		        brightness;


		      // Build the data arrays
		      for (i = 0; i < dataLen; i += 1) {
		        // add browser data
		        browserData.push({
		          name: categories[i],
		          y: data[i].y,
		          color: data[i].color
		        });

		        // add version data
		        drillDataLen = data[i].drilldown.data.length;
		        for (j = 0; j < drillDataLen; j += 1) {
		          brightness = 0.2 - (j / drillDataLen) / 5;
		          versionsData.push({
		            name: data[i].drilldown.categories[j],
		            y: data[i].drilldown.data[j],
		            color: Highcharts.Color(data[i].color).brighten(brightness).get()
		          });
		        }
		      }
		      
		      //Donut end
		      
}
		     
		   // Create the chart
		      $scope.graphEdit = function() {
		      Highcharts.chart('donut', {
		        chart: {
		          type: 'pie'
		        },
		        title: {
		          text: ''
		        },
		        yAxis: {
		          title: {
		            text: 'Total percent market share'
		          }
		        },
		        plotOptions: {
		          pie: {
		            shadow: false,
		            center: ['45%', '50%']
		          }
		        },
		        tooltip: {
		          valueSuffix: ''
		        },
		        series: [{
		          name: 'Values',
		          data:  $scope.donutList,
		          size: '70%',
		          innerSize: '50%',
		          dataLabels: {
		            formatter: function () {
		              // display only if larger than 1
		              return this.y >= 0 ? '<b>' + this.point.name + ':</b> ' +
		                this.y + '' : null;
		            }
		          },
		          id: 'values'
		        }],
		        responsive: {
		          rules: [{
		            condition: {
		              maxWidth: 600
		            },
		            chartOptions: {
		              series: [{
		                id: 'values',
		                dataLabels: {
		                  enabled: false
		                }
		              }]
		            }
		          }]
		        }
		      });
		      }    
		      
		      
});


   


