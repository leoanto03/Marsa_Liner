'use strict';
app.controller('territoryListCtrl', function($scope,$stateParams, $rootScope,$timeout, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,$injector,$controller) {

	             $scope.offsetCount = 0;
	            $scope.limitCount = 1000;
	            $scope.rowCollection = [];
	            $scope.displayedCollection = [];
	            $scope.itemsByPage = 75;
	            $scope.numPages=0                        
	            $scope.isDelete=true;      
	            $scope.territory={
	            		territoryCode:'',
	            		region:'',
	            		territoryHead:'',
	            		sales:'',
	            		region:'',
	            		country:'',
	            		month:'',
	            		year:'',
	            		type:'',
	            		location:'',
	            		inac :'',
	            		isActive :false,
	            	
	            		userId:'',
	            		formCode :'F3839',
	            		agentCode:'',
	            		propCode :''
	            };            
	            
	            
	               $scope.TCFlag=false;
		           $scope.LCFlag=false;
		           $scope.CCFlag=false;
		           $scope.ACFlag=false;
		           $scope.RCFlag=false;
	                   
	                   
	                   $scope.monList = [
	     {id: '01', text: 'JAN'},
	     {id: '02', text: 'FEB'},
	     {id: '03', text: 'MAR'},
	     {id: '04', text: 'APR'},
	     {id: '05', text: 'MAY'},
	     {id: '06', text: 'JUN'},
	     {id: '07', text: 'JUL'},
	     {id: '08', text: 'AUG'},
	     {id: '09', text: 'SEP'},
	     {id: '10', text: 'OCT'},
	     {id: '11', text: 'NOV'},
	     {id: '12', text: 'DEC'}
	 
	  ];
  
  /*$scope.yrList = [
	     {id: '2020', text: '2020'},
	     {id: '2021', text: '2021'},
	     {id: '2022', text: '2022'},
	     {id: '2023', text: '2023'},
	     {id: '2024', text: '2024'},
 	     {id: '2025', text: '2025'},
 	     {id: '2026', text: '2026'},
 	     {id: '2027', text: '2027'}

	 
	  ];
  */
  
  $http.get('app/commonUtility/getYearList').success(function(data) {
  	
		 $scope.yrList = data;
  
  	});
  
    $scope.typeList = [
	     {id: 'Import', text: 'Import'},
	     {id: 'Export', text: 'Export'},
	     {id: 'Cross Trade',text: 'Cross Trade'},
    	 
	  ];
  
  /* if(localStorage.getItem('territoryObj')!=null && localStorage.getItem('territoryObj')!=undefined){
		$scope.territory = JSON.parse(localStorage.getItem('territoryObj'));
	}*/
  
            $timeout(function() { 
		    	          	 $("#monthID").multiselect({
		    	          	 maxHeight : 400,
		    	          	 includeSelectAllOption : true,
		    	          	 selectAllText : 'Select All',
		    	          	 enableFiltering : true,
		    	          	 enableCaseInsensitiveFiltering : true,
		    	          	 filterPlaceholder : 'Search',
		    	          	 numberDisplayed: 1,
		    	          	 });
		    	          	 }, 3, false);
		    	          	 
		      $("#multiselect-button").addClass("width_100 input-sm line-height-5");
    
	            $scope.status1 = [ {
	                id : '0',
	                text : 'Active'
	            }, {
	                id : '1',
	                text : 'InActive'
	            }, {
	                id : '2',
	                text : 'All'
	            },];
	            $scope.add = function() {
	            	localStorage.setItem('territoryObj',JSON.stringify($scope.territory));
	                $state.go('app.crm.territory.territoryAdd',{tenantid:$stateParams.tenantid});    
	            };
	        
	            $http.get('app/commonUtility/regionList').success(function(datas) {
	            	console.log(datas);
	               
	                
	                var item={};
	        		
	        		item = {
	        				"id" : 'ALL',
	        				"text" : 'ALL',
	        			
	        				};
	        				
	        		datas.regionlCommonUtilityBean.push(item);
	        		 $scope.regionlist = datas.regionlCommonUtilityBean;
	            });
	        
	        $scope.editRow = function (territorycode){
	           localStorage.setItem('territoryObj',JSON.stringify($scope.territory));
	            $state.go('app.crm.territory.territoryEdit',{territorycode:territorycode});
	        }
	        $scope.view = function(territorycode){
	        	localStorage.setItem('territoryObj',JSON.stringify($scope.territory));
	            $state.go('app.crm.territory.territoryView',{territorycode:territorycode});

	        }
	        
	        	$scope.userId = $('#empId').val();

 $http.get('app/commonUtility/getPortCode').success(function(data) {
    	var item={};
 		
 		item = {
 				"id" : 'ALL',
 				"text" : 'ALL',
 			};
 				
 		data.lCommonUtilityBean.push(item);
    	$scope.polList = data.commonUtilityBean;
    	$scope.podList = data.commonUtilityBean;


    	});
	
// $scope.getSearch();

	           $scope.viewTerriCo = function(territorycode){
	        	   if ($scope.territory.year == undefined)
		        		$scope.territory.year = '';
		        	if ($scope.territory.month == undefined)
		        		$scope.territory.month = '';
		        	if ($scope.territory.type == undefined)
		        		$scope.territory.type = '';
		            //$state.go('app.crm.territory.territoryCodeView',{territorycode:territorycode});
		        $location.url('master/territory/territoryCode/terriView?territorycode='+territorycode +'&year=' +  $scope.territory.year+'&month=' + $scope.territory.month+'&type=' + $scope.territory.type+'&propCode=' + $scope.territory.propCode );    

	        }
	           
	           
	           $scope.viewActiveCus = function(territorycode){
	        	   if ($scope.territory.year == undefined)
		        		$scope.territory.year = '';
		        	if ($scope.territory.month == undefined)
		        		$scope.territory.month = '';
		        	if ($scope.territory.type == undefined)
		        		$scope.territory.type = '';
		        	
		        	
		        	//$('.LoadingIndicator').show();
		        	
		        	
		                      
		                         
		                          //  url : 'app/territorySales/uploadfile',
		                            $location.url ('master/territory/territoryCode/terriCusView?territorycode='+territorycode +'&year=' +  $scope.territory.year+'&month=' + $scope.territory.month+'&type=' + $scope.territory.type+'&propCode=' + $scope.territory.propCode );
		                          
		                           /* beforeSend: function() {
		        						$('.LoadingIndicator').show();
		        					    },*/
		                           
		                       

		                     
		                   

		            
		         
		        	
		            //$state.go('app.crm.territory.territoryCodeView',{territorycode:territorycode});
		      //  $location.url('master/territory/territoryCode/terriCusView?territorycode='+territorycode +'&year=' +  $scope.territory.year+'&month=' + $scope.territory.month+'&type=' + $scope.territory.type+'&propCode=' + $scope.territory.propCode );    
		        
		      /*  $.ajax({
		       		 beforeSend: function() {
		       				$('.LoadingIndicator').show();
		       			    }
		       	 })*/

	        }



	           $scope.viewloc = function(location){
	        	   
	        	   var str = location; 
	                str = str.split("-")
	                location=str[0];
	                location = location.trim()
	        	   if($scope.propertyCode=='TC'){
		        		
		    	        $location.url('master/territory/territoryCode/terriView?territorycode='+$scope.territory.territoryCode +'&year=' +  $scope.territory.year+'&month=' + $scope.territory.month+'&type=' + $scope.territory.type+'&propCode=' + $scope.territory.propCode );    

		        	}
		        	else{
	        	if ($scope.territory.year == undefined)
	        		$scope.territory.year = '';
	        	if ($scope.territory.month == undefined)
	        		$scope.territory.month = '';
	        	if ($scope.territory.type == undefined)
	        		$scope.territory.type = '';
	            //$state.go('app.crm.territory.territoryCodeView',{territorycode:territorycode});
	        $location.url('master/territory/territoryCode/locationView?location='+location +'&year=' +  $scope.territory.year+'&month=' + $scope.territory.month+'&type=' + $scope.territory.type +'&propCode=' + $scope.territory.propCode );    

	        }
	           }
	        
	        $scope.regionView = function(region){
	        	 if($scope.propertyCode=='A'){
		        		
		    	        $location.url('master/territory/territoryCode/terriView?territorycode='+$scope.territory.territoryCode +'&year=' +  $scope.territory.year+'&month=' + $scope.territory.month+'&type=' + $scope.territory.type+'&propCode=' + $scope.territory.propCode );    

		        	}
		        else if($scope.propertyCode=='M'){
	        		
			        $location.url('master/territory/territoryCode/locationView?location='+$scope.territory.location +'&year=' +  $scope.territory.year+'&month=' + $scope.territory.month+'&type=' + $scope.territory.type+'&propCode=' + $scope.territory.propCode );    
	   

	        	  }
	            else if($scope.propertyCode=='S' ){
	        		
	    	        $location.url('master/territory/regionCountry?country='+$scope.territory.country +'&region=' +  region+'&year=' +  $scope.territory.year+'&month=' + $scope.territory.month+'&type=' + $scope.territory.type+'&propCode=' + $scope.territory.propCode);    
	   

	        	  }
	           else if($scope.propertyCode=='V'){
	            	
	     	       $location.url('master/territory/countryProperty?country='+$scope.territory.country +'&region=' +  region+'&year=' +  $scope.territory.year+'&month=' + $scope.territory.month+'&type=' + $scope.territory.type+'&propCode=' + $scope.territory.propCode);    

	           }
		        	else{
		        		
		        	
		      //  	$state.go('app.crm.territory.territoryregionView',{region:region});
		        	if ($scope.territory.year == undefined)
		        		$scope.territory.year = '';
		        	if ($scope.territory.month == undefined)
		        		$scope.territory.month = '';
		        	if ($scope.territory.type == undefined)
		        		$scope.territory.type = '';
		        	
		        		        $location.url('master/territory/regionView?region='+region +'&year=' +  $scope.territory.year+'&month=' + $scope.territory.month+'&type=' + $scope.territory.type +'&propCode=' + $scope.territory.propCode );    

		        }	        }
	         $scope.countryView = function(country,region){
	        	 if($scope.propertyCode=='A'){
		        		
		    	        $location.url('master/territory/territoryCode/terriView?territorycode='+$scope.territory.territoryCode +'&year=' +  $scope.territory.year+'&month=' + $scope.territory.month+'&type=' + $scope.territory.type+'&propCode=' + $scope.territory.propCode );    

		        	}
	        	 else if($scope.propertyCode=='M'){
	         		
	 		        $location.url('master/territory/territoryCode/locationView?location='+$scope.territory.location +'&year=' +  $scope.territory.year+'&month=' + $scope.territory.month+'&type=' + $scope.territory.type+'&propCode=' + $scope.territory.propCode );    
	    

	         	  }
	        	 else if($scope.propertyCode=='S'){
		         		
	     	        $location.url('master/territory/countryProperty?country='+country +'&region=' +  region+'&year=' +  $scope.territory.year+'&month=' + $scope.territory.month+'&type=' + $scope.territory.type+'&propCode=' + $scope.territory.propCode);    
		    

		         	  }
		        	else{
	        	 if ($scope.territory.year == undefined)
		        		$scope.territory.year = '';
		        	if ($scope.territory.month == undefined)
		        		$scope.territory.month = '';
		        	if ($scope.territory.type == undefined)
		        		$scope.territory.type = '';
	        	//$state.go('app.crm.territory.territorycountryView',{country:country});
	        $location.url('master/territory/country?country='+country +'&region=' +  region+'&year=' +  $scope.territory.year+'&month=' + $scope.territory.month+'&type=' + $scope.territory.type+'&propCode=' + $scope.territory.propCode );    

	        }
	        }
	        
	        // remove to the real data holder
	        $scope.deleteRow = function(territoryCode,salesperson, index) {
				
				var str = salesperson; 
                str = str.split("- ")
                salesperson=str[0];
				
				$http.get('app/territory/delete1?territoryPerson=' + salesperson +'&territoryCode=' +territoryCode).success(function(result) {
				  if(result.count==0){
						ngDialog.openConfirm().then(function() {
	            	      $http.get('app/territory/delete?territoryCode=' + territoryCode).success(function(result) {
	                   	  $scope.isEdit=true;
	                   	  if (result.success == false) {
	                           logger.logError("Please Try Again");
	                       } else {
	                    	   //$scope.List();
	                    	   logger.logSuccess("Deleted Successfully!");
	                    	    $state.reload();
	                       }
	                   }).error(function(data) {

	                   });
	            }, function(reason) {
	                console.log('Modal promise rejected. Reason: ', reason);
	            });
					}else{
						logger.logError("Please Swap  the Customer before Delete !!");
					}
				 });
	            

	        };
	        
	        // Country
	        
	        $scope.$watch('territory.region',function(newValue, oldValue) {
						if (newValue != ''&& newValue != undefined) {
							$http.get( 'app/territory/countryList?region='+ newValue).success(
									function(datas) {
										$scope.regionval = newValue;
										if(datas.length != 0){
											$scope.countryList = datas;
										}
										else{
											logger.logError("No countries found for the selected region. Please configure the Country Master before proceeding.");
					                        
											$scope.territory={
													country:'',
											   };
										}
										

									})
						} 
					});
	        $scope.portList = [];
	        $scope.$watch('territory.country',function(newValue, oldValue) {
				if (newValue != ''&& newValue != undefined) {
					
					//$scope.territory.location='';
					//$scope.territory.territoryCode='';
					$http.get('app/territory/territoryList?country='+ newValue).success(
							function(datas) {
								$scope.territoryList = datas;
								
								if($scope.territory.propCode!='A'&&$scope.territory.propCode!='M'&&$scope.territory.propCode!='V'){
									if($scope.regionval != ''&& $scope.regionval != undefined){
									$http.get('app/territory/portListRegNew?region='+$scope.regionval +'&country='+newValue).success(
											function(datas) {
												$scope.portList = datas.portList;

											})
									}
								}

							})	
							
							
							
							
														
							        /*$http.get('/app/territory/portListRegBased?region='+$scope.regionval +'&country='+newValue).success(
											function(datas) {
												$scope.portList = datas.portList;

											});*/
							     
							      
						      
							
							       
							
				} 
			});
	        
	     
	       
	           $scope.monFilt=function(row){
				    	var values = row.monthy;
				    	var val='';
				    	$scope.territory.month = '';
  				    	if(values!=undefined){
   								angular.forEach(values, function(row, index) {
                                      if(row.id!=null || row.text!=null){
                                      if(val==''){
	                                   val=row.id;
                                        }else{
	                          val=val+','+row.id;
                     }
                                      }
							        })

 				    	 $scope.territory.month =val;
				    		
				    	}
				    	
						
				    }  
	           
	           $scope.inActivefun =function(){
	        	   if($scope.territory.isActive){	        		  
	        		   $scope.search();
	        	   }else{
	        		  // inActiveFlag=false
	        		   $scope.territory.isActive=false
	        		   $scope.search();
	        	   }
	        		   
	        	   
	        	   
	           };         
	         
	           
	           
	           $scope.checkmap=false;
	           
               $scope.empId = $('#empId').val();
	           
	           $scope.territory.userId= $scope.empId;
 				          
            $scope.getSearch=function(){
            	
            	$http.post('app/territory/list', $scope.territory).success(function(response) {
						if (response.list.length>0) {
							$scope.rowCollection = response.list;
							
							$scope.saHead =response.saHead;
							$scope.salesPer = response.salesPer;
							$scope.regionHed =response.regionHed;
							$scope.bothRegSal  = response.bothRegSal;
							
						} else {
							$scope.rowCollection =[];
							 logger.logError("Data not found.");
						}
					});
					
					localStorage.setItem('territoryObj',JSON.stringify($scope.territory));
            	
            }
            $scope.getSearch();	
            
          
            
   $scope.exportExcel = function(){
	//if($scope.advanceManifest.voyage != '' && $scope.advanceManifest.origin !=''){
         $http.post('app/territory/territoryExcel', $scope.territory).success(function(response) {
         if(response){
          ;
           $("#Export").bind('click', function() {});
           $('#Export').simulateClick('click');
             logger.logSuccess("Exported successfully!");
         }else{
            logger.logError("Failed to export");
         }
          }).error(function(response) {
             logger.logError("Error Please Try Again");
           });
		 //}else{
			 //logger.logError("Please fill voyage and Origin fields!!!");
		// }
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
	  
             	    
            //Reset
      $scope.reset =  function (){
    	  $scope.territory.region="";
     	 $scope.territory.country="";
     	$scope.territory.location="";
     	$scope.territory.month="";
      	$scope.territory.territoryHead='';
      	$scope.territory.description='';
      	$scope.territory.territoryPerson='';
      	$scope.territory.type='';
      	$scope.territory.year = '';
		   };  
           
            
            
            
         // changesalesperson 
            
            $scope.changesalesperson = function (territoryCode,salesperson,region, country, location){
         	  localStorage.setItem('territoryObj',JSON.stringify($scope.territory));
            	// $state.go('app.crm.territory.territorychange',{salesperson:salesperson,territoryCode:territoryCode});
         	   
            	    	$location.url('master/territory/change?territoryCode='+territoryCode +'&salesperson=' + salesperson + '&region='+ region+'&country='+ country+'&location='+ location );    

           
           
            }
            
         	/*$scope.callDialog2 = function($scope,territoryCode,salesperson, $http, ngDialog,logger, $injector, sharedProperties,$stateParams) {
         		ngDialog
         				.open({
         					scope : $scope,
         					template : '/views/master/territory/territorysalesperson.jsp',
         					controller : $controller(
         							'salespersonCtrl',
         							{
         								$scope : $scope,
         								territoryCode : territoryCode,
         								salesperson:salesperson,
         								$http : $http,
         								ngDialog : ngDialog,
         								logger : logger,
         								sharedProperties : sharedProperties,
         								$stateParams : $stateParams
         							}),
         					className : 'ngdialog-theme-plain',
         					showClose : false,
         					showClose : false,
         					closeByDocument : false,
         					closeByEscape : false,

         				});
         	};*/
            
           
	          
	      
	        
	                 
	
	    
	});
app.controller('territoryAddCtrl', function($scope,$stateParams,toaster, $rootScope, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,
		validationService,$timeout) {

    $scope.offsetCount = 0;
   $scope.limitCount = 1000;
   $scope.rowCollection = [];
   $scope.displayedCollection = [];
   $scope.itemsByPage = 150;
   $scope.numPages=0                        
   $scope.isDelete=true;      
   $scope.territory={
   		territoryCode:'',
   		region:'',
   		territoryHead:'',
   		territoryPerson:'',
   		created_by: '',
        created_date : '',
        modified_by: '',
        modified_date: '',
   		description:'',
   		location:'',
   		formCode :'F6300',
   		agentCode:''
   };       
   $scope.isEdit=false;
   $http.get('app/commonUtility/regionList').success(function(datas) {
   	console.log(datas);
       $scope.regionlist = datas.regionlCommonUtilityBean;
   });
   
   /*$http.get("/api/Workflow/getEmployeeList").success(function(response) {
    	 console.log("EmployeeList",response);
       $scope.employeeList = response.employeeList;
       
     });*/
   //SalsePerson $$ SalsesHead
   
   
  /* $http.get('app/commonUtility/getPortCode').success(function(data) {
   	var item={};
		
		item = {
				"id" : 'ALL',
				"text" : 'ALL',
			};
				
		data.lCommonUtilityBean.push(item);
   	$scope.polList = data.commonUtilityBean;
   	$scope.podList = data.commonUtilityBean;


   	});
   */
   
   
   
   $scope.locationCategList = [
 	     {id: 'A', text: 'A'},
 	     {id: 'B', text: 'B'},
 	     {id: 'C', text: 'C'}];
   
   
   $scope.$watch('territory.region',function(newValue, oldValue) {
		if (newValue != ''&& newValue != undefined) {
			$http.get('app/territory/countryList?region='+ newValue).success(
					function(datas) {
						$scope.regionval = newValue;
						//$scope.countryList = datas;
						
						if(datas.length != 0){
							$scope.countryList = datas;
						}
						else{
							logger.logError("No countries found for the selected region. Please configure the Country Master before proceeding.");
	                        
							$scope.territory={
									country:'',
							   };
						}
						
					})
		} 
	});
	
   

   $timeout(function() {
   
   $("#locationId").multiselect({
   maxHeight: 200, 
   includeSelectAllOption: true,
   selectAllText : 'Select All',
   enableFiltering : true,	
   disableIfEmpty: true,
   enableCaseInsensitiveFiltering: true,
   numberDisplayed: 1,
   onDropdownHide: function (event) {

   }
   });
  
  	}, 3, false);
  	
   $("#multiselect-button").addClass("width_100 input-sm line-height-5");
   
   $scope.salesPersonList = [];
   $scope.salesPersonHeadList = [];
   $scope.polList=[];
   $scope.portList=[];
   $scope.$watch('territory.country',function(newValue, oldValue) {
		if (newValue != ''&& newValue != undefined) {
			
			
			if($scope.propertyCode!='AC'){
				
				$http.get('app/territory/portListRegNew?region='+$scope.territory.region +'&country='+newValue).success(
					function(datas) {
						
						$("#locationId").multiselect({
							maxHeight : 200,
		    	          	 includeSelectAllOption : true,
		    	          	 selectAllText : 'Select All',
		    	          	 enableFiltering : true,
		    	          	 enableCaseInsensitiveFiltering : true,
		    	          	 filterPlaceholder : 'Search',
		    	          	 numberDisplayed: 1,
					           onDropdownHide: function (event) {
					               
					           }
					         });
	    	           
						$scope.portList = datas.portList;
				    	$timeout(function() {
			             //  $('#polID').multiselect('deselectAll', false);
			               $('#locationId').multiselect('updateButtonText');
			               $("#locationId").multiselect('rebuild');
			           
			           }, 2, false);
			           $("#multiselect-button").addClass("width_100 input-sm line-height-5");
					

					})
				
			}
			
				$http.get( 'app/territory/salesPersonTerritorylist?country='+ newValue).success(
					function(datas) {
						$scope.salesPersonList = datas.salespersonNew;

					})
					
					
				$http.get('app/territory/salesPersonHeadTerritorylist?country='+ newValue).success(
					function(datas) {
						$scope.salesPersonHeadList = datas.salespersonNew;

					})
					
					
								
		} 
	});
   
   
   if($state.params.territorycode==undefined){
   $scope.$watch('territory.location',function(newValue, oldValue) {
		
	   if (newValue != ''&& newValue != undefined) {
   
             $http.get('app/territory/getTerritoryCode?location=' +$scope.territory.location).success(function(datas) {
	   	       console.log(datas);
	   	          $scope.territory.territoryCode = datas.terriCode;
	   });
   
             
             $http.get('app/territory/getLocationCategory?location=' +$scope.territory.location).success(function(datas) {
  	   	       console.log(datas);
  	   	          $scope.territory.locationCategory = datas.locationCategoryNew;
  	   });
   
	   }
   });
   }
	
	
   
   $http.post('app/territory/salesPersonlist').success(function(response) {
		
			$scope.employeeList = response.salespersonList;
		
	});
	  $http.post('app/territory/salesPersonlist').success(function(response) {
		
			$scope.salespersonList = response.salespersonNew;
		    $scope.salespersonedit = response.salespersonEdit;

		
	});
 
   
   //save
   
   $scope.saveProfile = function(form, territory) {
	   
	   $scope.savedisableflag = true;
	   if (new validationService().checkFormValidity(form)) {
		   
		   if($scope.territory.location !=undefined){
               $scope.territory.location=$scope.territory.location.toString().split(",").join(",");
            }
       
         	$http.post('app/territory/save', $scope.territory).success(function(result) {
                    
                       if (result.success == true) {
                    	   
                          logger.logSuccess("Saved Successfully!");
                          $scope.cancel();
                          

                       } else {
                    	   if(result.message!="" && result.message!=null){
                    		   logger.logError(result.message);
                    		   $scope.savedisableflag = false;
                    	   }else{
                    		   logger.logError("Error in save");
                    	   }
                           
                         
                          
                       }
         	
                     
                   });
         	}
         	else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(form.$validationSummary), 5000, 'trustedHtml');
            }
                   
               
               
           

       
   };
   
   //Edit
   
   var territoryCode = $state.params.territorycode;
   $scope.edit = function(){
	   if (territoryCode == undefined) {
	       $scope.isEdit = false;
	   } else {
			$scope.isEdit=true;
	       $http.get('app/territory/edit?territoryCode=' + territoryCode).success(function(result) {
	       
	       	if (result.success == false) {
	               logger.logError("Please Try Again");
	           } else {
	              
	               console.log(result.bean);
	              $scope.territory = result.bean;
	              
	              $scope.compList = [];
		        	 var valArr = $scope.territory.location.split(',');		        	
		        	 var i = 0, size = valArr.length;
		        	 for (i; i < size; i++) {		        			        			        	 
		        	 $scope.compList.push(valArr[i]);		        	 	        		        	                	 		        	                	 
		        	 }
		        	 $scope.territory.location = $scope.compList;
	                 
	           }
	       }).error(function(data) {

	       });

	       
	   }
   }
   $scope.edit();
   
   
   // update 
   
   $scope.updateProfile = function(form, territory) {
	   if (new validationService().checkFormValidity(form)) {
		   
		  if($scope.territory.location !='' && $scope.territory.location !=null && $scope.territory.location!=undefined){
			  
			  $scope.territory.location=$scope.territory.location.toString().split(",").join(",");
       
         	$http.post('app/territory/update', $scope.territory).success(function(result) {
                    
                       if (result.success == true) {
                          logger.logSuccess("Updated Successfully! \n All the customers will be mapped under the new sales person updated.");
                          $scope.cancel();
                          

                       } else {
                    	   if(result.message!="" && result.message!=null){
                    		   logger.logError(result.message);
                    	   }else{
                    		   logger.logError("Error in update");
                    	   }
                           
                         
                          
                       }
         	
                     
                   });
	   }else{
		   logger.logError("Please Fill Location Field!!!");
	   }
         	}
         	else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(form.$validationSummary), 5000, 'trustedHtml');
            }
                   
               
               
           

       
   };
   
   
   $scope.cancel = function (){
	   $state.go("app.crm.territory.territoryList");
   }
   
   
   
   
   $scope.resetProfile = function(form){
		if($scope.isEdit){
			$scope.edit();

	   	}else{
	   		 $scope.territory={
			   		territoryCode:'',
			   		region:'',
			   		territoryHead:'',
			   		description:'',
			   		territoryPerson:''
			   };  
	   	} 
   }
  
          

});

app.controller('salespersonCtrl', function($scope,$stateParams,$controller,toaster, $rootScope, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,
		validationService) {

    $scope.offsetCount = 0;
   $scope.limitCount = 1000;
   $scope.rowCollection = [];
   $scope.displayedCollection = [];
   $scope.itemsByPage = 150;
   $scope.numPages=0                        
   $scope.isDelete=true; 
 //  var territoryCode = $state.params.territoryCode;
   //$scope.sales = $state.params.salesperson.split("-");
   	var territoryCode = $location.search().territoryCode;
   	
	var location = $location.search().location;
	var region = $location.search().region;
	var country = $location.search().country;
	
	location = location.substring(0, 5);
	region = region.substring(0,2);
	country = country.substring(0,2);
	
	
	
	
	$scope.sales = $location.search().salesperson.split("-");
$scope.salesID  = $scope.sales[0].trim();
$scope.salespers=$location.search().salesperson;
   $scope.territory={
		   
		   salespersonFrom1:$scope.salespers,
		   salespersonFrom: $scope.salesID,
   		territoryCode:territoryCode,
   		salespersonTo:'',
   		   customerList:[],
   		   listFlag:false
   };    

$scope.customerList  = {
	
	customerName:'',
	select1 :false,
	activeFlag:''
	
	
}  
    
/*   $http.get("/api/Workflow/getEmployeeList").success(function(response) {
  	 console.log("EmployeeList",response);
     $scope.employeeList = response.employeeList;
     
   });
   */
   
   
 
 
   /*$http.post('app/territory/salesPersonlist').success(function(response) {
		
			$scope.salespersonList = response.salespersonNew;
		
	});
	
	*/
//varsh
$scope.salesPersonListNew = [];
$http.post('/app/territory/salesPersonLocationlist?location='+location +'&country=' + country).success(
		function(datas) {
			$scope.salesPersonListNew = datas.salespersonNew;

		});
  
      $http.post('app/territory/custList?salesPerson=' +$scope.territory.salespersonFrom).success(function(response) {
		
			$scope.customerList = response;
		
	});
 
 
 
 	$scope.selectall = function(selection) {
		angular.forEach($scope.customerList, function(value, key) {
			;
			if (selection)
				value.select1 = true;
			else {
				value.select1 = false;
			}
		});
	}

 
   
  $scope. changesalesperson = function(){
	  if($scope.territory.salespersonTo!="" && $scope.territory.salespersonTo!=undefined){
		
		
			var tmpDelList = [];
			for (var i = $scope.customerList.length - 1; i >= 0; i--) {
				if ($scope.customerList[i].select1 == true) {
					tmpDelList.push($scope.customerList[i]);
				}
			}
 			$scope.territory.listFlag = false;
            $scope.territory.customerList = tmpDelList;

  		  $http.post('app/territory/changesalesperson', $scope.territory).success(function(result) {
              
              if (result.success == true) {
                 logger.logSuccess("Sales person changed Successfully!");
                 $scope.cancel();
                 

              } else {
           	   if(result.message!="" && result.message!=null){
           		   logger.logError(result.message);
           	   }else{
           		   logger.logError("Error in change");
           	   }
                  
                
                 
              }
	
            
          });
		  
	  }else{
		  logger.logError("Please select new sales person");
	  }
  }
   
   $scope.createNewSP = function (){
	ngDialog.open({
			scope: $scope,
			template: 'views/master/territory/territoryAddPopup',
			controller: $controller('territoryPopupCtrl', {
				$scope: $scope,
				$http: $http,
 				ngDialog: ngDialog,
				logger: logger,
				sharedProperties: sharedProperties,
				toaster: toaster,
				$rootScope: $rootScope,
				location:location,
				region:region,
				country:country
				
			}),
			className: 'ngdialog-theme-plain',
			showClose: false,
			closeByDocument: false,
			closeByEscape: false,
			preCloseCallback: $scope.getList
		});

	
	
}

  $scope.closePop = function() {
		ngDialog.close();
	}
  


  
  $scope.reset = function (){
	  $scope.territory={
			   salespersonFrom:$scope.sales[0],
	   		territoryCode:territoryCode,
	   		salespersonTo:'',
	   		   
	   }; 
  }
      

 $scope.cancel = function (){
	 $state.go("app.crm.territory.territoryList");
 }


});



app.controller('regionCountryviewCtrl', function($scope,$stateParams,toaster, $rootScope, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,
		validationService,$controller,$filter) {

    $scope.offsetCount = 0;
   $scope.limitCount = 1000;
   $scope.rowCollection = [];
   $scope.displayedCollection = [];
   $scope.itemsByPage = 150;
   $scope.numPages=0                        
   var countryID = $location.search().country;
   $scope.month = $location.search().month;
   var regionID = $location.search().region;
   $scope.year = $location.search().year;
   $scope.type = $location.search().type;
   $scope.propCode = $location.search().propCode;
   $scope.country = countryID.split("-");
   $scope.region = regionID.split("-");
  
   //$scope.headValue = toUpperCase
   
   
    $scope.countryExcel = {
  	country :$scope.country[0],
  	region :$scope.region[0],
	month: $scope.month ,
	year: $scope.year,
    countryFlag: '',
    type: $scope.type,
 }
   
   $scope.groupHeadList=[];
   $scope.subGroupHeadList=[];
   $scope.accountHeadList=[];
   $scope.strGrpHeadList='';
   $scope.strSubGrpHeadList='';
   $scope.filePath='';
   $scope.d20grandtotal = [];
   $scope.d40grandtotal = [];
   $scope.feerergrandtotal = [];
   $scope.tuesgrandtotal = [];
   
   $scope.d20grandtotalout = [];
   $scope.d40grandtotalout = [];
   $scope.feerergrandtotalout = [];
   $scope.tuesgrandtotalout = [];
   
   $scope.blcountgrandtotal = [];
   
   $scope.vard20grandtotal = [];
   $scope.vard40grandtotal = [];
   $scope.varr40grandtotal = [];
   $scope.varteusgrandtotal = [];
   $scope.d20 = [];
   $scope.d40 = [];
   $scope.feerer = [];
   $scope.tues = [];
   
   $scope.d20out = [];
   $scope.d40out = [];
   $scope.feererout = [];
   $scope.tuesout = [];
   $scope.vard20 = [];
   $scope.vard40 = [];
   $scope.varr40 = [];
   $scope.varteus = [];
   $scope.blcount = [];
   
   $scope.d20grandtotalCust = [];
   $scope.d40grandtotalCust = [];
   $scope.feerergrandtotalCust = [];
   $scope.tuesgrandtotalCust = [];  
   $scope.blcountgrandtotalCust = [];
	   
   $scope.d20Cust = [];
   $scope.d40Cust = [];
   $scope.reeferCust = [];
   $scope.tuesCust = [];  
   $scope.blcountCust = [];
   
   $scope.flag = false;
   
   if(localStorage.getItem('territoryObj')!=null && localStorage.getItem('territoryObj')!=undefined){
		$scope.territoryObj = JSON.parse(localStorage.getItem('territoryObj'));
		
		$scope.region1 =  "Region: "+$scope.territoryObj.region;
		$scope.country1 = "Country: "+$scope.country;
		$scope.territoryCode1 = "Territory Code: "+$scope.territoryObj.territoryCode;
		$scope.year1 = "Year: "+$scope.year;
		$scope.month1 = "Month: "+$scope.month;
		$scope.type1 = "Type: "+$scope.type;
		
	}
	
	
  $scope.territory={
		sizeType:''
		}
   $scope.sizeTypeList = [ {
	      id : 'Dry',
	      text : 'Dry'
	   }, {
	      id : 'Reefer',
	      text : 'Reefer'
	   }, {
	      id : 'All',
	      text : 'All'
	   },];
	   
	   
	
	 //var salesHeadStr = '';
	 
    var count = 0;
    var count1 = 0;
    var countOutlook = 0;
    var count1Outlook = 0;
    $scope.acctCountryList=[];
    $scope.acctLocList=[];
    $scope.acctList=[];
    $scope.typeFlag='All';          
	$scope.$watch('territory.sizeType', function(newValue, oldValue) {
		if(newValue!='' && newValue!=null && newValue!=undefined){
		  $scope.typeFlag=newValue;
		  
	
		 for(var j=0;j<$scope.acctList.length ; j++){
		   var table = document.getElementById('headtableCountry'+(j+1));
		   var detail = document.getElementById('dettableCountry'+(j+1));
		   var tableoutlook = document.getElementById('headtableCountryOutLook'+(j+1));
		   var detailOutLook = document.getElementById('dettableCountryOutLook'+(j+1));
		   
		   $scope.tuesgrand=0;
		   $scope.tuesgrandout=0;
		   $scope.varteusgrand=0;
		   
		 if($scope.typeFlag == "Dry"){
			 
		//ACTUALS
			var row = '';
		    var row1 = '';
		    
			 for(var i=0;i<table.rows.length; i++){
				 row  = table.rows[i];
				 
				 row.cells[4].style.display = 'none';
				 
				 row.cells[2].style.display = 'table-cell';
				 row.cells[3].style.display = 'table-cell';
			 }
			 
			  var index =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  
				 row1  = detail.rows[i];
				 row1.style.display = '';
				
				if(row1.cells[0].innerText !='No Records Found'){
					 
				 if(parseInt(row1.cells[2].innerText) > 0 || parseInt(row1.cells[3].innerText) > 0){
				 
				    index++;
				    if(row1.cells[1].innerText !='Total'){
					   row1.cells[0].innerText =index;	
					}else{
					   row1.cells[0].innerText ="";
					}
				   
				    row1.cells[5].innerText = (parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2)+"";
				    if(row1.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2);
				    }
				    row1.cells[4].style.display = 'none';
				    row1.cells[2].style.display = 'table-cell';
				    row1.cells[3].style.display = 'table-cell';
				   
				}else{
				   row1.style.display = 'none';
				}
			   }
			 }
			 
			//OUTLOOK 
			 for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				 var rowhdr2  = tableoutlook.rows[0];
				 
                 rowhdr2.cells[2].setAttribute("colspan", 3);
                 rowhdr2.cells[3].setAttribute("colspan", 3);
                 rowhdr2.cells[4].setAttribute("colspan", 3);
				
				 row2.cells[2].style.display = 'table-cell';
				 row2.cells[3].style.display = 'table-cell';
				 row2.cells[4].style.display = 'none';
				 
				 row2.cells[6].style.display = 'table-cell';
				 row2.cells[7].style.display = 'table-cell';
				 row2.cells[8].style.display = 'none';
				 
				 row2.cells[10].style.display = 'table-cell';
				 row2.cells[11].style.display = 'table-cell';
				 row2.cells[12].style.display = 'none';
				 
				 //row2.cells[10].style.width  = '3.8%';
                 //row2.cells[11].style.width  = '3.8%';
				  
				 
			 }
			 
			 var indexoutlook=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				 row3.style.display = '';
				
				if(row3.cells[0].innerText !='No Records Found'){
					 
				 if(parseInt(row3.cells[2].innerText) > 0 || parseInt(row3.cells[3].innerText) > 0){
				    indexoutlook++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				    row3.cells[5].innerText = (parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2)+"";
				    row3.cells[9].innerText = (parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2)+"";
				    row3.cells[13].innerText = (parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2)+"";
				    
				    if(row3.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2);
				     $scope.tuesgrandout +=(parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2);
				     $scope.varteusgrand +=(parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'table-cell';
				    row3.cells[3].style.display = 'table-cell';
				    row3.cells[4].style.display = 'none';
				    
				    row3.cells[6].style.display = 'table-cell';
				    row3.cells[7].style.display = 'table-cell';
				    row3.cells[8].style.display = 'none';
				    
				    row3.cells[10].style.display = 'table-cell';
				    row3.cells[11].style.display = 'table-cell';
				    row3.cells[12].style.display = 'none';
				 }else{
				   row3.style.display = 'none';
				}
				}
			 }
			 
		  }else if($scope.typeFlag == "Reefer"){
			
		 //ACTUALS
			 var row = '';
		     var row1 = '';
		     
		  
			 for(var i=0;i<table.rows.length; i++){
				 row  = table.rows[i];
				 
				 row.cells[2].style.display = 'none';
				 row.cells[3].style.display = 'none';
				 
				 row.cells[4].style.display = 'table-cell';//for dry
			 }
			 
			  var index1 =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  row1  = detail.rows[i];
				  row1.style.display = '';
				
			if(row1.cells[0].innerText !='No Records Found'){
				  
				 if(parseInt(row1.cells[4].innerText) > 0){
				    
				    index1++;
				    if(row1.cells[1].innerText !='Total'){
					  row1.cells[0].innerText =index1;	
					}else{
					  row1.cells[0].innerText ="";
					}
					
					row1.cells[5].innerText = (parseInt(row1.cells[4].innerText)*2)+"";
					if(row1.cells[1].innerText !='Total'){
					 $scope.tuesgrand +=(parseInt(row1.cells[4].innerText)*2);
					}
					
				 	row1.cells[2].style.display = 'none';
				 	row1.cells[3].style.display = 'none';
				    row1.cells[4].style.display = 'table-cell';
				}else{
					row1.style.display = 'none';
				}
			  }
			 }  
			 
		 //OUTLOOK 
			for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				 var rowhdr2  = tableoutlook.rows[0];
				 
                 rowhdr2.cells[2].setAttribute("colspan", 2);
                 rowhdr2.cells[3].setAttribute("colspan", 2);
                 rowhdr2.cells[4].setAttribute("colspan", 2);

				 row2.cells[2].style.display = 'none';
				 row2.cells[3].style.display = 'none';
				 row2.cells[4].style.display = 'table-cell';
				 
				 row2.cells[6].style.display = 'none';
				 row2.cells[7].style.display = 'none';
				 row2.cells[8].style.display = 'table-cell';
				 
				 row2.cells[10].style.display = 'none';
				 row2.cells[11].style.display = 'none';
				 row2.cells[12].style.display = 'table-cell';
				 
				 //row2.cells[4].style.width  = '3.2%';
                 //row2.cells[5].style.width  = '3.2%';
                 
                 //row2.cells[12].style.width  = '3.3%';
                 //row2.cells[13].style.width  = '3.3%';
				  
				 
			 }
			 
			 var indexoutlook1=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				  row3.style.display = '';
				
			if(row3.cells[0].innerText !='No Records Found'){
				  
				 if(parseInt(row3.cells[4].innerText) > 0){
				    indexoutlook1++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook1;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				    row3.cells[5].innerText = (parseInt(row3.cells[4].innerText)*2)+"";
				    row3.cells[9].innerText = (parseInt(row3.cells[8].innerText)*2)+"";
				    row3.cells[13].innerText = (parseInt(row3.cells[12].innerText)*2)+"";
				    
				    if(row3.cells[1].innerText !='Total'){
				      $scope.tuesgrand +=(parseInt(row1.cells[4].innerText)*2);
				      $scope.tuesgrandout +=(parseInt(row3.cells[8].innerText)*2);
				      $scope.varteusgrand +=(parseInt(row3.cells[12].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'none';
				    row3.cells[3].style.display = 'none';
				    row3.cells[4].style.display = 'table-cell';
				    
				    row3.cells[6].style.display = 'none';
				    row3.cells[7].style.display = 'none';
				    row3.cells[8].style.display = 'table-cell';
				    
				    row3.cells[10].style.display = 'none';
				    row3.cells[11].style.display = 'none';
				    row3.cells[12].style.display = 'table-cell';
				}else{
					row3.style.display = 'none';
				}
			   }
			 }
			  
			 
			 
			 
		  }else{
			  var row = '';
		      var row1 = '';
			 
			 for(var i=0;i<table.rows.length; i++){
				  row  = table.rows[i];
				 
				 row.cells[2].style.display = 'table-cell';
				 row.cells[3].style.display = 'table-cell';
				 row.cells[4].style.display = 'table-cell';
			 }
			  var index2 =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  row1  = detail.rows[i];
				    row1.style.display = '';
				  
				  if(row1.cells[0].innerText !='No Records Found'){  
				    index2++;
				    if(row1.cells[1].innerText !='Total'){
					  row1.cells[0].innerText =index2;	
					}else{
					  row1.cells[0].innerText ="";
					}
				    
				    row1.cells[5].innerText = (parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2 + parseInt(row1.cells[4].innerText)*2)+"";
				    if(row1.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2 + parseInt(row1.cells[4].innerText)*2);
				    }
				    row1.cells[2].style.display = 'table-cell';
				 	row1.cells[3].style.display = 'table-cell';
				    row1.cells[4].style.display = 'table-cell';
				    
				    //row1.style.display = 'table-cell';
				}
			 } 
			 
			 
			  
		 //OUTLOOK 
			for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				 var rowhdr2  = tableoutlook.rows[0];
				 
                 rowhdr2.cells[2].setAttribute("colspan", 4);
                 rowhdr2.cells[3].setAttribute("colspan", 4);
                 rowhdr2.cells[4].setAttribute("colspan", 4);

				 row2.cells[2].style.display = 'table-cell';
				 row2.cells[3].style.display = 'table-cell';
				 row2.cells[4].style.display = 'table-cell';
				 
				 row2.cells[6].style.display = 'table-cell';
				 row2.cells[7].style.display = 'table-cell';
				 row2.cells[8].style.display = 'table-cell';
				 
				 row2.cells[10].style.display = 'table-cell';
				 row2.cells[11].style.display = 'table-cell';
				 row2.cells[12].style.display = 'table-cell';
				 
				 //row2.cells[4].style.width  = '3.1%';
                 //row2.cells[5].style.width  = '3.1%';
                 
                 //row2.cells[10].style.width = '3.1%';
				 //row2.cells[11].style.width = '3.1%';
                 //row2.cells[12].style.width = '3.1%';
                 //row2.cells[13].style.width = '3.1%';
				 
			}
			 
			  var indexoutlook2=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				  row3.style.display = '';
				  
				  if(row3.cells[0].innerText !='No Records Found'){
				    indexoutlook2++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook2;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				   
				   row3.cells[5].innerText = (parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2 + parseInt(row3.cells[4].innerText)*2)+"";
				   row3.cells[9].innerText = (parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2 + parseInt(row3.cells[8].innerText)*2)+"";
				   row3.cells[13].innerText = (parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2+parseInt(row3.cells[12].innerText)*2)+"";
				    
				  
				    
				    if(row3.cells[1].innerText !='Total'){
				      $scope.tuesgrand +=(parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2 + parseInt(row3.cells[4].innerText)*2);
				      $scope.tuesgrandout +=(parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2 + parseInt(row3.cells[8].innerText)*2);
				      $scope.varteusgrand +=(parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2+parseInt(row3.cells[12].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'table-cell';
				    row3.cells[3].style.display = 'table-cell';
				    row3.cells[4].style.display = 'table-cell';
				    
				    row3.cells[6].style.display = 'table-cell';
				    row3.cells[7].style.display = 'table-cell';
				    row3.cells[8].style.display = 'table-cell';
				    
				    row3.cells[10].style.display = 'table-cell';
				    row3.cells[11].style.display = 'table-cell';
				    row3.cells[12].style.display = 'table-cell';
				}
			 }
			  
			  
			  
		  }
		  
		 // loadAcctHeadDataNew($scope.terrCode);
		}
		}
		
	}); 
	
   
   $('document').ready(function(){
       loadAcctHeadDataNew($scope.country[0]); 
       loadAcctHeadDataNewOutlook($scope.country[0]); 
       loadAcctHeadDataNewInActiveCust($scope.country[0]);
       
       
   });
   
   function loadAcctHeadDataNew(country){
	   var grpHeadVal ='<ul> <li class=\'parent\' id='+$scope.country[1].toUpperCase()+' ><a style="color: black;>'+$scope.country[1].toUpperCase()+'</a></li>';
	   grpHeadVal+=fetchGroupHeadList(country.trim(),$scope.region[0].trim());
       
       var str=grpHeadVal.replace('undefined', '');
       
       $('.tree').append(str);
       $('.tree li').each(function() {
           if($(this).children('ul') ) {
               $(this).addClass('parent');
           }
       });

       $('.tree li.parent > a').click( function( ) {
           $(this).parent().toggleClass( 'active' );
           $(this).parent().children( 'ul' ).slideToggle( 'fast' );
       });
       
       $('.tree li.child> a').click( function() {
    	   
    	   $scope.custCode = this.parentNode.id;
    	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
         window.open(url);
    
       });
       
       $('.child1').click( function() {
    	   $scope.salesId = this.parentNode.id.replace("<span","");
    	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
         				.open({
         					scope : $scope,
         					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
         					controller : $controller(
         							'salescanlendarCtrl',
         							{
         								$scope:$scope,
         								$stateParams:$stateParams,
         								toaster:toaster,
         								$rootScope:$rootScope,
         								$http:$http, 
         								$location:$location,
         								ngDialog:ngDialog, 
         								logger:logger, 
         								$controller:$controller,
         								utilsService:utilsService,
         								$state:$state,
         								sharedProperties:sharedProperties,
         								$filter:$filter,
         								$window:$window,
         								validationService:validationService,
         								
         							}),
         					className : 'ngdialog-theme-plain',
         					showClose : false,
         					showClose : false,
         					closeByDocument : false,
         					closeByEscape : false,

         				});
         	

			});
    	  
    	 
    
       });
       
       // Contact mode
       
       $('.child2').click( function() {
    	   $scope.customerCode = this.id.replace("<span","");
    	 
    	  
    	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
    	  
    	 
    
       });
       
       $('#all').click( function() {                
           $('.tree li').each(function(){
               $(this).toggleClass('active');
               
               $(this).children('ul').slideToggle('fast');
           });
       });     
}

   
   function fetchGroupHeadList(country,region){
       var strLI, strULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('country', country);
       frmData.append('region', region);
       $.ajax({
    	   type: "POST",
           url : $stateParams.tenantid+"/app/territory/getTerritoryHeadCoun",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.groupHeadList = datas.chartList;
               $scope.acctCountryList = datas.chartList;
               console.log($scope.groupHeadList);
               $.each($scope.groupHeadList, function() {
                   strLI+='<li class=\'parent\' id='+this.headName+' ><a style="color: black;">'+this.headName+'</a>';
                   var subgrpData=fetchTerritoryLocation(this.headCode);
                   strLI+=subgrpData.replace('undefined', '')+'</li>';
               });              
            }
          
       });
       var strULend='</ul>';
       var strGrpHeadULEle=strULstart+strLI+strULend;
         
   
   return strGrpHeadULEle;
}
   
   function fetchTerritoryLocation(territoryHead){
       var strLocLI, strLocULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryHead', territoryHead);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getlocationTerrHead",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.terrLocation = datas.chartList;
               $scope.acctLocList = datas.chartList;
               console.log($scope.terrLocation);
               $.each($scope.terrLocation, function() {
            	   strLocLI+='<li class=\'parent\' id='+this.locationCode+' ><a  style="color: black;" >'+this.locationCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchSubGroupHeadData(this.locationCode);                    
                   strLocLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strLocULend='</ul>';
       var strLocULele=strLocULstart+strLocLI+strLocULend;
       
       return strLocULele;
   }
   
   
   function fetchSubGroupHeadData(locationcode){
       var strSgLI, strSgULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('locationcode', locationcode);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getTerritoryCodeBaseLoc",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.subGroupHeadList = datas.chartList;
               $scope.acctList=$scope.acctList.concat(datas.chartList);
               console.log($scope.acctList);
               $.each($scope.subGroupHeadList, function() {
            	   strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a  style="color: black;" >'+this.territoryCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchAccountHeadData(this.territoryCode);                    
                   strSgLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strSgULend='</ul>';
       var strSubGrpULele=strSgULstart+strSgLI+strSgULend;
       
       return strSubGrpULele;
   }
 
    
   function fetchAccountHeadData(territoryCode){
       var strAccLi, strAccULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryCode', territoryCode);
       $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.accountHeadList = datas.chartList;
               $.each($scope.accountHeadList, function() {
				   count++;
				   count1++;
                   //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                   strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a style="color: black;">'+this.salesName+'</a>';
                   var salesHeadStr=customerData(this.salesCode);                    
                   strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                   
               });                  
            }
          
       });
       
       var strAccULend='</ul>';
       var s=strAccULstart+strAccLi+strAccULend;
       
       return s;
   }
   
   function customerData(salesPerson){
	   var conditionHead = '';
	   var conditionBody = '';
	   var dry20grand = 0;
       var dry40grand = 0;
       var reefergrand = 0;
       var tuesgrand = 0;
       var blcountgrand = 0;
        $scope.grandd20=0;
        $scope.grandd40=0;
        $scope.grandfeerer=0;
        $scope.grandtues=0;
        $scope.grandblcount=0;
        
       
	      if($scope.type == "Import"){
	    	  $scope.flag = true;
	          conditionHead ='<th   colspan = "1" style="width: 5%;">DO</th>'
	      }else if($scope.type == "Export"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	      }else if ($scope.type == "Cross Trade"){   
             conditionHead = '<th   colspan = "1" style="width: 5%;">BL</th>';
          }
       else {
      conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	
       }
	
       var cusAccLi, cusULstart='<ul><table id="headtableCountry'+count+'" style="border:1px solid black;"> <thead><tr><th colspan = "1"  style="width: 5%;">S.NO</th><th colspan = "2" style="width: 30%;">CUSTOMER</th><th colspan = "1" style="width: 5%;">Dry 20 units</th><th colspan = "1" style="width: 5%;">Dry 40 units</th><th   colspan = "1" style="width: 5%;">RF 40 units</th><th   colspan = "1" style="width: 5%;">TEU</th>'+conditionHead+'</tr></thead></table>';
       console.log(cusULstart);
       var frmData=new FormData();  
       frmData.append('salesPerson', salesPerson);
       frmData.append('year', $scope.year);
       frmData.append('month', $scope.month);
       frmData.append('country', $scope.country[0]);
       frmData.append('type', $scope.type);
         $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getSalesPersonCoun",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
                $scope.accountHeadList = datas.chartList;
                var index = 0;
               $.each($scope.accountHeadList, function() {
	     
	        index++;
	       
	         
	         
	   if (this.customerName == 'Total'){
 	   	 var calend = '';
 		  index = '';
 		 dry20grand = this.dry20
         dry40grand = this.dry40
         reefergrand = this.reefer
         tuesgrand = this.teus
         blcountgrand = this.blcount
         
         $scope.d20grandtotal.push(dry20grand);
         $scope.d40grandtotal.push(dry40grand);
         $scope.feerergrandtotal.push(reefergrand);
         $scope.tuesgrandtotal.push(tuesgrand);
         $scope.blcountgrandtotal.push(blcountgrand);
         
         for(let i=0;i<$scope.d20grandtotal.length;i++){
        	 $scope.grandd20  += $scope.d20grandtotal[i];
        	 }
         
         for(let i=0;i<$scope.d40grandtotal.length;i++){
        	 $scope.grandd40  += $scope.d40grandtotal[i];
        	 }
         
         for(let i=0;i<$scope.feerergrandtotal.length;i++){
        	 $scope.grandfeerer  += $scope.feerergrandtotal[i];
        	 }
         
         for(let i=0;i<$scope.tuesgrandtotal.length;i++){
        	 $scope.grandtues  += $scope.tuesgrandtotal[i];
        	 }
         
         for(let i=0;i<$scope.blcountgrandtotal.length;i++){
        	 $scope.grandblcount  += $scope.blcountgrandtotal[i];
        	 }
             $scope.d20.push($scope.grandd20);
             $scope.d40.push($scope.grandd40);
             $scope.feerer.push($scope.grandfeerer);
             $scope.tues.push($scope.grandtues);
             $scope.blcount.push($scope.grandblcount);
 	      }
	     else {
	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
	    	
       	}
	 
            	   cusAccLi+='<tbody><tr><td style="width: 5%; color: black;text-align: center;">'+index+'</td><td style="width: 30%; color: black;   text-align: left;"><li class=\'child\' "  style = "list-style-type: none; margin: 0;padding: 0;" id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a>'+calend+'</td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td><td style="  width: 5%;color: black;">'+this.blcount+'</td></tr></tbody></li>';
            	     
               });                  
            }
          
       });
       
        if($scope.accountHeadList.length==0){
		   
		      cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	   }
       
       var cusAccLitemp = '<table  id="dettableCountry'+count1+'" style="border:2px solid black;">';
        console.log(cusAccLitemp);
       var cusAccULend='</table></ul>';
       var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;

       return str;
   }
   
   $scope.d20grand = $scope.d20.at(-1)
    $scope.d40grand = $scope.d40.at(-1)
     $scope.feerergrand = $scope.feerer.at(-1)
      $scope.tuesgrand = $scope.tues.at(-1)
       $scope.blcountgrand = $scope.blcount.at(-1)
       
       //outlook
       function loadAcctHeadDataNewOutlook(country){
	   var grpHeadVal = '<ul> <li class=\'parent\' id='+$scope.terrCode+' ><a style="color: black;>'+$scope.terrCode+'</a></li>';
  	   
	   grpHeadVal+=fetchGroupHeadListOutlook(country.trim(),$scope.region[0].trim());
       var str=grpHeadVal.replace('undefined', '');
      
      $('.tree1').append(str);
      $('.tree1 li').each(function() {
          if($(this).children('ul') ) {
              $(this).addClass('parent');
          }
      });

      $('.tree1 li.parent > a').click( function( ) {
          $(this).parent().toggleClass( 'active' );
          $(this).parent().children( 'ul' ).slideToggle( 'fast' );
      });
      
      $('.tree1 li.child> a').click( function() {
   	   
   	   $scope.custCode = this.parentNode.id;
   	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
        window.open(url);
   
      });
      
      $('.child1').click( function() {
   	   $scope.salesId = this.parentNode.id.replace("<span","");
   	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
        				.open({
        					scope : $scope,
        					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
        					controller : $controller(
        							'salescanlendarCtrl',
        							{
        								$scope:$scope,
        								$stateParams:$stateParams,
        								toaster:toaster,
        								$rootScope:$rootScope,
        								$http:$http, 
        								$location:$location,
        								ngDialog:ngDialog, 
        								logger:logger, 
        								$controller:$controller,
        								utilsService:utilsService,
        								$state:$state,
        								sharedProperties:sharedProperties,
        								$filter:$filter,
        								$window:$window,
        								validationService:validationService,
        								
        							}),
        					className : 'ngdialog-theme-plain',
        					showClose : false,
        					showClose : false,
        					closeByDocument : false,
        					closeByEscape : false,

        				});
        	

			});
   	  
   	 
   
      });
      
      // Contact mode
      
      $('.child2').click( function() {
   	   $scope.customerCode = this.id.replace("<span","");
   	 
   	  
   	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
   	  
   	 
   
      });
      
      $('#all').click( function() {                
          $('.tree1 li').each(function(){
              $(this).toggleClass('active');
              
              $(this).children('ul').slideToggle('fast');
          });
      });     
}
   
   function fetchGroupHeadListOutlook(country,region){
       var strLI, strULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('country', country);
       frmData.append('region', region);
       $.ajax({
    	   type: "POST",
           url : $stateParams.tenantid+"/app/territory/getTerritoryHeadCoun",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.groupHeadList = datas.chartList;;
               $.each($scope.groupHeadList, function() {
                   strLI+='<li class=\'parent\' id='+this.headName+' ><a style="color: black;">'+this.headName+'</a>';
                   var subgrpData=fetchTerritoryLocationOutlook(this.headCode);
                   strLI+=subgrpData.replace('undefined', '')+'</li>';
               });              
            }
          
       });
       var strULend='</ul>';
       var strGrpHeadULEle=strULstart+strLI+strULend;
         
   
   return strGrpHeadULEle;
}
   
   function fetchTerritoryLocationOutlook(territoryHead){
       var strLocLI, strLocULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryHead', territoryHead);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getlocationTerrHead",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.terrLocation = datas.chartList;
               $.each($scope.terrLocation, function() {
            	   strLocLI+='<li class=\'parent\' id='+this.locationCode+' ><a  style="color: black;" >'+this.locationCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchSubGroupHeadDataOutlook(this.locationCode);                    
                   strLocLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strLocULend='</ul>';
       var strLocULele=strLocULstart+strLocLI+strLocULend;
       
       return strLocULele;
   }
   
   
   function fetchSubGroupHeadDataOutlook(locationcode){
       var strSgLI, strSgULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('locationcode', locationcode);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getTerritoryCodeBaseLoc",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.subGroupHeadList = datas.chartList;
               $.each($scope.subGroupHeadList, function() {
            	   strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a  style="color: black;" >'+this.territoryCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchAccountHeadDataOutlook(this.territoryCode);                    
                   strSgLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strSgULend='</ul>';
       var strSubGrpULele=strSgULstart+strSgLI+strSgULend;
       
       return strSubGrpULele;
   }
 
    
     
     function fetchAccountHeadDataOutlook(territoryCode){
         var strAccLi, strAccULstart='<ul>';
         var frmData=new FormData();        
         frmData.append('territoryCode', territoryCode);
         $.ajax({
             type : "POST",
             url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
             data : frmData,
             async: false,
             contentType: false,
             processData: false,
             success : function(datas) {
                 
                 $scope.accountHeadList = datas.chartList;
                 $.each($scope.accountHeadList, function() {
					 
					 countOutlook++;
				     count1Outlook++;
				       
                     //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                     strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a  style="color: black;" >'+this.salesName+'</a>';
                     var salesHeadStr=customerDataOutlook(this.salesCode);                    
                     strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                     
                 });                  
              }
            
         });
         
         var strAccULend='</ul>';
         var s=strAccULstart+strAccLi+strAccULend;
         
         return s;
     }
     //getSalesPersonCoun
      

     function customerDataOutlook(salesPerson){
   	 // var conditionHead = '';
   	   //var conditionBody = '';
     	var d20grandout = 0;
          var dry40grandout = 0;
          var reefergrandout = 0;
          var tuesgrandout = 0;
          
          var vard20grand = 0;
          var vard40grand = 0;
          var varr40grand = 0;
          var varteusgrand = 0;
                   
           $scope.grandd20out = 0;
           $scope.grandd40out = 0;
           $scope.grandfeererout = 0;
           $scope.grandtuesout = 0;          
          
           
            $scope.grandvard20 = 0;
            $scope.grandvard40 = 0;
            $scope.grandvarr40 = 0;
            $scope.grandvarteus = 0;
           
   
          var cusAccLi, cusULstart='<ul><table id="headtableCountryOutLook'+countOutlook+'" style="border:1px solid black;"> <thead><tr><th style="width: 5%; color: black;text-align: center;"></th><th style="width: 35%; color: black;   text-align: left;"></th></th><th style="color: black;width: 20%;" colspan="4">ACTUALS</th><th style="color: black;background-color:bisque;width:20%;" colspan="4">OUTLOOK</th><th style="color: black;background-color:lavender;width:20%;" colspan="4">VARIANCE</th></tr><tr><th style="width:5%;">S.NO</th><th style="width: 35%;">CUSTOMER</th><th style="width:5%;">Actual D20</th><th  style="width: 5%;">Actual D40</th><th style="width: 5%;">Actual R40</th><th  style="width: 5%;">Actual Teus</th><th  style="width: 5%;background-color:bisque;">Outlook D20</th><th  style="width:5%;background-color:bisque;">Outlook D40</th><th  style="width:5%;background-color:bisque;">Outlook R40</th><th   style="width: 5%;background-color:bisque;">Outlook Teus</th><th  style="width:5%;background-color:lavender;">Variance D20</th><th   style="width:5%;background-color:lavender;">Variance D40</th><th  style="width:5%;background-color:lavender;">Variance R40</th><th  style="width: 5%;background-color:lavender;">Variance Teus</th></tr></thead></table>';
          var frmData=new FormData();        
          frmData.append('salesPerson', salesPerson);
          frmData.append('year', $scope.year);
          frmData.append('month', $scope.month);
          frmData.append('country', $scope.country[0]);
          frmData.append('type', $scope.type);     
            $.ajax({
              type : "POST",
              url : 	$stateParams.tenantid+"/app/territory/getSalesPersonCoun",
              data : frmData,
              async: false,
              contentType: false,
              processData: false,
              success : function(datas) {
                  $scope.accountHeadList = datas.chartList;
                  var index = 0;
                  $.each($scope.accountHeadList, function() {
                  index++;
   	
   	if (this.customerName == 'Total'){
    	   	 var calend = '';
    		  index = '';
    		d20grandout = this.dry20out
    		dry40grandout = this.dry40out
    		reefergrandout = this.reeferout
    		tuesgrandout = this.teusout
    		
    	
     // blcountgrand = this.blcount
      
      vard20grand = this.vard20
      vard40grand = this.vard40
      varr40grand = this.varr40
      varteusgrand = this.varteus
      
      
   //   $scope.blcountgrandtotal.push(blcountgrand);
     
      
      
     
          
    //      $scope.blcount.push($scope.grandblcount);
   	
                     
            $scope.d20grandtotalout.push(d20grandout);
            $scope.d40grandtotalout.push(dry40grandout);
            $scope.feerergrandtotalout.push(reefergrandout);
            $scope.tuesgrandtotalout.push(tuesgrandout);
            
            $scope.vard20grandtotal.push(vard20grand);
            $scope.vard40grandtotal.push(vard40grand);
            $scope.varr40grandtotal.push(varr40grand);
            $scope.varteusgrandtotal.push(varteusgrand);
            
            for(let i=0;i<$scope.vard20grandtotal.length;i++){
             	 $scope.grandvard20  += $scope.vard20grandtotal[i];
             	 }
            
            for(let i=0;i<$scope.vard40grandtotal.length;i++){
            	 $scope.grandvard40  += $scope.vard40grandtotal[i];
            	 }
            
            for(let i=0;i<$scope.varr40grandtotal.length;i++){
            	 $scope.grandvarr40 += $scope.varr40grandtotal[i];
            	 }
            
            for(let i=0;i<$scope.varteusgrandtotal.length;i++){
            	 $scope.grandvarteus  += $scope.varteusgrandtotal[i];
            	 }
            
            for(let i=0;i<$scope.d20grandtotalout.length;i++){
           	 $scope.grandd20out  += $scope.d20grandtotalout[i];
           	 }
            
            for(let i=0;i<$scope.d40grandtotalout.length;i++){
           	 $scope.grandd40out  += $scope.d40grandtotalout[i];
           	 }
            
            for(let i=0;i<$scope.feerergrandtotalout.length;i++){
           	 $scope.grandfeererout  += $scope.feerergrandtotalout[i];
           	 }
            
            for(let i=0;i<$scope.tuesgrandtotalout.length;i++){
           	 $scope.grandtuesout += $scope.tuesgrandtotalout[i];
           	 }
            
           /* for(let i=0;i<$scope.blcountgrandtotal.length;i++){
           	 $scope.grandblcount  += $scope.blcountgrandtotal[i];
           	 }*/
                $scope.d20out.push($scope.grandd20out);
                $scope.d40out.push($scope.grandd40out);
                $scope.feererout.push($scope.grandfeererout);
                $scope.tuesout.push($scope.grandtuesout);
                $scope.vard20.push($scope.grandvard20);
                $scope.vard40.push($scope.grandvard40);
                $scope.varr40.push($scope.grandvarr40);
                $scope.varteus.push($scope.grandvarteus);
               // $scope.blcount.push($scope.grandblcount);
   	      }
   	     else {
   	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
   	    	
          	}
   	cusAccLi+='<tbody><tr style = "border: 2px solid;"><td style="width: 5%; color: black;text-align: center;">'+index+'</td> <td style="width: 35%; color: black;   text-align: left;"><li class=\'child\' style = "list-style-type: none; margin: 0;padding: 0;"  id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a> '+calend+' </td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.dry20out+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.dry40out+'</td><td style="    width:5%;color: black;background-color:bisque;">'+this.reeferout+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.teusout+'</td><td style="    width: 5%;color: black;background-color:lavender;">'+this.vard20+'</td><td style="    width: 5%;color: black;background-color:lavender;">'+this.vard40+'</td><td style="    width:5%;color: black;background-color:lavender;">'+this.varr40+'</td><td style="    width: 5%;color: black;background-color:lavender;">'+this.varteus+'</td></tr></tbody>';
               	  
                  });                  
               }
             
          });
          
      if($scope.accountHeadList.length==0){
		   
		 cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	   }
	   
          var cusAccLitemp = '<table  id="dettableCountryOutLook'+count1Outlook+'" style="border:2px solid black;">';
          var cusAccULend='</table></ul>';
          var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;
          
          return str;
      }
     $scope.d20grandout = $scope.d20out.at(-1)
     $scope.d40grandout = $scope.d40out.at(-1)
      $scope.feerergrandout = $scope.feererout.at(-1)
       $scope.tuesgrandout = $scope.tuesout.at(-1)
     
      $scope.blcountgrand = $scope.blcount.at(-1)       
      $scope.vard20grand = $scope.vard20.at(-1);
     $scope.vard40grand = $scope.vard40.at(-1);
     $scope.varr40grand = $scope.varr40.at(-1);
     $scope.varteusgrand = $scope.varteus.at(-1);

     
     
    
   
   //Inactive Customers
   function loadAcctHeadDataNewInActiveCust(country){
	   var grpHeadVal ='<ul> <li class=\'parent\' id='+$scope.country[1].toUpperCase()+' ><a style="color: black;>'+$scope.country[1].toUpperCase()+'</a></li>';
	   grpHeadVal+=fetchGroupHeadListInActiveCust(country.trim(),$scope.region[0].trim());
       
       var str=grpHeadVal.replace('undefined', '');
       
       $('.tree2').append(str);
       $('.tree2 li').each(function() {
           if($(this).children('ul') ) {
               $(this).addClass('parent');
           }
       });

       $('.tree2 li.parent > a').click( function( ) {
           $(this).parent().toggleClass( 'active' );
           $(this).parent().children( 'ul' ).slideToggle( 'fast' );
       });
       
       $('.tree2 li.child> a').click( function() {
    	   
    	   $scope.custCode = this.parentNode.id;
    	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
         window.open(url);
    
       });
       
       $('.child1').click( function() {
    	   $scope.salesId = this.parentNode.id.replace("<span","");
    	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
         				.open({
         					scope : $scope,
         					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
         					controller : $controller(
         							'salescanlendarCtrl',
         							{
         								$scope:$scope,
         								$stateParams:$stateParams,
         								toaster:toaster,
         								$rootScope:$rootScope,
         								$http:$http, 
         								$location:$location,
         								ngDialog:ngDialog, 
         								logger:logger, 
         								$controller:$controller,
         								utilsService:utilsService,
         								$state:$state,
         								sharedProperties:sharedProperties,
         								$filter:$filter,
         								$window:$window,
         								validationService:validationService,
         								
         							}),
         					className : 'ngdialog-theme-plain',
         					showClose : false,
         					showClose : false,
         					closeByDocument : false,
         					closeByEscape : false,

         				});
         	

			});
    	  
    	 
    
       });
       
       // Contact mode
       
       $('.child2').click( function() {
    	   $scope.customerCode = this.id.replace("<span","");
    	 
    	  
    	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
    	  
    	 
    
       });
       
       $('#all').click( function() {                
           $('.tree2 li').each(function(){
               $(this).toggleClass('active');
               
               $(this).children('ul').slideToggle('fast');
           });
       });     
}

   
   function fetchGroupHeadListInActiveCust(country,region){
       var strLI, strULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('country', country);
       frmData.append('region', region);
       $.ajax({
    	   type: "POST",
           url : $stateParams.tenantid+"/app/territory/getTerritoryHeadCoun",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.groupHeadList = datas.chartList;
               $scope.acctCountryList = datas.chartList;
               console.log($scope.groupHeadList);
               $.each($scope.groupHeadList, function() {
                   strLI+='<li class=\'parent\' id='+this.headName+' ><a style="color: black;">'+this.headName+'</a>';
                   var subgrpData=fetchTerritoryLocationInActiveCust(this.headCode);
                   strLI+=subgrpData.replace('undefined', '')+'</li>';
               });              
            }
          
       });
       var strULend='</ul>';
       var strGrpHeadULEle=strULstart+strLI+strULend;
         
   
   return strGrpHeadULEle;
}
   
   function fetchTerritoryLocationInActiveCust(territoryHead){
       var strLocLI, strLocULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryHead', territoryHead);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getlocationTerrHead",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.terrLocation = datas.chartList;
               $scope.acctLocList = datas.chartList;
               console.log($scope.terrLocation);
               $.each($scope.terrLocation, function() {
            	   strLocLI+='<li class=\'parent\' id='+this.locationCode+' ><a  style="color: black;" >'+this.locationCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchSubGroupHeadDataInActiveCust(this.locationCode);                    
                   strLocLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strLocULend='</ul>';
       var strLocULele=strLocULstart+strLocLI+strLocULend;
       
       return strLocULele;
   }
   
   
   function fetchSubGroupHeadDataInActiveCust(locationcode){
       var strSgLI, strSgULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('locationcode', locationcode);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getTerritoryCodeBaseLoc",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.subGroupHeadList = datas.chartList;
               $scope.acctList=$scope.acctList.concat(datas.chartList);
               console.log($scope.acctList);
               $.each($scope.subGroupHeadList, function() {
            	   strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a  style="color: black;" >'+this.territoryCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchAccountHeadDataInActiveCust(this.territoryCode);                    
                   strSgLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strSgULend='</ul>';
       var strSubGrpULele=strSgULstart+strSgLI+strSgULend;
       
       return strSubGrpULele;
   }
 
    
   function fetchAccountHeadDataInActiveCust(territoryCode){
       var strAccLi, strAccULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryCode', territoryCode);
       $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.accountHeadList = datas.chartList;
               $.each($scope.accountHeadList, function() {
				   count++;
				   count1++;
                   //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                   strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a style="color: black;">'+this.salesName+'</a>';
                   var salesHeadStr=customerDataInActiveCust(this.salesCode);                    
                   strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                   
               });                  
            }
          
       });
       
       var strAccULend='</ul>';
       var s=strAccULstart+strAccLi+strAccULend;
       
       return s;
   }
   
   function customerDataInActiveCust(salesPerson){
	   var conditionHead = '';
	   var conditionBody = '';
	   var dry20grandCust = 0;
       var dry40grandCust = 0;
       var reefergrandCust = 0;
       var tuesgrandCust = 0;
       var blcountgrandCust = 0;
        $scope.grandd20Cust=0;
        $scope.grandd40Cust=0;
        $scope.grandfeererCust=0;
        $scope.grandtuesCust=0;
        $scope.grandblcountCust=0;
        
       
	      if($scope.type == "Import"){
	    	  $scope.flag = true;
	          conditionHead ='<th   colspan = "1" style="width: 5%;">DO</th>'
	      }else if($scope.type == "Export"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	      }else if ($scope.type == "Cross Trade"){   
             conditionHead = '<th   colspan = "1" style="width: 5%;">BL</th>';
          }
       else {
      conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	
       }
	
       var cusAccLi, cusULstart='<ul><table id="headtableCountryInActiveCust'+count+'" style="border:1px solid black;"> <thead><tr><th colspan = "1"  style="width: 5%;">S.NO</th><th colspan = "2" style="width: 30%;">CUSTOMER</th><th colspan = "1" style="width: 5%;">Dry 20 units</th><th colspan = "1" style="width: 5%;">Dry 40 units</th><th   colspan = "1" style="width: 5%;">RF 40 units</th><th   colspan = "1" style="width: 5%;">TEU</th>'+conditionHead+'</tr></thead></table>';
       console.log(cusULstart);
       var frmData=new FormData();  
       frmData.append('salesPerson', salesPerson);
       frmData.append('year', $scope.year);
       frmData.append('month', $scope.month);
       frmData.append('country', $scope.country[0]);
       frmData.append('type', $scope.type);
         $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getSalesPersonCounInactiveCust",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
                $scope.accountHeadList = datas.chartList;
                var index = 0;
               $.each($scope.accountHeadList, function() {
	     
	        index++;
	       
	         
	         
	   if (this.customerName == 'Total'){
 	   	 var calend = '';
 		  index = '';
 		 dry20grandCust = this.dry20
         dry40grandCust = this.dry40
         reefergrandCust = this.reefer
         tuesgrandCust = this.teus
         blcountgrandCust = this.blcount
         
         $scope.d20grandtotalCust.push(dry20grandCust);
         $scope.d40grandtotalCust.push(dry40grandCust);
         $scope.feerergrandtotalCust.push(reefergrandCust);
         $scope.tuesgrandtotalCust.push(tuesgrandCust);
         $scope.blcountgrandtotalCust.push(blcountgrandCust);
         
         for(let i=0;i<$scope.d20grandtotalCust.length;i++){
        	 $scope.grandd20Cust  += $scope.d20grandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.d40grandtotalCust.length;i++){
        	 $scope.grandd40Cust  += $scope.d40grandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.feerergrandtotalCust.length;i++){
        	 $scope.grandfeerer  += $scope.feerergrandtotal[i];
        	 }
         
         for(let i=0;i<$scope.tuesgrandtotalCust.length;i++){
        	 $scope.grandtuesCust  += $scope.tuesgrandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.blcountgrandtotalCust.length;i++){
        	 $scope.grandblcountCust  += $scope.blcountgrandtotalCust[i];
        	 }
             $scope.d20Cust.push($scope.grandd20Cust);
             $scope.d40Cust.push($scope.grandd40Cust);
             $scope.reeferCust.push($scope.grandfeererCust);
             $scope.tuesCust.push($scope.grandtuesCust);
             $scope.blcountCust.push($scope.grandblcountCust);
 	      }
	     else {
	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
	    	
       	}
	 
            	   cusAccLi+='<tbody><tr><td style="width: 5%; color: black;text-align: center;">'+index+'</td><td style="width: 30%; color: black;   text-align: left;"><li class=\'child\' "  style = "list-style-type: none; margin: 0;padding: 0;" id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a>'+calend+'</td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td><td style="  width: 5%;color: black;">'+this.blcount+'</td></tr></tbody></li>';
            	     
               });                  
            }
          
       });
       
        if($scope.accountHeadList.length==0){
		   
		      cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	   }
       
       var cusAccLitemp = '<table  id="dettableCountryInActiveCust'+count1+'" style="border:2px solid black;">';
        console.log(cusAccLitemp);
       var cusAccULend='</table></ul>';
       var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;

       return str;
   }
   
   $scope.d20grandCust = $scope.d20Cust.at(-1)
    $scope.d40grandCust = $scope.d40Cust.at(-1)
     $scope.reefergrandCust = $scope.reeferCust.at(-1)
      $scope.tuesgrandCust = $scope.tuesCust.at(-1)
       $scope.blcountgrandCust = $scope.blcountCust.at(-1)
       
       
  $scope.exportExcel = function(){
 	$scope.countryExcel.countryFlag = true;
 	$scope.countryExcel.sizeType = $scope.territory.sizeType ;
 	
   	   	 $http.post('app/territory/ExportExcel', $scope.countryExcel).success(function(response) {
   	                if(response){
  	                    
  	                    $("#terriEx").bind('click', function() {
  	                    });
  	                    $('#terriEx').simulateClick('click');
  	                    logger.logSuccess("Exported successfully!");
  	                }else{
  	                    logger.logError("Failed to export");
  	                }
  	                
  	            }).error(function(response) {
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
 
 
      

 $scope.cancel = function (){
	 $state.go("app.crm.territory.territoryList");
 }


});
    
    
    
    
    app.controller('regionViewCtrl', function($scope,$stateParams,toaster, $rootScope, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,
		validationService,$controller,$filter) {

    $scope.offsetCount = 0;
   $scope.limitCount = 1000;
   $scope.rowCollection = [];
   $scope.displayedCollection = [];
   $scope.itemsByPage = 150;
   $scope.numPages=0                        
    
    var regionID = $location.search().region;
   $scope.month = $location.search().month;
   $scope.year = $location.search().year;
   $scope.type = $location.search().type;
   $scope.propCode = $location.search().propCode;
   $scope.region = regionID.split("-");
  
  $scope.regionExcel = {
	
 	region :$scope.region[0],
	month: $scope.month ,
	year: $scope.year,
    regionFlag: '',
    type: $scope.type,
 }
  
  // $scope.region = $state.params.region.split("-");
   //$scope.headValue = toUpperCase
  
   $scope.groupHeadList=[];
   $scope.subGroupHeadList=[];
   $scope.accountHeadList=[];
   $scope.strGrpHeadList='';
   $scope.strSubGrpHeadList='';
   $scope.filePath='';
   $scope.d20grandtotal = [];
   $scope.d40grandtotal = [];
   $scope.feerergrandtotal = [];
   $scope.tuesgrandtotal = [];
   
   $scope.d20grandtotalout = [];
   $scope.d40grandtotalout = [];
   $scope.feerergrandtotalout = [];
   $scope.tuesgrandtotalout = [];
   
   $scope.vard20grandtotal = [];
   $scope.vard40grandtotal = [];
   $scope.varr40grandtotal = [];
   $scope.varteusgrandtotal = [];
   
   $scope.blcountgrandtotal = [];
   $scope.d20 = [];
   $scope.d40 = [];
   $scope.feerer = [];
   $scope.tues = [];
   
   $scope.d20out = [];
   $scope.d40out = [];
   $scope.feererout = [];
   $scope.tuesout = [];
   
   $scope.vard20 = [];
   $scope.vard40 = [];
   $scope.varr40 = [];
   $scope.varteus = [];
   
   $scope.blcount = [];
   $scope.flag = false;
   
   $scope.d20grandtotalCust = [];
   $scope.d40grandtotalCust = [];
   $scope.feerergrandtotalCust = [];
   $scope.tuesgrandtotalCust = [];  
   $scope.blcountgrandtotalCust = [];
	   
   $scope.d20Cust = [];
   $scope.d40Cust = [];
   $scope.reeferCust = [];
   $scope.tuesCust = [];  
   $scope.blcountCust = [];
   
   if(localStorage.getItem('territoryObj')!=null && localStorage.getItem('territoryObj')!=undefined){
		$scope.territoryObj = JSON.parse(localStorage.getItem('territoryObj'));
		
		$scope.region1 =  "Region: "+ $scope.region;
		$scope.country1 = "Country: "+$scope.territoryObj.country;
		$scope.territoryCode1 = "Territory Code: "+$scope.territoryObj.territoryCode;
		$scope.year1 = "Year: "+$scope.year;
		$scope.month1 = "Month: "+$scope.month;
		$scope.type1 = "Type: "+$scope.type;
		
	}
	
  $scope.territory={
		sizeType:''
		}
   $scope.sizeTypeList = [ {
	      id : 'Dry',
	      text : 'Dry'
	   }, {
	      id : 'Reefer',
	      text : 'Reefer'
	   }, {
	      id : 'All',
	      text : 'All'
	   },];
	   
	   
	
	 var salesHeadStr = '';
  
    var count = 0;
    var count1 = 0;
    var countOutlook = 0;
    var count1Outlook = 0;
    $scope.acctList=[];
    $scope.typeFlag='All';          
	$scope.$watch('territory.sizeType', function(newValue, oldValue) {
		if(newValue!='' && newValue!=null && newValue!=undefined){
		  $scope.typeFlag=newValue;
		  
		 for(var j=0;j<$scope.acctList.length ; j++){
		   var table = document.getElementById('headtableregion'+(j+1));
		   var detail = document.getElementById('dettableregion'+(j+1));
		   var tableoutlook = document.getElementById('headtableregionOutLook'+(j+1));
		   var detailOutLook = document.getElementById('dettableregionOutLook'+(j+1));
		   
		   $scope.tuesgrand=0;
		   $scope.tuesgrandout=0;
		   $scope.varteusgrand=0;
		   
		 if($scope.typeFlag == "Dry"){
			 
		//ACTUALS
			var row = '';
		    var row1 = '';
		    
			 for(var i=0;i<table.rows.length; i++){
				 row  = table.rows[i];
				 
				 row.cells[4].style.display = 'none';
				 
				 row.cells[2].style.display = 'table-cell';
				 row.cells[3].style.display = 'table-cell';
			 }
			 
			  var index =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  
				 row1  = detail.rows[i];
				 row1.style.display = '';
			
			if(row1.cells[0].innerText !='No Records Found'){
					 
				 if(parseInt(row1.cells[2].innerText) > 0 || parseInt(row1.cells[3].innerText) > 0){
				 
				    index++;
				    if(row1.cells[1].innerText !='Total'){
					   row1.cells[0].innerText =index;	
					}else{
					   row1.cells[0].innerText ="";
					}
				   
				    row1.cells[5].innerText = (parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2)+"";
				    if(row1.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2);
				    }
				    row1.cells[4].style.display = 'none';
				    row1.cells[2].style.display = 'table-cell';
				    row1.cells[3].style.display = 'table-cell';
				   
				}else{
				   row1.style.display = 'none';
				}
			   }
			 }
			 
			//OUTLOOK 
			 for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				 var rowhdr2  = tableoutlook.rows[0];
				 
                 rowhdr2.cells[2].setAttribute("colspan", 3);
                 rowhdr2.cells[3].setAttribute("colspan", 3);
                 rowhdr2.cells[4].setAttribute("colspan", 3);

				 row2.cells[2].style.display = 'table-cell';
				 row2.cells[3].style.display = 'table-cell';
				 row2.cells[4].style.display = 'none';
				 
				 row2.cells[6].style.display = 'table-cell';
				 row2.cells[7].style.display = 'table-cell';
				 row2.cells[8].style.display = 'none';
				 
				 row2.cells[10].style.display = 'table-cell';
				 row2.cells[11].style.display = 'table-cell';
				 row2.cells[12].style.display = 'none';
				  
				 
			 }
			 
			 var indexoutlook=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				 row3.style.display = '';
				
			if(row3.cells[0].innerText !='No Records Found'){
				 
				 if(parseInt(row3.cells[2].innerText) > 0 || parseInt(row3.cells[3].innerText) > 0){
				
				    indexoutlook++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				    row3.cells[5].innerText = (parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2)+"";
				    row3.cells[9].innerText = (parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2)+"";
				    row3.cells[13].innerText = (parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2)+"";
				    
				    if(row3.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2);
				     $scope.tuesgrandout +=(parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2);
				     $scope.varteusgrand +=(parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'table-cell';
				    row3.cells[3].style.display = 'table-cell';
				    row3.cells[4].style.display = 'none';
				    
				    row3.cells[6].style.display = 'table-cell';
				    row3.cells[7].style.display = 'table-cell';
				    row3.cells[8].style.display = 'none';
				    
				    row3.cells[10].style.display = 'table-cell';
				    row3.cells[11].style.display = 'table-cell';
				    row3.cells[12].style.display = 'none';
				}else{
				   row3.style.display = 'none';
				}
			 }
		   }
			 
		  }else if($scope.typeFlag == "Reefer"){
			
		 //ACTUALS
			 var row = '';
		     var row1 = '';
		     
		  
			 for(var i=0;i<table.rows.length; i++){
				 row  = table.rows[i];
				 
				 row.cells[2].style.display = 'none';
				 row.cells[3].style.display = 'none';
				 
				 row.cells[4].style.display = 'table-cell';//for dry
			 }
			 
			  var index1 =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  row1  = detail.rows[i];
				  row1.style.display = '';
				
				if(row1.cells[0].innerText !='No Records Found'){
					  
				 if(parseInt(row1.cells[4].innerText) > 0){
				    
				    index1++;
				    if(row1.cells[1].innerText !='Total'){
					  row1.cells[0].innerText =index1;	
					}else{
					  row1.cells[0].innerText ="";
					}
					
					row1.cells[5].innerText = (parseInt(row1.cells[4].innerText)*2)+"";
					if(row1.cells[1].innerText !='Total'){
					 $scope.tuesgrand +=(parseInt(row1.cells[4].innerText)*2);
					}
					
				 	row1.cells[2].style.display = 'none';
				 	row1.cells[3].style.display = 'none';
				    row1.cells[4].style.display = 'table-cell';
				}else{
					row1.style.display = 'none';
				}
			   }
			 }  
			 
		 //OUTLOOK 
			for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				 var rowhdr2  = tableoutlook.rows[0];
				 
                 rowhdr2.cells[2].setAttribute("colspan", 2);
                 rowhdr2.cells[3].setAttribute("colspan", 2);
                 rowhdr2.cells[4].setAttribute("colspan", 2);

				 row2.cells[2].style.display = 'none';
				 row2.cells[3].style.display = 'none';
				 row2.cells[4].style.display = 'table-cell';
				 
				 row2.cells[6].style.display = 'none';
				 row2.cells[7].style.display = 'none';
				 row2.cells[8].style.display = 'table-cell';
				 
				 row2.cells[10].style.display = 'none';
				 row2.cells[11].style.display = 'none';
				 row2.cells[12].style.display = 'table-cell';
				  
				 
			 }
			 
			 var indexoutlook1=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				row3.style.display = '';
				
			if(row3.cells[0].innerText !='No Records Found'){
				  
				 if(parseInt(row3.cells[4].innerText) > 0){
				 
				    indexoutlook1++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook1;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				    row3.cells[5].innerText = (parseInt(row3.cells[4].innerText)*2)+"";
				    row3.cells[9].innerText = (parseInt(row3.cells[8].innerText)*2)+"";
				    row3.cells[13].innerText = (parseInt(row3.cells[12].innerText)*2)+"";
				    
				    if(row3.cells[1].innerText !='Total'){
				      $scope.tuesgrand +=(parseInt(row3.cells[4].innerText)*2);
				      $scope.tuesgrandout +=(parseInt(row3.cells[8].innerText)*2);
				      $scope.varteusgrand +=(parseInt(row3.cells[12].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'none';
				    row3.cells[3].style.display = 'none';
				    row3.cells[4].style.display = 'table-cell';
				    
				    row3.cells[6].style.display = 'none';
				    row3.cells[7].style.display = 'none';
				    row3.cells[8].style.display = 'table-cell';
				    
				    row3.cells[10].style.display = 'none';
				    row3.cells[11].style.display = 'none';
				    row3.cells[12].style.display = 'table-cell';
				}else{
					row3.style.display = 'none';
				}
			 }
			  
			} 
			 
			 
		  }else{
			  var row = '';
		      var row1 = '';
			 
			 for(var i=0;i<table.rows.length; i++){
				  row  = table.rows[i];
				 
				 row.cells[2].style.display = 'table-cell';
				 row.cells[3].style.display = 'table-cell';
				 row.cells[4].style.display = 'table-cell';
			 }
			  var index2 =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  row1  = detail.rows[i];
				    row1.style.display = '';
				 
				 if(row1.cells[0].innerText !='No Records Found'){
					    
				    index2++;
				    if(row1.cells[1].innerText !='Total'){
					  row1.cells[0].innerText =index2;	
					}else{
					  row1.cells[0].innerText ="";
					}
				    
				    row1.cells[5].innerText = (parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2 + parseInt(row1.cells[4].innerText)*2)+"";
				    if(row1.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2 + parseInt(row1.cells[4].innerText)*2);
				    }
				    row1.cells[2].style.display = 'table-cell';
				 	row1.cells[3].style.display = 'table-cell';
				    row1.cells[4].style.display = 'table-cell';
				    
				    //row1.style.display = 'table-cell';
				}
			 } 
			 
			 
			  
		 //OUTLOOK 
			for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				 var rowhdr2  = tableoutlook.rows[0];
				 
                 rowhdr2.cells[2].setAttribute("colspan", 4);
                 rowhdr2.cells[3].setAttribute("colspan", 4);
                 rowhdr2.cells[4].setAttribute("colspan", 4);

				 row2.cells[2].style.display = 'table-cell';
				 row2.cells[3].style.display = 'table-cell';
				 row2.cells[4].style.display = 'table-cell';
				 
				 row2.cells[6].style.display = 'table-cell';
				 row2.cells[7].style.display = 'table-cell';
				 row2.cells[8].style.display = 'table-cell';
				 
				 row2.cells[10].style.display = 'table-cell';
				 row2.cells[11].style.display = 'table-cell';
				 row2.cells[12].style.display = 'table-cell';
				  
				 
			 }
			 
			  var indexoutlook2=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				   row3.style.display = '';
				 
				 if(row3.cells[0].innerText !='No Records Found'){  
					 
				    indexoutlook2++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook2;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				   
				   row3.cells[5].innerText = (parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2 + parseInt(row3.cells[4].innerText)*2)+"";
				   row3.cells[9].innerText = (parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2 + parseInt(row3.cells[8].innerText)*2)+"";
				   row3.cells[13].innerText = (parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2+parseInt(row3.cells[12].innerText)*2)+"";
				    
				  
				    
				    if(row3.cells[1].innerText !='Total'){
				      $scope.tuesgrand +=(parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2 + parseInt(row3.cells[4].innerText)*2);
				      $scope.tuesgrandout +=(parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2 + parseInt(row3.cells[8].innerText)*2);
				      $scope.varteusgrand +=(parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2+parseInt(row3.cells[12].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'table-cell';
				    row3.cells[3].style.display = 'table-cell';
				    row3.cells[4].style.display = 'table-cell';
				    
				    row3.cells[6].style.display = 'table-cell';
				    row3.cells[7].style.display = 'table-cell';
				    row3.cells[8].style.display = 'table-cell';
				    
				    row3.cells[10].style.display = 'table-cell';
				    row3.cells[11].style.display = 'table-cell';
				    row3.cells[12].style.display = 'table-cell';
				}
			 }
			  
			  
			  
		  }
		  
		 // loadAcctHeadDataNew($scope.terrCode);
		}
	   }
	}); 
   
   $('document').ready(function(){
       loadAcctHeadDataNew($scope.region[0]); 
       loadAcctHeadDataNewOutlook($scope.region[0]); 
       loadAcctHeadDataNewInactiveCust($scope.region[0]);
   });
   
   function loadAcctHeadDataNew(regionValue){
	   var grpHeadVal ='<ul> <li class=\'parent\' id='+$scope.region[1].toUpperCase()+' ><a  style="color: black;" >'+$scope.region[1].toUpperCase()+'</a></li>';
	      grpHeadVal+=fetchGroupHeadList(regionValue.trim());
       
       var str=grpHeadVal.replace('undefined', '');
       
       $('.tree').append(str);
       $('.tree li').each(function() {
           if($(this).children('ul') ) {
               $(this).addClass('parent');
           }
       });

       $('.tree li.parent > a').click( function( ) {
           $(this).parent().toggleClass( 'active' );
           $(this).parent().children( 'ul' ).slideToggle( 'fast' );
       });
       
       $('.tree li.child> a').click( function() {
    	   
    	   $scope.custCode = this.parentNode.id;
    	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
         window.open(url);
    
       });
       
       $('.child1').click( function() {
    	   $scope.salesId = this.parentNode.id.replace("<span","");
    	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
         				.open({
         					scope : $scope,
         					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
         					controller : $controller(
         							'salescanlendarCtrl',
         							{
         								$scope:$scope,
         								$stateParams:$stateParams,
         								toaster:toaster,
         								$rootScope:$rootScope,
         								$http:$http, 
         								$location:$location,
         								ngDialog:ngDialog, 
         								logger:logger, 
         								$controller:$controller,
         								utilsService:utilsService,
         								$state:$state,
         								sharedProperties:sharedProperties,
         								$filter:$filter,
         								$window:$window,
         								validationService:validationService,
         								
         							}),
         					className : 'ngdialog-theme-plain',
         					showClose : false,
         					showClose : false,
         					closeByDocument : false,
         					closeByEscape : false,

         				});
         	

			});
    	  
    	 
    
       });
       
       // Contact mode
       
       $('.child2').click( function() {
    	   $scope.customerCode = this.id.replace("<span","");
    	 
    	  
    	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
    	  
    	 
    
       });
       
       $('#all').click( function() {                
           $('.tree li').each(function(){
               $(this).toggleClass('active');
               
               $(this).children('ul').slideToggle('fast');
           });
       });     
}

   
   function fetchGroupHeadList(regionValue){
       var strLI, strULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('region', regionValue);
       $.ajax({
    	   type: "POST",
           url : $stateParams.tenantid+"/app/territory/getTerritoryHead",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.groupHeadList = datas.chartList;;
               $.each($scope.groupHeadList, function() {
                   strLI+='<li class=\'parent\' id='+this.headName+' ><a  style="color: black;" >'+this.headName+'</a>';
                   var subgrpData=fetchTerritoryLocation(this.headCode);
                   strLI+=subgrpData.replace('undefined', '')+'</li>';
               });              
            }
          
       });
       var strULend='</ul>';
       var strGrpHeadULEle=strULstart+strLI+strULend;
         
   
   return strGrpHeadULEle;
}
   
   function fetchTerritoryLocation(territoryHead){
       var strLocLI, strLocULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryHead', territoryHead);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getlocationTerrHead",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.terrLocation = datas.chartList;
               $.each($scope.terrLocation, function() {
            	   strLocLI+='<li class=\'parent\' id='+this.locationCode+' ><a  style="color: black;" >'+this.locationCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchSubGroupHeadData(this.locationCode);                    
                   strLocLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strLocULend='</ul>';
       var strLocULele=strLocULstart+strLocLI+strLocULend;
       
       return strLocULele;
   }
   
   
   function fetchSubGroupHeadData(locationcode){
       var strSgLI, strSgULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('locationcode', locationcode);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getTerritoryCodeBaseLoc",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.subGroupHeadList = datas.chartList;
               $scope.acctList=$scope.acctList.concat(datas.chartList);
               console.log($scope.acctList);
               $.each($scope.subGroupHeadList, function() {
            	   strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a  style="color: black;" >'+this.territoryCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchAccountHeadData(this.territoryCode);                    
                   strSgLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strSgULend='</ul>';
       var strSubGrpULele=strSgULstart+strSgLI+strSgULend;
       
       return strSubGrpULele;
   }
 
   function fetchAccountHeadData(territoryCode){
       var strAccLi, strAccULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryCode', territoryCode);
       $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.accountHeadList = datas.chartList;
               $.each($scope.accountHeadList, function() {
				   count++;
				   count1++;
                   //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                   strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a  style="color: black;" >'+this.salesName+'</a>';
                   var salesHeadStr=customerData(this.salesCode);                    
                   strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                   
               });                  
            }
          
       });
       
       var strAccULend='</ul>';
       var s=strAccULstart+strAccLi+strAccULend;
       
       return s;
   }
   
     function customerData(salesPerson){
    	 var conditionHead = '';
  	   var conditionBody = '';
  	 var dry20grand = 0;
     var dry40grand = 0;
     var reefergrand = 0;
     var tuesgrand = 0;
     var blcountgrand = 0;
      $scope.grandd20=0;
      $scope.grandd40=0;
      $scope.grandfeerer=0;
      $scope.grandtues=0;
      $scope.grandblcount=0;
  	      if($scope.type == "Import"){
  	    	$scope.flag = true;
  	          conditionHead ='<th   colspan = "1" style="width: 5%;">DO</th>'
  	      }else if($scope.type == "Export"){
  	          conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
  	      }else if ($scope.type == "Cross Trade"){   
               conditionHead = '<th   colspan = "1" style="width: 5%;">BL</th>';
            }
         else {
        conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
  	
         }
  	
       var cusAccLi, cusULstart='<ul><table id="headtableregion'+count+'" style="border:1px solid black;"> <thead><tr><th colspan = "1"  style="width: 5%;">S.NO</th><th colspan = "2" style="width: 30%;">CUSTOMER</th><th colspan = "1" style="width: 5%;">Dry 20 units</th><th colspan = "1" style="width: 5%;">Dry 40 units</th><th   colspan = "1" style="width: 5%;">RF 40 units</th><th   colspan = "1" style="width: 5%;">TEU</th>'+conditionHead+'</tr></thead></table>';
       var frmData=new FormData();        
       frmData.append('salesPerson', salesPerson);
       frmData.append('year', $scope.year);
       frmData.append('month', $scope.month);
       frmData.append('region', $scope.region[0]);
       frmData.append('type', $scope.type);
         $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getSalesPersonReg",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
                var index = 0;
               $scope.accountHeadList = datas.chartList;
               $.each($scope.accountHeadList, function() {
                   index++;
                   
        if (this.customerName == 'Total'){
 	   	 var calend = '';
 		  index = '';
 		  
 		 dry20grand = this.dry20
         dry40grand = this.dry40
         reefergrand = this.reefer
         tuesgrand = this.teus
         blcountgrand = this.blcount
         
         $scope.d20grandtotal.push(dry20grand);
         $scope.d40grandtotal.push(dry40grand);
         $scope.feerergrandtotal.push(reefergrand);
         $scope.tuesgrandtotal.push(tuesgrand);
         $scope.blcountgrandtotal.push(blcountgrand);
         
         for(let i=0;i<$scope.d20grandtotal.length;i++){
        	 $scope.grandd20  += $scope.d20grandtotal[i];
        	 }
         
         for(let i=0;i<$scope.d40grandtotal.length;i++){
        	 $scope.grandd40  += $scope.d40grandtotal[i];
        	 }
         
         for(let i=0;i<$scope.feerergrandtotal.length;i++){
        	 $scope.grandfeerer  += $scope.feerergrandtotal[i];
        	 }
         
         for(let i=0;i<$scope.tuesgrandtotal.length;i++){
        	 $scope.grandtues  += $scope.tuesgrandtotal[i];
        	 }
         
         for(let i=0;i<$scope.blcountgrandtotal.length;i++){
        	 $scope.grandblcount  += $scope.blcountgrandtotal[i];
        	 }
             $scope.d20.push($scope.grandd20);
             $scope.d40.push($scope.grandd40);
             $scope.feerer.push($scope.grandfeerer);
             $scope.tues.push($scope.grandtues);
             $scope.blcount.push($scope.grandblcount);
	      }
	     else {
	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
	    	
       	}
	 
           cusAccLi+='<tbody><tr><td style="width: 5%; color: black;text-align: center;">'+index+'</td><td style="width: 30%; color: black;   text-align: left;"><li class=\'child\'  style = "list-style-type: none; margin: 0;padding: 0;"  id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a>'+calend+'</td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td><td style="  width: 5%;color: black;">'+this.blcount+'</td></tr></tbody></li>';
            	  
               });                  
            }
          
       });
       
        if($scope.accountHeadList.length==0){
		   
		   cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	   }
	   
       var cusAccLitemp = '<table  id="dettableregion'+count1+'" style="border:2px solid black;">';
       var cusAccULend='</table> </ul>';
       var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;
       
       return str;
   }
   
     $scope.d20grand = $scope.d20.at(-1)
     $scope.d40grand = $scope.d40.at(-1)
      $scope.feerergrand = $scope.feerer.at(-1)
       $scope.tuesgrand = $scope.tues.at(-1)
        $scope.blcountgrand = $scope.blcount.at(-1)
        
        //outlook
        //Outlook
        function loadAcctHeadDataNewOutlook(regionValue){
   	   var grpHeadVal = '<ul> <li class=\'parent\' id='+$scope.terrCode+' ><a style="color: black;>'+$scope.terrCode+'</a></li>';
    	   
   	   grpHeadVal+=fetchGroupHeadListOutlook(regionValue.trim());
         var str=grpHeadVal.replace('undefined', '');
        
        $('.tree1').append(str);
        $('.tree1 li').each(function() {
            if($(this).children('ul') ) {
                $(this).addClass('parent');
            }
        });

        $('.tree1 li.parent > a').click( function( ) {
            $(this).parent().toggleClass( 'active' );
            $(this).parent().children( 'ul' ).slideToggle( 'fast' );
        });
        
        $('.tree1 li.child> a').click( function() {
     	   
     	   $scope.custCode = this.parentNode.id;
     	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
          window.open(url);
     
        });
        
        $('.child1').click( function() {
     	   $scope.salesId = this.parentNode.id.replace("<span","");
     	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

   				$scope.customCustomerList = data.commonUtilityBean;
   				for(var i=0;i<data.commonUtilityBean.length;i++){
   					if(data.commonUtilityBean[i].id == $scope.salesId){
   						
   						$scope.custCode = data.commonUtilityBean[i].text;
   					}
   				}
   				 ngDialog
          				.open({
          					scope : $scope,
          					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
          					controller : $controller(
          							'salescanlendarCtrl',
          							{
          								$scope:$scope,
          								$stateParams:$stateParams,
          								toaster:toaster,
          								$rootScope:$rootScope,
          								$http:$http, 
          								$location:$location,
          								ngDialog:ngDialog, 
          								logger:logger, 
          								$controller:$controller,
          								utilsService:utilsService,
          								$state:$state,
          								sharedProperties:sharedProperties,
          								$filter:$filter,
          								$window:$window,
          								validationService:validationService,
          								
          							}),
          					className : 'ngdialog-theme-plain',
          					showClose : false,
          					showClose : false,
          					closeByDocument : false,
          					closeByEscape : false,

          				});
          	

   			});
     	  
     	 
     
        });
        
        // Contact mode
        
        $('.child2').click( function() {
     	   $scope.customerCode = this.id.replace("<span","");
     	 
     	  
     	  ngDialog
   			.open({
   				scope : $scope,
   				template : '/views/master/territory/customerMettingDetails.jsp',
   				controller : $controller(
   						'customerDetailsCtrl',
   						{
   							$scope:$scope,
   							$stateParams:$stateParams,
   							toaster:toaster,
   							$rootScope:$rootScope,
   							$http:$http, 
   							$location:$location,
   							ngDialog:ngDialog, 
   							logger:logger, 
   							$controller:$controller,
   							utilsService:utilsService,
   							$state:$state,
   							sharedProperties:sharedProperties,
   							$filter:$filter,
   							$window:$window,
   							validationService:validationService,
   							
   						}),
   				className : 'ngdialog-theme-plain',
   				showClose : false,
   				showClose : false,
   				closeByDocument : false,
   				closeByEscape : false,

   			});
     	  
     	 
     
        });
        
        $('#all').click( function() {                
            $('.tree1 li').each(function(){
                $(this).toggleClass('active');
                
                $(this).children('ul').slideToggle('fast');
            });
        });     
   }
     
     function fetchGroupHeadListOutlook(regionValue){
         var strLI, strULstart='<ul>';
         var frmData=new FormData();        
         frmData.append('region', regionValue);
         $.ajax({
      	   type: "POST",
             url : $stateParams.tenantid+"/app/territory/getTerritoryHead",
             data : frmData,
             async: false,
             contentType: false,
             processData: false,
             success : function(datas) {
                 
                 $scope.groupHeadList = datas.chartList;;
                 $.each($scope.groupHeadList, function() {
                     strLI+='<li class=\'parent\' id='+this.headName+' ><a  style="color: black;" >'+this.headName+'</a>';
                     var subgrpData=fetchTerritoryLocationOutlook(this.headCode);
                     strLI+=subgrpData.replace('undefined', '')+'</li>';
                 });              
              }
            
         });
         var strULend='</ul>';
         var strGrpHeadULEle=strULstart+strLI+strULend;
           
     
     return strGrpHeadULEle;
  }
     
     function fetchTerritoryLocationOutlook(territoryHead){
         var strLocLI, strLocULstart='<ul>';
         var frmData=new FormData();        
         frmData.append('territoryHead', territoryHead);
         frmData.append('propCode',$scope.propCode);
         $.ajax({
             type: "POST",
             url: $stateParams.tenantid+"/app/territory/getlocationTerrHead",
             data: frmData,
             async: false,
             contentType: false,
             processData: false,
             success: function(datas) {                
                 $scope.terrLocation = datas.chartList;
                 $.each($scope.terrLocation, function() {
              	   strLocLI+='<li class=\'parent\' id='+this.locationCode+' ><a  style="color: black;" >'+this.locationCode+'</a>';
                    // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                     
                     var acctHeadStr=fetchSubGroupHeadDataOutlook(this.locationCode);                    
                     strLocLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                             
                 });                  
              }           
         });
         
         var strLocULend='</ul>';
         var strLocULele=strLocULstart+strLocLI+strLocULend;
         
         return strLocULele;
     }
     
     
     function fetchSubGroupHeadDataOutlook(locationcode){
         var strAccLi, strAccULstart='<ul>';
         var frmData=new FormData();        
         frmData.append('locationcode', locationcode);
         frmData.append('propCode',$scope.propCode);
         $.ajax({
             type : "POST",
             url : 	$stateParams.tenantid+"/app/territory/getTerritoryCodeBaseLoc",
             data : frmData,
             async: false,
             contentType: false,
             processData: false,
             success : function(datas) {
                 
                 $scope.accountHeadList = datas.chartList;
                 $.each($scope.accountHeadList, function() {
                     //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                     strAccLi+='<li class=\'parent\' id='+this.territoryCode+' ><a  style="color: black;" >'+this.territoryCode+'</a>';
                     var tericode=fetchSalesDataOutlook(this.territoryCode);                    
                     strAccLi+=tericode.replace('undefined', '')+'</li>'; 
                     
                 });                  
              }
            
         });
         
         var strAccULend='</ul>';
         var s=strAccULstart+strAccLi+strAccULend;
         
         return s;
     }

       
       function fetchSalesDataOutlook(territoryCode){
           var strAccLi, strAccULstart='<ul>';
           var frmData=new FormData();        
           frmData.append('territoryCode', territoryCode);
           $.ajax({
               type : "POST",
               url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
               data : frmData,
               async: false,
               contentType: false,
               processData: false,
               success : function(datas) {
                   
                   $scope.accountHeadList = datas.chartList;
                   $.each($scope.accountHeadList, function() {
					   countOutlook++;
				       count1Outlook++;
                       //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                       strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a  style="color: black;" >'+this.salesName+'</a>';
                       var salesHeadStr=customerDataOutlook(this.salesCode);                    
                       strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                       
                   });                  
                }
              
           });
           
           var strAccULend='</ul>';
           var s=strAccULstart+strAccLi+strAccULend;
           
           return s;
       }
       
       //getSalesPersonReg
       

       function customerDataOutlook(salesPerson){
     	 // var conditionHead = '';
     	   //var conditionBody = '';
       	var d20grandout = 0;
            var dry40grandout = 0;
            var reefergrandout = 0;
            var tuesgrandout = 0;
          
            var vard20grand = 0;
            var vard40grand = 0;
            var varr40grand = 0;
            var varteusgrand = 0;
                     
             $scope.grandd20out = 0;
             $scope.grandd40out = 0;
             $scope.grandfeererout = 0;
             $scope.grandtuesout = 0;          
            
              
              $scope.grandvard20 = 0;
              $scope.grandvard40 = 0;
              $scope.grandvarr40 = 0;
              $scope.grandvarteus = 0;
             
     
     	    var cusAccLi, cusULstart='<ul><table  id="headtableregionOutLook'+countOutlook+'" style="border:1px solid black;"> <thead><tr><th style="width: 5%; color: black;text-align: center;"></th><th style="width: 35%; color: black;   text-align: left;"></th><th style="color: black;width: 20%;" colspan="4">ACTUALS</th><th style="color: black;background-color:bisque;width: 20%;" colspan="4">OUTLOOK</th><th style="color: black;background-color:lavender;width: 20%;" colspan="4">VARIANCE</th></tr><tr><th style="width: 5%;">S.NO</th><th style="width: 35%;">CUSTOMER</th><th style="width: 5%;">Actual D20</th><th style="width: 5%;">Actual D40</th><th  style="width: 5%;">Actual R40</th><th  style="width: 5%;">Actual Teus</th><th style="width: 5%;background-color:bisque;">Outlook D20</th><th style="width: 5%;background-color:bisque;">Outlook D40</th><th   style="width: 5%;background-color:bisque;">Outlook R40</th><th  style="width: 5%;background-color:bisque;">Outlook Teus</th><th  style="width: 5%;background-color:lavender;">Variance D20</th><th  style="width: 5%;background-color:lavender;">Variance D40</th><th  style="width: 5%;background-color:lavender;">Variance R40</th><th   style="width: 5%;background-color:lavender;">Variance Teus</th></tr></thead></table>';
            var frmData=new FormData();        
            frmData.append('salesPerson', salesPerson);
            frmData.append('year', $scope.year);
            frmData.append('month', $scope.month);
            frmData.append('region', $scope.region[0]);
            frmData.append('type', $scope.type);      
              $.ajax({
                type : "POST",
                url : 	$stateParams.tenantid+"/app/territory/getSalesPersonReg",
                data : frmData,
                async: false,
                contentType: false,
                processData: false,
                success : function(datas) {
                    $scope.accountHeadList = datas.chartList;
                    var index = 0;
                    $.each($scope.accountHeadList, function() {
                    index++;
     	
     	if (this.customerName == 'Total'){
      	   	 var calend = '';
      		  index = '';
      		d20grandout = this.dry20out
      		dry40grandout = this.dry40out
      		reefergrandout = this.reeferout
      		tuesgrandout = this.teusout
      		
      	 
       // blcountgrand = this.blcount
        
        vard20grand = this.vard20
        vard40grand = this.vard40
        varr40grand = this.varr40
        varteusgrand = this.varteus
        
        
        
        
      //  $scope.blcountgrandtotal.push(blcountgrand);
       
        
        
       
            //$scope.blcount.push($scope.grandblcount);
     	
                       
              $scope.d20grandtotalout.push(d20grandout);
              $scope.d40grandtotalout.push(dry40grandout);
              $scope.feerergrandtotalout.push(reefergrandout);
              $scope.tuesgrandtotalout.push(tuesgrandout);
              
              $scope.vard20grandtotal.push(vard20grand);
              $scope.vard40grandtotal.push(vard40grand);
              $scope.varr40grandtotal.push(varr40grand);
              $scope.varteusgrandtotal.push(varteusgrand);
              
              for(let i=0;i<$scope.vard20grandtotal.length;i++){
               	 $scope.grandvard20  += $scope.vard20grandtotal[i];
               	 }
              
              for(let i=0;i<$scope.vard40grandtotal.length;i++){
                	 $scope.grandvard40  += $scope.vard40grandtotal[i];
                	 }
              
              for(let i=0;i<$scope.varr40grandtotal.length;i++){
                	 $scope.grandvarr40  += $scope.varr40grandtotal[i];
                	 }
              
              for(let i=0;i<$scope.varteusgrandtotal.length;i++){
                	 $scope.grandvarteus  += $scope.varteusgrandtotal[i];
                	 }
              
              for(let i=0;i<$scope.d20grandtotalout.length;i++){
             	 $scope.grandd20out  += $scope.d20grandtotalout[i];
             	 }
              
              for(let i=0;i<$scope.d40grandtotalout.length;i++){
             	 $scope.grandd40out  += $scope.d40grandtotalout[i];
             	 }
              
              for(let i=0;i<$scope.feerergrandtotalout.length;i++){
             	 $scope.grandfeererout  += $scope.feerergrandtotalout[i];
             	 }
              
              for(let i=0;i<$scope.tuesgrandtotalout.length;i++){
             	 $scope.grandtuesout += $scope.tuesgrandtotalout[i];
             	 }
              
             /* for(let i=0;i<$scope.blcountgrandtotal.length;i++){
             	 $scope.grandblcount  += $scope.blcountgrandtotal[i];
             	 }*/
                  $scope.d20out.push($scope.grandd20out);
                  $scope.d40out.push($scope.grandd40out);
                  $scope.feererout.push($scope.grandfeererout);
                  $scope.tuesout.push($scope.grandtuesout);
                  $scope.vard20.push($scope.grandvard20);
                  $scope.vard40.push($scope.grandvard40);
                  $scope.varr40.push($scope.grandvarr40);
                  $scope.varteus.push($scope.grandvarteus);
                 // $scope.blcount.push($scope.grandblcount);
     	      }
     	     else {
     	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
     	    	
            	}
     	     cusAccLi+='<tbody><tr><td style="width: 5%; color: black;text-align: center;">'+index+'</td> <td style="width: 35%; color: black;   text-align: left;"><li class=\'child\' style = "list-style-type: none; margin: 0;padding: 0;"  id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a> '+calend+' </td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.dry20out+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.dry40out+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.reeferout+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.teusout+'</td><td style="    width: 5%;color: black;background-color:lavender;">'+this.vard20+'</td><td style="    width: 5%;color: black;background-color:lavender;">'+this.vard40+'</td><td style="    width: 5%;color: black;background-color:lavender;">'+this.varr40+'</td><td style="    width: 5%;color: black;background-color:lavender;">'+this.varteus+'</td></tr></tbody>';
                 	  
                    });                  
                 }
               
            });
            
             if($scope.accountHeadList.length==0){
		   
		              cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	          }
	   
            var cusAccLitemp = '<table  id="dettableregionOutLook'+count1Outlook+'" style="border:2px solid black;">';
            var cusAccULend='</table></ul>';
            var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;
            
            return str;
        }
       $scope.d20grandout = $scope.d20out.at(-1)
       $scope.d40grandout = $scope.d40out.at(-1)
        $scope.feerergrandout = $scope.feererout.at(-1)
         $scope.tuesgrandout = $scope.tuesout.at(-1)
       
        //$scope.blcountgrand = $scope.blcount.at(-1)       
        $scope.vard20grand = $scope.vard20.at(-1);
        $scope.vard40grand = $scope.vard40.at(-1);
        $scope.varr40grand = $scope.varr40.at(-1);
        $scope.varteusgrand = $scope.varteus.at(-1);


//Inactive Customer
function loadAcctHeadDataNewInactiveCust(regionValue){
	   var grpHeadVal ='<ul> <li class=\'parent\' id='+$scope.region[1].toUpperCase()+' ><a  style="color: black;" >'+$scope.region[1].toUpperCase()+'</a></li>';
	      grpHeadVal+=fetchGroupHeadListInactiveCust(regionValue.trim());
       
       var str=grpHeadVal.replace('undefined', '');
       
       $('.tree2').append(str);
       $('.tree2 li').each(function() {
           if($(this).children('ul') ) {
               $(this).addClass('parent');
           }
       });

       $('.tree2 li.parent > a').click( function( ) {
           $(this).parent().toggleClass( 'active' );
           $(this).parent().children( 'ul' ).slideToggle( 'fast' );
       });
       
       $('.tree2 li.child> a').click( function() {
    	   
    	   $scope.custCode = this.parentNode.id;
    	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
         window.open(url);
    
       });
       
       $('.child1').click( function() {
    	   $scope.salesId = this.parentNode.id.replace("<span","");
    	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
         				.open({
         					scope : $scope,
         					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
         					controller : $controller(
         							'salescanlendarCtrl',
         							{
         								$scope:$scope,
         								$stateParams:$stateParams,
         								toaster:toaster,
         								$rootScope:$rootScope,
         								$http:$http, 
         								$location:$location,
         								ngDialog:ngDialog, 
         								logger:logger, 
         								$controller:$controller,
         								utilsService:utilsService,
         								$state:$state,
         								sharedProperties:sharedProperties,
         								$filter:$filter,
         								$window:$window,
         								validationService:validationService,
         								
         							}),
         					className : 'ngdialog-theme-plain',
         					showClose : false,
         					showClose : false,
         					closeByDocument : false,
         					closeByEscape : false,

         				});
         	

			});
    	  
    	 
    
       });
       
       // Contact mode
       
       $('.child2').click( function() {
    	   $scope.customerCode = this.id.replace("<span","");
    	 
    	  
    	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
    	  
    	 
    
       });
       
       $('#all').click( function() {                
           $('.tree2 li').each(function(){
               $(this).toggleClass('active');
               
               $(this).children('ul').slideToggle('fast');
           });
       });     
}

   
   function fetchGroupHeadListInactiveCust(regionValue){
       var strLI, strULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('region', regionValue);
       $.ajax({
    	   type: "POST",
           url : $stateParams.tenantid+"/app/territory/getTerritoryHead",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.groupHeadList = datas.chartList;;
               $.each($scope.groupHeadList, function() {
                   strLI+='<li class=\'parent\' id='+this.headName+' ><a  style="color: black;" >'+this.headName+'</a>';
                   var subgrpData=fetchTerritoryLocationInactiveCust(this.headCode);
                   strLI+=subgrpData.replace('undefined', '')+'</li>';
               });              
            }
          
       });
       var strULend='</ul>';
       var strGrpHeadULEle=strULstart+strLI+strULend;
         
   
   return strGrpHeadULEle;
}
   
   function fetchTerritoryLocationInactiveCust(territoryHead){
       var strLocLI, strLocULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryHead', territoryHead);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getlocationTerrHead",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.terrLocation = datas.chartList;
               $.each($scope.terrLocation, function() {
            	   strLocLI+='<li class=\'parent\' id='+this.locationCode+' ><a  style="color: black;" >'+this.locationCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchSubGroupHeadDataInactiveCust(this.locationCode);                    
                   strLocLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strLocULend='</ul>';
       var strLocULele=strLocULstart+strLocLI+strLocULend;
       
       return strLocULele;
   }
   
   
   function fetchSubGroupHeadDataInactiveCust(locationcode){
       var strSgLI, strSgULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('locationcode', locationcode);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getTerritoryCodeBaseLoc",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.subGroupHeadList = datas.chartList;
               $scope.acctList=$scope.acctList.concat(datas.chartList);
               console.log($scope.acctList);
               $.each($scope.subGroupHeadList, function() {
            	   strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a  style="color: black;" >'+this.territoryCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchAccountHeadDataInactiveCust(this.territoryCode);                    
                   strSgLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strSgULend='</ul>';
       var strSubGrpULele=strSgULstart+strSgLI+strSgULend;
       
       return strSubGrpULele;
   }
 
   function fetchAccountHeadDataInactiveCust(territoryCode){
       var strAccLi, strAccULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryCode', territoryCode);
       $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.accountHeadList = datas.chartList;
               $.each($scope.accountHeadList, function() {
				   count++;
				   count1++;
                   //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                   strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a  style="color: black;" >'+this.salesName+'</a>';
                   var salesHeadStr=customerDataInactiveCust(this.salesCode);                    
                   strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                   
               });                  
            }
          
       });
       
       var strAccULend='</ul>';
       var s=strAccULstart+strAccLi+strAccULend;
       
       return s;
   }
   
     function customerDataInactiveCust(salesPerson){
    	 var conditionHead = '';
  	   var conditionBody = '';
  	 
  	 var dry20grandCust = 0;
     var dry40grandCust = 0;
     var reefergrandCust = 0;
     var tuesgrandCust = 0;
     var blcountgrandCust = 0;
      
      $scope.grandd20Cust=0;
      $scope.grandd40Cust=0;
      $scope.grandfeererCust=0;
      $scope.grandtuesCust=0;
      $scope.grandblcountCust=0;
      
  	      if($scope.type == "Import"){
  	    	$scope.flag = true;
  	          conditionHead ='<th   colspan = "1" style="width: 5%;">DO</th>'
  	      }else if($scope.type == "Export"){
  	          conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
  	      }else if ($scope.type == "Cross Trade"){   
               conditionHead = '<th   colspan = "1" style="width: 5%;">BL</th>';
            }
         else {
        conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
  	
         }
  	
       var cusAccLi, cusULstart='<ul><table id="headtableregionInactiveCust'+count+'" style="border:1px solid black;"> <thead><tr><th colspan = "1"  style="width: 5%;">S.NO</th><th colspan = "2" style="width: 30%;">CUSTOMER</th><th colspan = "1" style="width: 5%;">Dry 20 units</th><th colspan = "1" style="width: 5%;">Dry 40 units</th><th   colspan = "1" style="width: 5%;">RF 40 units</th><th   colspan = "1" style="width: 5%;">TEU</th>'+conditionHead+'</tr></thead></table>';
       var frmData=new FormData();        
       frmData.append('salesPerson', salesPerson);
       frmData.append('year', $scope.year);
       frmData.append('month', $scope.month);
       frmData.append('region', $scope.region[0]);
       frmData.append('type', $scope.type);
         $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getSalesPersonRegInactiveCust",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
                var index = 0;
               $scope.accountHeadList = datas.chartList;
               $.each($scope.accountHeadList, function() {
                   index++;
                   
        if (this.customerName == 'Total'){
 	   	 var calend = '';
 		  index = '';
 		  
 		 dry20grandCust = this.dry20
         dry40grandCust = this.dry40
         reefergrandCust = this.reefer
         tuesgrandCust = this.teus
         blcountgrandCust = this.blcount
         
         $scope.d20grandtotalCust.push(dry20grandCust);
         $scope.d40grandtotalCust.push(dry40grandCust);
         $scope.feerergrandtotalCust.push(reefergrandCust);
         $scope.tuesgrandtotalCust.push(tuesgrandCust);
         $scope.blcountgrandtotalCust.push(blcountgrandCust);
         
         for(let i=0;i<$scope.d20grandtotalCust.length;i++){
        	 $scope.grandd20Cust  += $scope.d20grandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.d40grandtotalCust.length;i++){
        	 $scope.grandd40Cust  += $scope.d40grandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.feerergrandtotalCust.length;i++){
        	 $scope.grandfeererCust  += $scope.feerergrandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.tuesgrandtotalCust.length;i++){
        	 $scope.grandtuesCust  += $scope.tuesgrandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.blcountgrandtotalCust.length;i++){
        	 $scope.grandblcountCust  += $scope.blcountgrandtotalCust[i];
        	 }
             $scope.d20Cust.push($scope.grandd20Cust);
             $scope.d40Cust.push($scope.grandd40Cust);
             $scope.reeferCust.push($scope.grandfeererCust);
             $scope.tuesCust.push($scope.grandtuesCust);
             $scope.blcountCust.push($scope.grandblcountCust);
	      }
	     else {
	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
	    	
       	}
	 
           cusAccLi+='<tbody><tr><td style="width: 5%; color: black;text-align: center;">'+index+'</td><td style="width: 30%; color: black;   text-align: left;"><li class=\'child\'  style = "list-style-type: none; margin: 0;padding: 0;"  id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a>'+calend+'</td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td><td style="  width: 5%;color: black;">'+this.blcount+'</td></tr></tbody></li>';
            	  
               });                  
            }
          
       });
       
        if($scope.accountHeadList.length==0){
		   
		   cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	   }
	   
       var cusAccLitemp = '<table  id="dettableregionInactiveCust'+count1+'" style="border:2px solid black;">';
       var cusAccULend='</table> </ul>';
       var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;
       
       return str;
   }
   
     $scope.d20grandCust = $scope.d20Cust.at(-1)
     $scope.d40grandCust = $scope.d40Cust.at(-1)
      $scope.reefergrandCust = $scope.reeferCust.at(-1)
       $scope.tuesgrandCust = $scope.tuesCust.at(-1)
        $scope.blcountgrandCust = $scope.blcountCust.at(-1)
        
        
  $scope.exportExcel = function(){
 	$scope.regionExcel.regionFlag = true;
 	$scope.regionExcel.sizeType = $scope.territory.sizeType ;
 	
   	   	 $http.post('app/territory/ExportExcel', $scope.regionExcel).success(function(response) {
   	                if(response){
  	                    
  	                    $("#terriEx").bind('click', function() {
  	                    });
  	                    $('#terriEx').simulateClick('click');
  	                    logger.logSuccess("Exported successfully!");
  	                }else{
  	                    logger.logError("Failed to export");
  	                }
  	                
  	            }).error(function(response) {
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
 
      

 $scope.cancel = function (){
	 $state.go("app.crm.territory.territoryList");
 }


});


app.controller('territoryCodeCtrl', function($scope,$stateParams,toaster, $rootScope, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,
		validationService,$controller,$filter) {

    $scope.offsetCount = 0;
   $scope.limitCount = 1000;
   $scope.rowCollection = [];
   $scope.displayedCollection = [];
   $scope.itemsByPage = 150;
   $scope.numPages=0                        
   
   $scope.terrCode = $location.search().territorycode;
   //$scope.headValue = toUpperCase
     $scope.month = $location.search().month;
   $scope.year = $location.search().year;
   $scope.type = $location.search().type;
   $scope.propCode = $location.search().propCode;
   
   $scope.groupHeadList=[];
   $scope.subGroupHeadList=[];
   $scope.accountHeadList=[];
   $scope.strGrpHeadList='';
   $scope.strSubGrpHeadList='';
   $scope.filePath='';
   $scope.d20grandtotal = [];
   $scope.d40grandtotal = [];
   $scope.feerergrandtotal = [];
   $scope.tuesgrandtotal = [];
   
   $scope.d20grandtotalout = [];
   $scope.d40grandtotalout = [];
   $scope.feerergrandtotalout = [];
   $scope.tuesgrandtotalout = [];
   $scope.vard20grandtotal = [];
   $scope.vard40grandtotal = [];
   $scope.varr40grandtotal = [];
   $scope.varteusgrandtotal = [];
   
   $scope.blcountgrandtotal = [];
   $scope.d20 = [];
   $scope.d40 = [];
   $scope.feerer = [];
   $scope.tues = [];
   
   $scope.d20out = [];
   $scope.d40out = [];
   $scope.feererout = [];
   $scope.tuesout = [];
   $scope.vard20 = [];
   $scope.vard40 = [];
   $scope.varr40 = [];
   $scope.varteus = [];
   
   $scope.blcount = [];
   $scope.flag = false;
  
   $scope.d20grandtotalCust = [];
   $scope.d40grandtotalCust = [];
   $scope.feerergrandtotalCust = [];
   $scope.tuesgrandtotalCust = [];  
   $scope.blcountgrandtotalCust = [];
	   
   $scope.d20Cust = [];
   $scope.d40Cust = [];
   $scope.reeferCust = [];
   $scope.tuesCust = [];  
   $scope.blcountCust = [];

   $scope.territoryExcel = {
	
 	territoryCode :$scope.terrCode,
	month: $scope.month ,
	year: $scope.year,
    terriFlag: '',
    type : $scope.type,
  }
   
    if(localStorage.getItem('territoryObj')!=null && localStorage.getItem('territoryObj')!=undefined){
		$scope.territoryObj = JSON.parse(localStorage.getItem('territoryObj'));
		
		$scope.region1 =  "Region: "+$scope.territoryObj.region;
		$scope.country1 = "Country: "+$scope.territoryObj.country;
		$scope.territoryCode1 = "Territory Code: "+  $scope.terrCode;
		$scope.year1 = "Year: "+$scope.year;
		$scope.month1 = "Month: "+ $scope.month;
		$scope.type1 = "Type: "+$scope.type;
		
	}
   
    
   $scope.territory={
		sizeType:'',
		activeCust:'Y'
		}
   $scope.sizeTypeList = [ {
	      id : 'Dry',
	      text : 'Dry'
	   }, {
	      id : 'Reefer',
	      text : 'Reefer'
	   }, {
	      id : 'All',
	      text : 'All'
	   },];
	   
   var salesHeadStr = '';
  
   $scope.typeFlag='All';          
	$scope.$watch('territory.sizeType', function(newValue, oldValue) {
		if(newValue!='' && newValue!=null && newValue!=undefined){
		  $scope.typeFlag=newValue;
		  
		   var table = document.getElementById('headtable');
		   var detail = document.getElementById('dettable');
		   var tableoutlook = document.getElementById('headtableOutLook');
		   var detailOutLook = document.getElementById('dettableOutLook');
		   
		   $scope.tuesgrand=0;
		   $scope.tuesgrandout=0;
		   $scope.varteusgrand=0;
		   
		 if($scope.typeFlag == "Dry"){
			 
		//ACTUALS
			var row = '';
		    var row1 = '';
		    
			 for(var i=0;i<table.rows.length; i++){
				 row  = table.rows[i];
				 
				 row.cells[4].style.display = 'none';
				 
				 row.cells[2].style.display = 'table-cell';
				 row.cells[3].style.display = 'table-cell';
			 }
			 
			  var index =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  
				 row1  = detail.rows[i];
				 row1.style.display = '';
				 
				 if(parseInt(row1.cells[2].innerText) > 0 || parseInt(row1.cells[3].innerText) > 0){
				 
				    index++;
				    if(row1.cells[1].innerText !='Total'){
					   row1.cells[0].innerText =index;	
					}else{
					   row1.cells[0].innerText ="";
					}
				   
				    row1.cells[5].innerText = (parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2)+"";
				    if(row1.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2);
				    }
				    row1.cells[4].style.display = 'none';
				    row1.cells[2].style.display = 'table-cell';
				    row1.cells[3].style.display = 'table-cell';
				   
				}else{
				   row1.style.display = 'none';
				}
			 }
			 
			//OUTLOOK 
			 for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 var rowhdr2  = tableoutlook.rows[0];
				 
				
				 rowhdr2.cells[2].setAttribute("colspan", 3);
				 rowhdr2.cells[3].setAttribute("colspan", 3);
				 rowhdr2.cells[4].setAttribute("colspan", 3);
				 
				 row2.cells[2].style.display = 'table-cell';
				 row2.cells[3].style.display = 'table-cell';
				 row2.cells[4].style.display = 'none';
				 
				 row2.cells[6].style.display = 'table-cell';
				 row2.cells[7].style.display = 'table-cell';
				 row2.cells[8].style.display = 'none';
				 
				 row2.cells[10].style.display = 'table-cell';
				 row2.cells[11].style.display = 'table-cell';
				 row2.cells[12].style.display = 'none';
				 
				 //row2.cells[10].style.width  = '3.3%';
				 //row2.cells[11].style.width  = '3.4%';
				 //row2.cells[13].style.width  = '3.4%';
				  
				 
			 }
			 
			 var indexoutlook=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				  row3.style.display = '';
				  
				 if(parseInt(row3.cells[2].innerText) > 0 || parseInt(row3.cells[3].innerText) > 0){
				    indexoutlook++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				    row3.cells[5].innerText = (parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2)+"";
				    row3.cells[9].innerText = (parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2)+"";
				    row3.cells[13].innerText = (parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2)+"";
				    
				    if(row3.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2);
				     $scope.tuesgrandout +=(parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2);
				     $scope.varteusgrand +=(parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'table-cell';
				    row3.cells[3].style.display = 'table-cell';
				    row3.cells[4].style.display = 'none';
				    
				    row3.cells[6].style.display = 'table-cell';
				    row3.cells[7].style.display = 'table-cell';
				    row3.cells[8].style.display = 'none';
				    
				    row3.cells[10].style.display = 'table-cell';
				    row3.cells[11].style.display = 'table-cell';
				    row3.cells[12].style.display = 'none';
				    
				  }else{
				   row3.style.display = 'none';
				}  
				
			 }
			 
		  }else if($scope.typeFlag == "Reefer"){
			
		 //ACTUALS
			 var row = '';
		     var row1 = '';
		     
		  
			 for(var i=0;i<table.rows.length; i++){
				 row  = table.rows[i];
				 
				 row.cells[2].style.display = 'none';
				 row.cells[3].style.display = 'none';
				 
				 row.cells[4].style.display = 'table-cell';//for dry
			 }
			 
			  var index1 =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  row1  = detail.rows[i];
				  row1.style.display = '';
				  
				 if(parseInt(row1.cells[4].innerText) > 0){
				    
				    index1++;
				    if(row1.cells[1].innerText !='Total'){
					  row1.cells[0].innerText =index1;	
					}else{
					  row1.cells[0].innerText ="";
					}
					
					row1.cells[5].innerText = (parseInt(row1.cells[4].innerText)*2)+"";
					if(row1.cells[1].innerText !='Total'){
					 $scope.tuesgrand +=(parseInt(row1.cells[4].innerText)*2);
					}
					
				 	row1.cells[2].style.display = 'none';
				 	row1.cells[3].style.display = 'none';
				    row1.cells[4].style.display = 'table-cell';
				}else{
					row1.style.display = 'none';
				}
			 }  
			 
		 //OUTLOOK 
			for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				var rowhdr2  = tableoutlook.rows[0];
				 
				
				 rowhdr2.cells[2].setAttribute("colspan", 2);
				 rowhdr2.cells[3].setAttribute("colspan", 2);
				 rowhdr2.cells[4].setAttribute("colspan", 2);
				 
				 row2.cells[2].style.display = 'none';
				 row2.cells[3].style.display = 'none';
				 row2.cells[4].style.display = 'table-cell';
				 
				 row2.cells[6].style.display = 'none';
				 row2.cells[7].style.display = 'none';
				 row2.cells[8].style.display = 'table-cell';
				 
				 row2.cells[10].style.display = 'none';
				 row2.cells[11].style.display = 'none';
				 row2.cells[12].style.display = 'table-cell';
				 
				 //row2.cells[12].style.width  = '3.4%';
				 //row2.cells[13].style.width  = '3.5%';
				  
				 
			 }
			 
			 var indexoutlook1=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				 row3.style.display = '';
				  
				 if(parseInt(row1.cells[4].innerText) > 0){
				    indexoutlook1++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook1;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				    row3.cells[5].innerText = (parseInt(row3.cells[4].innerText)*2)+"";
				    row3.cells[9].innerText = (parseInt(row3.cells[8].innerText)*2)+"";
				    row3.cells[13].innerText = (parseInt(row3.cells[12].innerText)*2)+"";
				    
				    if(row3.cells[1].innerText !='Total'){
				      $scope.tuesgrand +=(parseInt(row3.cells[4].innerText)*2);
				      $scope.tuesgrandout +=(parseInt(row3.cells[8].innerText)*2);
				      $scope.varteusgrand +=(parseInt(row3.cells[12].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'none';
				    row3.cells[3].style.display = 'none';
				    row3.cells[4].style.display = 'table-cell';
				    
				    row3.cells[6].style.display = 'none';
				    row3.cells[7].style.display = 'none';
				    row3.cells[8].style.display = 'table-cell';
				    
				    row3.cells[10].style.display = 'none';
				    row3.cells[11].style.display = 'none';
				    row3.cells[12].style.display = 'table-cell';
				 } else{
					row3.style.display = 'none';
				 }
				
			 }
			
			  
			 
			 
			 
		  }else{
			  var row = '';
		      var row1 = '';
			 
			 for(var i=0;i<table.rows.length; i++){
				  row  = table.rows[i];
				 
				 row.cells[2].style.display = 'table-cell';
				 row.cells[3].style.display = 'table-cell';
				 row.cells[4].style.display = 'table-cell';
			 }
			  var index2 =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  row1  = detail.rows[i];
				    row1.style.display = '';
				    
				    index2++;
				    if(row1.cells[1].innerText !='Total'){
					  row1.cells[0].innerText =index2;	
					}else{
					  row1.cells[0].innerText ="";
					}
				    
				    row1.cells[5].innerText = (parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2 + parseInt(row1.cells[4].innerText)*2)+"";
				    if(row1.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2 + parseInt(row1.cells[4].innerText)*2);
				    }
				    row1.cells[2].style.display = 'table-cell';
				 	row1.cells[3].style.display = 'table-cell';
				    row1.cells[4].style.display = 'table-cell';
				    
				    //row1.style.display = 'table-cell';
				
			 } 
			 
			 
			  
		 //OUTLOOK 
			for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				 var rowhdr2  = tableoutlook.rows[0];
				 
				
				 rowhdr2.cells[2].setAttribute("colspan", 4);
				 rowhdr2.cells[3].setAttribute("colspan", 4);
				 rowhdr2.cells[4].setAttribute("colspan", 4);
				 
				
				 row2.cells[2].style.display = 'table-cell';
				 row2.cells[3].style.display = 'table-cell';
				 row2.cells[4].style.display = 'table-cell';
				 
				 row2.cells[6].style.display = 'table-cell';
				 row2.cells[7].style.display = 'table-cell';
				 row2.cells[8].style.display = 'table-cell';
				 
				 row2.cells[10].style.display = 'table-cell';
				 row2.cells[11].style.display = 'table-cell';
				 row2.cells[12].style.display = 'table-cell';
				  
				 
			 }
			 
			  var indexoutlook2=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				  row3.style.display = '';
				  
				    indexoutlook2++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook2;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				   
				   row3.cells[5].innerText = (parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2 + parseInt(row3.cells[4].innerText)*2)+"";
				   row3.cells[9].innerText = (parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2 + parseInt(row3.cells[8].innerText)*2)+"";
				   row3.cells[13].innerText = (parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2+parseInt(row3.cells[12].innerText)*2)+"";
				    
				  
				    
				    if(row3.cells[1].innerText !='Total'){
				      $scope.tuesgrand +=(parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2 + parseInt(row3.cells[4].innerText)*2);
				      $scope.tuesgrandout +=(parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2 + parseInt(row3.cells[8].innerText)*2);
				      $scope.varteusgrand +=(parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2+parseInt(row3.cells[12].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'table-cell';
				    row3.cells[3].style.display = 'table-cell';
				    row3.cells[4].style.display = 'table-cell';
				    
				    row3.cells[6].style.display = 'table-cell';
				    row3.cells[7].style.display = 'table-cell';
				    row3.cells[8].style.display = 'table-cell';
				    
				    row3.cells[10].style.display = 'table-cell';
				    row3.cells[11].style.display = 'table-cell';
				    row3.cells[12].style.display = 'table-cell';
				
			 }
			  
			  
			  
		  }
		  
		 // loadAcctHeadDataNew($scope.terrCode);
		}
	}); 
   
   
   $('document').ready(function(){
       loadAcctHeadDataNew($scope.terrCode); 
   });
   
   function loadAcctHeadDataNew(territorycode){
	   var grpHeadVal = '<ul> <li class=\'parent\' id='+$scope.terrCode+' ><a style="color: black;>'+$scope.terrCode+'</a></li>';
   	   
   	    grpHeadVal+=fetchAccountHeadData(territorycode.trim());
        var str=grpHeadVal.replace('undefined', '');
       
       $('.tree').append(str);
       $('.tree li').each(function() {
           if($(this).children('ul') ) {
               $(this).addClass('parent');
           }
       });

       $('.tree li.parent > a').click( function( ) {
           $(this).parent().toggleClass( 'active' );
           $(this).parent().children( 'ul' ).slideToggle( 'fast' );
       });
       
       $('.tree li.child> a').click( function() {
    	   
    	   $scope.custCode = this.parentNode.id;
    	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
         window.open(url);
    
       });
       
       $('.child1').click( function() {
    	   $scope.salesId = this.parentNode.id.replace("<span","");
    	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
         				.open({
         					scope : $scope,
         					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
         					controller : $controller(
         							'salescanlendarCtrl',
         							{
         								$scope:$scope,
         								$stateParams:$stateParams,
         								toaster:toaster,
         								$rootScope:$rootScope,
         								$http:$http, 
         								$location:$location,
         								ngDialog:ngDialog, 
         								logger:logger, 
         								$controller:$controller,
         								utilsService:utilsService,
         								$state:$state,
         								sharedProperties:sharedProperties,
         								$filter:$filter,
         								$window:$window,
         								validationService:validationService,
         								
         							}),
         					className : 'ngdialog-theme-plain',
         					showClose : false,
         					showClose : false,
         					closeByDocument : false,
         					closeByEscape : false,

         				});
         	

			});
    	  
    	 
    
       });
       
       // Contact mode
       
       $('.child2').click( function() {
    	   $scope.customerCode = this.id.replace("<span","");
    	 
    	  
    	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
    	  
    	 
    
       });
       
       $('#all').click( function() {                
           $('.tree li').each(function(){
               $(this).toggleClass('active');
               
               $(this).children('ul').slideToggle('fast');
           });
       });     
}
    
    
   
/*   function fetchSubGroupHeadData(territoryHead){
       var strSgLI, strSgULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryHead', territoryHead);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getTerritory",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.subGroupHeadList = datas.chartList;
               $.each($scope.subGroupHeadList, function() {
            	   strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a style="color: black;">'+this.territoryCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                  // var acctHeadStr=fetchAccountHeadData(this.territoryCode);  
                    var salesHeadStr=customerData(this.territoryCode);                    
                   strSgLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                });                  
            }           
       });
        var strSgULend='</ul>';
       var strSubGrpULele=strSgULstart+strSgLI+strSgULend;
       
       return strSubGrpULele;
   }*/
   
  
	
	 $scope.accountHeadListReefer=[];
	 $scope.accountHeadListDry=[];
    function fetchAccountHeadData(territoryCode){
       var strAccLi, strAccULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryCode', territoryCode);
       $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               $scope.accountHeadList = datas.chartList;
               
               $.each($scope.accountHeadList, function() {
                   //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                   strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a  style="color: black;" >'+this.salesName+'</a>';
                    salesHeadStr=customerData(this.salesCode);
                   strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                   
               }); 
            }
       });
       
       var strAccULend='</ul>';
       var s=strAccULstart+strAccLi+strAccULend;
       
       return s;
   }
    
  function customerData(salesPerson){
	  
	   var conditionHead = '';
	   var conditionBody = '';
	   var dry20grand = 0;
       var dry40grand = 0;
       var reefergrand = 0;
       var tuesgrand = 0;
       var blcountgrand = 0;
        $scope.grandd20=0;
        $scope.grandd40=0;
        $scope.grandfeerer=0;
        $scope.grandtues=0;
        $scope.grandblcount=0;
	      if($scope.type == "Import"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">DO</th>'
	      }else if($scope.type == "Export"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	      }else if ($scope.type == "Cross Trade"){   
             conditionHead = '<th   colspan = "1" style="width: 5%;">BL</th>';
          }
       else {
      conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	
       }
	   var cusAccLi, cusULstart='';
	   cusAccLi, cusULstart='<ul><table id="headtable" style="border:1px  black;"> <thead><tr><th colspan = "1"  style="width: 5%;">S.NO</th><th colspan = "2" style="width: 30%;">CUSTOMER</th><th colspan = "1" style="width: 5%;">Dry 20 units</th><th colspan = "1" style="width: 5%;">Dry 40 units</th><th   colspan = "1" style="width: 5%;">RF 40 units</th><th   colspan = "1" style="width: 5%;">TEU</th>'+conditionHead+'</tr></thead></table>';
      
      
       var frmData=new FormData();        
       frmData.append('salesPerson', salesPerson);
       frmData.append('year', $scope.year);
       frmData.append('month', $scope.month);
       frmData.append('territoryCode', $scope.terrCode);
       frmData.append('type',$scope.type);
       frmData.append('location',$scope.locationcode);
       
         $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getSalesPerson",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
			   $scope.accountHeadList =[];
               
               if(datas.chartList.length>0){
				$scope.accountHeadList = datas.chartList;   
			   }else{
				  logger.logError("No Records Found..!");
			   }
			   
                
                 
               var index = 0;
               var index1 = 0;
  $.each($scope.accountHeadList, function() {
	index++;
	
	if($scope.type == "Import"){
		$scope.flag = true;
        conditionBody ='<td style="  width: 5%;color: black;">'+this.blcount+'</td>'
    }else if($scope.type == "Export"){
       conditionBody ='<td style="  width: 5%;color: red;">'+this.blcount+'</td>'
    }else if ($scope.type == "Cross Trade"){   
       conditionBody = '<td style="  width: 5%;color: red;">'+this.blcount+'</td>';
    }else {
	   conditionBody=	'<td style="  width: 5%;color: black;">'+this.blcount+'</td>';
	}
	
	  if (this.customerName == 'Total'){
 	   	 var calend = '';
 		  index = '';
 		  index1 = '';
 		 dry20grand = this.dry20
         dry40grand = this.dry40
         reefergrand = this.reefer
         tuesgrand = this.teus
         blcountgrand = this.blcount
         
         $scope.d20grandtotal.push(dry20grand);
         $scope.d40grandtotal.push(dry40grand);
         $scope.feerergrandtotal.push(reefergrand);
         $scope.tuesgrandtotal.push(tuesgrand);
         $scope.blcountgrandtotal.push(blcountgrand);
         
         for(let i=0;i<$scope.d20grandtotal.length;i++){
        	 $scope.grandd20  += $scope.d20grandtotal[i];
        	 }
         
         for(let i=0;i<$scope.d40grandtotal.length;i++){
        	 $scope.grandd40  += $scope.d40grandtotal[i];
        	 }
         
         for(let i=0;i<$scope.feerergrandtotal.length;i++){
        	 $scope.grandfeerer  += $scope.feerergrandtotal[i];
        	 }
         
         for(let i=0;i<$scope.tuesgrandtotal.length;i++){
        	 $scope.grandtues  += $scope.tuesgrandtotal[i];
        	 }
         
         for(let i=0;i<$scope.blcountgrandtotal.length;i++){
        	 $scope.grandblcount  += $scope.blcountgrandtotal[i];
        	 }
             $scope.d20.push($scope.grandd20);
             $scope.d40.push($scope.grandd40);
             $scope.feerer.push($scope.grandfeerer);
             $scope.tues.push($scope.grandtues);
             $scope.blcount.push($scope.grandblcount);
	   }else {
	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
	   }
       	  
		cusAccLi+='<tbody><tr><td style="width: 5%; color: black;text-align: center;">'+index+'</td> <td style="width: 30%; color: black;   text-align: left;"><li class=\'child\' style = "list-style-type: none; margin: 0;padding: 0;"  id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a> '+calend+' </td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td>'+conditionBody+'</tr></tbody></li>';
       
       });                  
           
            }
          
       });
       var cusAccLitemp = '<table  id="dettable" style="border:2px solid black;">';
       
         if($scope.accountHeadList.length==0){
		   
		    cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	    }
	   
       var cusAccULend='</table></ul>';
       var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;
       
       return str;
   }
  $scope.d20grand = $scope.d20.at(-1)
  $scope.d40grand = $scope.d40.at(-1)
   $scope.feerergrand = $scope.feerer.at(-1)
    $scope.tuesgrand = $scope.tues.at(-1)
     $scope.blcountgrand = $scope.blcount.at(-1)
     
     
     //Outlook
     
   /*  $scope.func1 = function(){
	  loadAcctHeadDataNewOutlook($scope.terrCode);
  }*/
      $('document').ready(function(){
    	  loadAcctHeadDataNewOutlook($scope.terrCode); 
   });
     
     function loadAcctHeadDataNewOutlook(territorycode){
	   var grpHeadVal = '<ul> <li class=\'parent\' id='+$scope.terrCode+' ><a style="color: black;>'+$scope.terrCode+'</a></li>';
  	   
  	    grpHeadVal+=fetchAccountHeadDataOutlook(territorycode.trim());
       var str=grpHeadVal.replace('undefined', '');
      
      $('.tree1').append(str);
      $('.tree1 li').each(function() {
          if($(this).children('ul') ) {
              $(this).addClass('parent');
          }
      });

      $('.tree1 li.parent > a').click( function( ) {
          $(this).parent().toggleClass( 'active' );
          $(this).parent().children( 'ul' ).slideToggle( 'fast' );
      });
      
      $('.tree1 li.child> a').click( function() {
   	   
   	   $scope.custCode = this.parentNode.id;
   	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
        window.open(url);
   
      });
      
      $('.child1').click( function() {
   	   $scope.salesId = this.parentNode.id.replace("<span","");
   	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
        				.open({
        					scope : $scope,
        					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
        					controller : $controller(
        							'salescanlendarCtrl',
        							{
        								$scope:$scope,
        								$stateParams:$stateParams,
        								toaster:toaster,
        								$rootScope:$rootScope,
        								$http:$http, 
        								$location:$location,
        								ngDialog:ngDialog, 
        								logger:logger, 
        								$controller:$controller,
        								utilsService:utilsService,
        								$state:$state,
        								sharedProperties:sharedProperties,
        								$filter:$filter,
        								$window:$window,
        								validationService:validationService,
        								
        							}),
        					className : 'ngdialog-theme-plain',
        					showClose : false,
        					showClose : false,
        					closeByDocument : false,
        					closeByEscape : false,

        				});
        	

			});
   	  
   	 
   
      });
      
      // Contact mode
      
      $('.child2').click( function() {
   	   $scope.customerCode = this.id.replace("<span","");
   	 
   	  
   	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
   	  
   	 
   
      });
      
      $('#all').click( function() {                
          $('.tree1 li').each(function(){
              $(this).toggleClass('active');
              
              $(this).children('ul').slideToggle('fast');
          });
      });     
}
     
     function fetchAccountHeadDataOutlook(territoryCode){
         var strAccLi, strAccULstart='<ul>';
         var frmData=new FormData();        
         frmData.append('territoryCode', territoryCode);
         $.ajax({
             type : "POST",
             url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
             data : frmData,
             async: false,
             contentType: false,
             processData: false,
             success : function(datas) {
                 
                 $scope.accountHeadList = datas.chartList;
                 $.each($scope.accountHeadList, function() {
                     //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                     strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a  style="color: black;" >'+this.salesName+'</a>';
                     var salesHeadStr=customerDataOutlook(this.salesCode);                    
                     strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                     
                 });                  
              }
            
         });
         
         var strAccULend='</ul>';
         var s=strAccULstart+strAccLi+strAccULend;
         
         return s;
     }
      
    function customerDataOutlook(salesPerson){
  	 // var conditionHead = '';
  	   //var conditionBody = '';
    	var d20grandout = 0;
         var dry40grandout = 0;
         var reefergrandout = 0;
         var tuesgrandout = 0;
        
         var vard20grand = 0;
         var vard40grand = 0;
         var varr40grand = 0;
         var varteusgrand = 0;
                  
          $scope.grandd20out = 0;
          $scope.grandd40out = 0;
          $scope.grandfeererout = 0;
          $scope.grandtuesout = 0;          
         
          
           $scope.grandvard20 = 0;
           $scope.grandvard40 = 0;
           $scope.grandvarr40 = 0;
           $scope.grandvarteus = 0;
    
         var cusAccLi, cusULstart='<ul><table id="headtableOutLook" style="border:1px solid black;"> <thead><tr><th style="width: 4%; color: black;text-align: center;"></th><th style="width: 48%; color: black;   text-align: left;"></th><th style="color: black;width:16%;" colspan="4">ACTUALS</th><th style="color: black;background-color:bisque;width:16%;" colspan="4">OUTLOOK</th><th style="color: black;background-color:lavender;width:16%;" colspan="4">VARIANCE</th></tr><tr><th style="width: 4%;">S.NO</th><th style="width: 48%;">CUSTOMER</th><th  style="width:4%;">Actual D20</th><th  style="width:4%;">Actual D40</th><th    style="width:4%;">Actual R40</th><th    style="width:4%;">Actual Teus</th><th  style="width:4%;background-color:bisque;">Outlook D20</th><th style="width:4%;background-color:bisque;">Outlook D40</th><th   style="width:4%;background-color:bisque;">Outlook R40</th><th   style="width:4%;background-color:bisque;">Outlook Teus</th><th   style="width:4%;background-color:lavender;">Variance D20</th><th   style="width:4%;background-color:lavender;">Variance D40</th><th   style="width:4%;background-color:lavender;">Variance R40</th><th  style="width:4%;background-color:lavender;">Variance Teus</th></tr></thead></table>';

         var frmData=new FormData();        
         frmData.append('salesPerson', salesPerson);
         frmData.append('year', $scope.year);
         frmData.append('month', $scope.month);
         frmData.append('territoryCode', $scope.terrCode);
         frmData.append('type',$scope.type);
         frmData.append('location',$scope.locationcode);
         
           $.ajax({
             type : "POST",
             url : 	$stateParams.tenantid+"/app/territory/getSalesPerson",
             data : frmData,
             async: false,
             contentType: false,
             processData: false,
             success : function(datas) {
                 $scope.accountHeadList = datas.chartList;
                 var index = 0;
                 $.each($scope.accountHeadList, function() {
                 index++;
  	
  	if (this.customerName == 'Total'){
   	   	 var calend = '';
   		  index = '';
   		d20grandout = this.dry20out
   		dry40grandout = this.dry40out
   		reefergrandout = this.reeferout
   		tuesgrandout = this.teusout
   		
   	
     
     vard20grand = this.vard20
     vard40grand = this.vard40
     varr40grand = this.varr40
     varteusgrand = this.varteus
     
    
    
     
    
     
       
           $scope.d20grandtotalout.push(d20grandout);
           $scope.d40grandtotalout.push(dry40grandout);
           $scope.feerergrandtotalout.push(reefergrandout);
           $scope.tuesgrandtotalout.push(tuesgrandout);
           
           $scope.vard20grandtotal.push(vard20grand);
           $scope.vard40grandtotal.push(vard40grand);
           $scope.varr40grandtotal.push(varr40grand);
           $scope.varteusgrandtotal.push(varteusgrand);
           
           for(let i=0;i<$scope.vard20grandtotal.length;i++){
            	 $scope.grandvard20  += $scope.vard20grandtotal[i];
            	 }
           
           for(let i=0;i<$scope.vard40grandtotal.length;i++){
          	 $scope.grandvard40  += $scope.vard40grandtotal[i];
          	 }
           
           for(let i=0;i<$scope.varr40grandtotal.length;i++){
          	 $scope.grandvarr40  += $scope.varr40grandtotal[i];
          	 }
           
           for(let i=0;i<$scope.varteusgrandtotal.length;i++){
          	 $scope.grandvarteus  += $scope.varteusgrandtotal[i];
          	 }
           
           for(let i=0;i<$scope.d20grandtotalout.length;i++){
          	 $scope.grandd20out  += $scope.d20grandtotalout[i];
          	 }
           
           for(let i=0;i<$scope.d40grandtotalout.length;i++){
          	 $scope.grandd40out  += $scope.d40grandtotalout[i];
          	 }
           
           for(let i=0;i<$scope.feerergrandtotalout.length;i++){
          	 $scope.grandfeererout  += $scope.feerergrandtotalout[i];
          	 }
           
           for(let i=0;i<$scope.tuesgrandtotalout.length;i++){
          	 $scope.grandtuesout += $scope.tuesgrandtotalout[i];
          	 }
           
          /* for(let i=0;i<$scope.blcountgrandtotal.length;i++){
          	 $scope.grandblcount  += $scope.blcountgrandtotal[i];
          	 }*/
               $scope.d20out.push($scope.grandd20out);
               $scope.d40out.push($scope.grandd40out);
               $scope.feererout.push($scope.grandfeererout);
               $scope.tuesout.push($scope.grandtuesout);
               $scope.vard20.push($scope.grandvard20);
               $scope.vard40.push($scope.grandvard40);
               $scope.varr40.push($scope.grandvarr40);
               $scope.varteus.push($scope.grandvarteus);
              // $scope.blcount.push($scope.grandblcount);
  	      }
  	     else {
  	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
  	    	
         	}
  	  cusAccLi+='<tbody><tr style="border: 2px solid;"><td style="width: 4%; color: black;text-align: center;">'+index+'</td> <td style="width:48%; color: black;   text-align: left;"><li class=\'child\' style = "list-style-type: none; margin: 0;padding: 0;"  id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a> '+calend+' </td><td style="    width:4%;color: black;">'+this.dry20+'</td><td style="    width: 4%;color: black;">'+this.dry40+'</td><td style="    width:4%;color: black;">'+this.reefer+'</td><td style="    width: 4%;color: black;">'+this.teus+'</td><td style="    width: 4%;color: black;background-color:bisque;">'+this.dry20out+'</td><td style="    width: 4%;color: black;background-color:bisque;">'+this.dry40out+'</td><td style="    width: 4%;color: black;background-color:bisque;">'+this.reeferout+'</td><td style="    width: 4%;color: black;background-color:bisque;">'+this.teusout+'</td><td style="    width: 4%;color: black;background-color:lavender;">'+this.vard20+'</td><td style="    width: 4%;color: black;background-color:lavender;">'+this.vard40+'</td><td style="    width: 4%;color: black;background-color:lavender;">'+this.varr40+'</td><td style="    width:4%;color: black;background-color:lavender;">'+this.varteus+'</td></tr></tbody>';
              	  
                 });                  
              }
            
         });
         
         var cusAccLitemp = '<table  id="dettableOutLook" style="border:2px solid black;">';
         
           if($scope.accountHeadList.length==0){
		   
		      cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	        }
	   
         var cusAccULend='</table></ul>';
         var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;
         
         return str;
     }
    $scope.d20grandout = $scope.d20out.at(-1)
    $scope.d40grandout = $scope.d40out.at(-1)
     $scope.feerergrandout = $scope.feererout.at(-1)
      $scope.tuesgrandout = $scope.tuesout.at(-1)
   
   //  $scope.blcountgrand = $scope.blcount.at(-1)       
     $scope.vard20grand = $scope.vard20.at(-1);
    $scope.vard40grand = $scope.vard40.at(-1);
    $scope.varr40grand = $scope.varr40.at(-1);
    $scope.varteusgrand = $scope.varteus.at(-1);
     
   
    
    
     $('document').ready(function(){
       loadAcctHeadDataNewInactiveCust($scope.terrCode); 
     });
   
   function loadAcctHeadDataNewInactiveCust(territorycode){
	   var grpHeadVal = '<ul> <li class=\'parent\' id='+$scope.terrCode+' ><a style="color: black;>'+$scope.terrCode+'</a></li>';
   	   
   	    grpHeadVal+=fetchAccountHeadDataInactiveCust(territorycode.trim());
        var str=grpHeadVal.replace('undefined', '');
       
       $('.tree2').append(str);
       $('.tree2 li').each(function() {
           if($(this).children('ul') ) {
               $(this).addClass('parent');
           }
       });

       $('.tree2 li.parent > a').click( function( ) {
           $(this).parent().toggleClass( 'active' );
           $(this).parent().children( 'ul' ).slideToggle( 'fast' );
       });
       
       $('.tree2 li.child> a').click( function() {
    	   
    	   $scope.custCode = this.parentNode.id;
    	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
         window.open(url);
    
       });
       
       $('.child1').click( function() {
    	   $scope.salesId = this.parentNode.id.replace("<span","");
    	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
         				.open({
         					scope : $scope,
         					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
         					controller : $controller(
         							'salescanlendarCtrl',
         							{
         								$scope:$scope,
         								$stateParams:$stateParams,
         								toaster:toaster,
         								$rootScope:$rootScope,
         								$http:$http, 
         								$location:$location,
         								ngDialog:ngDialog, 
         								logger:logger, 
         								$controller:$controller,
         								utilsService:utilsService,
         								$state:$state,
         								sharedProperties:sharedProperties,
         								$filter:$filter,
         								$window:$window,
         								validationService:validationService,
         								
         							}),
         					className : 'ngdialog-theme-plain',
         					showClose : false,
         					showClose : false,
         					closeByDocument : false,
         					closeByEscape : false,

         				});
         	

			});
    	  
    	 
    
       });
       
       // Contact mode
       
       $('.child2').click( function() {
    	   $scope.customerCode = this.id.replace("<span","");
    	 
    	  
    	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
    	  
    	 
    
       });
       
       $('#all').click( function() {                
           $('.tree2 li').each(function(){
               $(this).toggleClass('active');
               
               $(this).children('ul').slideToggle('fast');
           });
       });     
}
    
    
   
	
	 $scope.accountHeadListReefer=[];
	 $scope.accountHeadListDry=[];
    function fetchAccountHeadDataInactiveCust(territoryCode){
       var strAccLi, strAccULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryCode', territoryCode);
       $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               $scope.accountHeadList = datas.chartList;
               
               $.each($scope.accountHeadList, function() {
                   //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                   strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a  style="color: black;" >'+this.salesName+'</a>';
                    salesHeadStr=customerDataInactiveCust(this.salesCode);
                   strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                   
               }); 
            }
       });
       
       var strAccULend='</ul>';
       var s=strAccULstart+strAccLi+strAccULend;
       
       return s;
   }
    
  function customerDataInactiveCust(salesPerson){
	  
	   var conditionHead = '';
	   var conditionBody = '';
	   var dry20grandCust = 0;
       var dry40grandCust = 0;
       var reefergrandCust = 0;
       var tuesgrandCust = 0;
       var blcountgrandCust = 0;
       
        $scope.grandd20Cust=0;
        $scope.grandd40Cust=0;
        $scope.grandfeererCust=0;
        $scope.grandtuesCust=0;
        $scope.grandblcountCust=0;
        
	      if($scope.type == "Import"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">DO</th>'
	      }else if($scope.type == "Export"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	      }else if ($scope.type == "Cross Trade"){   
             conditionHead = '<th   colspan = "1" style="width: 5%;">BL</th>';
          }
       else {
      conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	
       }
	   var cusAccLi, cusULstart='';
	   cusAccLi, cusULstart='<ul><table id="headtableInactiveCust" style="border:1px  black;"> <thead><tr><th colspan = "1"  style="width: 5%;">S.NO</th><th colspan = "2" style="width: 30%;">CUSTOMER</th><th colspan = "1" style="width: 5%;">Dry 20 units</th><th colspan = "1" style="width: 5%;">Dry 40 units</th><th   colspan = "1" style="width: 5%;">RF 40 units</th><th   colspan = "1" style="width: 5%;">TEU</th>'+conditionHead+'</tr></thead></table>';
      
      
       var frmData=new FormData();        
       frmData.append('salesPerson', salesPerson);
       frmData.append('year', $scope.year);
       frmData.append('month', $scope.month);
       frmData.append('territoryCode', $scope.terrCode);
       frmData.append('type',$scope.type);
       
         $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getSalesPersonInactiveCust",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
			   $scope.accountHeadList =[];
               
             
				$scope.accountHeadList = datas.chartList;   
			   
			   
                
                 
               var index = 0;
               var index1 = 0;
  $.each($scope.accountHeadList, function() {
	index++;
	
	if($scope.type == "Import"){
		$scope.flag = true;
        conditionBody ='<td style="  width: 5%;color: black;">'+this.blcount+'</td>'
    }else if($scope.type == "Export"){
       conditionBody ='<td style="  width: 5%;color: red;">'+this.blcount+'</td>'
    }else if ($scope.type == "Cross Trade"){   
       conditionBody = '<td style="  width: 5%;color: red;">'+this.blcount+'</td>';
    }else {
	   conditionBody=	'<td style="  width: 5%;color: black;">'+this.blcount+'</td>';
	}
	
	  if (this.customerName == 'Total'){
 	   	 var calend = '';
 		  index = '';
 		  index1 = '';
 		 dry20grandCust = this.dry20
         dry40grandCust = this.dry40
         reefergrandCust = this.reefer
         tuesgrandCust = this.teus
         blcountgrandCust = this.blcount
         
         $scope.d20grandtotalCust.push(dry20grandCust);
         $scope.d40grandtotalCust.push(dry40grandCust);
         $scope.feerergrandtotalCust.push(reefergrandCust);
         $scope.tuesgrandtotalCust.push(tuesgrandCust);
         $scope.blcountgrandtotalCust.push(blcountgrandCust);
         
         for(let i=0;i<$scope.d20grandtotalCust.length;i++){
        	 $scope.grandd20Cust  += $scope.d20grandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.d40grandtotalCust.length;i++){
        	 $scope.grandd40Cust  += $scope.d40grandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.feerergrandtotalCust.length;i++){
        	 $scope.grandfeererCust  += $scope.feerergrandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.tuesgrandtotalCust.length;i++){
        	 $scope.grandtuesCust  += $scope.tuesgrandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.blcountgrandtotalCust.length;i++){
        	 $scope.grandblcountCust  += $scope.blcountgrandtotalCust[i];
        	 }
             $scope.d20Cust.push($scope.grandd20Cust);
             $scope.d40Cust.push($scope.grandd40Cust);
             $scope.reeferCust.push($scope.grandfeererCust);
             $scope.tuesCust.push($scope.grandtuesCust);
             $scope.blcountCust.push($scope.grandblcountCust);
	   }else {
	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
	   }
       	  
		cusAccLi+='<tbody><tr><td style="width: 5%; color: black;text-align: center;">'+index+'</td> <td style="width: 30%; color: black;   text-align: left;"><li class=\'child\' style = "list-style-type: none; margin: 0;padding: 0;"  id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a> '+calend+' </td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td>'+conditionBody+'</tr></tbody></li>';
       
       });                  
           
            }
          
       });
       var cusAccLitemp = '<table  id="dettableInactiveCust" style="border:2px solid black;">';
       
       if($scope.accountHeadList.length==0){
		   
		 cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	   }
	   
       var cusAccULend='</table></ul>';
       var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;
       
       return str;
   }
  $scope.d20grandCust = $scope.d20Cust.at(-1)
  $scope.d40grandCust = $scope.d40Cust.at(-1)
  $scope.reefergrandCust = $scope.reeferCust.at(-1)
  $scope.tuesgrandCust = $scope.tuesCust.at(-1)
  $scope.blcountgrandCust = $scope.blcountCust.at(-1)
     
  
   
     
 
  $scope.exportExcel = function(){
 	$scope.territoryExcel.terriFlag = true;
 	$scope.territoryExcel.sizeType = $scope.territory.sizeType ;
 	
   	   	 $http.post('app/territory/ExportExcel', $scope.territoryExcel).success(function(response) {
   	                if(response){
  	                    
  	                    $("#terriEx").bind('click', function() {
  	                    });
  	                    $('#terriEx').simulateClick('click');
  	                    logger.logSuccess("Exported successfully!");
  	                }else{
  	                    logger.logError("Failed to export");
  	                }
  	                
  	            }).error(function(response) {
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
 
 
      

 $scope.cancel = function (){
	 $state.go("app.crm.territory.territoryList");
 }


});



//CUstomer WEEk
app.controller('territoryCUSWEEKCtrl', function($scope,$stateParams,toaster, $rootScope, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,
		validationService,$controller,$filter) {
	
	
	
	
	    

    $scope.offsetCount = 0;
   $scope.limitCount = 1000;
   $scope.rowCollection = [];
   $scope.displayedCollection = [];
   $scope.itemsByPage = 150;
   $scope.numPages=0                        
   
   $scope.terrCode = $location.search().territorycode;
   //$scope.headValue = toUpperCase
     $scope.month = $location.search().month;
   $scope.year = $location.search().year;
   $scope.type = $location.search().type;
   $scope.propCode = $location.search().propCode;
   
   $scope.groupHeadList=[];
   $scope.subGroupHeadList=[];
   $scope.accountHeadList=[];
   $scope.strGrpHeadList='';
   $scope.strSubGrpHeadList='';
   $scope.filePath='';
   $scope.d20grandtotal = [];
   $scope.d40grandtotal = [];
   $scope.feerergrandtotal = [];
   $scope.tuesgrandtotal = [];
   
   $scope.d20grandtotalout = [];
   $scope.d40grandtotalout = [];
   $scope.feerergrandtotalout = [];
   $scope.tuesgrandtotalout = [];
   $scope.vard20grandtotal = [];
   $scope.vard40grandtotal = [];
   $scope.varr40grandtotal = [];
   $scope.varteusgrandtotal = [];
   
   $scope.blcountgrandtotal = [];
   $scope.d20 = [];
   $scope.d40 = [];
   $scope.feerer = [];
   $scope.tues = [];
   
   $scope.d20out = [];
   $scope.d40out = [];
   $scope.feererout = [];
   $scope.tuesout = [];
   $scope.vard20 = [];
   $scope.vard40 = [];
   $scope.varr40 = [];
   $scope.varteus = [];
   
   $scope.blcount = [];
   $scope.flag = false;
  
	   
   $scope.d20grandtotalCust = [];
   $scope.d40grandtotalCust = [];
   $scope.feerergrandtotalCust = [];
   $scope.tuesgrandtotalCust = [];  
   $scope.blcountgrandtotalCust = [];
	   
   $scope.d20Cust = [];
   $scope.d40Cust = [];
   $scope.reeferCust = [];
   $scope.tuesCust = [];  
   $scope.blcountCust = [];   
	  
	
   $scope.territoryExcel = {
	
 	territoryCode :$scope.terrCode,
	month: $scope.month ,
	year: $scope.year,
    terriCusWeek: '',
    type : $scope.type,
  }
   
    if(localStorage.getItem('territoryObj')!=null && localStorage.getItem('territoryObj')!=undefined){
		$scope.territoryObj = JSON.parse(localStorage.getItem('territoryObj'));
		
		$scope.region1 =  "Region: "+$scope.territoryObj.region;
		$scope.country1 = "Country: "+$scope.territoryObj.country;
		$scope.territoryCode1 = "Territory Code: "+  $scope.terrCode;
		$scope.year1 = "Year: "+$scope.year;
		$scope.month1 = "Month: "+ $scope.month;
		$scope.type1 = "Type: "+$scope.type;
		
	}
   
    
   $scope.territory={
		sizeType:''
		}
   $scope.sizeTypeList = [ {
	      id : 'Dry',
	      text : 'Dry'
	   }, {
	      id : 'Reefer',
	      text : 'Reefer'
	   }, {
	      id : 'All',
	      text : 'All'
	   },];
	   
   var salesHeadStr = '';
  
   $scope.typeFlag='All';          
	$scope.$watch('territory.sizeType', function(newValue, oldValue) {
		if(newValue!='' && newValue!=null && newValue!=undefined){
		  $scope.typeFlag=newValue;
		  
		   var table = document.getElementById('headtable');
		   var detail = document.getElementById('dettable');
		   var tableoutlook = document.getElementById('headtableOutLook');
		   var detailOutLook = document.getElementById('dettableOutLook');
		   
		   $scope.tuesgrand=0;
		   $scope.tuesgrandout=0;
		   $scope.varteusgrand=0;
		   
		 if($scope.typeFlag == "Dry"){
			 
		//ACTUALS
			var row = '';
		    var row1 = '';
		    
			 for(var i=0;i<table.rows.length; i++){
				 row  = table.rows[i];
				 
				 row.cells[4].style.display = 'none';
				 
				 row.cells[2].style.display = 'table-cell';
				 row.cells[3].style.display = 'table-cell';
			 }
			 
			  var index =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  
				 row1  = detail.rows[i];
				 row1.style.display = '';
				 
				 if(parseInt(row1.cells[2].innerText) > 0 || parseInt(row1.cells[3].innerText) > 0){
				 
				    index++;
				    if(row1.cells[1].innerText !='Total'){
					   row1.cells[0].innerText =index;	
					}else{
					   row1.cells[0].innerText ="";
					}
				   
				    row1.cells[5].innerText = (parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2)+"";
				    if(row1.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2);
				    }
				    row1.cells[4].style.display = 'none';
				    row1.cells[2].style.display = 'table-cell';
				    row1.cells[3].style.display = 'table-cell';
				   
				}else{
				   row1.style.display = 'none';
				}
			 }
			 
			//OUTLOOK 
			 for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 var rowhdr2  = tableoutlook.rows[0];
				 
				
				 rowhdr2.cells[2].setAttribute("colspan", 3);
				 rowhdr2.cells[3].setAttribute("colspan", 3);
				 rowhdr2.cells[4].setAttribute("colspan", 3);
				 
				 row2.cells[2].style.display = 'table-cell';
				 row2.cells[3].style.display = 'table-cell';
				 row2.cells[4].style.display = 'none';
				 
				 row2.cells[6].style.display = 'table-cell';
				 row2.cells[7].style.display = 'table-cell';
				 row2.cells[8].style.display = 'none';
				 
				 row2.cells[10].style.display = 'table-cell';
				 row2.cells[11].style.display = 'table-cell';
				 row2.cells[12].style.display = 'none';
				 
				 //row2.cells[10].style.width  = '3.3%';
				 //row2.cells[11].style.width  = '3.4%';
				 //row2.cells[13].style.width  = '3.4%';
				  
				 
			 }
			 
			 var indexoutlook=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				  row3.style.display = '';
				  
				 if(parseInt(row3.cells[2].innerText) > 0 || parseInt(row3.cells[3].innerText) > 0){
				    indexoutlook++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				    row3.cells[5].innerText = (parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2)+"";
				    row3.cells[9].innerText = (parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2)+"";
				    row3.cells[13].innerText = (parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2)+"";
				    
				    if(row3.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2);
				     $scope.tuesgrandout +=(parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2);
				     $scope.varteusgrand +=(parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'table-cell';
				    row3.cells[3].style.display = 'table-cell';
				    row3.cells[4].style.display = 'none';
				    
				    row3.cells[6].style.display = 'table-cell';
				    row3.cells[7].style.display = 'table-cell';
				    row3.cells[8].style.display = 'none';
				    
				    row3.cells[10].style.display = 'table-cell';
				    row3.cells[11].style.display = 'table-cell';
				    row3.cells[12].style.display = 'none';
				    
				  }else{
				   row3.style.display = 'none';
				}  
				
			 }
			 
		  }else if($scope.typeFlag == "Reefer"){
			
		 //ACTUALS
			 var row = '';
		     var row1 = '';
		     
		  
			 for(var i=0;i<table.rows.length; i++){
				 row  = table.rows[i];
				 
				 row.cells[2].style.display = 'none';
				 row.cells[3].style.display = 'none';
				 
				 row.cells[4].style.display = 'table-cell';//for dry
			 }
			 
			  var index1 =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  row1  = detail.rows[i];
				  row1.style.display = '';
				  
				 if(parseInt(row1.cells[4].innerText) > 0){
				    
				    index1++;
				    if(row1.cells[1].innerText !='Total'){
					  row1.cells[0].innerText =index1;	
					}else{
					  row1.cells[0].innerText ="";
					}
					
					row1.cells[5].innerText = (parseInt(row1.cells[4].innerText)*2)+"";
					if(row1.cells[1].innerText !='Total'){
					 $scope.tuesgrand +=(parseInt(row1.cells[4].innerText)*2);
					}
					
				 	row1.cells[2].style.display = 'none';
				 	row1.cells[3].style.display = 'none';
				    row1.cells[4].style.display = 'table-cell';
				}else{
					row1.style.display = 'none';
				}
			 }  
			 
		 //OUTLOOK 
			for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				var rowhdr2  = tableoutlook.rows[0];
				 
				
				 rowhdr2.cells[2].setAttribute("colspan", 2);
				 rowhdr2.cells[3].setAttribute("colspan", 2);
				 rowhdr2.cells[4].setAttribute("colspan", 2);
				 
				 row2.cells[2].style.display = 'none';
				 row2.cells[3].style.display = 'none';
				 row2.cells[4].style.display = 'table-cell';
				 
				 row2.cells[6].style.display = 'none';
				 row2.cells[7].style.display = 'none';
				 row2.cells[8].style.display = 'table-cell';
				 
				 row2.cells[10].style.display = 'none';
				 row2.cells[11].style.display = 'none';
				 row2.cells[12].style.display = 'table-cell';
				 
				 //row2.cells[12].style.width  = '3.4%';
				 //row2.cells[13].style.width  = '3.5%';
				  
				 
			 }
			 
			 var indexoutlook1=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				 row3.style.display = '';
				  
				 if(parseInt(row1.cells[4].innerText) > 0){
				    indexoutlook1++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook1;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				    row3.cells[5].innerText = (parseInt(row3.cells[4].innerText)*2)+"";
				    row3.cells[9].innerText = (parseInt(row3.cells[8].innerText)*2)+"";
				    row3.cells[13].innerText = (parseInt(row3.cells[12].innerText)*2)+"";
				    
				    if(row3.cells[1].innerText !='Total'){
				      $scope.tuesgrand +=(parseInt(row3.cells[4].innerText)*2);
				      $scope.tuesgrandout +=(parseInt(row3.cells[8].innerText)*2);
				      $scope.varteusgrand +=(parseInt(row3.cells[12].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'none';
				    row3.cells[3].style.display = 'none';
				    row3.cells[4].style.display = 'table-cell';
				    
				    row3.cells[6].style.display = 'none';
				    row3.cells[7].style.display = 'none';
				    row3.cells[8].style.display = 'table-cell';
				    
				    row3.cells[10].style.display = 'none';
				    row3.cells[11].style.display = 'none';
				    row3.cells[12].style.display = 'table-cell';
				 } else{
					row3.style.display = 'none';
				 }
				
			 }
			
			  
			 
			 
			 
		  }else{
			  var row = '';
		      var row1 = '';
			 
			 for(var i=0;i<table.rows.length; i++){
				  row  = table.rows[i];
				 
				 row.cells[2].style.display = 'table-cell';
				 row.cells[3].style.display = 'table-cell';
				 row.cells[4].style.display = 'table-cell';
			 }
			  var index2 =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  row1  = detail.rows[i];
				    row1.style.display = '';
				    
				    index2++;
				    if(row1.cells[1].innerText !='Total'){
					  row1.cells[0].innerText =index2;	
					}else{
					  row1.cells[0].innerText ="";
					}
				    
				    row1.cells[5].innerText = (parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2 + parseInt(row1.cells[4].innerText)*2)+"";
				    if(row1.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2 + parseInt(row1.cells[4].innerText)*2);
				    }
				    row1.cells[2].style.display = 'table-cell';
				 	row1.cells[3].style.display = 'table-cell';
				    row1.cells[4].style.display = 'table-cell';
				    
				    //row1.style.display = 'table-cell';
				
			 } 
			 
			 
			  
		 //OUTLOOK 
			for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				 var rowhdr2  = tableoutlook.rows[0];
				 
				
				 rowhdr2.cells[2].setAttribute("colspan", 4);
				 rowhdr2.cells[3].setAttribute("colspan", 4);
				 rowhdr2.cells[4].setAttribute("colspan", 4);
				 
				
				 row2.cells[2].style.display = 'table-cell';
				 row2.cells[3].style.display = 'table-cell';
				 row2.cells[4].style.display = 'table-cell';
				 
				 row2.cells[6].style.display = 'table-cell';
				 row2.cells[7].style.display = 'table-cell';
				 row2.cells[8].style.display = 'table-cell';
				 
				 row2.cells[10].style.display = 'table-cell';
				 row2.cells[11].style.display = 'table-cell';
				 row2.cells[12].style.display = 'table-cell';
				  
				 
			 }
			 
			  var indexoutlook2=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				  row3.style.display = '';
				  
				    indexoutlook2++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook2;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				   
				   row3.cells[5].innerText = (parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2 + parseInt(row3.cells[4].innerText)*2)+"";
				   row3.cells[9].innerText = (parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2 + parseInt(row3.cells[8].innerText)*2)+"";
				   row3.cells[13].innerText = (parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2+parseInt(row3.cells[12].innerText)*2)+"";
				    
				  
				    
				    if(row3.cells[1].innerText !='Total'){
				      $scope.tuesgrand +=(parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2 + parseInt(row3.cells[4].innerText)*2);
				      $scope.tuesgrandout +=(parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2 + parseInt(row3.cells[8].innerText)*2);
				      $scope.varteusgrand +=(parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2+parseInt(row3.cells[12].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'table-cell';
				    row3.cells[3].style.display = 'table-cell';
				    row3.cells[4].style.display = 'table-cell';
				    
				    row3.cells[6].style.display = 'table-cell';
				    row3.cells[7].style.display = 'table-cell';
				    row3.cells[8].style.display = 'table-cell';
				    
				    row3.cells[10].style.display = 'table-cell';
				    row3.cells[11].style.display = 'table-cell';
				    row3.cells[12].style.display = 'table-cell';
				
			 }
			  
			  
			  
		  }
		  
		 // loadAcctHeadDataNew($scope.terrCode);
		}
	}); 
   
   
   $('document').ready(function(){
	   
       loadAcctHeadDataNew($scope.terrCode); 
   });
   
   function loadAcctHeadDataNew(territorycode){
	   var grpHeadVal = '<ul> <li class=\'parent\' id='+$scope.terrCode+' ><a style="color: black;>'+$scope.terrCode+'</a></li>';
   	   
   	    grpHeadVal+=fetchAccountHeadData(territorycode.trim());
        var str=grpHeadVal.replace('undefined', '');
       
       $('.tree').append(str);
       $('.tree li').each(function() {
           if($(this).children('ul') ) {
               $(this).addClass('parent');
           }
       });

       $('.tree li.parent > a').click( function( ) {
           $(this).parent().toggleClass( 'active' );
           $(this).parent().children( 'ul' ).slideToggle( 'fast' );
       });
       
       $('.tree li.child> a').click( function() {
    	   
    	   $scope.custCode = this.parentNode.id;
    	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
         window.open(url);
    
       });
       
       $('.child1').click( function() {
    	   $scope.salesId = this.parentNode.id.replace("<span","");
    	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
         				.open({
         					scope : $scope,
         					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
         					controller : $controller(
         							'salescanlendarCtrl',
         							{
         								$scope:$scope,
         								$stateParams:$stateParams,
         								toaster:toaster,
         								$rootScope:$rootScope,
         								$http:$http, 
         								$location:$location,
         								ngDialog:ngDialog, 
         								logger:logger, 
         								$controller:$controller,
         								utilsService:utilsService,
         								$state:$state,
         								sharedProperties:sharedProperties,
         								$filter:$filter,
         								$window:$window,
         								validationService:validationService,
         								
         							}),
         					className : 'ngdialog-theme-plain',
         					showClose : false,
         					showClose : false,
         					closeByDocument : false,
         					closeByEscape : false,

         				});
         	

			});
    	  
    	 
    
       });
       
       // Contact mode
       
       $('.child2').click( function() {
    	   $scope.customerCode = this.id.replace("<span","");
    	 
    	  
    	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
    	  
    	 
    
       });
       
       $('#all').click( function() {                
           $('.tree li').each(function(){
               $(this).toggleClass('active');
               
               $(this).children('ul').slideToggle('fast');
           });
       });     
}
    
    
   
/*   function fetchSubGroupHeadData(territoryHead){
       var strSgLI, strSgULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryHead', territoryHead);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getTerritory",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.subGroupHeadList = datas.chartList;
               $.each($scope.subGroupHeadList, function() {
            	   strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a style="color: black;">'+this.territoryCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                  // var acctHeadStr=fetchAccountHeadData(this.territoryCode);  
                    var salesHeadStr=customerData(this.territoryCode);                    
                   strSgLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                });                  
            }           
       });
        var strSgULend='</ul>';
       var strSubGrpULele=strSgULstart+strSgLI+strSgULend;
       
       return strSubGrpULele;
   }*/
   
  
	
	 $scope.accountHeadListReefer=[];
	 $scope.accountHeadListDry=[];
    function fetchAccountHeadData(territoryCode){
       var strAccLi, strAccULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryCode', territoryCode);
       $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               $scope.accountHeadList = datas.chartList;
               $scope.accountHeadListDry = datas.dryList;
               $scope.accountHeadListReefer = datas.reeferList;
               $.each($scope.accountHeadList, function() {
                   //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                   strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a  style="color: black;" >'+this.salesName+'</a>';
                    salesHeadStr=customerData(this.salesCode);
                   strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                   
               }); 
            }
       });
       
       var strAccULend='</ul>';
       var s=strAccULstart+strAccLi+strAccULend;
       
       return s;
   }
    
  function customerData(salesPerson){
	  var conditionHead = '';
	   var conditionBody = '';
	   var dry20grand = 0;
       var dry40grand = 0;
       var reefergrand = 0;
       var tuesgrand = 0;
       var blcountgrand = 0;
        $scope.grandd20=0;
        $scope.grandd40=0;
        $scope.grandfeerer=0;
        $scope.grandtues=0;
        $scope.grandblcount=0;
	      if($scope.type == "Import"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">DO</th>'
	      }else if($scope.type == "Export"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	      }else if ($scope.type == "Cross Trade"){   
             conditionHead = '<th   colspan = "1" style="width: 5%;">BL</th>';
          }
       else {
      conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	
       }
	   var cusAccLi, cusULstart='';
	   cusAccLi, cusULstart='<ul><table id="headtable" style="border:1px  black;"> <thead><tr><th colspan = "1"  style="width: 5%;">S.NO</th><th colspan = "2" style="width: 30%;">CUSTOMER</th><th colspan = "1" style="width: 5%;">Dry 20 units</th><th colspan = "1" style="width: 5%;">Dry 40 units</th><th   colspan = "1" style="width: 5%;">RF 40 units</th><th   colspan = "1" style="width: 5%;">TEU</th>'+conditionHead+'</tr></thead></table>';
      
      
       var frmData=new FormData();        
       frmData.append('salesPerson', salesPerson);
       frmData.append('year', $scope.year);
       frmData.append('month', $scope.month);
       frmData.append('territoryCode', $scope.terrCode);
       frmData.append('type',$scope.type);
       
         $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getSalesPersonACTcus",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
			   
               $scope.accountHeadList =[];
                 if($scope.typeFlas=='Dry'){
				   $scope.accountHeadList = datas.dryList;
				 }else if($scope.typeFlas=='Refer'){
				   $scope.accountHeadList = datas.reeferList;
                 }else{
				   $scope.accountHeadList = datas.chartList;
                 }
                 
               var index = 0;
               var index1 = 0;
               $.each($scope.accountHeadList, function() {
	index++;
	
	if($scope.type == "Import"){
		$scope.flag = true;
        conditionBody ='<td style="  width: 5%;color: black;">'+this.blcount+'</td>'
    }else if($scope.type == "Export"){
       conditionBody ='<td style="  width: 5%;color: red;">'+this.blcount+'</td>'
    }else if ($scope.type == "Cross Trade"){   
       conditionBody = '<td style="  width: 5%;color: red;">'+this.blcount+'</td>';
    }
    else {
	
conditionBody=	'<td style="  width: 5%;color: black;">'+this.blcount+'</td>';
	
}
	
	  if (this.customerName == 'Total'){
 	   	 var calend = '';
 		  index = '';
 		  index1 = '';
 		 dry20grand = this.dry20
         dry40grand = this.dry40
         reefergrand = this.reefer
         tuesgrand = this.teus
         blcountgrand = this.blcount
         
         $scope.d20grandtotal.push(dry20grand);
         $scope.d40grandtotal.push(dry40grand);
         $scope.feerergrandtotal.push(reefergrand);
         $scope.tuesgrandtotal.push(tuesgrand);
         $scope.blcountgrandtotal.push(blcountgrand);
         
         for(let i=0;i<$scope.d20grandtotal.length;i++){
        	 $scope.grandd20  += $scope.d20grandtotal[i];
        	 }
         
         for(let i=0;i<$scope.d40grandtotal.length;i++){
        	 $scope.grandd40  += $scope.d40grandtotal[i];
        	 }
         
         for(let i=0;i<$scope.feerergrandtotal.length;i++){
        	 $scope.grandfeerer  += $scope.feerergrandtotal[i];
        	 }
         
         for(let i=0;i<$scope.tuesgrandtotal.length;i++){
        	 $scope.grandtues  += $scope.tuesgrandtotal[i];
        	 }
         
         for(let i=0;i<$scope.blcountgrandtotal.length;i++){
        	 $scope.grandblcount  += $scope.blcountgrandtotal[i];
        	 }
             $scope.d20.push($scope.grandd20);
             $scope.d40.push($scope.grandd40);
             $scope.feerer.push($scope.grandfeerer);
             $scope.tues.push($scope.grandtues);
             $scope.blcount.push($scope.grandblcount);
	   }else {
	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
	   }
       	  
		cusAccLi+='<tbody><tr><td style="width: 5%; color: black;text-align: center;">'+index+'</td> <td style="width: 30%; color: black;   text-align: left;"><li class=\'child\' style = "list-style-type: none; margin: 0;padding: 0;"  id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a> '+calend+' </td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td>'+conditionBody+'</tr></tbody></li>';
       
       });                  
           
            }
          
       });
       var cusAccLitemp = '<table  id="dettable" style="border:2px solid black;">';
       var cusAccULend='</table></ul>';
       var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;
       
       return str;
   }
  $scope.d20grand = $scope.d20.at(-1)
  $scope.d40grand = $scope.d40.at(-1)
   $scope.feerergrand = $scope.feerer.at(-1)
    $scope.tuesgrand = $scope.tues.at(-1)
     $scope.blcountgrand = $scope.blcount.at(-1)
     
     
     
     //Outlook
     
   /*  $scope.func1 = function(){
	  loadAcctHeadDataNewOutlook($scope.terrCode);
  }*/
      $('document').ready(function(){
    	  loadAcctHeadDataNewOutlook($scope.terrCode); 
   });
     
     function loadAcctHeadDataNewOutlook(territorycode){
	   var grpHeadVal = '<ul> <li class=\'parent\' id='+$scope.terrCode+' ><a style="color: black;>'+$scope.terrCode+'</a></li>';
  	   
  	    grpHeadVal+=fetchAccountHeadDataOutlook(territorycode.trim());
       var str=grpHeadVal.replace('undefined', '');
      
      $('.tree1').append(str);
      $('.tree1 li').each(function() {
          if($(this).children('ul') ) {
              $(this).addClass('parent');
          }
      });

      $('.tree1 li.parent > a').click( function( ) {
          $(this).parent().toggleClass( 'active' );
          $(this).parent().children( 'ul' ).slideToggle( 'fast' );
      });
      
      $('.tree1 li.child> a').click( function() {
   	   
   	   $scope.custCode = this.parentNode.id;
   	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
        window.open(url);
   
      });
      
      $('.child1').click( function() {
   	   $scope.salesId = this.parentNode.id.replace("<span","");
   	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
        				.open({
        					scope : $scope,
        					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
        					controller : $controller(
        							'salescanlendarCtrl',
        							{
        								$scope:$scope,
        								$stateParams:$stateParams,
        								toaster:toaster,
        								$rootScope:$rootScope,
        								$http:$http, 
        								$location:$location,
        								ngDialog:ngDialog, 
        								logger:logger, 
        								$controller:$controller,
        								utilsService:utilsService,
        								$state:$state,
        								sharedProperties:sharedProperties,
        								$filter:$filter,
        								$window:$window,
        								validationService:validationService,
        								
        							}),
        					className : 'ngdialog-theme-plain',
        					showClose : false,
        					showClose : false,
        					closeByDocument : false,
        					closeByEscape : false,

        				});
        	

			});
   	  
   	 
   
      });
      
      // Contact mode
      
      $('.child2').click( function() {
   	   $scope.customerCode = this.id.replace("<span","");
   	 
   	  
   	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
   	  
   	 
   
      });
      
      $('#all').click( function() {                
          $('.tree1 li').each(function(){
              $(this).toggleClass('active');
              
              $(this).children('ul').slideToggle('fast');
          });
      });     
}
     
     function fetchAccountHeadDataOutlook(territoryCode){
         var strAccLi, strAccULstart='<ul>';
         var frmData=new FormData();        
         frmData.append('territoryCode', territoryCode);
         $.ajax({
             type : "POST",
             url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
             data : frmData,
             async: false,
             contentType: false,
             processData: false,
             success : function(datas) {
                 
                 $scope.accountHeadList = datas.chartList;
                 $.each($scope.accountHeadList, function() {
                     //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                     strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a  style="color: black;" >'+this.salesName+'</a>';
                     var salesHeadStr=customerDataOutlook(this.salesCode);                    
                     strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                     
                 });                  
              }
            
         });
         
         var strAccULend='</ul>';
         var s=strAccULstart+strAccLi+strAccULend;
         
         return s;
     }
      
    function customerDataOutlook(salesPerson){
  	 // var conditionHead = '';
  	   //var conditionBody = '';
    	var d20grandout = 0;
         var dry40grandout = 0;
         var reefergrandout = 0;
         var tuesgrandout = 0;
        
         var vard20grand = 0;
         var vard40grand = 0;
         var varr40grand = 0;
         var varteusgrand = 0;
                  
          $scope.grandd20out = 0;
          $scope.grandd40out = 0;
          $scope.grandfeererout = 0;
          $scope.grandtuesout = 0;          
         
          
           $scope.grandvard20 = 0;
           $scope.grandvard40 = 0;
           $scope.grandvarr40 = 0;
           $scope.grandvarteus = 0;
    
         var cusAccLi, cusULstart='<ul><table id="headtableOutLook" style="border:1px solid black;"> <thead><tr><th style="width: 4%; color: black;text-align: center;"></th><th style="width: 48%; color: black;   text-align: left;"></th><th style="color: black;width:16%;" colspan="4">ACTUALS</th><th style="color: black;background-color:bisque;width:16%;" colspan="4">OUTLOOK</th><th style="color: black;background-color:lavender;width:16%;" colspan="4">VARIANCE</th></tr><tr><th style="width: 4%;">S.NO</th><th style="width: 48%;">CUSTOMER</th><th  style="width:4%;">Actual D20</th><th  style="width:4%;">Actual D40</th><th    style="width:4%;">Actual R40</th><th    style="width:4%;">Actual Teus</th><th  style="width:4%;background-color:bisque;">Outlook D20</th><th style="width:4%;background-color:bisque;">Outlook D40</th><th   style="width:4%;background-color:bisque;">Outlook R40</th><th   style="width:4%;background-color:bisque;">Outlook Teus</th><th   style="width:4%;background-color:lavender;">Variance D20</th><th   style="width:4%;background-color:lavender;">Variance D40</th><th   style="width:4%;background-color:lavender;">Variance R40</th><th  style="width:4%;background-color:lavender;">Variance Teus</th></tr></thead></table>';

         var frmData=new FormData();        
         frmData.append('salesPerson', salesPerson);
         frmData.append('year', $scope.year);
         frmData.append('month', $scope.month);
         frmData.append('territoryCode', $scope.terrCode);
         frmData.append('type',$scope.type);
         
           $.ajax({
             type : "POST",
             url : 	$stateParams.tenantid+"/app/territory/getSalesPersonACTcus",
             data : frmData,
             async: false,
             contentType: false,
             processData: false,
             success : function(datas) {
                 $scope.accountHeadList = datas.chartList;
                 var index = 0;
                 $.each($scope.accountHeadList, function() {
                 index++;
  	
  	if (this.customerName == 'Total'){
   	   	 var calend = '';
   		  index = '';
   		d20grandout = this.dry20out
   		dry40grandout = this.dry40out
   		reefergrandout = this.reeferout
   		tuesgrandout = this.teusout
   		
   	
     
     vard20grand = this.vard20
     vard40grand = this.vard40
     varr40grand = this.varr40
     varteusgrand = this.varteus
     
    
    
     
    
     
       
           $scope.d20grandtotalout.push(d20grandout);
           $scope.d40grandtotalout.push(dry40grandout);
           $scope.feerergrandtotalout.push(reefergrandout);
           $scope.tuesgrandtotalout.push(tuesgrandout);
           
           $scope.vard20grandtotal.push(vard20grand);
           $scope.vard40grandtotal.push(vard40grand);
           $scope.varr40grandtotal.push(varr40grand);
           $scope.varteusgrandtotal.push(varteusgrand);
           
           for(let i=0;i<$scope.vard20grandtotal.length;i++){
            	 $scope.grandvard20  += $scope.vard20grandtotal[i];
            	 }
           
           for(let i=0;i<$scope.vard40grandtotal.length;i++){
          	 $scope.grandvard40  += $scope.vard40grandtotal[i];
          	 }
           
           for(let i=0;i<$scope.varr40grandtotal.length;i++){
          	 $scope.grandvarr40  += $scope.varr40grandtotal[i];
          	 }
           
           for(let i=0;i<$scope.varteusgrandtotal.length;i++){
          	 $scope.grandvarteus  += $scope.varteusgrandtotal[i];
          	 }
           
           for(let i=0;i<$scope.d20grandtotalout.length;i++){
          	 $scope.grandd20out  += $scope.d20grandtotalout[i];
          	 }
           
           for(let i=0;i<$scope.d40grandtotalout.length;i++){
          	 $scope.grandd40out  += $scope.d40grandtotalout[i];
          	 }
           
           for(let i=0;i<$scope.feerergrandtotalout.length;i++){
          	 $scope.grandfeererout  += $scope.feerergrandtotalout[i];
          	 }
           
           for(let i=0;i<$scope.tuesgrandtotalout.length;i++){
          	 $scope.grandtuesout += $scope.tuesgrandtotalout[i];
          	 }
           
          /* for(let i=0;i<$scope.blcountgrandtotal.length;i++){
          	 $scope.grandblcount  += $scope.blcountgrandtotal[i];
          	 }*/
               $scope.d20out.push($scope.grandd20out);
               $scope.d40out.push($scope.grandd40out);
               $scope.feererout.push($scope.grandfeererout);
               $scope.tuesout.push($scope.grandtuesout);
               $scope.vard20.push($scope.grandvard20);
               $scope.vard40.push($scope.grandvard40);
               $scope.varr40.push($scope.grandvarr40);
               $scope.varteus.push($scope.grandvarteus);
              // $scope.blcount.push($scope.grandblcount);
  	      }
  	     else {
  	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
  	    	
         	}
  	  cusAccLi+='<tbody><tr style="border: 2px solid;"><td style="width: 4%; color: black;text-align: center;">'+index+'</td> <td style="width:48%; color: black;   text-align: left;"><li class=\'child\' style = "list-style-type: none; margin: 0;padding: 0;"  id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a> '+calend+' </td><td style="    width:4%;color: black;">'+this.dry20+'</td><td style="    width: 4%;color: black;">'+this.dry40+'</td><td style="    width:4%;color: black;">'+this.reefer+'</td><td style="    width: 4%;color: black;">'+this.teus+'</td><td style="    width: 4%;color: black;background-color:bisque;">'+this.dry20out+'</td><td style="    width: 4%;color: black;background-color:bisque;">'+this.dry40out+'</td><td style="    width: 4%;color: black;background-color:bisque;">'+this.reeferout+'</td><td style="    width: 4%;color: black;background-color:bisque;">'+this.teusout+'</td><td style="    width: 4%;color: black;background-color:lavender;">'+this.vard20+'</td><td style="    width: 4%;color: black;background-color:lavender;">'+this.vard40+'</td><td style="    width: 4%;color: black;background-color:lavender;">'+this.varr40+'</td><td style="    width:4%;color: black;background-color:lavender;">'+this.varteus+'</td></tr></tbody>';
              	  
                 });                  
              }
            
         });
         
         var cusAccLitemp = '<table  id="dettableOutLook" style="border:2px solid black;">';
         var cusAccULend='</table></ul>';
         var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;
         
         return str;
     }
    $scope.d20grandout = $scope.d20out.at(-1)
    $scope.d40grandout = $scope.d40out.at(-1)
     $scope.feerergrandout = $scope.feererout.at(-1)
      $scope.tuesgrandout = $scope.tuesout.at(-1)
   
   //  $scope.blcountgrand = $scope.blcount.at(-1)       
     $scope.vard20grand = $scope.vard20.at(-1);
    $scope.vard40grand = $scope.vard40.at(-1);
    $scope.varr40grand = $scope.varr40.at(-1);
    $scope.varteusgrand = $scope.varteus.at(-1);
     
     
     
       $('document').ready(function(){
       loadAcctHeadDataNewInactiveCust($scope.terrCode); 
     });
   
   function loadAcctHeadDataNewInactiveCust(territorycode){
	   var grpHeadVal = '<ul> <li class=\'parent\' id='+$scope.terrCode+' ><a style="color: black;>'+$scope.terrCode+'</a></li>';
   	   
   	    grpHeadVal+=fetchAccountHeadDataInactiveCust(territorycode.trim());
        var str=grpHeadVal.replace('undefined', '');
       
       $('.tree2').append(str);
       $('.tree2 li').each(function() {
           if($(this).children('ul') ) {
               $(this).addClass('parent');
           }
       });

       $('.tree2 li.parent > a').click( function( ) {
           $(this).parent().toggleClass( 'active' );
           $(this).parent().children( 'ul' ).slideToggle( 'fast' );
       });
       
       $('.tree2 li.child> a').click( function() {
    	   
    	   $scope.custCode = this.parentNode.id;
    	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
         window.open(url);
    
       });
       
       $('.child1').click( function() {
    	   $scope.salesId = this.parentNode.id.replace("<span","");
    	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
         				.open({
         					scope : $scope,
         					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
         					controller : $controller(
         							'salescanlendarCtrl',
         							{
         								$scope:$scope,
         								$stateParams:$stateParams,
         								toaster:toaster,
         								$rootScope:$rootScope,
         								$http:$http, 
         								$location:$location,
         								ngDialog:ngDialog, 
         								logger:logger, 
         								$controller:$controller,
         								utilsService:utilsService,
         								$state:$state,
         								sharedProperties:sharedProperties,
         								$filter:$filter,
         								$window:$window,
         								validationService:validationService,
         								
         							}),
         					className : 'ngdialog-theme-plain',
         					showClose : false,
         					showClose : false,
         					closeByDocument : false,
         					closeByEscape : false,

         				});
         	

			});
    	  
    	 
    
       });
       
       // Contact mode
       
       $('.child2').click( function() {
    	   $scope.customerCode = this.id.replace("<span","");
    	 
    	  
    	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
    	  
    	 
    
       });
       
       $('#all').click( function() {                
           $('.tree2 li').each(function(){
               $(this).toggleClass('active');
               
               $(this).children('ul').slideToggle('fast');
           });
       });     
}
    
    
   
	
	 $scope.accountHeadListReefer=[];
	 $scope.accountHeadListDry=[];
    function fetchAccountHeadDataInactiveCust(territoryCode){
       var strAccLi, strAccULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryCode', territoryCode);
       $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               $scope.accountHeadList = datas.chartList;
               
               $.each($scope.accountHeadList, function() {
                   //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                   strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a  style="color: black;" >'+this.salesName+'</a>';
                    salesHeadStr=customerDataInactiveCust(this.salesCode);
                   strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                   
               }); 
            }
       });
       
       var strAccULend='</ul>';
       var s=strAccULstart+strAccLi+strAccULend;
       
       return s;
   }
    
  function customerDataInactiveCust(salesPerson){
	  
	   var conditionHead = '';
	   var conditionBody = '';
	   var dry20grandCust = 0;
       var dry40grandCust = 0;
       var reefergrandCust = 0;
       var tuesgrandCust = 0;
       var blcountgrandCust = 0;
       
        $scope.grandd20Cust=0;
        $scope.grandd40Cust=0;
        $scope.grandfeererCust=0;
        $scope.grandtuesCust=0;
        $scope.grandblcountCust=0;
        
	      if($scope.type == "Import"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">DO</th>'
	      }else if($scope.type == "Export"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	      }else if ($scope.type == "Cross Trade"){   
             conditionHead = '<th   colspan = "1" style="width: 5%;">BL</th>';
          }
       else {
      conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	
       }
	   var cusAccLi, cusULstart='';
	   cusAccLi, cusULstart='<ul><table id="headtableInactiveCust" style="border:1px  black;"> <thead><tr><th colspan = "1"  style="width: 5%;">S.NO</th><th colspan = "2" style="width: 30%;">CUSTOMER</th><th colspan = "1" style="width: 5%;">Dry 20 units</th><th colspan = "1" style="width: 5%;">Dry 40 units</th><th   colspan = "1" style="width: 5%;">RF 40 units</th><th   colspan = "1" style="width: 5%;">TEU</th>'+conditionHead+'</tr></thead></table>';
      
      
       var frmData=new FormData();        
       frmData.append('salesPerson', salesPerson);
       frmData.append('year', $scope.year);
       frmData.append('month', $scope.month);
       frmData.append('territoryCode', $scope.terrCode);
       frmData.append('type',$scope.type);
       
         $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getSalesPersonInactiveCust",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
			   $scope.accountHeadList =[];
               
             
				$scope.accountHeadList = datas.chartList;   
			   
			   
                
                 
               var index = 0;
               var index1 = 0;
  $.each($scope.accountHeadList, function() {
	index++;
	
	if($scope.type == "Import"){
		$scope.flag = true;
        conditionBody ='<td style="  width: 5%;color: black;">'+this.blcount+'</td>'
    }else if($scope.type == "Export"){
       conditionBody ='<td style="  width: 5%;color: red;">'+this.blcount+'</td>'
    }else if ($scope.type == "Cross Trade"){   
       conditionBody = '<td style="  width: 5%;color: red;">'+this.blcount+'</td>';
    }else {
	   conditionBody=	'<td style="  width: 5%;color: black;">'+this.blcount+'</td>';
	}
	
	  if (this.customerName == 'Total'){
 	   	 var calend = '';
 		  index = '';
 		  index1 = '';
 		 dry20grandCust = this.dry20
         dry40grandCust = this.dry40
         reefergrandCust = this.reefer
         tuesgrandCust = this.teus
         blcountgrandCust = this.blcount
         
         $scope.d20grandtotalCust.push(dry20grandCust);
         $scope.d40grandtotalCust.push(dry40grandCust);
         $scope.feerergrandtotalCust.push(reefergrandCust);
         $scope.tuesgrandtotalCust.push(tuesgrandCust);
         $scope.blcountgrandtotalCust.push(blcountgrandCust);
         
         for(let i=0;i<$scope.d20grandtotalCust.length;i++){
        	 $scope.grandd20Cust  += $scope.d20grandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.d40grandtotalCust.length;i++){
        	 $scope.grandd40Cust  += $scope.d40grandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.feerergrandtotalCust.length;i++){
        	 $scope.grandfeererCust  += $scope.feerergrandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.tuesgrandtotalCust.length;i++){
        	 $scope.grandtuesCust  += $scope.tuesgrandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.blcountgrandtotalCust.length;i++){
        	 $scope.grandblcountCust  += $scope.blcountgrandtotalCust[i];
        	 }
             $scope.d20Cust.push($scope.grandd20Cust);
             $scope.d40Cust.push($scope.grandd40Cust);
             $scope.reeferCust.push($scope.grandfeererCust);
             $scope.tuesCust.push($scope.grandtuesCust);
             $scope.blcountCust.push($scope.grandblcountCust);
	   }else {
	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
	   }
       	  
		cusAccLi+='<tbody><tr><td style="width: 5%; color: black;text-align: center;">'+index+'</td> <td style="width: 30%; color: black;   text-align: left;"><li class=\'child\' style = "list-style-type: none; margin: 0;padding: 0;"  id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a> '+calend+' </td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td>'+conditionBody+'</tr></tbody></li>';
       
       });                  
           
            }
          
       });
       var cusAccLitemp = '<table  id="dettableInactiveCust" style="border:2px solid black;">';
       
       if($scope.accountHeadList.length==0){
		   
		 cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	   }
	   
       var cusAccULend='</table></ul>';
       var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;
       
       return str;
   }
  $scope.d20grandCust = $scope.d20Cust.at(-1)
  $scope.d40grandCust = $scope.d40Cust.at(-1)
  $scope.reefergrandCust = $scope.reeferCust.at(-1)
  $scope.tuesgrandCust = $scope.tuesCust.at(-1)
  $scope.blcountgrandCust = $scope.blcountCust.at(-1)
     
  
   
 
  $scope.exportExcel = function(){
 	$scope.territoryExcel.terriCusWeek = true;
   	   	 $http.post('app/territory/ExportExcel', $scope.territoryExcel).success(function(response) {
   	                if(response){
  	                    
  	                    $("#terriEx").bind('click', function() {
  	                    });
  	                    $('#terriEx').simulateClick('click');
  	                    logger.logSuccess("Exported successfully!");
  	                }else{
  	                    logger.logError("Failed to export");
  	                }
  	                
  	            }).error(function(response) {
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
 
 
      

 $scope.cancel = function (){
	 $state.go("app.crm.territory.territoryList");
 }


});
    
    
//LOCATION VIEW


app.controller('territoryLoctCtrl', function($scope,$stateParams,toaster, $rootScope, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,
		validationService,$controller,$filter) {

    $scope.offsetCount = 0;
   $scope.limitCount = 1000;
   $scope.rowCollection = [];
   $scope.displayedCollection = [];
   $scope.itemsByPage = 150;
   $scope.numPages=0                        
   
   $scope.locationcode = $location.search().location;
   //$scope.headValue = toUpperCase
   $scope.month = $location.search().month;
   $scope.year = $location.search().year;
   $scope.type = $location.search().type;
   $scope.propCode = $location.search().propCode;

   
   $scope.groupHeadList=[];
   $scope.subGroupHeadList=[];
   $scope.accountHeadList=[];
   $scope.strGrpHeadList='';
   $scope.strSubGrpHeadList='';
   $scope.filePath='';
   $scope.d20grandtotal = [];
   $scope.d40grandtotal = [];
   $scope.feerergrandtotal = [];
   $scope.tuesgrandtotal = [];
   
   $scope.d20grandtotalout = [];
   $scope.d40grandtotalout = [];
   $scope.feerergrandtotalout = [];
   $scope.tuesgrandtotalout = [];
   $scope.vard20grandtotal = [];
   $scope.vard40grandtotal = [];
   $scope.varr40grandtotal = [];
   $scope.varteusgrandtotal = [];
   
   $scope.blcountgrandtotal = [];
   $scope.d20 = [];
   $scope.d40 = [];
   $scope.feerer = [];
   $scope.tues = [];
   
   $scope.d20out = [];
   $scope.d40out = [];
   $scope.feererout = [];
   $scope.tuesout = [];
   $scope.vard20 = [];
   $scope.vard40 = [];
   $scope.varr40 = [];
   $scope.varteus = [];
   $scope.blcount = [];
   $scope.flag = false;
   
   
   $scope.d20grandtotalCust = [];
   $scope.d40grandtotalCust = [];
   $scope.feerergrandtotalCust = [];
   $scope.tuesgrandtotalCust = [];  
   $scope.blcountgrandtotalCust = [];
	   
   $scope.d20Cust = [];
   $scope.d40Cust = [];
   $scope.reeferCust = [];
   $scope.tuesCust = [];  
   $scope.blcountCust = [];
   
    $scope.territoryExcel = {
	
 	location :$scope.locationcode,
	month: $scope.month ,
	year: $scope.year,
    locFlag: '',
    type : $scope.type,
 }
   
    if(localStorage.getItem('territoryObj')!=null && localStorage.getItem('territoryObj')!=undefined){
		$scope.territoryObj = JSON.parse(localStorage.getItem('territoryObj'));
		
  		$scope.location1 = " Location: "+   $scope.locationcode;
		$scope.year1 = "Year: "+$scope.year;
		$scope.month1 = "Month: "+ $scope.month;
		$scope.type1 = "Type: "+$scope.type;
		
	}
   
   $scope.territory={
		sizeType:''
		}
   $scope.sizeTypeList = [ {
	      id : 'Dry',
	      text : 'Dry'
	   }, {
	      id : 'Reefer',
	      text : 'Reefer'
	   }, {
	      id : 'All',
	      text : 'All'
	   },];
	   
   //var salesHeadStr = '';
  
    var count = 0;
    var count1 = 0;
    var countOutlook = 0;
    var count1Outlook = 0;
    $scope.acctList=[];
    $scope.typeFlag='All';          
	$scope.$watch('territory.sizeType', function(newValue, oldValue) {
		if(newValue!='' && newValue!=null && newValue!=undefined){
		  $scope.typeFlag=newValue;
		  
		  
		  for(var j=0;j<$scope.acctList.length ; j++){
		   var table = document.getElementById('headtableLocation'+(j+1));
		   var detail = document.getElementById('dettableLocation'+(j+1));
		   var tableoutlook = document.getElementById('headtableLocationOutLook'+(j+1));
		   var detailOutLook = document.getElementById('dettableLocationOutLook'+(j+1));
		   
		   $scope.tuesgrand=0;
		   $scope.tuesgrandout=0;
		   $scope.varteusgrand=0;
		   
		 if($scope.typeFlag == "Dry"){
			 
		//ACTUALS
			var row = '';
		    var row1 = '';
		    
			 for(var i=0;i<table.rows.length; i++){
				 row  = table.rows[i];
				 
				 row.cells[4].style.display = 'none';
				 
				 row.cells[2].style.display = 'table-cell';
				 row.cells[3].style.display = 'table-cell';
			 }
			 
			  var index =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  
				 row1  = detail.rows[i];
				 row1.style.display = '';
				
				if(row1.cells[0].innerText !='No Records Found'){
					
				 
				 if(parseInt(row1.cells[2].innerText) > 0 || parseInt(row1.cells[3].innerText) > 0){
				 
				    index++;
				    if(row1.cells[1].innerText !='Total'){
					   row1.cells[0].innerText =index;	
					}else{
					   row1.cells[0].innerText ="";
					}
				   
				    row1.cells[5].innerText = (parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2)+"";
				    if(row1.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2);
				    }
				    row1.cells[4].style.display = 'none';
				    row1.cells[2].style.display = 'table-cell';
				    row1.cells[3].style.display = 'table-cell';
				   
				}else{
				   row1.style.display = 'none';
				   
				}
			   }
			 }
			
			//OUTLOOK 
			 for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				 
				 var rowhdr2  = tableoutlook.rows[0];
				 
                 rowhdr2.cells[2].setAttribute("colspan", 3);
                 rowhdr2.cells[3].setAttribute("colspan", 3);
                 rowhdr2.cells[4].setAttribute("colspan", 3);

				 row2.cells[2].style.display = 'table-cell';
				 row2.cells[3].style.display = 'table-cell';
				 row2.cells[4].style.display = 'none';
				 
				 row2.cells[6].style.display = 'table-cell';
				 row2.cells[7].style.display = 'table-cell';
				 row2.cells[8].style.display = 'none';
				 
				 row2.cells[10].style.display = 'table-cell';
				 row2.cells[11].style.display = 'table-cell';
				 row2.cells[12].style.display = 'none';
				 
				 //row2.cells[10].style.width  = '2.8%';
                // row2.cells[11].style.width  = '2.8%';
                 //row2.cells[13].style.width  = '2.8%';

				  
				 
			 }
			 
			 var indexoutlook=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				 row3.style.display = '';
				
			if(row3.cells[0].innerText !='No Records Found'){
				 
				 if(parseInt(row3.cells[2].innerText) > 0 || parseInt(row3.cells[3].innerText) > 0){
				 
				    indexoutlook++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				    row3.cells[5].innerText = (parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2)+"";
				    row3.cells[9].innerText = (parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2)+"";
				    row3.cells[13].innerText = (parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2)+"";
				    
				    if(row3.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2);
				     $scope.tuesgrandout +=(parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2);
				     $scope.varteusgrand +=(parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'table-cell';
				    row3.cells[3].style.display = 'table-cell';
				    row3.cells[4].style.display = 'none';
				    
				    row3.cells[6].style.display = 'table-cell';
				    row3.cells[7].style.display = 'table-cell';
				    row3.cells[8].style.display = 'none';
				    
				    row3.cells[10].style.display = 'table-cell';
				    row3.cells[11].style.display = 'table-cell';
				    row3.cells[12].style.display = 'none';
				}else{
				   row3.style.display = 'none';
				   
				}
			   }
			  }
			  
			  
		}else if($scope.typeFlag == "Reefer"){
			
		 //ACTUALS
			 var row = '';
		     var row1 = '';
		     
		  
			 for(var i=0;i<table.rows.length; i++){
				 row  = table.rows[i];
				 
				 row.cells[2].style.display = 'none';
				 row.cells[3].style.display = 'none';
				 
				 row.cells[4].style.display = 'table-cell';//for dry
			 }
			 
			  var index1 =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  row1  = detail.rows[i];
				  row1.style.display = '';
				 
				if(row1.cells[0].innerText !='No Records Found'){
					 
				 if(parseInt(row1.cells[4].innerText) > 0){
				    
				    index1++;
				    if(row1.cells[1].innerText !='Total'){
					  row1.cells[0].innerText =index1;	
					}else{
					  row1.cells[0].innerText ="";
					}
					
					row1.cells[5].innerText = (parseInt(row1.cells[4].innerText)*2)+"";
					if(row1.cells[1].innerText !='Total'){
					 $scope.tuesgrand +=(parseInt(row1.cells[4].innerText)*2);
					}
					
				 	row1.cells[2].style.display = 'none';
				 	row1.cells[3].style.display = 'none';
				    row1.cells[4].style.display = 'table-cell';
				}else{
					row1.style.display = 'none';
					
				}
			  }
			 }  
			 
		 //OUTLOOK 
			for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				 var rowhdr2  = tableoutlook.rows[0];
				 
                 rowhdr2.cells[2].setAttribute("colspan", 2);
                 rowhdr2.cells[3].setAttribute("colspan", 2);
                 rowhdr2.cells[4].setAttribute("colspan", 2);

				 row2.cells[2].style.display = 'none';
				 row2.cells[3].style.display = 'none';
				 row2.cells[4].style.display = 'table-cell';
				 
				 row2.cells[6].style.display = 'none';
				 row2.cells[7].style.display = 'none';
				 row2.cells[8].style.display = 'table-cell';
				 
				 row2.cells[10].style.display = 'none';
				 row2.cells[11].style.display = 'none';
				 row2.cells[12].style.display = 'table-cell';
				 
				 //row2.cells[12].style.width  = '3%';
                 //row2.cells[13].style.width  = '3%';
				  
				 
			 }
			 
			 var indexoutlook1=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				 row3.style.display = '';
				
				if(row3.cells[0].innerText !='No Records Found'){  
					
				 if(parseInt(row3.cells[4].innerText) > 0){
				    indexoutlook1++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook1;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				    row3.cells[5].innerText = (parseInt(row3.cells[4].innerText)*2)+"";
				    row3.cells[9].innerText = (parseInt(row3.cells[8].innerText)*2)+"";
				    row3.cells[13].innerText = (parseInt(row3.cells[12].innerText)*2)+"";
				    
				    if(row3.cells[1].innerText !='Total'){
				      $scope.tuesgrand +=(parseInt(row3.cells[4].innerText)*2);
				      $scope.tuesgrandout +=(parseInt(row3.cells[8].innerText)*2);
				      $scope.varteusgrand +=(parseInt(row3.cells[12].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'none';
				    row3.cells[3].style.display = 'none';
				    row3.cells[4].style.display = 'table-cell';
				    
				    row3.cells[6].style.display = 'none';
				    row3.cells[7].style.display = 'none';
				    row3.cells[8].style.display = 'table-cell';
				    
				    row3.cells[10].style.display = 'none';
				    row3.cells[11].style.display = 'none';
				    row3.cells[12].style.display = 'table-cell';
				}else{
					row3.style.display = 'none';
					
				}
			   }
			 }
		}else{
			  var row = '';
		      var row1 = '';
			 
			 for(var i=0;i<table.rows.length; i++){
				  row  = table.rows[i];
				 
				 row.cells[2].style.display = 'table-cell';
				 row.cells[3].style.display = 'table-cell';
				 row.cells[4].style.display = 'table-cell';
			 }
			  var index2 =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  row1  = detail.rows[i];
				    row1.style.display = '';
				  
				  if(row1.cells[0].innerText !='No Records Found'){
				    index2++;
				    if(row1.cells[1].innerText !='Total'){
					  row1.cells[0].innerText =index2;	
					}else{
					  row1.cells[0].innerText ="";
					}
				    
				    row1.cells[5].innerText = (parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2 + parseInt(row1.cells[4].innerText)*2)+"";
				    if(row1.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2 + parseInt(row1.cells[4].innerText)*2);
				    }
				    row1.cells[2].style.display = 'table-cell';
				 	row1.cells[3].style.display = 'table-cell';
				    row1.cells[4].style.display = 'table-cell';
				    
				    //row1.style.display = 'table-cell';
				}
			} 
			 
			 
			  
		 //OUTLOOK 
			for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				 
				 var rowhdr2  = tableoutlook.rows[0];
				 
                 rowhdr2.cells[2].setAttribute("colspan", 4);
                 rowhdr2.cells[3].setAttribute("colspan", 4);
                 rowhdr2.cells[4].setAttribute("colspan", 4);

				 row2.cells[2].style.display = 'table-cell';
				 row2.cells[3].style.display = 'table-cell';
				 row2.cells[4].style.display = 'table-cell';
				 
				 row2.cells[6].style.display = 'table-cell';
				 row2.cells[7].style.display = 'table-cell';
				 row2.cells[8].style.display = 'table-cell';
				 
				 row2.cells[10].style.display = 'table-cell';
				 row2.cells[11].style.display = 'table-cell';
				 row2.cells[12].style.display = 'table-cell';
				 
				 //row2.cells[10].style.width  = '2%';
                 //row2.cells[11].style.width  = '2%';
                 //row2.cells[12].style.width  = '2%';
                 //row2.cells[13].style.width  = '2%';
				  
				 
			 }
			 
			  var indexoutlook2=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				 row3.style.display = '';
				 
				if(row3.cells[0].innerText !='No Records Found'){	 
				    indexoutlook2++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook2;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				   
				   row3.cells[5].innerText = (parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2 + parseInt(row3.cells[4].innerText)*2)+"";
				   row3.cells[9].innerText = (parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2 + parseInt(row3.cells[8].innerText)*2)+"";
				   row3.cells[13].innerText = (parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2+parseInt(row3.cells[12].innerText)*2)+"";
				    
				  
				    
				    if(row3.cells[1].innerText !='Total'){
				      $scope.tuesgrand +=(parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2 + parseInt(row3.cells[4].innerText)*2);
				      $scope.tuesgrandout +=(parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2 + parseInt(row3.cells[8].innerText)*2);
				      $scope.varteusgrand +=(parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2+parseInt(row3.cells[12].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'table-cell';
				    row3.cells[3].style.display = 'table-cell';
				    row3.cells[4].style.display = 'table-cell';
				    
				    row3.cells[6].style.display = 'table-cell';
				    row3.cells[7].style.display = 'table-cell';
				    row3.cells[8].style.display = 'table-cell';
				    
				    row3.cells[10].style.display = 'table-cell';
				    row3.cells[11].style.display = 'table-cell';
				    row3.cells[12].style.display = 'table-cell';
				  }
			    }
			 }
		 }
		  
		 // loadAcctHeadDataNew($scope.terrCode);
		
	  }
	}); 
   
   
   $('document').ready(function(){
       loadAcctHeadDataNew($scope.locationcode); 
       loadAcctHeadDataNewOutlook($scope.locationcode); 
       loadAcctHeadDataNewInactiveCust($scope.locationcode); 
   });
   
   function loadAcctHeadDataNew(locationcode){
	   var grpHeadVal = '<ul> <li class=\'parent\' id='+$scope.locationcode+' ><a style="color: black;>'+$scope.locationcode+'</a></li>';
   	   
   	    grpHeadVal+=fetchAccountHeadData(locationcode.trim());
        var str=grpHeadVal.replace('undefined', '');
       
       $('.tree').append(str);
       $('.tree li').each(function() {
           if($(this).children('ul') ) {
               $(this).addClass('parent');
           }
       });

       $('.tree li.parent > a').click( function( ) {
           $(this).parent().toggleClass( 'active' );
           $(this).parent().children( 'ul' ).slideToggle( 'fast' );
       });
       
       $('.tree li.child> a').click( function() {
    	   
    	   $scope.custCode = this.parentNode.id;
    	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
         window.open(url);
    
       });
       
       $('.child1').click( function() {
    	   $state.go('app.crm.salesplancalend.add',{tenantid:$stateParams.tenantid});
    	   //$scope.salesId = this.parentNode.id.replace("<span","");
    	  /* $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
         				.open({
         					scope : $scope,
         					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
         					controller : $controller(
         							'salescanlendarCtrl',
         							{
         								$scope:$scope,
         								$stateParams:$stateParams,
         								toaster:toaster,
         								$rootScope:$rootScope,
         								$http:$http, 
         								$location:$location,
         								ngDialog:ngDialog, 
         								logger:logger, 
         								$controller:$controller,
         								utilsService:utilsService,
         								$state:$state,
         								sharedProperties:sharedProperties,
         								$filter:$filter,
         								$window:$window,
         								validationService:validationService,
         								
         							}),
         					className : 'ngdialog-theme-plain',
         					showClose : false,
         					showClose : false,
         					closeByDocument : false,
         					closeByEscape : false,

         				});
         	

			});
    	  */
    	 
    
       });
       
       // Contact mode
       
       $('.child2').click( function() {
    	   $scope.customerCode = this.id.replace("<span","");
    	 
    	  
    	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
    	  
    	 
    
       });
       
       $('#all').click( function() {                
           $('.tree li').each(function(){
               $(this).toggleClass('active');
               
               $(this).children('ul').slideToggle('fast');
           });
       });     
}
    
    
   
/*   function fetchSubGroupHeadData(territoryHead){
       var strSgLI, strSgULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryHead', territoryHead);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getTerritory",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.subGroupHeadList = datas.chartList;
               $.each($scope.subGroupHeadList, function() {
            	   strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a style="color: black;">'+this.territoryCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                  // var acctHeadStr=fetchAccountHeadData(this.territoryCode);  
                    var salesHeadStr=customerData(this.territoryCode);                    
                   strSgLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                });                  
            }           
       });
        var strSgULend='</ul>';
       var strSubGrpULele=strSgULstart+strSgLI+strSgULend;
       
       return strSubGrpULele;
   }*/
 
    function fetchAccountHeadData(locationcode){
       var strAccLi, strAccULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('locationcode', locationcode);
       frmData.append('propCode', $scope.propCode);
        $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getTerritoryCodeBaseLoc",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.accountHeadList = datas.chartList;
               $scope.acctList= datas.chartList;
               $.each($scope.accountHeadList, function() {
                   //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                   strAccLi+='<li class=\'parent\' id='+this.territoryCode+' ><a  style="color: black;" >'+this.territoryCode+'</a>';
                   var tericode=fetchSalesData(this.territoryCode);                    
                   strAccLi+=tericode.replace('undefined', '')+'</li>'; 
                   
               });                  
            }
          
       });
       
       var strAccULend='</ul>';
       var s=strAccULstart+strAccLi+strAccULend;
       
       return s;
   }


function fetchSalesData(territoryCode){
       var strAccLi, strAccULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryCode', territoryCode);
       $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.accountHeadList = datas.chartList;
               $.each($scope.accountHeadList, function() {
				   count++;
				   count1++;
				   //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                   strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a  style="color: black;" >'+this.salesName+'</a>';
                   var salesHeadStr=customerData(this.salesCode,territoryCode);                    
                   strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                   
               });                  
            }
          
       });
       
       var strAccULend='</ul>';
       var s=strAccULstart+strAccLi+strAccULend;
       
       return s;
   }



    
  function customerData(salesPerson,territoryCode){
	  var conditionHead = '';
	   var conditionBody = '';
	   var dry20grand = 0;
       var dry40grand = 0;
       var reefergrand = 0;
       var tuesgrand = 0;
       var blcountgrand = 0;
        $scope.grandd20=0;
        $scope.grandd40=0;
        $scope.grandfeerer=0;
        $scope.grandtues=0;
        $scope.grandblcount=0;
	      if($scope.type == "Import"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">DO</th>'
	      }else if($scope.type == "Export"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	      }else if ($scope.type == "Cross Trade"){   
             conditionHead = '<th   colspan = "1" style="width: 5%;">BL</th>';
          }
       else {
      conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	
       }
	   var cusAccLi, cusULstart='<ul><table  id="headtableLocation'+count+'" style="border:1px solid black;"> <thead><tr><th colspan = "1"  style="width: 5%;">S.NO</th><th colspan = "2" style="width: 30%;">CUSTOMER</th><th colspan = "1" style="width: 5%;">Dry 20 units</th><th colspan = "1" style="width: 5%;">Dry 40 units</th><th   colspan = "1" style="width: 5%;">RF 40 units</th><th   colspan = "1" style="width: 5%;">TEU</th>'+conditionHead+'</tr></thead></table>';
       console.log('karthika'+count);
       console.log(cusULstart);
       var frmData=new FormData();        
       frmData.append('salesPerson', salesPerson);
       frmData.append('year', $scope.year);
       frmData.append('month', $scope.month);
       frmData.append('territoryCode', territoryCode);
       frmData.append('type',$scope.type);
       frmData.append('location',$scope.locationcode);
       
       
         $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getSalesPerson",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               $scope.accountHeadList = datas.chartList;
               var index = 0;
              
               $.each($scope.accountHeadList, function() {
	index++;
	
	if($scope.type == "Import"){
		$scope.flag = true;
        conditionBody ='<td style="  width: 5%;color: black;">'+this.blcount+'</td>'
    }else if($scope.type == "Export"){
       conditionBody ='<td style="  width: 5%;color: red;">'+this.blcount+'</td>'
    }else if ($scope.type == "Cross Trade"){   
       conditionBody = '<td style="  width: 5%;color: red;">'+this.blcount+'</td>';
    }
    else {
	
conditionBody=	'<td style="  width: 5%;color: black;">'+this.blcount+'</td>';
	
}
	
	     if (this.customerName == 'Total'){
 	   	 var calend = '';
 		  index = '';
 		 dry20grand = this.dry20
         dry40grand = this.dry40
         reefergrand = this.reefer
         tuesgrand = this.teus
         blcountgrand = this.blcount
         
         $scope.d20grandtotal.push(dry20grand);
         $scope.d40grandtotal.push(dry40grand);
         $scope.feerergrandtotal.push(reefergrand);
         $scope.tuesgrandtotal.push(tuesgrand);
         $scope.blcountgrandtotal.push(blcountgrand);
         
         for(let i=0;i<$scope.d20grandtotal.length;i++){
        	 $scope.grandd20  += $scope.d20grandtotal[i];
        	 }
         
         for(let i=0;i<$scope.d40grandtotal.length;i++){
        	 $scope.grandd40  += $scope.d40grandtotal[i];
        	 }
         
         for(let i=0;i<$scope.feerergrandtotal.length;i++){
        	 $scope.grandfeerer  += $scope.feerergrandtotal[i];
        	 }
         
         for(let i=0;i<$scope.tuesgrandtotal.length;i++){
        	 $scope.grandtues  += $scope.tuesgrandtotal[i];
        	 }
         
         for(let i=0;i<$scope.blcountgrandtotal.length;i++){
        	 $scope.grandblcount  += $scope.blcountgrandtotal[i];
        	 }
             $scope.d20.push($scope.grandd20);
             $scope.d40.push($scope.grandd40);
             $scope.feerer.push($scope.grandfeerer);
             $scope.tues.push($scope.grandtues);
             $scope.blcount.push($scope.grandblcount);
	      }
	     else {
	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
	    	
       	}
	     cusAccLi+='<tbody><tr><td style="width: 5%; color: black;text-align: center;">'+index+'</td> <td style="width: 30%; color: black;   text-align: left;"><li class=\'child\' style = "list-style-type: none; margin: 0;padding: 0;"  id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a> '+calend+' </td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td>'+conditionBody+'</tr></tbody></li>';
            	  
               });                  
            }
          
       });
       var cusAccLitemp = '<table  id="dettableLocation'+count1+'" style="border:2px solid black;">';
       console.log('karthika'+count1);
       console.log(cusAccLitemp);
       
       if($scope.accountHeadList.length==0){
		   
		 cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	   }
	   
       var cusAccULend='</table></ul>';
       var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;
       
       return str;
   }
  $scope.d20grand = $scope.d20.at(-1)
  $scope.d40grand = $scope.d40.at(-1)
   $scope.feerergrand = $scope.feerer.at(-1)
    $scope.tuesgrand = $scope.tues.at(-1)
     $scope.blcountgrand = $scope.blcount.at(-1)
     
     
     
     //Outlook
     function loadAcctHeadDataNewOutlook(locationcode){
	   var grpHeadVal = '<ul> <li class=\'parent\' id='+$scope.terrCode+' ><a style="color: black;>'+$scope.terrCode+'</a></li>';
 	   
	   grpHeadVal+=fetchAccountHeadDataOutlook(locationcode.trim());
      var str=grpHeadVal.replace('undefined', '');
     
     $('.tree1').append(str);
     $('.tree1 li').each(function() {
         if($(this).children('ul') ) {
             $(this).addClass('parent');
         }
     });

     $('.tree1 li.parent > a').click( function( ) {
         $(this).parent().toggleClass( 'active' );
         $(this).parent().children( 'ul' ).slideToggle( 'fast' );
     });
     
     $('.tree1 li.child> a').click( function() {
  	   
  	   $scope.custCode = this.parentNode.id;
  	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
       window.open(url);
  
     });
     
     $('.child1').click( function() {
  	   $scope.salesId = this.parentNode.id.replace("<span","");
  	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
       				.open({
       					scope : $scope,
       					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
       					controller : $controller(
       							'salescanlendarCtrl',
       							{
       								$scope:$scope,
       								$stateParams:$stateParams,
       								toaster:toaster,
       								$rootScope:$rootScope,
       								$http:$http, 
       								$location:$location,
       								ngDialog:ngDialog, 
       								logger:logger, 
       								$controller:$controller,
       								utilsService:utilsService,
       								$state:$state,
       								sharedProperties:sharedProperties,
       								$filter:$filter,
       								$window:$window,
       								validationService:validationService,
       								
       							}),
       					className : 'ngdialog-theme-plain',
       					showClose : false,
       					showClose : false,
       					closeByDocument : false,
       					closeByEscape : false,

       				});
       	

			});
  	  
  	 
  
     });
     
     // Contact mode
     
     $('.child2').click( function() {
  	   $scope.customerCode = this.id.replace("<span","");
  	 
  	  
  	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
  	  
  	 
  
     });
     
     $('#all').click( function() {                
         $('.tree1 li').each(function(){
             $(this).toggleClass('active');
             
             $(this).children('ul').slideToggle('fast');
         });
     });     
}
  
  function fetchAccountHeadDataOutlook(locationcode){
      var strAccLi, strAccULstart='<ul>';
      var frmData=new FormData();        
      frmData.append('locationcode', locationcode);
      frmData.append('propCode',$scope.propCode);
      $.ajax({
          type : "POST",
          url : 	$stateParams.tenantid+"/app/territory/getTerritoryCodeBaseLoc",
          data : frmData,
          async: false,
          contentType: false,
          processData: false,
          success : function(datas) {
              
              $scope.accountHeadList = datas.chartList;
              $.each($scope.accountHeadList, function() {
				   countOutlook++;
				   count1Outlook++;
                  //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                  strAccLi+='<li class=\'parent\' id='+this.territoryCode+' ><a  style="color: black;" >'+this.territoryCode+'</a>';
                  var tericode=fetchSalesDataOutlook(this.territoryCode);                    
                  strAccLi+=tericode.replace('undefined', '')+'</li>'; 
                  
              });                  
           }
         
      });
      
      var strAccULend='</ul>';
      var s=strAccULstart+strAccLi+strAccULend;
      
      return s;
  }

    
    function fetchSalesDataOutlook(territoryCode){
        var strAccLi, strAccULstart='<ul>';
        var frmData=new FormData();        
        frmData.append('territoryCode', territoryCode);
        $.ajax({
            type : "POST",
            url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
            data : frmData,
            async: false,
            contentType: false,
            processData: false,
            success : function(datas) {
                
                $scope.accountHeadList = datas.chartList;
                $.each($scope.accountHeadList, function() {
                    //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                    strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a  style="color: black;" >'+this.salesName+'</a>';
                    var salesHeadStr=customerDataOutlook(this.salesCode,territoryCode);                    
                    strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                    
                });                  
             }
           
        });
        
        var strAccULend='</ul>';
        var s=strAccULstart+strAccLi+strAccULend;
        
        return s;
    }
     
    
    function customerDataOutlook(salesPerson, territoryCode){
  	 // var conditionHead = '';
  	   //var conditionBody = '';
    	var d20grandout = 0;
         var dry40grandout = 0;
         var reefergrandout = 0;
         var tuesgrandout = 0;
       
         var vard20grand = 0;
         var vard40grand = 0;
         var varr40grand = 0;
         var varteusgrand = 0;
                  
          $scope.grandd20out = 0;
          $scope.grandd40out = 0;
          $scope.grandfeererout = 0;
          $scope.grandtuesout = 0;          
         
         
           $scope.grandvard20 = 0;
           $scope.grandvard40 = 0;
           $scope.grandvarr40 = 0;
           $scope.grandvarteus = 0;
          
  
         var cusAccLi, cusULstart='<ul><table id="headtableLocationOutLook'+countOutlook+'" style="border:1px solid black;"> <thead><tr><th style="width: 5%; color: black;text-align: center;"></th><th style="width: 35%; color: black;   text-align: left;"></th><th style="color: black;width: 20%;" colspan="4">ACTUALS</th><th style="color: black;background-color:bisque;width: 20%;" colspan="4">OUTLOOK</th><th style="color: black;background-color:lavender;width: 20%;" colspan="4">VARIANCE</th></tr><tr><th  style="width: 5%;">S.NO</th><th style="width: 35%;">CUSTOMER</th><th style="width: 5%;">Actual D20</th><th style="width: 5%;">Actual D40</th><th style="width: 5%;">Actual R40</th><th  style="width: 5%;">Actual Teus</th><th style="width: 5%;background-color:bisque;">Outlook D20</th><th style="width: 5%;background-color:bisque;">Outlook D40</th><th  style="width: 5%;background-color:bisque;">Outlook R40</th><th  style="width: 5%;background-color:bisque;">Outlook Teus</th><th  style="width: 5%;background-color:lavender;">Variance D20</th><th  style="width: 5%;background-color:lavender;">Variance D40</th><th  style="width: 5%;background-color:lavender;">Variance R40</th><th   style="width: 5%;background-color:lavender;">Variance Teus</th></tr></thead>';
         var frmData=new FormData();        
         frmData.append('salesPerson', salesPerson);
         frmData.append('year', $scope.year);
         frmData.append('month', $scope.month);
         frmData.append('territoryCode', territoryCode);
         frmData.append('type',$scope.type);  
         frmData.append('location',$scope.locationcode);
           $.ajax({
             type : "POST",
             url : 	$stateParams.tenantid+"/app/territory/getSalesPerson",
             data : frmData,
             async: false,
             contentType: false,
             processData: false,
             success : function(datas) {
                 $scope.accountHeadList = datas.chartList;
                 var index = 0;
                 $.each($scope.accountHeadList, function() {
                 index++;
  	
  	if (this.customerName == 'Total'){
   	   	 var calend = '';
   		  index = '';
   		d20grandout = this.dry20out
   		dry40grandout = this.dry40out
   		reefergrandout = this.reeferout
   		tuesgrandout = this.teusout
   		
   	
    // blcountgrand = this.blcount
     
     vard20grand = this.vard20
     vard40grand = this.vard40
     varr40grand = this.varr40
     varteusgrand = this.varteus
     
   
    // $scope.blcountgrandtotal.push(blcountgrand);
    
     
     
        
    //     $scope.blcount.push($scope.grandblcount);
  	
                    
           $scope.d20grandtotalout.push(d20grandout);
           $scope.d40grandtotalout.push(dry40grandout);
           $scope.feerergrandtotalout.push(reefergrandout);
           $scope.tuesgrandtotalout.push(tuesgrandout);
           
           $scope.vard20grandtotal.push(vard20grand);
           $scope.vard40grandtotal.push(vard40grand);
           $scope.varr40grandtotal.push(varr40grand);
           $scope.varteusgrandtotal.push(varteusgrand);
           
           for(let i=0;i<$scope.vard20grandtotal.length;i++){
            	 $scope.grandvard20  += $scope.vard20grandtotal[i];
            	 }
           
           for(let i=0;i<$scope.vard40grandtotal.length;i++){
          	 $scope.grandvard40  += $scope.vard40grandtotal[i];
          	 }
           
           
           for(let i=0;i<$scope.varr40grandtotal.length;i++){
          	 $scope.grandvarr40  += $scope.varr40grandtotal[i];
          	 }
           
           for(let i=0;i<$scope.varteusgrandtotal.length;i++){
          	 $scope.grandvarteus  += $scope.varteusgrandtotal[i];
          	 }
           
           for(let i=0;i<$scope.d20grandtotalout.length;i++){
          	 $scope.grandd20out  += $scope.d20grandtotalout[i];
          	 }
           
           for(let i=0;i<$scope.d40grandtotalout.length;i++){
          	 $scope.grandd40out  += $scope.d40grandtotalout[i];
          	 }
           
           for(let i=0;i<$scope.feerergrandtotalout.length;i++){
          	 $scope.grandfeererout  += $scope.feerergrandtotalout[i];
          	 }
           
           for(let i=0;i<$scope.tuesgrandtotalout.length;i++){
          	 $scope.grandtuesout += $scope.tuesgrandtotalout[i];
          	 }
           
          /* for(let i=0;i<$scope.blcountgrandtotal.length;i++){
          	 $scope.grandblcount  += $scope.blcountgrandtotal[i];
          	 }*/
               $scope.d20out.push($scope.grandd20out);
               $scope.d40out.push($scope.grandd40out);
               $scope.feererout.push($scope.grandfeererout);
               $scope.tuesout.push($scope.grandtuesout);
               $scope.vard20.push($scope.grandvard20);
               $scope.vard40.push($scope.grandvard40);
               $scope.varr40.push($scope.grandvarr40);
               $scope.varteus.push($scope.grandvarteus);
              // $scope.blcount.push($scope.grandblcount);
  	      }
  	     else {
  	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
  	    	
         	}
  	cusAccLi+='<tbody><tr style="border: 2px solid;"><td style="width: 5%; color: black;text-align: center;">'+index+'</td> <td style="width: 35%; color: black;   text-align: left;"><li class=\'child\' style = "list-style-type: none; margin: 0;padding: 0;"  id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a> '+calend+' </td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.dry20out+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.dry40out+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.reeferout+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.teusout+'</td><td style="    width: 5%;color: black;background-color:lavender;">'+this.vard20+'</td><td style="    width: 5%;color: black;background-color:lavender;">'+this.vard40+'</td><td style="    width: 5%;color: black;background-color:lavender;">'+this.varr40+'</td><td style="    width: 5%;color: black;background-color:lavender;">'+this.varteus+'</td></tr></tbody>';
              	  
                 });                  
              }
            
         });
         
         if($scope.accountHeadList.length==0){
		     cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	      }
	   
         var cusAccLitemp = '<table  id="dettableLocationOutLook'+count1Outlook+'" style="border:2px solid black;">';
         var cusAccULend='</table></ul>';
         var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;
         
         return str;
     }
    $scope.d20grandout = $scope.d20out.at(-1)
    $scope.d40grandout = $scope.d40out.at(-1)
     $scope.feerergrandout = $scope.feererout.at(-1)
      $scope.tuesgrandout = $scope.tuesout.at(-1)
    
    // $scope.blcountgrand = $scope.blcount.at(-1)       
     $scope.vard20grand = $scope.vard20.at(-1);
    $scope.vard40grand = $scope.vard40.at(-1);
    $scope.varr40grand = $scope.varr40.at(-1);
    $scope.varteusgrand = $scope.varteus.at(-1);
    
 
 
   function loadAcctHeadDataNewInactiveCust(locationcode){
	   var grpHeadVal = '<ul> <li class=\'parent\' id='+$scope.locationcode+' ><a style="color: black;>'+$scope.locationcode+'</a></li>';
   	   
   	    grpHeadVal+=fetchAccountHeadDataInactiveCust(locationcode.trim());
        var str=grpHeadVal.replace('undefined', '');
       
       $('.tree2').append(str);
       $('.tree2 li').each(function() {
           if($(this).children('ul') ) {
               $(this).addClass('parent');
           }
       });

       $('.tree2 li.parent > a').click( function( ) {
           $(this).parent().toggleClass( 'active' );
           $(this).parent().children( 'ul' ).slideToggle( 'fast' );
       });
       
       $('.tree2 li.child> a').click( function() {
    	   
    	   $scope.custCode = this.parentNode.id;
    	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
         window.open(url);
    
       });
       
       $('.child1').click( function() {
    	   $state.go('app.crm.salesplancalend.add',{tenantid:$stateParams.tenantid});
    	   //$scope.salesId = this.parentNode.id.replace("<span","");
    	  /* $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
         				.open({
         					scope : $scope,
         					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
         					controller : $controller(
         							'salescanlendarCtrl',
         							{
         								$scope:$scope,
         								$stateParams:$stateParams,
         								toaster:toaster,
         								$rootScope:$rootScope,
         								$http:$http, 
         								$location:$location,
         								ngDialog:ngDialog, 
         								logger:logger, 
         								$controller:$controller,
         								utilsService:utilsService,
         								$state:$state,
         								sharedProperties:sharedProperties,
         								$filter:$filter,
         								$window:$window,
         								validationService:validationService,
         								
         							}),
         					className : 'ngdialog-theme-plain',
         					showClose : false,
         					showClose : false,
         					closeByDocument : false,
         					closeByEscape : false,

         				});
         	

			});
    	  */
    	 
    
       });
       
       // Contact mode
       
       $('.child2').click( function() {
    	   $scope.customerCode = this.id.replace("<span","");
    	 
    	  
    	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
    	  
    	 
    
       });
       
       $('#all').click( function() {                
           $('.tree2 li').each(function(){
               $(this).toggleClass('active');
               
               $(this).children('ul').slideToggle('fast');
           });
       });     
}
    
    
   
/*   function fetchSubGroupHeadData(territoryHead){
       var strSgLI, strSgULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryHead', territoryHead);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getTerritory",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.subGroupHeadList = datas.chartList;
               $.each($scope.subGroupHeadList, function() {
            	   strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a style="color: black;">'+this.territoryCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                  // var acctHeadStr=fetchAccountHeadData(this.territoryCode);  
                    var salesHeadStr=customerData(this.territoryCode);                    
                   strSgLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                });                  
            }           
       });
        var strSgULend='</ul>';
       var strSubGrpULele=strSgULstart+strSgLI+strSgULend;
       
       return strSubGrpULele;
   }*/
 
    function fetchAccountHeadDataInactiveCust(locationcode){
       var strAccLi, strAccULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('locationcode', locationcode);
       frmData.append('propCode', $scope.propCode);
        $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getTerritoryCodeBaseLoc",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.accountHeadList = datas.chartList;
               $scope.acctList= datas.chartList;
               $.each($scope.accountHeadList, function() {
                   //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                   strAccLi+='<li class=\'parent\' id='+this.territoryCode+' ><a  style="color: black;" >'+this.territoryCode+'</a>';
                   var tericode=fetchSalesDataInactiveCust(this.territoryCode);                    
                   strAccLi+=tericode.replace('undefined', '')+'</li>'; 
                   
               });                  
            }
          
       });
       
       var strAccULend='</ul>';
       var s=strAccULstart+strAccLi+strAccULend;
       
       return s;
   }


function fetchSalesDataInactiveCust(territoryCode){
       var strAccLi, strAccULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryCode', territoryCode);
       $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.accountHeadList = datas.chartList;
               $.each($scope.accountHeadList, function() {
				   count++;
				   count1++;
				   //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                   strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a  style="color: black;" >'+this.salesName+'</a>';
                   var salesHeadStr=customerDataInactiveCust(this.salesCode,territoryCode);                    
                   strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                   
               });                  
            }
          
       });
       
       var strAccULend='</ul>';
       var s=strAccULstart+strAccLi+strAccULend;
       
       return s;
   }



    
  function customerDataInactiveCust(salesPerson,territoryCode){
	  var conditionHead = '';
	   var conditionBody = '';
	   var dry20grandCust = 0;
       var dry40grandCust = 0;
       var reefergrandCust = 0;
       var tuesgrandCust = 0;
       var blcountgrandCust = 0;
       
        $scope.grandd20Cust=0;
        $scope.grandd40Cust=0;
        $scope.grandfeererCust=0;
        $scope.grandtuesCust=0;
        $scope.grandblcountCust=0;
        
	      if($scope.type == "Import"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">DO</th>'
	      }else if($scope.type == "Export"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	      }else if ($scope.type == "Cross Trade"){   
             conditionHead = '<th   colspan = "1" style="width: 5%;">BL</th>';
          }
       else {
      conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	
       }
	   var cusAccLi, cusULstart='<ul><table  id="headtableLocationInactiveCust'+count+'" style="border:1px solid black;"> <thead><tr><th colspan = "1"  style="width: 5%;">S.NO</th><th colspan = "2" style="width: 30%;">CUSTOMER</th><th colspan = "1" style="width: 5%;">Dry 20 units</th><th colspan = "1" style="width: 5%;">Dry 40 units</th><th   colspan = "1" style="width: 5%;">RF 40 units</th><th   colspan = "1" style="width: 5%;">TEU</th>'+conditionHead+'</tr></thead></table>';
       console.log('karthika'+count);
       console.log(cusULstart);
       var frmData=new FormData();        
       frmData.append('salesPerson', salesPerson);
       frmData.append('year', $scope.year);
       frmData.append('month', $scope.month);
       frmData.append('territoryCode', territoryCode);
       frmData.append('type',$scope.type);
       
         $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getSalesPersonInactiveCust",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               $scope.accountHeadList = datas.chartList;
               var index = 0;
              
               $.each($scope.accountHeadList, function() {
	index++;
	
	if($scope.type == "Import"){
		$scope.flag = true;
        conditionBody ='<td style="  width: 5%;color: black;">'+this.blcount+'</td>'
    }else if($scope.type == "Export"){
       conditionBody ='<td style="  width: 5%;color: red;">'+this.blcount+'</td>'
    }else if ($scope.type == "Cross Trade"){   
       conditionBody = '<td style="  width: 5%;color: red;">'+this.blcount+'</td>';
    }
    else {
	
conditionBody=	'<td style="  width: 5%;color: black;">'+this.blcount+'</td>';
	
}
	
	     if (this.customerName == 'Total'){
 	   	 var calend = '';
 		  index = '';
 		 dry20grandCust = this.dry20
         dry40grandCust = this.dry40
         reefergrandCust = this.reefer
         tuesgrandCust = this.teus
         blcountgrandCust = this.blcount
         
         $scope.d20grandtotalCust.push(dry20grandCust);
         $scope.d40grandtotalCust.push(dry40grandCust);
         $scope.feerergrandtotalCust.push(reefergrandCust);
         $scope.tuesgrandtotalCust.push(tuesgrandCust);
         $scope.blcountgrandtotalCust.push(blcountgrandCust);
         
         for(let i=0;i<$scope.d20grandtotalCust.length;i++){
        	 $scope.grandd20Cust  += $scope.d20grandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.d40grandtotalCust.length;i++){
        	 $scope.grandd40Cust  += $scope.d40grandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.feerergrandtotalCust.length;i++){
        	 $scope.grandfeererCust  += $scope.feerergrandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.tuesgrandtotalCust.length;i++){
        	 $scope.grandtuesCust  += $scope.tuesgrandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.blcountgrandtotal.length;i++){
        	 $scope.grandblcount  += $scope.blcountgrandtotal[i];
        	 }
             $scope.d20Cust.push($scope.grandd20Cust);
             $scope.d40Cust.push($scope.grandd40Cust);
             $scope.reeferCust.push($scope.grandfeererCust);
             $scope.tuesCust.push($scope.grandtuesCust);
             $scope.blcountCust.push($scope.grandblcountCust);
	      }
	     else {
	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
	    	
       	}
	     cusAccLi+='<tbody><tr><td style="width: 5%; color: black;text-align: center;">'+index+'</td> <td style="width: 30%; color: black;   text-align: left;"><li class=\'child\' style = "list-style-type: none; margin: 0;padding: 0;"  id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a> '+calend+' </td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td>'+conditionBody+'</tr></tbody></li>';
            	  
               });                  
            }
          
       });
       var cusAccLitemp = '<table  id="dettableLocationInactiveCust'+count1+'" style="border:2px solid black;">';
       console.log('karthika'+count1);
       console.log(cusAccLitemp);
       
       if($scope.accountHeadList.length==0){
		   
		 cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	   }
	   
       var cusAccULend='</table></ul>';
       var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;
       
       return str;
   }
  $scope.d20grandCust = $scope.d20Cust.at(-1)
  $scope.d40grandCust = $scope.d40Cust.at(-1)
   $scope.reefergrandCust = $scope.reeferCust.at(-1)
    $scope.tuesgrandCust = $scope.tuesCust.at(-1)
     $scope.blcountgrandCust = $scope.blcountCust.at(-1)
     
     
     
  $scope.exportExcel = function(){
 	$scope.territoryExcel.locFlag = true;
 	$scope.territoryExcel.sizeType = $scope.territory.sizeType ;
 	
   	   	 $http.post('app/territory/ExportExcel', $scope.territoryExcel).success(function(response) {
   	                if(response){
  	                    
  	                    $("#terriEx").bind('click', function() {
  	                    });
  	                    $('#terriEx').simulateClick('click');
  	                    logger.logSuccess("Exported successfully!");
  	                }else{
  	                    logger.logError("Failed to export");
  	                }
  	                
  	            }).error(function(response) {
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
 
 
      

 $scope.cancel = function (){
	 $state.go("app.crm.territory.territoryList");
 }


});
    
    
    
    

app.controller('salescanlendarCtrl', function($scope,$stateParams,toaster, $rootScope, $http, $location,ngDialog, logger, $controller,utilsService,$state,sharedProperties,$filter,$window,validationService) {

	 $('#ap_fromDate').datetimepicker({
	        format : 'DD/MM/YYYY',
	        pickTime: false
	    });
	 
		
			//alert(todayDate);
	 
	$scope.defaultDate1 = new Date();
	$scope.evtList = [];
	$scope.truckSelectivity = [];
	$scope.truckListselected = '';
	$scope.customCustomerList=[];
	
	
	$scope.assignList = [];
	$http.get(
			$stateParams.tenantid
					+ '/salesPlan/getSelectivity').success(
			function(datas) {
				$scope.assignList = datas.selectivitybeanAgent;
			})
			
	
	 $scope.getCustomerTypeId = function(option) {
            return option.id;
        };

	$http
			.post(
					$stateParams.tenantid
							+ '/salesPlan/getSelectivity')
			.success(
					function(data) {
						if (data.success = true) {
							console.log(data);
							$scope.customerList = data.selectivitybean;
							$scope.empList = data.selectivitybeanEmp;
							$scope.locationList = data.selectivitybeanLoc;
							//$scope.customCustomerList =data.customCustomerList;
							$scope.salesPlan.lAssignList = data.selectivitybeanAgent;
						}
					});
	
	$http.get('/app/commonUtility/getcustomer').success(function(data) {

		$scope.customCustomerList = data.commonUtilityBean;

	});
	
	$scope.custid = $scope.custCode;
	
	$scope.cancelInvDtl = function() {
		ngDialog.close();
	}
	
	
	$scope.fetchSelectedCustomerName = function($model,salesPlan){
	      if($scope.customCustomerList.length>0){
	          angular.forEach($scope.customCustomerList, function(key,index){
	              if ($model === key.text){
	            	  salesPlan.customer_id = key.text;    
	              }else{
	            	  salesPlan.customer_id=$model;
	              }  
	          })
	            
	          
	      }else{
	    	  salesPlan.customer_id=$model;
	      }
	      return salesPlan.customer_id;
	    }
	
	

	$scope.modeList = [ {
		id : "Direct Meet",
		text : "Direct Meet"
	}, {
		id : "Phone",
		text : "Phone"
	}, {
		id : "Email",
		text : "Email"
	}

	]

	$http.post(
			$stateParams.tenantid
					+ '/salesPlan/calendarEvents').success(
			function(data) {
				if (data.success = true) {
					console.log(data);
					$scope.evtList = data.salesPlanCalender;
					$scope.loadCalValues();
				}
			});

	$scope.searchSalesPlan = function(salesPlan) {

		if ($scope.salesPlan.assigned_by != '') {
			$http
					.post(
							$stateParams.tenantid
									+ '/salesPlan/searchSalesPlan',
									$scope.salesPlan.assigned_by)
					.success(
							function(data) {
								if (data.success = true) {
									$scope.evtList = data.salesPlanCalender;
									$scope.loadCalValues();

								}
							})
		} else {
			logger.logError("Please Select Sales Person");
		}

	}

	$scope.truckViewId = '';

	$scope.loadCalValues = function() {
		$('#calendar').fullCalendar('destroy');
		$('#calendar')
				.fullCalendar(
						{
							schedulerLicenseKey : 'GPL-My-Project-Is-Open-Source',
							header : {
								left : 'prev,next today',
								center : 'title',
								right : 'month,agendaWeek,agendaDay,listWeek'
							},
							defaultDate : $scope.defaultDate1,
							navLinks : true, // can click
												// day/week
												// names to
												// navigate
												// views
							editable : false,
							eventLimit : true, // allow "more"
												// link when too
												// many events
							events : $scope.evtList,
							eventClick : function(calEvent,
									jsEvent, view) {
							

								$scope.truckViewId = calEvent.id;
								$scope.viewTruckEvents($scope,
										$http, ngDialog,
										logger, $injector,
										sharedProperties,
										toaster, $rootScope);
							},
							dayClick : function(date, allDay,
									jsEvent, view) {

								$http
										.post(
												$stateParams.tenantid
														+ '/truckSchedule/updateValue')
										.success(
												function(data) {
													if (data.success = true) {
													}
												});

								$scope.clickDate = date._d;
								
								  $scope.salesPlan.start_date =
								 $filter('date')($scope.clickDate,
								 "dd-MM-yyyy HH:mm");
								

								if ($("#calendar").hasClass(
										"modCalClass")) {
									$("#calendar").removeClass(
											"modCalClass");
								} else {
									$("#calendar").addClass(
											"modCalClass");
								}

								if ($(".accTruckEvt").hasClass(
										"modTrkEvt")) {
									$(".accTruckEvt")
											.removeClass(
													"modTrkEvt");
								} else {
									$(".accTruckEvt").addClass(
											"modTrkEvt");
								}

								$('#calendar').fullCalendar(
										'gotoDate',
										$scope.clickDate);
								$('.fc-agendaWeek-button')
										.click();

								$('#calendar').block({
									message : null
								});

							
							}

						});
	}
	var custId =$scope.custid;

	$scope.createTruckEvent = function($scope, $http, ngDialog,
			logger, $injector, sharedProperties, toaster,
			$rootScope) {
		$scope.myModalInstance = ngDialog.open({
			template : 'views/master/inventory/salesforecastingentry/crmsSalesPlanadd',
			scope : $scope,
			controller : $controller('crmSalesPlanAddCtrl', {
				$scope : $scope,
				data : $scope.salesPerson,
				$http : $http,
				ngDialog : ngDialog,
				logger : logger,
				$injector : $injector,
				sharedProperties : sharedProperties,
				toaster : toaster,
				$rootScope : $rootScope,
				custId:custId
			}),
			closeByEscape : false,
		})
	}

	$scope.viewTruckEvents = function($scope, $http, ngDialog,
			logger, $injector, sharedProperties, toaster,
			$rootScope) {
		ngDialog.open({
			template : 'views/master/calldetails/salesPlanAlert',
			scope : $scope,
			controller : $controller('crmSalesPlanAddCtrl', {
				$scope : $scope,
				data : $scope.salesPlan,
				$http : $http,
				ngDialog : ngDialog,
				logger : logger,
				$injector : $injector,
				sharedProperties : sharedProperties,
				toaster : toaster,
				$rootScope : $rootScope,
				custId:custId
				
			}),
			closeByEscape : false,
		})
	}
	$scope.truckViewList = [];
	$scope.truckView = {
		id : '',
		truck : '',
		start : '',
		end : '',
		fromLoc : '',
		toLoc : ''
	}

	$scope.updateCalendar = function() {

		$http.post(
				$stateParams.tenantid
						+ '/truckSchedule/searchTruck',
				$scope.truckListselected).success(
				function(data) {
					if (data.success = true) {
						$scope.evtList = data.salesPlanCalender;
						$scope.loadCalValues();
						var d = $filter('date')(
								$scope.trip.etd, "yyyy-mm-dd")
						var a = $scope.trip.etd;
						var x = a.split('/')
						var d = x[1] + '/' + x[0] + '/' + x[2]
						$('#calendar').fullCalendar('gotoDate',
								d);
						
					}
				});
	}

	app
			.controller(
					'crmSalesPlanAddCtrl',
					function($scope, $timeout, $stateParams,
							$filter, $rootScope, $http,
							$location, logger, $state, ngDialog,custId) {
						
						if ($scope.truckViewId != ''
								&& $scope.truckViewId != undefined) {
							$http
									.post(
											$stateParams.tenantid
													+ '/salesPlan/viewSelectedTruck',
											$scope.truckViewId)
									.success(
											function(data) {
												if (data.success = true) {
													$scope.truckViewList = data.salesPlanCalender;
													$scope.salesPlan.customer_id = $scope.truckViewList[0].customer_id.toString();
													$scope.salesPlan.activity = $scope.truckViewList[0].activity;
													$scope.salesPlan.cntry_id = $scope.truckViewList[0].cntry_id.toString();
													$scope.salesPlan.mode = $scope.truckViewList[0].mode;
													$scope.salesPlan.assigned_by = $scope.truckViewList[0].assigned_by.toString();
													$scope.salesPlan.remarks = $scope.truckViewList[0].remarks;
													$scope.salesPlan.id = $scope.truckViewList[0].id;

												}
											})
						}
					});

	$scope.cancel = function() {

		$('#calendar').unblock();
		$scope.trip.etd = '';
		$scope.trip.eta = '';
		$scope.trip.tripStartDate = '';
		$scope.trip.driverId = '';
		$scope.trip.workOrderNo = '';
		$http.post(
				$stateParams.tenantid
						+ '/truckSchedule/updateValue')
				.success(function(data) {
					if (data.success = true) {
					}
				});
		$('.fc-month-button').click();
		if ($("#calendar").hasClass("modCalClass")) {
			$("#calendar").removeClass("modCalClass");
		}

		if ($(".accTruckEvt").hasClass("modTrkEvt")) {
			$(".accTruckEvt").removeClass("modTrkEvt");
		}

	}

	
	var todayDate = new Date();
	
	  var today = new Date(), dd = today.getDate(), mm = today.getMonth()+1, h=today.getHours(), mi=today.getMinutes(), yyyy = today.getFullYear(); 
		if(dd<10)
		{ dd='0'+dd; } 
		if(mm<10)
		{ mm='0'+mm; } 
		if(h<10)
		{ h='0'+h; } 
		if(mi<10)
		{ mi='0'+mi; } 
		
		var todayDate = dd+'/'+mm+'/'+yyyy;
		
	$scope.reset = function() {
		$scope.trip.truckId = '';
		$scope.trip.tripNo = '';
		$scope.trip.trailerId = '';
		$scope.trip.fromLocation = '';
		$scope.trip.toLocation = '';
		$scope.trip.eta = '';
		$scope.trip.etd = '';
		$scope.trip.truckRegNo = '';
		$scope.trip.trailerNo = '';
		$scope.trip.truckTrailerMappingId = '';
		$scope.trip.tripStartDate = '';
		$scope.trip.driverId = '';
		$scope.trip.driverMappingId = '';
	}

	$scope.organisation = {};
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.tripReallocate = false;

	var lolId = $stateParams.lolId;
	var lodId = $stateParams.lodId;

	$scope.changeTrailerMapping = function(editid) {
		if ($scope.trip.truckTrailerMappingId != ''
				&& $scope.trip.truckTrailerMappingId != null) {
			$location.url($stateParams.tenantid
					+ '/trucktrailer/edit?rowid=' + editid);
		} else {
			logger.logError("Please Select Trailer!");
		}

	}

	$scope.trip = {
		truckId : '',
		tripNo : '',
		trailerId : '',
		fromLocation : '',
		toLocation : '',
		eta : '',
		etd : '',
		truckRegNo : '',
		trailerNo : '',
		truckTrailerMappingId : '',
		tripStartDate : '',
		driverId : [],
		driverMappingId : '',
		refId : '',
	

	}
	$scope.salesPlan = {
			customer_id:'',
			 activity:'',
			 cntry_id:'',
			 mode:'',
			 assigned_by:'',
			 remarks:'',
			 id:'',
			 lAssignList :[],
			 start_date:todayDate
	}
	if(custId!="" && custId!=undefined){
		$scope.salesPlan.customer_id=custId;
	}else{
		$scope.salesPlan.customer_id ='';
	}
	

	$scope.trip1 = {
		tripNo : '',
		fromLocation : '',
		toLocation : '',
		eta : '',
		etd : '',
		truckRegNo : '',
		trailerNo : '',
		driversName : ''

	}
	$scope.transportType = '';

	if (lolId != '' && lolId != null && lodId != ''
			&& lodId != null) {
		$scope.trip.fromLocation = lolId;
		$scope.trip.toLocation = lodId;
		$scope.tripReallocate = true;
	}

	$scope
			.$watchCollection(
					'[ trip.fromLocation,trip.toLocation]',
					function(newValue, oldValue) {
						if ($scope.trip.fromLocation != ""
								&& $scope.trip.fromLocation != undefined
								&& $scope.trip.toLocation != ""
								&& $scope.trip.toLocation != undefined) {
							$http
									.get(
											$stateParams.tenantid
													+ '/app/booking/getLocalOrTransit?fromLocation='
													+ $scope.trip.fromLocation
													+ '&toLocation='
													+ $scope.trip.toLocation)
									.success(
											function(datas) {
												$scope.transportType = datas.transportType;

											});

						}

					});

	// Truck Details
	$scope.trip1 = [];
	$scope.$watch('trip.truckId', function(newValue, oldValue) {

		if (newValue != '' && newValue != undefined) {

			$http.get(
					$stateParams.tenantid
							+ '/app/plantrip/truckid?truck_id='
							+ newValue).success(
					function(datas) {
						console.log(datas);

						$scope.trip1 = datas;

					}).error(function(data) {
				logger.logError("Unable to fetch");
			});

		}
	});
	
	$http
	.post(
			$stateParams.tenantid
					+ '/salesPlan/getSelectivity')
	.success(
			function(data) {
				if (data.success = true) {
					console.log(data);
					$scope.customerList = data.selectivitybean;
					$scope.empList = data.selectivitybeanEmp;
					$scope.locationList = data.selectivitybeanLoc;

				}
			});

	$scope.save = function(salesPlan, salesPlanForm) {
		/*if (new validationService()
				.checkFormValidity($scope.salesPlanForm)) {*/
			$http
					.post(
							$stateParams.tenantid
									+ '/salesPlan/add',
							$scope.salesPlan)
					.success(
							function(datas) {
								if (datas) {
									$('#calendar').unblock();
									logger
											.logSuccess("Saved Successfully!");
									ngDialog.close();
									$http
											.post(
													$stateParams.tenantid
															+ '/salesPlan/calendarEvents')
											.success(
													function(
															data) {
														if (data.success = true) {
															console.log(data);
															$scope.evtList = data.salesPlanCalender;
															$scope
																	.loadCalValues();
															var d = $filter(
																	'date')
																	(
																			$scope.trip.etd,
																			"yyyy-mm-dd")
															var a = $scope.trip.etd;
															var x = a
																	.split('/')
															var d = x[1]
																	+ '/'
																	+ x[0]
																	+ '/'
																	+ x[2]
															$(
																	'#calendar')
																	.fullCalendar(
																			'gotoDate',
																			d);

															if ($(
																	"#calendar")
																	.hasClass(
																			"modCalClass")) {
																$(
																		"#calendar")
																		.removeClass(
																				"modCalClass");
															}

															if ($(
																	".accTruckEvt")
																	.hasClass(
																			"modTrkEvt")) {
																$(
																		".accTruckEvt")
																		.removeClass(
																				"modTrkEvt");
															}
														}
													});
								} else {
									logger
											.logError("Error in save!");
								}

							})
							
							
							
							
							

		

	}
	
	$scope.update = function(salesPlan, salesPlanForm) {
		/*if (new validationService()
				.checkFormValidity($scope.salesPlanForm)) {*/
			$http
					.post(
							$stateParams.tenantid
									+ '/salesPlan/update',
							$scope.salesPlan)
					.success(
							function(datas) {
								if (datas) {
									$('#calendar').unblock();
									logger
											.logSuccess("Update Successfully!");
									$http
											.post(
													$stateParams.tenantid
															+ '/salesPlan/calendarEvents')
											.success(
													function(
															data) {
														if (data.success = true) {
															console.log(data);
															$scope.evtList = data.salesPlanCalender;
															$scope
																	.loadCalValues();
															var d = $filter(
																	'date')
																	(
																			$scope.trip.etd,
																			"yyyy-mm-dd")
															var a = $scope.trip.etd;
															var x = a
																	.split('/')
															var d = x[1]
																	+ '/'
																	+ x[0]
																	+ '/'
																	+ x[2]
															$(
																	'#calendar')
																	.fullCalendar(
																			'gotoDate',
																			d);

															if ($(
																	"#calendar")
																	.hasClass(
																			"modCalClass")) {
																$(
																		"#calendar")
																		.removeClass(
																				"modCalClass");
															}

															if ($(
																	".accTruckEvt")
																	.hasClass(
																			"modTrkEvt")) {
																$(
																		".accTruckEvt")
																		.removeClass(
																				"modTrkEvt");
															}
														}
													});
								} else {
									logger
											.logError("Error in save!");
								}

							})
							
							
							
							
							


	}

	$scope.getDropdownvalue = function() {
		$http
				.get(
						$stateParams.tenantid
								+ '/app/distance/getPort')
				.success(function(datas) {
					$scope.portList = datas.portList;
					console.log("HI");
					console.log(datas.portList);

				});

		$http.get(
				$stateParams.tenantid
						+ '/app/salesPlan/customerList')
				.success(function(datas) {
					$scope.truckList = datas.truckList;
					console.log(datas.truckList);

				});

	}
	$scope.trailerList = [];

	$("#driverListSelect").multiselect({
		maxHeight : 200,
		includeSelectAllOption : true,
		disableIfEmpty : true,
		enableCaseInsensitiveFiltering : true,
		onDropdownHide : function(event) {

		}
	});
	$(".multiselect").addClass(
			"width_100 input-sm line-height-5");

	$scope
			.$watchCollection(
					'[trip.truckId,trip.tripStartDate]',
					function(newValue, oldValue) {
						
						if (newValue != ''
								&& newValue != undefined) {
							if ($scope.trip.tripStartDate != ''
									&& $scope.trip.tripStartDate != undefined
									&& $scope.trip.truckId != ''
									&& $scope.trip.truckId != undefined) {

								$http
										.get(
												$stateParams.tenantid
														+ '/app/plantrip/getTrailerByTruck?truckCode='
														+ $scope.trip.truckId
														+ '&tripStartDate='
														+ $scope.trip.tripStartDate)
										.success(
												function(datas) {
													$scope.trailerList = datas.list;
													$scope.trip.truckTrailerMappingId = datas.mappingId;
													if (datas.trailerId != null) {
														$scope.trip.trailerId = datas.trailerId
																.toString();
													} else {
														$scope.trip.trailerId = '';
													}

													console
															.log(datas);
												})
										.error(function(datas) {
										});

								$http
										.get(
												$stateParams.tenantid
														+ '/app/plantrip/getDriverByTruck?truckId='
														+ $scope.trip.truckId
														+ '&tripDate='
														+ $scope.trip.tripStartDate)
										.success(
												function(datas) {

													$scope.driverList = datas.list;
													// $scope.trip.driverId=datas.list[0].id;
													console
															.log(datas);

													$timeout(
															function() {
																$(
																		'#driverListSelect')
																		.multiselect(
																				'deselectAll',
																				false);
																$(
																		'#driverListSelect')
																		.multiselect(
																				'updateButtonText');
																$(
																		"#driverListSelect")
																		.multiselect(
																				'rebuild');

															},
															2,
															false);
													$(
															"#multiselect-button")
															.addClass(
																	"width_100 input-sm line-height-5");

												})
										.error(function(datas) {
										});

							}

						}
					});

	$scope
			.$watchCollection(
					'[trip.truckId,trip.driverId]',
					function(newValue, oldValue) {
						
						if (newValue != ''
								&& newValue != undefined) {
							if ($scope.trip.driverId != ''
									&& $scope.trip.driverId != undefined
									&& $scope.trip.truckId != ''
									&& $scope.trip.truckId != undefined) {

								$http
										.get(
												$stateParams.tenantid
														+ '/app/plantrip/getMappingIdbyTruckDriver?truckId='
														+ parseInt($scope.trip.truckId)
														+ '&driverId='
														+ $scope.trip.driverId
														+ '&tripDate='
														+ $scope.trip.tripStartDate)
										.success(
												function(datas) {
													$scope.trip.driverMappingId = datas.driverMappingId;

													console
															.log(datas);
												})
										.error(function(datas) {
										});
							}

						}
					});

	$scope
			.$watch(
					'trip.trailerId',
					function(newValue, oldValue) {
						if (newValue != ''
								&& newValue != undefined) {
							if ($scope.trip.truckId != ''
									&& $scope.trip.truckId != undefined
									&& $scope.trip.truckTrailerMappingId != ''
									&& $scope.trip.truckTrailerMappingId != undefined) {

								$http
										.get(
												$stateParams.tenantid
														+ '/app/plantrip/autoGenTripNo?truckId='
														+ $scope.trip.truckId
														+ '&mappingId='
														+ $scope.trip.truckTrailerMappingId)
										.success(
												function(datas) {
													$scope.trip.tripNo = datas.autoGenTripNo;

													console
															.log(datas);
												})
										.error(function(datas) {
										});
							} else {
								logger
										.logError("Please Select Start Trip Date!");
							}
						} else {
							$scope.trip.tripNo = '';
						}
					});


	$scope.getDropdownvalue();

	$('#fromDate').datetimepicker({
		format : 'DD/MM/YYYY HH:MM'
	})

	$('#toDate').datetimepicker({
		format : 'DD/MM/YYYY  HH:MM'
	})

	$('#tripStartDate').datetimepicker({
		format : 'DD/MM/YYYY '
	})



});


app.controller('customerDetailsCtrl', function($scope,$stateParams,toaster, $rootScope, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,
		validationService) {

    $scope.offsetCount = 0;
   $scope.limitCount = 1000;
   $scope.rowCollection = [];
   $scope.displayedCollection = [];
   $scope.itemsByPage = 150;
   $scope.numPages=0                        
   $scope.isDelete=true; 
   
   
   
							$http.get('/app/territory/meetingdetails?customerCode='+ $scope.customerCode).success(
									function(datas) {
										$scope.rowCollection = datas.meetingDetails;

									})
						
   

 $scope.cancel = function (){

	   ngDialog.close();
 }


});




app.controller('territoryPopupCtrl', function($scope,$stateParams,toaster, $rootScope,location, region,  country, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,
		validationService, $timeout) {

    $scope.territory={
   		territoryCode:'',
   		region:'',
   		territoryHead:'',
   		territoryPerson:'',
   		created_by: '',
        created_date : '',
      modified_by: '',
   modified_date: '',
   		description:'',
   		
   };       
    
    $scope.territory.location=location;
    $scope.territory.region=region;
    $scope.territory.country=country;
    
   $scope.isEdit=false;
   $http.get('app/commonUtility/regionList').success(function(datas) {
   	console.log(datas);
       $scope.regionlist = datas.regionlCommonUtilityBean;
   });
   
   $http.get('app/territory/getTerritoryCode?location=' +location).success(function(datas) {
	   	console.log(datas);
	   	$scope.territory.territoryCode = datas.terriCode;
	   });
   
   $scope.$watch('territory.region',function(newValue, oldValue) {
		if (newValue != ''&& newValue != undefined) {
			$http.get('app/territory/countryList?region='+ newValue).success(
					function(datas) {
						$scope.regionval = newValue;
						$scope.countryList = datas;

					})
		} 
	});
   

   $scope.$watch('territory.country',function(newValue, oldValue) {
		if (newValue != ''&& newValue != undefined) {
   $http.post('app/territory/salesPersonTerritorylist?country='+ newValue).success(function(response) {
		
			$scope.employeeList = response.salespersonNew;
		
	});
	}
});	
   
   //save
   
   $scope.save  = function(form, territory) {
	   if (new validationService().checkFormValidity(form)) {
       
         	$http.post('app/territory/save', $scope.territory).success(function(result) {
                    
                       if (result.success == true) {
                    	   logger.logSuccess("Added Successfully!");
                    	   $timeout(function() {
                    		   window.location.reload();
                    	   
                    	   }, 1000);
                           $scope.closePop();
                          
 
                       } else {
                    	   if(result.message!="" && result.message!=null){
                    		   logger.logError(result.message);
                    	   }else{
                    		   logger.logError("Error in save");
                    	   }
                           
                         
                          
                       }
         	
                     
                   });
         	}
         	else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(form.$validationSummary), 5000, 'trustedHtml');
            }
                   
               
               
           

       
   };
   
   
   
   
   
   $scope.resetProfile = function(form){
		if($scope.isEdit){
			$scope.edit();

	   	}else{
	   		 $scope.territory={
			   		territoryCode:'',
			   		region:'',
			   		territoryHead:'',
			   		description:'',
			   		territoryPerson:''
			   };  
	   	} 
   }
  
  
  
  
      
   

});






app.controller('multipleCountryviewCtrl', function($scope,$stateParams,toaster, $rootScope, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,
		validationService,$controller,$filter) {

    $scope.offsetCount = 0;
   $scope.limitCount = 1000;
   $scope.rowCollection = [];
   $scope.displayedCollection = [];
   $scope.itemsByPage = 150;
   $scope.numPages=0                        
   var countryID = $location.search().country;
   $scope.month = $location.search().month;
   var regionID = $location.search().region;
   $scope.year = $location.search().year;
   $scope.type = $location.search().type;
   $scope.propCode = $location.search().propCode;

   $scope.country = countryID.split("-");
   $scope.region = regionID.split("-");
  
   //$scope.headValue = toUpperCase
   
   
    $scope.countryExcel = {
  	country :$scope.country[0],
  	region :$scope.region[0],
	month: $scope.month ,
	year: $scope.year,
    countryFlag: '',
    type: $scope.type,
    propCode:$scope.propCode
 }
   
   $scope.groupHeadList=[];
   $scope.subGroupHeadList=[];
   $scope.accountHeadList=[];
   $scope.strGrpHeadList='';
   $scope.strSubGrpHeadList='';
   $scope.filePath='';
   $scope.d20grandtotal = [];
   $scope.d40grandtotal = [];
   $scope.feerergrandtotal = [];
   $scope.tuesgrandtotal = [];
   
   $scope.d20grandtotalout = [];
   $scope.d40grandtotalout = [];
   $scope.feerergrandtotalout = [];
   $scope.tuesgrandtotalout = [];
   
   $scope.blcountgrandtotal = [];
   
   $scope.vard20grandtotal = [];
   $scope.vard40grandtotal = [];
   $scope.varr40grandtotal = [];
   $scope.varteusgrandtotal = [];
   $scope.d20 = [];
   $scope.d40 = [];
   $scope.feerer = [];
   $scope.tues = [];
   
   $scope.d20out = [];
   $scope.d40out = [];
   $scope.feererout = [];
   $scope.tuesout = [];
   $scope.vard20 = [];
   $scope.vard40 = [];
   $scope.varr40 = [];
   $scope.varteus = [];
   $scope.blcount = [];
   
   
   $scope.d20grandtotalCust = [];
   $scope.d40grandtotalCust = [];
   $scope.feerergrandtotalCust = [];
   $scope.tuesgrandtotalCust = [];  
   $scope.blcountgrandtotalCust = [];
	   
   $scope.d20Cust = [];
   $scope.d40Cust = [];
   $scope.reeferCust = [];
   $scope.tuesCust = [];  
   $scope.blcountCust = [];
   
   $scope.flag = false;
   
   if(localStorage.getItem('territoryObj')!=null && localStorage.getItem('territoryObj')!=undefined){
		$scope.territoryObj = JSON.parse(localStorage.getItem('territoryObj'));
		
		$scope.region1 =  "Region: "+$scope.territoryObj.region;
		$scope.country1 = "Country: "+$scope.country;
		$scope.territoryCode1 = "Territory Code: "+$scope.territoryObj.territoryCode;
		$scope.year1 = "Year: "+$scope.year;
		$scope.month1 = "Month: "+$scope.month;
		$scope.type1 = "Type: "+$scope.type;
		
	}
   
   
   $scope.territory={
		sizeType:''
		}
   $scope.sizeTypeList = [ {
	      id : 'Dry',
	      text : 'Dry'
	   }, {
	      id : 'Reefer',
	      text : 'Reefer'
	   }, {
	      id : 'All',
	      text : 'All'
	   },];
	   
   //var salesHeadStr = '';
  
    var count = 0;
    var count1 = 0;
    var countOutlook = 0;
    var count1Outlook = 0;
    $scope.acctList=[];
    $scope.typeFlag='All';          
	$scope.$watch('territory.sizeType', function(newValue, oldValue) {
		if(newValue!='' && newValue!=null && newValue!=undefined){
		  $scope.typeFlag=newValue;
		  
		  
		  for(var j=0;j<$scope.acctList.length ; j++){
		   var table = document.getElementById('headtableMultiCountry'+(j+1));
		   var detail = document.getElementById('dettableMultiCountry'+(j+1));
		   var tableoutlook = document.getElementById('headtableMultiCountryOutLook'+(j+1));
		   var detailOutLook = document.getElementById('dettableMultiCountryOutLook'+(j+1));
		   
		   $scope.tuesgrand=0;
		   $scope.tuesgrandout=0;
		   $scope.varteusgrand=0;
		   
		 if($scope.typeFlag == "Dry"){
			 
		//ACTUALS
			var row = '';
		    var row1 = '';
		    
			 for(var i=0;i<table.rows.length; i++){
				 row  = table.rows[i];
				 
				 row.cells[4].style.display = 'none';
				 
				 row.cells[2].style.display = 'table-cell';
				 row.cells[3].style.display = 'table-cell';
			 }
			 
			  var index =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  
				 row1  = detail.rows[i];
				 row1.style.display = '';
				
			if(row1.cells[0].innerText !='No Records Found'){
				 
				 if(parseInt(row1.cells[2].innerText) > 0 || parseInt(row1.cells[3].innerText) > 0){
				 
				    index++;
				    if(row1.cells[1].innerText !='Total'){
					   row1.cells[0].innerText =index;	
					}else{
					   row1.cells[0].innerText ="";
					}
				   
				    row1.cells[5].innerText = (parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2)+"";
				    if(row1.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2);
				    }
				    row1.cells[4].style.display = 'none';
				    row1.cells[2].style.display = 'table-cell';
				    row1.cells[3].style.display = 'table-cell';
				   
				}else{
				   row1.style.display = 'none';
				}
				}
			 }
			 
			//OUTLOOK 
			 for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				  var rowhdr2  = tableoutlook.rows[0];
				 
                 rowhdr2.cells[2].setAttribute("colspan", 3);
                 rowhdr2.cells[3].setAttribute("colspan", 3);
                 rowhdr2.cells[4].setAttribute("colspan", 3);
				
				 row2.cells[2].style.display = 'table-cell';
				 row2.cells[3].style.display = 'table-cell';
				 row2.cells[4].style.display = 'none';
				 
				 row2.cells[6].style.display = 'table-cell';
				 row2.cells[7].style.display = 'table-cell';
				 row2.cells[8].style.display = 'none';
				 
				 row2.cells[10].style.display = 'table-cell';
				 row2.cells[11].style.display = 'table-cell';
				 row2.cells[12].style.display = 'none';
				  
				 
			 }
			 
			 var indexoutlook=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				  row3.style.display = '';
				
				if(row3.cells[0].innerText !='No Records Found'){
					 
				 if(parseInt(row3.cells[2].innerText) > 0 || parseInt(row3.cells[3].innerText) > 0){
				 
				    indexoutlook++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				    row3.cells[5].innerText = (parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2)+"";
				    row3.cells[9].innerText = (parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2)+"";
				    row3.cells[13].innerText = (parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2)+"";
				    
				    if(row3.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2);
				     $scope.tuesgrandout +=(parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2);
				     $scope.varteusgrand +=(parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'table-cell';
				    row3.cells[3].style.display = 'table-cell';
				    row3.cells[4].style.display = 'none';
				    
				    row3.cells[6].style.display = 'table-cell';
				    row3.cells[7].style.display = 'table-cell';
				    row3.cells[8].style.display = 'none';
				    
				    row3.cells[10].style.display = 'table-cell';
				    row3.cells[11].style.display = 'table-cell';
				    row3.cells[12].style.display = 'none';
				}else{
				   row3.style.display = 'none';
				}
				}
			 }
			 
		  }else if($scope.typeFlag == "Reefer"){
			
		 //ACTUALS
			 var row = '';
		     var row1 = '';
		     
		  
			 for(var i=0;i<table.rows.length; i++){
				 row  = table.rows[i];
				 
				 row.cells[2].style.display = 'none';
				 row.cells[3].style.display = 'none';
				 
				 row.cells[4].style.display = 'table-cell';//for dry
			 }
			 
			  var index1 =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  row1  = detail.rows[i];
				  row1.style.display = '';
				
				if(row1.cells[0].innerText !='No Records Found'){
					  
				 if(parseInt(row1.cells[4].innerText) > 0){
				    
				    index1++;
				    if(row1.cells[1].innerText !='Total'){
					  row1.cells[0].innerText =index1;	
					}else{
					  row1.cells[0].innerText ="";
					}
					
					row1.cells[5].innerText = (parseInt(row1.cells[4].innerText)*2)+"";
					if(row1.cells[1].innerText !='Total'){
					 $scope.tuesgrand +=(parseInt(row1.cells[4].innerText)*2);
					}
					
				 	row1.cells[2].style.display = 'none';
				 	row1.cells[3].style.display = 'none';
				    row1.cells[4].style.display = 'table-cell';
				}else{
					row1.style.display = 'none';
				}
			   }
			 }  
			 
		 //OUTLOOK 
			for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				
				 var rowhdr2  = tableoutlook.rows[0];
				 
                 rowhdr2.cells[2].setAttribute("colspan", 2);
                 rowhdr2.cells[3].setAttribute("colspan", 2);
                 rowhdr2.cells[4].setAttribute("colspan", 2);
                 
				 row2.cells[2].style.display = 'none';
				 row2.cells[3].style.display = 'none';
				 row2.cells[4].style.display = 'table-cell';
				 
				 row2.cells[6].style.display = 'none';
				 row2.cells[7].style.display = 'none';
				 row2.cells[8].style.display = 'table-cell';
				 
				 row2.cells[10].style.display = 'none';
				 row2.cells[11].style.display = 'none';
				 row2.cells[12].style.display = 'table-cell';
				  
				 
			 }
			 
			 var indexoutlook1=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				  row3.style.display = '';
				
			if(row3.cells[0].innerText !='No Records Found'){
				  
				 if(parseInt(row3.cells[4].innerText) > 0){
				    indexoutlook1++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook1;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				    row3.cells[5].innerText = (parseInt(row3.cells[4].innerText)*2)+"";
				    row3.cells[9].innerText = (parseInt(row3.cells[8].innerText)*2)+"";
				    row3.cells[13].innerText = (parseInt(row3.cells[12].innerText)*2)+"";
				    
				    if(row3.cells[1].innerText !='Total'){
				      $scope.tuesgrand +=(parseInt(row3.cells[4].innerText)*2);
				      $scope.tuesgrandout +=(parseInt(row3.cells[8].innerText)*2);
				      $scope.varteusgrand +=(parseInt(row3.cells[12].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'none';
				    row3.cells[3].style.display = 'none';
				    row3.cells[4].style.display = 'table-cell';
				    
				    row3.cells[6].style.display = 'none';
				    row3.cells[7].style.display = 'none';
				    row3.cells[8].style.display = 'table-cell';
				    
				    row3.cells[10].style.display = 'none';
				    row3.cells[11].style.display = 'none';
				    row3.cells[12].style.display = 'table-cell';
				}else{
					row3.style.display = 'none';
				}
			   }
			 }
		 }else{
			  var row = '';
		      var row1 = '';
			 
			 for(var i=0;i<table.rows.length; i++){
				  row  = table.rows[i];
				 
				 row.cells[2].style.display = 'table-cell';
				 row.cells[3].style.display = 'table-cell';
				 row.cells[4].style.display = 'table-cell';
			 }
			  var index2 =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  row1  = detail.rows[i];
				    row1.style.display = '';
				
				if(row1.cells[0].innerText !='No Records Found'){    
				    index2++;
				    if(row1.cells[1].innerText !='Total'){
					  row1.cells[0].innerText =index2;	
					}else{
					  row1.cells[0].innerText ="";
					}
				    
				    row1.cells[5].innerText = (parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2 + parseInt(row1.cells[4].innerText)*2)+"";
				    if(row1.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2 + parseInt(row1.cells[4].innerText)*2);
				    }
				    row1.cells[2].style.display = 'table-cell';
				 	row1.cells[3].style.display = 'table-cell';
				    row1.cells[4].style.display = 'table-cell';
				    
				    //row1.style.display = 'table-cell';
				}
			 } 
			 
			 
			  
		 //OUTLOOK 
			for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				 var rowhdr2  = tableoutlook.rows[0];
				 
                 rowhdr2.cells[2].setAttribute("colspan", 4);
                 rowhdr2.cells[3].setAttribute("colspan", 4);
                 rowhdr2.cells[4].setAttribute("colspan", 4);
                 
				 row2.cells[2].style.display = 'table-cell';
				 row2.cells[3].style.display = 'table-cell';
				 row2.cells[4].style.display = 'table-cell';
				 
				 row2.cells[6].style.display = 'table-cell';
				 row2.cells[7].style.display = 'table-cell';
				 row2.cells[8].style.display = 'table-cell';
				 
				 row2.cells[10].style.display = 'table-cell';
				 row2.cells[11].style.display = 'table-cell';
				 row2.cells[12].style.display = 'table-cell';
				  
				 
			 }
			 
			  var indexoutlook2=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				   row3.style.display = '';
				
				if(row3.cells[0].innerText !='No Records Found'){   
					
				    indexoutlook2++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook2;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				   
				   row3.cells[5].innerText = (parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2 + parseInt(row3.cells[4].innerText)*2)+"";
				   row3.cells[9].innerText = (parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2 + parseInt(row3.cells[8].innerText)*2)+"";
				   row3.cells[13].innerText = (parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2+parseInt(row3.cells[12].innerText)*2)+"";
				    
				  
				    
				    if(row3.cells[1].innerText !='Total'){
				      $scope.tuesgrand +=(parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2 + parseInt(row3.cells[4].innerText)*2);
				      $scope.tuesgrandout +=(parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2 + parseInt(row3.cells[8].innerText)*2);
				      $scope.varteusgrand +=(parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2+parseInt(row3.cells[12].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'table-cell';
				    row3.cells[3].style.display = 'table-cell';
				    row3.cells[4].style.display = 'table-cell';
				    
				    row3.cells[6].style.display = 'table-cell';
				    row3.cells[7].style.display = 'table-cell';
				    row3.cells[8].style.display = 'table-cell';
				    
				    row3.cells[10].style.display = 'table-cell';
				    row3.cells[11].style.display = 'table-cell';
				    row3.cells[12].style.display = 'table-cell';
				}
			 }
			  
			  
			  
		  }
		  
		 // loadAcctHeadDataNew($scope.terrCode);
		}
	  }
	}); 
   
   
   $('document').ready(function(){
       loadAcctHeadDataNew($scope.country[0]); 
       loadAcctHeadDataNewOutlook($scope.country[0]); 
       loadAcctHeadDataNewInActiveCust($scope.country[0]);
       
       
   });
   
   function loadAcctHeadDataNew(country){
	   var grpHeadVal ='<ul> <li class=\'parent\' id='+$scope.country[0].toUpperCase()+' ><a style="color: black;>'+$scope.country[0].toUpperCase()+'</a></li>';
	   grpHeadVal+=fetchGroupHeadList(country.trim(),$scope.region[0].trim());
       
       var str=grpHeadVal.replace('undefined', '');
       
       $('.tree').append(str);
       $('.tree li').each(function() {
           if($(this).children('ul') ) {
               $(this).addClass('parent');
           }
       });

       $('.tree li.parent > a').click( function( ) {
           $(this).parent().toggleClass( 'active' );
           $(this).parent().children( 'ul' ).slideToggle( 'fast' );
       });
       
       $('.tree li.child> a').click( function() {
    	   
    	   $scope.custCode = this.parentNode.id;
    	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
         window.open(url);
    
       });
       
       $('.child1').click( function() {
    	   $scope.salesId = this.parentNode.id.replace("<span","");
    	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
         				.open({
         					scope : $scope,
         					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
         					controller : $controller(
         							'salescanlendarCtrl',
         							{
         								$scope:$scope,
         								$stateParams:$stateParams,
         								toaster:toaster,
         								$rootScope:$rootScope,
         								$http:$http, 
         								$location:$location,
         								ngDialog:ngDialog, 
         								logger:logger, 
         								$controller:$controller,
         								utilsService:utilsService,
         								$state:$state,
         								sharedProperties:sharedProperties,
         								$filter:$filter,
         								$window:$window,
         								validationService:validationService,
         								
         							}),
         					className : 'ngdialog-theme-plain',
         					showClose : false,
         					showClose : false,
         					closeByDocument : false,
         					closeByEscape : false,

         				});
         	

			});
    	  
    	 
    
       });
       
       // Contact mode
       
       $('.child2').click( function() {
    	   $scope.customerCode = this.id.replace("<span","");
    	 
    	  
    	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
    	  
    	 
    
       });
       
       $('#all').click( function() {                
           $('.tree li').each(function(){
               $(this).toggleClass('active');
               
               $(this).children('ul').slideToggle('fast');
           });
       });     
}

   
   function fetchGroupHeadList(country,region){
       var strLI, strULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('country', country);
       frmData.append('region', region);
       $.ajax({
    	   type: "POST",
           url : $stateParams.tenantid+"/app/territory/getTerritoryHeadCounNew",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.groupHeadList = datas.chartList;;
               $.each($scope.groupHeadList, function() {
                   strLI+='<li class=\'parent\' id='+this.headName+' ><a style="color: black;">'+this.headName+'</a>';
                   var subgrpData=fetchTerritoryLocation(this.headCode);
                   strLI+=subgrpData.replace('undefined', '')+'</li>';
               });              
            }
          
       });
       var strULend='</ul>';
       var strGrpHeadULEle=strULstart+strLI+strULend;
         
   
   return strGrpHeadULEle;
}
   
   function fetchTerritoryLocation(territoryHead){
       var strLocLI, strLocULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryHead', territoryHead);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getlocationTerrHead",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.terrLocation = datas.chartList;
               $.each($scope.terrLocation, function() {
            	   strLocLI+='<li class=\'parent\' id='+this.locationCode+' ><a  style="color: black;" >'+this.locationCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchSubGroupHeadData(this.locationCode);                    
                   strLocLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strLocULend='</ul>';
       var strLocULele=strLocULstart+strLocLI+strLocULend;
       
       return strLocULele;
   }
   
   
   function fetchSubGroupHeadData(locationcode){
       var strSgLI, strSgULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('locationcode', locationcode);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getTerritoryCodeBaseLoc",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.subGroupHeadList = datas.chartList;
               $scope.acctList=$scope.acctList.concat(datas.chartList);

               $.each($scope.subGroupHeadList, function() {
            	   strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a  style="color: black;" >'+this.territoryCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchAccountHeadData(this.territoryCode);                    
                   strSgLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strSgULend='</ul>';
       var strSubGrpULele=strSgULstart+strSgLI+strSgULend;
       
       return strSubGrpULele;
   }
 
    
   function fetchAccountHeadData(territoryCode){
       var strAccLi, strAccULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryCode', territoryCode);
       $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.accountHeadList = datas.chartList;
               $.each($scope.accountHeadList, function() {
				   count++;
                   count1++;
                   //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                   strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a style="color: black;">'+this.salesName+'</a>';
                   var salesHeadStr=customerData(this.salesCode);                    
                   strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                   
               });                  
            }
          
       });
       
       var strAccULend='</ul>';
       var s=strAccULstart+strAccLi+strAccULend;
       
       return s;
   }
   
   function customerData(salesPerson){
	   var conditionHead = '';
	   var conditionBody = '';
	   var dry20grand = 0;
       var dry40grand = 0;
       var reefergrand = 0;
       var tuesgrand = 0;
       var blcountgrand = 0;
        $scope.grandd20=0;
        $scope.grandd40=0;
        $scope.grandfeerer=0;
        $scope.grandtues=0;
        $scope.grandblcount=0;
        
       
	      if($scope.type == "Import"){
	    	  $scope.flag = true;
	          conditionHead ='<th   colspan = "1" style="width: 5%;">DO</th>'
	      }else if($scope.type == "Export"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	      }else if ($scope.type == "Cross Trade"){   
             conditionHead = '<th   colspan = "1" style="width: 5%;">BL</th>';
          }
       else {
      conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	
       }
	
       var cusAccLi, cusULstart='<ul><table id="headtableMultiCountry'+count+'" style="border:1px solid black;"> <thead><tr><th colspan = "1"  style="width: 5%;">S.NO</th><th colspan = "2" style="width: 30%;">CUSTOMER</th><th colspan = "1" style="width: 5%;">Dry 20 units</th><th colspan = "1" style="width: 5%;">Dry 40 units</th><th   colspan = "1" style="width: 5%;">RF 40 units</th><th   colspan = "1" style="width: 5%;">TEU</th>'+conditionHead+'</tr></thead></table>';
       var frmData=new FormData();  
       frmData.append('salesPerson', salesPerson);
       frmData.append('year', $scope.year);
       frmData.append('month', $scope.month);
       frmData.append('country', $scope.country[0]);
       frmData.append('type', $scope.type);
         $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getSalesPersonCoun",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
                $scope.accountHeadList = datas.chartList;
                var index = 0;
               $.each($scope.accountHeadList, function() {
	     
	        index++;
	       
	         
	         
	   if (this.customerName == 'Total'){
 	   	 var calend = '';
 		  index = '';
 		 dry20grand = this.dry20
         dry40grand = this.dry40
         reefergrand = this.reefer
         tuesgrand = this.teus
         blcountgrand = this.blcount
         
         $scope.d20grandtotal.push(dry20grand);
         $scope.d40grandtotal.push(dry40grand);
         $scope.feerergrandtotal.push(reefergrand);
         $scope.tuesgrandtotal.push(tuesgrand);
         $scope.blcountgrandtotal.push(blcountgrand);
         
         for(let i=0;i<$scope.d20grandtotal.length;i++){
        	 $scope.grandd20  += $scope.d20grandtotal[i];
        	 }
         
         for(let i=0;i<$scope.d40grandtotal.length;i++){
        	 $scope.grandd40  += $scope.d40grandtotal[i];
        	 }
         
         for(let i=0;i<$scope.feerergrandtotal.length;i++){
        	 $scope.grandfeerer  += $scope.feerergrandtotal[i];
        	 }
         
         for(let i=0;i<$scope.tuesgrandtotal.length;i++){
        	 $scope.grandtues  += $scope.tuesgrandtotal[i];
        	 }
         
         for(let i=0;i<$scope.blcountgrandtotal.length;i++){
        	 $scope.grandblcount  += $scope.blcountgrandtotal[i];
        	 }
             $scope.d20.push($scope.grandd20);
             $scope.d40.push($scope.grandd40);
             $scope.feerer.push($scope.grandfeerer);
             $scope.tues.push($scope.grandtues);
             $scope.blcount.push($scope.grandblcount);
 	      }
	     else {
	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
	    	
       	}
	 
            	   cusAccLi+='<tbody><tr><td style="width: 5%; color: black;text-align: center;">'+index+'</td><td style="width: 30%; color: black;   text-align: left;"><li class=\'child\' "  style = "list-style-type: none; margin: 0;padding: 0;" id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a>'+calend+'</td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td><td style="  width: 5%;color: black;">'+this.blcount+'</td></tr></tbody></li>';
            	     
               });                  
            }
          
       });
    
     if($scope.accountHeadList.length==0){
		   
		 cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	   }
	      
       var cusAccLitemp = '<table  id="dettableMultiCountry'+count1+'" style="border:2px solid black;">';
       var cusAccULend='</ul>';
       var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;

       return str;
   }
   
   $scope.d20grand = $scope.d20.at(-1)
    $scope.d40grand = $scope.d40.at(-1)
     $scope.feerergrand = $scope.feerer.at(-1)
      $scope.tuesgrand = $scope.tues.at(-1)
       $scope.blcountgrand = $scope.blcount.at(-1)
       
       //outlook
       function loadAcctHeadDataNewOutlook(country){
	   var grpHeadVal = '<ul> <li class=\'parent\' id='+$scope.terrCode+' ><a style="color: black;>'+$scope.terrCode+'</a></li>';
  	   
	   grpHeadVal+=fetchGroupHeadListOutlook(country.trim(),$scope.region[0].trim());
       var str=grpHeadVal.replace('undefined', '');
      
      $('.tree1').append(str);
      $('.tree1 li').each(function() {
          if($(this).children('ul') ) {
              $(this).addClass('parent');
          }
      });

      $('.tree1 li.parent > a').click( function( ) {
          $(this).parent().toggleClass( 'active' );
          $(this).parent().children( 'ul' ).slideToggle( 'fast' );
      });
      
      $('.tree1 li.child> a').click( function() {
   	   
   	   $scope.custCode = this.parentNode.id;
   	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
        window.open(url);
   
      });
      
      $('.child1').click( function() {
   	   $scope.salesId = this.parentNode.id.replace("<span","");
   	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
        				.open({
        					scope : $scope,
        					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
        					controller : $controller(
        							'salescanlendarCtrl',
        							{
        								$scope:$scope,
        								$stateParams:$stateParams,
        								toaster:toaster,
        								$rootScope:$rootScope,
        								$http:$http, 
        								$location:$location,
        								ngDialog:ngDialog, 
        								logger:logger, 
        								$controller:$controller,
        								utilsService:utilsService,
        								$state:$state,
        								sharedProperties:sharedProperties,
        								$filter:$filter,
        								$window:$window,
        								validationService:validationService,
        								
        							}),
        					className : 'ngdialog-theme-plain',
        					showClose : false,
        					showClose : false,
        					closeByDocument : false,
        					closeByEscape : false,

        				});
        	

			});
   	  
   	 
   
      });
      
      // Contact mode
      
      $('.child2').click( function() {
   	   $scope.customerCode = this.id.replace("<span","");
   	 
   	  
   	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
   	  
   	 
   
      });
      
      $('#all').click( function() {                
          $('.tree1 li').each(function(){
              $(this).toggleClass('active');
              
              $(this).children('ul').slideToggle('fast');
          });
      });     
}
   
   function fetchGroupHeadListOutlook(country,region){
       var strLI, strULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('country', country);
       frmData.append('region', region);
       $.ajax({
    	   type: "POST",
           url : $stateParams.tenantid+"/app/territory/getTerritoryHeadCounNew",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.groupHeadList = datas.chartList;;
               $.each($scope.groupHeadList, function() {
                   strLI+='<li class=\'parent\' id='+this.headName+' ><a style="color: black;">'+this.headName+'</a>';
                   var subgrpData=fetchTerritoryLocationOutlook(this.headCode);
                   strLI+=subgrpData.replace('undefined', '')+'</li>';
               });              
            }
          
       });
       var strULend='</ul>';
       var strGrpHeadULEle=strULstart+strLI+strULend;
         
   
   return strGrpHeadULEle;
}
   
   function fetchTerritoryLocationOutlook(territoryHead){
       var strLocLI, strLocULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryHead', territoryHead);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getlocationTerrHead",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.terrLocation = datas.chartList;
               $.each($scope.terrLocation, function() {
            	   strLocLI+='<li class=\'parent\' id='+this.locationCode+' ><a  style="color: black;" >'+this.locationCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchSubGroupHeadDataOutlook(this.locationCode);                    
                   strLocLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strLocULend='</ul>';
       var strLocULele=strLocULstart+strLocLI+strLocULend;
       
       return strLocULele;
   }
   
   
   function fetchSubGroupHeadDataOutlook(locationcode){
       var strSgLI, strSgULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('locationcode', locationcode);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getTerritoryCodeBaseLoc",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.subGroupHeadList = datas.chartList;
               $.each($scope.subGroupHeadList, function() {
            	   strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a  style="color: black;" >'+this.territoryCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchAccountHeadDataOutlook(this.territoryCode);                    
                   strSgLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strSgULend='</ul>';
       var strSubGrpULele=strSgULstart+strSgLI+strSgULend;
       
       return strSubGrpULele;
   }
 
    
     
     function fetchAccountHeadDataOutlook(territoryCode){
         var strAccLi, strAccULstart='<ul>';
         var frmData=new FormData();        
         frmData.append('territoryCode', territoryCode);
         $.ajax({
             type : "POST",
             url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
             data : frmData,
             async: false,
             contentType: false,
             processData: false,
             success : function(datas) {
                 
                 $scope.accountHeadList = datas.chartList;
                 $.each($scope.accountHeadList, function() {
					 countOutlook++;
                     count1Outlook++;
                     //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                     strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a  style="color: black;" >'+this.salesName+'</a>';
                     var salesHeadStr=customerDataOutlook(this.salesCode);                    
                     strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                     
                 });                  
              }
            
         });
         
         var strAccULend='</ul>';
         var s=strAccULstart+strAccLi+strAccULend;
         
         return s;
     }
     //getSalesPersonCoun
      

     function customerDataOutlook(salesPerson){
   	 // var conditionHead = '';
   	   //var conditionBody = '';
     	var d20grandout = 0;
          var dry40grandout = 0;
          var reefergrandout = 0;
          var tuesgrandout = 0;
          
          var vard20grand = 0;
          var vard40grand = 0;
          var varr40grand = 0;
          var varteusgrand = 0;
                   
           $scope.grandd20out = 0;
           $scope.grandd40out = 0;
           $scope.grandfeererout = 0;
           $scope.grandtuesout = 0;          
          
           
            $scope.grandvard20 = 0;
            $scope.grandvard40 = 0;
            $scope.grandvarr40 = 0;
            $scope.grandvarteus = 0;
           
   
          var cusAccLi, cusULstart='<ul><table id="headtableMultiCountryOutLook'+countOutlook+'" style="border:1px solid black;"> <thead><tr><th style="width: 5%; color: black;text-align: center;"></th><th style="width: 35%; color: black;   text-align: left;"></th></th><th style="width: 20%;color: black;" colspan="4">ACTUALS</th><th style="width: 20%;color: black;background-color:bisque;" colspan="4">OUTLOOK</th><th style="width: 20%;color: black;background-color:lavender;" colspan="4">VARIANCE</th></tr><tr><th colspan = "1"  style="width: 5%;">S.NO</th><th style="width: 35%;">CUSTOMER</th><th  style="width: 5%;">Actual D20</th><th style="width: 5%;">Actual D40</th><th  style="width: 5%;">Actual R40</th><th   style="width: 5%;">Actual Teus</th><th  style="width: 5%;background-color:bisque;">Outlook D20</th><th style="width: 5%;background-color:bisque;">Outlook D40</th><th   style="width: 5%;background-color:bisque;">Outlook R40</th><th   style="width: 5%;background-color:bisque;">Outlook Teus</th><th  style="width: 5%;background-color:lavender;">Variance D20</th><th  style="width: 5%;background-color:lavender;">Variance D40</th><th  style="width: 5%;background-color:lavender;">Variance R40</th><th  style="width: 5%;background-color:lavender;">Variance Teus</th></tr></thead></table>';
          var frmData=new FormData();        
          frmData.append('salesPerson', salesPerson);
          frmData.append('year', $scope.year);
          frmData.append('month', $scope.month);
          frmData.append('country', $scope.country[0]);
          frmData.append('type', $scope.type);     
            $.ajax({
              type : "POST",
              url : 	$stateParams.tenantid+"/app/territory/getSalesPersonCoun",
              data : frmData,
              async: false,
              contentType: false,
              processData: false,
              success : function(datas) {
                  $scope.accountHeadList = datas.chartList;
                  var index = 0;
                  $.each($scope.accountHeadList, function() {
                  index++;
   	
   	if (this.customerName == 'Total'){
    	   	 var calend = '';
    		  index = '';
    		d20grandout = this.dry20out
    		dry40grandout = this.dry40out
    		reefergrandout = this.reeferout
    		tuesgrandout = this.teusout
    		
    	
     // blcountgrand = this.blcount
      
      vard20grand = this.vard20
      vard40grand = this.vard40
      varr40grand = this.varr40
      varteusgrand = this.varteus
      
      
   //   $scope.blcountgrandtotal.push(blcountgrand);
     
      
      
     
          
    //      $scope.blcount.push($scope.grandblcount);
   	
                     
            $scope.d20grandtotalout.push(d20grandout);
            $scope.d40grandtotalout.push(dry40grandout);
            $scope.feerergrandtotalout.push(reefergrandout);
            $scope.tuesgrandtotalout.push(tuesgrandout);
            
            $scope.vard20grandtotal.push(vard20grand);
            $scope.vard40grandtotal.push(vard40grand);
            $scope.varr40grandtotal.push(varr40grand);
            $scope.varteusgrandtotal.push(varteusgrand);
            
            for(let i=0;i<$scope.vard20grandtotal.length;i++){
             	 $scope.grandvard20  += $scope.vard20grandtotal[i];
             	 }
            
            for(let i=0;i<$scope.vard40grandtotal.length;i++){
            	 $scope.grandvard40  += $scope.vard40grandtotal[i];
            	 }
            
            for(let i=0;i<$scope.varr40grandtotal.length;i++){
            	 $scope.grandvarr40 += $scope.varr40grandtotal[i];
            	 }
            
            for(let i=0;i<$scope.varteusgrandtotal.length;i++){
            	 $scope.grandvarteus  += $scope.varteusgrandtotal[i];
            	 }
            
            for(let i=0;i<$scope.d20grandtotalout.length;i++){
           	 $scope.grandd20out  += $scope.d20grandtotalout[i];
           	 }
            
            for(let i=0;i<$scope.d40grandtotalout.length;i++){
           	 $scope.grandd40out  += $scope.d40grandtotalout[i];
           	 }
            
            for(let i=0;i<$scope.feerergrandtotalout.length;i++){
           	 $scope.grandfeererout  += $scope.feerergrandtotalout[i];
           	 }
            
            for(let i=0;i<$scope.tuesgrandtotalout.length;i++){
           	 $scope.grandtuesout += $scope.tuesgrandtotalout[i];
           	 }
            
           /* for(let i=0;i<$scope.blcountgrandtotal.length;i++){
           	 $scope.grandblcount  += $scope.blcountgrandtotal[i];
           	 }*/
                $scope.d20out.push($scope.grandd20out);
                $scope.d40out.push($scope.grandd40out);
                $scope.feererout.push($scope.grandfeererout);
                $scope.tuesout.push($scope.grandtuesout);
                $scope.vard20.push($scope.grandvard20);
                $scope.vard40.push($scope.grandvard40);
                $scope.varr40.push($scope.grandvarr40);
                $scope.varteus.push($scope.grandvarteus);
               // $scope.blcount.push($scope.grandblcount);
   	      }
   	     else {
   	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
   	    	
          	}
   	cusAccLi+='<tboady><tr style = "border: 2px solid;"><td style="width:5%; color: black;text-align: center;">'+index+'</td> <td style="width: 35%; color: black;   text-align: left;"><li class=\'child\' style = "list-style-type: none; margin: 0;padding: 0;"  id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a> '+calend+' </td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.dry20out+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.dry40out+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.reeferout+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.teusout+'</td><td style="    width: 5%;color: black;background-color:lavender;">'+this.vard20+'</td><td style="    width: 5%;color: black;background-color:lavender;">'+this.vard40+'</td><td style="    width: 5%;color: black;background-color:lavender;">'+this.varr40+'</td><td style="    width: 5%;color: black;background-color:lavender;">'+this.varteus+'</td></tr></tbody>';
               	  
                  });                  
               }
             
          });
          
           if($scope.accountHeadList.length==0){
		   
		        cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	        }
	   
          var cusAccLitemp = '<table  id="dettableMultiCountryOutLook'+count1Outlook+'" style="border:2px solid black;">';
          var cusAccULend='</table></ul>';
          var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;
          
          return str;
      }
     $scope.d20grandout = $scope.d20out.at(-1)
     $scope.d40grandout = $scope.d40out.at(-1)
      $scope.feerergrandout = $scope.feererout.at(-1)
       $scope.tuesgrandout = $scope.tuesout.at(-1)
     
      $scope.blcountgrand = $scope.blcount.at(-1)       
      $scope.vard20grand = $scope.vard20.at(-1);
     $scope.vard40grand = $scope.vard40.at(-1);
     $scope.varr40grand = $scope.varr40.at(-1);
     $scope.varteusgrand = $scope.varteus.at(-1);

   
   
   //Inactive Customers
   function loadAcctHeadDataNewInActiveCust(country){
	   var grpHeadVal ='<ul> <li class=\'parent\' id='+$scope.country[1].toUpperCase()+' ><a style="color: black;>'+$scope.country[1].toUpperCase()+'</a></li>';
	   grpHeadVal+=fetchGroupHeadListInActiveCust(country.trim(),$scope.region[0].trim());
       
       var str=grpHeadVal.replace('undefined', '');
       
       $('.tree2').append(str);
       $('.tree2 li').each(function() {
           if($(this).children('ul') ) {
               $(this).addClass('parent');
           }
       });

       $('.tree2 li.parent > a').click( function( ) {
           $(this).parent().toggleClass( 'active' );
           $(this).parent().children( 'ul' ).slideToggle( 'fast' );
       });
       
       $('.tree2 li.child> a').click( function() {
    	   
    	   $scope.custCode = this.parentNode.id;
    	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
         window.open(url);
    
       });
       
       $('.child1').click( function() {
    	   $scope.salesId = this.parentNode.id.replace("<span","");
    	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
         				.open({
         					scope : $scope,
         					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
         					controller : $controller(
         							'salescanlendarCtrl',
         							{
         								$scope:$scope,
         								$stateParams:$stateParams,
         								toaster:toaster,
         								$rootScope:$rootScope,
         								$http:$http, 
         								$location:$location,
         								ngDialog:ngDialog, 
         								logger:logger, 
         								$controller:$controller,
         								utilsService:utilsService,
         								$state:$state,
         								sharedProperties:sharedProperties,
         								$filter:$filter,
         								$window:$window,
         								validationService:validationService,
         								
         							}),
         					className : 'ngdialog-theme-plain',
         					showClose : false,
         					showClose : false,
         					closeByDocument : false,
         					closeByEscape : false,

         				});
         	

			});
    	  
    	 
    
       });
       
       // Contact mode
       
       $('.child2').click( function() {
    	   $scope.customerCode = this.id.replace("<span","");
    	 
    	  
    	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
    	  
    	 
    
       });
       
       $('#all').click( function() {                
           $('.tree2 li').each(function(){
               $(this).toggleClass('active');
               
               $(this).children('ul').slideToggle('fast');
           });
       });     
}

   
   function fetchGroupHeadListInActiveCust(country,region){
       var strLI, strULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('country', country);
       frmData.append('region', region);
       $.ajax({
    	   type: "POST",
           url : $stateParams.tenantid+"/app/territory/getTerritoryHeadCounNew",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.groupHeadList = datas.chartList;
               $scope.acctCountryList = datas.chartList;
               console.log($scope.groupHeadList);
               $.each($scope.groupHeadList, function() {
                   strLI+='<li class=\'parent\' id='+this.headName+' ><a style="color: black;">'+this.headName+'</a>';
                   var subgrpData=fetchTerritoryLocationInActiveCust(this.headCode);
                   strLI+=subgrpData.replace('undefined', '')+'</li>';
               });              
            }
          
       });
       var strULend='</ul>';
       var strGrpHeadULEle=strULstart+strLI+strULend;
         
   
   return strGrpHeadULEle;
}
   
   function fetchTerritoryLocationInActiveCust(territoryHead){
       var strLocLI, strLocULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryHead', territoryHead);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getlocationTerrHead",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.terrLocation = datas.chartList;
               $scope.acctLocList = datas.chartList;
               console.log($scope.terrLocation);
               $.each($scope.terrLocation, function() {
            	   strLocLI+='<li class=\'parent\' id='+this.locationCode+' ><a  style="color: black;" >'+this.locationCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchSubGroupHeadDataInActiveCust(this.locationCode);                    
                   strLocLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strLocULend='</ul>';
       var strLocULele=strLocULstart+strLocLI+strLocULend;
       
       return strLocULele;
   }
   
   
   function fetchSubGroupHeadDataInActiveCust(locationcode){
       var strSgLI, strSgULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('locationcode', locationcode);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getTerritoryCodeBaseLoc",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.subGroupHeadList = datas.chartList;
               $scope.acctList=$scope.acctList.concat(datas.chartList);
               console.log($scope.acctList);
               $.each($scope.subGroupHeadList, function() {
            	   strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a  style="color: black;" >'+this.territoryCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchAccountHeadDataInActiveCust(this.territoryCode);                    
                   strSgLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strSgULend='</ul>';
       var strSubGrpULele=strSgULstart+strSgLI+strSgULend;
       
       return strSubGrpULele;
   }
 
    
   function fetchAccountHeadDataInActiveCust(territoryCode){
       var strAccLi, strAccULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryCode', territoryCode);
       $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.accountHeadList = datas.chartList;
               $.each($scope.accountHeadList, function() {
				   count++;
				   count1++;
                   //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                   strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a style="color: black;">'+this.salesName+'</a>';
                   var salesHeadStr=customerDataInActiveCust(this.salesCode);                    
                   strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                   
               });                  
            }
          
       });
       
       var strAccULend='</ul>';
       var s=strAccULstart+strAccLi+strAccULend;
       
       return s;
   }
   
   function customerDataInActiveCust(salesPerson){
	   var conditionHead = '';
	   var conditionBody = '';
	   var dry20grandCust = 0;
       var dry40grandCust = 0;
       var reefergrandCust = 0;
       var tuesgrandCust = 0;
       var blcountgrandCust = 0;
        $scope.grandd20Cust=0;
        $scope.grandd40Cust=0;
        $scope.grandfeererCust=0;
        $scope.grandtuesCust=0;
        $scope.grandblcountCust=0;
        
       
	      if($scope.type == "Import"){
	    	  $scope.flag = true;
	          conditionHead ='<th   colspan = "1" style="width: 5%;">DO</th>'
	      }else if($scope.type == "Export"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	      }else if ($scope.type == "Cross Trade"){   
             conditionHead = '<th   colspan = "1" style="width: 5%;">BL</th>';
          }
       else {
      conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	
       }
	
       var cusAccLi, cusULstart='<ul><table id="headtableCountryInActiveCust'+count+'" style="border:1px solid black;"> <thead><tr><th colspan = "1"  style="width: 5%;">S.NO</th><th colspan = "2" style="width: 30%;">CUSTOMER</th><th colspan = "1" style="width: 5%;">Dry 20 units</th><th colspan = "1" style="width: 5%;">Dry 40 units</th><th   colspan = "1" style="width: 5%;">RF 40 units</th><th   colspan = "1" style="width: 5%;">TEU</th>'+conditionHead+'</tr></thead></table>';
       console.log(cusULstart);
       var frmData=new FormData();  
       frmData.append('salesPerson', salesPerson);
       frmData.append('year', $scope.year);
       frmData.append('month', $scope.month);
       frmData.append('country', $scope.country[0]);
       frmData.append('type', $scope.type);
         $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getSalesPersonCounInactiveCust",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
                $scope.accountHeadList = datas.chartList;
                var index = 0;
               $.each($scope.accountHeadList, function() {
	     
	        index++;
	       
	         
	         
	   if (this.customerName == 'Total'){
 	   	 var calend = '';
 		  index = '';
 		 dry20grandCust = this.dry20
         dry40grandCust = this.dry40
         reefergrandCust = this.reefer
         tuesgrandCust = this.teus
         blcountgrandCust = this.blcount
         
         $scope.d20grandtotalCust.push(dry20grandCust);
         $scope.d40grandtotalCust.push(dry40grandCust);
         $scope.feerergrandtotalCust.push(reefergrandCust);
         $scope.tuesgrandtotalCust.push(tuesgrandCust);
         $scope.blcountgrandtotalCust.push(blcountgrandCust);
         
         for(let i=0;i<$scope.d20grandtotalCust.length;i++){
        	 $scope.grandd20Cust  += $scope.d20grandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.d40grandtotalCust.length;i++){
        	 $scope.grandd40Cust  += $scope.d40grandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.feerergrandtotalCust.length;i++){
        	 $scope.grandfeerer  += $scope.feerergrandtotal[i];
        	 }
         
         for(let i=0;i<$scope.tuesgrandtotalCust.length;i++){
        	 $scope.grandtuesCust  += $scope.tuesgrandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.blcountgrandtotalCust.length;i++){
        	 $scope.grandblcountCust  += $scope.blcountgrandtotalCust[i];
        	 }
             $scope.d20Cust.push($scope.grandd20Cust);
             $scope.d40Cust.push($scope.grandd40Cust);
             $scope.reeferCust.push($scope.grandfeererCust);
             $scope.tuesCust.push($scope.grandtuesCust);
             $scope.blcountCust.push($scope.grandblcountCust);
 	      }
	     else {
	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
	    	
       	}
	 
            	   cusAccLi+='<tbody><tr><td style="width: 5%; color: black;text-align: center;">'+index+'</td><td style="width: 30%; color: black;   text-align: left;"><li class=\'child\' "  style = "list-style-type: none; margin: 0;padding: 0;" id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a>'+calend+'</td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td><td style="  width: 5%;color: black;">'+this.blcount+'</td></tr></tbody></li>';
            	     
               });                  
            }
          
       });
       
        if($scope.accountHeadList.length==0){
		   
		      cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	   }
       
       var cusAccLitemp = '<table  id="dettableCountryInActiveCust'+count1+'" style="border:2px solid black;">';
        console.log(cusAccLitemp);
       var cusAccULend='</table></ul>';
       var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;

       return str;
   }
   
   $scope.d20grandCust = $scope.d20Cust.at(-1)
    $scope.d40grandCust = $scope.d40Cust.at(-1)
     $scope.reefergrandCust = $scope.reeferCust.at(-1)
      $scope.tuesgrandCust = $scope.tuesCust.at(-1)
       $scope.blcountgrandCust = $scope.blcountCust.at(-1)
       
       
     
  $scope.exportExcel = function(){
 	$scope.countryExcel.countryFlag = true;
 	$scope.countryExcel.sizeType = $scope.territory.sizeType ;
 	
   	   	 $http.post('app/territory/ExportExcel', $scope.countryExcel).success(function(response) {
   	                if(response){
  	                    
  	                    $("#terriEx").bind('click', function() {
  	                    });
  	                    $('#terriEx').simulateClick('click');
  	                    logger.logSuccess("Exported successfully!");
  	                }else{
  	                    logger.logError("Failed to export");
  	                }
  	                
  	            }).error(function(response) {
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
 
 
      

 $scope.cancel = function (){
	 $state.go("app.crm.territory.territoryList");
 }


});
    



app.controller('regionCountryPropertyviewCtrl', function($scope,$stateParams,toaster, $rootScope, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,
		validationService,$controller,$filter) {

    $scope.offsetCount = 0;
   $scope.limitCount = 1000;
   $scope.rowCollection = [];
   $scope.displayedCollection = [];
   $scope.itemsByPage = 150;
   $scope.numPages=0                        
   var countryID = $location.search().country;
   $scope.month = $location.search().month;
   var regionID = $location.search().region;
   $scope.year = $location.search().year;
   $scope.type = $location.search().type;
   $scope.propCode = $location.search().propCode;

   $scope.country = countryID.split("-");
   $scope.region = regionID.split("-");
  
   //$scope.headValue = toUpperCase
   
   
    $scope.countryExcel = {
  	country :$scope.country[0],
  	region :$scope.region[0],
	month: $scope.month ,
	year: $scope.year,
    countryFlag: '',
    type: $scope.type,
 }
   
   $scope.groupHeadList=[];
   $scope.subGroupHeadList=[];
   $scope.accountHeadList=[];
   $scope.strGrpHeadList='';
   $scope.strSubGrpHeadList='';
   $scope.filePath='';
   $scope.d20grandtotal = [];
   $scope.d40grandtotal = [];
   $scope.feerergrandtotal = [];
   $scope.tuesgrandtotal = [];
   
   $scope.d20grandtotalout = [];
   $scope.d40grandtotalout = [];
   $scope.feerergrandtotalout = [];
   $scope.tuesgrandtotalout = [];
   
   $scope.blcountgrandtotal = [];
   
   $scope.vard20grandtotal = [];
   $scope.vard40grandtotal = [];
   $scope.varr40grandtotal = [];
   $scope.varteusgrandtotal = [];
   $scope.d20 = [];
   $scope.d40 = [];
   $scope.feerer = [];
   $scope.tues = [];
   
   $scope.d20out = [];
   $scope.d40out = [];
   $scope.feererout = [];
   $scope.tuesout = [];
   $scope.vard20 = [];
   $scope.vard40 = [];
   $scope.varr40 = [];
   $scope.varteus = [];
   $scope.blcount = [];
   
   
   $scope.d20grandtotalCust = [];
   $scope.d40grandtotalCust = [];
   $scope.feerergrandtotalCust = [];
   $scope.tuesgrandtotalCust = [];  
   $scope.blcountgrandtotalCust = [];
	   
   $scope.d20Cust = [];
   $scope.d40Cust = [];
   $scope.reeferCust = [];
   $scope.tuesCust = [];  
   $scope.blcountCust = [];
   
   $scope.flag = false;
   
 $scope.empId = $('#empId').val();
   
   //$scope.territoryObj.userId = $scope.empId;
   
   if(localStorage.getItem('territoryObj')!=null && localStorage.getItem('territoryObj')!=undefined){
		$scope.territoryObj = JSON.parse(localStorage.getItem('territoryObj'));
		
		$scope.region1 =  "Region: "+$scope.territoryObj.region;
		$scope.country1 = "Country: "+$scope.country;
		$scope.territoryCode1 = "Territory Code: "+$scope.territoryObj.territoryCode;
		$scope.year1 = "Year: "+$scope.year;
		$scope.month1 = "Month: "+$scope.month;
		$scope.type1 = "Type: "+$scope.type;
		
	}
	
	
	 $scope.territory={
		sizeType:''
		}
   $scope.sizeTypeList = [ {
	      id : 'Dry',
	      text : 'Dry'
	   }, {
	      id : 'Reefer',
	      text : 'Reefer'
	   }, {
	      id : 'All',
	      text : 'All'
	   },];
	   
   //var salesHeadStr = '';
  
    var count = 0;
    var count1 = 0;
    var countOutlook = 0;
    var count1Outlook = 0;
    $scope.acctList=[];
    $scope.acctLocList=[];
    $scope.typeFlag='All';          
	$scope.$watch('territory.sizeType', function(newValue, oldValue) {
		if(newValue!='' && newValue!=null && newValue!=undefined){
		  $scope.typeFlag=newValue;
		  
		 for(var k=0;k<$scope.acctLocList.length ; k++){  
		  for(var j=0;j<$scope.acctList.length ; j++){
		   var table = document.getElementById('headtableMultiRegion'+(j+1));
		   var detail = document.getElementById('dettableMultiRegion'+(j+1));
		   var tableoutlook = document.getElementById('headtableMultiRegionOutLook'+(j+1));
		   var detailOutLook = document.getElementById('dettableMultiRegionOutLook'+(j+1));
		   
		   $scope.tuesgrand=0;
		   $scope.tuesgrandout=0;
		   $scope.varteusgrand=0;
		   
		 if($scope.typeFlag == "Dry"){
			 
		//ACTUALS
			var row = '';
		    var row1 = '';
		    
			 for(var i=0;i<table.rows.length; i++){
				 row  = table.rows[i];
				 
				 row.cells[4].style.display = 'none';
				 
				 row.cells[2].style.display = 'table-cell';
				 row.cells[3].style.display = 'table-cell';
			 }
			 
			  var index =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  
				 row1  = detail.rows[i];
				 row1.style.display = '';
				
			if(row1.cells[0].innerText !='No Records Found'){
				 
				 if(parseInt(row1.cells[2].innerText) > 0 || parseInt(row1.cells[3].innerText) > 0){
				 
				    index++;
				    if(row1.cells[1].innerText !='Total'){
					   row1.cells[0].innerText =index;	
					}else{
					   row1.cells[0].innerText ="";
					}
				   
				    row1.cells[5].innerText = (parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2)+"";
				    if(row1.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2);
				    }
				    row1.cells[4].style.display = 'none';
				    row1.cells[2].style.display = 'table-cell';
				    row1.cells[3].style.display = 'table-cell';
				   
				}else{
				   row1.style.display = 'none';
				}
				}
			 }
			 
			//OUTLOOK 
			 for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				 var rowhdr2  = tableoutlook.rows[0];
				 
                 rowhdr2.cells[2].setAttribute("colspan", 3);
                 rowhdr2.cells[3].setAttribute("colspan", 3);
                 rowhdr2.cells[4].setAttribute("colspan", 3);
                 
				 row2.cells[2].style.display = 'table-cell';
				 row2.cells[3].style.display = 'table-cell';
				 row2.cells[4].style.display = 'none';
				 
				 row2.cells[6].style.display = 'table-cell';
				 row2.cells[7].style.display = 'table-cell';
				 row2.cells[8].style.display = 'none';
				 
				 row2.cells[10].style.display = 'table-cell';
				 row2.cells[11].style.display = 'table-cell';
				 row2.cells[12].style.display = 'none';
				  
				 
			 }
			 
			 var indexoutlook=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				 row3.style.display = '';
			
			if(row3.cells[0].innerText !='No Records Found'){
					 
				 if(parseInt(row3.cells[2].innerText) > 0 || parseInt(row3.cells[3].innerText) > 0){
					 
				    indexoutlook++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				    row3.cells[5].innerText = (parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2)+"";
				    row3.cells[9].innerText = (parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2)+"";
				    row3.cells[13].innerText = (parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2)+"";
				    
				    if(row3.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2);
				     $scope.tuesgrandout +=(parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2);
				     $scope.varteusgrand +=(parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'table-cell';
				    row3.cells[3].style.display = 'table-cell';
				    row3.cells[4].style.display = 'none';
				    
				    row3.cells[6].style.display = 'table-cell';
				    row3.cells[7].style.display = 'table-cell';
				    row3.cells[8].style.display = 'none';
				    
				    row3.cells[10].style.display = 'table-cell';
				    row3.cells[11].style.display = 'table-cell';
				    row3.cells[12].style.display = 'none';
				}else{
				   row3.style.display = 'none';
				}
				}
			 }
			 
		  }else if($scope.typeFlag == "Reefer"){
			
		 //ACTUALS
			 var row = '';
		     var row1 = '';
		     
		  
			 for(var i=0;i<table.rows.length; i++){
				 row  = table.rows[i];
				 
				 row.cells[2].style.display = 'none';
				 row.cells[3].style.display = 'none';
				 
				 row.cells[4].style.display = 'table-cell';//for dry
			 }
			 
			  var index1 =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  row1  = detail.rows[i];
				  row1.style.display = '';
				
				if(row1.cells[0].innerText !='No Records Found'){
					  
				 if(parseInt(row1.cells[4].innerText) > 0){
				    
				    index1++;
				    if(row1.cells[1].innerText !='Total'){
					  row1.cells[0].innerText =index1;	
					}else{
					  row1.cells[0].innerText ="";
					}
					
					row1.cells[5].innerText = (parseInt(row1.cells[4].innerText)*2)+"";
					if(row1.cells[1].innerText !='Total'){
					 $scope.tuesgrand +=(parseInt(row1.cells[4].innerText)*2);
					}
					
				 	row1.cells[2].style.display = 'none';
				 	row1.cells[3].style.display = 'none';
				    row1.cells[4].style.display = 'table-cell';
				}else{
					row1.style.display = 'none';
				}
				}
			 }  
			 
		 //OUTLOOK 
			for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				 var rowhdr2  = tableoutlook.rows[0];
				 
                 rowhdr2.cells[2].setAttribute("colspan", 2);
                 rowhdr2.cells[3].setAttribute("colspan", 2);
                 rowhdr2.cells[4].setAttribute("colspan", 2);
                 
				 row2.cells[2].style.display = 'none';
				 row2.cells[3].style.display = 'none';
				 row2.cells[4].style.display = 'table-cell';
				 
				 row2.cells[6].style.display = 'none';
				 row2.cells[7].style.display = 'none';
				 row2.cells[8].style.display = 'table-cell';
				 
				 row2.cells[10].style.display = 'none';
				 row2.cells[11].style.display = 'none';
				 row2.cells[12].style.display = 'table-cell';
				  
				 
			 }
			 
			 var indexoutlook1=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				 
				  row3.style.display = '';
				
				if(row3.cells[0].innerText !='No Records Found'){
					  
				 if(parseInt(row3.cells[4].innerText) > 0){
					 
				    indexoutlook1++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook1;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				    row3.cells[5].innerText = (parseInt(row3.cells[4].innerText)*2)+"";
				    row3.cells[9].innerText = (parseInt(row3.cells[8].innerText)*2)+"";
				    row3.cells[13].innerText = (parseInt(row3.cells[12].innerText)*2)+"";
				    
				    if(row3.cells[1].innerText !='Total'){
				      $scope.tuesgrand +=(parseInt(row3.cells[4].innerText)*2);
				      $scope.tuesgrandout +=(parseInt(row3.cells[8].innerText)*2);
				      $scope.varteusgrand +=(parseInt(row3.cells[12].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'none';
				    row3.cells[3].style.display = 'none';
				    row3.cells[4].style.display = 'table-cell';
				    
				    row3.cells[6].style.display = 'none';
				    row3.cells[7].style.display = 'none';
				    row3.cells[8].style.display = 'table-cell';
				    
				    row3.cells[10].style.display = 'none';
				    row3.cells[11].style.display = 'none';
				    row3.cells[12].style.display = 'table-cell';
				}else{
				   row3.style.display = 'none';
				}
				}
			 }
			  
			 
			 
			 
		  }else{
			  var row = '';
		      var row1 = '';
			 
			 for(var i=0;i<table.rows.length; i++){
				  row  = table.rows[i];
				 
				 row.cells[2].style.display = 'table-cell';
				 row.cells[3].style.display = 'table-cell';
				 row.cells[4].style.display = 'table-cell';
			 }
			  var index2 =0 ;
			  for(var i=0;i<detail.rows.length; i++){
				  row1  = detail.rows[i];
				    row1.style.display = '';
				  
				if(row1.cells[0].innerText !='No Records Found'){
					    
				    index2++;
				    if(row1.cells[1].innerText !='Total'){
					  row1.cells[0].innerText =index2;	
					}else{
					  row1.cells[0].innerText ="";
					}
				    
				    row1.cells[5].innerText = (parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2 + parseInt(row1.cells[4].innerText)*2)+"";
				    if(row1.cells[1].innerText !='Total'){
				     $scope.tuesgrand +=(parseInt(row1.cells[2].innerText) + parseInt(row1.cells[3].innerText)*2 + parseInt(row1.cells[4].innerText)*2);
				    }
				    row1.cells[2].style.display = 'table-cell';
				 	row1.cells[3].style.display = 'table-cell';
				    row1.cells[4].style.display = 'table-cell';
				    
				    //row1.style.display = 'table-cell';
				}
			 } 
			 
			 
			  
		 //OUTLOOK 
			for(var i=0;i<tableoutlook.rows.length; i++){
				 var row2  = tableoutlook.rows[1];
				 
				 var rowhdr2  = tableoutlook.rows[0];
				 
                 rowhdr2.cells[2].setAttribute("colspan", 4);
                 rowhdr2.cells[3].setAttribute("colspan", 4);
                 rowhdr2.cells[4].setAttribute("colspan", 4);
                 
				 row2.cells[2].style.display = 'table-cell';
				 row2.cells[3].style.display = 'table-cell';
				 row2.cells[4].style.display = 'table-cell';
				 
				 row2.cells[6].style.display = 'table-cell';
				 row2.cells[7].style.display = 'table-cell';
				 row2.cells[8].style.display = 'table-cell';
				 
				 row2.cells[10].style.display = 'table-cell';
				 row2.cells[11].style.display = 'table-cell';
				 row2.cells[12].style.display = 'table-cell';
				  
				 
			 }
			 
			  var indexoutlook2=0;
			 for(var i=0;i<detailOutLook.rows.length; i++){
				 var row3  = detailOutLook.rows[i];
				  row3.style.display = '';
				
			if(row3.cells[0].innerText !='No Records Found'){
					  
				    indexoutlook2++;
				    if(row3.cells[1].innerText !='Total'){
					   row3.cells[0].innerText =indexoutlook2;	
					}else{
					   row3.cells[0].innerText ="";
					}
				   
				   
				   row3.cells[5].innerText = (parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2 + parseInt(row3.cells[4].innerText)*2)+"";
				   row3.cells[9].innerText = (parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2 + parseInt(row3.cells[8].innerText)*2)+"";
				   row3.cells[13].innerText = (parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2+parseInt(row3.cells[12].innerText)*2)+"";
				    
				  
				    
				    if(row3.cells[1].innerText !='Total'){
				      $scope.tuesgrand +=(parseInt(row3.cells[2].innerText) + parseInt(row3.cells[3].innerText)*2 + parseInt(row3.cells[4].innerText)*2);
				      $scope.tuesgrandout +=(parseInt(row3.cells[6].innerText) + parseInt(row3.cells[7].innerText)*2 + parseInt(row3.cells[8].innerText)*2);
				      $scope.varteusgrand +=(parseInt(row3.cells[10].innerText) + parseInt(row3.cells[11].innerText)*2+parseInt(row3.cells[12].innerText)*2);
				    }
				   
				    row3.cells[2].style.display = 'table-cell';
				    row3.cells[3].style.display = 'table-cell';
				    row3.cells[4].style.display = 'table-cell';
				    
				    row3.cells[6].style.display = 'table-cell';
				    row3.cells[7].style.display = 'table-cell';
				    row3.cells[8].style.display = 'table-cell';
				    
				    row3.cells[10].style.display = 'table-cell';
				    row3.cells[11].style.display = 'table-cell';
				    row3.cells[12].style.display = 'table-cell';
				}
			 }
			  
			  
			  
		  }
		  
		 // loadAcctHeadDataNew($scope.terrCode);
		}
	  }
	  }
	}); 
   
   $('document').ready(function(){
       loadAcctHeadDataNew($scope.country[0]); 
       loadAcctHeadDataNewOutlook($scope.country[0]);
       loadAcctHeadDataNewInactiveCust($scope.country[0]);  
       
       
   });
   
  
   
   function loadAcctHeadDataNew(country){
	   var grpHeadVal ='<ul> <li class=\'parent\' id='+$scope.country[0].toUpperCase()+' ><a style="color: black;>'+$scope.country[0].toUpperCase()+'</a></li>';
	   grpHeadVal+=fetchGroupHeadList(country.trim(),$scope.region[0].trim(),  $scope.empId);
       
       var str=grpHeadVal.replace('undefined', '');
       
       $('.tree').append(str);
       $('.tree li').each(function() {
           if($(this).children('ul') ) {
               $(this).addClass('parent');
           }
       });

       $('.tree li.parent > a').click( function( ) {
           $(this).parent().toggleClass( 'active' );
           $(this).parent().children( 'ul' ).slideToggle( 'fast' );
       });
       
       $('.tree li.child> a').click( function() {
    	   
    	   $scope.custCode = this.parentNode.id;
    	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
         window.open(url);
    
       });
       
       $('.child1').click( function() {
    	   $scope.salesId = this.parentNode.id.replace("<span","");
    	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
         				.open({
         					scope : $scope,
         					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
         					controller : $controller(
         							'salescanlendarCtrl',
         							{
         								$scope:$scope,
         								$stateParams:$stateParams,
         								toaster:toaster,
         								$rootScope:$rootScope,
         								$http:$http, 
         								$location:$location,
         								ngDialog:ngDialog, 
         								logger:logger, 
         								$controller:$controller,
         								utilsService:utilsService,
         								$state:$state,
         								sharedProperties:sharedProperties,
         								$filter:$filter,
         								$window:$window,
         								validationService:validationService,
         								
         							}),
         					className : 'ngdialog-theme-plain',
         					showClose : false,
         					showClose : false,
         					closeByDocument : false,
         					closeByEscape : false,

         				});
         	

			});
    	  
    	 
    
       });
       
       // Contact mode
       
       $('.child2').click( function() {
    	   $scope.customerCode = this.id.replace("<span","");
    	 
    	  
    	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
    	  
    	 
    
       });
       
       $('#all').click( function() {                
           $('.tree li').each(function(){
               $(this).toggleClass('active');
               
               $(this).children('ul').slideToggle('fast');
           });
       });     
}

   
   
   
   function fetchGroupHeadList(country,region,userId){
       var strLI, strULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('country', country);
       frmData.append('region', region);
       frmData.append('userId', userId);
       $.ajax({
    	   type: "POST",
           url : $stateParams.tenantid+"/app/territory/getTerritoryHeadCounProperty",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.groupHeadList = datas.chartList;
               console.log("AGENT LEVEL"+ datas.chartList)
               $.each($scope.groupHeadList, function() {
                   strLI+='<li class=\'parent\' id='+this.headName+' ><a style="color: black;">'+this.headName+'</a>';
                   var subgrpData=fetchTerritoryLocation(this.headCode);
                   strLI+=subgrpData.replace('undefined', '')+'</li>';
               });              
            }
          
       });
       var strULend='</ul>';
       var strGrpHeadULEle=strULstart+strLI+strULend;
         
   
   return strGrpHeadULEle;
}
   
   function fetchTerritoryLocation(territoryHead){
       var strLocLI, strLocULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryHead', territoryHead);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getlocationTerrHead",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.terrLocation = datas.chartList;
               $scope.acctLocList= datas.chartList;
               console.log($scope.terrLocation);
               $.each($scope.terrLocation, function() {
            	   strLocLI+='<li class=\'parent\' id='+this.locationCode+' ><a  style="color: black;" >'+this.locationCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchSubGroupHeadData(this.locationCode);                    
                   strLocLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strLocULend='</ul>';
       var strLocULele=strLocULstart+strLocLI+strLocULend;
       
       return strLocULele;
   }
   
   
   function fetchSubGroupHeadData(locationcode){
       var strSgLI, strSgULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('locationcode', locationcode);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getTerritoryCodeBaseLoc",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.subGroupHeadList = datas.chartList;
               $scope.acctList=$scope.acctList.concat(datas.chartList);

               $.each($scope.subGroupHeadList, function() {
            	   strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a  style="color: black;" >'+this.territoryCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchAccountHeadData(this.territoryCode);                    
                   strSgLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strSgULend='</ul>';
       var strSubGrpULele=strSgULstart+strSgLI+strSgULend;
       
       return strSubGrpULele;
   }
 
    
   function fetchAccountHeadData(territoryCode){
       var strAccLi, strAccULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryCode', territoryCode);
       $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.accountHeadList = datas.chartList;
               $.each($scope.accountHeadList, function() {
				   count++;
                   count1++;
                   //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                   strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a style="color: black;">'+this.salesName+'</a>';
                   var salesHeadStr=customerData(this.salesCode);                    
                   strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                   
               });                  
            }
          
       });
       
       var strAccULend='</ul>';
       var s=strAccULstart+strAccLi+strAccULend;
       
       return s;
   }
   
   function customerData(salesPerson){
	   var conditionHead = '';
	   var conditionBody = '';
	   var dry20grand = 0;
       var dry40grand = 0;
       var reefergrand = 0;
       var tuesgrand = 0;
       var blcountgrand = 0;
        $scope.grandd20=0;
        $scope.grandd40=0;
        $scope.grandfeerer=0;
        $scope.grandtues=0;
        $scope.grandblcount=0;
        
       
	      if($scope.type == "Import"){
	    	  $scope.flag = true;
	          conditionHead ='<th   colspan = "1" style="width: 5%;">DO</th>'
	      }else if($scope.type == "Export"){
	          conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	      }else if ($scope.type == "Cross Trade"){   
             conditionHead = '<th   colspan = "1" style="width: 5%;">BL</th>';
          }
       else {
      conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
	
       }
	
       var cusAccLi, cusULstart='<ul><table id="headtableMultiRegion'+count+'" style="border:1px solid black;"> <thead><tr><th colspan = "1"  style="width: 5%;">S.NO</th><th colspan = "2" style="width: 30%;">CUSTOMER</th><th colspan = "1" style="width: 5%;">Dry 20 units</th><th colspan = "1" style="width: 5%;">Dry 40 units</th><th   colspan = "1" style="width: 5%;">RF 40 units</th><th   colspan = "1" style="width: 5%;">TEU</th>'+conditionHead+'</tr></thead></table>';
        console.log(cusULstart);
       var frmData=new FormData();  
       frmData.append('salesPerson', salesPerson);
       frmData.append('year', $scope.year);
       frmData.append('month', $scope.month);
       frmData.append('country', $scope.country[0]);
       frmData.append('type', $scope.type);
         $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getSalesPersonCoun",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
                $scope.accountHeadList = datas.chartList;
                var index = 0;
               $.each($scope.accountHeadList, function() {
	     
	        index++;
	       
	         
	         
	   if (this.customerName == 'Total'){
 	   	 var calend = '';
 		  index = '';
 		 dry20grand = this.dry20
         dry40grand = this.dry40
         reefergrand = this.reefer
         tuesgrand = this.teus
         blcountgrand = this.blcount
         
         $scope.d20grandtotal.push(dry20grand);
         $scope.d40grandtotal.push(dry40grand);
         $scope.feerergrandtotal.push(reefergrand);
         $scope.tuesgrandtotal.push(tuesgrand);
         $scope.blcountgrandtotal.push(blcountgrand);
         
         for(let i=0;i<$scope.d20grandtotal.length;i++){
        	 $scope.grandd20  += $scope.d20grandtotal[i];
        	 }
         
         for(let i=0;i<$scope.d40grandtotal.length;i++){
        	 $scope.grandd40  += $scope.d40grandtotal[i];
        	 }
         
         for(let i=0;i<$scope.feerergrandtotal.length;i++){
        	 $scope.grandfeerer  += $scope.feerergrandtotal[i];
        	 }
         
         for(let i=0;i<$scope.tuesgrandtotal.length;i++){
        	 $scope.grandtues  += $scope.tuesgrandtotal[i];
        	 }
         
         for(let i=0;i<$scope.blcountgrandtotal.length;i++){
        	 $scope.grandblcount  += $scope.blcountgrandtotal[i];
        	 }
             $scope.d20.push($scope.grandd20);
             $scope.d40.push($scope.grandd40);
             $scope.feerer.push($scope.grandfeerer);
             $scope.tues.push($scope.grandtues);
             $scope.blcount.push($scope.grandblcount);
 	      }
	     else {
	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
	    	
       	}
	 
            	   cusAccLi+='<tbody><tr><td style="width: 5%; color: black;text-align: center;">'+index+'</td><td style="width: 30%; color: black;   text-align: left;"><li class=\'child\' "  style = "list-style-type: none; margin: 0;padding: 0;" id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a>'+calend+'</td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td><td style="  width: 5%;color: black;">'+this.blcount+'</td></tr></tbody></li>';
            	     
               });                  
            }
          
       });
       
        if($scope.accountHeadList.length==0){
		   
		   cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	   }
	   
       var cusAccLitemp = '<table  id="dettableMultiRegion'+count1+'" style="border:2px solid black;">';
       console.log('karthika'+count1);
       console.log(cusAccLitemp);
       var cusAccULend='</table></ul>';  
       var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;

       return str;
   }
   
   $scope.d20grand = $scope.d20.at(-1)
    $scope.d40grand = $scope.d40.at(-1)
     $scope.feerergrand = $scope.feerer.at(-1)
      $scope.tuesgrand = $scope.tues.at(-1)
       $scope.blcountgrand = $scope.blcount.at(-1)
       
       //outlook
       function loadAcctHeadDataNewOutlook(country){
	   var grpHeadVal = '<ul> <li class=\'parent\' id='+$scope.terrCode+' ><a style="color: black;>'+$scope.terrCode+'</a></li>';
  	   
	   grpHeadVal+=fetchGroupHeadListOutlook(country.trim(),$scope.region[0].trim(), $scope.empId);
       var str=grpHeadVal.replace('undefined', '');
      
      $('.tree1').append(str);
      $('.tree1 li').each(function() {
          if($(this).children('ul') ) {
              $(this).addClass('parent');
          }
      });

      $('.tree1 li.parent > a').click( function( ) {
          $(this).parent().toggleClass( 'active' );
          $(this).parent().children( 'ul' ).slideToggle( 'fast' );
      });
      
      $('.tree1 li.child> a').click( function() {
   	   
   	   $scope.custCode = this.parentNode.id;
   	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
        window.open(url);
   
      });
      
      $('.child1').click( function() {
   	   $scope.salesId = this.parentNode.id.replace("<span","");
   	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
        				.open({
        					scope : $scope,
        					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
        					controller : $controller(
        							'salescanlendarCtrl',
        							{
        								$scope:$scope,
        								$stateParams:$stateParams,
        								toaster:toaster,
        								$rootScope:$rootScope,
        								$http:$http, 
        								$location:$location,
        								ngDialog:ngDialog, 
        								logger:logger, 
        								$controller:$controller,
        								utilsService:utilsService,
        								$state:$state,
        								sharedProperties:sharedProperties,
        								$filter:$filter,
        								$window:$window,
        								validationService:validationService,
        								
        							}),
        					className : 'ngdialog-theme-plain',
        					showClose : false,
        					showClose : false,
        					closeByDocument : false,
        					closeByEscape : false,

        				});
        	

			});
   	  
   	 
   
      });
      
      // Contact mode
      
      $('.child2').click( function() {
   	   $scope.customerCode = this.id.replace("<span","");
   	 
   	  
   	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
   	  
   	 
   
      });
      
      $('#all').click( function() {                
          $('.tree1 li').each(function(){
              $(this).toggleClass('active');
              
              $(this).children('ul').slideToggle('fast');
          });
      });     
}
   
   function fetchGroupHeadListOutlook(country,region,userId){
       var strLI, strULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('country', country);
       frmData.append('region', region);
       frmData.append('userId', userId);
       $.ajax({
    	   type: "POST",
           url : $stateParams.tenantid+"/app/territory/getTerritoryHeadCounProperty",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.groupHeadList = datas.chartList;;
               $.each($scope.groupHeadList, function() {
                   strLI+='<li class=\'parent\' id='+this.headName+' ><a style="color: black;">'+this.headName+'</a>';
                   var subgrpData=fetchTerritoryLocationOutlook(this.headCode);
                   strLI+=subgrpData.replace('undefined', '')+'</li>';
               });              
            }
          
       });
       var strULend='</ul>';
       var strGrpHeadULEle=strULstart+strLI+strULend;
         
   
   return strGrpHeadULEle;
}
   
   function fetchTerritoryLocationOutlook(territoryHead){
       var strLocLI, strLocULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryHead', territoryHead);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getlocationTerrHead",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.terrLocation = datas.chartList;
               $.each($scope.terrLocation, function() {
            	   strLocLI+='<li class=\'parent\' id='+this.locationCode+' ><a  style="color: black;" >'+this.locationCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchSubGroupHeadDataOutlook(this.locationCode);                    
                   strLocLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strLocULend='</ul>';
       var strLocULele=strLocULstart+strLocLI+strLocULend;
       
       return strLocULele;
   }
   
   
   function fetchSubGroupHeadDataOutlook(locationcode){
       var strSgLI, strSgULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('locationcode', locationcode);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getTerritoryCodeBaseLoc",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.subGroupHeadList = datas.chartList;
               $.each($scope.subGroupHeadList, function() {
            	   strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a  style="color: black;" >'+this.territoryCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchAccountHeadDataOutlook(this.territoryCode);                    
                   strSgLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strSgULend='</ul>';
       var strSubGrpULele=strSgULstart+strSgLI+strSgULend;
       
       return strSubGrpULele;
   }
 
    
     
     function fetchAccountHeadDataOutlook(territoryCode){
         var strAccLi, strAccULstart='<ul>';
         var frmData=new FormData();        
         frmData.append('territoryCode', territoryCode);
         $.ajax({
             type : "POST",
             url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
             data : frmData,
             async: false,
             contentType: false,
             processData: false,
             success : function(datas) {
                 
                 $scope.accountHeadList = datas.chartList;
                 $.each($scope.accountHeadList, function() {
					 countOutlook++;
                     count1Outlook++;
                     //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                     strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a  style="color: black;" >'+this.salesName+'</a>';
                     var salesHeadStr=customerDataOutlook(this.salesCode);                    
                     strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                     
                 });                  
              }
            
         });
         
         var strAccULend='</ul>';
         var s=strAccULstart+strAccLi+strAccULend;
         
         return s;
     }
     //getSalesPersonCoun
      

     function customerDataOutlook(salesPerson){
   	 // var conditionHead = '';
   	   //var conditionBody = '';
     	var d20grandout = 0;
          var dry40grandout = 0;
          var reefergrandout = 0;
          var tuesgrandout = 0;
          
          var vard20grand = 0;
          var vard40grand = 0;
          var varr40grand = 0;
          var varteusgrand = 0;
                   
           $scope.grandd20out = 0;
           $scope.grandd40out = 0;
           $scope.grandfeererout = 0;
           $scope.grandtuesout = 0;          
          
           
            $scope.grandvard20 = 0;
            $scope.grandvard40 = 0;
            $scope.grandvarr40 = 0;
            $scope.grandvarteus = 0;
           
   
          var cusAccLi, cusULstart='<ul><table id="headtableMultiRegionOutLook'+countOutlook+'" style="border:1px solid black;"> <thead><tr><th style="width: 5%; color: black;text-align: center;"></th><th style="width: 35%; color: black;   text-align: left;"></th></th><th style="width: 20%;color: black;" colspan="4">ACTUALS</th><th style="width: 20%;color: black;background-color:bisque;" colspan="4">OUTLOOK</th><th style="width: 20%;color: black;background-color:lavender;" colspan="4">VARIANCE</th></tr><tr><th  style="width: 5%;">S.NO</th><th style="width: 35%;">CUSTOMER</th><th style="width: 5%;">Actual D20</th><th  style="width: 5%;">Actual D40</th><th  style="width: 5%;">Actual R40</th><th  style="width: 5%;">Actual Teus</th><th style="width: 5%;background-color:bisque;">Outlook D20</th><th style="width: 5%;background-color:bisque;">Outlook D40</th><th  style="width: 5%;background-color:bisque;">Outlook R40</th><th   style="width: 5%;background-color:bisque;">Outlook Teus</th><th  style="width: 5%;background-color:lavender;">Variance D20</th><th    style="width: 5%;background-color:lavender;">Variance D40</th><th  style="width: 5%;background-color:lavender;">Variance R40</th><th style="width: 5%;background-color:lavender;">Variance Teus</th></tr></thead></table>';
          var frmData=new FormData();        
          frmData.append('salesPerson', salesPerson);
          frmData.append('year', $scope.year);
          frmData.append('month', $scope.month);
          frmData.append('country', $scope.country[0]);
          frmData.append('type', $scope.type);     
            $.ajax({
              type : "POST",
              url : 	$stateParams.tenantid+"/app/territory/getSalesPersonCoun",
              data : frmData,
              async: false,
              contentType: false,
              processData: false,
              success : function(datas) {
                  $scope.accountHeadList = datas.chartList;
                  var index = 0;
                  $.each($scope.accountHeadList, function() {
                  index++;
   	
   	if (this.customerName == 'Total'){
    	   	 var calend = '';
    		  index = '';
    		d20grandout = this.dry20out
    		dry40grandout = this.dry40out
    		reefergrandout = this.reeferout
    		tuesgrandout = this.teusout
    		
    	
     // blcountgrand = this.blcount
      
      vard20grand = this.vard20
      vard40grand = this.vard40
      varr40grand = this.varr40
      varteusgrand = this.varteus
      
      
   //   $scope.blcountgrandtotal.push(blcountgrand);
     
      
      
     
          
    //      $scope.blcount.push($scope.grandblcount);
   	
                     
            $scope.d20grandtotalout.push(d20grandout);
            $scope.d40grandtotalout.push(dry40grandout);
            $scope.feerergrandtotalout.push(reefergrandout);
            $scope.tuesgrandtotalout.push(tuesgrandout);
            
            $scope.vard20grandtotal.push(vard20grand);
            $scope.vard40grandtotal.push(vard40grand);
            $scope.varr40grandtotal.push(varr40grand);
            $scope.varteusgrandtotal.push(varteusgrand);
            
            for(let i=0;i<$scope.vard20grandtotal.length;i++){
             	 $scope.grandvard20  += $scope.vard20grandtotal[i];
             	 }
            
            for(let i=0;i<$scope.vard40grandtotal.length;i++){
            	 $scope.grandvard40  += $scope.vard40grandtotal[i];
            	 }
            
            for(let i=0;i<$scope.varr40grandtotal.length;i++){
            	 $scope.grandvarr40 += $scope.varr40grandtotal[i];
            	 }
            
            for(let i=0;i<$scope.varteusgrandtotal.length;i++){
            	 $scope.grandvarteus  += $scope.varteusgrandtotal[i];
            	 }
            
            for(let i=0;i<$scope.d20grandtotalout.length;i++){
           	 $scope.grandd20out  += $scope.d20grandtotalout[i];
           	 }
            
            for(let i=0;i<$scope.d40grandtotalout.length;i++){
           	 $scope.grandd40out  += $scope.d40grandtotalout[i];
           	 }
            
            for(let i=0;i<$scope.feerergrandtotalout.length;i++){
           	 $scope.grandfeererout  += $scope.feerergrandtotalout[i];
           	 }
            
            for(let i=0;i<$scope.tuesgrandtotalout.length;i++){
           	 $scope.grandtuesout += $scope.tuesgrandtotalout[i];
           	 }
            
           /* for(let i=0;i<$scope.blcountgrandtotal.length;i++){
           	 $scope.grandblcount  += $scope.blcountgrandtotal[i];
           	 }*/
                $scope.d20out.push($scope.grandd20out);
                $scope.d40out.push($scope.grandd40out);
                $scope.feererout.push($scope.grandfeererout);
                $scope.tuesout.push($scope.grandtuesout);
                $scope.vard20.push($scope.grandvard20);
                $scope.vard40.push($scope.grandvard40);
                $scope.varr40.push($scope.grandvarr40);
                $scope.varteus.push($scope.grandvarteus);
               // $scope.blcount.push($scope.grandblcount);
   	      }
   	     else {
   	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
   	    	
          	}
   	cusAccLi+='<tbody><tr style = "border: 2px solid;"><td style="width: 5%; color: black;text-align: center;">'+index+'</td> <td style="width: 35%; color: black;   text-align: left;"><li class=\'child\' style = "list-style-type: none; margin: 0;padding: 0;"  id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a> '+calend+' </td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width:5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.dry20out+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.dry40out+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.reeferout+'</td><td style="    width: 5%;color: black;background-color:bisque;">'+this.teusout+'</td><td style="    width: 5%;color: black;background-color:lavender;">'+this.vard20+'</td><td style="    width:5%;color: black;background-color:lavender;">'+this.vard40+'</td><td style="    width:5%;color: black;background-color:lavender;">'+this.varr40+'</td><td style="    width:5%;color: black;background-color:lavender;">'+this.varteus+'</td></tr></tbody>';
               	  
                  });                  
               }
             
          });
          
           if($scope.accountHeadList.length==0){
		   
		       cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	        }
	   
          var cusAccLitemp = '<table  id="dettableMultiRegionOutLook'+count1Outlook+'" style="border:2px solid black;">';
          var cusAccULend='</table></ul>';
          var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;
          
          return str;
      }
     $scope.d20grandout = $scope.d20out.at(-1)
     $scope.d40grandout = $scope.d40out.at(-1)
      $scope.feerergrandout = $scope.feererout.at(-1)
       $scope.tuesgrandout = $scope.tuesout.at(-1)
     
      $scope.blcountgrand = $scope.blcount.at(-1)       
      $scope.vard20grand = $scope.vard20.at(-1);
     $scope.vard40grand = $scope.vard40.at(-1);
     $scope.varr40grand = $scope.varr40.at(-1);
     $scope.varteusgrand = $scope.varteus.at(-1);

     
     
//Inactive Customer
function loadAcctHeadDataNewInactiveCust(regionValue){
	   var grpHeadVal ='<ul> <li class=\'parent\' id='+$scope.region[1].toUpperCase()+' ><a  style="color: black;" >'+$scope.region[1].toUpperCase()+'</a></li>';
	      grpHeadVal+=fetchGroupHeadListInactiveCust(regionValue.trim());
       
       var str=grpHeadVal.replace('undefined', '');
       
       $('.tree2').append(str);
       $('.tree2 li').each(function() {
           if($(this).children('ul') ) {
               $(this).addClass('parent');
           }
       });

       $('.tree2 li.parent > a').click( function( ) {
           $(this).parent().toggleClass( 'active' );
           $(this).parent().children( 'ul' ).slideToggle( 'fast' );
       });
       
       $('.tree2 li.child> a').click( function() {
    	   
    	   $scope.custCode = this.parentNode.id;
    	  var url='/#/'+'/customer/View?custCode='+$scope.custCode;
         window.open(url);
    
       });
       
       $('.child1').click( function() {
    	   $scope.salesId = this.parentNode.id.replace("<span","");
    	   $http.get('/app/commonUtility/getcustomer').success(function(data) {

				$scope.customCustomerList = data.commonUtilityBean;
				for(var i=0;i<data.commonUtilityBean.length;i++){
					if(data.commonUtilityBean[i].id == $scope.salesId){
						
						$scope.custCode = data.commonUtilityBean[i].text;
					}
				}
				 ngDialog
         				.open({
         					scope : $scope,
         					template : '/views/master/territory/territorySalesCalendarEntry.jsp',
         					controller : $controller(
         							'salescanlendarCtrl',
         							{
         								$scope:$scope,
         								$stateParams:$stateParams,
         								toaster:toaster,
         								$rootScope:$rootScope,
         								$http:$http, 
         								$location:$location,
         								ngDialog:ngDialog, 
         								logger:logger, 
         								$controller:$controller,
         								utilsService:utilsService,
         								$state:$state,
         								sharedProperties:sharedProperties,
         								$filter:$filter,
         								$window:$window,
         								validationService:validationService,
         								
         							}),
         					className : 'ngdialog-theme-plain',
         					showClose : false,
         					showClose : false,
         					closeByDocument : false,
         					closeByEscape : false,

         				});
         	

			});
    	  
    	 
    
       });
       
       // Contact mode
       
       $('.child2').click( function() {
    	   $scope.customerCode = this.id.replace("<span","");
    	 
    	  
    	  ngDialog
			.open({
				scope : $scope,
				template : '/views/master/territory/customerMettingDetails.jsp',
				controller : $controller(
						'customerDetailsCtrl',
						{
							$scope:$scope,
							$stateParams:$stateParams,
							toaster:toaster,
							$rootScope:$rootScope,
							$http:$http, 
							$location:$location,
							ngDialog:ngDialog, 
							logger:logger, 
							$controller:$controller,
							utilsService:utilsService,
							$state:$state,
							sharedProperties:sharedProperties,
							$filter:$filter,
							$window:$window,
							validationService:validationService,
							
						}),
				className : 'ngdialog-theme-plain',
				showClose : false,
				showClose : false,
				closeByDocument : false,
				closeByEscape : false,

			});
    	  
    	 
    
       });
       
       $('#all').click( function() {                
           $('.tree2 li').each(function(){
               $(this).toggleClass('active');
               
               $(this).children('ul').slideToggle('fast');
           });
       });     
}

   
   function fetchGroupHeadListInactiveCust(regionValue){
       var strLI, strULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('region', regionValue);
       $.ajax({
    	   type: "POST",
           url : $stateParams.tenantid+"/app/territory/getTerritoryHeadCounProperty",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.groupHeadList = datas.chartList;;
               $.each($scope.groupHeadList, function() {
                   strLI+='<li class=\'parent\' id='+this.headName+' ><a  style="color: black;" >'+this.headName+'</a>';
                   var subgrpData=fetchTerritoryLocationInactiveCust(this.headCode);
                   strLI+=subgrpData.replace('undefined', '')+'</li>';
               });              
            }
          
       });
       var strULend='</ul>';
       var strGrpHeadULEle=strULstart+strLI+strULend;
         
   
   return strGrpHeadULEle;
}
   
   function fetchTerritoryLocationInactiveCust(territoryHead){
       var strLocLI, strLocULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryHead', territoryHead);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getlocationTerrHead",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.terrLocation = datas.chartList;
               $.each($scope.terrLocation, function() {
            	   strLocLI+='<li class=\'parent\' id='+this.locationCode+' ><a  style="color: black;" >'+this.locationCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchSubGroupHeadDataInactiveCust(this.locationCode);                    
                   strLocLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strLocULend='</ul>';
       var strLocULele=strLocULstart+strLocLI+strLocULend;
       
       return strLocULele;
   }
   
   
   function fetchSubGroupHeadDataInactiveCust(locationcode){
       var strSgLI, strSgULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('locationcode', locationcode);
       frmData.append('propCode',$scope.propCode);
       $.ajax({
           type: "POST",
           url: $stateParams.tenantid+"/app/territory/getTerritoryCodeBaseLoc",
           data: frmData,
           async: false,
           contentType: false,
           processData: false,
           success: function(datas) {                
               $scope.subGroupHeadList = datas.chartList;
               $scope.acctList=$scope.acctList.concat(datas.chartList);
               console.log($scope.acctList);
               $.each($scope.subGroupHeadList, function() {
            	   strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a  style="color: black;" >'+this.territoryCode+'</a>';
                  // strSgLI+='<li class=\'parent\' id='+this.territoryCode+' ><a><b>'+this.territoryCode+'</b>-'+this.territoryCode+'</a>';
                   
                   var acctHeadStr=fetchAccountHeadDataInactiveCust(this.territoryCode);                    
                   strSgLI+=acctHeadStr.replace('undefined', '')+'</li>';                  
                           
               });                  
            }           
       });
       
       var strSgULend='</ul>';
       var strSubGrpULele=strSgULstart+strSgLI+strSgULend;
       
       return strSubGrpULele;
   }
 
   function fetchAccountHeadDataInactiveCust(territoryCode){
       var strAccLi, strAccULstart='<ul>';
       var frmData=new FormData();        
       frmData.append('territoryCode', territoryCode);
       $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getTerritorySales",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
               
               $scope.accountHeadList = datas.chartList;
               $.each($scope.accountHeadList, function() {
				   count++;
				   count1++;
                   //strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a><b>'+this.salesName+'</b>-'+this.salesName+'</a></li>';
                   strAccLi+='<li class=\'parent\' id='+this.salesName+' ><a  style="color: black;" >'+this.salesName+'</a>';
                   var salesHeadStr=customerDataInactiveCust(this.salesCode);                    
                   strAccLi+=salesHeadStr.replace('undefined', '')+'</li>'; 
                   
               });                  
            }
          
       });
       
       var strAccULend='</ul>';
       var s=strAccULstart+strAccLi+strAccULend;
       
       return s;
   }
   
     function customerDataInactiveCust(salesPerson){
    	 var conditionHead = '';
  	   var conditionBody = '';
  	 
  	 var dry20grandCust = 0;
     var dry40grandCust = 0;
     var reefergrandCust = 0;
     var tuesgrandCust = 0;
     var blcountgrandCust = 0;
      
      $scope.grandd20Cust=0;
      $scope.grandd40Cust=0;
      $scope.grandfeererCust=0;
      $scope.grandtuesCust=0;
      $scope.grandblcountCust=0;
      
  	      if($scope.type == "Import"){
  	    	$scope.flag = true;
  	          conditionHead ='<th   colspan = "1" style="width: 5%;">DO</th>'
  	      }else if($scope.type == "Export"){
  	          conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
  	      }else if ($scope.type == "Cross Trade"){   
               conditionHead = '<th   colspan = "1" style="width: 5%;">BL</th>';
            }
         else {
        conditionHead ='<th   colspan = "1" style="width: 5%;">BL</th>'
  	
         }
  	
       var cusAccLi, cusULstart='<ul><table id="headtableregionInactiveCust'+count+'" style="border:1px solid black;"> <thead><tr><th colspan = "1"  style="width: 5%;">S.NO</th><th colspan = "2" style="width: 30%;">CUSTOMER</th><th colspan = "1" style="width: 5%;">Dry 20 units</th><th colspan = "1" style="width: 5%;">Dry 40 units</th><th   colspan = "1" style="width: 5%;">RF 40 units</th><th   colspan = "1" style="width: 5%;">TEU</th>'+conditionHead+'</tr></thead></table>';
       var frmData=new FormData();        
       frmData.append('salesPerson', salesPerson);
       frmData.append('year', $scope.year);
       frmData.append('month', $scope.month);
       frmData.append('region', $scope.region[0]);
       frmData.append('type', $scope.type);
         $.ajax({
           type : "POST",
           url : 	$stateParams.tenantid+"/app/territory/getSalesPersonRegInactiveCust",
           data : frmData,
           async: false,
           contentType: false,
           processData: false,
           success : function(datas) {
                var index = 0;
               $scope.accountHeadList = datas.chartList;
               $.each($scope.accountHeadList, function() {
                   index++;
                   
        if (this.customerName == 'Total'){
 	   	 var calend = '';
 		  index = '';
 		  
 		 dry20grandCust = this.dry20
         dry40grandCust = this.dry40
         reefergrandCust = this.reefer
         tuesgrandCust = this.teus
         blcountgrandCust = this.blcount
         
         $scope.d20grandtotalCust.push(dry20grandCust);
         $scope.d40grandtotalCust.push(dry40grandCust);
         $scope.feerergrandtotalCust.push(reefergrandCust);
         $scope.tuesgrandtotalCust.push(tuesgrandCust);
         $scope.blcountgrandtotalCust.push(blcountgrandCust);
         
         for(let i=0;i<$scope.d20grandtotalCust.length;i++){
        	 $scope.grandd20Cust  += $scope.d20grandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.d40grandtotalCust.length;i++){
        	 $scope.grandd40Cust  += $scope.d40grandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.feerergrandtotalCust.length;i++){
        	 $scope.grandfeererCust  += $scope.feerergrandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.tuesgrandtotalCust.length;i++){
        	 $scope.grandtuesCust  += $scope.tuesgrandtotalCust[i];
        	 }
         
         for(let i=0;i<$scope.blcountgrandtotalCust.length;i++){
        	 $scope.grandblcountCust  += $scope.blcountgrandtotalCust[i];
        	 }
             $scope.d20Cust.push($scope.grandd20Cust);
             $scope.d40Cust.push($scope.grandd40Cust);
             $scope.reeferCust.push($scope.grandfeererCust);
             $scope.tuesCust.push($scope.grandtuesCust);
             $scope.blcountCust.push($scope.grandblcountCust);
	      }
	     else {
	  	 var calend = '<i class="fa fa-calendar child1" style="color: #007af8;"   id='+this.customerCode+'></i>';
	    	
       	}
	 
           cusAccLi+='<tbody><tr><td style="width: 5%; color: black;text-align: center;">'+index+'</td><td style="width: 30%; color: black;   text-align: left;"><li class=\'child\'  style = "list-style-type: none; margin: 0;padding: 0;"  id='+this.customerCode+' ><a  style="color: black;"  >'+this.customerName+'</a>'+calend+'</td><td style="    width: 5%;color: black;">'+this.dry20+'</td><td style="    width: 5%;color: black;">'+this.dry40+'</td><td style="    width: 5%;color: black;">'+this.reefer+'</td><td style="    width: 5%;color: black;">'+this.teus+'</td><td style="  width: 5%;color: black;">'+this.blcount+'</td></tr></tbody></li>';
            	  
               });                  
            }
          
       });
       
        if($scope.accountHeadList.length==0){
		   
		   cusAccLi='<tbody><tr><td style="width: 100%; color: black;text-align: center;"><i>No Records Found</i></td></tr></tbody></li>';
	   }
	   
       var cusAccLitemp = '<table  id="dettableregionInactiveCust'+count1+'" style="border:2px solid black;">';
       var cusAccULend='</table> </ul>';
       var str=cusULstart+cusAccLitemp+cusAccLi+cusAccULend;
       
       return str;
   }
   
     $scope.d20grandCust = $scope.d20Cust.at(-1)
     $scope.d40grandCust = $scope.d40Cust.at(-1)
     $scope.reefergrandCust = $scope.reeferCust.at(-1)
     $scope.tuesgrandCust = $scope.tuesCust.at(-1)
     $scope.blcountgrandCust = $scope.blcountCust.at(-1)
        
  $scope.exportExcel = function(){
 	$scope.countryExcel.countryFlag = true;
 	$scope.countryExcel.userId = $scope.empId;
 	$scope.countryExcel.propCode = $scope.propCode;
 	$scope.countryExcel.sizeType = $scope.territory.sizeType ;
 	
   	   	 $http.post('app/territory/ExportExcel', $scope.countryExcel).success(function(response) {
   	                if(response){
  	                    
  	                    $("#terriEx").bind('click', function() {
  	                    });
  	                    $('#terriEx').simulateClick('click');
  	                    logger.logSuccess("Exported successfully!");
  	                }else{
  	                    logger.logError("Failed to export");
  	                }
  	                
  	            }).error(function(response) {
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
 
 
      

 $scope.cancel = function (){
	 $state.go("app.crm.territory.territoryList");
 }


});





