'use strict';
app.controller('territoryAllocationListCtrl', function($scope,$stateParams, $rootScope,$timeout, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,$injector,$controller) 
{
               
                $scope.offsetCount = 0;
	           // $scope.limitCount = 1000;
	            $scope.rowCollection = [];
	            $scope.displayedCollection = [];
	            $scope.displayedCollection1 = [];
	            $scope.displayedCollection2 = [];
	            $scope.displayedCollection3 = [];
	            $scope.itemsByPage = 150;
	            $scope.numPages=0                        
	            $scope.isDelete=true;  
	            
	            const now = new Date();
	            const currentYear = now.getFullYear();
	            
	            $scope.territory={
	            		region:'',
	            		country:'',
	            		year:currentYear.toString(),
	            		month:'',
	            		polregion:'',
	            		podregion:'',
	            		territoryCode:'',
	            		territoryName:'',
	            		budgetCode:'',
	            		localDtl : [],
	            		outLookMap : [],
	            		terrcode:'',
	            		 userId:'',
              		   formCode:'F65487',
              		   agentCode:'',
              		   propertyCode:'',
	                    
	            };    
	            
	          $scope.reset =  function (){
            	 $scope.territory.region="";
            	 $scope.territory.country="";
            	 $scope.territory.year="";
            	 $scope.territory.month="";
            	 $scope.territory.polregion="";
            	 $scope.territory.podregion= ""
            	 $scope.territory.territoryCode= ""
            	 $scope.territory.territoryName= ""
            	 $scope.territory.outLookMap= ""
                 $scope.terrAllocationReport = [];
             
            	
            }
	          
	          $scope.empId = $('#empId').val();
	          
	          $scope.territory.userId= $scope.empId;
	          
	                   
	       
	 $scope.monthList=[
        {
            id : 'Jan',
            text : 'Jan'
        }, {
            id : 'Feb',
            text : 'Feb'
        }, {
            id : 'Mar',
            text : 'Mar'
        },
        {
            id : 'Apr',
            text : 'Apr'
        }, {
            id : 'May',
            text : 'May'
        }, {
            id : 'Jun',
            text : 'Jun'
        }, {
            id : 'Jul',
            text : 'Jul'
        }, {
            id : 'Aug',
            text : 'Aug'
        }, {
            id : 'Sep',
            text : 'Sep'
        }, {
            id : 'Oct',
            text : 'Oct'
        }, {
            id : 'Nov',
            text : 'Nov'
        }, {
            id : 'Dec',
            text : 'Dec'
        }]
        
        
       /*   $scope.yearList=[
        {
            id : '2020',
            text : '2020'
        },
       
        {
            id : '2021',
            text : '2021'
        },
        {
            id : '2022',
            text : '2022'
        },
        {
            id : '2023',
            text : '2023'
        }]*/
	 
	 $scope.popuplist= [];
	    var formCode= $("#form_code_id").val();
	 	
		$scope.viewLogicPopup = function(){
			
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
	 $http.get('app/commonUtility/getYearList').success(function(data) {
	   	  	
  		 $scope.yearList = data;
    
    	});
    
    $http.get('app/commonUtility/regionList').success(function(datas) {
    	console.log(datas);
       $scope.regionlist = datas.regionlCommonUtilityBean; 
     });
    
    
     $scope.$watch('territory.region', function(newValue, oldValue) {
		 $scope.countryList=[];
	      if(newValue!=null && newValue!=undefined && newValue != ''){
	          
	          $http.post('app/commonUtility/getcountryRegion',newValue).success(function(data) {
	        	  $scope.regionval = newValue;
					$scope.countryList = data;
			 });
	      } 
	  
	    });
	    
	$scope.$watch('territory.country',function(newValue, oldValue) {
		 $scope.polList=[];
		if (newValue != ''&& newValue != undefined) {
			if($scope.territory.propertyCode !="TC" && $scope.territory.propertyCode !="LC"){
			$http.get('/app/territory/portListRegBased?region='+$scope.regionval +'&country='+newValue).success(function(datas) {
				$scope.polList = datas.portList;
			})
			}
		} 
	});
	
	$scope.$watch('territory.polregion',function(newValue, oldValue) {
	 if (newValue != ''&& newValue != undefined) {
		if($scope.territory.polregion=="THLCH"){
			$http.get( 'app/territory/territoryList?country='+ $scope.territory.country).success(function(datas) {
			$scope.territoryList = datas;
		 })
		}else{
		  $http.get( 'app/territory/territoryListNew?polregion='+ $scope.territory.polregion).success(function(datas) {
			$scope.territoryList = datas;
		 })	
	 }
	} 
 });
	
    
	           $scope.add = function() {
	               $state.go('app.crm.territoryallc.territoryAllocationAdd');    
	            };
	            
	           $scope.edit = function (taCode){
	               $state.go('app.crm.territoryallc.territoryAllocationEdit',{taCode:taCode});
	           }
	          
	           $scope.view = function(taCode){
	              $state.go('app.crm.territoryallc.territoryAllocationView',{taCode:taCode});
               }  
	                             
	          $scope.getList=function(){
		    					
		    					$http.post('app/territorySales/getlist',$scope.territory).success(function(datas) {
				                    console.log(datas);
				                    $scope.rowCollection = datas.list;
				        	      })
		    				
					
               };
           $scope.getList();
           
           
           
           

           $scope.allocComparison  = function(){
           	
            $http.post('app/territory/listTerritoryUsers', $scope.territory).success(function(response) {
       		
       		if(response.success){
       			
       			$scope.territory.region=response.userInfoBean.region;
       			$scope.propertyCode=response.propertycode;
       			$scope.territory.propertyCode=response.propertycode;
       			
       			if (response.propertycode=='TC'){
					
					 $scope.TCFlag=true;
					 $scope.territory.region=response.userInfoBean.region;
					$scope.territory.country=response.userInfoBean.country;
					$scope.territory.territoryCode=response.userInfoBean.territoryCode;
					$scope.polList =response.portList;
				
					
				}
       		 if(response.propertycode=='LC'){
       				 $scope.LCFlag=true;
       				
       				$scope.territory.country=response.userInfoBean.country;
       					//$scope.territory.polregion=response.userInfoBean.location;
       					//$scope.territory.territoryCodeTs1=response.userInfoBean.territoryCode;
       			 $scope.polList=response.portList;
       			}
       			else if (response.propertycode=='CC'){
       					
       				 $scope.CCFlag=true;
       				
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
                  
           

           $scope.terrwiseAlloc  = function(){
           	
            $http.post('app/territory/listTerritoryUsers', $scope.territory).success(function(response) {
       		
       		if(response.success){
       			
       			$scope.territory.region=response.userInfoBean.region;
       			$scope.propertyCode=response.propertycode;
       			$scope.territory.propertyCode=response.propertycode;
       			
       			if (response.propertycode=='TC'){
					
					 $scope.TCFlag=true;
					 $scope.territory.region=response.userInfoBean.region;
					$scope.territory.country=response.userInfoBean.country;
					$scope.territory.territoryCode=response.userInfoBean.territoryCode;
					$scope.polList =response.portList;
				
					
				}
       		 if(response.propertycode=='LC'){
       				 $scope.LCFlag=true;
       				
       				$scope.territory.country=response.userInfoBean.country;
       					$scope.territory.polregion=response.userInfoBean.location;
       					//$scope.territory.territoryCodeTs1=response.userInfoBean.territoryCode;
       					$scope.polList=response.portList;
       			}
       			else if (response.propertycode=='CC'){
       					
       				 $scope.CCFlag=true;
       				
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
           
           
           


           $scope.allTerrAlloc  = function(){
           	
            $http.post('app/territory/listTerritoryUsers', $scope.territory).success(function(response) {
       		
       		if(response.success){
       			
       			$scope.territory.region=response.userInfoBean.region;
       			$scope.propertyCode=response.propertycode;
       			$scope.territory.propertyCode=response.propertycode;
       			
       			if (response.propertycode=='TC'){
					
					 $scope.TCFlag=true;
					 $scope.territory.region=response.userInfoBean.region;
					$scope.territory.country=response.userInfoBean.country;
					$scope.territory.territoryCode=response.userInfoBean.territoryCode;
					$scope.polList =response.portList;
				
					
				}
       		 if(response.propertycode=='LC'){
       				 $scope.LCFlag=true;
       				
       				$scope.territory.country=response.userInfoBean.country;
       					//$scope.territory.polregion=response.userInfoBean.location;
       					//$scope.territory.territoryCodeTs1=response.userInfoBean.territoryCode;
       				$scope.polList=response.portList;
       				
       			}
       			else if (response.propertycode=='CC'){
       					
       				 $scope.CCFlag=true;
       				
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
           
           
           $scope.terrAllocationReport=[];
           $scope. territorySearch = function(){
			   
		if($scope.territory.polregion!=""&& $scope.territory.polregion!=null && $scope.territory.polregion!=undefined ){
			  $http.post('app/territorySales/getTerritoryAllocationReport',$scope.territory).success(function(datas) {
				  $scope.terrAllocationReport =datas.terrAllocationReport;
				  
			$scope.totald20teusAcl =0;
            $scope.totald40teusAcl = 0;
            $scope.totalr40teusAcl =0;
            $scope.totalteusAmtAcl = 0;
                 
            $scope.totald20teusAct =0;
            $scope.totald40teusAct = 0;
            $scope.totalr40teusAct =0;
            $scope.totalteusAmtAct = 0;
                 
            $scope.totald20teusOut =0;
            $scope.totald40teusOut = 0;
            $scope.totalr40teusOut =0;
            $scope.totalteusAmtOut = 0;
            
  
			 for(let i=0;i<datas.terrAllocationReport.length;i++){
	            	
	             $scope.totald20teusAcl +=parseInt(getNum(datas.terrAllocationReport[i].d20teus));
                 $scope.totald40teusAcl += parseInt(getNum(datas.terrAllocationReport[i].d40teus));
                 $scope.totalr40teusAcl +=parseInt(getNum(datas.terrAllocationReport[i].r40teus));
                 $scope.totalteusAmtAcl += parseInt(getNum(datas.terrAllocationReport[i].totalTeus));
                 
                 $scope.totald20teusOut +=parseInt(getNum(datas.terrAllocationReport[i].dry20outlook));
                 $scope.totald40teusOut += parseInt(getNum(datas.terrAllocationReport[i].dry40outlook));
                 $scope.totalr40teusOut += parseInt(getNum(datas.terrAllocationReport[i].reeferoutlook));
                 $scope.totalteusAmtOut += parseInt(getNum(datas.terrAllocationReport[i].teusoutlook));
                 
                 $scope.totald20teusAct +=parseInt(getNum(datas.terrAllocationReport[i].actd20));
                 $scope.totald40teusAct += parseInt(getNum(datas.terrAllocationReport[i].actd40h));
                 $scope.totalr40teusAct += parseInt(getNum(datas.terrAllocationReport[i].actr40h));
                 $scope.totalteusAmtAct += parseInt(getNum(datas.terrAllocationReport[i].actteus));
               } 
	            	
	             $scope.totald20teusAcl = $scope.totald20teusAcl;
                 $scope.totald40teusAcl = $scope.totald40teusAcl;
                 $scope.totalr40teusAcl = $scope.totalr40teusAcl;
                 $scope.totalteusAmtAcl = $scope.totalteusAmtAcl;
                 $scope.totald20teusAct = $scope.totald20teusAct;
                 $scope.totald40teusAct = $scope.totald40teusAct;
                 $scope.totalr40teusAct = $scope.totalr40teusAct;
                 $scope.totalteusAmtAct = $scope.totalteusAmtAct;
                 $scope.totald20teusOut = $scope.totald20teusOut;
                 $scope.totald40teusOut = $scope.totald40teusOut;
                 $scope.totalr40teusOut = $scope.totalr40teusOut;
                 $scope.totalteusAmtOut = $scope.totalteusAmtOut;
                
			 });
			 }else{
				 logger.logError("Please Select POL");
			 }
		   }
           
           $scope.terrAllocationAllReport=[];
           $scope. territoryAllSearch = function(){
			if($scope.territory.polregion!=""&& $scope.territory.polregion!=null && $scope.territory.polregion!=undefined ){
			  $http.post('app/territorySales/getTerritoryAllocationAllReport',$scope.territory).success(function(datas) {
				   $scope.territoryCodeList = datas.territoryCodeList;
				   $scope.terrAllocationAllReport=datas.terrAllocationAllReport;
				//   $scope.terrAllocationAllReport = 
					   //(datas.terrAllocationAllTotalReport);
				   
				//   $.extend(datas.terrAllocationAllReport, datas.terrAllocationAllTotalReport)
				   
				  for(var i=0; i<= Object.keys($scope.terrAllocationAllReport).length; i++){
								
								var customer = Object.keys($scope.terrAllocationAllReport)[i]; 
								
								for( var j=0 ; j<= $scope.territoryCodeList.length ; j++ ){
									
									$scope.calTotalD20('d20teus' , j)
					                $scope.calTotalD20('d40teus' , j)
					                $scope.calTotalD20('r40teus' , j)
					                $scope.calTotalD20('totalTeus' , j)
									
									/*$scope.calTotalD20('d20teus',$scope.territorycodeList.length-1)
									$scope.calTotalD20('d40teus',$scope.territorycodeList.length-1)
									$scope.calTotalD20('r40teus',$scope.territorycodeList.length-1)
									$scope.calTotalD20('totteus',$scope.territorycodeList.length-1)*/
									
									//$scope.calTotalD20 (id,$scope.podCodeList1.length-1);
								}
								
								
							}
				   
			
				   
			  });
			}else{
				 logger.logError("Please Select POL");
			 }
		   }
      
		  
    	$scope.calTotalD20 = function(id, index){
    		$scope.val = 0;
    		for(var i=0;i<Object.keys($scope.terrAllocationAllReport).length;i++){
    			
    					if($scope.terrAllocationAllReport[""+Object.keys($scope.terrAllocationAllReport)[i]][index][""+id]!=null){
    						if($scope.terrAllocationAllReport[""+Object.keys($scope.terrAllocationAllReport)[i]][index][""+id]!=""){
    							if(Object.keys($scope.terrAllocationAllReport)[i]!="TOTAL"){
    								$scope.val += parseFloat($scope.terrAllocationAllReport[""+Object.keys($scope.terrAllocationAllReport)[i]][index][""+id]);
    								//$scope.calTotalRev($scope.outLookMap[""+Object.keys($scope.outLookMap)[i]][index][customer],index)
    							}
    						}
    					}
    		
    		}
    		 
    		if ($scope.val % 1 != 0){
    			$scope.terrAllocationAllReport["TOTAL"][index][""+id] = parseFloat($scope.val).toFixed(2);
    			$scope.terrAllocationAllReport["TOTAL"][index].polcode="";
    		} else {
    			$scope.terrAllocationAllReport["TOTAL"][index][""+id] = parseInt($scope.val);
    			$scope.terrAllocationAllReport["TOTAL"][index].polcode="";
    		}
    		
    		//$scope.calTotalTues('Total',index);
    		
    		
    	}
         
           $scope.territoryWiseList=[];
           $scope. territoryWiseSearch = function(){
			 if($scope.territory.polregion!=""&& $scope.territory.polregion!=null && $scope.territory.polregion!=undefined ){
			    $http.post( 'app/territorySales/getTerritoryWiseReport1',$scope.territory).success(function(datas) {
			      $scope.territoryWiseList = datas.territory;
			      
			      if(datas.territory.length>0){
				     $scope.totald20=0;
                     $scope.totald40= 0;
                     $scope.totalr40=0;
                     $scope.totalteus= 0;
                     $scope.totald20OutLook=0;
                     $scope.totald40OutLook= 0;
                     $scope.totalr40OutLook=0;
                    $scope.totalteusOutLook= 0;
                 
					   for(let i=0;i<datas.territory.length;i++){
						   
						   $scope.totald20 +=parseInt(getNum(datas.territory[i].d20teus));
                           $scope.totald40 += parseInt(getNum(datas.territory[i].d40teus));
                           $scope.totalr40 +=parseInt(getNum(datas.territory[i].r40teus));
                           $scope.totalteus += parseInt(getNum(datas.territory[i].totalTeus));
                 
                           $scope.totald20OutLook +=parseInt(getNum(datas.territory[i].dry20outlook));
                           $scope.totald40OutLook += parseInt(getNum(datas.territory[i].dry40outlook));
                           $scope.totalr40OutLook += parseInt(getNum(datas.territory[i].reeferoutlook));
                           $scope.totalteusOutLook += parseInt(getNum(datas.territory[i].teusoutlook));
					   
					   }
					   
					
			      
					}
			     })
		      }else{
				 logger.logError("Please Select POL");
			  }
		   }
           
      
      $scope. territoryWiseExpand = function(territory,row,index){
			   
			   $('.accordian-body').collapse('hide');
	    	 var isminus = $('#accrow-'+index+'').find('i').hasClass('fa-minus');
	    	if(!isminus){
		    	$( ".accordion-toggle" ).each(function( index1 ) {
 		    		$('#accrow-'+index1+'').find('.fa-minus').addClass('fa-plus').removeClass('fa-minus');
		    	});
	    		$('#accrow-'+index+'').find('.fa-plus').addClass('fa-minus').removeClass('fa-plus');
	    	}else{
	    		$('#accrow-'+index+'').find('.fa-minus').addClass('fa-plus').removeClass('fa-minus');
	 	   	}

	       if(!isminus){
			   $scope.territoryWise=[];
			   $scope.territory.terrcode=row;
			   $http.post( 'app/territorySales/getTerritoryWiseReport',$scope.territory).success(function(datas) {
			      $scope.territoryWise = datas.territoryWiseReport;
			      
			     $scope.totald20teus=0;
                 $scope.totald40teus= 0;
                 $scope.totalr40teus=0;
                 $scope.totalteusAmt= 0;
                 $scope.totald20teusOutLook=0;
                 $scope.totald40teusOutLook= 0;
                 $scope.totalr40teusOutLook=0;
                 $scope.totalteusAmtOutLook= 0;
                 
			  for(let i=0;i<datas.territoryWiseReport.length;i++){
	            	
	             $scope.totald20teus +=parseInt(getNum(datas.territoryWiseReport[i].d20teus));
                 $scope.totald40teus += parseInt(getNum(datas.territoryWiseReport[i].d40teus));
                 $scope.totalr40teus +=parseInt(getNum(datas.territoryWiseReport[i].r40teus));
                 $scope.totalteusAmt += parseInt(getNum(datas.territoryWiseReport[i].totalTeus));
                 
                 $scope.totald20teusOutLook +=parseInt(getNum(datas.territoryWiseReport[i].dry20outlook));
                 $scope.totald40teusOutLook += parseInt(getNum(datas.territoryWiseReport[i].dry40outlook));
                 $scope.totalr40teusOutLook += parseInt(getNum(datas.territoryWiseReport[i].reeferoutlook));
                 $scope.totalteusAmtOutLook += parseInt(getNum(datas.territoryWiseReport[i].teusoutlook));
                } 
	            	
	             $scope.totald20teus = $scope.totald20teus;
                 $scope.totald40teus = $scope.totald40teus;
                 $scope.totalr40teus = $scope.totalr40teus;
                 $scope.totalteusAmt = $scope.totalteusAmt;
                 $scope.totald20teusOutLook = $scope.totald20teusOutLook;
                 $scope.totald40teusOutLook = $scope.totald40teusOutLook;
                 $scope.totalr40teusOutLook = $scope.totalr40teusOutLook;
                 $scope.totalteusAmtOutLook = $scope.totalteusAmtOutLook;
		        })
		     }
		   }
		   
          function getNum(val) {
            if (isNaN(val) || val == "" || val == null || val == undefined) {
			  return 0;
		    }
		      return val;
	      }
	
	
	   $scope.territorySearchExcel = function(){
	     $http.post('app/territorySales/getTerritoryExportExcel', $scope.territory).success(function(response) {
             if(response) {
                 $("#Territory_Comparison").bind('click', function() {
                  });
                 $('#Territory_Comparison').simulateClick('click');
                 logger.logSuccess("Exported successfully!");
             }else{
                 logger.logError("Failed to export");
             }
             
         }).error(function(response) {
             logger.logError("Error Please Try Again");
         });

       }
	   
	   $scope.TerritorySummaryexportExcel = function(){
		     $http.post('app/territorySales/getTerritoryWiseExportExcel', $scope.territory).success(function(response) {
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

	       }
	   
	   
	   $scope.TerritorySummaryexportExcel1 = function(){
		     $http.post('app/territorySales/getTerritoryAllExportExcel', $scope.territory).success(function(response) {
	             if(response) {
	                 $("#Allocation").bind('click', function() {
	                  });
	                 $('#Allocation').simulateClick('click');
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
            $scope.delete=function(taCode){
            ngDialog.openConfirm().then(function() {        
            var myURL = 'app/territorySales/deleteTerritoryAllocation?taCode='+taCode;
            $http({
                method : 'post',
                url : myURL,
                data : taCode,
            }).success(function(data){
                if(data.isSuccess){
                    logger.logSuccess("Deleted Successfully");
                     $state.reload();
                }else{
                    logger.logError(data.message);
                }
            }).error(function(data) {
                logger.logError("Error in Delete");
            });
            }, function(reason) {
                console.log('Modal promise rejected. Reason: ', reason);
            });
        }
	        
    
	    
	});



  
app.controller('territoryAllocationAddCtrl', function($scope,$stateParams, $rootScope,$timeout, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,$injector,$controller) 
{
               
                $scope.offsetCount = 0;
	           // $scope.limitCount = 1000;
	            $scope.rowCollection = [];
	            $scope.displayedCollection = [];
	            $scope.itemsByPage = 150;
	            $scope.numPages=0                        
	            $scope.isDelete=true;  
	            $scope.outLookMap=[];     
	            $scope.territory={
	            		region:'',
	            		country:'',
	            		year:'2023',
	            		month:'',
	            		polregion:'',
	            		podregion:'',
	            		territoryCode:'',
	            		territoryName:'',
	            		budgetCode:'',
	            		localDtl : [],
	            		outLookMap : [],
	            		userId:'',
		            	formCode :'F65487',
		            	agentCode:'',
		            	propertyCode :'' 
	                    
	            };            
	                   
	               $scope.LCFlag=false;
		           $scope.CCFlag=false;
		           $scope.ACFlag=false;
	  
	        $scope.cancel = function() {
              $state.go('app.crm.territoryallc.territoryAllocationList',{tenantid:$stateParams.tenantid});
            };
	                             
	  $scope.monthList=[
        {
            id : 'Jan',
            text : 'Jan'
        }, {
            id : 'Feb',
            text : 'Feb'
        }, {
            id : 'Mar',
            text : 'Mar'
        },
        {
            id : 'Apr',
            text : 'Apr'
        }, {
            id : 'May',
            text : 'May'
        }, {
            id : 'Jun',
            text : 'Jun'
        }, {
            id : 'Jul',
            text : 'Jul'
        }, {
            id : 'Aug',
            text : 'Aug'
        }, {
            id : 'Sep',
            text : 'Sep'
        }, {
            id : 'Oct',
            text : 'Oct'
        }, {
            id : 'Nov',
            text : 'Nov'
        }, {
            id : 'Dec',
            text : 'Dec'
        }]
        
        

	  $http.get('app/commonUtility/getYearList').success(function(data) {
	   	  	
	  		 $scope.yearList = data;
	    
	    	});
	  
	    $scope.reset =  function (){
     	 $scope.territory.region="";
     	 $scope.territory.country="";
     	 $scope.territory.year="";
     	 $scope.territory.month="";
     	 $scope.territory.polregion="";
     	 $scope.territory.podregion= ""
     	 $scope.territory.territoryCode= ""
     	 $scope.territory.territoryName= ""
     	 $scope.territory.outLookMap= ""
          $scope.terrAllocationReport = [];
    
          $scope.totalteusAmtOut = 0;
     	
     }
    
	  
	  
   $scope.empId = $('#empId').val();
      
      $scope.territory.userId= $scope.empId;
      
      
    	   
    	   $http.post('app/territory/listTerritoryUsers', $scope.territory).success(function(response) {
    			
    			if(response.success){
    				
    				$scope.territory.region=response.userInfoBean.region;
    				$scope.propertyCode=response.propertycode;
    				
    				if (response.propertycode=='TC'){
    					
   					 $scope.TCFlag=true;
   					 $scope.territory.region=response.userInfoBean.region;
   					$scope.territory.country=response.userInfoBean.country;
   					$scope.territory.territoryCode=response.userInfoBean.territoryCode;
   					$scope.polList =response.portList;
   				
   					
   				}
    				 if(response.propertycode=='LC'){
    					 $scope.LCFlag=true;
    						
    					 $scope.territory.country=response.userInfoBean.country;
    					 //$scope.territory.polregion=response.userInfoBean.location;
    					 //$scope.plancalen.proTerritoryCode=response.userInfoBean.territoryCode;
    					 $scope.polList=response.portList;
    				}
    				 else if (response.propertycode=='CC'){
							
						 $scope.CCFlag=true;
						
						$scope.territory.country=response.userInfoBean.country;
						//$scope.territory.location=response.userInfoBean.location;
						//$scope.territory.territoryCode=response.userInfoBean.territoryCode;
						
						$http.post('app/territory/countryListProperty', $scope.territory).success(function(response) {
							
							if(response.success==true){
								
								$scope.conPropertyList = response.conPropList;
							}
						
						});
						

						
					}
    				else if (response.propertycode=='AC'){
    						
    					 $scope.ACFlag=true;
    					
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
   						
   							$scope.regionlist = response.regPropList;
   						}
   				})
   				}
   				
    				
    			
    			}
    			
    		});
    	   
    	   
 
    	   
    	   $scope.popuplist= [];
   	    var formCode='F65487';// $("#form_code_id").val();
   	 	
   		$scope.viewLogicPopup = function(){
   			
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
   		  
   		  
   		  
    
     $http.get('app/commonUtility/regionList').success(function(datas) {
    	console.log(datas);
       $scope.regionlist = datas.regionlCommonUtilityBean; 
  });
 	
 	
    
    
 	$scope.calTotalTues = function(row, territorycode, index, id) {

 	    // initialize totals
 	    $scope.totalTeusTA = {};
 	    $scope.totalteusAmtTA = 0;
 	    $scope.totalteus = 0;
 	

 	    angular.forEach($scope.outLookMap, function(value) {
 	        let totalForRow = 0;

 	        angular.forEach($scope.containerTypelist, function(type) {
 	            let field = type.text;
 	            let val = parseInt(value[field]) || 0;

 	            if (!$scope.totalTeusTA[field]) {
 	                $scope.totalTeusTA[field] = 0;
 	            }
 	            $scope.totalTeusTA[field] += val;

 	                totalForRow += val;
 	            
 	        });

 	        // store total TEUs per territory
 	        value.totalteus = totalForRow;
 	        $scope.totalteusAmtTA += totalForRow;
 	    });

 	    // calculate variation row
 	    $scope.amountvariation();
 	   $scope.variation = angular.copy($scope.totalTeusTA);

 	};

 	  
     
     
 	$scope.amountvariation = function() {
 	    $scope.vartotal = {};
 	    $scope.vartotalAmt = $scope.totalteusAmtTA; 

 	    angular.forEach($scope.containerTypelist, function(type) {
 	        let field = type.text;
 	        let allocVal = parseInt($scope.totalTeusTA[field]) || 0;
 	        // directly copy allocation total values
 	        $scope.vartotal[field] = allocVal;
 	    });
 	};


     
     $http.get('app/commonUtility/containerTypeList').success(function(datas) {
     	console.log(datas);
        $scope.containerTypelist = datas.containerTypelCommonUtilityBean; 
         
      
 		
     });
    
    
     $scope.$watch('territory.region', function(newValue, oldValue) {
		 $scope.countryList=[];
	      if(newValue!=null && newValue!=undefined && newValue != ''){
	          
	    	  $http.get('app/territory/countryList?region='+ newValue).success(
						function(datas) {
							$scope.regionval = newValue;
							$scope.countryList = datas;
				if(!$scope.isEdit && $scope.propertyCode=='CC'){
					$scope.rowCollection1=[]; 
			        $scope.outLookMap=[];
			        //$scope.territory.country="";
			        $scope.territory.month="" ;
			        $scope.territory.year="";
			        $scope.territory.polregion="";
			        $scope.territory.podregion="";
                }
				if(!$scope.isEdit && $scope.propertyCode=='RC'){
					$scope.rowCollection1=[]; 
			        $scope.outLookMap=[];
			        $scope.territory.country="";
			        $scope.territory.month="" ;
			        $scope.territory.year="";
			        $scope.territory.polregion="";
			        $scope.territory.podregion="";
                }
			  });
	      } 
	  
	    });
	    
	$scope.$watch('territory.country',function(newValue, oldValue) {
		 
		if (newValue != ''&& newValue != undefined) {
			if($scope.territory.propertyCode !="TC" && $scope.territory.propertyCode !="LC"){
				$scope.polList=[];
			$http.get('app/territory/portListRegBased?region='+$scope.territory.region +'&country='+newValue).success(function(datas) {
				$scope.polList = datas.portList;
			})
			}
		} 
	});
	
  $http.get('app/commonUtility/getPortCode').success(function(data) {
    	$scope.podList = data.commonUtilityBean;
    	/*var item={};
 		
 		item = {
 				"id" : 'ALL',
 				"text" : 'ALL',
 			};
 				
 		data.lCommonUtilityBean.push(item);*/
    });
    

  $scope.$watchCollection(
		  '[territory.region,territory.country,territory.month,territory.year,territory.polregion,territory.podregion]',
		  function (newValue, oldValue) {
		    if (
		      $scope.territory.country != "" &&
		      $scope.territory.region != "" &&
		      $scope.territory.month != "" &&
		      $scope.territory.year != "" &&
		      $scope.territory.polregion != "" &&
		      $scope.territory.podregion != ""
		    ) {
		      if (!$scope.isEdit) {
		    	  
		    	  $scope.totalTeusTA = {};
                  $scope.variation={};
                $scope.rowCollection1 = [];
                $scope.outLookMap = [];
                $scope.vartotalAmt =0;
           	  $scope.totalteusAmtTA=0;
           	  
		        $http.post('app/territorySales/getCount', $scope.territory)
		          .success(function (result) {
		            if (result.isSuccess == true) {
		              $http.post('app/territorySales/viewOutlook', $scope.territory)
		                .success(function (datas) {

		                  
		                  if (datas.territoryList && datas.territoryList.length > 0) {
		                    $scope.outLookMap = datas.territoryList;
		                  }

		                  $scope.podFlag = false;

		                  if (datas.localDtls && datas.localDtls.length > 0) {
		                    $scope.rowCollection1 = datas.localDtls;
		                    $scope.territory.budgetCode = datas.localDtls[0].budgetCode;
		                    $scope.podFlag = $scope.territory.podregion != "";

		                  } else {
		                    if ($scope.territory.polregion) {
		                      $scope.podFlag = $scope.territory.podregion != "";
		                      var obj = {
		                  
		                        totalTeus: 0,
		                        pol: $scope.territory.polregion,
		                        pod: $scope.territory.podregion,
		                      };
		                      $scope.rowCollection1.push(obj);

		                   
		                      $scope.totalAmt = 0;
		                    }
		                  }
		                })
		                .error(function () {
		                  logger.logError("Error fetching viewOutlook data");
		                });
		            } else {
		              logger.logError(result.message);
		              $scope.rowCollection1 = [];
		              $scope.outLookMap = [];
		            }
		          });
		      }
		      $(".table-responsive").css("display", "block");
		    }
		  }
		);

	
 
   
  $scope.search = function(territory) {
	  
	     
	     var msg = $scope.checkValidation();
	        if (!$scope.checkundefined(msg)) {
		          logger.logError(msg);
	        }else{
	        	  $scope.totalTeusTA = {};
                  $scope.variation={};
                $scope.rowCollection1 = [];
                $scope.outLookMap = [];
                $scope.vartotalAmt =0;
           	  $scope.totalteusAmtTA=0;
           	  
			 $http.post('app/territorySales/getCount',$scope.territory).success(function(result) {
				 
			 if(result.isSuccess==true){ 	
               $http.post('app/territorySales/viewOutlook',territory).success(function(datas) {
			     $scope.rowCollection1=[]; 
			
			    $scope.podFlag=false;
			     if(datas.localDtls.length>0){
			         $scope.rowCollection1 = datas.localDtls;
			         $scope.territory.budgetCode = datas.localDtls[0].budgetCode;
			         //$scope.outLookMap = datas.territoryList;
			
			          if($scope.territory.podregion!=""){
				           $scope.podFlag=true;	 
			           }else{
				          $scope.podFlag=false;
			           }
						 
                   
	
	               }else{
					  if($scope.territory.polregion != undefined && $scope.territory.polregion != "" ){
					    
					   if($scope.territory.podregion!=""){
				           $scope.podFlag=true;	 
			           }else{
				          $scope.podFlag=false;
			           }
						     
					   var obj = {
                             pol:$scope.territory.polregion
           
                             };
                            $scope.rowCollection1.push(obj);
                            
               
					      
				       }
				    }
	            	 
	         }).error(function(datas) {

		   });
		   
		   }else{
				  logger.logError(result.message);
				   $scope.rowCollection1=[]; 
			       $scope.outLookMap=[];	
			}
			
		   });
		   }
      /* }
    	});*/
	};
	
	



	
//save
	$scope.save = function(territory, outLookMap) {
		  $scope.territory.localDtl = [];

		  $scope.total = $scope.total || {};
		  $scope.totalTeusTA = $scope.totalTeusTA || {};
		  $scope.containerTypelist = $scope.containerTypelist || [];

		 
		  angular.forEach(outLookMap, function(row) {
		    var detail = {
		      territoryCode: row.territoryCode || '',
		      territoryName: row.territoryName || '',
		      containerDetails: []
		    };

		    angular.forEach($scope.containerTypelist, function(type) {
		      var key = type.text; 
		      var value = 0;

		      if (row && key && row[key] !== undefined && row[key] !== null && row[key] !== '') {
		        value = parseInt(row[key]) || 0;
		      }

		      detail.containerDetails.push({
		        containerType: key,
		        teus: value
		      });
		    });

		    
		    $scope.territory.localDtl.push(detail);
		  });



		  var msg = $scope.checkValidation();
		  if (!$scope.checkundefined(msg)) {
		    logger.logError(msg);
		    return;
		  }

		  // ✅ TEUS validation 
		  var invalid = false;
		  angular.forEach($scope.containerTypelist, function(type) {
		    var key = type.text;
		    var totalVal = ($scope.total && $scope.total[key]) ? $scope.total[key] : 0;
		    var outlookVal = ($scope.totalTeusTA && $scope.totalTeusTA[key]) ? $scope.totalTeusTA[key] : 0;

		
		  });

		  if (invalid) return;

		  $http.post('app/territorySales/saveTerritory', $scope.territory)
		    .success(function(data) {
		      if (data.isSuccess) {
		        logger.logSuccess("Saved successfully!");
		        ngDialog.open({
		          scope: $scope,
		          template: 'views/master/territoryAllocation/territoryAllocationPopup',
		          controller: $controller('popupCtrl', { $scope: $scope }),
		          className: 'ngdialog-theme-plain',
		          showClose: false,
		          closeByDocument: false,
		          closeByEscape: false,
		          preCloseCallback: $scope.getList
		        });
		      } else {
		        logger.logError("Error!!");
		      }
		    })
		    .error(function(result) {
		      logger.logError("Error while saving!");
		      console.log(result);
		    });
		};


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
		
		if ($scope.checkundefined($scope.territory.year)) {
			msg = msg + "<li>Year :Field is required.</li>";
			$scope.changecolor('Year');
		} else {
			$scope.clearcolor('Year');
		}
		
		if ($scope.checkundefined($scope.territory.polregion)) {
			msg = msg + "<li>Pol :Field is required.</li>";
			$scope.changecolor('Year');
		} else {
			$scope.clearcolor('Year');
		}
		
		if ($scope.checkundefined($scope.territory.podregion)) {
			msg = msg + "<li>Pod :Field is required.</li>";
			$scope.changecolor('Year');
		} else {
			$scope.clearcolor('Year');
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
	
	
//EDIT
	$scope.isEdit = false;
	$scope.podFlag = false;

	var taCode = $state.params.taCode;

	if (taCode !== undefined && taCode !== null && taCode !== "") {
	    $http.get('app/territorySales/editTerritory?taCode=' + taCode)
	        .success(function (result) {

	            $scope.territory = result;
	            $scope.isEdit = true;

	            $scope.rowCollection1 = [];
	            var singleRow = {
	                pol: result.polregion,
	                pod: result.podregion,
	                totalteus: 0
	            };

	            // Initialize all container types to 0 for this single row
	            angular.forEach($scope.containerTypelist, function (typeObj) {
	                var type = typeObj.text;
	                singleRow[type] = 0;
	            });

	            $scope.rowCollection1.push(singleRow);

	            $scope.outLookMap = result.localDtl || [];

	            angular.forEach($scope.outLookMap, function (row) {
	                row.pol = result.polregion;
	                row.pod = result.podregion;
	                row.totalteus = 0;

	                if (row.containerDetails && row.containerDetails.length > 0) {
	                    angular.forEach(row.containerDetails, function (container) {
	                        row[container.containerType] = container.teus;
	                    });
	                }

	                // Compute row total TEUS for this salesperson
	                angular.forEach($scope.containerTypelist, function (typeObj) {
	                    var type = typeObj.text;
	                    row.totalteus += parseInt(row[type]) || 0;
	                });
	            });

	           
	            $scope.podFlag = !!(result.podregion && result.podregion !== "");

	            $scope.totalTeusTA = {};
	            $scope.totalteusAmtTA = 0;

	            angular.forEach($scope.containerTypelist, function (typeObj) {
	                $scope.totalTeusTA[typeObj.text] = 0;
	            });

	      
	            angular.forEach($scope.outLookMap, function (row) {
	                angular.forEach($scope.containerTypelist, function (typeObj) {
	                    var type = typeObj.text;
	                    var val = parseInt(row[type]) || 0;
	                    $scope.totalTeusTA[type] += val;
	                });
	            });

	          
	            angular.forEach($scope.totalTeusTA, function (val) {
	                $scope.totalteusAmtTA += val;
	            });
	            
	            $scope.variation = {};
	            $scope.vartotalAmt = 0;

	            angular.forEach($scope.containerTypelist, function(typeObj) {
	                var type = typeObj.text;
	                var allocation = $scope.totalTeusTA[type] || 0;
	              
	                $scope.variation[type] = allocation;
	            });

	            // Compute total variation
	            angular.forEach($scope.variation, function(val) {
	                $scope.vartotalAmt += val;
	            });


	        })
	        .error(function (data) {
	            console.error("Error loading edit data:", data);
	        });
	}




 
 
//update
	$scope.update = function (territory, outLookMap) {
	    $scope.territory.taCode = $state.params.taCode;

	    angular.forEach(outLookMap, function (row) {
	        row.containerDetails = [];

	        angular.forEach($scope.containerTypelist, function (type) {
	           
	            if (row[type.text] !== undefined && row[type.text] !== null && row[type.text] !== '') {
	                row.containerDetails.push({
	                    containerType: type.text,
	                    teus: parseInt(row[type.text]) || 0
	                });
	            }
	        });
	    });

	    $scope.territory.localDtl = outLookMap;


	    $http.post('app/territorySales/updateTerritory', territory)
	        .success(function (result) {
	            if (result) {
	                logger.logSuccess("Updated successfully!");
	                $state.go('app.crm.territoryallc.territoryAllocationList');
	            } else {
	                logger.logError("Error in update!");
	            }
	        })
	        .error(function (data) {
	            console.log("data" + data);
	        });
	};

     
    
	    
	});



    
app.controller('territoryAllocationViewCtrl', function($scope,$stateParams, $rootScope,$timeout, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,$injector,$controller) 
{
               
                $scope.offsetCount = 0;
	           // $scope.limitCount = 1000;
	            $scope.rowCollection = [];
	            $scope.rowCollection1 = [];
	            $scope.displayedCollection = [];
	            $scope.itemsByPage = 150;
	            $scope.numPages=0                        
	            $scope.isDelete=true;  
	            $scope.outLookMap=[];     
	            $scope.territory={
	            		region:'',
	            		country:'',
	            		year:'2023',
	            		month:'',
	            		polregion:'',
	            		podregion:'',
	            		territoryCode:'',
	            		territoryName:'',
	            		budgetCode:'',
	            		localDtl : [],
	            		outLookMap : [],
	                    
	            };            
	                   
	  
	        $scope.cancel = function() {
              $state.go('app.crm.territoryallc.territoryAllocationList');
            };
	          
	          
	          
	           $scope.monthList=[
        {
            id : 'Jan',
            text : 'Jan'
        }, {
            id : 'Feb',
            text : 'Feb'
        }, {
            id : 'Mar',
            text : 'Mar'
        },
        {
            id : 'Apr',
            text : 'Apr'
        }, {
            id : 'May',
            text : 'May'
        }, {
            id : 'Jun',
            text : 'Jun'
        }, {
            id : 'Jul',
            text : 'Jul'
        }, {
            id : 'Aug',
            text : 'Aug'
        }, {
            id : 'Sep',
            text : 'Sep'
        }, {
            id : 'Oct',
            text : 'Oct'
        }, {
            id : 'Nov',
            text : 'Nov'
        }, {
            id : 'Dec',
            text : 'Dec'
        }]
        
        
          $scope.yearList=[
        {
            id : '2020',
            text : '2020'
        },
       
        {
            id : '2021',
            text : '2021'
        },
        {
            id : '2022',
            text : '2022'
        },
        {
            id : '2023',
            text : '2023'
        }]
    
    
     $http.get('app/commonUtility/regionList').success(function(datas) {
    	console.log(datas);
        $scope.regionlist = datas.lCommonUtilityBean;
    });
    
    
     $scope.$watch('territory.region', function(newValue, oldValue) {
	      if(newValue!=null && newValue!=undefined && newValue != ''){
	 
		      
	    	  $http.post('app/commonUtility/getcountryRegion',newValue).success(function(data) {
					$scope.countryList = data;
	    	  });
	      } 
	  
	    });
	    
	$scope.$watch('territory.country',function(newValue, oldValue) {
		if (newValue != ''&& newValue != undefined) {
			
			if($scope.territory.propertyCode !="TC" && $scope.territory.propertyCode !="LC"){
			$http.get('app/territorySales/getTerritoryPortCode?id='+newValue).success(function(datas) {
						$scope.polList = datas.commonUtilityBean;
					})
			}
			
		} 
	});
	
	 $http.get('app/commonUtility/getPortCode').success(function(data) {
    	$scope.podList = data.commonUtilityBean;


    	});                   
	 
 //EDIT
   $scope.isEdit = false;
   var taCode = $state.params.taCode;
   
   if (taCode == undefined) {

   } else {
       $scope.ratings = []; 
       $http.get('app/territorySales/viewTerritory?taCode='+taCode).success(function(result) {

    	 	 $scope.territory=result;
        	 $scope.rowCollection1 = result.localDtls;
			 $scope.outLookMap = result.territoryList;
			 //$scope.rowCollection = result.localTerrDtls;	 
			 $scope.isEdit=true;
			 
			     $scope.podFlag=false;
			    if($scope.territory.podregion!=""){
					 $scope.podFlag=true; 
				}else{
					 $scope.podFlag=false;
				}
  
   $scope.rowCollection=[];
            if(result.localTerrDtls.length>0){	
				 $scope.rowCollection = result.localTerrDtls;
         $scope.totald20teus =0;
         $scope.totald40teus = 0;
         $scope.totalr40teus =0;
         $scope.totalAmt =0;
  
			    for(let i=0;i<result.localTerrDtls.length;i++){
	            	
	            	$scope.totald20teus += parseInt(result.localTerrDtls[i].dfteuD20);
	            	$scope.totald40teus += parseInt(result.localTerrDtls[i].dfteuD40H);
	            	$scope.totalr40teus += parseInt(result.localTerrDtls[i].dfteuR40H);
	             } 
	            	
	            $scope.totald20teus = $scope.totald20teus;
	            $scope.totald40teus = $scope.totald40teus;
	            $scope.totalr40teus = $scope.totalr40teus;
	            $scope.totalAmt = $scope.totald20teus +$scope.totald40teus+$scope.totalr40teus;
	         
	            }else{
					if($scope.territory.polregion != undefined && $scope.territory.polregion != "" ){
					         
					   var obj = {
                             dfteuD20:0,dfteuD40H:0,dfteuR40H:0,totalTeus:0,pol:$scope.territory.polregion
           
                             };
                            $scope.rowCollection.push(obj);
                            
                     $scope.totald20teus =0;
                     $scope.totald40teus = 0;
                     $scope.totalr40teus =0;
                     $scope.totalAmt =0;
                     
                             for(let i=0;i<$scope.rowCollection.length;i++){
								 $scope.totald20teus += parseInt($scope.rowCollection[i].dfteuD20);
	            	             $scope.totald40teus += parseInt($scope.rowCollection[i].dfteuD40H);
	            	             $scope.totalr40teus += parseInt($scope.rowCollection[i].dfteuR40H);
	                         } 
	                         
	                   $scope.totald20teus = $scope.totald20teus;
	                   $scope.totald40teus = $scope.totald40teus;
	                   $scope.totalr40teus = $scope.totalr40teus;
	                   $scope.totalAmt = $scope.totald20teus +$scope.totald40teus+$scope.totalr40teus;
					      
				       }
				   }
	            
         $scope.totald20teusTA =0;
         $scope.totald40teusTA = 0;
         $scope.totalr40teusTA =0;
         $scope.totalteusAmtTA = 0;
         $scope.totalteus = 0;
 
	           for(let i=0;i<result.territoryList.length;i++){
  
                    $scope.totald20teusTA += parseInt(getNum(result.territoryList[i].d20teus));
	            	$scope.totald40teusTA += parseInt(getNum(result.territoryList[i].d40teus));
	            	$scope.totalr40teusTA += parseInt(getNum(result.territoryList[i].r40teus));
	            	
	            	result.territoryList[i].totalteus = parseInt(getNum(result.territoryList[i].d20teus)) +parseInt(getNum(result.territoryList[i].d40teus)) +parseInt(getNum(result.territoryList[i].r40teus));
	                result.territoryList[i].totalteus = result.territoryList[i].totalteus;
	  
	                $scope.totalteus = parseInt(getNum($scope.totalteus))+parseInt(getNum(result.territoryList[i].totalteus));
	                $scope.totalteusAmtTA = $scope.totalteus;
	  
	            	
	            	} 
	            	
	            $scope.totald20teusTA = $scope.totald20teusTA;
	            $scope.totald40teusTA = $scope.totald40teusTA;
	            $scope.totalr40teusTA = $scope.totalr40teusTA;
	            
	            
	            
	             $scope.totald20teusAcl =0;
                 $scope.totald40teusAcl = 0;
                 $scope.totalr40teusAcl =0;
                 $scope.totalteusAmtAcl = 0;
                 
                 $scope.totald20teusAct =0;
                 $scope.totald40teusAct = 0;
                 $scope.totalr40teusAct =0;
                 $scope.totalteusAmtAct = 0;
                 
                 $scope.totald20teusOut =0;
                 $scope.totald40teusOut = 0;
                 $scope.totalr40teusOut =0;
                 $scope.totalteusAmtOut = 0;
                 
                 $scope.totald20teusVar =0;
                 $scope.totald40teusVar = 0;
                 $scope.totalr40teusVar =0;
                 $scope.totalteusAmtVar = 0;
                 
                 $scope.totald20teusVarOut =0;
                 $scope.totald40teusVarOut = 0;
                 $scope.totalr40teusVarOut =0;
                 $scope.totalteusAmtVarOut = 0;
  
			 for(let i=0;i<result.localDtls.length;i++){
	            	
	            	 result.localDtls[i].vard20   =  parseInt(getNum(result.localDtls[i].dry20outlook)) - parseInt(getNum(result.localDtls[i].d20teus));
	            	 result.localDtls[i].vard40h  = parseInt(getNum(result.localDtls[i].dry40outlook)) - parseInt(getNum(result.localDtls[i].d40teus)) ;
	            	 result.localDtls[i].varr40h  = parseInt(getNum(result.localDtls[i].reeferoutlook)) - parseInt(getNum(result.localDtls[i].r40teus));
	            	 result.localDtls[i].varteus  = parseInt(getNum(result.localDtls[i].teusoutlook)) - parseInt(getNum(result.localDtls[i].totalTeus));
	            	
	            	 result.localDtls[i].vardry20outlook   =parseInt(getNum(result.localDtls[i].actd20))- parseInt(getNum(result.localDtls[i].dry20outlook));
	            	 result.localDtls[i].vardry40outlook  = parseInt(getNum(result.localDtls[i].actd40h))- parseInt(getNum(result.localDtls[i].dry40outlook))  ;
	            	 result.localDtls[i].varreeferoutlook  = parseInt(getNum(result.localDtls[i].actr40h))- parseInt(getNum(result.localDtls[i].reeferoutlook));
	            	 result.localDtls[i].varteusoutlook  = parseInt(getNum(result.localDtls[i].actteus)) - parseInt(getNum(result.localDtls[i].teusoutlook));
	            	
	            	
	             $scope.totald20teusAcl +=parseInt(getNum(result.localDtls[i].d20teus));
                 $scope.totald40teusAcl += parseInt(getNum(result.localDtls[i].d40teus));
                 $scope.totalr40teusAcl +=parseInt(getNum(result.localDtls[i].r40teus));
                 $scope.totalteusAmtAcl += parseInt(getNum(result.localDtls[i].totalTeus));
                 
                 $scope.totald20teusOut +=parseInt(getNum(result.localDtls[i].dry20outlook));
                 $scope.totald40teusOut += parseInt(getNum(result.localDtls[i].dry40outlook));
                 $scope.totalr40teusOut += parseInt(getNum(result.localDtls[i].reeferoutlook));
                 $scope.totalteusAmtOut += parseInt(getNum(result.localDtls[i].teusoutlook));
                 
                 $scope.totald20teusAct +=parseInt(getNum(result.localDtls[i].actd20));
                 $scope.totald40teusAct += parseInt(getNum(result.localDtls[i].actd40h));
                 $scope.totalr40teusAct += parseInt(getNum(result.localDtls[i].actr40h));
                 $scope.totalteusAmtAct += parseInt(getNum(result.localDtls[i].actteus));
                 
                 $scope.totald20teusVar +=parseInt(getNum(result.localDtls[i].vard20));
                 $scope.totald40teusVar += parseInt(getNum(result.localDtls[i].vard40h));
                 $scope.totalr40teusVar +=parseInt(getNum(result.localDtls[i].varr40h));
                 $scope.totalteusAmtVar += parseInt(getNum(result.localDtls[i].varteus));
                 
                 $scope.totald20teusVarOut +=parseInt(getNum(result.localDtls[i].vardry20outlook));
                 $scope.totald40teusVarOut += parseInt(getNum(result.localDtls[i].vardry40outlook));
                 $scope.totalr40teusVarOut +=parseInt(getNum(result.localDtls[i].varreeferoutlook));
                 $scope.totalteusAmtVarOut += parseInt(getNum(result.localDtls[i].varteusoutlook));
	           
	            } 
	            	
	             $scope.totald20teusAcl = $scope.totald20teusAcl;
                 $scope.totald40teusAcl = $scope.totald40teusAcl;
                 $scope.totalr40teusAcl = $scope.totalr40teusAcl;
                 $scope.totalteusAmtAcl = $scope.totalteusAmtAcl;
                 $scope.totald20teusAct = $scope.totald20teusAct;
                 $scope.totald40teusAct = $scope.totald40teusAct;
                 $scope.totalr40teusAct = $scope.totalr40teusAct;
                 $scope.totalteusAmtAct = $scope.totalteusAmtAct;
                 $scope.totald20teusOut = $scope.totald20teusOut;
                 $scope.totald40teusOut = $scope.totald40teusOut;
                 $scope.totalr40teusOut = $scope.totalr40teusOut;
                 $scope.totalteusAmtOut = $scope.totalteusAmtOut;
                 $scope.totald20teusVar = $scope.totald20teusVar;
                 $scope.totald40teusVar = $scope.totald40teusVar;
                 $scope.totalr40teusVar = $scope.totalr40teusVar;
                 $scope.totalteusAmtVarOut = $scope.totalteusAmtVarOut;
                 $scope.totald20teusVarOut = $scope.totald20teusVarOut;
                 $scope.totald40teusVarOut = $scope.totald40teusVarOut;
                 $scope.totalr40teusVarOut = $scope.totalr40teusVarOut;
                 $scope.totalteusAmtVarOut = $scope.totalteusAmtVarOut;
	            
	          $scope.amountvariation ();
	          
        
     }).error(function(data) {
         console.log("data" + data);
     });
 }
 



$scope.amountvariation = function(){
		   
   $scope.vartotald20 =0;
   $scope.vartotald40 = 0;
   $scope.vartotalr40 =0;
   $scope.vartotalAmt=0;
   
		  /*$scope.vartotald20 = $scope.totald20teus -  $scope.totald20teusTA  ;
		  $scope.vartotald40 = $scope.totald40teus - $scope.totald40teusTA; 
		  $scope.vartotalr40 = $scope.totalr40teus - $scope.totalr40teusTA ;
		  $scope.vartotalAmt = totalAmt - totalteusAmtTA;*/
		  
		  
		  $scope.vartotald20 = $scope.totald20teusTA -  $scope.totald20teus;
		  $scope.vartotald40 = $scope.totald40teusTA - $scope.totald40teus; 
		  $scope.vartotalr40 = $scope.totalr40teusTA - $scope.totalr40teus ;
		  $scope.vartotalAmt = $scope.totalteusAmtTA - $scope.totalAmt;
	   }        
	   

  function getNum(val) {


		if (isNaN(val) || val == "" || val == null || val == undefined) {
			return 0;
		}
		return val;
	}
	
	    
	});



app.controller('popupCtrl', function($scope, $rootScope,sharedProperties,logger,$http,$filter, $location,$stateParams, validationService, 
    toaster, $window,ngDialog, $timeout) {
    
	         $scope.yes = function(){
			   $scope.rowCollection1=[]; 
			   $scope.outLookMap=[];
			   $scope.territory.podregion="";	
			   $scope.totald20teus =0;
               $scope.totald40teus = 0;
               $scope.totalr40teus =0;
               $scope.totalAmt =0;
               $scope.totald20teusTA =0;
               $scope.totald40teusTA = 0;
               $scope.totalr40teusTA =0;
               $scope.totalteusAmtTA = 0;
               $scope.totalteus = 0;
               $scope.vartotald20 =0;
               $scope.vartotald40 = 0;
               $scope.vartotalr40 =0;
               $scope.vartotalAmt=0;
     	       $location.url('crm/territoryAllocationAdd');
     	       ngDialog.close();
     	       
     	     }
     	     
             $scope.cancel= function(){
     	        ngDialog.close();
     	        //$state.go('app.crm.territoryallc.territoryAllocationList');
     	        $location.url('crm/territoryAllocationList');
     	     }
	
});    



    
    
    

