
app.controller('chargeTypeListCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window) {
$scope.hideUploadIcon=true;
    $scope.rowCollection =[];
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.getList = function() {
        var url = 'app/chargeTypeMaster/chargeType';
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lchargeTypesBean);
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
    
    
    $scope.getList();
    
    
    $scope.add=function(){
        $location.path("/chargeType/add");
    }
    
    $scope.editRow=function(id){
        $location.path("/chargeType/add/"+id);
    }
    
    $scope.view=function(id){
        $location.path("/chargeType/view/"+id);
    }
    
    
    
    $scope.deleteRow=function(id){


        ngDialog.openConfirm().then(function() {
            var myURL = 'app/chargeTypeMaster/delete';
            $http({
                url : myURL,
                data : id,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data.success == true) {
                    var tableData = $scope.rowCollection;
                    $scope.result = [];
                    angular.forEach($scope.rowCollection, function(row, idx) {
                        if (row.id != id) {
                            $scope.result.push(row);
                        }

                    });
                    $scope.rowCollection = $scope.result;
                    logger.logSuccess("Charge Type Deleted Successfully");
                } else {
                    logger.logError("Error in Delete Charge Type!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Charge Type!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    
    }
});
   


app.controller('chargeTypeAddCtrl', function($scope,$stateParams, $rootScope,validationService,toaster, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window) {
  
    $scope.checkChargeType = function() {
        var chargetype = $scope.input.chargeType;
        $http.post('app/chargeTypeMaster/checkChargeType', chargetype).success(function(datas) {
                     
            if (datas.success == true) {
               logger.logError("Charge Type already exists");
               $scope.input.chargeType='';
            } else {
                $scope.exist = false;
            }

        }).error(function(data) {

        });
    };
    
    $scope.checkChargeTypeedit = function() {
        var chargetype = $scope.input.chargeType;
        $http.post('app/chargeTypeMaster/editcheckChargeType',  $scope.input).success(function(datas) {
                     
            if (datas.success == true) {
               logger.logError("Charge Type already exists");
               $scope.input.chargeType='';
            } else {
                $scope.exist = false;
            }

        }).error(function(data) {

        });
    };
    
    
    $scope.cancel=function(){
        $location.path("/chargeType/list");
    }
    
    
    
    $scope.input={
            id:'',
            chargeType:'',
            remarks:'',
            active:true
           
    }
    $scope.functiondata = function() {
        $scope.id = $stateParams.chargeTypeId;
        if ($scope.id != undefined && $scope.id != null && $scope.id != '') {
            $scope.edit = true;
            $http.post('app/chargeTypeMaster/editChargeType', $scope.id).success(function(datas) {
            
                if (datas.success == true) {
                    
                    var chargeTypesBean= datas.lchargeTypesBean[0];
                    $scope.input={
                            id:chargeTypesBean.id,
                            chargeType:chargeTypesBean.text,
                            remarks:chargeTypesBean.remarks,
                            active:true
                           
                    }
                } else {
                    $scope.exist = false;
                }

            }).error(function(data) {

            });
            
        } else {
            $scope.edit = false;            
        }
    }
    $scope.functiondata();
    
    $scope.save=function(){


        if (new validationService().checkFormValidity($scope.chargeTypemasterForm)) {
            $scope.saveForm();
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.chargeTypemasterForm.$validationSummary), 5500, 'trustedHtml');
        }
    
    }
    
    $scope.update=function(){


        if (new validationService().checkFormValidity($scope.chargeTypemasterForm)) {
            $scope.updateForm();
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.chargeTypemasterForm.$validationSummary), 5500, 'trustedHtml');
        }
    
    }
    
    $scope.saveForm=function(){
        $http.post('app/chargeTypeMaster/insertChargeType', $scope.input).success(function(datas) {
            console.log(datas.success);
            if (datas.success == true) {
                logger.logSuccess("Data Saved Successfully");
                $location.path("/chargeType/list");
            } else {
                $scope.exist = false;
            }

        }).error(function(data) {

        });
    }
    
    
    $scope.updateForm=function(){
        $http.post('app/chargeTypeMaster/updateChargeType', $scope.input).success(function(datas) {
            console.log(datas.success);
            if (datas.success == true) {
                logger.logSuccess("Data Saved Successfully");
                $location.path("/chargeType/list");
            } else {
                $scope.exist = false;
            }

        }).error(function(data) {

        });
    }
    
    
    
    
});
   

app.controller('chargeTypeViewCtrl', function($scope,$stateParams, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window) {
    $scope.id = $stateParams.chargeTypeId;
    $http.post('app/chargeTypeMaster/editChargeType', $scope.id).success(function(datas) {
        
        if (datas.success == true) {
            
            var chargeTypesBean= datas.lchargeTypesBean[0];
            $scope.input={
                    id:chargeTypesBean.id,
                    chargeType:chargeTypesBean.text,
                    remarks:chargeTypesBean.remarks,
                    active:'YES'
                   
            }
        } else {
           
        }

    }).error(function(data) {

    });
    
    $scope.cancel=function(){
        $location.path("/chargeType/list");
    }
});
   