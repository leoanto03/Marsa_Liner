/**
 * List page
 */
app.controller('jvtypeListctrl', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, utilsService,$state,$controller) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.getJVAccountList = function(limit, offset) {
        var url = 'app/jvType/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lJvTypeList);
                console.log($scope.rowCollection);
            }else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    };
    $scope.getJVAccountList();
    $scope.add = function() {
        $state.go('app.finance.transaction.jvaccounts.jvtype.add');
    };
   
   
    $scope.editRowBtn=function(jvTypeCode){
        $location.path("/transaction/jvaccounts/jvtype/edit/"+jvTypeCode);
    }
   $scope.deleteRow = function(jvTypeCode,$index) {
       ngDialog.close();
       ngDialog.open({
           template : 'JVTypeDeleteModal',
           scope :$scope,
           controller: $controller('jvtypectrlDelete', {
               $scope: $scope,
               jvTypeCode: jvTypeCode
           })
       });
      
  };
   
    
});
app.controller('jvtypectrlDelete', function($scope, $http,ngDialog,logger,$location,jvTypeCode) {
    console.log(jvTypeCode);
    $scope.DeleteConfirm = function(){
        $http.get('app/jvType/delete?jvTypeCode='+jvTypeCode).success(function(data) {
            if (data == true) {
                logger.logSuccess("Deleted successfully!");
                $scope.rowCollection = $scope.rowCollection.filter(function(obj) {
                    return obj.jvTypeCode !== jvTypeCode;
                });
                ngDialog.close();
            }else{
                logger.logError("Unable to Delete");
                ngDialog.close();
            }
        }).error(function(data) {
            console.log("data" + data);
        });
       
    }
    
    $scope.closeJVAccountDialog = function() {
        ngDialog.close();
     };
});

app.controller('jvtypectrlAdd', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, 
        utilsService,$state,$controller,$timeout,$compile,validationService,toaster,$stateParams) {
    $scope.jvTypeData={
            jvType:'CRP',
            jvTypeName:''            
    }
    $scope.edit =false;
   
    
    /**
     * Save Functionality ****************************
     */
    
    $scope.submit = function(jvTypeForm,jvTypeData) {
        console.log($scope.jvTypeData);
            if (new validationService().checkFormValidity($scope.jvTypeForm)) {
                $scope.save();
            } else {
                toaster.pop('error', "Please fill the required fields", 
                        logger.getErrorHtmlNew($scope.jvTypeForm.$validationSummary), 5000, 'trustedHtml');
            }
        
    };
    $scope.save= function(){
        if($scope.edit){
            $http.post('app/jvType/update', $scope.jvTypeData).success(function(result) {
                if (result.success == false) {
                    logger.logError("Unable to update");
                } else {
                    $location.path("/transaction/jvaccounts/jvtype/list");
                    logger.logSuccess("Updated successfully");
                }
            }); 
        }else{
            $http.post('app/jvType/save', $scope.jvTypeData).success(function(result) {
                if (result.success == false) {
                    logger.logError("Unable to save");
                } else {
                    $location.path("/transaction/jvaccounts/jvtype/list");
                    logger.logSuccess("Saved successfully");
                }
            });
        }
        
    }
    
    
    
    /**
     * Edit Functionality
     */
    var jvTypeCodes=$stateParams.jvTypeCode;
    if(jvTypeCodes == undefined || jvTypeCodes == null || jvTypeCodes ==""){
        $scope.edit=false;
    }else{
        var locationurl =$location.url();
        if(locationurl.indexOf("edit") > -1){
            $scope.edit =true;
        } 
        $http.get('app/jvType/getJvTypeEdit?jvTypeCode='+jvTypeCodes).success(function(data) {
            debugger;
            $scope.jvTypeData =data;
        }).error(function(data) {
        });
    }
    
    $scope.cancel= function(){
        $state.go('app.finance.transaction.jvaccounts.jvtype.list');
    }
});
