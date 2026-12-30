
    app.controller('agentExpenseTypeListCtrl', function($scope,$state,$http,ngDialog, logger,$location,$controller,$injector, sharedProperties, toaster,$rootScope,validationService,$stateParams) {
        
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.displayedCollection = [];
        $scope.itemsByPage = 150;
        $scope.numPages=0;
        
        $scope.getAgentExpenseTypeList = function(){
            $http.get('app/agentExpenseType/agentExpenseList').success(function(response){
                $scope.rowCollection=response.agentExpenseList;
            });
        }
        $scope.getAgentExpenseTypeList();
        
        $scope.add=function(){
            $state.go("app.finance.controlscreen.agentExpenseType.add");
        }
        
        $scope.editEquipment=function(agentExpenseTypeId){
            $state.go("app.finance.controlscreen.agentExpenseType.edit",{agentExpenseTypeId:agentExpenseTypeId});
        }
        
        $scope.deleteEquipment=function(agentExpenseTypeId){
            ngDialog.openConfirm().then(function() {
                $http.post("app/agentExpenseType/deleteAgentExpenseType",agentExpenseTypeId).success(function(response) {
                    if (response) {
                        logger.logSuccess("Deleted Succesfully");
                        $scope.getAgentExpenseTypeList();
                    } else {
                        logger.logError("Unable to delete");
                    }
                }).error(function(result) {
                    logger.logError("Error Please Try Again");
                });
            });
        }
        
    })
    
    app.controller('agentExpenseTypeAddCtrl', function($scope,$state,$http,ngDialog, logger,$location,$controller,$injector, sharedProperties, toaster,$rootScope,validationService,$stateParams) {
        
        $scope.isEdit = false;
        
        $scope.agentExpenseType={
            agentId : '',
            expenseTypeIds : []
        };
        
        $http.get('app/agentExpenseType/dropDownList').success(function(response){
            $scope.agentList=response.agentList;
            $scope.expenseTypeList=response.expenseTypeList;
        });
        
        $scope.save=function(agentExpenseTypeForm){
            if (new validationService().checkFormValidity(agentExpenseTypeForm)) {
                if($scope.agentExpenseType.expenseTypeIds.length > 0){
                    $http.post("app/agentExpenseType/saveAgentExpenseType",$scope.agentExpenseType).success(function(response) {
                        if(response.success){
                            logger.logSuccess("Saved Succesfully!");
                            $scope.cancel();
                        }else{
                            logger.logError(response.message);
                        }
                     });
                } else
                    logger.logError("Please select Expense Type");
            }else{
                toaster.pop('error', "Please fill the required fields", 
                        logger.getErrorHtmlNew(agentExpenseTypeForm.$validationSummary), 5000, 'trustedHtml');
            }
        }
        
        $scope.edit = function(){
            if($stateParams.agentExpenseTypeId!=undefined && $stateParams.agentExpenseTypeId!=""){
                $scope.isEdit = true;
                $http.post("app/agentExpenseType/editAgentExpenseType",$stateParams.agentExpenseTypeId).success(function(response) {
                      $scope.agentExpenseType = response;
                });
            }
        }
        $scope.edit();
        
        $scope.update=function(agentExpenseTypeForm){
            if (new validationService().checkFormValidity(agentExpenseTypeForm)) {
                $http.post("app/agentExpenseType/updateAgentExpenseType",$scope.agentExpenseType).success(function(response) {
                   if(response.success){
                       logger.logSuccess("Updated Succesfully!");
                       $scope.cancel();
                   }else{
                       logger.logError(response.message);
                   }
                });
            }else{
                toaster.pop('error', "Please fill the required fields", 
                        logger.getErrorHtmlNew(agentExpenseTypeForm.$validationSummary), 5000, 'trustedHtml');
            }
        }
        
        $scope.reset=function(){
            if($scope.isEdit){
                $scope.edit();
            } else {
                $scope.agentExpenseType={
                    agentId : '',
                    expenseTypeIds : []
                };
            }
        }
        
        $scope.cancel=function(){
            $state.go("app.finance.controlscreen.agentExpenseType.list");
        }
        
    })
    

