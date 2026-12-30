'use strict';
app.controller('customerCategoryTypeAddCtrl', function($scope,$stateParams, $rootScope, $http,$injector, $location, logger, $log, ngDialog, $modal, utilsService,validationService,toaster,sharedProperties) { 
   
    $scope.companynameList=[];
    //Cancel
    $scope.cancel = function() {
        $location.path($stateParams.tenantid+"/customer/customerCategory");
    };
    $scope.countryList = [];

    $scope.currencyList=[];
    $scope.CompanyDetailsMasterData = {
    		customername: '',
    		customerCode :'',
    		customerDesc : '' ,
            edit:false,
          
   };
    
    
    //Reset on add mode
    $scope.reset = function() {
        $scope.CompanyDetailsMasterData=[];   
        $scope.getDropdownvalue();
      if($scope.CompanyDetailsMasterData.email==undefined)
            {
            $scope.CompanyDetailsMasterData.email=null;            
            }
    };
    
 //    Fetching Drop Down 
//    $scope.getDropdownvalue = function() {
//    	 
        
    	 $http.post($stateParams.tenantid+'/app/companydetails/getCurrencyList').success(function(datas) {
         $scope.currencyList=datas;
      }) ;
//     }
     
    $http.post($stateParams.tenantid+'/api/company/countrylist').success(function(data) {
		$scope.countryList=data;
  }); 
 // Save Functionality

   
    $scope.save = function(CompanyDetailsMasterForm,CompanyDetailsMasterData) {  
       if (new validationService().checkFormValidity($scope.CompanyDetailsMasterForm)) {
    	   
    	   var flag=true;
    	  
    	   if(flag==true){
            $http.post($stateParams.tenantid+'/app/customerType/add', CompanyDetailsMasterData).success(function(result) {
                console.log("result")
                console.log(result)
                if (result) {
                    logger.logSuccess("Saved Successfully!");
                    $location.path($stateParams.tenantid+'/customer/customerCategory');
                } else {
                    logger.logError("Company Name Already Exist!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
       }
       else{
			  logger.logError("Please Enter Valid  Email Address");

    	   
       }
    } 
        
       else{
           toaster.pop('error', "Please fill the required fields", 
                   logger.getErrorHtmlNew($scope.CompanyDetailsMasterForm.$validationSummary), 555000, 'trustedHtml');
             }
    }
    
    //email validation
	$scope.validateEmail = function(email) {
        var reg = /^([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9\-]+\.)+([a-zA-Z0-9\-\.]+)+([,]([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9\-]+\.)+([a-zA-Z0-9\-\.]+))*$/
        if (reg.test(email)) {
            return true;
        } else {
            // logger.logError("Please Enter Valida Email Address");
            return false;
        }
    }
    
    
  
   
    $scope.Duplicate=function(companyname)
    {
        $http.post($stateParams.tenantid+'/app/companydetails/duplicate', companyname).success(function(result) 
                {
            if (result == true) {
                logger.logError("Company Name Already Exist");           
            }
                })      
    };
    
   
  
       
    
 
});