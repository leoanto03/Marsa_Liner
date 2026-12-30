'use strict';
app.controller('CompanyGroupAddCtrl', function($scope, $rootScope, $http,$injector, $location, logger, $log, ngDialog, $modal, utilsService,sharedProperties,validationService,toaster) {
    
    
    $scope.init = function(){
        $scope.CompanyGroupMasterData.groupname = '';
        $scope.getCompanyCheckboxList();
        $scope.CompanyDetailsMasterData=sharedProperties.getObject();
    }
        
   //Cancel
    $scope.cancel = function() {
        $location.path("/general/companygroup/list");
        $scope.CompanyGroupMasterData=[];
        $scope.user = [];
    };
      
    $scope.user = [];
   
    //Reset on add mode
    $scope.reset = function() {
        $scope.CompanyGroupMasterData=[];
        $scope.user = [];
        ///$scope.getCompanyCheckboxList();
      
    };
    
    $scope.CompanyGroupMasterData = {

            groupid:0,
            groupname: '',
            companyList: [],
            usrSelectedList:[],
            edit:false 
            
   };
      
    //Populate company checkbox list
    $scope.getCompanyCheckboxList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];

        var url = 'app/companygroup/companyCheckboxList';
        $http.get(url).success(function(data) {
            
            $scope.companyList = data.lCompanyGroupBean;
                    
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lCompanyDetailsBean);
            }
        });
    };

   
    

 // Save Functionality
    $scope.save = function(CompanyDetailsMasterForm,CompanyGroupMasterData) {
        
       var userSelectedCompany  =  $scope.user;
       
       $scope.CompanyGroupMasterData.usrSelectedList.push($scope.user);
       
       var companyGroupName = $scope.CompanyGroupMasterData.groupname;
       
       
       if (new validationService().checkFormValidity($scope.CompanyDetailsMasterForm)) {
  
            $http.post('app/companygroup/addCompanyGroup', CompanyGroupMasterData).success(function(result) {
                
                if (result.type!='error') {
                    logger.logSuccess("Saved successfully!");
                    $location.path('/general/companygroup/list');
                } else {
                    logger.logError("Company Group Already Exist!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
       
    }else{
        
        toaster.pop('error', "Please fill the required fields", 
                logger.getErrorHtmlNew($scope.CompanyDetailsMasterForm.$validationSummary), 5000, 'trustedHtml');
        }    
    }
    
    $scope.Duplicate=function(companyname)
    {
        
       var companyGroupName =  $scope.CompanyGroupMasterData.groupname;
        
        $http.post('app/companygroup/duplicate?companyGroupName='+ companyGroupName).success(function(result) 
                {
            if (result == true) {
                logger.logError("Company Group Name Already Exist");
            
            }else{
                
                $scope.save();
            }
                })      
    };
    
  
});