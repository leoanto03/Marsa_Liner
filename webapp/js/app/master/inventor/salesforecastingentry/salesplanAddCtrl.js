app.controller('salesplanaddctrl', function($scope, $rootScope, $http, $location, logger, ngDialog,
        utilsService,$state,sharedProperties,$window,$stateParams,toaster,validationService) {

	$scope.localDtl=[];
    $scope.isEdit = false;

    $scope.salesplan = {
    		code:'',
			    		region:'',
						country : '',
						period : '',
						year:'',
						month : '',
						week : '',
						customerId:'',
						customerType:'',
						objective:'',
						dateOfCall:'',
						salesPerson:'',
						destination:'',
				        localDtl : [],
				
		    		}

		$scope.tempLocalDtl = {
    		pol:'',
			pod : '',
			dfteu:'',
			rfteu : '',
			competition:'',
			currentRates:'',
			annualVolume:'',
			generalRemarks:'',
	     	select : false,
		
		}	
    

  
    $scope.valueadd=false;
//    alert($scope.valueadd);

   $scope.addCredRow = function() {
	   $scope.valueadd=true;
//	   alert($scope.valueadd);
	  var tmp=angular.copy($scope.tempLocalDtl);
	   $scope.salesplan.localDtl.push(tmp);

}
   
   $scope.addCredRow();
	   




$scope.removeCredRow =function(){
	ngDialog.openConfirm().then(function() {
		var tmpDelList = [];
		for(var i=$scope.salesplan.localDtl.length-1;i>=1;i--){
			if($scope.salesplan.localDtl[i].select==true){
				tmpDelList.push($scope.salesplan.localDtl[i]);
				$scope.salesplan.localDtl.splice(i, 1);
			}
		}
	})
}




$scope.cityList=[];
$scope.weekList=[];
$scope.customerList=[];
$scope.test=function(){
    $http.get($stateParams.tenantid+'/api/portform/countrylist').success(function(datas) {
    	console.log(datas);
        $scope.countrylist = datas;
        
       

    }).error(function(data) {

    });
    
    $http.post($stateParams.tenantid+'/api/salescall/dropDownList').success(function(data) {
		$scope.executiveList=data.listExecutive;
		//$scope.customerList=data.salesPlanEntryCustomer;
  });
    
    $http.get($stateParams.tenantid+ '/app/commonUtility/getcustomer').success(function(data) {

		$scope.customerList = data.commonUtilityBean;

	}); 
    
    $scope.fetchSelectedCustomerName = function($model,salesplan){
	      if($scope.customerList.length>0){
	          angular.forEach($scope.customerList, function(key,index){
	              if ($model === key.text){
	            	  salesplan.customerId = key.text;    
	              }else{
	            	  salesplan.customerId=$model;
	              }  
	          })
	            
	          
	      }else{
	    	  salesplan.customerId=$model;
	      }
	      return salesplan.customerId;
	    } 
    
    
    $http.get($stateParams.tenantid+'/api/salesCallReports/getDrpdownlist').success(function(datas) {
        
        $scope.regionList = datas.regionList;  
        }).error(function(datas) {
    });
    
    /*$scope.regionList=[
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
                       }]*/
    
    $scope.periodList=[
                     {
                         id : 'Quarterly',
                         text : 'Quarterly'
                     }, {
                         id : 'Half Yearly',
                         text : 'Half Yearly'
                     }, {
                         id : 'Annually',
                         text : 'Annually'
                     }]
    $scope.yearList=[
                      {
                          id : '2016',
                          text : '2016'
                      }, {
                          id : '2017',
                          text : '2017'
                      }, {
                          id : '2018',
                          text : '2018'
                      }, {
                          id : '2019',
                          text : '2019'
                      }, {
                          id : '2020',
                          text : '2020'
                      
                      },]
    
    
    /*$http.get($stateParams.tenantid+ '/app/commonUtility/getPort').success(function(data) {

		$scope.polList = data.commonUtilityBean;
		$scope.podList = data.commonUtilityBean;

	});*/
    
  //getPort
	 $http.post($stateParams.tenantid+'/app/holdReleaseDO/getPort').success(function(data) {
	      	
 		$scope.polList=data; 
 		$scope.podList=data;
 		        		
    });
    
    $scope.categoryList=[
        {
            id : 'Trader/Merchant',
            text : 'Trader/Merchant'
        }, {
            id : 'Importer',
            text : 'Importer'
        }, {
            id : 'Exporter',
            text : 'Exporter'
        }, {
            id : 'Forwarder',
            text : 'Forwarder'
        }, {
            id : 'Clearing handling Agent',
            text : 'Clearing handling Agent'
        },
        {
            id : 'Indentor',
            text : 'Indentor'
        },
        {
            id : 'Others',
            text : 'Others'
        }
        ]
    
    $scope.objectiveList = [
        {id: 'Introduction / Presentation', text: 'Introduction / Presentation'},
       {id: 'Service Requirement', text: 'Service Requirement'},
       {id: 'Offer Rates', text: 'Offer Rates'},
       {id: 'Negotiations', text: 'Negotiations'},
       {id: 'Collection Follow up', text: 'Collection Follow up'},
       {id: 'Courtesy call', text: 'Courtesy call'}
     ];
    
    $scope.monthList=[
                     {
                         id : 'January',
                         text : 'January'
                     }, {
                         id : 'February',
                         text : 'February'
                     }, {
                         id : 'March',
                         text : 'March'
                     }, {
                         id : 'April',
                         text : 'April'
                     }, {
                         id : 'May',
                         text : 'May'
                     }, {
                         id : 'June',
                         text : 'June'
                     }, {
                         id : 'July',
                         text : 'July'
                     }, {
                         id : 'August',
                         text : 'August'
                     }, {
                         id : 'September',
                         text : 'September'
                     }, {
                         id : 'October',
                         text : 'October'
                     }, {
                         id : 'November',
                         text : 'November'
                     }, {
                         id : 'December',
                         text : 'December'
                     },]
    
    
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
 
}
$scope.test();


//save
$scope.save = function(localForm,salesplan) {
	var msg = $scope.checkValidation();
	if (!$scope.checkundefined(msg)) {
		logger.logError(msg);
	}else{
  // if (new validationService().checkFormValidity($scope.localForm)) {
//	$scope.container.containerDtl=$scope.rowCollection;
        $http.post($stateParams.tenantid+'/app/salesplan/save',salesplan).success(function(data) {
            console.log("data" + data);
            if (data.isSuccess) {
                logger.logSuccess("Saved successfully!");
                $state.go('app.crm.salesplan.list');
            } else {
                logger.logError(data.message);
            }
        }).error(function(result) {
            console.log("data" + data);
        });
	}
   // } else {
     //  toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.localForm.$validationSummary), 555000, 'trustedHtml');
  // }
    
 };
 $scope.checkValidation = function() {

		var alertmsg = "<ui><h4>Please fill the required fields</h4>";
		var msg = "";
		if ($scope.checkundefined($scope.salesplan.customerId)) {
			msg = msg + "<li>Customer :Field is required.</li>";
			$scope.changecolor('customer');
		} else {
			$scope.clearcolor('customer');
		}
		if ($scope.checkundefined($scope.salesplan.period)) {
			msg = msg + "<li>Time/Period :Field is required.</li>";
			$scope.changecolor('period');
		} else {
			$scope.clearcolor('period');
		}
		
		if ($scope.checkundefined($scope.salesplan.region)) {
			msg = msg + "<li>Region :Field is required.</li>";
			$scope.changecolor('region');
		} else {
			$scope.clearcolor('region');
		}
		if ($scope.checkundefined($scope.salesplan.country)) {
			msg = msg + "<li>Country :Field is required.</li>";
			$scope.changecolor('country');
		} else {
			$scope.clearcolor('country');
		}
		
		/*if ($scope.checkundefined($scope.salesplan.salesPerson)) {
			msg = msg + "<li>Executive :Field is required.</li>";
			$scope.changecolor('Executive');
		} else {
			$scope.clearcolor('Executive');
		}*/
		
		
		/*if ($scope.checkundefined($scope.salesplan.year)) {
			msg = msg + "<li>Year :Field is required.</li>";
			$scope.changecolor('Year');
		} else {
			$scope.clearcolor('Year');
		}
		
		if ($scope.checkundefined($scope.salesplan.month)) {
			msg = msg + "<li>Month :Field is required.</li>";
			$scope.changecolor('Month');
		} else {
			$scope.clearcolor('Month');
		}
		
		if ($scope.checkundefined($scope.salesplan.week)) {
			msg = msg + "<li>Week :Field is required.</li>";
			$scope.changecolor('Week');
		} else {
			$scope.clearcolor('Week');
		}*/
		
		/*if ($scope.checkundefined($scope.salesplan.objective)) {
			msg = msg + "<li>Objective :Field is required.</li>";
			$scope.changecolor('Objective');
		} else {
			$scope.clearcolor('Objective');
		}
		
		if ($scope.checkundefined($scope.salesplan.dateOfCall)) {
			msg = msg + "<li>Date Of Call :Field is required.</li>";
			$scope.changecolor('Date Of Call');
		} else {
			$scope.clearcolor('Date Of Call');
		}*/
		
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
 var code = $location.search().code;
 if (code == undefined) {

 } else {

     $http.get($stateParams.tenantid+'/app/salesplan/edit?code=' +code).success(function(result) {

         if (result.isEdit == false) {
             logger.logError("Please Try Again");
         } else {

        	 $scope.salesplan=result;
         	$scope.isEdit=true;
         }
     }).error(function(data) {
         console.log("data" + data);
     });
 }
//update
 $scope.update = function(localForm, salesplan) {
	 var msg = $scope.checkValidation();
		if (!$scope.checkundefined(msg)) {
			logger.logError(msg);
		}else{
          $scope.salesplan.hdrId = $location.search().code;
          
         $http.post($stateParams.tenantid+'/app/salesplan/update', $scope.salesplan).success(function(result) {
             if (result.isSuccess) {
                 logger.logSuccess("Updated successfully!");
                 $state.go('app.crm.salesplan.list');
             } else {
                 logger.logError(result.message);
             }
         }).error(function(data) {
             console.log("data" + data);
         });

    } 
 };
    
     
$scope.cancel = function() {
    $state.go('app.crm.salesplan.list',{tenantid:$stateParams.tenantid});
};

$scope.modeType=[
	 
	  { id: 'Road', text: 'Road' },
	  { id: 'Rail', text: 'Rail' }
	
]

$scope.basisList=[
	 
	  { id: 'Type', text: 'Type' },
	  { id: 'Size', text: 'Size' }
	
]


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
	         console.log("data" + data);
	     });
	 }
}


	
});

