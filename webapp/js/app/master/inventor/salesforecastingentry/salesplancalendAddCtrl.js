app.controller('salesplancalendAddCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog,
        utilsService,$state,sharedProperties,$window,$stateParams,toaster,validationService, $timeout ) {

	
    $scope.isEdit = false;
    $scope.weekList = [];
    $scope.regionlist =[];
    $scope.custmerList = [];
    $scope.countryList =[];
    $scope.portList = [];
    $scope.customerDropList1=[];
    
    $scope.TCFlag=false;
    $scope.LCFlag=false;
    $scope.CCFlag=false;
    $scope.ACFlag=false;
    $scope.RCFlag=false;
    
    $scope.salescalen = {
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
			salescalenDtl : [],
			formCode:'F3840',
			agentCode:'',
			userId:'',
		    }	
    
    $scope.salescalenweek = {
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
			week:''	        
		    		}	
     //Region List  
    $http.get('app/commonUtility/regionList').success(function(datas) {
	   	console.log(datas);
	       $scope.regionlist = datas.regionlCommonUtilityBean;
	   });
    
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
 
       $scope.yrList = [
	     {id: '2022', text: '2022'},
	     {id: '2023', text: '2023'},
	     {id: '2024', text: '2024'},
	     {id: '2025', text: '2025'},
	     {id: '2026', text: '2026'},
	     {id: '2027', text: '2027'},
	     {id: '2028', text: '2028'}

	 
	  ];
 
   $scope.typeList = [
	    {id: 'Cold', text: 'Cold'},
	    {id: 'Hot', text: 'Hot'},
	    {id: 'Negotiation', text: 'Negotiation'},
	    {id: 'Collection', text: 'Collection'}
   	 
	  ];
   
   
   $scope.empId = $('#empId').val();
   

   
   $http.post($stateParams.tenantid+'/app/territory/listTerritoryUsers', $scope.salescalen).success(function(response) {
		
		if(response.success){
			
			$scope.salescalen.region=response.userInfoBean.region;
			$scope.propertyCode=response.propertycode;
			$scope.regionval = response.userInfoBean.region;
			if(response.propertycode=='TC'){
				 $scope.TCFlag=true;
				
				$scope.salescalen.country=response.userInfoBean.country;
				$scope.salescalen.location=response.userInfoBean.location;
				//$scope.territoryCode=response.userInfoBean.territoryCode;
				$scope.salescalen.territoryCode=response.userInfoBean.territoryCode;
				 $scope.portList =response.portList;
				
			}
			else if(response.propertycode=='LC'){
				 $scope.LCFlag=true;
					
				 $scope.salescalen.country=response.userInfoBean.country;
				// $scope.salescalen.location=response.userInfoBean.location;
				 //$scope.plancalen.proTerritoryCode=response.userInfoBean.territoryCode;
				 $scope.portList =response.portList;
			}
			else if (response.propertycode=='CC'){
					
				 $scope.CCFlag=true;
				
				$scope.salescalen.country=response.userInfoBean.country;
				//$scope.territory.location=response.userInfoBean.location;
				//$scope.territory.territoryCode=response.userInfoBean.territoryCode;
				
				$http.post('app/territory/countryListProperty', $scope.salescalen).success(function(response) {
					
					if(response.success==true){
						
						$scope.countryList  = response.conPropList;
					}
				
				});
				

				
			}
			else if (response.propertycode=='AC'){
					
				 $scope.ACFlag=true;
				
				$scope.salescalen.country=response.userInfoBean.country;
				$scope.salescalen.agentCode=response.userInfoBean.agentCode;
				$scope.salescalen.propertyCode=response.propertycode;
				
				$http.post($stateParams.tenantid+'/app/territory/agentLocList', $scope.salescalen).success(function(response) {
				
				if(response.success==true){
				
					$scope.agentPortList = response.agentLocList;
				}
					
				})
				
				
			}
			else if(response.propertycode=='RC'){
				
				 $scope.RCFlag=true;
				  							 
					$http.post($stateParams.tenantid+'/app/territory/regList', $scope.salescalen).success(function(response) {
						
						if(response.success==true){
							
						 	
							   		$scope.regionlist =  response.regPropList;
							   	}
						
				})
			}
			
			
		
		}
		
	});
   
   
    ///next month date 
    $scope.currentYear=new Date().getFullYear();
    
	 var d = new Date();
	 var monthId = d.getMonth()+1;
	 var monthName = d.toLocaleString('default', { month: 'short' })
	
	 var next=new Date(d.getFullYear(), d.getMonth() + 1, 1);
	 console.log(next);
	 
	 var nextMonthId = d.getMonth()+2;
	 console.log(monthId.toString());
	 var nextMonthName = next.toLocaleString('default', { month: 'short' })
	
	  Date.prototype.getWeek = function() {
                 var dt = new Date(this.getFullYear(),0,1);
                 return Math.ceil((((this - dt) / 86400000) + dt.getDay()+1)/7);
          };
         var currentWeekNumber = d.getWeek();
         console.log(currentWeekNumber);
	
	 if($scope.isEdit == false){
	 $scope.salescalen.year = $scope.currentYear.toString();
	 }
    
	 $scope.modifiedMonthList=[ 
		          {  id : monthId.toString(),text: monthName.toString()},
		          {  id : nextMonthId.toString(),text: nextMonthName.toString()}
		          ];
	 console.log($scope.modifiedMonthList);
	 
	 $scope.calTotalTues =function(meetDate ,index) {
		 
		 var mydate = moment(meetDate, 'DD/MM/YYYY'); 

		//format that date into a different format
		moment(mydate).format("MM/DD/YYYY");
		 
		 
		 //define a variable and fetch the input from HTML form
         var dateinput = mydate;

        //create a date object variable to store the date values
         var date1 = new Date(dateinput);
 
      //find the year of the current date
       var oneJan =  new Date(date1.getFullYear(), 0, 1); 
  
       // calculating number of days in given year before the given date 
       var numberOfDays =  Math.floor((date1 - oneJan) / (24 * 60 * 60 * 1000)); 
  
       // adding 1 since to current date and returns value starting from 0 
       var result = Math.ceil(( date1.getDay() + 1 + numberOfDays) / 7); 
       
       
			
			
			$scope.salescalen.salescalenDtl[index].week  =result;
		 
	 };
	 
	 

//Country
	$scope.$watch('salescalen.region',function(newValue, oldValue) {
		if (newValue != ''&& newValue != undefined) {
			$http.get('app/territory/countryList?region='+ newValue).success(
					function(datas) {
						$scope.regionval = newValue;
						$scope.countryList = datas;

					})
		} 
	   });

      $scope.$watch('salescalen.country',function(newValue, oldValue) {
			if (newValue != ''&& newValue != undefined) {
				
				//$scope.salescalen.location='';
				/*$http.get($stateParams.tenantid+ '/app/territory/portListRegBased?region='+$scope.regionval +'&country='+newValue).success(
										function(datas) {
											$scope.portList = datas.portList;

										});*/
				
				if($scope.propertyCode!='TC'&& $scope.propertyCode!='LC'){
				$http.get( 'app/territory/portListRegBased?region='+$scope.regionval +'&country='+newValue).success(function(datas) {
					
					if($scope.propertyCode!='AC'){
						$scope.portList = datas.portList;
					}else{
						$scope.portList = $scope.agentPortList;
					}
					//$scope.portList = datas.commonUtilityBean;
				})
			}
				
		            	} 
		      });
      
      $scope.$watch('salescalen.location',function(newValue, oldValue) {
			if (newValue != ''&& newValue != undefined) {
				
				
				if($scope.propertyCode!='TC'){
			$http.get('app/territory/territoryLocation?location='+ newValue).success(
						function(datas) {
							$scope.territoryList = datas;
							$scope.salescalen.territoryCode = $scope.territoryCode;


						})
						
				}
						
			/*$http.get($stateParams.tenantid	+ '/salesPlan/getSelectivityNew').success(function(datas) {
				//$scope.salespersonList = datas.selectivitybeanAgentList;
				$scope.territoryList = datas.selectivitybeanAgentList;
			})*/
				
		            	} 
		      });
					  
///weeklist
		
      $scope.weekList = [
 	     {id: '1', text: '1'},
 	     {id: '2', text: '2'},
 	     {id: '3', text: '3'},
 	     {id: '4', text: '4'},
 	     {id: '5', text: '5'},
 	     {id: '6', text: '7'},
 	     {id: '8', text: '8'},
 	     {id: '9', text: '9'},
 	     {id: '10', text: '10'},
	     {id: '11', text: '11'},
	     {id: '12', text: '12'},
	     {id: '13', text: '13'},
	     {id: '14', text: '14'},
	     {id: '15', text: '15'},
	     {id: '16', text: '16'},
	     {id: '17', text: '17'},
	     {id: '18', text: '18'},
	     {id: '19', text: '19'},
	     {id: '20', text: '20'},
	     {id: '21', text: '21'},
	     {id: '22', text: '22'},
	     {id: '23', text: '23'},
	     {id: '24', text: '24'},
	     {id: '25', text: '25'},
	     {id: '26', text: '26'},
	     {id: '27', text: '27'},
	     {id: '28', text: '28'},
	     {id: '29', text: '29'},
	     {id: '30', text: '30'},
	     {id: '31', text: '31'},
	     {id: '32', text: '32'},
	     {id: '33', text: '33'},
	     {id: '34', text: '34'},
	     {id: '35', text: '35'},
	     {id: '36', text: '36'},
	     {id: '37', text: '37'},
	     {id: '38', text: '38'},
	     {id: '39', text: '39'},
	     {id: '40', text: '40'},
	     {id: '41', text: '41'},
	     {id: '42', text: '42'},
	     {id: '43', text: '43'},
	     {id: '44', text: '44'},
	     {id: '45', text: '45'},
	     {id: '46', text: '46'},
	     {id: '47', text: '47'},
	     {id: '48', text: '48'},
	     {id: '49', text: '49'},
	     {id: '50', text: '50'},
	     {id: '51', text: '51'},
	     {id: '52', text: '52'},
	     {id: '53', text: '53'}

 	 
 	  ];
  	
  	$(document).ready(function() {
  $('selectivity').attr('autocomplete', 'off');
});

    ///Customer List    
      $http.get( 'app/preplan/getCustomer').success(function(data1) {
			$scope.customerDropList1 = data1;
			console.log($scope.customerDropList1);
		});
      

    $scope.cancel = function() {
        $state.go('app.crm.salesplancalend.list',{tenantid:$stateParams.tenantid});
    };
    
    
    ///DTL LIST
	$scope.tempLocalDtl = {
			meetDate:'',
			territoryCodeDtl : '',
			customer:'',
			customerName : '',
			customerType : '',
			activity:'',
			locationDtl : '',
			objective:'',
			mode:'',
			appointment:'',
			planTimeSlot:'',
	     	select : false,
	     	postplanstatus : false,
	     	week:''	 
		
		}	
	
	$scope.addCalenRow = function(index) {
		   $scope.valueadd=true;
//		   alert($scope.valueadd);
		  var tmp=angular.copy($scope.tempLocalDtl);
		   $scope.salescalen.salescalenDtl.push(tmp);
		   
		   for (var i=0;i< $scope.salescalen.salescalenDtl.length;i++){
   			
   			$scope.salescalen.salescalenDtl[i].territoryCodeDtl  = $scope.salescalen.territoryCode;
   			
   	//		$scope.salescalen.salescalenDtl[i].week  =currentWeekNumber;
   		}
		    

	}
	   
		$scope.addCalenRow();

		


	$scope.removeCalenRow =function(){
		//ngDialog.openConfirm().then(function() {
			var tmpDelList = [];
			for(var i=$scope.salescalen.salescalenDtl.length-1;i>=0;i--){
				if($scope.salescalen.salescalenDtl[i].select==true){
					tmpDelList.push($scope.salescalen.salescalenDtl[i]);
					$scope.salescalen.salescalenDtl.splice(i, 1);
				}
			}
		//})
	}
	 
	 $scope.new='New';
	 $scope.existing='Existing';
	 
    $scope.newList = [
	     {id: 'Existing', text: 'Existing'},
	     {id: 'New', text: 'New'},
	   ];
    
    $scope.actvityList = [
    	{ id : ' Shipper',  text : ' Shipper' }, 
    	{ id : ' Consignee',  text : ' Consignee'  }, 
    	{ id : 'Notify Party',   text : 'Notify Party' }, 
    	{ id : 'Agreement Party', text : 'Agreement Party' }, 
    	{ id : 'JV Partner', text : 'JV Partner' }
	  /*  { id : 'Indentor',  text : 'Indentor'  },
	    { id : 'Others',  text : 'Others' }*/
   	 
	   ];
    
    $scope.modeList = [
    	{id: 'Phone', text: 'Phone'},
    	{id: 'Direct Meet', text: 'Direct Meet'},
    	{id: ' Business Entertainment', text: ' Business Entertainment'},
    	{id: ' Business courtesy ', text :' Business courtesy '}
	   ];
    
    $scope.appoinmentList = [
	     {id: 'Walk in', text: 'Walk in'},
	     {id: 'Appoinment', text: 'Appointment'},
	   ];
    
    $scope.timeList = [
    	 {id: '< 9   A.M.', text: '< 9   A.M.'},
	     {id: '9-10  A.M.', text: '9-10  A.M.'},
	     {id: '10-11 A.M.', text: '10-11 A.M.'},
	     {id: '11-12 A.M.', text: '11-12 A.M.'},																					
	     {id: '12-1  P.M.', text: '12-1  P.M.'},
	     {id: '2-3   P.M.', text: '2-3   P.M.'},
	     {id: '3-4   P.M.', text: '3-4   P.M.'},
	     {id: '4-5   P.M.', text: '4-5   P.M.'},
	     {id: '5- 6  P.M.', text: '5- 6  P.M.'},
	     {id: '> 6   P.M.', text: '> 6   P.M.'},
	    ];
    
    
    $scope.objectiveList = [
        {id: 'Introduction / Presentation', text: 'Introduction / Presentation'},
       {id: 'Service Requirement', text: 'Service Requirement'},
       {id: 'Offer Rates', text: 'Offer Rates'},
       {id: 'Negotiations', text: 'Negotiations'},
       {id: 'Collection Follow up', text: 'Collection Follow up'},
       {id: 'Courtesy call', text: 'Courtesy call'}
     ];
    

    $scope.$watch('salescalen.territoryCode', function (newValue, oldValue) {
    	
    	if (newValue != undefined &&  newValue != null  && newValue != "") {
    		
    		
    		if($scope.propertyCode=="TC"){
    			
    			for (var i=0;i< $scope.salescalen.salescalenDtl.length;i++){
        			if (calCode == undefined && prePlanId == undefined) {
    				$scope.salescalen.salescalenDtl[i].territoryCodeDtl  =newValue;
           				}
        			
        			
        		}
        		 
    		}else{
	
	var changeValue='';
	for(var k=0;k< $scope.territoryList.length;k++){
		if($scope.territoryList[k].id==newValue){
			changeValue=$scope.territoryList[k].text;
		}
	}
    		
    		for (var i=0;i< $scope.salescalen.salescalenDtl.length;i++){
    			if (calCode == undefined && prePlanId == undefined) {
				$scope.salescalen.salescalenDtl[i].territoryCodeDtl  =changeValue;
       				}
    			
    			
    		}
    		 
    		
    		}
    	}
    	
    	
       ///Customer List    
    /*  $http.get($stateParams.tenantid+ '/app/preplan/getCustomerTerr?terrCode='+newValue).success(function(data1) {
			$scope.customerDropList1 = data1;
			console.log($scope.customerDropList1);
		});*/
      
      
      ///Customer List    
  /*    $http.get('app/territory/getCustomerTerr?terrCode='+newValue).success(function(data1) {
			$scope.customerDropList1 = data1;
			console.log($scope.customerDropList1);
		});*/
    	
    });
    
//    for (var i=0;i< $scope.salescalen.salescalenDtl.length;i++){
//		
//		$scope.salescalen.salescalenDtl[i].week  =currentWeekNumber;
//		
//	}
	
    
 //Save
    $scope.saveCalen = function(salesPlanForm,salescalen) {
 	   if (new validationService().checkFormValidity(salesPlanForm)) {
 		   
 		  $scope.salescalen.salescalenDtl;
			 var test;
	          if($scope.salescalen.salescalenDtl.length>0){
	     	 for(var i=0;i< $scope.salescalen.salescalenDtl.length;i++){
		
		if($scope.salescalen.salescalenDtl[i].meetDate != null && $scope.salescalen.salescalenDtl[i].meetDate != '' ){
	     			if(test == null && test == undefined){
						test = "true";
					}else{
						test = test + "," + "true";
					}
	     		} else{
	     			 logger.logError("Row ("+(i+1)+") Call Date Should not be Empty");
	     			  //$scope.saveButtonDisble = false;
	     			if(test == null && test == undefined){
						test = "false";
					}else{
						test = test + "," + "false";
					}

	     		}
	     		 
	     		if($scope.salescalen.salescalenDtl[i].customerName != null && $scope.salescalen.salescalenDtl[i].customerName != '' ){
	     			if(test == null && test == undefined){
						test = "true";
					}else{
						test = test + "," + "true";
					}
	     		} else{
	     			 logger.logError("Row ("+(i+1)+") Customer Should not be Empty");
	     			  //$scope.saveButtonDisble = false;
	     			if(test == null && test == undefined){
						test = "false";
					}else{
						test = test + "," + "false";
					}

	     		}

	     	 }
	          }
	          
	         var check =  test.split(",").includes("false") ? false : true ;
			console.log(check);
			if(check == true){
          	$http.post('app/preplan/save', $scope.salescalen).success(function(result) {
                     
                        if (result.success == true) {
                           logger.logSuccess("Saved Successfully!");
                           $scope.cancel();
                           

                        } else {
                     	   if(result.message!="" && result.message!=null){
                     		   logger.logError(result.message);
                     	   }else{
                     		   logger.logError("Error in save");
                     	   }
                            
                          
                           
                        }
          	
                      
                    });
 	   }
          	}
          	else {
                 toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(salesPlanForm.$validationSummary), 5000, 'trustedHtml');
             }
       };    
     //Fetch Values
       var calCode = $state.params.calCode;
       var prePlanId = $state.params.prePlanId;
       if (calCode == undefined && prePlanId == undefined) {

       } else {

           $http.get('app/preplan/edit?calCode=' +calCode +'&prePlanId=' +prePlanId).success(function(result) {
          	 
               if (result.isEdit == false) {
                   logger.logError("Please Try Again");
               } else {

              	 $scope.salescalen=result.prePlanBean;
              	//$scope.salescalen.location = result.prePlanBean.location;
              	 $scope.salescalen.salescalenDtl=result.salescalenDtl;
              	console.log($scope.salescalen.territoryCode);
              	$scope.TerritoryCode = $scope.salescalen.territoryCode;
              	console.log("TerritoryCode  :"+ $scope.TerritoryCode);


              	 
              	 $scope.isEdit=true;
              	 
              	if($scope.isEdit === true) {
           		  if ($scope.TerritoryCode) {
           		    $http.get('app/territorySales/getTerritory_Allocation_code?Territory_code=' + $scope.TerritoryCode)
           		      .success(function(response) {
           		        $scope.Territory_Allocation_code = response.territory_Allocation_code;
           		      // $scope.salescallAdd.Territory_Allocation_code =response.territory_Allocation_code;

           		        if ($scope.Territory_Allocation_code) {
           		          $http.get('app/territorySales/preplanviewTerritoryDetails?taCode=' + $scope.Territory_Allocation_code + '&Territory_code=' + $scope.TerritoryCode)
           		            .success(function(result) {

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
           			                  row[container.containerType + '_entered']   = container.actual;
           			                        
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
           		            .error(function(err) {
           		              console.error("Error loading edit data:", err);
           		            });
           		        }
           		      })
           		      .error(function(err) {
           		        console.error("Error fetching Territory_Allocation_code:", err);
           		      });
           		  }
           		}
             	
               }
           }).error(function(data) {
               console.log("data" + data);
           });
       }

       
       $http.get('app/commonUtility/containerTypeList').success(function(datas) {
        	console.log(datas);
           $scope.containerTypelist = datas.containerTypelCommonUtilityBean; 
            
         
    		
        });
    
  
    
    app.controller('tableCtrlIN', function($scope, $http, $filter, logger, $stateParams) {
		$scope.$watch('salescalen.salescalenDtl[trIndex].customerName', function(newValue, oldValue) {
			if (calCode == undefined && prePlanId == undefined) {

               $scope.newFlag=false;
			$scope.salescalen.salescalenDtl[$scope.trIndex].customer='';
			if (newValue != null && newValue != '') {
				const myArray = newValue.split("-", 2);
				console.log(myArray);
				//$scope.salescalen.salescalenDtl[$scope.trIndex].customer  = myArray[0];
				for(var j=0;j<$scope.customerDropList1.length;j++){
					if($scope.customerDropList1[j].customerName==newValue){
				$scope.salescalen.salescalenDtl[$scope.trIndex].customer=myArray[0];
				$scope.newFlag=true;
				} 
				}
				if($scope.newFlag){
					$scope.salescalen.salescalenDtl[$scope.trIndex].customerType="Existing";
				} else {
					$scope.salescalen.salescalenDtl[$scope.trIndex].customerType="New";
				}
//				$http.post($stateParams.tenantid+ '/app/territory/customer?customerName='+ newValue).success(function(data) {
//					
//					$scope.salescalen.salescalenDtl[$scope.trIndex].customer  = data[0].text;
//
//				});

			}

}


		});

	});
    
     
    
});
    	
 






