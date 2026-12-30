'use strict';
app.controller('CompanyGroupEditCtrl', function($scope, $rootScope, $http,$injector, $location, logger, $log, ngDialog, $modal, utilsService,sharedProperties,validationService,toaster) {

    var $validationProvider = $injector.get('$validation');
    
 	 $scope.init = function(){
        $scope.getCompanyCheckboxList();
        $scope.CompanyGroupMasterData = sharedProperties.getObject();
        
        $scope.CompanyGroupMasterData.groupid = $scope.CompanyGroupMasterData.groupid;
        $scope.CompanyGroupMasterData.groupname = $scope.CompanyGroupMasterData.groupname;
        $scope.CompanyGroupMasterData.edit = true;
        $scope.CompanyGroupMasterData.usrSelectedList= [];
       
    };
       
    //Cancel
    $scope.cancel = function() {
        $location.path("/general/companygroup/list");
        $scope.CompanyGroupMasterData=[];
        $scope.user = [];
    };
        
    $scope.user = [];

    $scope.CompanyGroupMasterData = {

            groupid:'',
            groupname: '',
            companyList: [],
            usrSelectedList:[],
            edit:true 
            
   };
    
   $scope.CompanyGroupMasterData=sharedProperties.getObject();
		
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
                  
    //Reset on edit    
    $scope.originalUser = angular.copy($scope.CompanyGroupMasterData);  
    
    //Reset on add mode
    $scope.reset1 = function() {
        $scope.CompanyGroupMasterData=[];
        $scope.init();
        
      
    };
   
    // update Functionality
    $scope.update = function(CompanyDetailsMasterForm,CompanyGroupMasterData) {
        
       var userSelectedCompany  =  $scope.user;
       var CompanyGroupMasterData = $scope.CompanyGroupMasterData;
       $scope.CompanyGroupMasterData.usrSelectedList.push($scope.user);
          
       var companyGroupName = $scope.CompanyGroupMasterData.groupname;
       
       if (new validationService().checkFormValidity($scope.CompanyDetailsMasterForm)) {
  
            $http.post('app/companygroup/addCompanyGroup', CompanyGroupMasterData).success(function(result) {
                
                if (result==true) {
                    logger.logSuccess("Updated successfully!");
                    $location.path('/general/companygroup/list');
                } else{
                    logger.logError("Company Group Already Exist!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
       
    }
       else{
           
           toaster.pop('error', "Please fill the required fields", 
                   logger.getErrorHtmlNew($scope.CompanyDetailsMasterForm.$validationSummary), 5000, 'trustedHtml');
           }
    };
    
    $scope.Duplicate=function(companyname){
        $http.post('app/companydetails/duplicate', companyname).success(function(result){
            if (result == true) {
                logger.logError("Company Name Already Exist");
            
            }
        })      
    };
    
    //edit Functionality    
    $scope.FetchingValues = function() {
      
      var url = 'app/companygroup/editDetList?groupId='+$scope.CompanyGroupMasterData.groupid;
      $http.get(url).success(function(data) {
          
          var beanList = data.lCompanyGroupBean;
          var userList = [];
          
          for(var i=0;i<beanList.length;i++){
              
              userList.push(beanList[i].companycode);
              
          }
          
          $scope.user = userList;
          
      }).error(function(data) {
          
      });

      }
    
     $scope.FetchingValues();
    
});