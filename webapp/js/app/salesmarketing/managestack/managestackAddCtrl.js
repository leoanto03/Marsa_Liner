'use strict';
app.controller('managestackAddCtrl', function($scope,$state, $window, $rootScope, $location, $http,logger, $log, ngDialog, $modal, utilsService,validationService) {
    
    
    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.edit = true;
    
    
  //model
    $scope.managestack ={
            rowid : '',
            stackName:'',
            stackDescription :'',
            active:'Y'
            
    };
    
    //save and update
    $scope.validate = function(managestackForm) {
        if (new validationService().checkFormValidity(managestackForm)) {
            if($scope.edit){              
                $scope.save($scope.managestack,managestackForm);
            }else{
               
                $scope.update($scope.managestack,managestackForm);
            }
        } else {
            toaster.pop('error', "Please fill the required fields",
                    logger.getErrorHtmlNew(stateMasterForm.$validationSummary),5000, 'trustedHtml');
        }
    };
    
    //save
    $scope.save = function(managestack,managestackForm) {
                  
         $http.post('app/managestack/save', $scope.managestack).success(function(result) {    
             
             if (result == 1) {
                 logger.logSuccess("Saved Successfully!");
                 $state.go("app.salesmarketing.stack.managestack.list");
             } else {
                 logger.logError("Error in Save!");
             }             
         }); 
    };
    
    //Reset
    $scope.reset = function() {
        stackName='';
        stackDescription ='';
    };
    
  //cancel
    $scope.cancel = function(){
        $state.go("app.salesmarketing.stack.managestack.list");
    };
    
    $scope.checkItemName = function(stackName){
        if(stackName!=''){
            $http.get('app/managestack/checkStackname?checkStackname=' + stackName).success(function(datas) {
                if(datas!=0){
                    logger.logError('Stack Name Already Exists!');
                    $scope.managestack.stackName = '';
                }
                
            }).error(function(datas) {
            });
        }
  }
});
