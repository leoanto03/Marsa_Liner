'use strict';
app.controller('RecentlyChangedAddCtrl', function($scope, $rootScope,$stateParams, $http,$injector,
        $location, logger, utilsService,$state,$window,$timeout,toaster,sharedProperties,validationService) {
    
   
    $scope.RecentlyChangedData = {
            recentlyChangedCode : '',
            formName:'',
            changes : '',         
            implDate : '',
            userName : ''
            
    };
   
    $scope.isEdit = false;
    
    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });
    
    /**
     * write a date current date in datepicker
     */
    $scope.getTodayDate= function(){
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1;

        var yyyy = today.getFullYear();
        if (dd < 10) {
            dd = '0' + dd
        }
        if (mm < 10) {
            mm = '0' + mm
        }
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.RecentlyChangedData.implDate = today;    
    }
    $scope.getTodayDate();
           
    /**
     * Dropdown functionality for Form Name
     */    
    $http.get('app/recentlyChanged/formNameList').success(function(data) {
        console.log("formName");
        console.log(data);
        $scope.formNameList = data;

    }).error(function(data) {
    });
    
    /**
     * Dropdown functionality for User Name
     */
    $scope.getUserCompanyModuleList = function() {
        $http.get('app/usermaster/usercompanymodulelist').success(function(datas) {
            $scope.userList = datas.lUserMasterBean;               
        });
    };
    $scope.getUserCompanyModuleList();
        
     /**
      * Save and Update Functionality
     */     
     $scope.save = function(RecentlyChangedForm, RecentlyChangedData) {
         if (new validationService().checkFormValidity(RecentlyChangedForm)) {
                 
             if(($scope.RecentlyChangedData.changes != null) && ($scope.RecentlyChangedData.changes != undefined) && ($scope.RecentlyChangedData.changes !='')){
                 if(($scope.RecentlyChangedData.implDate != null) && ($scope.RecentlyChangedData.implDate != undefined) && ($scope.RecentlyChangedData.implDate !='')){      
                 
         if(!$scope.isEdit){  
        
             $http.post('app/recentlyChanged/save', $scope.RecentlyChangedData).success(function(result) {
                 if (result.success) {
                     logger.logSuccess("Saved successfully!");
                     $state.go('app.master.user.recentlyChanged');
                 } else {
                     logger.logError(result.message);
                 }
             }).error(function(result) {
                 console.log("data" + result);
             });
             
         }else{
          
             $http.post('app/recentlyChanged/update', $scope.RecentlyChangedData).success(function(result) {
                 if (result.success) {
                     logger.logSuccess("Updated successfully!");
                     $state.go('app.master.user.recentlyChanged');
                 } else {
                     logger.logError(result.message);
                     $state.go('app.master.user.recentlyChanged');
                 }
             }).error(function(result) {
                 console.log("data" + result);
             });
         }
         }else{
             logger.logError("Please fill the Date field ");
         }
         }else{
             logger.logError("Please fill the Changes field");
         }
         }
         else {
             toaster
                     .pop(
                             'error',
                             "Please fill the required fields",
                             logger
                                     .getErrorHtmlNew(RecentlyChangedForm.$validationSummary),
                             5000, 'trustedHtml');
         }
     }
  
     /**
      * Edit functionality
     */
     var RecentlyChangedDataCodes = $stateParams.recentlyChangedCode;
     $scope.edit = function (){
         if(RecentlyChangedDataCodes != 0 && RecentlyChangedDataCodes != undefined && RecentlyChangedDataCodes != ""){
             $scope.isEdit = true;           
             $http.post("app/recentlyChanged/edit",RecentlyChangedDataCodes).success(function(response) {
                 console.log(response);
                 $scope.RecentlyChangedData = response;             
             });
         } 
     }
     $scope.edit();
     
     
     /**
      * Reset functionality 
     */
     $scope.resetValue = function() {
         if($scope.isEdit==false){
             $scope.RecentlyChangedData.formName = '';
             $scope.RecentlyChangedData.changes = '';
             $scope.RecentlyChangedData.implDate = '';
             $scope.RecentlyChangedData.userName = '';
         }else{
             $scope.edit();
         }
        
     }
     
     /**
      * Reset functionality for update
     */
    /* $scope.editRow = function(recentlyChangedCode) {
         $state.go('app.master.user.recentlyChanged.recentlyChangedEdit',{recentlyChangedCode:recentlyChangedCode});
         
         var RecentlyChangedDataCodes = $stateParams.recentlyChangedCode;
         if(RecentlyChangedDataCodes != 0 && RecentlyChangedDataCodes != undefined && RecentlyChangedDataCodes != ""){
             $scope.isEdit = true;           
             $http.post("app/recentlyChanged/edit",RecentlyChangedDataCodes).success(function(response) {
                 console.log(response);
                 $scope.RecentlyChangedData = response;             
             });
         }

     };*/
     
     /**
      * Cancel functionality
     */
     $scope.cancel = function() {
         $state.go('app.master.user.recentlyChanged');    
     };
});
