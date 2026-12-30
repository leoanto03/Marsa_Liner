'use strict';

app.controller('salesplancalendListCtrl',function($scope, $timeout, $state, $http, ngDialog, logger,$location, $controller, $injector, sharedProperties,toaster, $rootScope, $stateParams, $filter, validationService) {

	$scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.isEdit = false;
    $scope.weekList = [];
    $scope.regionlist =[];
    $scope.custmerList = [];
    $scope.countryList =[];
    
    $scope.add = function() {
   	 $state.go('app.crm.salesplancalend.add',{tenantid:$stateParams.tenantid});
   };
    
   
   $scope.plancalen = {
   		    region:'',
   		    territoryCode : '',
   		    country:'',
			year:'',
			month : '',
			created_by: '',
			created_date : '',
		    modified_by: '',
			modified_date: '',
			location : '',
			week:''	 ,
			formCode:'F6097',
			agentCode:'',
			userId:'',
			propertyCode:''
			
		    }	
   
   $scope.plancalenweek = {
  		    region:'',
  		    territoryCode : '',
  		    country:'',
			year:'',
			month : '',
			created_by: '',
			created_date : '',
		    modified_by: '',
			modified_date: '',
			location : '',
			week:''	 ,
			
		    }	
   
   //Region List  
   $http.get('app/commonUtility/regionList').success(function(datas) {
	   	console.log(datas);
	       $scope.regionlist = datas.regionlCommonUtilityBean;
	   });
   
      $scope.monList = [
	     {id: '1', text: 'JAN'},
	     {id: '2', text: 'FEB'},
	     {id: '3', text: 'MAR'},
	     {id: '4', text: 'APR'},
	     {id: '5', text: 'MAY'},
	     {id: '6', text: 'JUN'},
	     {id: '7', text: 'JUL'},
	     {id: '8', text: 'AUG'},
	     {id: '9', text: 'SEP'},
	     {id: '10', text: 'OCT'},
	     {id: '11', text: 'NOV'},
	     {id: '12', text: 'DEC'}
	 
	  ];

   /*    $scope.yrList = [
	     {id: '2022', text: '2022'},
	     {id: '2023', text: '2023'},
	     {id: '2024', text: '2024'},
	     {id: '2025', text: '2025'},
	     {id: '2026', text: '2026'},
	     {id: '2027', text: '2027'}

	 
	  ];*/

       $http.get($stateParams.tenantid+'/app/commonUtility/getYearList').success(function(data) {
    	  	
  		 $scope.yrList = data;
    
    	});
       
     $scope.typeList = [
    	{id: 'Cold', text: 'Cold'},
 	    {id: 'Hot', text: 'Hot'},
 	    {id: 'Negotiation', text: 'Negotiation'},
 	    {id: 'Collection', text: 'Collection'}
 	 
	  ];
 
 $scope.reset = function(){
	 $scope.plancalen.year='',
	 $scope.plancalen.month= '',
	 $scope.plancalen.created_by= '',
	 $scope.plancalen.created_date = '',
	 $scope.plancalen.modified_by= '',
	 $scope.plancalen.modified_date= '',
	 $scope.plancalen.week='', 
	 $scope.plancalen.formCode='F6097',
	 
	 $('#weeksearch').multiselect('deselectAll', false);
     $('#weeksearch').multiselect('updateButtonText');
     $("#weeksearch").multiselect('rebuild');
     $scope.search();
 }
  
  $scope.currentYear=new Date().getFullYear();
	$scope.plancalen.year = $scope.currentYear.toString();
  
//Country
	$scope.$watch('plancalen.region',function(newValue, oldValue) {
		if (newValue != ''&& newValue != undefined) {
			$http.get('app/territory/countryList?region='+ newValue).success(
					function(datas) {
						$scope.regionval = newValue;
						$scope.countryList = datas;

					})
		} 
	   });
//    /$scope.portList = [];
    $scope.$watch('plancalen.country',function(newValue, oldValue) {
		if (newValue != ''&& newValue != undefined) {
			
				if($scope.plancalen.propertyCode!='AC'&&$scope.plancalen.propertyCode!='TC'&&$scope.plancalen.propertyCode!='LC'){
					
					$http.get( 'app/territory/portListRegBased?region='+$scope.regionval +'&country='+newValue).success(
				function(datas) {
					$scope.portList = datas.portList;

				})
				}
				
	} 
});
    
    
  ///weeklist
	
  	for (var i = 1; i <= 53; i++) {
        var week = {};
        if (i < 10) {
            week.id =  + i;
        } else {
            week.id = '' + i;
        }
        week.text = '' + i;
        $scope.weekList.push(week);
        
        $timeout(function() { 
          	 $("#weeksearch").multiselect({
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
    }	
				
				
	//EXPORT PDF
	$scope.exportPDF = function() {

		$http.post('app/preplan/ExportPDF', $scope.plancalen).success(function(response) {

			if (response) {
				;
				$("#pdfReportDownload").bind('click', function() {

				});
				$('#pdfReportDownload').simulateClick('click');
				logger.logSuccess("Exported successfully!");
			} else {
				logger.logError(response.message);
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
		
	$scope.dateview = false;

	$scope.weekfilter=function(row,type){
    	var values = row.weeklyList;
    	var countryvalues="";
    	$scope.plancalen.week ='';
    	$scope.plancalenweek.week = '';
    	if(values!=undefined){
    		for(var i=0;i<values.length;i++){
    			if(countryvalues==""){
    				countryvalues=""+values[i].id;
    			}else{
    				countryvalues+=","+values[i].id;
    			}
    			
    		}
    		countryvalues += "";
    		
    		if(type=='Calender'){
    			
    			$scope.plancalen.week  = countryvalues;
    		}else{
    			$scope.plancalen.week  = countryvalues;
    		}
    		
    	}
    	
		
    }
	
	
	
	  $scope.empId = $('#empId').val();
	  $scope.plancalen.userId = $scope.empId ;
	
	///Search
	 $scope.search = function(plancalen) {
     	$scope.rowCollection = [];
     	
    	$http.post('app/preplan/list', $scope.plancalen).success(function(response) {
			if (response.list.length>0) {
				$scope.rowCollection = response.list;
			} else {
				$scope.rowCollection =[];
				 logger.logError("Data not found.");
			}
		});
     	
     /*	
     	$http.post('app/territory/listTerritoryUsers', $scope.plancalen).success(function(response) {
			
			if(response.success){
				
				$scope.plancalen.region=response.userInfoBean.region;
				$scope.propertyCode=response.propertycode;
				$scope.plancalen.propertyCode=response.propertycode;
				$scope.regionval = response.userInfoBean.region;
				if(response.propertycode=='TC'){
					 $scope.TCFlag=true;
					
					 $scope.plancalen.country=response.userInfoBean.country;
					 $scope.plancalen.location=response.userInfoBean.location;
					 $scope.plancalen.proTerritoryCode=response.userInfoBean.territoryCode;
					 $scope.portList =response.portList;
				}
				else if(response.propertycode=='LC'){
					 $scope.LCFlag=true;
					
					 $scope.plancalen.country=response.userInfoBean.country;					 
					 $scope.plancalen.location=response.userInfoBean.location;
					 //$scope.plancalen.proTerritoryCode=response.userInfoBean.territoryCode;
					 $scope.portList =response.portList;
					 	
				}
				else if (response.propertycode=='CC'){
						
					 $scope.CCFlag=true;
					
					$scope.plancalen.country=response.userInfoBean.country;
						//$scope.territory.location=response.userInfoBean.location;
						//$scope.territory.territoryCode=response.userInfoBean.territoryCode;
					
					$http.post($stateParams.tenantid+'/app/territory/countryListProperty', $scope.plancalen).success(function(response) {
						
						if(response.success==true){
							
							$scope.countryList = response.conPropList;
						}
					
					});
					

					
				}
				else if (response.propertycode=='AC'){
						
					 $scope.ACFlag=true;
					
					$scope.plancalen.country=response.userInfoBean.country;
					$scope.plancalen.agentCode=response.userInfoBean.agentCode;
					
					$http.post($stateParams.tenantid+'/app/territory/agentLocList', $scope.plancalen).success(function(response) {
					
					if(response.success==true){
					
						$scope.portList = response.agentLocList;
					}
						
					})
					
					
				}
				else if(response.propertycode=='RC'){
					
					 $scope.RCFlag=true;
					  							 
							$http.post($stateParams.tenantid+'/app/territory/regList', $scope.plancalen).success(function(response) {
								
								if(response.success==true){
								
									$scope.regionlist = response.regPropList;
								}
						})
				}
		
     	$http.post($stateParams.tenantid+'/app/preplan/list', $scope.plancalen).success(function(response) {
				if (response.list.length>0) {
					$scope.rowCollection = response.list;
				} else {
					$scope.rowCollection =[];
					 logger.logError("Data not found.");
				}
			});
     	
			}
			});*/
     };
     
   $scope.search(); 
   
   $scope.getSearch=function(){
	   
	  	$http.post('app/preplan/list', $scope.plancalen).success(function(response) {
			if (response.list.length>0) {
				$scope.rowCollection = response.list;
			} else {
				$scope.rowCollection =[];
				 logger.logError("Data not found.");
			}
		});
	   
   }
   
   //edit
   $scope.editRow = function (calCode,prePlanId){
       
       $state.go('app.crm.salesplancalend.salesplancalendEdit',{calCode:calCode,prePlanId:prePlanId});
   }

   
   
   //POST PLAN NAVIGATION
   //edit
     $scope.updateCalen = function (postPlanId)
     {
    	 $location.url('/salescall/edit?salescallAutoId='+postPlanId);
	  
     }

     
/*     {
         
  	   $location.url($stateParams.tenantid+'/crm/salesplancalend/Edit='+postPlanId);
     }
     */
     
  	
	
   });

