app.controller('territorysalesAddCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog,
        utilsService,$state,sharedProperties,$window,$stateParams,toaster,validationService,$timeout,DataSharingService ) {

	$scope.localDtl=[];
    $scope.isEdit = false;
	$scope.teusRev =0;
    $scope.salesplan = {
    		            tsCode:'',
			    		region:'',
			    		polregion:'',
			    		toRegion : '',
						country : '',
						period : '',
						year:'',
						month : '',
						conttype:'',
						revenue:'',
						created_by: '',
			            created_date : '',
			            modified_by: '',
			            modified_date: '',
				        localDtl : [],
				        territoryCode : '',
				        monthval : '',
				        yearval : '',
				        outLookMap : [],
				        podCodeList1 : [],
				        agentCode:'',
				        formCode:'F65427',
				        userId:'',
				        propertyCode:'',
				        podList1:[],
		    		}	

		$scope.tempLocalDtl = {
    		
	     	select : false,
	     	rev :'',
	     	teus :'',
	     	customer : '',
	     	customerName : '',
	     	ratings : [],
	     	rev1:'',
	     	teus1:''
	     	
		
		}	
    
    
	//console.log("Atcuals"+$scope.salesplan)
  
    
    $scope.empId = $('#empId').val();
    $scope.salesplan.userId=$scope.empId ;
    

    
    $http.post('app/territory/listTerritoryUsers', $scope.salesplan).success(function(response) {
 		
 		if(response.success){
 			
 			$scope.salesplan.region=response.userInfoBean.region;
 			$scope.propertyCode=response.propertycode;
 			$scope.salesplan.propertyCode=response.propertycode;
 			$scope.regionval = response.userInfoBean.region;
 			if(response.propertycode=='TC'){
 				 $scope.TCFlag=true;
 				
 				$scope.salesplan.country=response.userInfoBean.country;
 				$scope.salesplan.polregion=response.userInfoBean.location;
 				$scope.salesplan.territoryCode=response.userInfoBean.territoryCode;
 				$scope.polList=response.portList;
 			}
 			else if(response.propertycode=='LC'){
 				 $scope.LCFlag=true;
 					
 				 $scope.salesplan.country=response.userInfoBean.country;
 				// $scope.salesplan.polregion=response.userInfoBean.location;
 				 //$scope.plancalen.proTerritoryCode=response.userInfoBean.territoryCode;
 				$scope.polList=response.portList;
 			}
 			else if (response.propertycode=='CC'){
				
				 $scope.CCFlag=true;
				
				$scope.salesplan.country=response.userInfoBean.country;
				//$scope.territory.location=response.userInfoBean.location;
				//$scope.territory.territoryCode=response.userInfoBean.territoryCode;
				
				$http.post($stateParams.tenantid+'/app/territory/countryListProperty', $scope.salesplan).success(function(response) {
					
					if(response.success==true){
						
						$scope.countryList = response.conPropList;
						
						//$scope.countryListCC
					}
				
				});
				

				
			}
 			else if (response.propertycode=='AC'){
 					
 				 $scope.ACFlag=true;
 				
 				$scope.salesplan.country=response.userInfoBean.country;
 				$scope.salesplan.agentCode=response.userInfoBean.agentCode;
 				
 				$http.post($stateParams.tenantid+'/app/territory/agentLocList', $scope.salesplan).success(function(response) {
 				
 				if(response.success==true){
 				
 					$scope.agentPortList = response.agentLocList;
 				}
 					
 				})
 				
 				
 			}
 			
 			else if(response.propertycode=='RC'){
					
				 $scope.RCFlag=true;
				  							 
					$http.post($stateParams.tenantid+'/app/territory/regList', $scope.salesplan).success(function(response) {
						
						if(response.success==true){
							
						 	
							   		$scope.regionlist =  response.regPropList;
							   	}
						
				})
			}
 			
 		
 		}
 		
 	});
    


   $scope.addCredRow = function(customerCode,custNa) {
	   var tmp=angular.copy($scope.tempLocalDtl);	  
	   tmp.ratings = $scope.range1(customerCode);
	   if(customerCode != null && customerCode != ""){
			tmp.customer = customerCode;
			tmp.customerName = custNa;
		}
	   $scope.salesplan.localDtl.push(angular.copy(tmp));
	  // console.log($scope.salesplan.localDtl);
}
   
$scope.removeCredRow =function(){
	ngDialog.openConfirm().then(function() {
		var tmpDelList = [];
		for(var i=$scope.salesplan.localDtl.length-1;i>=0;i--){
			if($scope.salesplan.localDtl[i].select==true){
				tmpDelList.push($scope.salesplan.localDtl[i]);
				$scope.salesplan.localDtl.splice(i, 1);
			}
		}
	})
}




$scope.cityList=[];

    $scope.regionList=[
                       {
                           id : 'Far East',
                           text : 'Far East'
                       }, {
                           id : 'South East Asia',
                           text : 'South East Asia'
                       }, {
                           id : 'Subcontinent',
                           text : 'Subcontinent'
                       }, {
                           id : 'Persian Gulf',
                           text : 'Persian Gulf'
                       }
                       , {
                           id : 'Red Sea',
                           text : 'Red Sea'
                       }]
    $scope.periodList=[
                     {
                         id : 'Q1',
                         text : 'Q1'
                     }, {
                         id : 'Q2',
                         text : 'Q2'
                     }, {
                         id : 'Q3',
                         text : 'Q3'
                     }
                     ]
    $scope.yearList=[
                       {
                          id : '2020',
                          text : '2020'
                      }, {
                          id : '2021',
                          text : '2021'
                      
                      }, {
                          id : '2022',
                          text : '2022'
                      
                      },{
                          id : '2023',
                          text : '2023'
                      
                      },{
                          id : '2024',
                          text : '2024'
                      
                      }]
                    
                    
    $scope.monthList = [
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
    
    
    $scope.currentYear=new Date().getFullYear();
	$scope.salesplan.year = $scope.currentYear.toString();
    

	 $scope.$watch('salesplan.region',function(newValue, oldValue) {
						if (newValue != ''&& newValue != undefined) {
							$http.get('app/territory/countryList?region='+ newValue).success(
									function(datas) {
										$scope.regionval = newValue;
										$scope.countryList = datas;
                                         if(!$scope.isEdit && $scope.propertyCode=='RC'){
			                                 $scope.polList=[];
			                                 $scope.territoryList=[];	
			                             }
									})
							} 
					});
					
					
					
			$scope.$watch('salesplan.country',function(newValue, oldValue) {
				if (newValue != ''&& newValue != undefined) {
					
					
					$http.get('app/territory/portListRegBased?region='+$scope.salesplan.region +'&country='+newValue).success(function(datas) {
						
						if($scope.propertyCode!='TC'&&$scope.propertyCode!='LC'){
						$scope.polList = datas.portList;
						}
						if(!$scope.isEdit && ($scope.propertyCode=='CC' || $scope.propertyCode=='RC')){
			                         $scope.territoryList=[];	
			                    }
							})
					
				
					
				/*	$http.get($stateParams.tenantid+ '/app/territory/territoryList?country='+ newValue).success(
							function(datas) {
								$scope.territoryList = datas;
							})*/
													
				} 
			});
			
			
			$scope.$watch('salesplan.polregion',function(newValue, oldValue) {
				console.log("WATCH TRIGGERED: ", newValue, oldValue);
				
					console.log("WATCH TRIGGERED: ", newValue, oldValue);
				 // if($scope.salesplan.polregion=="THLCH"){
					 $http.get('app/territory/territoryList?country='+ $scope.salesplan.country).success(
						function(datas) {
							$scope.regionval = newValue;
						 $scope.territoryList = datas;
						})
				/*	}else{
						
					  $http.get('app/territory/territoryListNew?polregion='+ $scope.salesplan.polregion).success(
						function(datas) {
							$scope.regionval = newValue;
						 $scope.territoryList = datas;
						})	
					}*/
													
				
			});
					  
			
	   $scope.varianceTotal=function() {
		   
		   $scope.totalvarD20=0;
		   $scope.totalvarD40=0;
		   $scope.totalvarr40=0;
		   $scope.totalVar=0;
		   
		   $scope.totalOutLookD20=0;
		   $scope.totalOutLookD40=0;
		   $scope.totalOutLookr40=0;
		   $scope.totalOutLook=0;

		   $scope.totalvarD20= parseInt(getNum($scope.varianceListCol[0].vard20)) - parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].d20teus)) ;
	       $scope.totalvarD40 =parseInt(getNum($scope.varianceListCol[0].vard40)) - parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].d40teus)) ;
	       $scope.totalvarr40 = parseInt(getNum($scope.varianceListCol[0].varr40)) - parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].r40teus));
	       $scope.totalVar=parseInt(getNum($scope.varianceListCol[0].vartotteus)) - parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].totteus)) ;
	     
	       $scope.totalOutLookD20=parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].d20teus));
		   $scope.totalOutLookD40=parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].d40teus));
		   $scope.totalOutLookr40=parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].r40teus));
		   $scope.totalOutLook=parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].totteus));
		   
	    // console.log($scope.varianceListCol[0].vard20)
	    }
	    
	      $scope.CostvarianceTotal=function() {
		   
		   $scope.totalvarD20=0;
		   $scope.totalvarD40=0;
		   $scope.totalvarr40=0;
		   $scope.totalVar=0;
		   
		   $scope.totalOutLookD20=0;
		   $scope.totalOutLookD40=0;
		   $scope.totalOutLookr40=0;
		   $scope.totalOutLook=0;

	     	 $scope.totalvarD20= parseInt(getNum($scope.varianceListCol[0].vard20)) - parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].costd20)) ;
	       $scope.totalvarD40 =parseInt(getNum($scope.varianceListCol[0].vard40)) - parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].costd40)) ;
	       $scope.totalvarr40 = parseInt(getNum($scope.varianceListCol[0].varr40)) - parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].costr40));
	       $scope.totalVar=parseInt(getNum($scope.varianceListCol[0].vartotteus)) - parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].costtotrev)) ;
	        
		    $scope.totalOutLookD20=parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].costd20));
		   $scope.totalOutLookD40=parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].costd40));
		   $scope.totalOutLookr40=parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].costr40));
		   $scope.totalOutLook=parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].costtotrev));
		   
	    // console.log($scope.varianceListCol[0].vard20)
	    }
	   
	     function getNum(val) {


		if (isNaN(val) || val == "" || val == null || val == undefined) {
			return 0;
		}
		return val;
	}  
					  
					  ///territory code from pol
					  
					/*  $scope.$watch('salesplan.polregion',function(newValue, oldValue) {
							if (newValue != ''&& newValue != undefined) {
								
							if(!$scope.isEdit){
								$scope.salesplan.territoryCode = "";
								$scope.outLookMap = [];
								$scope.podCodeList1=[];
								
								$http.get($stateParams.tenantid+ '/app/territory/territoryListNew?polregion='+ newValue).success(
										function(datas) {
											$scope.territoryList = datas;
										})
																
							} 
							}
						});*/
			
			
			
			//To Region
					
					 $scope.$watch('salesplan.toRegion',function(newValue, oldValue) {
						if (newValue != ''&& newValue != undefined) {
							$http.get($stateParams.tenantid+ '/app/territory/countryList?region='+ newValue).success(
									function(datas) {
										$scope.regionval = newValue;
										$scope.tocountryList = datas;

									})
							
						} 
					});
					
					
					 $scope.$watch('salesplan.tocountry',function(newValue, oldValue) {
				if (newValue != ''&& newValue != undefined) {
					debugger;
					$http.get($stateParams.tenantid+ '/app/territory/portListRegBased?region='+$scope.regionval +'&country='+newValue).success(function(datas) {
								$scope.podList = datas.portList;
							})
				} 
			});
			
			
			
			
                      
    $scope.regionlist =[];
    $scope.custmerList = [];
    $http.get('app/commonUtility/regionList').success(function(datas) {
    	//console.log(datas);
        $scope.regionlist = datas.regionlCommonUtilityBean;
    });

    $scope.regionlist1 =[];
    $http.get('app/commonUtility/regionList').success(function(datas) {
    	//console.log(datas);
        $scope.regionlist1 = datas.regionlCommonUtilityBean;
    });
	
    //custmerList
    
    $scope.$watch('salesplan.territoryCode', function (newValue, oldValue) {
    	
    	if (newValue != undefined) {
    		 $http.get($stateParams.tenantid+ '/app/territorySales/customerBasedOnTerri?terrCode=' + newValue).success(function(data1) {
    				$scope.custmerList = data1;
    			}); 
    		    	
    	}
    });
    
   
    	$scope.ratings = []; 
    	$scope.outLookMap = [];
    	$scope.saveflag = false;
    	$rootScope.allocationListCol=[];
	    $scope.otherRegionListCol=[];
		$scope.varianceListCol=[];
		$scope.varianceListtemp  = [];
    	
    	$scope.$watchCollection('[salesplan.toRegion,salesplan.country,salesplan.territoryCode,salesplan.month,salesplan.year,salesplan.polregion]', function(newValue, oldValue) {
				
    	/*	if ($scope.salesplan.month != 01){
    			$scope.salesplan.monthval = $scope.salesplan.month - 1;
    			$scope.salesplan.yearval = $scope.salesplan.year;
    		}else {
    			$scope.salesplan.monthval = 12;
    			$scope.salesplan.yearval = $scope.salesplan.year - 1;}*/
    		
    	
    			
				if($scope.salesplan.country!="" && $scope.salesplan.toRegion!="" && $scope.salesplan.territoryCode!="" && $scope.salesplan.month!="" && $scope.salesplan.year!="" && $scope.salesplan.polregion != "" ){
					
					 if(!$scope.isEdit){
						$http.post($stateParams.tenantid+'/app/territorySales/getTerritoryPortCodePair',$scope.salesplan).success(function(datas) {
						   
						   
					//if (datas.resMap.countRev > 0){ 
						   
						 if (datas.resMap.count > 0){
								$scope.saveflag = true;
								logger.logError("Territory Outlook already exists for the selected options!")
								$scope.outLookMap=[];
								$scope.podCodeList1=[];
								$rootScope.allocationListCol=[];
							    $scope.otherRegionListCol=[];
							    $scope.varianceListCol=[];
							    $rootScope.isUpload=true;
							    
						} else {
							
							$scope.outLookMapnew = datas.resMap.outLookMap;
							$scope.podCodeList1new = datas.resMap.podList;
							
							$rootScope.test1 = datas.resMap.outLookMap;
							$rootScope.test2 = datas.resMap.podList;
							$scope.salesplan.podList1=datas.resMap.podList;
							$scope.salesplan.outLookMapForTerritory= datas.resMap.outLookMap;
							$rootScope.isUpload=false;
							$scope.exportexcelpopup($scope, $http, ngDialog,sharedProperties, toaster, $rootScope, logger);
							
							
							 
							//console.log($scope.outLookMap)
							}
							
							/*}else{ 
							  logger.logError("Please upload Revenue for the selected POL and month..!")	
							  $scope.outLookMap=[];
							  $scope.podCodeList1=[];
							  $scope.allocationListCol=[];
							  $scope.otherRegionListCol=[];
							  $scope.varianceListCol=[];
							}*/
							
							});
						}
							
							$(".table-responsive").css("display","block");
			    	}
			    	
		});
		
    	$scope.exportexcelpopup =function($scope, $http, ngDialog,sharedProperties, toaster, $rootScope, logger) {
			
			ngDialog.open({
				scope : $scope,
				template : 'views/master/territorysales/outlookExpoConform',
				controller : 'exportpopupCtrl',

			});
		}
    	
    	$scope.cancel1 = function() {
    		ngDialog.close();
    		DataSharingService.clearData();
    		$rootScope.withoutUpload($scope, $http, ngDialog,sharedProperties, toaster, $rootScope, logger);
			
		}
    	
    	
    	
    	/*$rootScope.fetchData = function() {
    		// $timeout(function(){  
    		 var sharedData = DataSharingService.getData();
    		 
          //  DataSharingService.getData().then(function(sharedData) {
                if (sharedData.isUpload) {
                    $scope.outLookMap = sharedData.outLookMapUpload;
                    $scope.podCodeList1 = sharedData.podCodeListUpload;
                    DataSharingService.setData({ isUpload: false }); // Reset the flag
                    
                    for(var i=0; i< Object.keys($scope.outLookMap).length; i++){
        				
        				var customer = Object.keys($scope.outLookMap)[i]; 
        				
        				for( var j=0 ; j< $scope.podCodeList1.length ; j++ ){
        					
        					$scope.TotalLoadingD20(customer ,j,'d20teus')
        					$scope.TotalLoadingD20(customer ,j,'d40teus')
        					$scope.TotalLoadingD20(customer ,j,'r40teus')
        					$scope.TotalLoadingD20(customer ,j,'totteus')
        					$scope.TotalLoadingD20(customer ,j,'d20')
        					$scope.TotalLoadingD20(customer ,j,'d40')
        					$scope.TotalLoadingD20(customer ,j,'r40')
        					$scope.TotalLoadingD20(customer ,j,'totrev')
        					
        				}
        				
        				
        			}
                   
                } else {
                	DataSharingService.clearData();
                	//$rootScope.withoutUpload($scope, $http, ngDialog,sharedProperties, toaster, $rootScope, logger);
                }
           // });
                
              //  },5000);
        };

        // Call fetchData method
        $rootScope.fetchData();*/
    	
    	$rootScope.fetchData = function() {
            DataSharingService.getData().then(function(sharedData) {
                if (sharedData.isUpload) {
                    $scope.outLookMap = sharedData.outLookMapUpload;
                    $scope.podCodeList1 = sharedData.podCodeListUpload;
                    DataSharingService.setData({ isUpload: false }); 
                    
                    /*for(var i=0; i< Object.keys($scope.outLookMap).length; i++){
        				
        				var customer = Object.keys($scope.outLookMap)[i]; 
        				
        				for( var j=0 ; j< $scope.podCodeList1.length ; j++ ){
        					
        					$scope.TotalLoadingD20(customer ,j,'d20teus')
        					$scope.TotalLoadingD20(customer ,j,'d40teus')
        					$scope.TotalLoadingD20(customer ,j,'r40teus')
        					$scope.TotalLoadingD20(customer ,j,'totteus')
        					$scope.TotalLoadingD20(customer ,j,'d20')
        					$scope.TotalLoadingD20(customer ,j,'d40')
        					$scope.TotalLoadingD20(customer ,j,'r40')
        					$scope.TotalLoadingD20(customer ,j,'totrev')
        					
        				}
        				
        				
        			}*/
                } else {
                	DataSharingService.clearData();
                	//$rootScope.withoutUpload($scope, $http, ngDialog,sharedProperties, toaster, $rootScope, logger);
                }
            });
        };

        // Call fetchData method
       // $rootScope.fetchData();
    	
    	//newchange
    
    	$rootScope.withoutUpload= function($scope, $http, ngDialog,sharedProperties, toaster, $rootScope, logger) {

			$scope.saveflag = false;		
			$scope.outLookMap =$scope.outLookMapnew;
			$scope.podCodeList1 = $scope.podCodeList1new;
		if(Object.keys($scope.outLookMap).length>0){
		   $http.post($stateParams.tenantid+'/app/territorySales/getterritoryList',$scope.salesplan).success(function(datas) {
   
			   $rootScope.allocationListCol = datas.outLookMapAllocation;
              $scope.otherRegionListCol=datas.otherRegionList;
              $scope.varianceListCol=datas.varianceList;
               
           if(Object.keys($rootScope.allocationListCol).length>0) {
	           
	           if($scope.otherRegionListCol.length==0){
                  var obj = {
                     d20:0,d40:0,r40:0,teus:0
                   };
                  $scope.otherRegionListCol.push(obj);
                }
        
        
               if($scope.varianceListCol.length==0){
                 var obj = {
                   vard20:$rootScope.allocationListCol[0].d20teus,vard40:$rootScope.allocationListCol[0].d40teus,varr40:$rootScope.allocationListCol[0].r40teus,vartotteus:$rootScope.allocationListCol[0].tottues
                 };
                 $scope.varianceListCol.push(obj);
                }
            } 
           
            $scope.totalOutLookD20=0;
            $scope.totalOutLookD40=0;
            $scope.totalOutLookr40=0;
            $scope.totalOutLook=0;

           $scope.totalvarD20=parseInt(getNum($scope.varianceListCol[0].vard20));
           $scope.totalvarD40=parseInt(getNum($scope.varianceListCol[0].vard40));
           $scope.totalvarr40=parseInt(getNum($scope.varianceListCol[0].varr40));
           $scope.totalVar=parseInt(getNum($scope.varianceListCol[0].vartotteus));
        })
	}
		
		for(var i=0; i< Object.keys($scope.outLookMap).length; i++){
				
				var customer = Object.keys($scope.outLookMap)[i]; 
				
				for( var j=0 ; j< $scope.podCodeList1.length ; j++ ){
					
					$scope.TotalLoadingD20(customer ,j,'d20teus')
					$scope.TotalLoadingD20(customer ,j,'d40teus')
					$scope.TotalLoadingD20(customer ,j,'r40teus')
					$scope.TotalLoadingD20(customer ,j,'totteus')
					$scope.TotalLoadingD20(customer ,j,'d20')
					$scope.TotalLoadingD20(customer ,j,'d40')
					$scope.TotalLoadingD20(customer ,j,'r40')
					$scope.TotalLoadingD20(customer ,j,'totrev')
					
						$scope.TotalLoadingD20(customer ,j,'costd20')
					$scope.TotalLoadingD20(customer ,j,'costd40')
					$scope.TotalLoadingD20(customer ,j,'costr40')
					$scope.TotalLoadingD20(customer ,j,'costtotrev')
					
				}
				
				
			}
    	} 
    		
    	
    
    	
		$scope.TotalLoadingD20 = function(customer, index, id){
			
		
			$scope.value = 0 ;
			for(var i=0; i< $scope.podCodeList1.length - 1 ;i++){
				
				
				
				 if($scope.outLookMap[customer][i][""+id] != null){
					 
					 if ($scope.outLookMap[customer][i][""+id] == ""){
						 $scope.outLookMap[customer][i][""+id] = 0;
					 }
					 
						$scope.value += parseInt($scope.outLookMap[customer][i][""+id]) ; 
						$scope.calTotalloadingUsd(customer,'totrev',$scope.podCodeList1.length-1);
				 }
			
			//console.log($scope.value);
			
			}
			$scope.outLookMap[customer][$scope.podCodeList1.length-1][""+id] = $scope.value;
			$scope.calTotalTues(customer, $scope.podCodeList1.length-1);
			$scope.calTotalTues('Total', $scope.podCodeList1.length-1);								//v				
			//$scope.calTotalRev(customer, $scope.podCodeList1.length-1);
			$scope.calTotalloadingUsd(customer,id,$scope.podCodeList1.length-1);
			$scope.calTotalloadingUsd('Total','totrev',$scope.podCodeList1.length-1);
			$scope.calTotalD20 (id,$scope.podCodeList1.length-1);//v
			$scope.calTotalD20 (id,$scope.podCodeList1.length-1)
			$scope.calTotalD20 ('totrev',$scope.podCodeList1.length-1);
									
          
           $scope.calTotalD20 ('costtotrev',$scope.podCodeList1.length-1);
			$scope.calTotalloadingUsd('Total','costtotrev',$scope.podCodeList1.length-1);
           $scope.calCostTotal(customer, $scope.podCodeList1.length-1);
           $scope.calCostTotal('Total', $scope.podCodeList1.length-1);
		}
    	
		// replace empty string literals
		$scope.replaceEmptyLiteral = function(customer, index){
			
			$scope.outLookMap[customer][index].d20teus = parseInt($scope.outLookMap[customer][index].d20teus === null || $scope.outLookMap[customer][index].d20teus === "" ? 0 : $scope.outLookMap[customer][index].d20teus);
			$scope.outLookMap[customer][index].d40teus = parseInt($scope.outLookMap[customer][index].d40teus === null || $scope.outLookMap[customer][index].d40teus === "" ? 0 : $scope.outLookMap[customer][index].d40teus);
			$scope.outLookMap[customer][index].r40teus = parseInt($scope.outLookMap[customer][index].r40teus === null || $scope.outLookMap[customer][index].r40teus === "" ? 0 : $scope.outLookMap[customer][index].r40teus);
			
			$scope.outLookMap[customer][index].d20 = parseFloat($scope.outLookMap[customer][index].d20 === null || $scope.outLookMap[customer][index].d20  === "" ? 0 : $scope.outLookMap[customer][index].d20 ).toFixed(2);
			$scope.outLookMap[customer][index].d40 = parseFloat($scope.outLookMap[customer][index].d40  === null || $scope.outLookMap[customer][index].d40  === "" ? 0 : $scope.outLookMap[customer][index].d40 ).toFixed(2);
			$scope.outLookMap[customer][index].r40 = parseFloat($scope.outLookMap[customer][index].r40 === null || $scope.outLookMap[customer][index].r40  === "" ? 0 : $scope.outLookMap[customer][index].r40 ).toFixed(2);
}
		
		
		
		
			$scope.replaceCostEmptyLiteral = function(customer, index){
			
			
			$scope.outLookMap[customer][index].costd20 = parseInt($scope.outLookMap[customer][index].costd20 === null || $scope.outLookMap[customer][index].costd20 === "" || $scope.outLookMap[customer][index].costd20 === undefined ? 0 : $scope.outLookMap[customer][index].costd20);
			$scope.outLookMap[customer][index].costd40 = parseInt($scope.outLookMap[customer][index].costd40 === null || $scope.outLookMap[customer][index].costd40 === "" || $scope.outLookMap[customer][index].costd40 === undefined ? 0 : $scope.outLookMap[customer][index].costd40);
			$scope.outLookMap[customer][index].costr40 = parseInt($scope.outLookMap[customer][index].costr40 === null || $scope.outLookMap[customer][index].costr40 === "" || $scope.outLookMap[customer][index].costr40 === undefined ? 0 : $scope.outLookMap[customer][index].costr40);
						
			
}
    	//total teus
    
    	$scope.calTotalTues = function(customer, index){
			
    				$scope.outLookMap[customer][index].totteus = parseInt($scope.outLookMap[customer][index].d20teus === null || $scope.outLookMap[customer][index].d20teus === "" ? 0 : $scope.outLookMap[customer][index].d20teus) + 
    				parseInt($scope.outLookMap[customer][index].d40teus === null || $scope.outLookMap[customer][index].d40teus === "" ? 0 : $scope.outLookMap[customer][index].d40teus) *2 +
    				parseInt($scope.outLookMap[customer][index].r40teus === null || $scope.outLookMap[customer][index].r40teus === "" ? 0 : $scope.outLookMap[customer][index].r40teus) *2 ;
    				
    			//	$scope.calTotalD20('totteus',Object.keys($scope.outLookMap).length-1);		
    	}
    	
    	$scope.calCostTotal = function(customer, index){
					$scope.outLookMap[customer][index].costtotrev = 0;
    				$scope.outLookMap[customer][index].costtotrev = parseInt($scope.outLookMap[customer][index].costd20 === null || $scope.outLookMap[customer][index].costd20 === ""|| $scope.outLookMap[customer][index].costd20 === undefined ? 0 : $scope.outLookMap[customer][index].costd20) + 
    				parseInt($scope.outLookMap[customer][index].costd40 === null || $scope.outLookMap[customer][index].costd40 === "" || $scope.outLookMap[customer][index].costd40 === undefined? 0 : $scope.outLookMap[customer][index].costd40) *1 +
    				parseInt($scope.outLookMap[customer][index].costr40 === null || $scope.outLookMap[customer][index].costr40 === "" || $scope.outLookMap[customer][index].costr40 === undefined? 0 : $scope.outLookMap[customer][index].costr40) *1 ;
    				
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
				$scope.calTotalD20('costtotrev',index);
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
    		$scope.calCostTotal('Total',index);
    		
    		
    	}
    
    	
    	$scope.calTotalloadingUsd = function(customer,id,index){
    		
    		$scope.ual = 0;
    	
			for(i=0; i< $scope.podCodeList1.length - 1 ;i++){
				
				
				
				 if($scope.outLookMap[customer][i][""+id] != null){
					 if ($scope.outLookMap[customer][i][""+id] == ""){
						 $scope.outLookMap[customer][i][""+id] = 0;
					 }
					 
						$scope.ual += parseFloat($scope.outLookMap[customer][i][""+id]) ; 
				 }
			
			//console.log($scope.ual);
			
			}
			$scope.outLookMap[customer][$scope.podCodeList1.length-1][""+id] = $scope.ual;
				
    		
			//console.log($scope.outLookMap[customer][$scope.podCodeList1.length-1][""+id]);
    	}
    	

	$scope.containerList=[
                       {
                          id : 'DRY',
                          text : 'DRY'
                      }, {
                          id : 'REEFER',
                          text : 'REEFER'
                      
                      }, {
                          id : 'ALL',
                          text : 'ALL'
                      
                      }]   
	
	
  


//save
$scope.save = function(localForm,salesplan,outLookMap) {
	$scope.salesplan.outLookMapForTerritory = outLookMap;
	var msg = $scope.checkValidation();
	if (!$scope.checkundefined(msg)) {
		logger.logError(msg);
	}else{

       
       //console.log(salesplan);
      
        $http.post('app/territorySales/save',salesplan).success(function(data) {
            //console.log("data" + data);
            if (data.isSuccess) {
                logger.logSuccess("Saved successfully!");
                DataSharingService.clearData();
                $state.go('app.crm.territorysales.territorysalesList');
            } else {
                logger.logError("Error!!");
            }
        }).error(function(result) {
            //console.log("data" + data);
        });
	}
 
 };
 $scope.checkValidation = function() {

		var alertmsg = "<ui><h4>Please fill the required fields</h4>";
		var msg = "";
		if ($scope.checkundefined($scope.salesplan.region)) {
			msg = msg + "<li>Region Name :Field is required.</li>";
			$scope.changecolor('Region');
		} else {
			$scope.clearcolor('Region');
		}
		if ($scope.checkundefined($scope.salesplan.country)) {
			msg = msg + "<li>Country :Field is required.</li>";
			$scope.changecolor('Country');
		} else {
			$scope.clearcolor('Country');
		}
		if ($scope.checkundefined($scope.salesplan.month)) {
			msg = msg + "<li>Month :Field is required.</li>";
			$scope.changecolor('Month');
		} else {
			$scope.clearcolor('Month');
		}
		if ($scope.checkundefined($scope.salesplan.territoryCode)) {
			msg = msg + "<li>Territory Code :Field is required.</li>";
			$scope.changecolor('Territory Code');
		} else {
			$scope.clearcolor('Territory Code');
		}
		if ($scope.checkundefined($scope.salesplan.year)) {
			msg = msg + "<li>Year :Field is required.</li>";
			$scope.changecolor('Year');
		} else {
			$scope.clearcolor('Year');
		}
	
		if ($scope.checkundefined($scope.salesplan.toRegion)) {
			msg = msg + "<li>To Region :Field is required.</li>";
			$scope.changecolor('To Region');
		} else {
			$scope.clearcolor('To Region');
		}
		
		alertmsg = alertmsg + msg + "</ui>";
		if ($scope.checkundefined(msg)) {
			return '';
		} else {
			return alertmsg;
		}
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
	
	
//Fetch Values
 $scope.isEdit = false;
 var code = $state.params.tsCode;
 if (code == undefined) {

 } else {
$scope.isEdit=true;
$scope.ratings = []; 
     $http.get($stateParams.tenantid+'/app/territorySales/edit?code=' +code).success(function(result) {
    	 $scope.salesplan=result;
    	 $scope.salesplan.territoryCode = result.territorycode; 
    	 $rootScope.editResult=result;
    	 $scope.editUploadpopup($scope, $http, ngDialog,sharedProperties, toaster, $rootScope, logger);
                    
				   
				   
                     
         
        
     }).error(function(data) {
         //console.log("data" + data);
     });
 }
 
 
 //edit upload 
 
 $scope.editUploadpopup =function($scope, $http, ngDialog,sharedProperties, toaster, $rootScope, logger) {
		
		ngDialog.open({
			scope : $scope,
			template : 'views/master/territorysales/outlookEditConformation',
			controller : 'editUplaodCtrl',

		});
	}
 
 
 
 $scope.continueWithEditScreen = function() {
		ngDialog.close();
		DataSharingService.clearData();
		$scope.editContinue($scope, $http, ngDialog,sharedProperties, toaster, $rootScope, logger);
		
	}
 
 
 $scope.editContinue=function(){
	 
	 
	 $scope.salesplan= $rootScope.editResult;
	 $scope.outLookMap = $rootScope.editResult.outLookMapForTerritory;
	 $scope.podCodeList1 = $rootScope.editResult.outlookPodList;
	 $scope.salesplan.territoryCode = $rootScope.editResult.territorycode; 	 
	 //console.log($scope.outLookMap)
	 
     //console.log($scope.salesplan);
 	 $scope.isEdit=true;
 	
 	
 	        //$scope.allocationListCol = result.allocationList;
 	        $rootScope.allocationListCol=$rootScope.editResult.outLookMapAllocation
		    $scope.otherRegionListCol=$rootScope.editResult.otherRegionList;
		    $scope.varianceListCol=$rootScope.editResult.varianceList;
		    
	 if($scope.varianceListCol.length>0) {
		    $scope.totalvarD20=parseInt(getNum($scope.varianceListCol[0].vard20));
         $scope.totalvarD40=parseInt(getNum($scope.varianceListCol[0].vard40));
         $scope.totalvarr40=parseInt(getNum($scope.varianceListCol[0].varr40));
         $scope.totalVar=parseInt(getNum($scope.varianceListCol[0].vartotteus));
	    }
	    $scope.totalOutLookD20=parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].d20teus));
     $scope.totalOutLookD40=parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].d40teus));
     $scope.totalOutLookr40=parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].r40teus));
     $scope.totalOutLook=parseInt(getNum($scope.outLookMap['Total'][$scope.podCodeList1.length-1].totteus));
	     
	   if($rootScope.allocationListCol.length>0) {
		   
		   if($scope.otherRegionListCol.length==0){
	       var obj = {
              d20:0,d40:0,r40:0,tottues:0
           };
             $scope.otherRegionListCol.push(obj);
         }
         
         
          if($scope.varianceListCol.length==0){
	       var obj = {
              vard20:0,vard40:0,varr40:0,vartotteus:0
           };
             $scope.varianceListCol.push(obj);
         }
      }       
	   
	   
	   
		for(var i=0; i<= Object.keys($scope.outLookMap).length; i++){
			
			var customer = Object.keys($scope.outLookMap)[i]; 
			
			for( var j=0 ; j<= $scope.podCodeList1.length -1 ; j++ ){
				
				$scope.TotalLoadingD20(customer ,j,'d20teus')
				$scope.TotalLoadingD20(customer ,j,'d40teus')
				$scope.TotalLoadingD20(customer ,j,'r40teus')
				$scope.TotalLoadingD20(customer ,j,'totteus')
				$scope.TotalLoadingD20(customer ,j,'d20')
				$scope.TotalLoadingD20(customer ,j,'d40')
				$scope.TotalLoadingD20(customer ,j,'r40')
				$scope.TotalLoadingD20(customer ,j,'totrev')
				$scope.TotalLoadingD20(customer ,j,'costd20')
				$scope.TotalLoadingD20(customer ,j,'costd40')
				$scope.TotalLoadingD20(customer ,j,'costr40')
				$scope.TotalLoadingD20(customer ,j,'costtotrev')
				
				$scope.calTotalD20('d20teus' , j)
				$scope.calTotalD20('d40teus' , j)
				$scope.calTotalD20('r40teus' , j)
				$scope.calTotalD20('totteus' , j)
				$scope.calTotalD20('d20' , j)
				$scope.calTotalD20('d40' , j)
				$scope.calTotalD20('r40' , j)
				$scope.calTotalD20('totrev' , j)
				$scope.calTotalD20('costd20' , j)
				$scope.calTotalD20('costd40' , j)
				$scope.calTotalD20('costr40' , j)
				$scope.calTotalD20('costtotrev' , j)
				
			}
			if($scope.varianceListCol.length>0) {
				$scope.varianceTotal();
				$scope.CostvarianceTotal();
			}
		}
 }
 
//update
 $scope.update = function(localForm, salesplan, outLookMap) {

          $scope.salesplan.code = $location.search().code;
          $scope.salesplan.outLookMapForTerritory = outLookMap;
          
      	for(var i=0;i<Object.keys($scope.outLookMap).length;i++){
      		for (var j=0;j<Object.keys($scope.outLookMap)[i].length; j++){
      			
      		}
      	}
          
         $http.post($stateParams.tenantid+'/app/territorySales/update', $scope.salesplan).success(function(result) {
             if (result) {
                 logger.logSuccess("Updated successfully!");
                 DataSharingService.clearData();
                 $state.go('app.crm.territorysales.territorysalesList');
             } else {
                 logger.logError("Error in update!");
             }
         }).error(function(data) {
             //console.log("data" + data);
         });


 };
    
     
$scope.cancel = function() {
    $state.go('app.crm.territorysales.territorysalesList',{tenantid:$stateParams.tenantid});
    DataSharingService.clearData();
};

$scope.modeType=[
	 
	  { id: 'Road', text: 'Road' },
	  { id: 'Rail', text: 'Rail' }
	
]

$scope.basisList=[
	 
	  { id: 'Type', text: 'Type' },
	  { id: 'Size', text: 'Size' }
	
]

$scope.$watchCollection('', function(newValue, oldValue){
	
	
	
	
});

//select first value 
$scope.val1 = 0;
$scope.toggleSelection = function(value,id,index){
	$scope.val1 = 0;
	if(value == true){
		//console.log(index);
		//console.log($scope.outLookMap.CU0412[0].d20teus);
		
		//console.log(Object.keys($scope.outLookMap));
		for(var i=0;i<Object.keys($scope.outLookMap).length;i++){
			
			//console.log($scope.outLookMap[""+Object.keys($scope.outLookMap)[i]][0].d20teus);

			//	for (var k=0; k<=$scope.podCodeList1.length ; k++){
					
					
					if($scope.outLookMap[""+Object.keys($scope.outLookMap)[i]][index][""+id]!=null){
						if($scope.outLookMap[""+Object.keys($scope.outLookMap)[i]][index][""+id]!=""){
							if(Object.keys($scope.outLookMap)[i]!="Total"){
							$scope.val = $scope.outLookMap[""+Object.keys($scope.outLookMap)[i]][index][""+id];
							}							

						}
					}
		
				}
		
		for(var j=0;j<Object.keys($scope.outLookMap).length;j++){
			if(Object.keys($scope.outLookMap)[j]!="Total"){
				$scope.outLookMap[""+Object.keys($scope.outLookMap)[j]][index][""+id] = $scope.val;
					$scope.val1 += parseInt($scope.outLookMap[""+Object.keys($scope.outLookMap)[j]][index][""+id]);
				$scope.calTotalRev(Object.keys($scope.outLookMap)[j],index);
			}if(Object.keys($scope.outLookMap)[j]=="Total"){
				$scope.outLookMap[""+Object.keys($scope.outLookMap)[j]][index][""+id] = $scope.val1;
			}
			
		}
		
		
				
		//	}

		
	}
	else{
		
		for(var j=0;j<Object.keys($scope.outLookMap).length;j++){
			/*if(Object.keys($scope.outLookMap)[j]!="Total"){*/
				$scope.outLookMap[""+Object.keys($scope.outLookMap)[j]][index][""+id] = '';
				$scope.calTotalRev(Object.keys($scope.outLookMap)[j],index);
				$scope.val1 = 0;
			//}
		}
		
    	
	}
}


//reset
$scope.reset = function(local) {
	 if (lcNo == undefined) {
		 
	
		 $scope.local={
					lcNo:'',
					agent : '',
					port : '',
					surcharge:'',
					fromDate : '',
					toDate : '',
					freedays :'',
					localDtl : [],
				
			}

	 } else {
	     $http.get($stateParams.tenantid+'/api/storagecharges/edit?lcNo=' +lcNo).success(function(result) {

	         if (result.isEdit == false) {
	             logger.logError("Please Try Again");
	         } else {

	        	 $scope.local=result;
	         	$scope.isEdit=true;
	         }
	     }).error(function(data) {
	        //console.log("data" + data);
	     });
	 }
}


	
});

app.controller('exportpopupCtrl',function(DataSharingService ,$scope,$timeout,$http, ngDialog, sharedProperties, toaster,$rootScope, logger, $location, $stateParams) {
	
	
	$scope.rowCollection = [];
	$scope.podCodeList1=[];
	$scope.uploadConformation = function() {
  
          ngDialog.open({
              template : 'fileModal',
              scope : $scope,
              
          });
		
	}
		
	 $rootScope.closeFileDialog = function(imp) {
          ngDialog.close();
      };
      
      
      
      $scope.importesales = function(){

    	         $http.post($stateParams.tenantid+'/app/territorySales/importExcel', $scope.salesplan).success(function(response) {
    	             if(response.isSuccess) {
    	                 
    	                 $("#impProfile").bind('click', function() {
    	                 });
    	                 $('#impProfile').simulateClick('click');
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
      
      
  	$scope.uploadFileon = function(element) {
		
		console.log("excel file");
		$scope.excelfile = element.files[0];
		console.log($scope.excelfile);

	}
		$scope.uploadexcelList = function() {
			// loader.start();
			 $('.LoadingIndicator').show();  
			 DataSharingService.clearData();
			var excelfile = $scope.excelfile;
			var fileExtension = excelfile.name;
			var fName = [];
			fName = fileExtension.split(".");
			for (var i = 0; i < fName.length; i++) {
				if (fName[i] == "xls" || fName[i] == "xlsx") {
					var frmData = new FormData();
					frmData.append("file", excelfile);
					$
							.ajax({
								type : "POST",
								url : $stateParams.tenantid+'/app/territorySales/uploadfileNew',
								data : frmData,
								contentType : false,
								processData : false,
								success : function(response) {
									// loader.complete();
									if (response.success == true) {
										
										//$rootScope.isUpload=true;
										//$rootScope.outLookMapUplad = $rootScope.test1;
										//$rootScope.podCodeListUpload= $rootScope.test2;
										
										//  $rootScope.withoutUpload($scope, $http, ngDialog,sharedProperties, toaster, $rootScope, logger);
										
										//$timeout(function(){
											
											DataSharingService.setData({
								                isUpload: true,
								                outLookMapUpload: response.resMap.outLookMap,
								                podCodeListUpload: $scope.salesplan.podList1
								            });
										  $rootScope.fetchData();
										//},1000);
										  
										
										
										$('#loadclick').simulateClick('click');
										logger.logSuccess("Uploaded Successfully!");
										 $('.LoadingIndicator').hide();  
										$scope.closeFileDialog();
										
										
									} else if (response.success == false) {
										
										if(response.errorList !=null && response.errorList.length > 0 ){
											for (var i = 0; i < response.errorList.length; i++) {
												logger.logError(response.errorList[i]);
												$scope.closeFileDialog();
												 $scope.isUploadDiv = false;
												 $('.LoadingIndicator').hide();  
												
											}
										}else{
											
											logger.logError(response.message);
											$scope.closeFileDialog();
											$scope.isUploadDiv = false;
											 $('.LoadingIndicator').hide();  
										}

										
									} else {
										logger.logError(response.message);
										$scope.closeFileDialog();
										$scope.isUploadDiv = false;
										 $('.LoadingIndicator').hide();  
									}
								}
							});
				}
			}
		}
		

});



app.controller('editUplaodCtrl',function(DataSharingService ,$scope,$timeout,$http, ngDialog, sharedProperties, toaster,$rootScope, logger, $location, $stateParams) {
	
	
	$scope.rowCollection = [];
	$scope.podCodeList1=[];
	$scope.editUploadConformation = function() {
  
          ngDialog.open({
              template : 'editModal',
              scope : $scope,
              
          });
		
	}
		
	 $rootScope.closeEditDialog = function() {
          ngDialog.close();
      };
      
      $scope.salesplan=$rootScope.editResult;
      $scope.salesplan.podList1=$rootScope.editResult.outlookPodList;
      
      $scope.editExcelList = function(){

    	         $http.post($stateParams.tenantid+'/app/territorySales/editImportExcel', $scope.salesplan).success(function(response) {
    	             if(response.isSuccess) {
    	                 
    	                 $("#editupload").bind('click', function() {
    	                 });
    	                 $('#editupload').simulateClick('click');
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
      
      
  	$scope.uploadFileEdit = function(element) {
		
		console.log("excel file");
		$scope.excelfile = element.files[0];
		console.log($scope.excelfile);

	}
		$scope.uploadEditexcelList = function() {
			// loader.start();
			 
			 DataSharingService.clearData();
			 
			 if($scope.excelfile != undefined){
				 
				 $('.LoadingIndicator').show();  
			var excelfile = $scope.excelfile;
			var fileExtension = excelfile.name;
			var fName = [];
			fName = fileExtension.split(".");
			for (var i = 0; i < fName.length; i++) {
				if (fName[i] == "xls" || fName[i] == "xlsx") {
					var frmData = new FormData();
					frmData.append("file", excelfile);
					$
							.ajax({
								type : "POST",
								url : $stateParams.tenantid+'/app/territorySales/uploadfileNew',
								data : frmData,
								contentType : false,
								processData : false,
								success : function(response) {
									// loader.complete();
									if (response.success == true) {
										
										//$rootScope.isUpload=true;
										//$rootScope.outLookMapUplad = $rootScope.test1;
										//$rootScope.podCodeListUpload= $rootScope.test2;
										
										//  $rootScope.withoutUpload($scope, $http, ngDialog,sharedProperties, toaster, $rootScope, logger);
										
										//$timeout(function(){
											
											DataSharingService.setData({
								                isUpload: true,
								                outLookMapUpload: response.resMap.outLookMap,
								                podCodeListUpload: $scope.salesplan.podList1
								            });
										  $rootScope.fetchData();
										//},1000);
										  
										
										
										$('#loadclick').simulateClick('click');
										logger.logSuccess("Uploaded Successfully!");
										 $('.LoadingIndicator').hide();  
										$scope.closeEditDialog();
										
										
									} else if (response.success == false) {
										
										if(response.errorList !=null && response.errorList.length > 0 ){
											for (var i = 0; i < response.errorList.length; i++) {
												logger.logError(response.errorList[i]);
												$scope.closeEditDialog();
												 $scope.isUploadDiv = false;
												 $('.LoadingIndicator').hide();  
												
											}
										}else{
											
											logger.logError(response.message);
											$scope.closeEditDialog();
											$scope.isUploadDiv = false;
											 $('.LoadingIndicator').hide();  
										}

										
									} else {
										logger.logError(response.message);
										$scope.closeEditDialog();
										$scope.isUploadDiv = false;
										 $('.LoadingIndicator').hide();  
									}
								}
							});
				}
			}
		}else{
			
			logger.logError(" Please Upload the File");
		}
		}
		

});





app.factory('DataSharingService', function($q) {
    var sharedData = {};
    var deferred = $q.defer();

   return {
        
	   getData: function() {
          
           var deferred = $q.defer();
          
           deferred.resolve(sharedData);
           
           return deferred.promise;
       },
        setData: function(data) {
            sharedData = data;
            
        },
        clearData: function() {
            sharedData = {};
        }
    };
});


