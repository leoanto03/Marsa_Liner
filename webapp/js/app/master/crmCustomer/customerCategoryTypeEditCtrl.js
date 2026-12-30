'use strict';
app.controller('customerCategoryEditCtrl', function($scope,$stateParams, $rootScope, $http,$injector, $location, logger, $log, ngDialog, $modal, validationService,toaster,utilsService,sharedProperties) {

    var $validationProvider = $injector.get('$validation');
    
    //Cancel
    $scope.cancel = function() {
        $location.path($stateParams.tenantid+"/customer/customerCategory");
    };

    $scope.CompanyDetailsMasterData = {
    		customername: '',
    		customerCode :'',
    		customerDesc : '' ,
    		createdBy: '',
            createdDate : '',
            modifiedBy: '',
         modifiedDate: '',
            edit:true,
   };
    
    $scope.reset1 = function() {
        $scope.CompanyDetailsMasterData=[];   
        $scope.FetchingValues();
       
    };
    
    //$scope.CompanyDetailsMasterData=sharedProperties.getObject();
  
  //Reset on edit
    
    $scope.originalUser = angular.copy($scope.CompanyDetailsMasterData);    
    $scope.reset = function() {
        $scope.originalUser.edit=true;
        $scope.CompanyDetailsMasterData = angular.copy($scope.originalUser);
    };
    
    
       
    //Update Functionality
    $scope.update = function(CompanyDetailsMasterForm,CompanyDetailsMasterData) {  
        if (new validationService().checkFormValidity($scope.CompanyDetailsMasterForm)) {
             $http.post($stateParams.tenantid+'/app/customerType/update', CompanyDetailsMasterData).success(function(result) {
                 if (result) {
                     logger.logSuccess("Updated Successfully!");
                     $location.path($stateParams.tenantid+'/customer/customerCategory');
                 } else {
                     logger.logError("Company Name Already Exist!");
                 }
             }).error(function(result) {
                 console.log("data" + result);
             });
         }
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.CompanyDetailsMasterForm.$validationSummary), 555000, 'trustedHtml');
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
    
    //edit Functionality
    var customerCode=$location.search().customerCode;
    $scope.FetchingValues = function() {
        

        
        
      var myURL = $stateParams.tenantid+'/app/customerType/edit';
       $http({
          url : myURL,
           data : customerCode,
           method : 'post',
           dataType : 'json',
           headers : {
               'Accept' : 'application/json',
               'Content-Type' : 'application/json'
           }
      }).success(function(result) {
          $scope.CompanyDetailsMasterData.customerCode = result.customerCode;
          $scope.CompanyDetailsMasterData.customername = result.customername;
          $scope.CompanyDetailsMasterData.customerDesc = result.customerDesc;
          $scope.CompanyDetailsMasterData.createdBy = result.created_by;
          $scope.CompanyDetailsMasterData.createdDate = result.created_date;
          $scope.CompanyDetailsMasterData.modifiedBy = result.modified_by;
          $scope.CompanyDetailsMasterData.modifiedDate = result.modified_date;
        
      }).error(function(data) {         
      });
      }
    
    $scope.FetchingValues();
        
});