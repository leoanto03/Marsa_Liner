app.controller('assetCategoryAddCtrl', function($scope,$state,$http,ngDialog, logger,$location,$controller,$injector, 
        sharedProperties, toaster,$rootScope,validationService) {
        
        $scope.dataLoopCount = 0;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.updatedData = [];
        $scope.rowCollection = [];
        $scope.categoryList = [];   
        $scope.displayedCollectionMethod = [];
        $scope.isEditDepreciation = false;        
        $scope.displayedCollection = [];
        $scope.itemsByPage = 150;
        $scope.numPages=0;
        $scope.isEdit = false;
        $scope.assetApprDetailList = [];
        
        $scope.rowCollectionItem =[];
        $scope.displayedCollectionItem = [];
        
        $scope.rowCollectionAppreciation = [];
        $scope.displayedCollectionAppreciation = [];
        
        $scope.assetCategoryObj={
                assetCategoryId :'',
        		assetCategoryName:'',
        	 depreciationDetailList : []
        };
        
       
        
        $scope.deletedIds = [];
        $scope.deletedDepreciationIds = [];

        $scope.cancelAsset = function(){
            $state.go('app.finance.asset.assetCategory.list');
        };
        
        $scope.validate = function(assetCategoryAddForm,assetCategoryObj,assetApprDetail) {
           
            if (new validationService().checkFormValidity($scope.assetCategoryAddForm)) {
                var assetDepreciationDetail = $scope.rowCollectionAppreciation;
                $scope.assetCategoryObj.depreciationDetailList = assetDepreciationDetail;
                if ($scope.assetCategoryObj.depreciationDetailList.length == 0) {
                    logger.logError("Please Add Atleast one Appreciation/Depreciation!");
                } else {
                    $scope.save();
                }
            	             
            } else {
                toaster.pop('error', "Please fill the required fields", 
                        logger.getErrorHtmlNew($scope.assetCategoryAddForm.$validationSummary), 5500, 'trustedHtml');
            }
        }
        
        $scope.save = function() {
         
        $http.post('app/assetCategory/save',  $scope.assetCategoryObj).success(function(result) {
            if (result) {
                logger.logSuccess("Saved successfully!");
                $state.go('app.finance.asset.assetCategory.list');
            } else {
                logger.logError("Not Saved!");
                    }
        });
        }

        
        $scope.depreciationMethod = {
                depreciationMethodsId : 0,
                valuationType : '',
                computationMethod : '',
                computationMethodId : '',
                aggressiveFactor : '',
                method : '',
                methodId : '',
                noOfDepreciation : '',
                periodLength : '',
                endingDate : '',
                id : '',
                text : ''
            };
        
        //reset
        $scope.reset = function(assetCategoryAddForm) {
            $scope.dum = $scope.depreciationMethod;
            $scope.assetCategoryObj.assetCategoryName = '';
            $scope.assetCategoryObj.assetCategoryId = '';
            $scope.depreciationDetailList = [];
            $scope.rowCollectionAppreciation = [];            
           /* $scope.depreciationMethod.valuationType =''; */
            $scope.depreciationMethod.computationMethod =''; 
            $scope.depreciationMethod.computationMethodId =''; 
            $scope.depreciationMethod.aggressiveFactor =''; 
            $scope.depreciationMethod.method =''; 
            $scope.depreciationMethod.methodId =''; 
            $scope.depreciationMethod.noOfDepreciation =''; 
            $scope.depreciationMethod.periodLength =''; 
            $scope.depreciationMethod.endingDate =''; 
            $scope.depreciationMethod.id =''; 
            $scope.depreciationMethod.depreciationMethodsId = 0; 
            $scope.depreciationMethod.text =''; 
            
        };
        
        $scope.validateDepreciation = function(assetCategoryAddForm, depreciationMethod) {
            if (new validationService().checkFormValidity(assetCategoryAddForm)) {
                if (!$scope.isEdit) {
                    $scope.saveDepriciationAppreciation(depreciationMethod);
                }
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(assetCategoryAddForm.$validationSummary), 555000, 'trustedHtml');
            }
        };

        $scope.saveDepriciationAppreciation = function(depreciationMethod) {
            $scope.rowCollectionAppreciation.push(depreciationMethod);
           
        };
        
        $scope.removeApprRow = function() {
            for (var i = 0; i < $scope.rowCollectionAppreciation.length; i++) {
                if ($scope.rowCollectionAppreciation[i].select) {
                    $scope.deletedDepreciationIds.push({
                        "valuationType" : $scope.rowCollectionAppreciation[i].valuationType,
                        "computationMethod" : $scope.rowCollectionAppreciation[i].computationMethod,
                        "depreciationMethodsId" : $scope.rowCollectionAppreciation[i].depreciationMethodsId
                    });
                    $scope.rowCollectionAppreciation.splice(i, 1);
                }
            }
        };
        
        $scope.chkAllDep = false;
        $scope.checkAllDepreciation = function(rowCollectionAppreciation, checkBox) {
            if (checkBox) {
                $scope.chkAllDep = true;
            } else {
                $scope.chkAllDep = false;
            }
            angular.forEach($scope.rowCollectionAppreciation, function(value, key) {
                value.select = $scope.chkAllDep;
            });
        };
        
        //dialog-starts
        $scope.date = '';
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1; // January is 0!
        var yyyy = today.getFullYear();

        if (dd < 10) {
            dd = '0' + dd;
        }
        if (mm < 10) {
            mm = '0' + mm;
        }

        $scope.cancelDepreciationAppreciation = function() {
            ngDialog.close();
        }
        
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.date = today;
        
        $scope.$watch('depreciationMethod.endingDate', function(newValue, oldValue) {
            if (newValue != "") {
                var fromDate = newValue;
                var toDate = oldValue;
                fromDate = fromDate.split("/");
                fromDate = new Date(fromDate[2], fromDate[1], fromDate[0]);
                toDate = toDate.split("/");
                toDate = new Date(toDate[2], toDate[1], toDate[0]);

                if ($scope.depreciationMethod.endingDate == $scope.date) {
                    $scope.depreciationMethod.endingDate = $scope.date;
                } else {
                    if ($scope.depreciationMethod.endingDate < $scope.date) {
                        logger.logError("Ending Date Should be greater than the Current Date!");
                        $scope.depreciationMethod.endingDate = '';
                    }
                }

            }

        });
        
        $scope.computationMethodList = [];
        $scope.methodsList = [];

        if ($scope.depreciationMethod.valuationType == 'A') {
            $scope.computationMethodList = $scope.appreComputationMethosList;
            $scope.methodsList = $scope.appreMethodsList;
            
        } else {
            $scope.computationMethodList = $scope.depreComputationMethosList;
            $scope.methodsList = $scope.depreMethodsList;
        }

        $scope.setComputationMethod = function() {
            $scope.depreciationMethod.computationMethodId = '';
            if ($scope.depreciationMethod.valuationType == 'A') {
                $scope.computationMethodList = $scope.appreComputationMethosList;
                $scope.methodsList = $scope.appreMethodsList;
            } else {
                $scope.computationMethodList = $scope.depreComputationMethosList;
                $scope.methodsList = $scope.depreMethodsList;
            }
        }
        
        $scope.getDropDownList = function() {
            $http.get('app/depreciationmethod/getDropDownList').success(function(response) {
                if (response.success == true) {
                    $scope.appreComputationMethosList = response.appreComputationMethosList;
                    $scope.depreComputationMethosList = response.depreComputationMethosList;
                    $scope.appreMethodsList = response.appreMethodsList;
                    $scope.depreMethodsList = response.depreMethodsList;
                    $scope.setComputationMethod();

                } else if (response.message == '') {
                    logger.logError(response.message);
                }
            });
        }

        $scope.getDropDownList();
      //dialog-Ends
        
        
       
        
});      

app.controller('assetCategoryEditCtrl', function($scope, $state, $http, ngDialog, logger, $location, $controller, $injector, sharedProperties, toaster, $rootScope, $stateParams, validationService) {
    //Edit Screen
    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.categoryList = [];   
    $scope.displayedCollectionMethod = [];
    $scope.isEditDepreciation = false;  
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.numPages = 0;
    $scope.isEdit = true;

    $scope.rowCollectionItem = [];
    $scope.displayedCollectionItem = [];

    $scope.rowCollectionAppreciation = [];
    $scope.displayedCollectionAppreciation = [];

   
    
    $scope.assetCategoryObj={
            assetCategoryId :'',
            assetCategoryName:'',
         depreciationDetailList : []
    };
    
    $scope.depreciationMethod = {
            depreciationMethodsId : 0,
            valuationType : '',
            computationMethod : '',
            computationMethodId : '',
            aggressiveFactor : '',
            method : '',
            methodId : '',
            noOfDepreciation : '',
            periodLength : '',
            endingDate : '',
            id : '',
            text : ''
        };
    
    $scope.deletedIds = [];
    $scope.deletedDepreciationIds = [];

    //cancel
    $scope.cancelAsset = function(){
        $state.go('app.finance.asset.assetCategory.list');
    };
    
    //getcat Name
    var assetCategoryId = $stateParams.assetCategoryId;
    var url ='app/assetCategory/getAssetCategoryEditList?assetCategoryId=' + assetCategoryId;
    $http.get(url).success(function(result) {
        $scope.assetCategoryObj.assetCategoryName = result.assetCategoryName;
        $scope.assetCategoryObj.assetCategoryId =result.assetCategoryId;

    }).error(function(result) {
        logger.logError("Error Please Try Again");
    });
    
  //assetList Name
    var url = 'app/assetCategory/depreciationlist?assetCategoryId=' + assetCategoryId;
    $http.get(url).success(function(response) {
        $scope.rowCollectionAppreciation = response.depreciationList;
        //sample
        /*for(i=0;i<response.depreciationList.length;i++){
            $scope.depreciationMethod.aggressiveFactor = response.depreciationList[i].aggressiveFactor;
        }*/
    });
    
   
   
        
   
    
    
    //pop box
    $scope.validateDepreciation = function(deprecationAppreciationMethodForm, depreciationMethod) {
        if (new validationService().checkFormValidity(deprecationAppreciationMethodForm)) {
            if ($scope.isEdit) {
                $scope.saveDepriciationAppreciation(depreciationMethod);
            }
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(deprecationAppreciationMethodForm.$validationSummary), 555000, 'trustedHtml');
        }
    };

    $scope.saveDepriciationAppreciation = function(depreciationMethod) {
        $scope.rowCollectionAppreciation.push(depreciationMethod);
       
    };
    
    //check validate
    $scope.validate = function(assetCategoryAddForm, assetCategoryObj, itemDetail) {
        if ($scope.isEdit) {
            $scope.update(assetCategoryAddForm, assetCategoryObj, itemDetail);
        }        
    };
    
    $scope.chkAllDep = false;
    $scope.checkAllDepreciation = function(rowCollectionAppreciation, checkBox) {
        if (checkBox) {
            $scope.chkAllDep = true;
        } else {
            $scope.chkAllDep = false;
        }
        angular.forEach($scope.rowCollectionAppreciation, function(value, key) {
            value.select = $scope.chkAllDep;
        });
    };
       
    
    $scope.removeApprRow = function() {
        for (var i = 0; i < $scope.rowCollectionAppreciation.length; i++) {
            if ($scope.rowCollectionAppreciation[i].select) {
                $scope.deletedDepreciationIds.push({
                    "valuationType" : $scope.rowCollectionAppreciation[i].valuationType,
                    "computationMethod" : $scope.rowCollectionAppreciation[i].computationMethod,
                    "depreciationMethodsId" : $scope.rowCollectionAppreciation[i].depreciationMethodsId
                });
                $scope.rowCollectionAppreciation.splice(i, 1);
            }
        }
    };
    
  //dialog-starts
    $scope.date = '';
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!
    var yyyy = today.getFullYear();

    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }

    $scope.cancelDepreciationAppreciation = function() {
        ngDialog.close();
    }
    
    var today = dd + '/' + mm + '/' + yyyy;
    $scope.date = today;
    
    $scope.$watch('depreciationMethod.endingDate', function(newValue, oldValue) {
        if (newValue != "") {
            var fromDate = newValue;
            var toDate = oldValue;
            fromDate = fromDate.split("/");
            fromDate = new Date(fromDate[2], fromDate[1], fromDate[0]);
            toDate = toDate.split("/");
            toDate = new Date(toDate[2], toDate[1], toDate[0]);

            if ($scope.depreciationMethod.endingDate == $scope.date) {
                $scope.depreciationMethod.endingDate = $scope.date;
            } else {
                if ($scope.depreciationMethod.endingDate < $scope.date) {
                    logger.logError("Ending Date Should be greater than the Current Date!");
                    $scope.depreciationMethod.endingDate = '';
                }
            }

        }

    });
    
    $scope.computationMethodList = [];
    $scope.methodsList = [];

    if ($scope.depreciationMethod.valuationType == 'A') {
        $scope.computationMethodList = $scope.appreComputationMethosList;
        $scope.methodsList = $scope.appreMethodsList;
        
    } else {
        $scope.computationMethodList = $scope.depreComputationMethosList;
        $scope.methodsList = $scope.depreMethodsList;
    }

    $scope.setComputationMethod = function() {
        $scope.depreciationMethod.computationMethodId = '';
        if ($scope.depreciationMethod.valuationType == 'A') {
            $scope.computationMethodList = $scope.appreComputationMethosList;
            $scope.methodsList = $scope.appreMethodsList;
        } else {
            $scope.computationMethodList = $scope.depreComputationMethosList;
            $scope.methodsList = $scope.depreMethodsList;
        }
    }
    
    $scope.getDropDownList = function() {
        $http.get('app/depreciationmethod/getDropDownList').success(function(response) {
            if (response.success == true) {
                $scope.appreComputationMethosList = response.appreComputationMethosList;
                $scope.depreComputationMethosList = response.depreComputationMethosList;
                $scope.appreMethodsList = response.appreMethodsList;
                $scope.depreMethodsList = response.depreMethodsList;
                $scope.setComputationMethod();

            } else if (response.message == '') {
                logger.logError(response.message);
            }
        });
    }

    $scope.getDropDownList();    
  //dialog-Ends
    
    //update
    $scope.update = function(assetCategoryAddForm, assetCategoryObj) {

        var assetPropertiesDetail = $scope.rowCollectionItem;
        var assetDepreciationDetail = $scope.rowCollectionAppreciation;        
        $scope.assetCategoryObj.depreciationDetailList = assetDepreciationDetail; 
        $scope.assetCategoryObj.isDeletedIds = $scope.deletedIds;
        $scope.assetCategoryObj.isDeletedDepreciationIds = $scope.deletedDepreciationIds;

       
            if ($scope.assetCategoryObj.depreciationDetailList.length == 0) {
                logger.logError("Please Add Atleast one Appreciation/Depreciation!");
            } else {
                $http.post('app/assetCategory/update', assetCategoryObj).success(function(result) {
                    if (result == true) {
                        logger.logSuccess("Updated Successfully!");
                        $state.go('app.finance.asset.assetCategory.list');
                    } else {
                        logger.logError("Not Updated!");
                    }
                });
            }
        

    };
    
    //reset
    $scope.reset = function(assetCategoryAddForm) {
        var url = 'app/assetCategory/getAssetCategoryEditList?assetCategoryId=' + assetCategoryId;
        $http.get(url).success(function(result) {
            
            $scope.assetCategoryObj.assetCategoryName = result.assetCategoryName;
            $scope.assetCategoryObj.assetCategoryId =result.assetCategoryId;
            

        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
        
        var url = 'app/assetCategory/depreciationlist?assetCategoryId=' + assetCategoryId;
        $http.get(url).success(function(response) {
            $scope.rowCollectionAppreciation = response.depreciationList;            
        });
    };
    
});


