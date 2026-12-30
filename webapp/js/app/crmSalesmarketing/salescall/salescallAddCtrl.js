
app.controller('salescallAddCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog,
        utilsService,$state,sharedProperties,$window,$stateParams,toaster,validationService) {
	
	$scope.voyagedetailList=[];
    $scope.isEdit = false;
    $scope.regionlist =[];
    $scope.countryList =[];
    $scope.locationList = [];

$scope.salescallAdd={
		salescallAutoId: '',
		salescallHdrId: '',
		callNumber:'',
		customer:'',
		executive:'',
		personMet:'',
		typeOfCall:'',
		modeOfContact:'',
		designation:'',
		emailId:'',
		phoneNo : '',
		customerType:'',
		prePlanUpdate : false,
		region:'',
		country:'',
		location:'',
		year:'',
		month:'',
		week:'',
		type:'',
		existing:'',
		locationDtl:'',
		appointment:'',
		planTimeSlot:'',
		objdetailList:[{
			objective:'',
			salescallObjDate:null,
			nextCallDate:'',
			status:'',
			objRemarks:'',
			commodity:'',
			conditions:'',
			support:'',
			notSupport:'',
				visitDate: '',
				objdiscussionUpd : '',
				cargoType : '',
		}],
		expctddetailList:[{
			pol:'',
			pod:'',
			containerType:'',
			boxes:'',
			expectedOn:'',
		}]
}

$scope.tempvoyagedetailList={
		select:false,
		objective:'',
		salescallObjDate:null,
		nextCallDate:'',
		objRemarks:'',
		conditions:'',
		cargoType : '',
		objdiscussionUpd : '',
		status:'',
		commodity:'',
		support:'',
		notSupport:'',
}
$scope.tempvoyagedetailList1={
		select:false,
		pol:'',
		pod:'',
		containerType:'',
		cargoType : '',
		boxes:'',
		expectedOn:''
}

$scope.typeOfCallList = [
     {id: 'Cold', text: 'Cold'},
    {id: 'Hot', text: 'Hot'},
    {id: 'Negotiation', text: 'Negotiation'},
    {id: 'Collection', text: 'Collection'}
  ];
$scope.modeOfContactList = [
    {id: 'Phone', text: 'Phone'},
   {id: 'Direct Meet', text: 'Direct Meet'}
 ];
$scope.objectiveList = [
     {id: 'Introduction / Presentation', text: 'Introduction / Presentation'},
    {id: 'Service Requirement', text: 'Service Requirement'},
    {id: 'Offer Rates', text: 'Offer Rates'},
    {id: 'Negotiations', text: 'Negotiations'},
    {id: 'Collection Follow up', text: 'Collection Follow up'},
    {id: 'Courtesy call', text: 'Courtesy call'}
  ];
$scope.statusList = [
     {id: 'Success', text: 'Success'},
    {id: 'Fail', text: 'Fail'},
    {id: 'Pending', text: 'Pending'},
  ];

$scope.categoryList=[
	{ id : ' Shipper',  text : ' Shipper' }, 
	{ id : ' Consignee',  text : ' Consignee'  }, 
	{ id : 'Notify Party',   text : 'Notify Party' }, 
	{ id : 'Agreement Party', text : 'Agreement Party' }, 
	{ id : 'JV Partner', text : 'JV Partner' }
    ]


//Region List  
$http.get('app/commonUtility/regionList').success(function(datas) {
   	console.log(datas);
       $scope.regionlist = datas.regionlCommonUtilityBean;
   });

///Country List
$http.get('app/commonUtility/getCountryList').success(function(datas) {
   	console.log(datas);
       $scope.countrylist = datas;
   });

///Location List
///Country List
$http.get('app/commonUtility/getPort').success(function(datas) {
   	console.log(datas);
       $scope.locationlist = datas.lCommonUtilityBean;
   });

  
  

$scope.validateEmail = function(email) {
    var reg = /^\w+([-+.']\w+)*@\w+([-.]\w+)*\.\w+([-.]\w+)*$/
    if (reg.test(email)) {
        return true;
    } else {
    	$scope.salescallAdd.emailId='';
    	logger.logError('Please enter valid email id');
        return false;
        
    }
}



$scope.getlist=function(){
   $http.get('api/salescall/callnumber').success(function(datas) {    
   		console.log(datas);
   		$scope.salescallAdd.callNumber = datas;
    	
        }).error(function(result) {
    });
    };
    $scope.getlist();

$scope.addCredRow = function() {
	  var tmp=angular.copy($scope.tempvoyagedetailList);
	  $scope.salescallAdd.objdetailList.push(tmp);
}
$scope.addCredRow1 = function() {
	  var tmp=angular.copy($scope.tempvoyagedetailList1);
	  $scope.salescallAdd.expctddetailList.push(tmp);
}

$scope.removeCredRow =function(){
	var count =0;
		var tmpDelList = [];
		for(var i=$scope.salescallAdd.objdetailList.length-1;i>=1;i--){
			if($scope.salescallAdd.objdetailList[i].select==true){
				count++;
				tmpDelList.push($scope.salescallAdd.objdetailList[i]);
				$scope.salescallAdd.objdetailList.splice(i, 1);
			}
		}
		/*if(count>0){
			logger.logSuccess('Deleted Successfully');	
		}else{
			logger.logError('Please select the row to delete!');
		}*/
}
$scope.removeCredRow1 =function(){
	var count =0;
		var tmpDelList = [];
		for(var i=$scope.salescallAdd.expctddetailList.length-1;i>=1;i--){
			if($scope.salescallAdd.expctddetailList[i].select==true){
				count++;
				tmpDelList.push($scope.salescallAdd.expctddetailList[i]);
				$scope.salescallAdd.expctddetailList.splice(i, 1);
			}
		}
		/*if(count>0){
			logger.logSuccess('Deleted Successfully');	
		}else{
			logger.logError('Please select the row to delete!');
		}*/
}



$scope.sendMail	= function(salescallAdd){
	
    $http.post('api/salescall/SendMail', salescallAdd).success(function(response) {
//    alert(5);
    	 if (response.success == true) {
    		 logger.logSuccess(response.message); 
    	 }else{
    		 logger.logError(response.message);
    	 }
    	
    	
        
    });
}
//save
$scope.save = function(salescallForm,salescallAdd,outLookMap) {
	if (new validationService().checkFormValidity($scope.salescallForm)) {
		
		 
        $http.post('api/salescall/add',salescallAdd).success(function(data) {
            console.log("data" + data);
            if (data.isSuccess) {
                logger.logSuccess("Saved Successfully!");
                $state.go('app.crm.salescall.list');
            } else {
                logger.logError(data.message);
            }
        }).error(function(result) {
            console.log("data" + data);
        });
	} else {
        toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salescallForm.$validationSummary), 555000, 'trustedHtml');
    }
    
 };

 $http.get('app/commonUtility/getCommodityList').success(function(data) {
		if (data != null && data.length > 0) {
			$scope.commodityList = data;
		}
	});
 //reset
 $scope.reset = function(salescallAdd) {
	 var salescallAutoId = $location.search().salescallAutoId;
	 if (salescallAutoId == undefined) {
	 $scope.salescallAdd={
			 salescallAutoId: '',
				salescallHdrId: '',
				callNumber:'',
				customer:'',
				executive:'',
				personMet:'',
				typeOfCall:'',
				modeOfContact:'',
				designation:'',
				emailId:'',
				customerType:'',
				objdetailList:[{
					objective:'',
					salescallObjDate:'',
					nextCallDate:'',
					status:'',
					objRemarks:'',
					cargoType : '',
				}],
				expctddetailList:[{
					pol:'',
					pod:'',
					containerType:'',
					boxes:'',
					expectedOn:'',
				}]
		}
	 } else {
		 $http.get('api/salescall/edit?salescallAutoId=' +salescallAutoId).success(function(result) {
			 if (result.isEdit == false) {
	             logger.logError("Please Try Again");
	         } else {
//	         	$scope.vesselsailing.vessel=result.vessel;
//	         	$scope.vesselsailing.voyage=result.voyage;
//	         	$scope.vesselsailing.port =result.port;
//	         	$scope.vesselsailing.sail_Date=result.sail_Date;
	        	 $scope.salescallAdd=result;
	             $scope.salescallAdd.customer=result.customer;

	        	 $scope.isEdit=true;
	         }
	     }).error(function(data) {
	         console.log("data" + data);
	     });
	 }

 }
 

 
//Fetch Values
 $scope.isEdit = false;
 var salescallAutoId = $location.search().salescallAutoId;
 if (salescallAutoId == undefined) {
//     var deptName = $scope.departmentData.deptName;
//     var deptHeadName = $scope.departmentData.deptHeadName;
//
//     var deptDesc = $scope.departmentData.deptDesc;
//     var deptHead = $scope.departmentData.deptHead;
//     var isActive = $scope.departmentData.isActive;
//     $scope.departmentData.isEdit = false;
 } else {
     $http.get('api/salescall/edit?salescallAutoId=' +salescallAutoId).success(function(result) {

         if (result.isEdit == false) {
             logger.logError("Please Try Again");
         } else {
//         	$scope.vesselsailing.vessel=result.vessel;
//         	$scope.vesselsailing.voyage=result.voyage;
//         	$scope.vesselsailing.port =result.port;
//         	$scope.vesselsailing.sail_Date=result.sail_Date;
            $scope.salescallAdd=result;
            $scope.salescallAdd.customer=result.customer;
            $scope.Territory_code = result.executive;

        	/*if(result.length>0){
			  $scope.assigntoList=[];
         	    $http.get($stateParams.tenantid+'/api/salescall/getAssignToList?Location='+$scope.salescallAdd.location).success(function(datas) {
   	            console.log(datas);
                  $scope.assigntoList = datas;
                  $scope.salescallAdd.objdetailList.assignto=result.executive;
              }); 
			 }*/
        	
        	 for (var i=0;i< $scope.salescallAdd.objdetailList.length;i++){
        		 
	        	    if($scope.salescallAdd.objdetailList[i].nextCallDate == null ){
	        		    $scope.salescallAdd.objdetailList.nextCallDate = '';
	        		 }
	        	   }
	        	  
	        	  for (var i=0;i< $scope.salescallAdd.expctddetailList.length;i++){
		        		 
		        	    if($scope.salescallAdd.expctddetailList[i].expectedOn == null ){
		        		    $scope.salescallAdd.expctddetailList.expectedOn = '';
		        		 }
		        	   }
         	$scope.isEdit=true;
         	
         	if($scope.isEdit === true) {
         		  if ($scope.Territory_code) {
         		    $http.get('app/territorySales/getTerritory_Allocation_code?Territory_code=' + $scope.Territory_code)
         		      .success(function(response) {
         		        $scope.Territory_Allocation_code = response.territory_Allocation_code;
         		       $scope.salescallAdd.Territory_Allocation_code =response.territory_Allocation_code;

         		        if ($scope.Territory_Allocation_code) {
         		          $http.get('app/territorySales/getTerritoryDetails?taCode=' + $scope.Territory_Allocation_code + '&Territory_code=' + $scope.Territory_code)
         		            .success(function(result) {

         			            // 1️⃣ Basic territory setup
         			            $scope.territory = result;
         			            $scope.isEdit = true;

         			            // 2️⃣ Territory + Sales Person level details
         			            $scope.rowCollection1 = result.localDtl || [];
         			            
         			            

         			            // 3️⃣ Set container values (D20, D40H, R40H, etc.) from containerDetails
         			            angular.forEach($scope.rowCollection1, function(row) {
         			                if (row.containerDetails && row.containerDetails.length > 0) {
         			                    angular.forEach(row.containerDetails, function(container) {
         			                        // Match container type to the correct input column
         			                        row[container.containerType] = container.teus;
         			                    });
         			                }

         			                // Recalculate total teus for display
         			                row.totalteus = 0;
         			                angular.forEach($scope.containerTypelist, function(typeObj) {
         			                    var type = typeObj.text;
         			                    row.totalteus += parseInt(row[type]) || 0;
         			                });
         			            });

         			            // 4️⃣ POD visibility (like add function)
         			            $scope.podFlag = !!($scope.territory.podregion && $scope.territory.podregion !== "");

         			            // 5️⃣ Fill table rows (Territory Code - Sales Person)
         			            $scope.outLookMap =  result.localDtl || [];

         			            // 6️⃣ Initialize totals (Allocation Total TEUS row)
         			            $scope.totalTeusTA = {};
         			            $scope.totalteusAmtTA = 0;

         			            angular.forEach($scope.containerTypelist, function(typeObj) {
         			                var type = typeObj.text;
         			                $scope.totalTeusTA[type] = 0;
         			            });

         			            angular.forEach($scope.outLookMap, function(row) {
         			                angular.forEach($scope.containerTypelist, function(typeObj) {
         			                    var type = typeObj.text;
         			                    var val = parseInt(row[type]) || 0;
         			                    $scope.totalTeusTA[type] += val;
         			                });
         			            });

         			            // 7️⃣ Compute total of all TEUS types
         			            angular.forEach($scope.totalTeusTA, function(val) {
         			                $scope.totalteusAmtTA += val;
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
 
//	$scope.calTotalTues = function(row, territorycode, index, id) {
//
// 	    // initialize totals
// 	   // $scope.totalTeusTA = {};
// 	    $scope.totalteusAmtTA = 0;
// 	    $scope.totalteus = 0;
// 	
//
// 	    angular.forEach($scope.outLookMap, function(value) {
// 	        let totalForRow = 0;
//
// 	        // loop dynamic container types
// 	        angular.forEach($scope.containerTypelist, function(type) {
// 	            let field = type.text;
// 	           // let val = parseInt(value[field + '_entered']) || parseInt(value[field]) || 0;
// 	            
// 	           let val = parseInt(value[field]) || 0;
//
//
// 	            // sum by container type
// 	            if (!$scope.totalTeusTA[field]) {
// 	                $scope.totalTeusTA[field] = 0;
// 	            }
// 	            $scope.totalTeusTA[field] += val;
//
// 	                totalForRow += val;
// 	            
// 	        });
//
// 	        // store total TEUs per territory
// 	        value.totalteus = totalForRow;
// 	        $scope.totalteusAmtTA += totalForRow;
// 	    });
//
// 	    // calculate variation row
// 	    $scope.amountvariation();
// 	   $scope.variation = angular.copy($scope.totalTeusTA);
//
// 	};
 
// $scope.calTotalTues = function(outLookMap) {
//
//	    $scope.totalTeusTA = {};
//	    $scope.totalEnteredTA = {};
//	    $scope.totalteusAmtTA = 0;
//
//	    angular.forEach(outLookMap, function(value) {
//	        let totalForRow = 0;
//
//	        angular.forEach($scope.containerTypelist, function(type) {
//	            let field = type.text;
//
//	            let entered  = parseInt(value[field + '_entered']) || 0;
//	            let original = parseInt(value[field]) || 0;
//
//	            // allocated
//	            $scope.totalTeusTA[field] = ($scope.totalTeusTA[field] || 0) + original;
//
//	            // actual
//	            $scope.totalEnteredTA[field] = ($scope.totalEnteredTA[field] || 0) + entered;
//
//	            totalForRow += (entered || original);
//	        });
//
//	        value.totalteus = totalForRow;
//	        $scope.totalteusAmtTA += totalForRow;
//	    });
//	};
 
 
 $scope.calTotalTues = function(outLookMap) {

	    $scope.totalTeusTA = {};              // allocated-by-type totals
	    $scope.totalEnteredTA = {};           // entered-by-type totals
	    $scope.totalteusAmtTA = 0;            // allocated total
	    $scope.totalEnteredGrandTotalTA = 0;  // user-entered grand total

	    angular.forEach(outLookMap, function(row) {

	        angular.forEach($scope.containerTypelist, function(type) {

	            let field = type.text;

	            let allocated = parseInt(row[field]) || 0;
	            let entered   = parseInt(row[field + '_entered']) || 0;

	            // accumulate allocated per type
	            $scope.totalTeusTA[field] = ($scope.totalTeusTA[field] || 0) + allocated;

	            // accumulate entered per type
	            $scope.totalEnteredTA[field] = ($scope.totalEnteredTA[field] || 0) + entered;

	            // add to final entered total
	            $scope.totalEnteredGrandTotalTA += entered;
	        });

	        // allocated overall total
	        $scope.totalteusAmtTA += (parseInt(row.totalteus) || 0);
	    });
	};

 
// $scope.calTotalTues = function(outLookMap) {
//
//	    // reset totals
//	    $scope.totalTeusTA = {};        // allocated totals
//	    $scope.totalEnteredTA = {};     // entered totals
//	    $scope.totalteusAmtTA = 0;      // allocated GRAND TOTAL
//
//	    angular.forEach(outLookMap, function(row) {
//
//	        angular.forEach($scope.containerTypelist, function(type) {
//
//	            let field = type.text;
//
//	            let allocated = parseInt(row[field]) || 0;
//	            let entered   = parseInt(row[field + '_entered']) || 0;
//
//	            // allocated totals
//	            $scope.totalTeusTA[field] = ($scope.totalTeusTA[field] || 0) + allocated;
//
//	            // actual/entered totals
//	            $scope.totalEnteredTA[field] = ($scope.totalEnteredTA[field] || 0) + entered;
//
//	        });
//
//	        // allocated overall total (do NOT include entered values)
//	        $scope.totalteusAmtTA += (parseInt(row.totalteus) || 0);
//	    });
//	};


 	
// 	$scope.validateInput = function(row, type, territorycode, trIndex) {
// 	    var allocated = parseFloat(row[type]) || 0;             // Allocated value
// 	    var entered = parseFloat(row[type + '_entered']) || 0;  // Entered value
//
// 	    if (entered > allocated) {
// 	        row[type + '_entered'] = '';  // Restrict to max
// 	       logger.logError("Entered value cannot exceed allocated value (" + allocated + ")");
// 	    }
// 	   if (entered > 0) {
// 		    $scope.calTotalTues(territoryCode, trIndex, type);
// 		}
//
// 	};

// 	$scope.validateInput = function(row, type, territorycode, trIndex) {
// 	    var allocated = parseFloat(row[type]) || 0;
// 	    var entered   = parseFloat(row[type + '_entered']) || 0;
//
// 	    if (entered > allocated) {
// 	        row[type + '_entered'] = '';
// 	        logger.logError("Entered value cannot exceed allocated value (" + allocated + ")");
// 	        return;
// 	    }
//
// 	    // Recalculate totals correctly
// 	    $scope.calTotalTues($scope.outLookMap);
// 	};

	$scope.validateInput = function(row, type) {
	    
	    var allocated = parseFloat(row[type]) || 0;
	    var entered   = parseFloat(row[type + '_entered']) || 0;

	    if (entered > allocated) {
	        row[type + '_entered'] = '';
	        $scope.calTotalTues($scope.outLookMap);
	        logger.logError("Entered value cannot exceed allocated (" + allocated + ")");
	        return;
	    }

	    $scope.calTotalTues($scope.outLookMap);
	};

 
 $http.get('app/commonUtility/containerTypeList').success(function(datas) {
  	console.log(datas);
     $scope.containerTypelist = datas.containerTypelCommonUtilityBean; 
      
   
		
  });

	//$scope.isEdit = false;
	$scope.podFlag = false;

	var taCode = $state.params.taCode;

	if ($scope.Territory_code !== undefined && $scope.Territory_code !== null && $scope.Territory_code !== "") {
	    $http.get('app/territorySales/editTerritory?taCode=' + $scope.Territory_code)
	        .success(function(result) {

	            // 1️⃣ Basic territory setup
	            $scope.territory = result;
	            $scope.isEdit = true;

	            // 2️⃣ Territory + Sales Person level details
	            $scope.rowCollection1 = result.localDtl || [];
	            
	            

	            // 3️⃣ Set container values (D20, D40H, R40H, etc.) from containerDetails
	            angular.forEach($scope.rowCollection1, function(row) {
	                if (row.containerDetails && row.containerDetails.length > 0) {
	                    angular.forEach(row.containerDetails, function(container) {
	                        // Match container type to the correct input column
	                        row[container.containerType] = container.teus;
	                    });
	                }

	                // Recalculate total teus for display
	                row.totalteus = 0;
	                angular.forEach($scope.containerTypelist, function(typeObj) {
	                    var type = typeObj.text;
	                    row.totalteus += parseInt(row[type]) || 0;
	                });
	            });

	            // 4️⃣ POD visibility (like add function)
	            $scope.podFlag = !!($scope.territory.podregion && $scope.territory.podregion !== "");

	            // 5️⃣ Fill table rows (Territory Code - Sales Person)
	            $scope.outLookMap =  result.localDtl || [];

	            // 6️⃣ Initialize totals (Allocation Total TEUS row)
	            $scope.totalTeusTA = {};
	            $scope.totalteusAmtTA = 0;

	            angular.forEach($scope.containerTypelist, function(typeObj) {
	                var type = typeObj.text;
	                $scope.totalTeusTA[type] = 0;
	            });

	            angular.forEach($scope.outLookMap, function(row) {
	                angular.forEach($scope.containerTypelist, function(typeObj) {
	                    var type = typeObj.text;
	                    var val = parseInt(row[type]) || 0;
	                    $scope.totalTeusTA[type] += val;
	                });
	            });

	            // 7️⃣ Compute total of all TEUS types
	            angular.forEach($scope.totalTeusTA, function(val) {
	                $scope.totalteusAmtTA += val;
	            });

	        })
	        .error(function(data) {
	            console.error("Error loading edit data:", data);
	        });
	}



$scope.$watch('salescallAdd.location',function(newValue, oldValue) {
		if (newValue != ''&& newValue != undefined) {
			 $scope.assigntoList=[];
         	    $http.get('api/salescall/getAssignToList?Location='+$scope.salescallAdd.location).success(function(datas) {
   	            console.log(datas);
                  $scope.assigntoList = datas;
                  for (var i=0;i< $scope.salescallAdd.objdetailList.length;i++){
					 if($scope.salescallAdd.objdetailList[i].assignto=="" || $scope.salescallAdd.objdetailList[i].assignto== null || $scope.salescallAdd.objdetailList[i].assignto== undefined){
						$scope.salescallAdd.objdetailList[i].assignto=$scope.salescallAdd.executive; 
					 }else{
						$scope.salescallAdd.objdetailList[i].assignto=$scope.salescallAdd.objdetailList[i].assignto; 
					 }
					  
                  
                  }
              }); 
		} 
	   });
	   
	   

$scope.updateSales = function () {
	 
	   for (var i=0;i< $scope.salescallAdd.objdetailList.length;i++){
       if($scope.salescallAdd.objdetailList[i].nextCallDate==="" ||$scope.salescallAdd.objdetailList[i].nextCallDate === "Invalid Date" ){
    	   logger.logError("Enter the Next Call Date")
   	    return; 
		 }
   }
	  $scope.update($scope.salescallForm, $scope.salescallAdd, $scope.outLookMap);
	 
	};

  
     $scope.salescallForm = null;

	 
   var salescallAutoId = $location.search().salescallAutoId;
    $scope.Noo = function(){
		ngDialog.close();
		//$state.go('app.crm.salescall.add',{tenantid:$stateParams.tenantid});
		$location.url('salesCall/edit?salescallAutoId='+salescallAutoId);

	 }  
  		   
// $scope.update = function(salescallForm,salescallAdd,outLookMap) {
//	 if (new validationService().checkFormValidity($scope.salescallForm)) {
//	 $scope.salescallAdd = {
//			 taCode: $scope.Territory_Allocation_code,
//			 localDtl: [] 
//	 };
//
//	    // Build only necessary data
//	    angular.forEach(outLookMap, function(row) {
//	        var detail = {
//	            territoryCode: row.territoryCode || '',
//	            containerDetails: []
//	        };
//
//	        // Loop container types and collect user-entered TEUs
//	        angular.forEach($scope.containerTypelist, function(type) {
//	            var key = type.text;
//	            var enteredVal = parseInt(row[key + '_entered']) || 0;
//
//	            detail.containerDetails.push({
//	                containerType: key,
//	                teus: enteredVal
//	            });
//	        });
//
//	        $scope.salescallAdd.localDtl.push(detail);
//	    });
//
//	    // Send to backend
//	    $http.post('app/territorySales/updatepreplanTerritory', $scope.salescallAdd)
//	        .success(function(data) {
//	            if (data.isSuccess) {
//	                logger.logSuccess("Saved successfully!");
//	                ngDialog.open({
//	                    scope: $scope,
//	                    template: 'views/master/territoryAllocation/territoryAllocationPopup',
//	                    controller: $controller('popupCtrl', { $scope: $scope }),
//	                    className: 'ngdialog-theme-plain',
//	                    showClose: false,
//	                    closeByDocument: false,
//	                    closeByEscape: false,
//	                    preCloseCallback: $scope.getList
//	                });
//	            } else {
//	                logger.logError("Save failed.");
//	            }
//	        })
//	        .error(function(err) {
//	            logger.logError("Error while saving!");
//	            console.error(err);
//	        });
//	 
//    
//          $scope.salescallAdd.salescallAutoId = $location.search().salescallAutoId;
//          
//         $http.post('api/salescall/update', $scope.salescallAdd).success(function(result) {
//             if (result.isSuccess = true) {
//                 logger.logSuccess("Updated Successfully!");
//                 $state.go('app.crm.salescall.list',{tenantid:$stateParams.tenantid});
//             } else {
//                 logger.logError("Error in Update");
//             }
//         }).error(function(data) {
//             console.log("data" + data);
//         });
//
//     } else {
//         toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salescallForm.$validationSummary), 555000, 'trustedHtml');
//     }
// };
    
    $scope.update = function(salescallForm, salescallAdd, outLookMap) {
        if (new validationService().checkFormValidity($scope.salescallForm)) {

            $scope.salescallterritory = {
                taCode: $scope.Territory_Allocation_code,
                territoryCode:$scope.Territory_code,
                localDtl: []
            };

            // Build data
//            angular.forEach(outLookMap, function(row) {
//                var detail = {
//                    territoryCode: row.territoryCode || '',
//                    containerDetails: []
//                };
//
//                angular.forEach($scope.containerTypelist, function(type) {
//                    var key = type.text;
//                    var AllocatedVal = parseInt(row[key + '_allocated']) || 0;
//                    var enteredVal = parseInt(row[key + '_entered']) || 0;
//
//
//                    detail.containerDetails.push({
//                        containerType: key,
//                        teus: AllocatedVal,
//                        actual:enteredVal
//                    });
//                });
//
//                $scope.salescallterritory.localDtl.push(detail);
//            });
            
            angular.forEach(outLookMap, function(row) {
                var detail = {
                    territoryCode: row.territoryCode || '',
                    containerDetails: []
                };

                angular.forEach($scope.containerTypelist, function(type) {
                    var key = type.text;

                    var allocatedVal = parseInt(row[key]) || 0; 
                    var enteredVal = parseInt(row[key + '_entered']) || 0;


                    detail.containerDetails.push({
                        containerType: key,
                        teus: allocatedVal,
                        actual: enteredVal
                    });
                });

                $scope.salescallterritory.localDtl.push(detail);
            });


            // 🔹 First API call
            $http.post('app/territorySales/updatepreplanTerritory', $scope.salescallterritory)
                .then(function(response1) {
                    if (response1.data && response1.data.isSuccess) {

                        // Add required ID for next call
                        $scope.salescallAdd.salescallAutoId = $location.search().salescallAutoId;

                        // 🔹 Second API call (only if first succeeded)
                        return $http.post('api/salescall/update', $scope.salescallAdd);

                    } else {
                        throw new Error("First API failed (updatepreplanTerritory)");
                    }
                })
                .then(function(response2) {
                    if (response2.data && response2.data.isSuccess === true) {
                        logger.logSuccess("Updated Successfully!");
                        $state.go('app.crm.salescall.list', { tenantid: $stateParams.tenantid });
                    } else {
                        logger.logError("Second API failed (salescall/update)");
                    }
                })
                .catch(function(err) {
                    console.error(err);
                    logger.logError("Error while updating data.");
                });

        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.salescallForm.$validationSummary), 555000, 'trustedHtml');
        }
    };

     
$scope.cancel = function() {
    $state.go('app.crm.salesplancalend.list',{tenantid:$stateParams.tenantid});
};

$scope.customerList=[];

//Dropdown for Selectivity
$http.post('api/salescall/dropDownList').success(function(data) {
		$scope.executive=data.listExecutive;
  		//$scope.pol=data.listPol;
  		//$scope.pod=data.listPod;
  		$scope.containerType=data.listContainer;
  		$scope.listCommodity=data.listCommodity;
  		//$scope.customerList=data.customerList;
  });

//getPort
$http.post('app/commonUtility/getPortCode').success(function(data) {
     	
		$scope.pol=data.commonUtilityBean; 
		$scope.pod=data.commonUtilityBean; 
		        		
});

$http.get('app/commonUtility/getcustomer').success(function(data) {

	$scope.customerList = data.cuslCommonUtilityBean;

});

/*$scope.fetchSelectedCustomerName = function($model,salescallAdd){
	      if($scope.customerList.length>0){
	          angular.forEach($scope.customerList, function(key,index){
	              if ($model === key.text){
	            	  salescallAdd.customer = key.text;    
	              }else{
	            	  salescallAdd.customer=$model;
	              }  
	          })
	            
	          
	      }else{
	    	  salescallAdd.customer=$model;
	      }
	      return salescallAdd.customer;
	    }*/

$scope.changecolor=function(id){
    $('#'+id+' .selectivityId').find('input').css("border-color", "red");;

}
$scope.clearcolor=function(id){
    $('#'+id+' .selectivityId').find('input').css("border-color", "#e8dddd");;

}	
	

});
