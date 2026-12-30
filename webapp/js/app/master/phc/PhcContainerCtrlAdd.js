    'use strict';
    app.controller('PhcContainerCtrlAdd', function($scope, $rootScope, $http, $location,$state, logger, $log, ngDialog, utilsService, sharedProperties,validationService,toaster) {

     // sharedProperties.getObject();
        console.log("getObjectttttttttttttttttttttttttttttt");
        console.log(sharedProperties.getObject());
       
        $scope.containerData = {
               
                containerType :'',
                containerGroupId : '',
                containerDescription :'',
               
          };
        //$scope.checked=false;
        $scope.containerDataClear = {};
        $scope.containerValidateData = {
               isEdit : false,
                //conIdEdit : false
            };
        $scope.containerDataClear = angular.copy($scope.containerData);

        $scope.cancelContainer = function() {
            
          $scope.containerData = angular.copy($scope.containerDataClear);
            $state.go('app.master.phc.container');

        }
         
        //Save Functionality
        
        $scope.save = function(ContainerAddForm, containerData, containerValidateData) {
            if (new validationService().checkFormValidity($scope.ContainerAddForm)) {
            
                    $http.post('app/phcContainer/add', containerData).success(function(result) {
                        console.log("result" + result);
                        if (result) {
                            logger.logSuccess("Saved successfully!");
                            $state.go('app.master.phc.container');
                        } else {
                            logger.logError("Not Saved!");
                        }
                    }).error(function(result) {
                        console.log("data" + result);
                    });
                }
            else{
                toaster.pop('error', "Please fill the required fields", 
                        logger.getErrorHtmlNew($scope.ContainerAddForm.$validationSummary), 5000, 'trustedHtml');
                           }
            
        };
        
        //Update Functionality
            
        $scope.update = function(ContainerAddForm, containerData, containerValidateData) {
            if (new validationService().checkFormValidity($scope.ContainerAddForm)) {
                //alert(updateRowData);
                $http.post('app/phcContainer/update', containerData).success(function(result) {
                    if (result) {
                        logger.logSuccess("Updated successfully!");
                        $state.go('app.master.phc.container');
                    } else {
                        logger.logError("Not Updated!");
                    }
                }).error(function(data) {
                    console.log("data" + data);
                });

            }
            
            else{
                toaster.pop('error', "Please fill the required fields", 
                        logger.getErrorHtmlNew($scope.ContainerAddForm.$validationSummary), 5000, 'trustedHtml');
                           }
        }
        
      //Fetch Values
        $scope.FetchingValues = function(data) {
            //alert("secondcall");
            if (data.$$hashKey == undefined) {
                $scope.containerData = angular.copy($scope.containerDataClear);
                $scope.containerValidateData.isEdit = false;
                //$scope.containerValidateData.conIdEdit = false;
            } 
            else {
                $scope.containerData.containerTypeId = data.containerTypeId;
                $scope.containerData.containerType = data.containerType;
                $scope.containerData.containerGroupId = data.containerGroupId;
                $scope.containerData.containerDescription = data.containerDescription;
                
                $scope.containerValidateData.isEdit = true;
                $scope.containerValidateData.conIdEdit = true;
            }
        }
       $scope.FetchingValues(sharedProperties.getObject());


       

});