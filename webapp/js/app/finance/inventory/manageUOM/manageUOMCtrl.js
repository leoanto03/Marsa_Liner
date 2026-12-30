define([ 'hospital/inventory/inventory' ], function(module) {

    'use strict';

    module.registerController('manageUOMCtrl', function($scope, $state, $http, ngDialog, logger, $location, $controller, $injector, sharedProperties, toaster, $rootScope) {
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.displayedCollection = [];
        $scope.itemsByPage = 150;
        $scope.isUpload=true;
        $scope.numPages = 0;
        $scope.getList = function() {
            $http.get("app/hospital/inventory/manageUOM/list").success(function(response) {
                $scope.rowCollection = response.manageUOMList;
            });
        };
        $scope.getList();

        $scope.add = function() {
            $scope.callDialog($scope, 0, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope);
        };
        $scope.editRow = function(manageUomData) {
            $scope.callDialog($scope, manageUomData.uomId, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope);
        };
        $scope.deleteRow = function(manageUomData) {
            ngDialog.openConfirm().then(function() {
                $http.post("app/hospital/inventory/manageUOM/delete", manageUomData.uomId).success(function(response) {
                    if (response.success == true) {
                        logger.logSuccess("Deleted successfully!");
                        $scope.getList();
                    }
                }).error(function(result) {
                    logger.logError("Error Please Try Again");
                });
            });
        };

        $scope.callDialog = function($scope, uomId, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope, validationService) {
            ngDialog.open({
                scope : $scope,
                template : 'views/hospital/inventory/manageUOM/manageUOMAdd',
                controller : $controller('manageUOMAddCtrl', {
                    $scope : $scope,
                    uomId : uomId,
                    $http : $http,
                    ngDialog : ngDialog,
                    logger : logger,
                    $injector : $injector,
                    sharedProperties : sharedProperties,
                    toaster : toaster,
                    $rootScope : $rootScope,

                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
        }
    });
    module.registerController('manageUOMAddCtrl', function($scope, $http, ngDialog, logger, uomId, $injector, sharedProperties, toaster,validationService, $location,$rootScope) {
        $scope.isEdit = false;
        $scope.manageUomData = {
            uomId : '',
            uomName : '',
            uomDescription : '',
            roundPrecision : '',
            isPositive : false,
            createdBy : '',
            createdDate : ''
        }
        $scope.validate = function(ManageUoMForm) {
            if (new validationService().checkFormValidity(ManageUoMForm)) {
                if(!$scope.isEdit){
                    $scope.save(ManageUoMForm);
                }else{
                    $scope.update(ManageUoMForm);
                }
            } else {
                toaster.pop('error', "Please fill the required fields",
                        logger.getErrorHtmlNew(ManageUoMForm.$validationSummary),5000, 'trustedHtml');
            }
        };

        $scope.cancel = function() {
            ngDialog.close();
        };
        $scope.tempManageUomData=[];
        if (uomId != 0) {
            $scope.isEdit = true;
            $http.post("app/hospital/inventory/manageUOM/edit", uomId).success(function(response) {
                if (response.success == true) {
                    $scope.manageUomData = response.manageUOM;
                    $scope.tempManageUomData=response.manageUOM;
                }
                console.log(response.grade);
            });
        }

        // Save
        $scope.save = function(manageUoMForm) {
            sharedProperties.clearObject();
               $http.post("app/hospital/inventory/manageUOM/save",$scope.manageUomData)
                .success(function(response) {
                   if(response){
                       logger.logSuccess("UOM added successfully");
                       ngDialog.close();
                   }else{
                       logger.logError("UOM  Already Exist!");
                   }
                });
        };
        
        $scope.update = function(manageUoMForm) {
            sharedProperties.clearObject();
                $http.post("app/hospital/inventory/manageUOM/update",$scope.manageUomData)
                .success(function(response) {
                   if(response){
                       logger.logSuccess(" UOM Updated successfully!");
                       ngDialog.close();
                   }else{
                       logger.logError("UOM  Already Exist!");
                   }
                });
        };
      
        $scope.reset = function(manageUoMForm) {
                $scope.manageUomData.uomId = '';
                $scope.manageUomData.uomName = '';
                $scope.manageUomData.uomDescription = '';
                $scope.manageUomData.roundPrecision = '';
                $scope.manageUomData.isPositive = false;
        };
        $scope.resetEdit = function(manageUoMForm) {
            $scope.manageUomData =angular.copy($scope.tempManageUomData);
        };
    });
});

