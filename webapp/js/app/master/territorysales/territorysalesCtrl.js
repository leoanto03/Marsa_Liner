'use strict';
app.controller('territorysalesListCtrl', function($scope,$stateParams, $rootScope,$timeout, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,$injector,$controller) 
{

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
	            		country:'',
	            		tocountry : '',
	            		month:'',
	            		year:'',
	            		type:'',
	            		toRegion:'',
	            		regionTs1:'',
	            		countryTs1:'',
	            		monthTs1:'',
	            		yearTs1:'',
	            		territoryCodeTs1:'',
	            		polregionTs1:'',
	            		polregionTs2:'',
	            		formCode:'F65427',
	            		agentCode:'',
	            		propertyCode:'',
	            		userId:'',
	            		tsCode:'',
	            		requestedBy:'',
	                    requestedDate:'',
	                    requestDetails:''
	                    
	            };            
	                   
	                   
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
	  
	  
	                   
	                   
	                  
	                   
  
 /* $scope.yrList = [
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
	     {id: 'DRY', text: 'DRY'},
	     {id: 'REEFER', text: 'REEFER'},
	     {id: 'ALL',text: 'ALL'},
    	 
	  ];
    
    $scope.empId = $('#empId').val();   
    
    $http.post('app/territory/listTerritoryUsers', $scope.territory).success(function(response) {
		
		if(response.success){
			
			$scope.territory.regionNew=response.userInfoBean.region;
			$scope.propertyCode=response.propertycode;
			$scope.territory.propertyCode=response.propertycode;
			 $scope.regionval =response.userInfoBean.region;
			if(response.propertycode=='TC'){
				 $scope.TCFlag=true;
				 $scope.territory.regionTs1=response.userInfoBean.region;
				$scope.territory.countryTs1=response.userInfoBean.country;
				$scope.portList =response.portList;
				$scope.polList=response.portList;
					$scope.territory.territoryCodeTs1=response.userInfoBean.territoryCode;
			}
			else if(response.propertycode=='LC'){
				 $scope.LCFlag=true;
				 $scope.territory.regionTs1=response.userInfoBean.region;
				$scope.territory.countryTs1=response.userInfoBean.country;
					//$scope.territory.polregionTs1=response.userInfoBean.location;
					//$scope.territory.territoryCodeTs1=response.userInfoBean.territoryCode;
				$scope.polList=response.portList;
			}
			else if (response.propertycode=='CC'){
					
				 $scope.CCFlag=true;
				 $scope.territory.regionTs1=response.userInfoBean.region;
				$scope.territory.country=response.userInfoBean.country;
				//$scope.territory.location=response.userInfoBean.location;
				//$scope.territory.territoryCode=response.userInfoBean.territoryCode;
				
				$http.post('app/territory/countryListProperty', $scope.territory).success(function(response) {
					
					if(response.success==true){
						
						$scope.countryList = response.conPropList;
						//$scope.countryListCC = response.conPropList;
					}
				
				});
				

				
			}
			
			
			else if (response.propertycode=='AC'){
					
				 $scope.ACFlag=true;
				 $scope.territory.regionTs1=response.userInfoBean.region;
				$scope.territory.countryTs1=response.userInfoBean.country;
				$scope.territory.agentCode=response.userInfoBean.agentCode;
				
				$http.post('app/territory/agentLocList', $scope.territory).success(function(response) {
				
				if(response.success==true){
				
					$scope.polList = response.agentLocList;
				}
					
				})
				
				
			}
			

			else if(response.propertycode=='RC'){
				
				 $scope.RCFlag=true;
				  							 
					$http.post('app/territory/regList', $scope.territory).success(function(response) {
						
						if(response.success==true){
							
						 	
							   		$scope.regionlist =  response.regPropList;
							   	}
						
				})
			}
			
		}
		
	});
    
    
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
	                $state.go('app.crm.territorysales.territorysalesAdd',{tenantid:$stateParams.tenantid});    
	            };
	            
	               $scope.editRow = function (tsCode,territory){
					   
	                   if($scope.propertyCode=='RC'){
						  $state.go('app.crm.territorysales.territorysalesEdit',{tsCode:tsCode});  
					   }else if($scope.propertyCode!='RC' && territory.monthFlag==true){
						 $state.go('app.crm.territorysales.territorysalesEdit',{tsCode:tsCode});   
					   }else if($scope.propertyCode!='RC' && territory.hourFlag==true){
						 $http.post('app/territorySales/editCheck?tsCode='+ tsCode).success(function(datas) {
							 if(datas.isSuccess==true){	
								 $state.go('app.crm.territorysales.territorysalesEdit',{tsCode:tsCode});  
							 }else{
								logger.logError(datas.message); 
							 }
						 }) 
					   }
	                    
	               }
	            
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
	            
	               $http.get('app/commonUtility/regionList').success(function(datas) {
	            	console.log(datas);
	               
	                
	                var item={};
	        		
	        		item = {
	        				"id" : 'ALL',
	        				"text" : 'ALL',
	        			
	        				};
	        				
	        		datas.regionlCommonUtilityBean.push(item);
	        		 $scope.toRegionList = datas.regionlCommonUtilityBean;
	            });
	        
	        
	        
	         $scope.deleteRow = function(code) {
        ngDialog.openConfirm().then(function() {
        
            var url = 'app/territorySales/delete?code=' + code;
            $http.get(url).success(function(result){
                if (result.isSuccess ==  true) {
                    logger.logSuccess("Deleted successfully");
                    $state.reload();
               } else {
                    logger.logError("You Can't Delete this Record, Related Data Exist! ");
                }
            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
    };
    
    //Added 28/11/2023 
    $scope.request = function(code) {
		$scope.territory.tsCode=code;
		
		$http.post('app/territorySales/getRequestVerify',$scope.territory).success(function(response) {
		  
		  if(response.isSuccess==true){	
			 $scope.territory.tsCode=response.tsCode;
			 $scope.territory.requestedBy=response.requestedBy;
			 $scope.territory.requestedDate=response.requestedDate;
			 $scope.territory.requestDetails=response.requestDetails;
			  
			  ngDialog.open({
                 template : 'requestPopup',
                 scope :$scope
            });
         }else{
			
			$http.post('app/territorySales/requestSave',$scope.territory).success(function(response) {
			
			  if(response.isSuccess==true){
			     logger.logSuccess("Request Send Successfully!"); 
			  }else{
			     logger.logError("Error..!!");	
			  }
			
		   }); 
		 }
         
	   });
	};
    
    $scope.approve = function(code) {
		$scope.territory.tsCode=code;
		$http.post('app/territorySales/getRequestDetails',$scope.territory).success(function(response) {
		  
		  if(response.isSuccess==true){	
			 $scope.territory.tsCode=response.tsCode;
			 $scope.territory.requestedBy=response.requestedBy;
			 $scope.territory.requestedDate=response.requestedDate;
			 $scope.territory.requestDetails=response.requestDetails;
			  
			  ngDialog.open({
                 template : 'approvePopup',
                 scope :$scope
            });
         }
         
	   });
		 
     };
    
    
    $scope.approvedata = function(territory) {
		
		$http.post('app/territorySales/approve',territory).success(function(response) {
			if(response.isSuccess==true){
			  logger.logSuccess("Approved Successfully!"); 
			   ngDialog.close();
			   $state.reload();
			}else{
			  logger.logError("Error..!!");	
			}
			
		});
    };
    
    $scope.cancelpopup = function() {
	   ngDialog.close();
	}
  
	 $scope.$watch('territory.region',function(newValue, oldValue) {
						if (newValue != ''&& newValue != undefined) {
							if($scope.territory.propertyCode !='CC'){
							$http.get('app/territory/countryList?region='+ newValue).success(
									function(datas) {
										$scope.regionval = newValue;
										$scope.countryList = datas;
									})
							}
							} 
					});
	 
	 


	           $scope.$watch('territory.month',function(newValue, oldValue) {
		 
						if (newValue != ''&& newValue != undefined) { 
					 
							   for (var i = 0; i<$scope.monList.length;i++){
								  
								  if ($scope.monList[i].id == newValue){
									  
 									  $scope.territory.monthName  = $scope.monList[i].text;

								  }
								  
								  
								  
							  }
							
							
							
						} 
					});
	 
	 
	 
	 
	 
	 
	 
    
    $scope.$watchCollection('[territory.toRegion,territory.country,territory.territoryCode,territory.month,territory.year,territorypolregion]', function(newValue, oldValue) {
		
		if ($scope.salesplan.month != 1){
			$scope.salesplan.monthval = $scope.salesplan.month - 1;
			$scope.salesplan.yearval = $scope.salesplan.year;
		}else {
			$scope.salesplan.monthval = 12;
			$scope.salesplan.yearval = $scope.salesplan.year - 1;}
		
	
			
			if($scope.salesplan.country!="" && $scope.salesplan.toRegion!="" && $scope.salesplan.territoryCode!="" && $scope.salesplan.month!="" && $scope.salesplan.year!="" && $scope.salesplan.polregion != "" ){
				
				 if(!$scope.isEdit){
					$http.post('app/territorySales/getTerritoryPortCodePair',$scope.salesplan).success(function(datas) {
					
						if (datas.resMap.count > 0){
							$scope.saveflag = true;
							logger.logError("Territory Outlook already exists for the selected options!")
						} else {
						$scope.saveflag = false;
						$scope.outLookMap = datas.resMap.outLookMap;
						$scope.podCodeList1 = datas.resMap.podList;
						 
						console.log($scope.outLookMap)
						}
						
						});
					}
						
						$(".table-responsive").css("display","block");
		    	}
		    	
	});
    
    
    $scope.$watch('territory.country',function(newValue, oldValue) {
		if (newValue != ''&& newValue != undefined) {
			
			if($scope.propertyCode!='TC'&&$scope.propertyCode!='LC'){
			$http.get('app/territory/portListRegBased?region='+$scope.regionval +'&country='+newValue).success(function(datas) {
						$scope.polList = datas.portList;
					})
			
			}
			
			$http.get('app/territory/territoryList?country='+ newValue).success(
					function(datas) {
						$scope.territoryList = datas;
					})
											
		} 
	});
	
	
    $scope.popuplist= [];
    var formCode= "F65427";
    
    
    
    $scope.view = function(){
		
		$http.post('app/commonUtility/getManualLogic',formCode).success(function(data) {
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

    
    $scope.$watch('territory.countryTs1',function(newValue, oldValue) {
		if (newValue != ''&& newValue != undefined) {
			
			if($scope.propertyCode!='TC'&&$scope.propertyCode!='LC'){
			$http.get('app/territory/portListRegBased?region='+$scope.regionval +'&country='+newValue).success(function(datas) {
						$scope.polList = datas.portList;
					})
			
			}
			
			$http.get('app/territory/territoryList?country='+ newValue).success(
					function(datas) {
						$scope.territoryList = datas;
					})
											
		} 
	});
	
    
    //rights

    $http.post('app/territory/listTerritoryUsers', $scope.territory).success(function(response) {
		
		if(response.success){
			
			$scope.territory.regionNew=response.userInfoBean.region;
			$scope.propertyCode=response.propertycode;
			$scope.territory.propertyCode=response.propertycode;
			
			if(response.propertycode=='TC'){
				 $scope.TCFlag=true;
				 $scope.territory.regionTs1=response.userInfoBean.region;
				$scope.territory.countryTs1=response.userInfoBean.country;
					//$scope.territory.polregionTs1=response.userInfoBean.location;
					$scope.territory.territoryCodeTs1=response.userInfoBean.territoryCode;
					 $scope.portList =response.portList;
			}
			else if(response.propertycode=='LC'){
				 $scope.LCFlag=true;
				 $scope.territory.regionTs1=response.userInfoBean.region;
				$scope.territory.countryTs1=response.userInfoBean.country;
					//$scope.territory.polregionTs1=response.userInfoBean.location;
					//$scope.territory.territoryCodeTs1=response.userInfoBean.territoryCode;
				 $scope.portList =response.portList;
			}
			else if (response.propertycode=='CC'){
					
				 $scope.CCFlag=true;
				 $scope.territory.regionTs1=response.userInfoBean.region;
				$scope.territory.country=response.userInfoBean.country;
				//$scope.territory.location=response.userInfoBean.location;
				//$scope.territory.territoryCode=response.userInfoBean.territoryCode;
				
				$http.post('app/territory/countryListProperty', $scope.territory).success(function(response) {
					
					if(response.success==true){
						
						$scope.countryList = response.conPropList;
						//$scope.countryListCC = response.conPropList;
					}
				
				});
				

				
			}
			
			
			else if (response.propertycode=='AC'){
					
				 $scope.ACFlag=true;
				 $scope.territory.regionTs1=response.userInfoBean.region;
				$scope.territory.countryTs1=response.userInfoBean.country;
				$scope.territory.agentCode=response.userInfoBean.agentCode;
				
				$http.post('app/territory/agentLocList', $scope.territory).success(function(response) {
				
				if(response.success==true){
				
					$scope.polList = response.agentLocList;
				}
					
				})
				
				
			}
			

			else if(response.propertycode=='RC'){
				
				 $scope.RCFlag=true;
				  							 
					$http.post('app/territory/regList', $scope.territory).success(function(response) {
						
						if(response.success==true){
							
						 	
							   		$scope.regionlist =  response.regPropList;
							   	}
						
				})
			}
			
		}
		
	});

    
    //TerritorySummaryReport
   
    $scope.TerritorySummaryReportEmpty =function(){
    	
    	 $scope.totalNAOd20 = 0;
    	    $scope.totalNAOd40h = 0;
    	    $scope.totalNAOr40h = 0;
    	    $scope.totalNAOtues = 0;
    	    
    	    $scope.totalNArd20 = 0;
    	    $scope.totalNArd40h = 0;
    	    $scope.totalNArr40h = 0;
    	    $scope.totalNArusd = 0;
    	    
    	    
    	    $scope.totalSEAOd20 = 0;
    	    $scope.totalSEAOd40h = 0;
    	    $scope.totalSEAOr40h = 0;
    	    $scope.totalSEAOtues = 0;
    	    
    	    $scope.totalSEArd20 = 0;
    	    $scope.totalSEArd40h = 0;
    	    $scope.totalSEArr40h = 0;
    	    $scope.totalSEArusd = 0;
    	    
    	    
    	    $scope.totalSAOd20 = 0;
    	    $scope.totalSAOd40h = 0;
    	    $scope.totalSAOr40h = 0;
    	    $scope.totalSAOtues = 0;
    	    
    	    $scope.totalSArd20 = 0;
    	    $scope.totalSArd40h = 0;
    	    $scope.totalSArr40h = 0;
    	    $scope.totalSArusd = 0;
    	    
    	    
    	    $scope.totalMEOd20 = 0;
    	    $scope.totalMEOd40h = 0;
    	    $scope.totalMEOr40h = 0;
    	    $scope.totalMEOtues = 0;
    	    
    	    $scope.totalMErd20 = 0;
    	    $scope.totalMErd40h = 0;
    	    $scope.totalMErr40h = 0;
    	    $scope.totalMErusd = 0;
    	    
    	    
    	    $scope.totalRSOd20 = 0;
    	    $scope.totalRSOd40h = 0;
    	    $scope.totalRSOr40h = 0;
    	    $scope.totalRSOtues = 0;
    	    
    	    $scope.totalRSrd20 = 0;
    	    $scope.totalRSrd40h = 0;
    	    $scope.totalRSrr40h = 0;
    	    $scope.totalRSrusd = 0;
    	    
    	    
    	    $scope.totalEAOd20 = 0;
    	    $scope.totalEAOd40h = 0;
    	    $scope.totalEAOr40h = 0;
    	    $scope.totalEAOtues = 0;
    	    
    	    $scope.totalEArd20 = 0;
    	    $scope.totalEArd40h = 0;
    	    $scope.totalEArr40h = 0;
    	    $scope.totalEArusd = 0;
    	    
    	    $scope.totalMEDOd20 = 0;
    	    $scope.totalMEDOd40h = 0;
    	    $scope.totalMEDOr40h = 0;
    	    $scope.totalMEDOtues = 0;
    	    
    	    $scope.totalMEDrd20 = 0;
    	    $scope.totalMEDrd40h = 0;
    	    $scope.totalMEDrr40h = 0;
    	    $scope.totalMEDrusd = 0;
    	    
    	    $scope.totalTLOd20 = 0;
    	    $scope.totalTLOd40h = 0;
    	    $scope.totalTLOr40h = 0;
    	    $scope.totalTLOtues = 0;
    	    
    	    $scope.totalTLrd20 = 0;
    	    $scope.totalTLrd40h = 0;
    	    $scope.totalTLrr40h = 0;
    	    $scope.totalTLrusd = 0
    }
    
    //Territory Summary Report total
    
 
    $scope.totalNAOd20 = 0;
    $scope.totalNAOd40h = 0;
    $scope.totalNAOr40h = 0;
    $scope.totalNAOtues = 0;
    
    $scope.totalNArd20 = 0;
    $scope.totalNArd40h = 0;
    $scope.totalNArr40h = 0;
    $scope.totalNArusd = 0;
    
    
    $scope.totalSEAOd20 = 0;
    $scope.totalSEAOd40h = 0;
    $scope.totalSEAOr40h = 0;
    $scope.totalSEAOtues = 0;
    
    $scope.totalSEArd20 = 0;
    $scope.totalSEArd40h = 0;
    $scope.totalSEArr40h = 0;
    $scope.totalSEArusd = 0;
    
    
    $scope.totalSAOd20 = 0;
    $scope.totalSAOd40h = 0;
    $scope.totalSAOr40h = 0;
    $scope.totalSAOtues = 0;
    
    $scope.totalSArd20 = 0;
    $scope.totalSArd40h = 0;
    $scope.totalSArr40h = 0;
    $scope.totalSArusd = 0;
    
    
    $scope.totalMEOd20 = 0;
    $scope.totalMEOd40h = 0;
    $scope.totalMEOr40h = 0;
    $scope.totalMEOtues = 0;
    
    $scope.totalMErd20 = 0;
    $scope.totalMErd40h = 0;
    $scope.totalMErr40h = 0;
    $scope.totalMErusd = 0;
    
    
    $scope.totalRSOd20 = 0;
    $scope.totalRSOd40h = 0;
    $scope.totalRSOr40h = 0;
    $scope.totalRSOtues = 0;
    
    $scope.totalRSrd20 = 0;
    $scope.totalRSrd40h = 0;
    $scope.totalRSrr40h = 0;
    $scope.totalRSrusd = 0;
    
    
    $scope.totalEAOd20 = 0;
    $scope.totalEAOd40h = 0;
    $scope.totalEAOr40h = 0;
    $scope.totalEAOtues = 0;
    
    $scope.totalEArd20 = 0;
    $scope.totalEArd40h = 0;
    $scope.totalEArr40h = 0;
    $scope.totalEArusd = 0;
    
    $scope.totalMEDOd20 = 0;
    $scope.totalMEDOd40h = 0;
    $scope.totalMEDOr40h = 0;
    $scope.totalMEDOtues = 0;
    
    $scope.totalMEDrd20 = 0;
    $scope.totalMEDrd40h = 0;
    $scope.totalMEDrr40h = 0;
    $scope.totalMEDrusd = 0;
    
    $scope.totalTLOd20 = 0;
    $scope.totalTLOd40h = 0;
    $scope.totalTLOr40h = 0;
    $scope.totalTLOtues = 0;
    
    $scope.totalTLrd20 = 0;
    $scope.totalTLrd40h = 0;
    $scope.totalTLrr40h = 0;
    $scope.totalTLrusd = 0
    
  //Location Summary Report total
   $scope.locSumReportempty = function () {
    	
    	 $scope.totalLocSumNAOd20 = 0;
    	    $scope.totalLocSumNAOd40h = 0;
    	    $scope.totalLocSumNAOr40h = 0;
    	    $scope.totalLocSumNAOtues = 0;
    	    
    	    $scope.totalLocSumNArd20 = 0;
    	    $scope.totalLocSumNArd40h = 0;
    	    $scope.totalLocSumNArr40h = 0;
    	    $scope.totalLocSumNArusd = 0;
    	    
    	    
    	    $scope.totalLocSumSEAOd20 = 0;
    	    $scope.totalLocSumSEAOd40h = 0;
    	    $scope.totalLocSumSEAOr40h = 0;
    	    $scope.totalLocSumSEAOtues = 0;
    	    
    	    $scope.totalLocSumSEArd20 = 0;
    	    $scope.totalLocSumSEArd40h = 0;
    	    $scope.totalLocSumSEArr40h = 0;
    	    $scope.totalLocSumSEArusd = 0;
    	    
    	    
    	    $scope.totalLocSumSAOd20 = 0;
    	    $scope.totalLocSumSAOd40h = 0;
    	    $scope.totalLocSumSAOr40h = 0;
    	    $scope.totalLocSumSAOtues = 0;
    	    
    	    $scope.totalLocSumSArd20 = 0;
    	    $scope.totalLocSumSArd40h = 0;
    	    $scope.totalLocSumSArr40h = 0;
    	    $scope.totalLocSumSArusd = 0;
    	    
    	    
    	    $scope.totalLocSumMEOd20 = 0;
    	    $scope.totalLocSumMEOd40h = 0;
    	    $scope.totalLocSumMEOr40h = 0;
    	    $scope.totalLocSumMEOtues = 0;
    	    
    	    $scope.totalLocSumMErd20 = 0;
    	    $scope.totalLocSumMErd40h = 0;
    	    $scope.totalLocSumMErr40h = 0;
    	    $scope.totalLocSumMErusd = 0;
    	    
    	    
    	    $scope.totalLocSumRSOd20 = 0;
    	    $scope.totalLocSumRSOd40h = 0;
    	    $scope.totalLocSumRSOr40h = 0;
    	    $scope.totalLocSumRSOtues = 0;
    	    
    	    $scope.totalLocSumRSrd20 = 0;
    	    $scope.totalLocSumRSrd40h = 0;
    	    $scope.totalLocSumRSrr40h = 0;
    	    $scope.totalLocSumRSrusd = 0;
    	    
    	    
    	    $scope.totalLocSumEAOd20 = 0;
    	    $scope.totalLocSumEAOd40h = 0;
    	    $scope.totalLocSumEAOr40h = 0;
    	    $scope.totalLocSumEAOtues = 0;
    	    
    	    $scope.totalLocSumEArd20 = 0;
    	    $scope.totalLocSumEArd40h = 0;
    	    $scope.totalLocSumEArr40h = 0;
    	    $scope.totalLocSumEArusd = 0;
    	    
    	    $scope.totalLocSumMEDOd20 = 0;
    	    $scope.totalLocSumMEDOd40h = 0;
    	    $scope.totalLocSumMEDOr40h = 0;
    	    $scope.totalLocSumMEDOtues = 0;
    	    
    	    $scope.totalLocSumMEDrd20 = 0;
    	    $scope.totalLocSumMEDrd40h = 0;
    	    $scope.totalLocSumMEDrr40h = 0;
    	    $scope.totalLocSumMEDrusd = 0;
    	    
    	    
    	    $scope.totalLocSumTLOd20 = 0;
    	    $scope.totalLocSumTLOd40h = 0;
    	    $scope.totalLocSumTLOr40h = 0;
    	    $scope.totalLocSumTLOtues = 0;
    	    
    	    $scope.totalLocSumTLrd20 = 0;
    	    $scope.totalLocSumTLrd40h = 0;
    	    $scope.totalLocSumTLrr40h = 0;
    	    $scope.totalLocSumTLrusd = 0;
    	
    }
    $scope.totalLocSumNAOd20 = 0;
    $scope.totalLocSumNAOd40h = 0;
    $scope.totalLocSumNAOr40h = 0;
    $scope.totalLocSumNAOtues = 0;
    
    $scope.totalLocSumNArd20 = 0;
    $scope.totalLocSumNArd40h = 0;
    $scope.totalLocSumNArr40h = 0;
    $scope.totalLocSumNArusd = 0;
    
    
    $scope.totalLocSumSEAOd20 = 0;
    $scope.totalLocSumSEAOd40h = 0;
    $scope.totalLocSumSEAOr40h = 0;
    $scope.totalLocSumSEAOtues = 0;
    
    $scope.totalLocSumSEArd20 = 0;
    $scope.totalLocSumSEArd40h = 0;
    $scope.totalLocSumSEArr40h = 0;
    $scope.totalLocSumSEArusd = 0;
    
    
    $scope.totalLocSumSAOd20 = 0;
    $scope.totalLocSumSAOd40h = 0;
    $scope.totalLocSumSAOr40h = 0;
    $scope.totalLocSumSAOtues = 0;
    
    $scope.totalLocSumSArd20 = 0;
    $scope.totalLocSumSArd40h = 0;
    $scope.totalLocSumSArr40h = 0;
    $scope.totalLocSumSArusd = 0;
    
    
    $scope.totalLocSumMEOd20 = 0;
    $scope.totalLocSumMEOd40h = 0;
    $scope.totalLocSumMEOr40h = 0;
    $scope.totalLocSumMEOtues = 0;
    
    $scope.totalLocSumMErd20 = 0;
    $scope.totalLocSumMErd40h = 0;
    $scope.totalLocSumMErr40h = 0;
    $scope.totalLocSumMErusd = 0;
    
    
    $scope.totalLocSumRSOd20 = 0;
    $scope.totalLocSumRSOd40h = 0;
    $scope.totalLocSumRSOr40h = 0;
    $scope.totalLocSumRSOtues = 0;
    
    $scope.totalLocSumRSrd20 = 0;
    $scope.totalLocSumRSrd40h = 0;
    $scope.totalLocSumRSrr40h = 0;
    $scope.totalLocSumRSrusd = 0;
    
    
    $scope.totalLocSumEAOd20 = 0;
    $scope.totalLocSumEAOd40h = 0;
    $scope.totalLocSumEAOr40h = 0;
    $scope.totalLocSumEAOtues = 0;
    
    $scope.totalLocSumEArd20 = 0;
    $scope.totalLocSumEArd40h = 0;
    $scope.totalLocSumEArr40h = 0;
    $scope.totalLocSumEArusd = 0;
    
    $scope.totalLocSumMEDOd20 = 0;
    $scope.totalLocSumMEDOd40h = 0;
    $scope.totalLocSumMEDOr40h = 0;
    $scope.totalLocSumMEDOtues = 0;
    
    $scope.totalLocSumMEDrd20 = 0;
    $scope.totalLocSumMEDrd40h = 0;
    $scope.totalLocSumMEDrr40h = 0;
    $scope.totalLocSumMEDrusd = 0;
    
    $scope.totalLocSumTLOd20 = 0;
    $scope.totalLocSumTLOd40h = 0;
    $scope.totalLocSumTLOr40h = 0;
    $scope.totalLocSumTLOtues = 0;
    
    $scope.totalLocSumTLrd20 = 0;
    $scope.totalLocSumTLrd40h = 0;
    $scope.totalLocSumTLrr40h = 0;
    $scope.totalLocSumTLrusd = 0;
    
    
    
    
    //Location Summary - II Report total
    $scope.locSumReportempty2 = function () {
     	
     	    $scope.totalLocSum2NAOd20 = 0;
     	    $scope.totalLocSum2NAOd40h = 0;
     	    $scope.totalLocSum2NAOr40h = 0;
     	    $scope.totalLocSum2NAOtues = 0;
     	    
     	    $scope.totalLocSum2NArd20 = 0;
     	    $scope.totalLocSum2NArd40h = 0;
     	    $scope.totalLocSum2NArr40h = 0;
     	    $scope.totalLocSum2NArusd = 0;
     	    
     	    
     	    $scope.totalLocSum2SEAOd20 = 0;
     	    $scope.totalLocSum2SEAOd40h = 0;
     	    $scope.totalLocSum2SEAOr40h = 0;
     	    $scope.totalLocSum2SEAOtues = 0;
     	    
     	    $scope.totalLocSum2SEArd20 = 0;
     	    $scope.totalLocSum2SEArd40h = 0;
     	    $scope.totalLocSum2SEArr40h = 0;
     	    $scope.totalLocSum2SEArusd = 0;
     	    
     	    
     	    $scope.totalLocSum2SAOd20 = 0;
     	    $scope.totalLocSum2SAOd40h = 0;
     	    $scope.totalLocSum2SAOr40h = 0;
     	    $scope.totalLocSum2SAOtues = 0;
     	    
     	    $scope.totalLocSum2SArd20 = 0;
     	    $scope.totalLocSum2SArd40h = 0;
     	    $scope.totalLocSum2SArr40h = 0;
     	    $scope.totalLocSum2SArusd = 0;
     	    
     	    
     	    $scope.totalLocSum2MEOd20 = 0;
     	    $scope.totalLocSum2MEOd40h = 0;
     	    $scope.totalLocSum2MEOr40h = 0;
     	    $scope.totalLocSum2MEOtues = 0;
     	    
     	    $scope.totalLocSum2MErd20 = 0;
     	    $scope.totalLocSum2MErd40h = 0;
     	    $scope.totalLocSum2MErr40h = 0;
     	    $scope.totalLocSum2MErusd = 0;
     	    
     	    
     	    $scope.totalLocSum2RSOd20 = 0;
     	    $scope.totalLocSum2RSOd40h = 0;
     	    $scope.totalLocSum2RSOr40h = 0;
     	    $scope.totalLocSum2RSOtues = 0;
     	    
     	    $scope.totalLocSum2RSrd20 = 0;
     	    $scope.totalLocSum2RSrd40h = 0;
     	    $scope.totalLocSum2RSrr40h = 0;
     	    $scope.totalLocSum2RSrusd = 0;
     	    
     	    
     	    $scope.totalLocSum2EAOd20 = 0;
     	    $scope.totalLocSum2EAOd40h = 0;
     	    $scope.totalLocSum2EAOr40h = 0;
     	    $scope.totalLocSum2EAOtues = 0;
     	    
     	    $scope.totalLocSum2EArd20 = 0;
     	    $scope.totalLocSum2EArd40h = 0;
     	    $scope.totalLocSum2EArr40h = 0;
     	    $scope.totalLocSum2EArusd = 0;
     	    
     	    $scope.totalLocSum2MEDOd20 = 0;
     	    $scope.totalLocSum2MEDOd40h = 0;
     	    $scope.totalLocSum2MEDOr40h = 0;
     	    $scope.totalLocSum2MEDOtues = 0;
     	    
     	    $scope.totalLocSum2MEDrd20 = 0;
     	    $scope.totalLocSum2MEDrd40h = 0;
     	    $scope.totalLocSum2MEDrr40h = 0;
     	    $scope.totalLocSum2MEDrusd = 0;
     	    
     	    
     	    $scope.totalLocSum2TLOd20 = 0;
     	    $scope.totalLocSum2TLOd40h = 0;
     	    $scope.totalLocSum2TLOr40h = 0;
     	    $scope.totalLocSum2TLOtues = 0;
     	    
     	    $scope.totalLocSum2TLrd20 = 0;
     	    $scope.totalLocSum2TLrd40h = 0;
     	    $scope.totalLocSum2TLrr40h = 0;
     	    $scope.totalLocSum2TLrusd = 0;
     	
     }
     $scope.totalLocSum2NAOd20 = 0;
     $scope.totalLocSum2NAOd40h = 0;
     $scope.totalLocSum2NAOr40h = 0;
     $scope.totalLocSum2NAOtues = 0;
     
     $scope.totalLocSum2NArd20 = 0;
     $scope.totalLocSum2NArd40h = 0;
     $scope.totalLocSum2NArr40h = 0;
     $scope.totalLocSum2NArusd = 0;
     
     
     $scope.totalLocSum2SEAOd20 = 0;
     $scope.totalLocSum2SEAOd40h = 0;
     $scope.totalLocSum2SEAOr40h = 0;
     $scope.totalLocSum2SEAOtues = 0;
     
     $scope.totalLocSum2SEArd20 = 0;
     $scope.totalLocSum2SEArd40h = 0;
     $scope.totalLocSum2SEArr40h = 0;
     $scope.totalLocSum2SEArusd = 0;
     
     
     $scope.totalLocSum2SAOd20 = 0;
     $scope.totalLocSum2SAOd40h = 0;
     $scope.totalLocSum2SAOr40h = 0;
     $scope.totalLocSum2SAOtues = 0;
     
     $scope.totalLocSum2SArd20 = 0;
     $scope.totalLocSum2SArd40h = 0;
     $scope.totalLocSum2SArr40h = 0;
     $scope.totalLocSum2SArusd = 0;
     
     
     $scope.totalLocSum2MEOd20 = 0;
     $scope.totalLocSum2MEOd40h = 0;
     $scope.totalLocSum2MEOr40h = 0;
     $scope.totalLocSum2MEOtues = 0;
     
     $scope.totalLocSum2MErd20 = 0;
     $scope.totalLocSum2MErd40h = 0;
     $scope.totalLocSum2MErr40h = 0;
     $scope.totalLocSum2MErusd = 0;
     
     
     $scope.totalLocSum2RSOd20 = 0;
     $scope.totalLocSum2RSOd40h = 0;
     $scope.totalLocSum2RSOr40h = 0;
     $scope.totalLocSum2RSOtues = 0;
     
     $scope.totalLocSum2RSrd20 = 0;
     $scope.totalLocSum2RSrd40h = 0;
     $scope.totalLocSum2RSrr40h = 0;
     $scope.totalLocSum2RSrusd = 0;
     
     
     $scope.totalLocSum2EAOd20 = 0;
     $scope.totalLocSum2EAOd40h = 0;
     $scope.totalLocSum2EAOr40h = 0;
     $scope.totalLocSum2EAOtues = 0;
     
     $scope.totalLocSum2EArd20 = 0;
     $scope.totalLocSum2EArd40h = 0;
     $scope.totalLocSum2EArr40h = 0;
     $scope.totalLocSum2EArusd = 0;
     
     $scope.totalLocSum2MEDOd20 = 0;
     $scope.totalLocSum2MEDOd40h = 0;
     $scope.totalLocSum2MEDOr40h = 0;
     $scope.totalLocSum2MEDOtues = 0;
     
     $scope.totalLocSum2MEDrd20 = 0;
     $scope.totalLocSum2MEDrd40h = 0;
     $scope.totalLocSum2MEDrr40h = 0;
     $scope.totalLocSum2MEDrusd = 0;
     
     $scope.totalLocSum2TLOd20 = 0;
     $scope.totalLocSum2TLOd40h = 0;
     $scope.totalLocSum2TLOr40h = 0;
     $scope.totalLocSum2TLOtues = 0;
     
     $scope.totalLocSum2TLrd20 = 0;
     $scope.totalLocSum2TLrd40h = 0;
     $scope.totalLocSum2TLrr40h = 0;
     $scope.totalLocSum2TLrusd = 0;
    
  //Country territory SummaryReport 
    $scope.CounTerRepEmpty = function(){
    
    	$scope.totalConSumNAOd20 = 0;
        $scope.totalConSumNAOd40h = 0;
        $scope.totalConSumNAOr40h = 0;
        $scope.totalConSumNAOtues = 0;
        
        $scope.totalConSumNArd20 = 0;
        $scope.totalConSumNArd40h = 0;
        $scope.totalConSumNArr40h = 0;
        $scope.totalConSumNArusd = 0;
        
        
        $scope.totalConSumSEAOd20 = 0;
        $scope.totalConSumSEAOd40h = 0;
        $scope.totalConSumSEAOr40h = 0;
        $scope.totalConSumSEAOtues = 0;
        
        $scope.totalConSumSEArd20 = 0;
        $scope.totalConSumSEArd40h = 0;
        $scope.totalConSumSEArr40h = 0;
        $scope.totalConSumSEArusd = 0;
        
        
        $scope.totalConSumSAOd20 = 0;
        $scope.totalConSumSAOd40h = 0;
        $scope.totalConSumSAOr40h = 0;
        $scope.totalConSumSAOtues = 0;
        
        $scope.totalConSumSArd20 = 0;
        $scope.totalConSumSArd40h = 0;
        $scope.totalConSumSArr40h = 0;
        $scope.totalConSumSArusd = 0;
        
        
        $scope.totalConSumMEOd20 = 0;
        $scope.totalConSumMEOd40h = 0;
        $scope.totalConSumMEOr40h = 0;
        $scope.totalConSumMEOtues = 0;
        
        $scope.totalConSumMErd20 = 0;
        $scope.totalConSumMErd40h = 0;
        $scope.totalConSumMErr40h = 0;
        $scope.totalConSumMErusd = 0;
        
        
        $scope.totalConSumRSOd20 = 0;
        $scope.totalConSumRSOd40h = 0;
        $scope.totalConSumRSOr40h = 0;
        $scope.totalConSumRSOtues = 0;
        
        $scope.totalConSumRSrd20 = 0;
        $scope.totalConSumRSrd40h = 0;
        $scope.totalConSumRSrr40h = 0;
        $scope.totalConSumRSrusd = 0;
        
        
        $scope.totalConSumEAOd20 = 0;
        $scope.totalConSumEAOd40h = 0;
        $scope.totalConSumEAOr40h = 0;
        $scope.totalConSumEAOtues = 0;
        
        $scope.totalConSumEArd20 = 0;
        $scope.totalConSumEArd40h = 0;
        $scope.totalConSumEArr40h = 0;
        $scope.totalConSumEArusd = 0;
        
        $scope.totalConSumMEDOd20 = 0;
        $scope.totalConSumMEDOd40h = 0;
        $scope.totalConSumMEDOr40h = 0;
        $scope.totalConSumMEDOtues = 0;
        
        $scope.totalConSumMEDrd20 = 0;
        $scope.totalConSumMEDrd40h = 0;
        $scope.totalConSumMEDrr40h = 0;
        $scope.totalConSumMEDrusd = 0;
        
        $scope.totalConSumTLOd20 = 0;
        $scope.totalConSumTLOd40h = 0;
        $scope.totalConSumTLOr40h = 0;
        $scope.totalConSumTLOtues = 0;
        
        $scope.totalConSumTLrd20 = 0;
        $scope.totalConSumTLrd40h = 0;
        $scope.totalConSumTLrr40h = 0;
        $scope.totalConSumTLrusd = 0; 
    	
    }
    $scope.totalConSumNAOd20 = 0;
    $scope.totalConSumNAOd40h = 0;
    $scope.totalConSumNAOr40h = 0;
    $scope.totalConSumNAOtues = 0;
    
    $scope.totalConSumNArd20 = 0;
    $scope.totalConSumNArd40h = 0;
    $scope.totalConSumNArr40h = 0;
    $scope.totalConSumNArusd = 0;
    
    
    $scope.totalConSumSEAOd20 = 0;
    $scope.totalConSumSEAOd40h = 0;
    $scope.totalConSumSEAOr40h = 0;
    $scope.totalConSumSEAOtues = 0;
    
    $scope.totalConSumSEArd20 = 0;
    $scope.totalConSumSEArd40h = 0;
    $scope.totalConSumSEArr40h = 0;
    $scope.totalConSumSEArusd = 0;
    
    
    $scope.totalConSumSAOd20 = 0;
    $scope.totalConSumSAOd40h = 0;
    $scope.totalConSumSAOr40h = 0;
    $scope.totalConSumSAOtues = 0;
    
    $scope.totalConSumSArd20 = 0;
    $scope.totalConSumSArd40h = 0;
    $scope.totalConSumSArr40h = 0;
    $scope.totalConSumSArusd = 0;
    
    
    $scope.totalConSumMEOd20 = 0;
    $scope.totalConSumMEOd40h = 0;
    $scope.totalConSumMEOr40h = 0;
    $scope.totalConSumMEOtues = 0;
    
    $scope.totalConSumMErd20 = 0;
    $scope.totalConSumMErd40h = 0;
    $scope.totalConSumMErr40h = 0;
    $scope.totalConSumMErusd = 0;
    
    
    $scope.totalConSumRSOd20 = 0;
    $scope.totalConSumRSOd40h = 0;
    $scope.totalConSumRSOr40h = 0;
    $scope.totalConSumRSOtues = 0;
    
    $scope.totalConSumRSrd20 = 0;
    $scope.totalConSumRSrd40h = 0;
    $scope.totalConSumRSrr40h = 0;
    $scope.totalConSumRSrusd = 0;
    
    
    $scope.totalConSumEAOd20 = 0;
    $scope.totalConSumEAOd40h = 0;
    $scope.totalConSumEAOr40h = 0;
    $scope.totalConSumEAOtues = 0;
    
    $scope.totalConSumEArd20 = 0;
    $scope.totalConSumEArd40h = 0;
    $scope.totalConSumEArr40h = 0;
    $scope.totalConSumEArusd = 0;
    
    $scope.totalConSumMEDOd20 = 0;
    $scope.totalConSumMEDOd40h = 0;
    $scope.totalConSumMEDOr40h = 0;
    $scope.totalConSumMEDOtues = 0;
    
    $scope.totalConSumMEDrd20 = 0;
    $scope.totalConSumMEDrd40h = 0;
    $scope.totalConSumMEDrr40h = 0;
    $scope.totalConSumMEDrusd = 0;
    
    $scope.totalConSumTLOd20 = 0;
    $scope.totalConSumTLOd40h = 0;
    $scope.totalConSumTLOr40h = 0;
    $scope.totalConSumTLOtues = 0;
    
    $scope.totalConSumTLrd20 = 0;
    $scope.totalConSumTLrd40h = 0;
    $scope.totalConSumTLrr40h = 0;
    $scope.totalConSumTLrusd = 0; 
    
    //country to region summary report
    $scope.countRegRepEmpty = function (){
    	
    	 $scope.totalContoRegSumNAOd20 = 0;
    	    $scope.totalContoRegSumNAOd40h = 0;
    	    $scope.totalContoRegSumNAOr40h = 0;
    	    $scope.totalContoRegSumNAOtues = 0;
    	    
    	    $scope.totalContoRegSumNArd20 = 0;
    	    $scope.totalContoRegSumNArd40h = 0;
    	    $scope.totalContoRegSumNArr40h = 0;
    	    $scope.totalContoRegSumNArusd = 0;
    	    
    	    
    	    $scope.totalContoRegSumSEAOd20 = 0;
    	    $scope.totalContoRegSumSEAOd40h = 0;
    	    $scope.totalContoRegSumSEAOr40h = 0;
    	    $scope.totalContoRegSumSEAOtues = 0;
    	    
    	    $scope.totalContoRegSumSEArd20 = 0;
    	    $scope.totalContoRegSumSEArd40h = 0;
    	    $scope.totalContoRegSumSEArr40h = 0;
    	    $scope.totalContoRegSumSEArusd = 0;
    	    
    	    
    	    $scope.totalContoRegSumSAOd20 = 0;
    	    $scope.totalContoRegSumSAOd40h = 0;
    	    $scope.totalContoRegSumSAOr40h = 0;
    	    $scope.totalContoRegSumSAOtues = 0;
    	    
    	    $scope.totalContoRegSumSArd20 = 0;
    	    $scope.totalContoRegSumSArd40h = 0;
    	    $scope.totalContoRegSumSArr40h = 0;
    	    $scope.totalContoRegSumSArusd = 0;
    	    
    	    
    	    $scope.totalContoRegSumMEOd20 = 0;
    	    $scope.totalContoRegSumMEOd40h = 0;
    	    $scope.totalContoRegSumMEOr40h = 0;
    	    $scope.totalContoRegSumMEOtues = 0;
    	    
    	    $scope.totalContoRegSumMErd20 = 0;
    	    $scope.totalContoRegSumMErd40h = 0;
    	    $scope.totalContoRegSumMErr40h = 0;
    	    $scope.totalContoRegSumMErusd = 0;
    	    
    	    
    	    $scope.totalContoRegSumRSOd20 = 0;
    	    $scope.totalContoRegSumRSOd40h = 0;
    	    $scope.totalContoRegSumRSOr40h = 0;
    	    $scope.totalContoRegSumRSOtues = 0;
    	    
    	    $scope.totalContoRegSumRSrd20 = 0;
    	    $scope.totalContoRegSumRSrd40h = 0;
    	    $scope.totalContoRegSumRSrr40h = 0;
    	    $scope.totalContoRegSumRSrusd = 0;
    	    
    	    
    	    $scope.totalContoRegSumEAOd20 = 0;
    	    $scope.totalContoRegSumEAOd40h = 0;
    	    $scope.totalContoRegSumEAOr40h = 0;
    	    $scope.totalContoRegSumEAOtues = 0;
    	    
    	    $scope.totalContoRegSumEArd20 = 0;
    	    $scope.totalContoRegSumEArd40h = 0;
    	    $scope.totalContoRegSumEArr40h = 0;
    	    $scope.totalContoRegSumEArusd = 0;
    	    
    	    $scope.totalContoRegSumMEDOd20 = 0;
    	    $scope.totalContoRegSumMEDOd40h = 0;
    	    $scope.totalContoRegSumMEDOr40h = 0;
    	    $scope.totalContoRegSumMEDOtues = 0;
    	    
    	    $scope.totalContoRegSumMEDrd20 = 0;
    	    $scope.totalContoRegSumMEDrd40h = 0;
    	    $scope.totalContoRegSumMEDrr40h = 0;
    	    $scope.totalContoRegSumMEDrusd = 0;
    	    
    	    $scope.totalContoRegSumTLOd20 = 0;
    	    $scope.totalContoRegSumTLOd40h = 0;
    	    $scope.totalContoRegSumTLOr40h = 0;
    	    $scope.totalContoRegSumTLOtues = 0;
    	    
    	    $scope.totalContoRegSumTLrd20 = 0;
    	    $scope.totalContoRegSumTLrd40h = 0;
    	    $scope.totalContoRegSumTLrr40h = 0;
    	    $scope.totalContoRegSumTLrusd = 0;
    }
    $scope.totalContoRegSumNAOd20 = 0;
    $scope.totalContoRegSumNAOd40h = 0;
    $scope.totalContoRegSumNAOr40h = 0;
    $scope.totalContoRegSumNAOtues = 0;
    
    $scope.totalContoRegSumNArd20 = 0;
    $scope.totalContoRegSumNArd40h = 0;
    $scope.totalContoRegSumNArr40h = 0;
    $scope.totalContoRegSumNArusd = 0;
    
    
    $scope.totalContoRegSumSEAOd20 = 0;
    $scope.totalContoRegSumSEAOd40h = 0;
    $scope.totalContoRegSumSEAOr40h = 0;
    $scope.totalContoRegSumSEAOtues = 0;
    
    $scope.totalContoRegSumSEArd20 = 0;
    $scope.totalContoRegSumSEArd40h = 0;
    $scope.totalContoRegSumSEArr40h = 0;
    $scope.totalContoRegSumSEArusd = 0;
    
    
    $scope.totalContoRegSumSAOd20 = 0;
    $scope.totalContoRegSumSAOd40h = 0;
    $scope.totalContoRegSumSAOr40h = 0;
    $scope.totalContoRegSumSAOtues = 0;
    
    $scope.totalContoRegSumSArd20 = 0;
    $scope.totalContoRegSumSArd40h = 0;
    $scope.totalContoRegSumSArr40h = 0;
    $scope.totalContoRegSumSArusd = 0;
    
    
    $scope.totalContoRegSumMEOd20 = 0;
    $scope.totalContoRegSumMEOd40h = 0;
    $scope.totalContoRegSumMEOr40h = 0;
    $scope.totalContoRegSumMEOtues = 0;
    
    $scope.totalContoRegSumMErd20 = 0;
    $scope.totalContoRegSumMErd40h = 0;
    $scope.totalContoRegSumMErr40h = 0;
    $scope.totalContoRegSumMErusd = 0;
    
    
    $scope.totalContoRegSumRSOd20 = 0;
    $scope.totalContoRegSumRSOd40h = 0;
    $scope.totalContoRegSumRSOr40h = 0;
    $scope.totalContoRegSumRSOtues = 0;
    
    $scope.totalContoRegSumRSrd20 = 0;
    $scope.totalContoRegSumRSrd40h = 0;
    $scope.totalContoRegSumRSrr40h = 0;
    $scope.totalContoRegSumRSrusd = 0;
    
    
    $scope.totalContoRegSumEAOd20 = 0;
    $scope.totalContoRegSumEAOd40h = 0;
    $scope.totalContoRegSumEAOr40h = 0;
    $scope.totalContoRegSumEAOtues = 0;
    
    $scope.totalContoRegSumEArd20 = 0;
    $scope.totalContoRegSumEArd40h = 0;
    $scope.totalContoRegSumEArr40h = 0;
    $scope.totalContoRegSumEArusd = 0;
    
    $scope.totalContoRegSumMEDOd20 = 0;
    $scope.totalContoRegSumMEDOd40h = 0;
    $scope.totalContoRegSumMEDOr40h = 0;
    $scope.totalContoRegSumMEDOtues = 0;
    
    $scope.totalContoRegSumMEDrd20 = 0;
    $scope.totalContoRegSumMEDrd40h = 0;
    $scope.totalContoRegSumMEDrr40h = 0;
    $scope.totalContoRegSumMEDrusd = 0;
    
    $scope.totalContoRegSumTLOd20 = 0;
    $scope.totalContoRegSumTLOd40h = 0;
    $scope.totalContoRegSumTLOr40h = 0;
    $scope.totalContoRegSumTLOtues = 0;
    
    $scope.totalContoRegSumTLrd20 = 0;
    $scope.totalContoRegSumTLrd40h = 0;
    $scope.totalContoRegSumTLrr40h = 0;
    $scope.totalContoRegSumTLrusd = 0;
    
    //region to region
    $scope.RegtoRegReportEmpty = function (){
    	
    	 $scope.totalRegtoRegSumNAOd20 = 0;
    	    $scope.totalRegtoRegSumNAOd40h = 0;
    	    $scope.totalRegtoRegSumNAOr40h = 0;
    	    $scope.totalRegtoRegSumNAOtues = 0;
    	    
    	    $scope.totalRegtoRegSumNArd20 = 0;
    	    $scope.totalRegtoRegSumNArd40h = 0;
    	    $scope.totalRegtoRegSumNArr40h = 0;
    	    $scope.totalRegtoRegSumNArusd = 0;
    	    
    	    
    	    $scope.totalRegtoRegSumSEAOd20 = 0;
    	    $scope.totalRegtoRegSumSEAOd40h = 0;
    	    $scope.totalRegtoRegSumSEAOr40h = 0;
    	    $scope.totalRegtoRegSumSEAOtues = 0;
    	    
    	    $scope.totalRegtoRegSumSEArd20 = 0;
    	    $scope.totalRegtoRegSumSEArd40h = 0;
    	    $scope.totalRegtoRegSumSEArr40h = 0;
    	    $scope.totalRegtoRegSumSEArusd = 0;
    	    
    	    
    	    $scope.totalRegtoRegSumSAOd20 = 0;
    	    $scope.totalRegtoRegSumSAOd40h = 0;
    	    $scope.totalRegtoRegSumSAOr40h = 0;
    	    $scope.totalRegtoRegSumSAOtues = 0;
    	    
    	    $scope.totalRegtoRegSumSArd20 = 0;
    	    $scope.totalRegtoRegSumSArd40h = 0;
    	    $scope.totalRegtoRegSumSArr40h = 0;
    	    $scope.totalRegtoRegSumSArusd = 0;
    	    
    	    
    	    $scope.totalRegtoRegSumMEOd20 = 0;
    	    $scope.totalRegtoRegSumMEOd40h = 0;
    	    $scope.totalRegtoRegSumMEOr40h = 0;
    	    $scope.totalRegtoRegSumMEOtues = 0;
    	    
    	    $scope.totalRegtoRegSumMErd20 = 0;
    	    $scope.totalRegtoRegSumMErd40h = 0;
    	    $scope.totalRegtoRegSumMErr40h = 0;
    	    $scope.totalRegtoRegSumMErusd = 0;
    	    
    	    
    	    $scope.totalRegtoRegSumRSOd20 = 0;
    	    $scope.totalRegtoRegSumRSOd40h = 0;
    	    $scope.totalRegtoRegSumRSOr40h = 0;
    	    $scope.totalRegtoRegSumRSOtues = 0;
    	    
    	    $scope.totalRegtoRegSumRSrd20 = 0;
    	    $scope.totalRegtoRegSumRSrd40h = 0;
    	    $scope.totalRegtoRegSumRSrr40h = 0;
    	    $scope.totalRegtoRegSumRSrusd = 0;
    	    
    	    
    	    $scope.totalRegtoRegSumEAOd20 = 0;
    	    $scope.totalRegtoRegSumEAOd40h = 0;
    	    $scope.totalRegtoRegSumEAOr40h = 0;
    	    $scope.totalRegtoRegSumEAOtues = 0;
    	    
    	    $scope.totalRegtoRegSumEArd20 = 0;
    	    $scope.totalRegtoRegSumEArd40h = 0;
    	    $scope.totalRegtoRegSumEArr40h = 0;
    	    $scope.totalRegtoRegSumEArusd = 0;
    	    
    	    $scope.totalRegtoRegSumMEDOd20 = 0;
    	    $scope.totalRegtoRegSumMEDOd40h = 0;
    	    $scope.totalRegtoRegSumMEDOr40h = 0;
    	    $scope.totalRegtoRegSumMEDOtues = 0;
    	    
    	    $scope.totalRegtoRegSumMEDrd20 = 0;
    	    $scope.totalRegtoRegSumMEDrd40h = 0;
    	    $scope.totalRegtoRegSumMEDrr40h = 0;
    	    $scope.totalRegtoRegSumMEDrusd = 0;
    	    
    	    $scope.totalRegtoRegSumTLOd20 = 0;
    	    $scope.totalRegtoRegSumTLOd40h = 0;
    	    $scope.totalRegtoRegSumTLOr40h = 0;
    	    $scope.totalRegtoRegSumTLOtues = 0;
    	    
    	    $scope.totalRegtoRegSumTLrd20 = 0;
    	    $scope.totalRegtoRegSumTLrd40h = 0;
    	    $scope.totalRegtoRegSumTLrr40h = 0;
    	    $scope.totalRegtoRegSumTLrusd = 0;
    	
    }
    $scope.totalRegtoRegSumNAOd20 = 0;
    $scope.totalRegtoRegSumNAOd40h = 0;
    $scope.totalRegtoRegSumNAOr40h = 0;
    $scope.totalRegtoRegSumNAOtues = 0;
    
    $scope.totalRegtoRegSumNArd20 = 0;
    $scope.totalRegtoRegSumNArd40h = 0;
    $scope.totalRegtoRegSumNArr40h = 0;
    $scope.totalRegtoRegSumNArusd = 0;
    
    
    $scope.totalRegtoRegSumSEAOd20 = 0;
    $scope.totalRegtoRegSumSEAOd40h = 0;
    $scope.totalRegtoRegSumSEAOr40h = 0;
    $scope.totalRegtoRegSumSEAOtues = 0;
    
    $scope.totalRegtoRegSumSEArd20 = 0;
    $scope.totalRegtoRegSumSEArd40h = 0;
    $scope.totalRegtoRegSumSEArr40h = 0;
    $scope.totalRegtoRegSumSEArusd = 0;
    
    
    $scope.totalRegtoRegSumSAOd20 = 0;
    $scope.totalRegtoRegSumSAOd40h = 0;
    $scope.totalRegtoRegSumSAOr40h = 0;
    $scope.totalRegtoRegSumSAOtues = 0;
    
    $scope.totalRegtoRegSumSArd20 = 0;
    $scope.totalRegtoRegSumSArd40h = 0;
    $scope.totalRegtoRegSumSArr40h = 0;
    $scope.totalRegtoRegSumSArusd = 0;
    
    
    $scope.totalRegtoRegSumMEOd20 = 0;
    $scope.totalRegtoRegSumMEOd40h = 0;
    $scope.totalRegtoRegSumMEOr40h = 0;
    $scope.totalRegtoRegSumMEOtues = 0;
    
    $scope.totalRegtoRegSumMErd20 = 0;
    $scope.totalRegtoRegSumMErd40h = 0;
    $scope.totalRegtoRegSumMErr40h = 0;
    $scope.totalRegtoRegSumMErusd = 0;
    
    
    $scope.totalRegtoRegSumRSOd20 = 0;
    $scope.totalRegtoRegSumRSOd40h = 0;
    $scope.totalRegtoRegSumRSOr40h = 0;
    $scope.totalRegtoRegSumRSOtues = 0;
    
    $scope.totalRegtoRegSumRSrd20 = 0;
    $scope.totalRegtoRegSumRSrd40h = 0;
    $scope.totalRegtoRegSumRSrr40h = 0;
    $scope.totalRegtoRegSumRSrusd = 0;
    
    
    $scope.totalRegtoRegSumEAOd20 = 0;
    $scope.totalRegtoRegSumEAOd40h = 0;
    $scope.totalRegtoRegSumEAOr40h = 0;
    $scope.totalRegtoRegSumEAOtues = 0;
    
    $scope.totalRegtoRegSumEArd20 = 0;
    $scope.totalRegtoRegSumEArd40h = 0;
    $scope.totalRegtoRegSumEArr40h = 0;
    $scope.totalRegtoRegSumEArusd = 0;
    
    $scope.totalRegtoRegSumMEDOd20 = 0;
    $scope.totalRegtoRegSumMEDOd40h = 0;
    $scope.totalRegtoRegSumMEDOr40h = 0;
    $scope.totalRegtoRegSumMEDOtues = 0;
    
    $scope.totalRegtoRegSumMEDrd20 = 0;
    $scope.totalRegtoRegSumMEDrd40h = 0;
    $scope.totalRegtoRegSumMEDrr40h = 0;
    $scope.totalRegtoRegSumMEDrusd = 0;
    
    $scope.totalRegtoRegSumTLOd20 = 0;
    $scope.totalRegtoRegSumTLOd40h = 0;
    $scope.totalRegtoRegSumTLOr40h = 0;
    $scope.totalRegtoRegSumTLOtues = 0;
    
    $scope.totalRegtoRegSumTLrd20 = 0;
    $scope.totalRegtoRegSumTLrd40h = 0;
    $scope.totalRegtoRegSumTLrr40h = 0;
    $scope.totalRegtoRegSumTLrusd = 0;
    
    
    $scope. territorySummarySearch = function(){
    	
    
    		// $scope.getTerritorySummaryList = [];
        	 $scope.TerritorySummaryReportEmpty();
        	
        	  $http.post('app/territorySales/getTerritorySummaryReport',$scope.territory).success(function(datas) {
        	       
        	        if(datas.territorySummaryList.length == 0){
        	        	
        	        	 logger.logError("Data not found.");
        	        }
        	        else{
        	        	console.log(datas.territorySummaryList);
        	        	 $scope.getTerritorySummaryList = datas.territorySummaryList;
        	    	        	
        	        }
        	 
        	        console.log(datas.territorySummaryList);

        	        for(let i=0;i<$scope.getTerritorySummaryList.length;i++){
        	        	
        	       	 $scope.totalNAOd20  += parseInt($scope.getTerritorySummaryList[i].naod20);
        	       	$scope.totalNAOd40h  += parseInt($scope.getTerritorySummaryList[i].naod40h);
        	       	$scope.totalNAOr40h  += parseInt($scope.getTerritorySummaryList[i].naor40h);
        	       	$scope.totalNAOtues  += parseInt($scope.getTerritorySummaryList[i].naotues);
        	       	
        	       	$scope.totalNArd20   += parseInt($scope.getTerritorySummaryList[i].nard20);
        	       	$scope.totalNArd40h  += parseInt($scope.getTerritorySummaryList[i].nard40h);
        	       	$scope.totalNArr40h  += parseInt($scope.getTerritorySummaryList[i].narr40h);
        	       	$scope.totalNArusd   += parseInt($scope.getTerritorySummaryList[i].narusd);
        	       	
        	       	
        	       	$scope.totalSEAOd20  += parseInt($scope.getTerritorySummaryList[i].seaod20);
        	       	$scope.totalSEAOd40h  += parseInt($scope.getTerritorySummaryList[i].seaod40h);
        	       	$scope.totalSEAOr40h  += parseInt($scope.getTerritorySummaryList[i].seaor40h);
        	       	$scope.totalSEAOtues  += parseInt($scope.getTerritorySummaryList[i].seaotues);
        	       	
        	       	$scope.totalSEArd20   += parseInt($scope.getTerritorySummaryList[i].seard20);
        	       	$scope.totalSEArd40h  += parseInt($scope.getTerritorySummaryList[i].seard40h);
        	       	$scope.totalSEArr40h  += parseInt($scope.getTerritorySummaryList[i].searr40h);
        	       	$scope.totalSEArusd   += parseInt($scope.getTerritorySummaryList[i].searusd);
        	       	
        	       	
        	    	$scope.totalSAOd20  += parseInt($scope.getTerritorySummaryList[i].saod20);
        	       	$scope.totalSAOd40h  += parseInt($scope.getTerritorySummaryList[i].saod40h);
        	       	$scope.totalSAOr40h  += parseInt($scope.getTerritorySummaryList[i].saor40h);
        	       	$scope.totalSAOtues  += parseInt($scope.getTerritorySummaryList[i].saotues);
        	       	
        	       	$scope.totalSArd20   += parseInt($scope.getTerritorySummaryList[i].sard20);
        	       	$scope.totalSArd40h  += parseInt($scope.getTerritorySummaryList[i].sard40h);
        	       	$scope.totalSArr40h  += parseInt($scope.getTerritorySummaryList[i].sarr40h);
        	       	$scope.totalSArusd   += parseInt($scope.getTerritorySummaryList[i].sarusd);
        	       	
        	       	
        	       	$scope.totalMEOd20  += parseInt($scope.getTerritorySummaryList[i].meod20);
        	       	$scope.totalMEOd40h  += parseInt($scope.getTerritorySummaryList[i].meod40h);
        	       	$scope.totalMEOr40h  += parseInt($scope.getTerritorySummaryList[i].meor40h);
        	       	$scope.totalMEOtues  += parseInt($scope.getTerritorySummaryList[i].meotues);
        	       	
        	       	$scope.totalMErd20   += parseInt($scope.getTerritorySummaryList[i].merd20);
        	       	$scope.totalMErd40h  += parseInt($scope.getTerritorySummaryList[i].merd40h);
        	       	$scope.totalMErr40h  += parseInt($scope.getTerritorySummaryList[i].merr40h);
        	       	$scope.totalMErusd   += parseInt($scope.getTerritorySummaryList[i].merusd);
        	       	
        	    	$scope.totalRSOd20  += parseInt($scope.getTerritorySummaryList[i].rsod20);
        	       	$scope.totalRSOd40h  += parseInt($scope.getTerritorySummaryList[i].rsod40h);
        	       	$scope.totalRSOr40h  += parseInt($scope.getTerritorySummaryList[i].rsor40h);
        	       	$scope.totalRSOtues  += parseInt($scope.getTerritorySummaryList[i].rsotues);
        	       	
        	       	$scope.totalRSrd20   += parseInt($scope.getTerritorySummaryList[i].rsrd20);
        	       	$scope.totalRSrd40h  += parseInt($scope.getTerritorySummaryList[i].rsrd40h);
        	       	$scope.totalRSrr40h  += parseInt($scope.getTerritorySummaryList[i].rsrr40h);
        	       	$scope.totalRSrusd   += parseInt($scope.getTerritorySummaryList[i].rsrusd);
        	       	
        	    	$scope.totalEAOd20  += parseInt($scope.getTerritorySummaryList[i].eaod20);
        	       	$scope.totalEAOd40h  += parseInt($scope.getTerritorySummaryList[i].eaod40h);
        	       	$scope.totalEAOr40h  += parseInt($scope.getTerritorySummaryList[i].eaor40h);
        	       	$scope.totalEAOtues  += parseInt($scope.getTerritorySummaryList[i].eaotues);
        	       	
        	       	$scope.totalEArd20   += parseInt($scope.getTerritorySummaryList[i].eard20);
        	       	$scope.totalEArd40h  += parseInt($scope.getTerritorySummaryList[i].eard40h);
        	       	$scope.totalEArr40h  += parseInt($scope.getTerritorySummaryList[i].earr40h);
        	       	$scope.totalEArusd   += parseInt($scope.getTerritorySummaryList[i].earusd);
        	       	
        	       	$scope.totalMEDOd20  += parseInt($scope.getTerritorySummaryList[i].medod20);
        	       	$scope.totalMEDOd40h  += parseInt($scope.getTerritorySummaryList[i].medod40h);
        	       	$scope.totalMEDOr40h  += parseInt($scope.getTerritorySummaryList[i].medor40h);
        	       	$scope.totalMEDOtues  += parseInt($scope.getTerritorySummaryList[i].medotues);
        	       	
        	       	$scope.totalMEDrd20   += parseInt($scope.getTerritorySummaryList[i].medrd20);
        	       	$scope.totalMEDrd40h  += parseInt($scope.getTerritorySummaryList[i].medrd40h);
        	       	$scope.totalMEDrr40h  += parseInt($scope.getTerritorySummaryList[i].medrr40h);
        	       	$scope.totalMEDrusd   += parseInt($scope.getTerritorySummaryList[i].medrusd);
        	       	
        	        $scope.totalTLOd20  += parseInt($scope.getTerritorySummaryList[i].totlod20);
        	       	$scope.totalTLOd40h  += parseInt($scope.getTerritorySummaryList[i].totlod40h);
        	       	$scope.totalTLOr40h  += parseInt($scope.getTerritorySummaryList[i].totlor40h);
        	       	$scope.totalTLOtues  += parseInt($scope.getTerritorySummaryList[i].totlotues);
        	       	
        	       	$scope.totalTLrd20   += parseInt($scope.getTerritorySummaryList[i].totlrd20);
        	       	$scope.totalTLrd40h  += parseInt($scope.getTerritorySummaryList[i].totlrd40h);
        	       	$scope.totalTLrr40h  += parseInt($scope.getTerritorySummaryList[i].totlrr40h);
        	       	$scope.totalTLrusd   += parseInt($scope.getTerritorySummaryList[i].totlrusd);

        	       	 }
        	        
        	        
        	        
        	        $scope.totalNArd20 = $scope.totalNArd20.toFixed(3);
        	        $scope.totalNArd40h = $scope.totalNArd40h.toFixed(3);
        	        $scope.totalNArr40h = $scope.totalNArr40h.toFixed(3);
        	        $scope.totalNArusd = $scope.totalNArusd.toFixed(3);
        	     
        	        $scope.totalSEArd20 = $scope.totalSEArd20.toFixed(3);
        	        $scope.totalSEArd40h = $scope.totalSEArd40h.toFixed(3);
        	        $scope.totalSEArr40h = $scope.totalSEArr40h.toFixed(3);
        	        $scope.totalSEArusd = $scope.totalSEArusd.toFixed(3);
        	     
        	        $scope.totalSArd20 = $scope.totalSArd20.toFixed(3);
        	        $scope.totalSArd40h = $scope.totalSArd40h.toFixed(3);
        	        $scope.totalSArr40h = $scope.totalSArr40h.toFixed(3);
        	        $scope.totalSArusd = $scope.totalSArusd.toFixed(3);
        	     
        	        $scope.totalMErd20 = $scope.totalMErd20.toFixed(3);
        	        $scope.totalMErd40h = $scope.totalMErd40h.toFixed(3);
        	        $scope.totalMErr40h = $scope.totalMErr40h.toFixed(3);
        	        $scope.totalMErusd = $scope.totalMErusd.toFixed(3);
        	        
        	        
        	        $scope.totalRSrd20 =  $scope.totalRSrd20.toFixed(3) ;
        	        $scope.totalRSrd40h = $scope.totalRSrd40h.toFixed(3);
        	        $scope.totalRSrr40h = $scope.totalRSrr40h.toFixed(3);
        	        $scope.totalRSrusd = $scope.totalRSrusd.toFixed(3);
        	     
        	        
        	        $scope.totalEArd20 =  $scope.totalEArd20.toFixed(3);
        	        $scope.totalEArd40h = $scope.totalEArd40h.toFixed(3);
        	        $scope.totalEArr40h = $scope.totalEArr40h.toFixed(3);
        	        $scope.totalEArusd = $scope.totalEArusd.toFixed(3);
        	     
        	        
        	        $scope.totalMEDrd20 = $scope.totalMEDrd20.toFixed(3);
        	        $scope.totalMEDrd40h = $scope.totalMEDrd40h.toFixed(3);
        	        $scope.totalMEDrr40h = $scope.totalMEDrr40h.toFixed(3);
        	        $scope.totalMEDrusd = $scope.totalMEDrusd.toFixed(3);
        	        
        	        $scope.totalTLrd20 = $scope.totalTLrd20.toFixed(3);
        	        $scope.totalTLrd40h = $scope.totalTLrd40h.toFixed(3);
        	        $scope.totalTLrr40h = $scope.totalTLrr40h.toFixed(3);
        	        $scope.totalTLrusd = $scope.totalTLrusd.toFixed(3);
        	      //  alert($scope.grandd20);
        	        
        	        }).error(function(datas) {
        	    });	
    		
    	
    	
    	
    	
    }
    

    $scope.terrSummaryI  = function(){
    	
  
    
	

    $http.post('app/territory/listTerritoryUsers', $scope.territory).success(function(response) {
		
		if(response.success){
			
			$scope.territory.regionNew=response.userInfoBean.region;
			$scope.propertyCode=response.propertycode;
			$scope.territory.propertyCode=response.propertycode;
			
			if(response.propertycode=='TC'){
				 $scope.TCFlag=true;
				 $scope.territory.regionTs1=response.userInfoBean.region;
				$scope.territory.countryTs1=response.userInfoBean.country;
					//$scope.territory.polregionTs1=response.userInfoBean.location;
					$scope.territory.territoryCodeTs1=response.userInfoBean.territoryCode;
					 $scope.polList =response.portList;
			}
			else if(response.propertycode=='LC'){
				 $scope.LCFlag=true;
				 $scope.territory.regionTs1=response.userInfoBean.region;
				$scope.territory.countryTs1=response.userInfoBean.country;
					//$scope.territory.polregionTs1=response.userInfoBean.location;
					//$scope.territory.territoryCodeTs1=response.userInfoBean.territoryCode;
				 $scope.polList =response.portList;
			}
			else if (response.propertycode=='CC'){
					
				 $scope.CCFlag=true;
				 $scope.territory.regionTs1=response.userInfoBean.region;
				$scope.territory.country=response.userInfoBean.country;
				//$scope.territory.location=response.userInfoBean.location;
				//$scope.territory.territoryCode=response.userInfoBean.territoryCode;
				
				$http.post('app/territory/countryListProperty', $scope.territory).success(function(response) {
					
					if(response.success==true){
						
						$scope.countryList = response.conPropList;
						//$scope.countryListCC = response.conPropList;
					}
				
				});
				

				
			}
			
			
			else if (response.propertycode=='AC'){
					
				 $scope.ACFlag=true;
				 $scope.territory.regionTs1=response.userInfoBean.region;
				$scope.territory.countryTs1=response.userInfoBean.country;
				$scope.territory.agentCode=response.userInfoBean.agentCode;
				
				$http.post('app/territory/agentLocList', $scope.territory).success(function(response) {
				
				if(response.success==true){
				
					$scope.polList = response.agentLocList;
				}
					
				})
				
				
			}
			

			else if(response.propertycode=='RC'){
				
				 $scope.RCFlag=true;
				  							 
					$http.post('app/territory/regList', $scope.territory).success(function(response) {
						
						if(response.success==true){
							
						 	
							   		$scope.regionlist =  response.regPropList;
							   	}
						
				})
			}
			
		}
		
	});

    
    }
  
    
    
    ///Territory summary -I
    
    
    $scope.terrSummII  = function(){
    	
  	  
        
		

	    $http.post('app/territory/listTerritoryUsers', $scope.territory).success(function(response) {
			
			if(response.success){
				
				$scope.territory.regionNew=response.userInfoBean.region;
				$scope.propertyCode=response.propertycode;
				$scope.territory.propertyCode=response.propertycode;
				
				if(response.propertycode=='TC'){
					 $scope.TCFlag=true;
					 $scope.territory.region=response.userInfoBean.region;
					$scope.territory.country=response.userInfoBean.country;
						//$scope.territory.polregionTs2=response.userInfoBean.location;
						$scope.territory.territoryCode=response.userInfoBean.territoryCode;
						 $scope.polList =response.portList;
				}
				else if(response.propertycode=='LC'){
					 $scope.LCFlag=true;
					 $scope.territory.region=response.userInfoBean.region;
					$scope.territory.country=response.userInfoBean.country;
						//$scope.territory.polregionTs2=response.userInfoBean.location;
						//$scope.territory.territoryCode=response.userInfoBean.territoryCode;
					 $scope.polList =response.portList;
				}
				else if (response.propertycode=='CC'){
						
					 $scope.CCFlag=true;
					 $scope.territory.region=response.userInfoBean.region;
					$scope.territory.country=response.userInfoBean.country;
					//$scope.territory.location=response.userInfoBean.location;
					//$scope.territory.territoryCode=response.userInfoBean.territoryCode;
					
					$http.post('app/territory/countryListProperty', $scope.territory).success(function(response) {
						
						if(response.success==true){
							
							$scope.countryList = response.conPropList;
						}
					
					});
					

					
				}
				else if (response.propertycode=='AC'){
					
					 $scope.ACFlag=true;
					 $scope.territory.region=response.userInfoBean.region;
					$scope.territory.country=response.userInfoBean.country;
					$scope.territory.agentCode=response.userInfoBean.agentCode;
					
					$http.post('app/territory/agentLocList', $scope.territory).success(function(response) {
					
					if(response.success==true){
					
						$scope.polList = response.agentLocList;
					}
						
					})
					
					
				}
				
				else if(response.propertycode=='RC'){
					
					 $scope.RCFlag=true;
					  							 
						$http.post('app/territory/regList', $scope.territory).success(function(response) {
							
							if(response.success==true){
								
							 	
								   		$scope.regionlist =  response.regPropList;
								   	}
							
					})
				}
				
				
			}
			
		});
	
	    
	    }

    
    
    $scope. territorySummarySearchTs1 = function(){
    	
    	 
    	
   	      //$scope.getTerritorySummaryList1 = [];
   	      $scope.TerritorySummaryReportEmpty();
   	
   	  $http.post('app/territorySales/getTerritorySummaryReport1',$scope.territory).success(function(datas) {
   		  
		$scope.outLookMap = datas.resMap.outLookMap;
		$scope.podCodeList1 = datas.resMap.podList;
		$scope.regionList1 = datas.resMap.regionList1;
		
		
		for(var i=0; i<= Object.keys($scope.outLookMap).length; i++){
			
			var customer = Object.keys($scope.outLookMap)[i]; 
			
			for( var j=0 ; j<= datas.resMap.podList.length - 1 ; j++ ){
				
				$scope.TotalLoadingD20(customer ,j,'d20teus')
				$scope.TotalLoadingD20(customer ,j,'d40teus')
				$scope.TotalLoadingD20(customer ,j,'r40teus')
				$scope.TotalLoadingD20(customer ,j,'totteus')
				$scope.TotalLoadingD20(customer ,j,'d20')
				$scope.TotalLoadingD20(customer ,j,'d40')
				$scope.TotalLoadingD20(customer ,j,'r40')
				$scope.TotalLoadingD20(customer ,j,'totrev')
				
				
					$scope.calTotalD20('d20teus' , j)
					$scope.calTotalD20('d40teus' , j)
					$scope.calTotalD20('r40teus' , j)
					$scope.calTotalD20('totteus' , j)
					$scope.calTotalD20('d20' , j)
					$scope.calTotalD20('d40' , j)
					$scope.calTotalD20('r40' , j)
					$scope.calTotalD20('totrev' , j)
				
			}
			
			
		}
	
    	
    	
		
   		  
   	     /*   if(datas.territorySummaryList.length == 0){
   	        	
   	        	 logger.logError("Data not found.");
   	        }
   	        else{
   	        	
   	        	 $scope.getTerritorySummaryList1 = datas.territorySummaryList;
   	    	        	
   	        }
   	 
   	        console.log(datas.territorySummaryList);

   	        for(let i=0;i<$scope.getTerritorySummaryList1.length;i++){
   	        	
   	       	 $scope.totalNAOd20  += parseInt($scope.getTerritorySummaryList1[i].naod20);
   	       	$scope.totalNAOd40h  += parseInt($scope.getTerritorySummaryList1[i].naod40h);
   	       	$scope.totalNAOr40h  += parseInt($scope.getTerritorySummaryList1[i].naor40h);
   	       	$scope.totalNAOtues  += parseInt($scope.getTerritorySummaryList1[i].naotues);
   	       	
   	       	$scope.totalNArd20   += parseInt($scope.getTerritorySummaryList1[i].nard20);
   	       	$scope.totalNArd40h  += parseInt($scope.getTerritorySummaryList1[i].nard40h);
   	       	$scope.totalNArr40h  += parseInt($scope.getTerritorySummaryList1[i].narr40h);
   	       	$scope.totalNArusd   += parseInt($scope.getTerritorySummaryList1[i].narusd);
   	       	
   	       	
   	       	$scope.totalSEAOd20  += parseInt($scope.getTerritorySummaryList1[i].seaod20);
   	       	$scope.totalSEAOd40h  += parseInt($scope.getTerritorySummaryList1[i].seaod40h);
   	       	$scope.totalSEAOr40h  += parseInt($scope.getTerritorySummaryList1[i].seaor40h);
   	       	$scope.totalSEAOtues  += parseInt($scope.getTerritorySummaryList1[i].seaotues);
   	       	
   	       	$scope.totalSEArd20   += parseInt($scope.getTerritorySummaryList1[i].seard20);
   	       	$scope.totalSEArd40h  += parseInt($scope.getTerritorySummaryList1[i].seard40h);
   	       	$scope.totalSEArr40h  += parseInt($scope.getTerritorySummaryList1[i].searr40h);
   	       	$scope.totalSEArusd   += parseInt($scope.getTerritorySummaryList1[i].searusd);
   	       	
   	       	
   	    	$scope.totalSAOd20  += parseInt($scope.getTerritorySummaryList1[i].saod20);
   	       	$scope.totalSAOd40h  += parseInt($scope.getTerritorySummaryList1[i].saod40h);
   	       	$scope.totalSAOr40h  += parseInt($scope.getTerritorySummaryList1[i].saor40h);
   	       	$scope.totalSAOtues  += parseInt($scope.getTerritorySummaryList1[i].saotues);
   	       	
   	       	$scope.totalSArd20   += parseInt($scope.getTerritorySummaryList1[i].sard20);
   	       	$scope.totalSArd40h  += parseInt($scope.getTerritorySummaryList1[i].sard40h);
   	       	$scope.totalSArr40h  += parseInt($scope.getTerritorySummaryList1[i].sarr40h);
   	       	$scope.totalSArusd   += parseInt($scope.getTerritorySummaryList1[i].sarusd);
   	       	
   	       	
   	       	$scope.totalMEOd20  += parseInt($scope.getTerritorySummaryList1[i].meod20);
   	       	$scope.totalMEOd40h  += parseInt($scope.getTerritorySummaryList1[i].meod40h);
   	       	$scope.totalMEOr40h  += parseInt($scope.getTerritorySummaryList1[i].meor40h);
   	       	$scope.totalMEOtues  += parseInt($scope.getTerritorySummaryList1[i].meotues);
   	       	
   	       	$scope.totalMErd20   += parseInt($scope.getTerritorySummaryList1[i].merd20);
   	       	$scope.totalMErd40h  += parseInt($scope.getTerritorySummaryList1[i].merd40h);
   	       	$scope.totalMErr40h  += parseInt($scope.getTerritorySummaryList1[i].merr40h);
   	       	$scope.totalMErusd   += parseInt($scope.getTerritorySummaryList1[i].merusd);
   	       	
   	    	$scope.totalRSOd20  += parseInt($scope.getTerritorySummaryList1[i].rsod20);
   	       	$scope.totalRSOd40h  += parseInt($scope.getTerritorySummaryList1[i].rsod40h);
   	       	$scope.totalRSOr40h  += parseInt($scope.getTerritorySummaryList1[i].rsor40h);
   	       	$scope.totalRSOtues  += parseInt($scope.getTerritorySummaryList1[i].rsotues);
   	       	
   	       	$scope.totalRSrd20   += parseInt($scope.getTerritorySummaryList1[i].rsrd20);
   	       	$scope.totalRSrd40h  += parseInt($scope.getTerritorySummaryList1[i].rsrd40h);
   	       	$scope.totalRSrr40h  += parseInt($scope.getTerritorySummaryList1[i].rsrr40h);
   	       	$scope.totalRSrusd   += parseInt($scope.getTerritorySummaryList1[i].rsrusd);
   	       	
   	    	$scope.totalEAOd20  += parseInt($scope.getTerritorySummaryList1[i].eaod20);
   	       	$scope.totalEAOd40h  += parseInt($scope.getTerritorySummaryList1[i].eaod40h);
   	       	$scope.totalEAOr40h  += parseInt($scope.getTerritorySummaryList1[i].eaor40h);
   	       	$scope.totalEAOtues  += parseInt($scope.getTerritorySummaryList1[i].eaotues);
   	       	
   	       	$scope.totalEArd20   += parseInt($scope.getTerritorySummaryList1[i].eard20);
   	       	$scope.totalEArd40h  += parseInt($scope.getTerritorySummaryList1[i].eard40h);
   	       	$scope.totalEArr40h  += parseInt($scope.getTerritorySummaryList1[i].earr40h);
   	       	$scope.totalEArusd   += parseInt($scope.getTerritorySummaryList1[i].earusd);
   	       	
   	        $scope.totalTLOd20  += parseInt($scope.getTerritorySummaryList1[i].totlod20);
   	       	$scope.totalTLOd40h  += parseInt($scope.getTerritorySummaryList1[i].totlod40h);
   	       	$scope.totalTLOr40h  += parseInt($scope.getTerritorySummaryList1[i].totlor40h);
   	       	$scope.totalTLOtues  += parseInt($scope.getTerritorySummaryList1[i].totlotues);
   	       	
   	       	$scope.totalTLrd20   += parseInt($scope.getTerritorySummaryList1[i].totlrd20);
   	       	$scope.totalTLrd40h  += parseInt($scope.getTerritorySummaryList1[i].totlrd40h);
   	       	$scope.totalTLrr40h  += parseInt($scope.getTerritorySummaryList1[i].totlrr40h);
   	       	$scope.totalTLrusd   += parseInt($scope.getTerritorySummaryList1[i].totlrusd);

   	       	 }*/
   	      //  alert($scope.grandd20);
   	        
   	        }).error(function(datas) {
   	    });
   
    }
    
    
    
	
    $scope.TotalLoadingD20 = function(customer, index, id){
		
		
		$scope.value = 0 ;
		for(var i=0; i< $scope.podCodeList1.length - 1 ;i++){
			
			
			
			 if($scope.outLookMap[customer][i][""+id] != null){
				 
					$scope.value += parseInt($scope.outLookMap[customer][i][""+id]) ; 
					$scope.calTotalloadingUsd(customer,'totrev',$scope.podCodeList1.length-1);
			 }
		
		console.log($scope.value);
		
		}
		$scope.outLookMap[customer][$scope.podCodeList1.length-1][""+id] = $scope.value;
		$scope.calTotalTues(customer, $scope.podCodeList1.length-1);						
		//$scope.calTotalRev(customer, $scope.podCodeList1.length-1);
		$scope.calTotalloadingUsd(customer,id,$scope.podCodeList1.length-1);
		$scope.calTotalD20 (id,$scope.podCodeList1.length-1);
		$scope.calTotalD20 ('totrev',$scope.podCodeList1.length-1);
		$scope.calTotalloadingUsd('Total','totrev',$scope.podCodeList1.length-1);
	}
	
	//total teus
    
    $scope.calTotalTues = function(customer, index){
		
		$scope.outLookMap[customer][index].totteus = parseInt($scope.outLookMap[customer][index].d20teus === null || $scope.outLookMap[customer][index].d20teus === "" ? 0 : $scope.outLookMap[customer][index].d20teus) + 
		parseInt($scope.outLookMap[customer][index].d40teus === null || $scope.outLookMap[customer][index].d40teus === "" ? 0 : $scope.outLookMap[customer][index].d40teus) *2 +
		parseInt($scope.outLookMap[customer][index].r40teus === null || $scope.outLookMap[customer][index].r40teus === "" ? 0 : $scope.outLookMap[customer][index].r40teus) *2 ;
		
	//	$scope.calTotalD20('totteus',Object.keys($scope.outLookMap).length-1);		
}

//total rev
$scope.calTotalRev = function(customer, index){

$scope.outLookMap[customer][index].totrev = ((parseInt($scope.outLookMap[customer][index].d20teus === null || $scope.outLookMap[customer][index].d20teus === "" ? 0 : $scope.outLookMap[customer][index].d20teus) 
* parseFloat($scope.outLookMap[customer][index].d20 === null || $scope.outLookMap[customer][index].d20  === "" ? 0 : $scope.outLookMap[customer][index].d20 ).toFixed(2)) +
(parseInt($scope.outLookMap[customer][index].d40teus === null || $scope.outLookMap[customer][index].d40teus === "" ? 0 : $scope.outLookMap[customer][index].d40teus) *
		parseFloat($scope.outLookMap[customer][index].d40  === null || $scope.outLookMap[customer][index].d40  === "" ? 0 : $scope.outLookMap[customer][index].d40 ).toFixed(2)) + 
(parseInt($scope.outLookMap[customer][index].r40teus === null || $scope.outLookMap[customer][index].r40teus === "" ? 0 : $scope.outLookMap[customer][index].r40teus) * 
		parseFloat($scope.outLookMap[customer][index].r40 === null || $scope.outLookMap[customer][index].r40  === "" ? 0 : $scope.outLookMap[customer][index].r40 ).toFixed(2))) ;

$scope.calTotalD20('totrev',index);
}


$scope.calTotalD20 = function(id, index){
$scope.val = 0;
for(var i=0;i<Object.keys($scope.outLookMap).length;i++){
	
			if($scope.outLookMap[""+Object.keys($scope.outLookMap)[i]][index][""+id]!=null){
				if($scope.outLookMap[""+Object.keys($scope.outLookMap)[i]][index][""+id]!=""){
					if(Object.keys($scope.outLookMap)[i]!="Total"){
						$scope.val += parseFloat($scope.outLookMap[""+Object.keys($scope.outLookMap)[i]][index][""+id]);
						//$scope.calTotalRev($scope.outLookMap[""+Object.keys($scope.outLookMap)[i]][index][customer],index)
					}
				}
			}

}
 
if ($scope.val % 1 != 0){
	$scope.outLookMap["Total"][index][""+id] = parseFloat($scope.val).toFixed(2);
} else {
	$scope.outLookMap["Total"][index][""+id] = parseInt($scope.val);
}

$scope.calTotalTues('Total',index);


}


$scope.calTotalloadingUsd = function(customer,id,index){

$scope.ual = 0;

for(var i=0; i< $scope.podCodeList1.length - 1 ;i++){
	
	
	
	 if($scope.outLookMap[customer][i][""+id] != null){
		 
			$scope.ual += parseFloat($scope.outLookMap[customer][i][""+id]) ; 
	 }

console.log($scope.ual);

}
$scope.outLookMap[customer][$scope.podCodeList1.length-1][""+id] = $scope.ual;
	

console.log($scope.outLookMap[customer][$scope.podCodeList1.length-1][""+id]);
}

	
    
    //Location SummaryReport 
    
    
   $scope.checkValidation = function() {

		var alertmsg = "<ui><h4>Please fill the required fields</h4>";
		var msg = "";
		if ($scope.checkundefined($scope.territory.region)) {
			msg = msg + "<li>Region Name :Field is required.</li>";
			$scope.changecolor('Region');
		} else {
			$scope.clearcolor('Region');
		}
		if ($scope.checkundefined($scope.territory.country)) {
			msg = msg + "<li>Country :Field is required.</li>";
			$scope.changecolor('Country');
		} else {
			$scope.clearcolor('Country');
		}
		if ($scope.checkundefined($scope.territory.month)) {
			msg = msg + "<li>Month :Field is required.</li>";
			$scope.changecolor('Month');
		} else {
			$scope.clearcolor('Month');
		}
		if ($scope.checkundefined($scope.territory.territoryCode)) {
			msg = msg + "<li>Territory Code :Field is required.</li>";
			$scope.changecolor('Territory Code');
		} else {
			$scope.clearcolor('Territory Code');
		}
		if ($scope.checkundefined($scope.territory.year)) {
			msg = msg + "<li>Year :Field is required.</li>";
			$scope.changecolor('Year');
		} else {
			$scope.clearcolor('Year');
		}
	
		if ($scope.checkundefined($scope.territory.polregionTs1)) {
			msg = msg + "<li>POL :Field is required.</li>";
			$scope.changecolor('POL');
		} else {
			$scope.clearcolor('POL');
		}
		
		alertmsg = alertmsg + msg + "</ui>";
		if ($scope.checkundefined(msg)) {
			return '';
		} else {
			return alertmsg;
		}
 }
   
    
    
    /*$scope.checklocationValidation = function() {

		var alertmsg = "<ui><h4>Please fill the required fields</h4>";
		var msg = "";
		
		
		if ($scope.checkundefined($scope.territory.month)) {
			msg = msg + "<li>Month :Field is required.</li>";
			$scope.changecolor('Month');
		} else {
			$scope.clearcolor('Month');
		}
		if ($scope.checkundefined($scope.territory.year)) {
			msg = msg + "<li>Year :Field is required.</li>";
			$scope.changecolor('Year');
		} else {
			$scope.clearcolor('Year');
		}
	
		if ($scope.checkundefined($scope.territory.polregion)) {
			msg = msg + "<li>POL :Field is required.</li>";
			$scope.changecolor('POL');
		} else {
			$scope.clearcolor('POL');
		}
		
		alertmsg = alertmsg + msg + "</ui>";
		if ($scope.checkundefined(msg)) {
			return '';
		} else {
			return alertmsg;
		}
 }
    
    
    
    
    $scope.checkcountryValidation = function() {

		var alertmsg = "<ui><h4>Please fill the required fields</h4>";
		var msg = "";
		
		
		if ($scope.checkundefined($scope.territory.month)) {
			msg = msg + "<li>Month :Field is required.</li>";
			$scope.changecolor('Month');
		} else {
			$scope.clearcolor('Month');
		}
		
		alertmsg = alertmsg + msg + "</ui>";
		if ($scope.checkundefined(msg)) {
			return '';
		} else {
			return alertmsg;
		}
 }
    
    
    
    $scope.checkRegtoregValidation = function() {

		var alertmsg = "<ui><h4>Please fill the required fields</h4>";
		var msg = "";
		
		if ($scope.checkundefined($scope.territory.region)) {
			msg = msg + "<li>Region Name :Field is required.</li>";
			$scope.changecolor('Region');
		} else {
			$scope.clearcolor('Region');
		}
		if ($scope.checkundefined($scope.territory.year)) {
			msg = msg + "<li>Year :Field is required.</li>";
			$scope.changecolor('Year');
		} else {
			$scope.clearcolor('Year');
		}
		
		if ($scope.checkundefined($scope.territory.month)) {
			msg = msg + "<li>Month :Field is required.</li>";
			$scope.changecolor('Month');
		} else {
			$scope.clearcolor('Month');
		}
		
		alertmsg = alertmsg + msg + "</ui>";
		if ($scope.checkundefined(msg)) {
			return '';
		} else {
			return alertmsg;
		}
 }*/

   
   $scope.locSummI  = function(){
       	
       	  
           
       		

       	    $http.post('app/territory/listTerritoryUsers', $scope.territory).success(function(response) {
       			
       			if(response.success){
       				
       				$scope.territory.regionNew=response.userInfoBean.region;
       				$scope.propertyCode=response.propertycode;
       				$scope.territory.propertyCode=response.propertycode;
       				
       				if(response.propertycode=='TC'){
       					 $scope.TCFlag=true;
       					$scope.territory.region=response.userInfoBean.region;
       					$scope.territory.country=response.userInfoBean.country;
       						//$scope.territory.polregion=response.userInfoBean.location;
       						$scope.territory.territoryCode=response.userInfoBean.territoryCode;
       					 $scope.polList =response.portList;
       				}
       				else if(response.propertycode=='LC'){
      					 $scope.LCFlag=true;
      					$scope.territory.region=response.userInfoBean.region;
      					$scope.territory.country=response.userInfoBean.country;
      						//$scope.territory.polregion=response.userInfoBean.location;
      						//$scope.territory.territoryCode=response.userInfoBean.territoryCode;
      					 $scope.polList =response.portList;
      				}
       				else if (response.propertycode=='CC'){
   							
   						 $scope.CCFlag=true;
   						$scope.territory.region=response.userInfoBean.region;
   						$scope.territory.country=response.userInfoBean.country;
   						//$scope.territory.location=response.userInfoBean.location;
   						//$scope.territory.territoryCode=response.userInfoBean.territoryCode;
   						
   						$http.post('app/territory/countryListProperty', $scope.territory).success(function(response) {
   							
   							if(response.success==true){
   								
   								$scope.countryList = response.conPropList;
   							}
   						
   						});
   						

   						
   					}
       				else if (response.propertycode=='AC'){
   							
   						 $scope.ACFlag=true;
   						$scope.territory.region=response.userInfoBean.region;
   						$scope.territory.country=response.userInfoBean.country;
   						$scope.territory.agentCode=response.userInfoBean.agentCode;
   						
   						$http.post('app/territory/agentLocList', $scope.territory).success(function(response) {
   						
   						if(response.success==true){
   						
   							$scope.agentPortList = response.agentLocList;
   						}
   							
   						})
   						
   						
   					}
       				
       				

       				else if(response.propertycode=='RC'){
       					
       					 $scope.RCFlag=true;
       					  							 
       						$http.post('app/territory/regList', $scope.territory).success(function(response) {
       							
       							if(response.success==true){
       								
       							 	
       								   		$scope.regionlist =  response.regPropList;
       								   	}
       							
       					})
       				}
       				
       				
       			}
       			
       		});
       	
       	   
       	    }
   
    $scope.locationSummarySearch = function(){
    	
    	
    			// $scope.getLocationSummaryList = [];
    			 $scope.locSumReportempty();
    		   	$http.post('app/territorySales/getLocationSummaryReport',$scope.territory).success(function(result) {
    		           
    	            
    	            if(result.territorySummaryList.length == 0){
    		        	
    		        	 logger.logError("Data not found.");
    		        }
    		        else{
    		        	
    		        	 $scope.getLocationSummaryList = result.territorySummaryList;
    		    	        	
    		        }
    	            
    	            
    	            for(let i=0;i<$scope.getLocationSummaryList.length;i++){
    	            	
    	            	$scope.totalLocSumNAOd20  += parseInt($scope.getLocationSummaryList[i].naod20);
    	              	$scope.totalLocSumNAOd40h  += parseInt($scope.getLocationSummaryList[i].naod40h);
    	              	$scope.totalLocSumNAOr40h  += parseInt($scope.getLocationSummaryList[i].naor40h);
    	              	$scope.totalLocSumNAOtues  += parseInt($scope.getLocationSummaryList[i].naotues);
    	              	
    	              	$scope.totalLocSumNArd20   += parseFloat($scope.getLocationSummaryList[i].nard20) ;
    	              	$scope.totalLocSumNArd40h  += parseFloat($scope.getLocationSummaryList[i].nard40h) ;
    	              	$scope.totalLocSumNArr40h  += parseFloat($scope.getLocationSummaryList[i].narr40h) ;
    	              	$scope.totalLocSumNArusd   += parseFloat($scope.getLocationSummaryList[i].narusd) ;
    	              	
    	              	
    	              	$scope.totalLocSumSEAOd20  += parseInt($scope.getLocationSummaryList[i].seaod20);
    	              	$scope.totalLocSumSEAOd40h  += parseInt($scope.getLocationSummaryList[i].seaod40h);
    	              	$scope.totalLocSumSEAOr40h  += parseInt($scope.getLocationSummaryList[i].seaor40h);
    	              	$scope.totalLocSumSEAOtues  += parseInt($scope.getLocationSummaryList[i].seaotues);
    	              	
    	              	$scope.totalLocSumSEArd20   += parseFloat($scope.getLocationSummaryList[i].seard20) ;
    	              	$scope.totalLocSumSEArd40h  += parseFloat($scope.getLocationSummaryList[i].seard40h) ;
    	              	$scope.totalLocSumSEArr40h  += parseFloat($scope.getLocationSummaryList[i].searr40h) ;
    	              	$scope.totalLocSumSEArusd   += parseFloat($scope.getLocationSummaryList[i].searusd) ;
    	              	
    	              	
    	           	$scope.totalLocSumSAOd20  += parseInt($scope.getLocationSummaryList[i].saod20);
    	              	$scope.totalLocSumSAOd40h  += parseInt($scope.getLocationSummaryList[i].saod40h);
    	              	$scope.totalLocSumSAOr40h  += parseInt($scope.getLocationSummaryList[i].saor40h);
    	              	$scope.totalLocSumSAOtues  += parseInt($scope.getLocationSummaryList[i].saotues);
    	              	
    	              	$scope.totalLocSumSArd20   += parseFloat($scope.getLocationSummaryList[i].sard20) ;
    	              	$scope.totalLocSumSArd40h  += parseFloat($scope.getLocationSummaryList[i].sard40h) ;
    	              	$scope.totalLocSumSArr40h  += parseFloat($scope.getLocationSummaryList[i].sarr40h) ;
    	              	$scope.totalLocSumSArusd   += parseFloat($scope.getLocationSummaryList[i].sarusd) ;
    	              	
    	              	
    	              	$scope.totalLocSumMEOd20  += parseInt($scope.getLocationSummaryList[i].meod20);
    	              	$scope.totalLocSumMEOd40h  += parseInt($scope.getLocationSummaryList[i].meod40h);
    	              	$scope.totalLocSumMEOr40h  += parseInt($scope.getLocationSummaryList[i].meor40h);
    	              	$scope.totalLocSumMEOtues  += parseInt($scope.getLocationSummaryList[i].meotues);
    	              	
    	              	$scope.totalLocSumMErd20   += parseFloat($scope.getLocationSummaryList[i].merd20) ;
    	              	$scope.totalLocSumMErd40h  += parseFloat($scope.getLocationSummaryList[i].merd40h) ;
    	              	$scope.totalLocSumMErr40h  += parseFloat($scope.getLocationSummaryList[i].merr40h) ;
    	              	$scope.totalLocSumMErusd   += parseFloat($scope.getLocationSummaryList[i].merusd) ;
    	              	
    	           	$scope.totalLocSumRSOd20  += parseInt($scope.getLocationSummaryList[i].rsod20);
    	              	$scope.totalLocSumRSOd40h  += parseInt($scope.getLocationSummaryList[i].rsod40h);
    	              	$scope.totalLocSumRSOr40h  += parseInt($scope.getLocationSummaryList[i].rsor40h);
    	              	$scope.totalLocSumRSOtues  += parseInt($scope.getLocationSummaryList[i].rsotues);
    	              	
    	              	$scope.totalLocSumRSrd20   += parseFloat($scope.getLocationSummaryList[i].rsrd20) ;
    	              	$scope.totalLocSumRSrd40h  += parseFloat($scope.getLocationSummaryList[i].rsrd40h) ;
    	              	$scope.totalLocSumRSrr40h  += parseFloat($scope.getLocationSummaryList[i].rsrr40h) ;
    	              	$scope.totalLocSumRSrusd   += parseFloat($scope.getLocationSummaryList[i].rsrusd) ;
    	              	
    	              	$scope.totalLocSumEAOd20  += parseInt($scope.getLocationSummaryList[i].eaod20);
    	              	$scope.totalLocSumEAOd40h  += parseInt($scope.getLocationSummaryList[i].eaod40h);
    	              	$scope.totalLocSumEAOr40h  += parseInt($scope.getLocationSummaryList[i].eaor40h);
    	              	$scope.totalLocSumEAOtues  += parseInt($scope.getLocationSummaryList[i].eaotues);
    	              	
    	              	$scope.totalLocSumEArd20   += parseFloat($scope.getLocationSummaryList[i].eard20) ;
    	              	$scope.totalLocSumEArd40h  += parseFloat($scope.getLocationSummaryList[i].eard40h) ;
    	              	$scope.totalLocSumEArr40h  += parseFloat($scope.getLocationSummaryList[i].earr40h) ;
    	              	$scope.totalLocSumEArusd   += parseFloat($scope.getLocationSummaryList[i].earusd) ;
    	              	
    	            	$scope.totalLocSumMEDOd20  += parseInt($scope.getLocationSummaryList[i].medod20);
    	              	$scope.totalLocSumMEDOd40h  += parseInt($scope.getLocationSummaryList[i].medod40h);
    	              	$scope.totalLocSumMEDOr40h  += parseInt($scope.getLocationSummaryList[i].medor40h);
    	              	$scope.totalLocSumMEDOtues  += parseInt($scope.getLocationSummaryList[i].medotues);
    	              	
    	              	$scope.totalLocSumMEDrd20   += parseFloat($scope.getLocationSummaryList[i].medrd20) ;
    	              	$scope.totalLocSumMEDrd40h  += parseFloat($scope.getLocationSummaryList[i].medrd40h) ;
    	              	$scope.totalLocSumMEDrr40h  += parseFloat($scope.getLocationSummaryList[i].medrr40h) ;
    	              	$scope.totalLocSumMEDrusd   += parseFloat($scope.getLocationSummaryList[i].medrusd) ;
    	              	
    	              	
    	               $scope.totalLocSumTLOd20  += parseInt($scope.getLocationSummaryList[i].totlod20);
    	              	$scope.totalLocSumTLOd40h  += parseInt($scope.getLocationSummaryList[i].totlod40h);
    	              	$scope.totalLocSumTLOr40h  += parseInt($scope.getLocationSummaryList[i].totlor40h);
    	              	$scope.totalLocSumTLOtues  += parseInt($scope.getLocationSummaryList[i].totlotues);
    	              	
    	              	$scope.totalLocSumTLrd20   += parseFloat($scope.getLocationSummaryList[i].totlrd20) ;
    	              	$scope.totalLocSumTLrd40h  += parseFloat($scope.getLocationSummaryList[i].totlrd40h) ;
    	              	$scope.totalLocSumTLrr40h  += parseFloat($scope.getLocationSummaryList[i].totlrr40h) ;
    	              	$scope.totalLocSumTLrusd   += parseFloat($scope.getLocationSummaryList[i].totlrusd) ;

    	              	 }
    	            
    	            $scope.totalLocSumNArd20 =  $scope.totalLocSumNArd20.toFixed(3);
    	            $scope.totalLocSumNArd40h = $scope.totalLocSumNArd40h.toFixed(3);
    	            $scope.totalLocSumNArr40h = $scope.totalLocSumNArr40h.toFixed(3);
    	            $scope.totalLocSumNArusd  =  $scope.totalLocSumNArusd.toFixed(3);    
    	            
    	            $scope.totalLocSumSEArd20 =  $scope.totalLocSumSEArd20.toFixed(3);
    	            $scope.totalLocSumSEArd40h = $scope.totalLocSumSEArd40h.toFixed(3);
    	            $scope.totalLocSumSEArr40h = $scope.totalLocSumSEArr40h.toFixed(3);
    	            $scope.totalLocSumSEArusd = $scope.totalLocSumSEArusd.toFixed(3);

    	            $scope.totalLocSumSArd20 = $scope.totalLocSumSArd20.toFixed(3);
    	            $scope.totalLocSumSArd40h = $scope.totalLocSumSArd40h.toFixed(3);
    	            $scope.totalLocSumSArr40h = $scope.totalLocSumSArr40h.toFixed(3);
    	            $scope.totalLocSumSArusd = $scope.totalLocSumSArusd.toFixed(3);
    	            
    	            $scope.totalLocSumMErd20 = $scope.totalLocSumMErd20.toFixed(3);
    	            $scope.totalLocSumMErd40h = $scope.totalLocSumMErd40h.toFixed(3);
    	            $scope.totalLocSumMErr40h =  $scope.totalLocSumMErr40h.toFixed(3);
    	            $scope.totalLocSumMErusd = $scope.totalLocSumMErusd.toFixed(3);

    	            $scope.totalLocSumRSrd20 = $scope.totalLocSumRSrd20.toFixed(3);
    	            $scope.totalLocSumRSrd40h = $scope.totalLocSumRSrd40h.toFixed(3);
    	            $scope.totalLocSumRSrr40h = $scope.totalLocSumRSrr40h.toFixed(3);
    	            $scope.totalLocSumRSrusd = $scope.totalLocSumRSrusd.toFixed(3);
    	            
    	            $scope.totalLocSumEArd20 = $scope.totalLocSumEArd20.toFixed(3);
    	            $scope.totalLocSumEArd40h = $scope.totalLocSumEArd40h.toFixed(3);
    	            $scope.totalLocSumEArr40h =  $scope.totalLocSumEArr40h.toFixed(3);
    	            $scope.totalLocSumEArusd = $scope.totalLocSumEArusd.toFixed(3);
    	         
    	            $scope.totalLocSumMEDrd20 = $scope.totalLocSumMEDrd20.toFixed(3);
    	            $scope.totalLocSumMEDrd40h =  $scope.totalLocSumMEDrd40h.toFixed(3);
    	            $scope.totalLocSumMEDrr40h = $scope.totalLocSumMEDrr40h.toFixed(3);
    	            $scope.totalLocSumMEDrusd = $scope.totalLocSumMEDrusd.toFixed(3);
    	            
    	            $scope.totalLocSumTLrd20 =  $scope.totalLocSumTLrd20.toFixed(3);
    	            $scope.totalLocSumTLrd40h = $scope.totalLocSumTLrd40h.toFixed(3);
    	            $scope.totalLocSumTLrr40h = $scope.totalLocSumTLrr40h.toFixed(3);
    	            $scope.totalLocSumTLrusd = $scope.totalLocSumTLrusd.toFixed(3);
    	            //console.log(datas.territorySummaryList);
    	            }).error(function(datas) {
    	        });
    			
    		
    	
 
    }
    
    

    
    $scope.locSummII  = function(){
        	
        	  
            
        		

        	    $http.post('app/territory/listTerritoryUsers', $scope.territory).success(function(response) {
        			
        			if(response.success){
        				
        				$scope.territory.regionNew=response.userInfoBean.region;
        				$scope.propertyCode=response.propertycode;
        				$scope.territory.propertyCode=response.propertycode;
        				
        				if(response.propertycode=='TC'){
        					 $scope.TCFlag=true;
        					 $scope.territory.region=response.userInfoBean.region;
        					$scope.territory.country=response.userInfoBean.country;
        						//$scope.territory.polregion=response.userInfoBean.location;
        						$scope.territory.territoryCode=response.userInfoBean.territoryCode;
        						 $scope.polList =response.portList;
        				}
        				else if(response.propertycode=='LC'){
       					 $scope.LCFlag=true;
       					$scope.territory.region=response.userInfoBean.region;
       					$scope.territory.country=response.userInfoBean.country;
       						//$scope.territory.polregion=response.userInfoBean.location;
       						//$scope.territory.territoryCode=response.userInfoBean.territoryCode;
       				 $scope.polList =response.portList;
       				}
        				else if (response.propertycode=='CC'){
    							
    						 $scope.CCFlag=true;
    						 $scope.territory.region=response.userInfoBean.region;
    						$scope.territory.country=response.userInfoBean.country;
    						//$scope.territory.location=response.userInfoBean.location;
    						//$scope.territory.territoryCode=response.userInfoBean.territoryCode;
    						
    						$http.post('app/territory/countryListProperty', $scope.territory).success(function(response) {
    							
    							if(response.success==true){
    								
    								$scope.countryList = response.conPropList;
    							}
    						
    						});
    						

    						
    					}
        				else if (response.propertycode=='AC'){
    							
    						 $scope.ACFlag=true;
    						 $scope.territory.region=response.userInfoBean.region;
    						$scope.territory.country=response.userInfoBean.country;
    						$scope.territory.agentCode=response.userInfoBean.agentCode;
    						
    						$http.post('app/territory/agentLocList', $scope.territory).success(function(response) {
    						
    						if(response.success==true){
    						
    							$scope.agentPortList = response.agentLocList;
    						}
    							
    						})
    						
    						
    					}
        				
        				

        				else if(response.propertycode=='RC'){
        					
        					 $scope.RCFlag=true;
        					  							 
        						$http.post('app/territory/regList', $scope.territory).success(function(response) {
        							
        							if(response.success==true){
        								
        							 	
        								   		$scope.regionlist =  response.regPropList;
        								   	}
        							
        					})
        				}
        				
        				
        			}
        			
        		});
        	
        	   
        	    }
      
        
    
    ////LOCATION SUMMARY _II

    $scope.locationSummarySearch2 = function(){
    	
    	
    			// $scope.getLocationSummaryList = [];
    			 $scope.locSumReportempty2();
    		   	$http.post('app/territorySales/getLocationSummaryReport2',$scope.territory).success(function(result) {
    		           
    	            
    	            if(result.territorySummaryList.length == 0){
    		        	
    		        	 logger.logError("Data not found.");
    		        }
    		        else{
    		        	
    		        	 $scope.getLocationSummaryList2 = result.territorySummaryList;
    		    	        	
    		        }
    	            
    	            
    	            for(let i=0;i<$scope.getLocationSummaryList2.length;i++){
    	            	
    	            	$scope.totalLocSum2NAOd20  += parseInt($scope.getLocationSummaryList2[i].naod20);
    	              	$scope.totalLocSum2NAOd40h  += parseInt($scope.getLocationSummaryList2[i].naod40h);
    	              	$scope.totalLocSum2NAOr40h  += parseInt($scope.getLocationSummaryList2[i].naor40h);
    	              	$scope.totalLocSum2NAOtues  += parseInt($scope.getLocationSummaryList2[i].naotues);
    	              	
    	              	$scope.totalLocSum2NArd20   += parseFloat($scope.getLocationSummaryList2[i].nard20) ;
    	              	$scope.totalLocSum2NArd40h  += parseFloat($scope.getLocationSummaryList2[i].nard40h) ;
    	              	$scope.totalLocSum2NArr40h  += parseFloat($scope.getLocationSummaryList2[i].narr40h) ;
    	              	$scope.totalLocSum2NArusd   += parseFloat($scope.getLocationSummaryList2[i].narusd) ;
    	              	
    	              	
    	              	$scope.totalLocSum2SEAOd20  += parseInt($scope.getLocationSummaryList2[i].seaod20);
    	              	$scope.totalLocSum2SEAOd40h  += parseInt($scope.getLocationSummaryList2[i].seaod40h);
    	              	$scope.totalLocSum2SEAOr40h  += parseInt($scope.getLocationSummaryList2[i].seaor40h);
    	              	$scope.totalLocSum2SEAOtues  += parseInt($scope.getLocationSummaryList2[i].seaotues);
    	              	
    	              	$scope.totalLocSum2SEArd20   += parseFloat($scope.getLocationSummaryList2[i].seard20) ;
    	              	$scope.totalLocSum2SEArd40h  += parseFloat($scope.getLocationSummaryList2[i].seard40h) ;
    	              	$scope.totalLocSum2SEArr40h  += parseFloat($scope.getLocationSummaryList2[i].searr40h) ;
    	              	$scope.totalLocSum2SEArusd   += parseFloat($scope.getLocationSummaryList2[i].searusd) ;
    	              	
    	              	
    	           	    $scope.totalLocSum2SAOd20  += parseInt($scope.getLocationSummaryList2[i].saod20);
    	              	$scope.totalLocSum2SAOd40h  += parseInt($scope.getLocationSummaryList2[i].saod40h);
    	              	$scope.totalLocSum2SAOr40h  += parseInt($scope.getLocationSummaryList2[i].saor40h);
    	              	$scope.totalLocSum2SAOtues  += parseInt($scope.getLocationSummaryList2[i].saotues);
    	              	
    	              	$scope.totalLocSum2SArd20   += parseFloat($scope.getLocationSummaryList2[i].sard20) ;
    	              	$scope.totalLocSum2SArd40h  += parseFloat($scope.getLocationSummaryList2[i].sard40h) ;
    	              	$scope.totalLocSum2SArr40h  += parseFloat($scope.getLocationSummaryList2[i].sarr40h) ;
    	              	$scope.totalLocSum2SArusd   += parseFloat($scope.getLocationSummaryList2[i].sarusd) ;
    	              	
    	              	
    	              	$scope.totalLocSum2MEOd20  += parseInt($scope.getLocationSummaryList2[i].meod20);
    	              	$scope.totalLocSum2MEOd40h  += parseInt($scope.getLocationSummaryList2[i].meod40h);
    	              	$scope.totalLocSum2MEOr40h  += parseInt($scope.getLocationSummaryList2[i].meor40h);
    	              	$scope.totalLocSum2MEOtues  += parseInt($scope.getLocationSummaryList2[i].meotues);
    	              	
    	              	$scope.totalLocSum2MErd20   += parseFloat($scope.getLocationSummaryList2[i].merd20) ;
    	              	$scope.totalLocSum2MErd40h  += parseFloat($scope.getLocationSummaryList2[i].merd40h) ;
    	              	$scope.totalLocSum2MErr40h  += parseFloat($scope.getLocationSummaryList2[i].merr40h) ;
    	              	$scope.totalLocSum2MErusd   += parseFloat($scope.getLocationSummaryList2[i].merusd) ;
    	              	
    	            	$scope.totalLocSum2RSOd20  += parseInt($scope.getLocationSummaryList2[i].rsod20);
    	              	$scope.totalLocSum2RSOd40h  += parseInt($scope.getLocationSummaryList2[i].rsod40h);
    	              	$scope.totalLocSum2RSOr40h  += parseInt($scope.getLocationSummaryList2[i].rsor40h);
    	              	$scope.totalLocSum2RSOtues  += parseInt($scope.getLocationSummaryList2[i].rsotues);
    	              	
    	              	$scope.totalLocSum2RSrd20   += parseFloat($scope.getLocationSummaryList2[i].rsrd20) ;
    	              	$scope.totalLocSum2RSrd40h  += parseFloat($scope.getLocationSummaryList2[i].rsrd40h) ;
    	              	$scope.totalLocSum2RSrr40h  += parseFloat($scope.getLocationSummaryList2[i].rsrr40h) ;
    	              	$scope.totalLocSum2RSrusd   += parseFloat($scope.getLocationSummaryList2[i].rsrusd) ;
    	              	
    	              	$scope.totalLocSum2EAOd20  += parseInt($scope.getLocationSummaryList2[i].eaod20);
    	              	$scope.totalLocSum2EAOd40h  += parseInt($scope.getLocationSummaryList2[i].eaod40h);
    	              	$scope.totalLocSum2EAOr40h  += parseInt($scope.getLocationSummaryList2[i].eaor40h);
    	              	$scope.totalLocSum2EAOtues  += parseInt($scope.getLocationSummaryList2[i].eaotues);
    	              	
    	              	$scope.totalLocSum2EArd20   += parseFloat($scope.getLocationSummaryList2[i].eard20) ;
    	              	$scope.totalLocSum2EArd40h  += parseFloat($scope.getLocationSummaryList2[i].eard40h) ;
    	              	$scope.totalLocSum2EArr40h  += parseFloat($scope.getLocationSummaryList2[i].earr40h) ;
    	              	$scope.totalLocSum2EArusd   += parseFloat($scope.getLocationSummaryList2[i].earusd) ;
    	              	
    	            	$scope.totalLocSum2MEDOd20  += parseInt($scope.getLocationSummaryList2[i].medod20);
    	              	$scope.totalLocSum2MEDOd40h  += parseInt($scope.getLocationSummaryList2[i].medod40h);
    	              	$scope.totalLocSum2MEDOr40h  += parseInt($scope.getLocationSummaryList2[i].medor40h);
    	              	$scope.totalLocSum2MEDOtues  += parseInt($scope.getLocationSummaryList2[i].medotues);
    	              	
    	              	$scope.totalLocSum2MEDrd20   += parseFloat($scope.getLocationSummaryList2[i].medrd20) ;
    	              	$scope.totalLocSum2MEDrd40h  += parseFloat($scope.getLocationSummaryList2[i].medrd40h) ;
    	              	$scope.totalLocSum2MEDrr40h  += parseFloat($scope.getLocationSummaryList2[i].medrr40h) ;
    	              	$scope.totalLocSum2MEDrusd   += parseFloat($scope.getLocationSummaryList2[i].medrusd) ;
    	              	
    	              	
    	               $scope.totalLocSum2TLOd20  += parseInt($scope.getLocationSummaryList2[i].totlod20);
    	              	$scope.totalLocSum2TLOd40h  += parseInt($scope.getLocationSummaryList2[i].totlod40h);
    	              	$scope.totalLocSum2TLOr40h  += parseInt($scope.getLocationSummaryList2[i].totlor40h);
    	              	$scope.totalLocSum2TLOtues  += parseInt($scope.getLocationSummaryList2[i].totlotues);
    	              	
    	              	$scope.totalLocSum2TLrd20   += parseFloat($scope.getLocationSummaryList2[i].totlrd20) ;
    	              	$scope.totalLocSum2TLrd40h  += parseFloat($scope.getLocationSummaryList2[i].totlrd40h) ;
    	              	$scope.totalLocSum2TLrr40h  += parseFloat($scope.getLocationSummaryList2[i].totlrr40h) ;
    	              	$scope.totalLocSum2TLrusd   += parseFloat($scope.getLocationSummaryList2[i].totlrusd) ;

    	              	 }
    	            
    	            $scope.totalLocSum2NArd20 =  $scope.totalLocSum2NArd20.toFixed(3);
    	            $scope.totalLocSum2NArd40h = $scope.totalLocSum2NArd40h.toFixed(3);
    	            $scope.totalLocSum2NArr40h = $scope.totalLocSum2NArr40h.toFixed(3);
    	            $scope.totalLocSum2NArusd  =  $scope.totalLocSum2NArusd.toFixed(3);    
    	            
    	            $scope.totalLocSum2SEArd20 =  $scope.totalLocSum2SEArd20.toFixed(3);
    	            $scope.totalLocSum2SEArd40h = $scope.totalLocSum2SEArd40h.toFixed(3);
    	            $scope.totalLocSum2SEArr40h = $scope.totalLocSum2SEArr40h.toFixed(3);
    	            $scope.totalLocSum2SEArusd = $scope.totalLocSum2SEArusd.toFixed(3);

    	            $scope.totalLocSum2SArd20 = $scope.totalLocSum2SArd20.toFixed(3);
    	            $scope.totalLocSum2SArd40h = $scope.totalLocSum2SArd40h.toFixed(3);
    	            $scope.totalLocSum2SArr40h = $scope.totalLocSum2SArr40h.toFixed(3);
    	            $scope.totalLocSum2SArusd = $scope.totalLocSum2SArusd.toFixed(3);
    	            
    	            $scope.totalLocSum2MErd20 = $scope.totalLocSum2MErd20.toFixed(3);
    	            $scope.totalLocSum2MErd40h = $scope.totalLocSum2MErd40h.toFixed(3);
    	            $scope.totalLocSum2MErr40h =  $scope.totalLocSum2MErr40h.toFixed(3);
    	            $scope.totalLocSum2MErusd = $scope.totalLocSum2MErusd.toFixed(3);

    	            $scope.totalLocSum2RSrd20 = $scope.totalLocSum2RSrd20.toFixed(3);
    	            $scope.totalLocSum2RSrd40h = $scope.totalLocSum2RSrd40h.toFixed(3);
    	            $scope.totalLocSum2RSrr40h = $scope.totalLocSum2RSrr40h.toFixed(3);
    	            $scope.totalLocSum2RSrusd = $scope.totalLocSum2RSrusd.toFixed(3);
    	            
    	            $scope.totalLocSum2EArd20 = $scope.totalLocSumEArd20.toFixed(3);
    	            $scope.totalLocSum2EArd40h = $scope.totalLocSumEArd40h.toFixed(3);
    	            $scope.totalLocSum2EArr40h =  $scope.totalLocSumEArr40h.toFixed(3);
    	            $scope.totalLocSum2EArusd = $scope.totalLocSumEArusd.toFixed(3);
    	         
    	            $scope.totalLocSum2MEDrd20 = $scope.totalLocSum2MEDrd20.toFixed(3);
    	            $scope.totalLocSum2MEDrd40h =  $scope.totalLocSum2MEDrd40h.toFixed(3);
    	            $scope.totalLocSum2MEDrr40h = $scope.totalLocSum2MEDrr40h.toFixed(3);
    	            $scope.totalLocSum2MEDrusd = $scope.totalLocSum2MEDrusd.toFixed(3);
    	            
    	            $scope.totalLocSum2TLrd20 =  $scope.totalLocSum2TLrd20.toFixed(3);
    	            $scope.totalLocSum2TLrd40h = $scope.totalLocSum2TLrd40h.toFixed(3);
    	            $scope.totalLocSum2TLrr40h = $scope.totalLocSum2TLrr40h.toFixed(3);
    	            $scope.totalLocSum2TLrusd = $scope.totalLocSum2TLrusd.toFixed(3);
    	            //console.log(datas.territorySummaryList);
    	            }).error(function(datas) {
    	        });
    			
    		
    	
 
    }
    
    ///// LocationSummaryexportExcel
    
    
    //CountryTerritorySummary
    
    $scope.countryTerritorysummarySearch = function(){
    	
    	
			
		//	$scope.getCountryTerritorySummaryList = [] ;
	    	
	    	$scope.CounTerRepEmpty();
		
	    	$http.post('app/territorySales/getCountryTerritorySummaryReport',$scope.territory).success(function(response) {
	        
	            
	            if(response.territorySummaryList.length == 0){
		        	
		        	 logger.logError("Data not found.");
		        }
		        else{
		        	
		        	 $scope.getCountryTerritorySummaryList = response.territorySummaryList;
		    	        	
		        }
	            
	            for(let i=0;i<$scope.getCountryTerritorySummaryList.length;i++){
	            	
	              	 $scope.totalConSumNAOd20  += parseInt($scope.getCountryTerritorySummaryList[i].naod20);
	              	$scope.totalConSumNAOd40h  += parseInt($scope.getCountryTerritorySummaryList[i].naod40h);
	              	$scope.totalConSumNAOr40h  += parseInt($scope.getCountryTerritorySummaryList[i].naor40h);
	              	$scope.totalConSumNAOtues  += parseInt($scope.getCountryTerritorySummaryList[i].naotues);
	              	
	              	$scope.totalConSumNArd20   += parseFloat($scope.getCountryTerritorySummaryList[i].nard20) ;
	              	$scope.totalConSumNArd40h  += parseFloat($scope.getCountryTerritorySummaryList[i].nard40h) ;
	              	$scope.totalConSumNArr40h  += parseFloat($scope.getCountryTerritorySummaryList[i].narr40h) ;
	              	$scope.totalConSumNArusd   += parseFloat($scope.getCountryTerritorySummaryList[i].narusd) ;
	              	
	              	
	              	$scope.totalConSumSEAOd20  += parseInt($scope.getCountryTerritorySummaryList[i].seaod20);
	              	$scope.totalConSumSEAOd40h  += parseInt($scope.getCountryTerritorySummaryList[i].seaod40h);
	              	$scope.totalConSumSEAOr40h  += parseInt($scope.getCountryTerritorySummaryList[i].seaor40h);
	              	$scope.totalConSumSEAOtues  += parseInt($scope.getCountryTerritorySummaryList[i].seaotues);
	              	
	              	$scope.totalConSumSEArd20   += parseFloat($scope.getCountryTerritorySummaryList[i].seard20) ;
	              	$scope.totalConSumSEArd40h  += parseFloat($scope.getCountryTerritorySummaryList[i].seard40h) ;
	              	$scope.totalConSumSEArr40h  += parseFloat($scope.getCountryTerritorySummaryList[i].searr40h) ;
	              	$scope.totalConSumSEArusd   += parseFloat($scope.getCountryTerritorySummaryList[i].searusd) ;
	              	
	              	
	           	$scope.totalConSumSAOd20  += parseInt($scope.getCountryTerritorySummaryList[i].saod20);
	              	$scope.totalConSumSAOd40h  += parseInt($scope.getCountryTerritorySummaryList[i].saod40h);
	              	$scope.totalConSumSAOr40h  += parseInt($scope.getCountryTerritorySummaryList[i].saor40h);
	              	$scope.totalConSumSAOtues  += parseInt($scope.getCountryTerritorySummaryList[i].saotues);
	              	
	              	$scope.totalConSumSArd20   += parseFloat($scope.getCountryTerritorySummaryList[i].sard20) ;
	              	$scope.totalConSumSArd40h  += parseFloat($scope.getCountryTerritorySummaryList[i].sard40h) ;
	              	$scope.totalConSumSArr40h  += parseFloat($scope.getCountryTerritorySummaryList[i].sarr40h) ;
	              	$scope.totalConSumSArusd   += parseFloat($scope.getCountryTerritorySummaryList[i].sarusd) ;
	              	
	              	
	              	$scope.totalConSumMEOd20  += parseInt($scope.getCountryTerritorySummaryList[i].meod20);
	              	$scope.totalConSumMEOd40h  += parseInt($scope.getCountryTerritorySummaryList[i].meod40h);
	              	$scope.totalConSumMEOr40h  += parseInt($scope.getCountryTerritorySummaryList[i].meor40h);
	              	$scope.totalConSumMEOtues  += parseInt($scope.getCountryTerritorySummaryList[i].meotues);
	              	
	              	$scope.totalConSumMErd20   += parseFloat($scope.getCountryTerritorySummaryList[i].merd20) ;
	              	$scope.totalConSumMErd40h  += parseFloat($scope.getCountryTerritorySummaryList[i].merd40h) ;
	              	$scope.totalConSumMErr40h  += parseFloat($scope.getCountryTerritorySummaryList[i].merr40h) ;
	              	$scope.totalConSumMErusd   += parseFloat($scope.getCountryTerritorySummaryList[i].merusd) ;
	              	
	           	$scope.totalConSumRSOd20  += parseInt($scope.getCountryTerritorySummaryList[i].rsod20);
	              	$scope.totalConSumRSOd40h  += parseInt($scope.getCountryTerritorySummaryList[i].rsod40h);
	              	$scope.totalConSumRSOr40h  += parseInt($scope.getCountryTerritorySummaryList[i].rsor40h);
	              	$scope.totalConSumRSOtues  += parseInt($scope.getCountryTerritorySummaryList[i].rsotues);
	              	
	              	$scope.totalConSumRSrd20   += parseFloat($scope.getCountryTerritorySummaryList[i].rsrd20) ;
	              	$scope.totalConSumRSrd40h  += parseFloat($scope.getCountryTerritorySummaryList[i].rsrd40h) ;
	              	$scope.totalConSumRSrr40h  += parseFloat($scope.getCountryTerritorySummaryList[i].rsrr40h) ;
	              	$scope.totalConSumRSrusd   += parseFloat($scope.getCountryTerritorySummaryList[i].rsrusd) ;
	              	
	           	$scope.totalConSumEAOd20  += parseInt($scope.getCountryTerritorySummaryList[i].eaod20);
	              	$scope.totalConSumEAOd40h  += parseInt($scope.getCountryTerritorySummaryList[i].eaod40h);
	              	$scope.totalConSumEAOr40h  += parseInt($scope.getCountryTerritorySummaryList[i].eaor40h);
	              	$scope.totalConSumEAOtues  += parseInt($scope.getCountryTerritorySummaryList[i].eaotues);
	              	
	              	$scope.totalConSumEArd20   += parseFloat($scope.getCountryTerritorySummaryList[i].eard20) ;
	              	$scope.totalConSumEArd40h  += parseFloat($scope.getCountryTerritorySummaryList[i].eard40h) ;
	              	$scope.totalConSumEArr40h  += parseFloat($scope.getCountryTerritorySummaryList[i].earr40h) ;
	              	$scope.totalConSumEArusd   += parseFloat($scope.getCountryTerritorySummaryList[i].earusd) ;
	              	
	              	$scope.totalConSumMEDOd20  += parseInt($scope.getCountryTerritorySummaryList[i].medod20);
	              	$scope.totalConSumMEDOd40h  += parseInt($scope.getCountryTerritorySummaryList[i].medod40h);
	              	$scope.totalConSumMEDOr40h  += parseInt($scope.getCountryTerritorySummaryList[i].medor40h);
	              	$scope.totalConSumMEDOtues  += parseInt($scope.getCountryTerritorySummaryList[i].medotues);
	              	
	              	$scope.totalConSumMEDrd20   += parseFloat($scope.getCountryTerritorySummaryList[i].medrd20) ;
	              	$scope.totalConSumMEDrd40h  += parseFloat($scope.getCountryTerritorySummaryList[i].medrd40h) ;
	              	$scope.totalConSumMEDrr40h  += parseFloat($scope.getCountryTerritorySummaryList[i].medrr40h) ;
	              	$scope.totalConSumMEDrusd   += parseFloat($scope.getCountryTerritorySummaryList[i].medrusd) ;
	              	
	               $scope.totalConSumTLOd20  += parseInt($scope.getCountryTerritorySummaryList[i].totlod20);
	              	$scope.totalConSumTLOd40h  += parseInt($scope.getCountryTerritorySummaryList[i].totlod40h);
	              	$scope.totalConSumTLOr40h  += parseInt($scope.getCountryTerritorySummaryList[i].totlor40h);
	              	$scope.totalConSumTLOtues  += parseInt($scope.getCountryTerritorySummaryList[i].totlotues);
	              	
	              	$scope.totalConSumTLrd20   += parseFloat($scope.getCountryTerritorySummaryList[i].totlrd20) ;
	              	$scope.totalConSumTLrd40h  += parseFloat($scope.getCountryTerritorySummaryList[i].totlrd40h) ;
	              	$scope.totalConSumTLrr40h  += parseFloat($scope.getCountryTerritorySummaryList[i].totlrr40h) ;
	              	$scope.totalConSumTLrusd   += parseFloat($scope.getCountryTerritorySummaryList[i].totlrusd) ;

	              	 }
	            
	            

	            $scope.totalConSumNArd20 = $scope.totalConSumNArd20.toFixed(3);
	            $scope.totalConSumNArd40h = $scope.totalConSumNArd40h.toFixed(3);
	            $scope.totalConSumNArr40h = $scope.totalConSumNArr40h.toFixed(3);
	            $scope.totalConSumNArusd =  $scope.totalConSumNArusd.toFixed(3);   
	             
	            
	            $scope.totalConSumSEArd20 = $scope.totalConSumSEArd20.toFixed(3);
	            $scope.totalConSumSEArd40h = $scope.totalConSumSEArd40h.toFixed(3);
	            $scope.totalConSumSEArr40h = $scope.totalConSumSEArr40h.toFixed(3);
	            $scope.totalConSumSEArusd =  $scope.totalConSumSEArusd.toFixed(3);  
	             
	            
	            $scope.totalConSumSArd20 = $scope.totalConSumSArd20.toFixed(3);
	            $scope.totalConSumSArd40h =  $scope.totalConSumSArd40h.toFixed(3) ;
	            $scope.totalConSumSArr40h = $scope.totalConSumSArr40h.toFixed(3);
	            $scope.totalConSumSArusd = $scope.totalConSumSArusd.toFixed(3);   
	             
	            
	            $scope.totalConSumMErd20 = $scope.totalConSumMErd20.toFixed(3) ;
	            $scope.totalConSumMErd40h = $scope.totalConSumMErd40h.toFixed(3);
	            $scope.totalConSumMErr40h = $scope.totalConSumMErr40h.toFixed(3);
	            $scope.totalConSumMErusd = $scope.totalConSumMErusd.toFixed(3) ;            
	             
	            
	            $scope.totalConSumRSrd20 = $scope.totalConSumRSrd20.toFixed(3) ;
	            $scope.totalConSumRSrd40h = $scope.totalConSumRSrd40h.toFixed(3);
	            $scope.totalConSumRSrr40h = $scope.totalConSumRSrr40h.toFixed(3);
	            $scope.totalConSumRSrusd =  $scope.totalConSumRSrusd.toFixed(3);
	            
	             
	            
	            $scope.totalConSumEArd20 = $scope.totalConSumEArd20.toFixed(3);
	            $scope.totalConSumEArd40h =  $scope.totalConSumEArd40h.toFixed(3);
	            $scope.totalConSumEArr40h = $scope.totalConSumEArr40h.toFixed(3);
	            $scope.totalConSumEArusd = $scope.totalConSumEArusd.toFixed(3);
	             
	            
	            $scope.totalConSumMEDrd20 = $scope.totalConSumMEDrd20.toFixed(3);
	            $scope.totalConSumMEDrd40h = $scope.totalConSumMEDrd40h.toFixed(3);
	            $scope.totalConSumMEDrr40h =  $scope.totalConSumMEDrr40h.toFixed(3);
	            $scope.totalConSumMEDrusd = $scope.totalConSumMEDrusd.toFixed(3) ;
	             
	            $scope.totalConSumTLrd20 = $scope.totalConSumTLrd20.toFixed(3);
	            $scope.totalConSumTLrd40h = $scope.totalConSumTLrd40h.toFixed(3);
	            $scope.totalConSumTLrr40h = $scope.totalConSumTLrr40h.toFixed(3) ;
	            $scope.totalConSumTLrusd = $scope.totalConSumTLrusd.toFixed(3) ; 
	           // console.log(datas.territorySummaryList);
	            }).error(function(datas) {
	        });
			
		
    	
    	
    	
    	
    }

    
    
    
 //CountryToRegionSummary
   
    
    
    $scope.countryToRegionSummarySearch = function(){
    
   	// $scope.getCountryToRegionSummaryList = [];
   	 
   	$scope.countRegRepEmpty();

        $http.post('app/territorySales/getCountryToRegionSummaryReport',$scope.territory).success(function(data) {
           
            
            if(data.territorySummaryList.length == 0){
	        	
	        	 logger.logError("Data not found.");
	        }
	        else{
	        	
	        	 $scope.getCountryToRegionSummaryList = data.territorySummaryList;
	    	        	
	        }
            
            for(let i=0;i<$scope.getCountryToRegionSummaryList.length;i++){
            			
             	 $scope.totalContoRegSumNAOd20  += parseInt($scope.getCountryToRegionSummaryList[i].naod20);
             	$scope.totalContoRegSumNAOd40h  += parseInt($scope.getCountryToRegionSummaryList[i].naod40h);
             	$scope.totalContoRegSumNAOr40h  += parseInt($scope.getCountryToRegionSummaryList[i].naor40h);
             	$scope.totalContoRegSumNAOtues  += parseInt($scope.getCountryToRegionSummaryList[i].naotues);
             	
             	$scope.totalContoRegSumNArd20   += parseFloat($scope.getCountryToRegionSummaryList[i].nard20) ;
             	$scope.totalContoRegSumNArd40h  += parseFloat($scope.getCountryToRegionSummaryList[i].nard40h) ;
             	$scope.totalContoRegSumNArr40h  += parseFloat($scope.getCountryToRegionSummaryList[i].narr40h) ;
             	$scope.totalContoRegSumNArusd   += parseFloat($scope.getCountryToRegionSummaryList[i].narusd) ;
             	
             	
             	$scope.totalContoRegSumSEAOd20  += parseInt($scope.getCountryToRegionSummaryList[i].seaod20);
             	$scope.totalContoRegSumSEAOd40h  += parseInt($scope.getCountryToRegionSummaryList[i].seaod40h);
             	$scope.totalContoRegSumSEAOr40h  += parseInt($scope.getCountryToRegionSummaryList[i].seaor40h);
             	$scope.totalContoRegSumSEAOtues  += parseInt($scope.getCountryToRegionSummaryList[i].seaotues);
             	
             	$scope.totalContoRegSumSEArd20   += parseFloat($scope.getCountryToRegionSummaryList[i].seard20) ;
             	$scope.totalContoRegSumSEArd40h  += parseFloat($scope.getCountryToRegionSummaryList[i].seard40h) ;
             	$scope.totalContoRegSumSEArr40h  += parseFloat($scope.getCountryToRegionSummaryList[i].searr40h) ;
             	$scope.totalContoRegSumSEArusd   += parseFloat($scope.getCountryToRegionSummaryList[i].searusd) ;
             	
             	
          	$scope.totalContoRegSumSAOd20  += parseInt($scope.getCountryToRegionSummaryList[i].saod20);
             	$scope.totalContoRegSumSAOd40h  += parseInt($scope.getCountryToRegionSummaryList[i].saod40h);
             	$scope.totalContoRegSumSAOr40h  += parseInt($scope.getCountryToRegionSummaryList[i].saor40h);
             	$scope.totalContoRegSumSAOtues  += parseInt($scope.getCountryToRegionSummaryList[i].saotues);
             	
             	$scope.totalContoRegSumSArd20   += parseFloat($scope.getCountryToRegionSummaryList[i].sard20) ;
             	$scope.totalContoRegSumSArd40h  += parseFloat($scope.getCountryToRegionSummaryList[i].sard40h) ;
             	$scope.totalContoRegSumSArr40h  += parseFloat($scope.getCountryToRegionSummaryList[i].sarr40h) ;
             	$scope.totalContoRegSumSArusd   += parseFloat($scope.getCountryToRegionSummaryList[i].sarusd) ;
             	
             	
             	$scope.totalContoRegSumMEOd20  += parseInt($scope.getCountryToRegionSummaryList[i].meod20);
             	$scope.totalContoRegSumMEOd40h  += parseInt($scope.getCountryToRegionSummaryList[i].meod40h);
             	$scope.totalContoRegSumMEOr40h  += parseInt($scope.getCountryToRegionSummaryList[i].meor40h);
             	$scope.totalContoRegSumMEOtues  += parseInt($scope.getCountryToRegionSummaryList[i].meotues);
             	
             	$scope.totalContoRegSumMErd20   += parseFloat($scope.getCountryToRegionSummaryList[i].merd20) ;
             	$scope.totalContoRegSumMErd40h  += parseFloat($scope.getCountryToRegionSummaryList[i].merd40h) ;
             	$scope.totalContoRegSumMErr40h  += parseFloat($scope.getCountryToRegionSummaryList[i].merr40h) ;
             	$scope.totalContoRegSumMErusd   += parseFloat($scope.getCountryToRegionSummaryList[i].merusd) ;
             	
          	$scope.totalContoRegSumRSOd20  += parseInt($scope.getCountryToRegionSummaryList[i].rsod20);
             	$scope.totalContoRegSumRSOd40h  += parseInt($scope.getCountryToRegionSummaryList[i].rsod40h);
             	$scope.totalContoRegSumRSOr40h  += parseInt($scope.getCountryToRegionSummaryList[i].rsor40h);
             	$scope.totalContoRegSumRSOtues  += parseInt($scope.getCountryToRegionSummaryList[i].rsotues);
             	
             	$scope.totalContoRegSumRSrd20   += parseFloat($scope.getCountryToRegionSummaryList[i].rsrd20) ;
             	$scope.totalContoRegSumRSrd40h  += parseFloat($scope.getCountryToRegionSummaryList[i].rsrd40h) ;
             	$scope.totalContoRegSumRSrr40h  += parseFloat($scope.getCountryToRegionSummaryList[i].rsrr40h) ;
             	$scope.totalContoRegSumRSrusd   += parseFloat($scope.getCountryToRegionSummaryList[i].rsrusd) ;
             	
          	$scope.totalContoRegSumEAOd20  += parseInt($scope.getCountryToRegionSummaryList[i].eaod20);
             	$scope.totalContoRegSumEAOd40h  += parseInt($scope.getCountryToRegionSummaryList[i].eaod40h);
             	$scope.totalContoRegSumEAOr40h  += parseInt($scope.getCountryToRegionSummaryList[i].eaor40h);
             	$scope.totalContoRegSumEAOtues  += parseInt($scope.getCountryToRegionSummaryList[i].eaotues);
             	
             	$scope.totalContoRegSumEArd20   += parseFloat($scope.getCountryToRegionSummaryList[i].eard20) ;
             	$scope.totalContoRegSumEArd40h  += parseFloat($scope.getCountryToRegionSummaryList[i].eard40h) ;
             	$scope.totalContoRegSumEArr40h  += parseFloat($scope.getCountryToRegionSummaryList[i].earr40h) ;
             	$scope.totalContoRegSumEArusd   += parseFloat($scope.getCountryToRegionSummaryList[i].earusd) ;
             	
             	$scope.totalContoRegSumMEDOd20  += parseInt($scope.getCountryToRegionSummaryList[i].medod20);
              	$scope.totalContoRegSumMEDOd40h  += parseInt($scope.getCountryToRegionSummaryList[i].medod40h);
              	$scope.totalContoRegSumMEDOr40h  += parseInt($scope.getCountryToRegionSummaryList[i].medor40h);
              	$scope.totalContoRegSumMEDOtues  += parseInt($scope.getCountryToRegionSummaryList[i].medotues);
              	
              	$scope.totalContoRegSumMEDrd20   += parseFloat($scope.getCountryToRegionSummaryList[i].medrd20) ;
              	$scope.totalContoRegSumMEDrd40h  += parseFloat($scope.getCountryToRegionSummaryList[i].medrd40h) ;
              	$scope.totalContoRegSumMEDrr40h  += parseFloat($scope.getCountryToRegionSummaryList[i].medrr40h) ;
              	$scope.totalContoRegSumMEDrusd   += parseFloat($scope.getCountryToRegionSummaryList[i].medrusd) ;
             	
              $scope.totalContoRegSumTLOd20  += parseInt($scope.getCountryToRegionSummaryList[i].totlod20);
             	$scope.totalContoRegSumTLOd40h  += parseInt($scope.getCountryToRegionSummaryList[i].totlod40h);
             	$scope.totalContoRegSumTLOr40h  += parseInt($scope.getCountryToRegionSummaryList[i].totlor40h);
             	$scope.totalContoRegSumTLOtues  += parseInt($scope.getCountryToRegionSummaryList[i].totlotues);
             	
             	$scope.totalContoRegSumTLrd20   += parseFloat($scope.getCountryToRegionSummaryList[i].totlrd20) ;
             	$scope.totalContoRegSumTLrd40h  += parseFloat($scope.getCountryToRegionSummaryList[i].totlrd40h) ;
             	$scope.totalContoRegSumTLrr40h  += parseFloat($scope.getCountryToRegionSummaryList[i].totlrr40h) ;
             	$scope.totalContoRegSumTLrusd   += parseFloat($scope.getCountryToRegionSummaryList[i].totlrusd) ;

             	 } 
            
            
            $scope.totalContoRegSumNArd20 = $scope.totalContoRegSumNArd20.toFixed(3) ;
            $scope.totalContoRegSumNArd40h =  $scope.totalContoRegSumNArd40h.toFixed(3);
            $scope.totalContoRegSumNArr40h = $scope.totalContoRegSumNArr40h.toFixed(3);
            $scope.totalContoRegSumNArusd = $scope.totalContoRegSumNArusd.toFixed(3);
         
            $scope.totalContoRegSumSEArd20 =  $scope.totalContoRegSumSEArd20.toFixed(3);
            $scope.totalContoRegSumSEArd40h = $scope.totalContoRegSumSEArd40h.toFixed(3);
            $scope.totalContoRegSumSEArr40h =  $scope.totalContoRegSumSEArr40h.toFixed(3) ;
            $scope.totalContoRegSumSEArusd = $scope.totalContoRegSumSEArusd.toFixed(3);
           
            $scope.totalContoRegSumSArd20 =  $scope.totalContoRegSumSArd20.toFixed(3);
            $scope.totalContoRegSumSArd40h =  $scope.totalContoRegSumSArd40h.toFixed(3) ;
            $scope.totalContoRegSumSArr40h = $scope.totalContoRegSumSArr40h.toFixed(3);
            $scope.totalContoRegSumSArusd = $scope.totalContoRegSumSArusd.toFixed(3);
         
            $scope.totalContoRegSumMErd20 = $scope.totalContoRegSumMErd20.toFixed(3);
            $scope.totalContoRegSumMErd40h = $scope.totalContoRegSumMErd40h.toFixed(3);
            $scope.totalContoRegSumMErr40h = $scope.totalContoRegSumMErr40h.toFixed(3);
            $scope.totalContoRegSumMErusd = $scope.totalContoRegSumMErusd.toFixed(3);
         
            $scope.totalContoRegSumRSrd20 = $scope.totalContoRegSumRSrd20.toFixed(3);
            $scope.totalContoRegSumRSrd40h = $scope.totalContoRegSumRSrd40h.toFixed(3);
            $scope.totalContoRegSumRSrr40h = $scope.totalContoRegSumRSrr40h.toFixed(3);
            $scope.totalContoRegSumRSrusd = $scope.totalContoRegSumRSrusd.toFixed(3) ;
            
            $scope.totalContoRegSumEArd20 = $scope.totalContoRegSumEArd20.toFixed(3);
            $scope.totalContoRegSumEArd40h = $scope.totalContoRegSumEArd40h.toFixed(3);
            $scope.totalContoRegSumEArr40h =  $scope.totalContoRegSumEArr40h.toFixed(3);
            $scope.totalContoRegSumEArusd = $scope.totalContoRegSumEArusd.toFixed(3);
             
            $scope.totalContoRegSumMEDrd20 = $scope.totalContoRegSumMEDrd20.toFixed(3) ;
            $scope.totalContoRegSumMEDrd40h = $scope.totalContoRegSumMEDrd40h.toFixed(3);
            $scope.totalContoRegSumMEDrr40h = $scope.totalContoRegSumMEDrr40h.toFixed(3);
            $scope.totalContoRegSumMEDrusd = $scope.totalContoRegSumMEDrusd.toFixed(3);
         
            
            $scope.totalContoRegSumTLrd20 = $scope.totalContoRegSumTLrd20.toFixed(3);
            $scope.totalContoRegSumTLrd40h = $scope.totalContoRegSumTLrd40h.toFixed(3);
            $scope.totalContoRegSumTLrr40h = $scope.totalContoRegSumTLrr40h.toFixed(3);
            $scope.totalContoRegSumTLrusd =  $scope.totalContoRegSumTLrusd.toFixed(3);
           // console.log(datas.territorySummaryList);
            }).error(function(datas) {
     
            
            });
    	
    }
    
    $scope.regionToregionsummarySearch = function() {
    	
    	
    
			//$scope.getRegionToRegionSummaryList =[];
	    	 
	    	 $scope.RegtoRegReportEmpty(); 
			
	    	$http.post('app/territorySales/getRegionToRegionSummaryReport',$scope.territory).success(function(res) {
	        
	            
	            if(res.territorySummaryList.length == 0){
		        	
		        	 logger.logError("Data not found.");
		        }
		        else{
		        	
		        	 $scope.getRegionToRegionSummaryList = res.territorySummaryList;
		    	        	
		        }
	            
	            for(let i=0;i<$scope.getRegionToRegionSummaryList.length;i++){
	            	
	            	 $scope.totalRegtoRegSumNAOd20  += parseInt($scope.getRegionToRegionSummaryList[i].naod20);
	            	$scope.totalRegtoRegSumNAOd40h  += parseInt($scope.getRegionToRegionSummaryList[i].naod40h);
	            	$scope.totalRegtoRegSumNAOr40h  += parseInt($scope.getRegionToRegionSummaryList[i].naor40h);
	            	$scope.totalRegtoRegSumNAOtues  += parseInt($scope.getRegionToRegionSummaryList[i].naotues);
	            	
	            	$scope.totalRegtoRegSumNArd20   += parseFloat($scope.getRegionToRegionSummaryList[i].nard20) ;
	            	$scope.totalRegtoRegSumNArd40h  += parseFloat($scope.getRegionToRegionSummaryList[i].nard40h) ;
	            	$scope.totalRegtoRegSumNArr40h  += parseFloat($scope.getRegionToRegionSummaryList[i].narr40h) ;
	            	$scope.totalRegtoRegSumNArusd   += parseFloat($scope.getRegionToRegionSummaryList[i].narusd) ;
	            	
	            	
	            	$scope.totalRegtoRegSumSEAOd20  += parseInt($scope.getRegionToRegionSummaryList[i].seaod20);
	            	$scope.totalRegtoRegSumSEAOd40h  += parseInt($scope.getRegionToRegionSummaryList[i].seaod40h);
	            	$scope.totalRegtoRegSumSEAOr40h  += parseInt($scope.getRegionToRegionSummaryList[i].seaor40h);
	            	$scope.totalRegtoRegSumSEAOtues  += parseInt($scope.getRegionToRegionSummaryList[i].seaotues);
	            	
	            	$scope.totalRegtoRegSumSEArd20   += parseFloat($scope.getRegionToRegionSummaryList[i].seard20) ;
	            	$scope.totalRegtoRegSumSEArd40h  += parseFloat($scope.getRegionToRegionSummaryList[i].seard40h) ;
	            	$scope.totalRegtoRegSumSEArr40h  += parseFloat($scope.getRegionToRegionSummaryList[i].searr40h) ;
	            	$scope.totalRegtoRegSumSEArusd   += parseFloat($scope.getRegionToRegionSummaryList[i].searusd) ;
	            	
	            	
	         	$scope.totalRegtoRegSumSAOd20  += parseInt($scope.getRegionToRegionSummaryList[i].saod20);
	            	$scope.totalRegtoRegSumSAOd40h  += parseInt($scope.getRegionToRegionSummaryList[i].saod40h);
	            	$scope.totalRegtoRegSumSAOr40h  += parseInt($scope.getRegionToRegionSummaryList[i].saor40h);
	            	$scope.totalRegtoRegSumSAOtues  += parseInt($scope.getRegionToRegionSummaryList[i].saotues);
	            	
	            	$scope.totalRegtoRegSumSArd20   += parseFloat($scope.getRegionToRegionSummaryList[i].sard20) ;
	            	$scope.totalRegtoRegSumSArd40h  += parseFloat($scope.getRegionToRegionSummaryList[i].sard40h) ;
	            	$scope.totalRegtoRegSumSArr40h  += parseFloat($scope.getRegionToRegionSummaryList[i].sarr40h) ;
	            	$scope.totalRegtoRegSumSArusd   += parseFloat($scope.getRegionToRegionSummaryList[i].sarusd) ;
	            	
	            	
	            	$scope.totalRegtoRegSumMEOd20  += parseInt($scope.getRegionToRegionSummaryList[i].meod20);
	            	$scope.totalRegtoRegSumMEOd40h  += parseInt($scope.getRegionToRegionSummaryList[i].meod40h);
	            	$scope.totalRegtoRegSumMEOr40h  += parseInt($scope.getRegionToRegionSummaryList[i].meor40h);
	            	$scope.totalRegtoRegSumMEOtues  += parseInt($scope.getRegionToRegionSummaryList[i].meotues);
	            	
	            	$scope.totalRegtoRegSumMErd20   += parseFloat($scope.getRegionToRegionSummaryList[i].merd20) ;
	            	$scope.totalRegtoRegSumMErd40h  += parseFloat($scope.getRegionToRegionSummaryList[i].merd40h) ;
	            	$scope.totalRegtoRegSumMErr40h  += parseFloat($scope.getRegionToRegionSummaryList[i].merr40h) ;
	            	$scope.totalRegtoRegSumMErusd   += parseFloat($scope.getRegionToRegionSummaryList[i].merusd) ;
	            	
	         	$scope.totalRegtoRegSumRSOd20  += parseInt($scope.getRegionToRegionSummaryList[i].rsod20);
	            	$scope.totalRegtoRegSumRSOd40h  += parseInt($scope.getRegionToRegionSummaryList[i].rsod40h);
	            	$scope.totalRegtoRegSumRSOr40h  += parseInt($scope.getRegionToRegionSummaryList[i].rsor40h);
	            	$scope.totalRegtoRegSumRSOtues  += parseInt($scope.getRegionToRegionSummaryList[i].rsotues);
	            	
	            	$scope.totalRegtoRegSumRSrd20   += parseFloat($scope.getRegionToRegionSummaryList[i].rsrd20) ;
	            	$scope.totalRegtoRegSumRSrd40h  += parseFloat($scope.getRegionToRegionSummaryList[i].rsrd40h) ;
	            	$scope.totalRegtoRegSumRSrr40h  += parseFloat($scope.getRegionToRegionSummaryList[i].rsrr40h) ;
	            	$scope.totalRegtoRegSumRSrusd   += parseFloat($scope.getRegionToRegionSummaryList[i].rsrusd) ;
	            	
	            	$scope.totalRegtoRegSumEAOd20  += parseInt($scope.getRegionToRegionSummaryList[i].eaod20);
	            	$scope.totalRegtoRegSumEAOd40h  += parseInt($scope.getRegionToRegionSummaryList[i].eaod40h);
	            	$scope.totalRegtoRegSumEAOr40h  += parseInt($scope.getRegionToRegionSummaryList[i].eaor40h);
	            	$scope.totalRegtoRegSumEAOtues  += parseInt($scope.getRegionToRegionSummaryList[i].eaotues);
	            	
	            	$scope.totalRegtoRegSumEArd20   += parseFloat($scope.getRegionToRegionSummaryList[i].eard20) ;
	            	$scope.totalRegtoRegSumEArd40h  += parseFloat($scope.getRegionToRegionSummaryList[i].eard40h) ;
	            	$scope.totalRegtoRegSumEArr40h  += parseFloat($scope.getRegionToRegionSummaryList[i].earr40h) ;
	            	$scope.totalRegtoRegSumEArusd   += parseFloat($scope.getRegionToRegionSummaryList[i].earusd) ;
	            	
	            	$scope.totalRegtoRegSumMEDOd20  += parseInt($scope.getRegionToRegionSummaryList[i].medod20);
	              	$scope.totalRegtoRegSumMEDOd40h  += parseInt($scope.getRegionToRegionSummaryList[i].medod40h);
	              	$scope.totalRegtoRegSumMEDOr40h  += parseInt($scope.getRegionToRegionSummaryList[i].medor40h);
	              	$scope.totalRegtoRegSumMEDOtues  += parseInt($scope.getRegionToRegionSummaryList[i].medotues);
	              	
	              	$scope.totalRegtoRegSumMEDrd20   += parseFloat($scope.getRegionToRegionSummaryList[i].medrd20) ;
	              	$scope.totalRegtoRegSumMEDrd40h  += parseFloat($scope.getRegionToRegionSummaryList[i].medrd40h) ;
	              	$scope.totalRegtoRegSumMEDrr40h  += parseFloat($scope.getRegionToRegionSummaryList[i].medrr40h) ;
	              	$scope.totalRegtoRegSumMEDrusd   += parseFloat($scope.getRegionToRegionSummaryList[i].medrusd) ;
	            	
	              	$scope.totalRegtoRegSumTLOd20  += parseInt($scope.getRegionToRegionSummaryList[i].totlod20);
	            	$scope.totalRegtoRegSumTLOd40h  += parseInt($scope.getRegionToRegionSummaryList[i].totlod40h)
	            	$scope.totalRegtoRegSumTLOr40h  += parseInt($scope.getRegionToRegionSummaryList[i].totlor40h)
	            	$scope.totalRegtoRegSumTLOtues  += parseInt($scope.getRegionToRegionSummaryList[i].totlotues)
	            	
	            	$scope.totalRegtoRegSumTLrd20   += parseFloat($scope.getRegionToRegionSummaryList[i].totlrd20) ;
	            	$scope.totalRegtoRegSumTLrd40h  += parseFloat($scope.getRegionToRegionSummaryList[i].totlrd40h) ;
	            	$scope.totalRegtoRegSumTLrr40h  += parseFloat($scope.getRegionToRegionSummaryList[i].totlrr40h) ;
	            	$scope.totalRegtoRegSumTLrusd   += parseFloat($scope.getRegionToRegionSummaryList[i].totlrusd)  ;

	            	 } 
	            
	            
	            $scope.totalRegtoRegSumNArd20 = $scope.totalRegtoRegSumNArd20.toFixed(3);
	            $scope.totalRegtoRegSumNArd40h = $scope.totalRegtoRegSumNArd40h.toFixed(3);
	            $scope.totalRegtoRegSumNArr40h = $scope.totalRegtoRegSumNArr40h.toFixed(3);
	            $scope.totalRegtoRegSumNArusd = $scope.totalRegtoRegSumNArusd.toFixed(3);
	            
	            $scope.totalRegtoRegSumSEArd20 = $scope.totalRegtoRegSumSEArd20.toFixed(3);
	            $scope.totalRegtoRegSumSEArd40h = $scope.totalRegtoRegSumSEArd40h.toFixed(3);
	            $scope.totalRegtoRegSumSEArr40h = $scope.totalRegtoRegSumSEArr40h.toFixed(3);
	            $scope.totalRegtoRegSumSEArusd = $scope.totalRegtoRegSumSEArusd.toFixed(3);
	            
	            $scope.totalRegtoRegSumSArd20 = $scope.totalRegtoRegSumSArd20.toFixed(3);
	            $scope.totalRegtoRegSumSArd40h = $scope.totalRegtoRegSumSArd40h.toFixed(3);
	            $scope.totalRegtoRegSumSArr40h = $scope.totalRegtoRegSumSArr40h.toFixed(3);
	            $scope.totalRegtoRegSumSArusd = $scope.totalRegtoRegSumSArusd.toFixed(3);
	            
	            $scope.totalRegtoRegSumMErd20 =  $scope.totalRegtoRegSumMErd20.toFixed(3);
	            $scope.totalRegtoRegSumMErd40h = $scope.totalRegtoRegSumMErd40h.toFixed(3);
	            $scope.totalRegtoRegSumMErr40h = $scope.totalRegtoRegSumMErr40h.toFixed(3)
	            $scope.totalRegtoRegSumMErusd =  $scope.totalRegtoRegSumMErusd.toFixed(3);
	             
	            $scope.totalRegtoRegSumRSrd20 = $scope.totalRegtoRegSumRSrd20.toFixed(3);
	            $scope.totalRegtoRegSumRSrd40h = $scope.totalRegtoRegSumRSrd40h.toFixed(3);
	            $scope.totalRegtoRegSumRSrr40h = $scope.totalRegtoRegSumRSrr40h.toFixed(3);
	            $scope.totalRegtoRegSumRSrusd = $scope.totalRegtoRegSumRSrusd.toFixed(3);
	            
	            $scope.totalRegtoRegSumEArd20 =  $scope.totalRegtoRegSumEArd20.toFixed(3);
	            $scope.totalRegtoRegSumEArd40h = $scope.totalRegtoRegSumEArd40h.toFixed(3);
	            $scope.totalRegtoRegSumEArr40h = $scope.totalRegtoRegSumEArr40h.toFixed(3);
	            $scope.totalRegtoRegSumEArusd = $scope.totalRegtoRegSumEArusd.toFixed(3);	            
	         
	            $scope.totalRegtoRegSumMEDrd20 = $scope.totalRegtoRegSumMEDrd20.toFixed(3);
	            $scope.totalRegtoRegSumMEDrd40h = $scope.totalRegtoRegSumMEDrd40h.toFixed(3);
	            $scope.totalRegtoRegSumMEDrr40h = $scope.totalRegtoRegSumMEDrr40h.toFixed(3);
	            $scope.totalRegtoRegSumMEDrusd = $scope.totalRegtoRegSumMEDrusd.toFixed(3);
	            
	            $scope.totalRegtoRegSumTLrd20 = $scope.totalRegtoRegSumTLrd20.toFixed(3);
	            $scope.totalRegtoRegSumTLrd40h = $scope.totalRegtoRegSumTLrd40h.toFixed(3);
	            $scope.totalRegtoRegSumTLrr40h = $scope.totalRegtoRegSumTLrr40h.toFixed(3);
	            $scope.totalRegtoRegSumTLrusd =  $scope.totalRegtoRegSumTLrusd.toFixed(3);
	           // console.log(datas.territorySummaryList);
	            }).error(function(datas) {
	        }); 
		
    	 
		 
		 
	 }
    
    
   //RegionToRegionSummary
    
    
    
    // Country
    
    
   /* $http.get('app/commonUtility/getCountryList').success(function(datas) {
        $scope.getcountryList = datas;
        }).error(function(datas) {
    });
    
    */
    
	        
	        $scope.$watch('territory.region',function(newValue, oldValue) {
						if (newValue != ''&& newValue != undefined) {
							
							if($scope.territory.propertyCode !='CC'){
								$http.get('app/territory/countryList?region='+ newValue).success(
										function(datas) {
											$scope.regionval = newValue;
											$scope.countryList = datas;

										})	
							}
							
							$http.get('app/territorySales/territoryList?region='+ newValue).success(
							function(datas) {
								$scope.territoryList = datas;
							})
						} 
					});
					
					
	        
	        $scope.$watch('territory.country',function(newValue, oldValue) {
				if (newValue != ''&& newValue != undefined) {
					
					$http.get('app/territory/territoryList?country='+ newValue).success(
							function(datas) {
								$scope.territoryList = datas;

							})
				} 
			});
	        
	       
	        
	        $scope.$watch('territory.regionTs1',function(newValue, oldValue) {
				if (newValue != ''&& newValue != undefined) {
					if($scope.territory.propertyCode !='CC'){
					$http.get('app/territory/countryList?region='+ newValue).success(
							function(datas) {
								$scope.regionval = newValue;
								$scope.countryList = datas;

							})
					}
					$http.get( 'app/territorySales/territoryList?region='+ newValue).success(
					function(datas) {
						$scope.territoryList = datas;
					})
				} 
			});
	        
	        $scope.$watch('territory.countryTs1',function(newValue, oldValue) {
				if (newValue != ''&& newValue != undefined) {
					
					$http.get('app/territory/territoryList?country='+ newValue).success(
							function(datas) {
								$scope.territoryList = datas;

							})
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
	           
	           $scope.territory.userId= $scope.empId;  
	            
	        $scope.search = function(territory) {
	        	
	        	  $http.post('app/territory/listTerritoryUsers', $scope.territory).success(function(response) {
	 					
	 					if(response.success){
	 						
	 						$scope.territory.regionNew=response.userInfoBean.region;
	 						$scope.propertyCode=response.propertycode;
	 						$scope.territory.propertyCode=response.propertycode;
	 						
	 						if(response.propertycode=='TC'){
	 							 $scope.TCFlag=true;
	 							$scope.territory.region=response.userInfoBean.region;
	 							$scope.territory.country=response.userInfoBean.country;
	 	 						//$scope.territory.location=response.userInfoBean.location;
	 	 						$scope.territory.territoryCode=response.userInfoBean.territoryCode;
	 	 						 $scope.polList =response.portList;
	 						}
	 						else if(response.propertycode=='LC'){
								 $scope.LCFlag=true;
								 $scope.territory.region=response.userInfoBean.region;
								$scope.territory.country=response.userInfoBean.country;
		 						//$scope.territory.location=response.userInfoBean.location;
		 						//$scope.territory.territoryCode=response.userInfoBean.territoryCode;
								 $scope.polList =response.portList;
							}
	 						else if (response.propertycode=='CC'){
	 							
								 $scope.CCFlag=true;
								 $scope.territory.region=response.userInfoBean.region;
								$scope.territory.country=response.userInfoBean.country;
		 						//$scope.territory.location=response.userInfoBean.location;
		 						//$scope.territory.territoryCode=response.userInfoBean.territoryCode;
								
								$http.post('app/territory/countryListProperty', $scope.territory).success(function(response) {
									
									if(response.success==true){
										
										$scope.countryList = response.conPropList;
									}
								
								});
								

								
							}
	 						else if (response.propertycode=='AC'){
	 							
								 $scope.ACFlag=true;
								 $scope.territory.region=response.userInfoBean.region;
								$scope.territory.country=response.userInfoBean.country;
								$scope.territory.agentCode=response.userInfoBean.agentCode;
								
								
							}
	 						

	 						else if(response.propertycode=='RC'){
	 							
	 							 $scope.RCFlag=true;
	 							  							 
	 								$http.post('app/territory/regList', $scope.territory).success(function(response) {
	 									
	 									if(response.success==true){
	 										
	 									 	//dd
	 										   		$scope.regionlist =  response.regPropList;
	 										   	}
	 									
	 							})
	 						}
	 						
	 						$http.post('app/territorySales/list', $scope.territory).success(function(response) {
	 							if (response.list.length>0) {
	 							//	logger.log(response);
	 								$scope.rowCollection = response.list;
	 							} else {
	 								$scope.rowCollection =[];
	 								 logger.logError("Data not found.");
	 							}
	 						});
	 					}
	 					
	 				});
		        
            };
            
          $scope.search(); 
            
            $scope.sumTeus = function(territory){
				territory.itemTotal = parseFloat(territory.naTeus) + parseFloat(territory.saTeus) + parseFloat(territory.seaTeus) + parseFloat(territory.eaTeus)+ parseFloat(territory.meTeus);
			}
			
			 $scope.sumRev = function(territory){
				territory.itemTotalRev = parseFloat(territory.naRev) + parseFloat(territory.saRev) + parseFloat(territory.seaRev) + parseFloat(territory.eaRev)+ parseFloat(territory.meRev);
			}
			 
			 
			
			 
			 
            
            $scope.summarySearch = function(territory) {
	        	$scope.rowCollection1 = [];
 							        
	        	$http.post('app/territorySales/summaryList', $scope.territory).success(function(response) {
					if (response.summaryList.length>0) {
						$scope.rowCollection1 = response.summaryList;
					} else {
						$scope.rowCollection1 =[];
						 logger.logError("Data not found.");
					}
				});
            };
            
    
            
            //Reset
            $scope.reset =  function (){
            	 $scope.territory.region="";
            	 $scope.territory.toRegion="";
            	 $scope.territory.country="";
            	 $scope.territory.territoryCode="";
            	  $scope.territory.year="";
            	 $scope.territory.monthy= [];
            	 $scope.territory.month= ""

            	 $scope.countryList = [];
            	 $scope.territoryList = [];
            	  $scope.tocountryList = [];
                 
            }
            
            
            
            
    $scope.exportExcelmain = function(){
	
    //	var msg = $scope.checkValidation();
	//if (!$scope.checkundefined(msg)) {
	//	logger.logError(msg);
	//}else{
         $http.post('app/territorySales/ExportExcel', $scope.territory).success(function(response) {
             if(response) {
                 
                 $("#customerProfile").bind('click', function() {
                 });
                 $('#customerProfile').simulateClick('click');
                 logger.logSuccess("Exported successfully!");
             }else{
                 logger.logError("Failed to export");
             }
             
         }).error(function(response) {
             logger.logError("Error Please Try Again");
         });
 //}
    }
    
    
    ///////////////// Country Territory Summary export Excel
    
$scope.CountryTerritorySummaryexportExcel = function(){
    	
//    	var msg = $scope.checkValidation();
//    if (!$scope.checkundefined(msg)) {
//    	logger.logError(msg);
//    }else{
         $http.post('app/territorySales/CountryTerritorySummaryexportExcel', $scope.territory).success(function(response) {
             if(response) {
                 console.log(response);
                 $("#CountryProfile").bind('click', function() {
                 });
                 $('#CountryProfile').simulateClick('click');
                 logger.logSuccess("Exported successfully!");
             }else{
                 logger.logError("Failed to export");
             }
             
         }).error(function(response) {
             logger.logError("Error Please Try Again");
         });
      //}
    }
    
    
/////////////////// Location Summary Export excel

    $scope.LocationSummaryexportExcel = function(){
    	
//    	var msg = $scope.checkValidation();
//    if (!$scope.checkundefined(msg)) {
//    	logger.logError(msg);
//    }else{
         $http.post('app/territorySales/LocationSummaryexportExcel', $scope.territory).success(function(response) {
             if(response) {
                 console.log(response);
                 $("#LocationProfile").bind('click', function() {
                 });
                 $('#LocationProfile').simulateClick('click');
                 logger.logSuccess("Exported successfully!");
             }else{
                 logger.logError("Failed to export");
             }
             
         }).error(function(response) {
             logger.logError("Error Please Try Again");
         });
      //}
    }

    
/////////////////// Location Summary - II Export excel

    $scope.LocationSummaryexportExcel2 = function(){
    	

         $http.post('app/territorySales/LocationSummaryexportExcel2', $scope.territory).success(function(response) {
             if(response) {
                 console.log(response);
                 $("#LocationProfile1").bind('click', function() {
                 });
                 $('#LocationProfile1').simulateClick('click');
                 logger.logSuccess("Exported successfully!");
             }else{
                 logger.logError("Failed to export");
             }
             
         }).error(function(response) {
             logger.logError("Error Please Try Again");
         });
     
    }  
    
    
    
    
    
    ///////// country to region export excel 
    
$scope.CountryToRegionSummaryexportExcel = function(){
    	
//    	var msg = $scope.checkValidation();
//    if (!$scope.checkundefined(msg)) {
//    	logger.logError(msg);
//    }else{
         $http.post('app/territorySales/CountryToRegionSummaryexportExcel', $scope.territory).success(function(response) {
             if(response) {
                 console.log(response);
                 $("#CountryToRegionProfile").bind('click', function() {
                 });
                 $('#CountryToRegionProfile').simulateClick('click');
                 logger.logSuccess("Exported successfully!");
             }else{
                 logger.logError("Failed to export");
             }
             
         }).error(function(response) {
             logger.logError("Error Please Try Again");
         });
      //}
    }


     ///// Region To Region export excel

$scope.RegionToRegionexportExcel = function(){
	
//	var msg = $scope.checkValidation();
//if (!$scope.checkundefined(msg)) {
//	logger.logError(msg);
//}else{
     $http.post('app/territorySales/RegionToRegionexportExcel', $scope.territory).success(function(response) {
         if(response) {
             console.log(response);
             $("#RegionToRegioneProfile").bind('click', function() {
             });
             $('#RegionToRegioneProfile').simulateClick('click');
             logger.logSuccess("Exported successfully!");
         }else{
             logger.logError("Failed to export");
         }
         
     }).error(function(response) {
         logger.logError("Error Please Try Again");
     });
  //}
}

/// FOR TERRITORY SUMMARY -I EXCEL EXPORT

$scope.TerritorySummexportExcelNew = function(){
	
	

     $http.post('app/territorySales/TerritorySummaryexportExcelNew', $scope.territory).success(function(response) {
         if(response) {
             console.log(response);
             $("#summaryProfile").bind('click', function() {
             });
             $('#summaryProfile').simulateClick('click');
             logger.logSuccess("Exported successfully!");
         }else{
             logger.logError("Failed to export");
         }
         
     }).error(function(response) {
         logger.logError("Error Please Try Again");
     });
}
    
    
    
    $scope.TerritorySummaryexportExcel = function(){
//    	var msg = $scope.checkValidation();
//	if (!$scope.checkundefined(msg)) {
//		logger.logError(msg);
//	}else{
         $http.post('app/territorySales/TerritorySummaryexportExcel', $scope.territory).success(function(response) {
             if(response) {
                 console.log(response);
                 $("#customerProfile").bind('click', function() {
                 });
                 $('#customerProfile').simulateClick('click');
                 logger.logSuccess("Exported successfully!");
             }else{
                 logger.logError("Failed to export");
             }
             
         }).error(function(response) {
             logger.logError("Error Please Try Again");
         });
 }
    //}
    
    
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
            
            
            
            

 
 $scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined'
				|| value == null || value == 'null'
				|| value == '') {
			invalid = true;
		}
		return invalid;
		

	}
            $scope.changecolor = function(id) {
		$('#' + id + ' .selectivityId').find('input').css(
				"border-color", "red");
		;

	}
	$scope.clearcolor = function(id) {
		$('#' + id + ' .selectivityId').find('input').css(
				"border-color", "#e8dddd");
		;

	} 
            
         // changesalesperson 
            
            $scope.changesalesperson = function (territoryCode,salesperson){
         	  
            	// $state.go('app.crm.territory.territorychange',{salesperson:salesperson,territoryCode:territoryCode});
         	   
            	    	$location.url('master/territory/change?territoryCode='+territoryCode +'&salesperson=' + salesperson );    
            }
	    
	});



   


    
    
    
