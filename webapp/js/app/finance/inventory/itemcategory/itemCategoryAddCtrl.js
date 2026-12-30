define([ 'hospital/inventory/inventory' ], function(module) {

'use strict';

    module.registerController('itemCategoryAddCtrl', function($scope,$state,$http,ngDialog, logger,$location,$controller,$injector, sharedProperties, toaster,$rootScope,validationService) {
        
        $scope.displayedCollection = [];
        $scope.itemsByPage = 150;
        $scope.numPages=0;
        $scope.isEdit = false;
        
        $scope.rowCollectionItem =[];
        $scope.displayedCollectionItem = [];
        
        $scope.itemCategoryObj={
                categoryName : '',
                categoryTypeId : '',
                parentCategory : '',
                salesTaxesId : '',
                incomeAccountId : '',
                purchaseTaxesId : '',
                expenseAccountId : '',
                itemCategoryId : '',
                categoryTypeName : '',
                parentCategoryName : '',
                purchaseTaxesName : '',
                salesTaxesName : '',
                expenseAccountName : '',
                incomeAccountName : '',
                parentCategoryId : '',
                qualityCheck : 'N',
                itemCategoryAccountId : '',
                grnAttributeId : '',
                batchNo : 'N',
                mrp : 'N',
                expiryDate : 'N',
                manufactureDetails : 'N',
                propertyDetailList : []
        };
        
        $scope.itemPropertiesObj = {
                propertyTypeId : '',
                propName : '',
                propLength : '',
                propValue : '',
                defaultValSingleDropProp : '',
                manditory : 'N',
                dateName : '',
                lengthValue : '',
                decimalValue : '',
                defaultsValue : '',
                defaultValueList : '',
                typeId : '',
                typeName : '',
                isSelected : 'N',
                itemCategoryPropertyId : ''
           };
        
        $scope.categoryList = [];
        $scope.parentCategoryList = [];
        $scope.salesList = [];
        $scope.incomeAccountList = [];
        $scope.purchaseList = [];
        $scope.expenseAccountList = [];
                
        $scope.cancelItem = function(){
            $state.go("app.hospital.inventory.manageitemcategory.list");
        };
        
        $http.get('hospital/inventory/manageitemcategory/getCategoryList').success(function(datas) {
            $scope.categoryList = datas.categoryList; 
        });
        
        $http.get('hospital/inventory/manageitemcategory/getParentCategoryList').success(function(datas) {
            $scope.parentCategoryList = datas.parentCategoryList; 
        });
        
        $http.get('hospital/inventory/manageitemcategory/getSalesList').success(function(datas) {
            $scope.salesList = datas.salesList; 
        });
        
        $http.get('hospital/inventory/manageitemcategory/getPurchaseList').success(function(datas) {
            $scope.purchaseList = datas.purchaseList; 
        });
        
        $http.get('hospital/inventory/manageitemcategory/getIncomeAccountList').success(function(datas) {
            $scope.incomeAccountList = datas.incomeAccountList; 
        });
        
        $http.get('hospital/inventory/manageitemcategory/getExpenseAccountList').success(function(datas) {
            $scope.expenseAccountList = datas.expenseAccountList; 
        });
        
        $scope.itemCategory = {
            accounts : []
        };
        
        $scope.cancelProperty = function() {
            ngDialog.close();
        }; 
        
        $scope.checkCatgeoryName = function(categoryName){
            
            $http.get('hospital/inventory/manageitemcategory/checkCategoryName?categoryName=' + categoryName).success(function(datas) {
                
                if(datas!=0){
                    logger.logError('Category Name Already Exist!');
                    $scope.itemCategoryObj.categoryName = '';
                }
                
            }).error(function(datas) {
            });
            
        }
        
        $scope.getGrnAttributeValues = function(parentCategoryId){
            
            if(parentCategoryId!=""){
                
                var myURL = 'hospital/inventory/manageitemcategory/getGrnAttributeList?parentCategoryId';
                $http({
                    method : 'post',
                    url : myURL,
                    data : parentCategoryId,
                }).success(function(result) {
                    
                    if(result.grnAttributeList[0].batchNo=="t"){
                        $scope.itemCategoryObj.batchNo = 'Y';
                    }else{
                        $scope.itemCategoryObj.batchNo = 'N';
                    }
                    
                    if(result.grnAttributeList[0].mrp=="t"){
                        $scope.itemCategoryObj.mrp = 'Y';
                    }else{
                        $scope.itemCategoryObj.mrp = 'N';
                    }
                    
                    if(result.grnAttributeList[0].expiryDate=="t"){
                        $scope.itemCategoryObj.expiryDate = 'Y';
                    }else{
                        $scope.itemCategoryObj.expiryDate = 'N';
                    }
                    
                    if(result.grnAttributeList[0].manufactureDetails=="t"){
                        $scope.itemCategoryObj.manufactureDetails = 'Y';
                    }else{
                        $scope.itemCategoryObj.manufactureDetails = 'N';
                    }
                    
                });
                
            }else{
                $scope.itemCategoryObj.batchNo = 'N';
                $scope.itemCategoryObj.manufactureDetails = 'N';
                $scope.itemCategoryObj.expiryDate = 'N';
                $scope.itemCategoryObj.mrp = 'N';
            }
        }
        
        $scope.reset = function(itemCategoryAddForm) {
            $scope.itemCategoryObj.categoryName = '';
            $scope.itemCategoryObj.categoryTypeId = '';
            $scope.itemCategoryObj.parentCategoryId = '';
            $scope.itemCategoryObj.salesTaxesId = '',
            $scope.itemCategoryObj.incomeAccountId = '',
            $scope.itemCategoryObj.purchaseTaxesId = '',
            $scope.itemCategoryObj.expenseAccountId = '',
            $scope.itemCategoryObj.qualityCheck = 'N',
            $scope.itemCategoryObj.batchNo = 'Y',
            $scope.itemCategoryObj.mrp = 'Y',
            $scope.itemCategoryObj.expiryDate = 'Y',
            $scope.itemCategoryObj.manufactureDetails = 'Y',
    
            $scope.rowCollectionItem = []
        };
        
        $scope.validate = function(itemCategoryAddForm,itemCategoryObj,itemDetail){
            if(new validationService().checkFormValidity($scope.itemCategoryAddForm)){
                if(!$scope.isEdit){
                    $scope.save(itemCategoryAddForm,itemCategoryObj,itemDetail);
                }
            }else{
                toaster.pop('error', "Please fill the required fields", 
                        logger.getErrorHtmlNew($scope.itemCategoryAddForm.$validationSummary), 555000, 'trustedHtml');
            }
        };
        
        $scope.save = function(itemCategoryAddForm,itemCategoryObj,itemDetail) {
            var itemPropertiesDetail = $scope.rowCollectionItem;
            $scope.itemCategoryObj.propertyDetailList= itemPropertiesDetail;    
            
            if(itemPropertiesDetail.length>0){
                $http.post('hospital/inventory/manageitemcategory/add', itemCategoryObj).success(function(result) {
                if (result==true) {
                    logger.logSuccess("Saved successfully!");
                    $state.go('app.hospital.inventory.manageitemcategory.list');
                } else {
                    logger.logError("Not Saved!");
                }
            });
                
            }else{
                logger.logError("Please Add Atleast One Item Properties!");
            }
            
        };
        
        $scope.addNewRow = function(){
            $scope.callDialog($scope, $http, ngDialog, logger,$injector, sharedProperties, toaster,$rootScope);
        };
        
        $scope.callDialog = function($scope, $http, ngDialog, logger,$injector, sharedProperties, toaster,$rootScope){
            ngDialog.open({
                scope: $scope,
                template: 'views/hospital/inventory/itemcategory/itemCategoryAddItem',
                controller: $controller('itemCategoryAddItemCtrl', {
                    $scope: $scope,
                    $http:$http,
                    ngDialog:ngDialog,
                    logger:logger,
                    $injector:$injector, 
                    sharedProperties:sharedProperties, 
                    toaster:toaster,
                    $rootScope:$rootScope
                }),
                className: 'ngdialog-theme-plain',
                showClose: false,
                closeByDocument: false,
                closeByEscape: false,
            });
        };
        
        $scope.getListValue = function(data){
            for(var i=0;i<data.length;i++){
                if(data[i].isSelected){
                    data[i].isSelected = false;               
                    $scope.rowCollectionItem.push(data[i]);
                }
            }
            
            ngDialog.close();
            
         };
        
    });
    
    module.registerController('itemCategoryAddItemCtrl', function($scope,$state,$http,ngDialog, logger,$location,$controller,$injector, sharedProperties, toaster,$rootScope) {
        
        $scope.dataLoopCount = 0;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.updatedData = [];
        $scope.rowCollection = [];
        $scope.displayedCollection = [];
        $scope.itemsByPage = 150;
        $scope.propertyList = [];

        $scope.cancelReq = function() {
            ngDialog.close();
        };
        
        $http.get('hospital/inventory/manageitemcategory/getPropertyList').success(function(datas) {
            $scope.propertyList = datas.propertyList; 
        });
        
        $scope.getItemPropertiesList = function(propertyTypeId){
            var url = 'hospital/inventory/manageitemcategory/getItemPropertiesDetail?propertyTypeId='+propertyTypeId;
            $http.get(url).success(function(data) {
                if (data) {
                    $scope.rowCollection = data;
                 }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        };
        
    });
    
    module.registerController('itemCategoryEditCtrl', function($scope,$state,$http,ngDialog, logger,$location,$controller,$injector, sharedProperties, toaster,$rootScope,$stateParams,validationService) {
        
        $scope.displayedCollection = [];
        $scope.itemsByPage = 150;
        $scope.numPages=0;
        $scope.isEdit = true;
        
        $scope.rowCollectionItem =[];
        $scope.displayedCollectionItem = [];
        
        var itemCategoryId = $stateParams.itemCategoryId;
        
        $scope.itemCategoryObj={
                categoryName : '',
                categoryTypeId : '',
                parentCategory : '',
                salesTaxesId : '',
                incomeAccountId : '',
                purchaseTaxesId : '',
                expenseAccountId : '',
                itemCategoryId : '',
                categoryTypeName : '',
                parentCategoryName : '',
                purchaseTaxesName : '',
                salesTaxesName : '',
                expenseAccountName : '',
                incomeAccountName : '',
                parentCategoryId : '',
                qualityCheck : 'N',
                itemCategoryAccountId : '',
                grnAttributeId : '',
                batchNo : 'N',
                mrp : 'N',
                expiryDate : 'N',
                manufactureDetails : 'N',
                propertyDetailList : []
        };
        
        $scope.itemPropertiesObj = {
                propertyTypeId : '',
                propName : '',
                propLength : '',
                propValue : '',
                defaultValSingleDropProp : '',
                manditory : 'N',
                dateName : '',
                lengthValue : '',
                decimalValue : '',
                defaultsValue : '',
                defaultValueList : '',
                typeId : '',
                typeName : '',
                isSelected : 'N',
                itemCategoryPropertyId : ''
           };
        
        $scope.categoryList = [];
        $scope.parentCategoryList = [];
        $scope.salesList = [];
        $scope.incomeAccountList = [];
        $scope.purchaseList = [];
        $scope.expenseAccountList = [];
                
        $scope.cancelItem = function(){
            $state.go("app.hospital.inventory.manageitemcategory.list");
        };
        
        $http.get('hospital/inventory/manageitemcategory/getCategoryList').success(function(datas) {
            $scope.categoryList = datas.categoryList; 
        });
        
        $http.get('hospital/inventory/manageitemcategory/getParentCategoryList').success(function(datas) {
            $scope.parentCategoryList = datas.parentCategoryList; 
        });
        
        $http.get('hospital/inventory/manageitemcategory/getSalesList').success(function(datas) {
            $scope.salesList = datas.salesList; 
        });
        
        $http.get('hospital/inventory/manageitemcategory/getPurchaseList').success(function(datas) {
            $scope.purchaseList = datas.purchaseList; 
        });
        
        $http.get('hospital/inventory/manageitemcategory/getIncomeAccountList').success(function(datas) {
            $scope.incomeAccountList = datas.incomeAccountList; 
        });
        
        $http.get('hospital/inventory/manageitemcategory/getExpenseAccountList').success(function(datas) {
            $scope.expenseAccountList = datas.expenseAccountList; 
        });
        
        $scope.itemCategory = {
            accounts : []
        };
        
        $scope.cancelProperty = function() {
            ngDialog.close();
        };
        
        var url = 'hospital/inventory/manageitemcategory/getItemCategoryEditList?itemCategoryId=' + itemCategoryId;
        $http.get(url).success(function(result) {
            
            $scope.itemCategoryObj.categoryName = result.categoryName;
            $scope.itemCategoryObj.categoryTypeId = result.categoryTypeId;
            $scope.itemCategoryObj.salesTaxesId = result.salesTaxesId;
            $scope.itemCategoryObj.incomeAccountId = result.incomeAccountId;
            $scope.itemCategoryObj.purchaseTaxesId = result.purchaseTaxesId;
            $scope.itemCategoryObj.expenseAccountId = result.expenseAccountId;
            $scope.itemCategoryObj.itemCategoryId = result.itemCategoryId;
            $scope.itemCategoryObj.parentCategoryId = result.parentCategoryId;
            $scope.itemCategoryObj.itemCategoryAccountId = result.itemCategoryAccountId;
            $scope.itemCategoryObj.grnAttributeId = result.grnAttributeId;
            $scope.rowCollectionItem = result.manageItemPropertiesList;
            
            if(result.qualityCheck=="true"){
                $scope.itemCategoryObj.qualityCheck = 'Y';
            }else{
                $scope.itemCategoryObj.qualityCheck = 'N';
            }
            
            if(result.batchNo=="true"){
                $scope.itemCategoryObj.batchNo = 'Y';
            }else{
                $scope.itemCategoryObj.batchNo = 'N';
            }
            
            if(result.mrp=="true"){
                $scope.itemCategoryObj.mrp = 'Y';
            }else{
                $scope.itemCategoryObj.mrp = 'N';
            }
            
            if(result.expiryDate=="true"){
                $scope.itemCategoryObj.expiryDate = 'Y';
            }else{
                $scope.itemCategoryObj.expiryDate = 'N';
            }
            
            if(result.manufactureDetails=="true"){
                $scope.itemCategoryObj.manufactureDetails = 'Y';
            }else{
                $scope.itemCategoryObj.manufactureDetails = 'N';
            }
        
            
        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
        
        $scope.reset = function(itemCategoryAddForm) {
            var url = 'hospital/inventory/manageitemcategory/getItemCategoryEditList?itemCategoryId=' + itemCategoryId;
            $http.get(url).success(function(result) {
                
                $scope.itemCategoryObj.categoryName = result.categoryName;
                $scope.itemCategoryObj.categoryTypeId = result.categoryTypeId;
                $scope.itemCategoryObj.salesTaxesId = result.salesTaxesId;
                $scope.itemCategoryObj.incomeAccountId = result.incomeAccountId;
                $scope.itemCategoryObj.purchaseTaxesId = result.purchaseTaxesId;
                $scope.itemCategoryObj.expenseAccountId = result.expenseAccountId;
                $scope.itemCategoryObj.itemCategoryId = result.itemCategoryId;
                $scope.itemCategoryObj.parentCategoryId = result.parentCategoryId;
                $scope.itemCategoryObj.itemCategoryAccountId = result.itemCategoryAccountId;
                $scope.rowCollectionItem = result.manageItemPropertiesList;
                $scope.itemCategoryObj.grnAttributeId = result.grnAttributeId;
                
                if(result.qualityCheck=="true"){
                    $scope.itemCategoryObj.qualityCheck = 'Y';
                }else{
                    $scope.itemCategoryObj.qualityCheck = 'N';
                }
                
                if(result.batchNo=="true"){
                    $scope.itemCategoryObj.batchNo = 'Y';
                }else{
                    $scope.itemCategoryObj.batchNo = 'N';
                }
                
                if(result.mrp=="true"){
                    $scope.itemCategoryObj.mrp = 'Y';
                }else{
                    $scope.itemCategoryObj.mrp = 'N';
                }
                
                if(result.expiryDate=="true"){
                    $scope.itemCategoryObj.expiryDate = 'Y';
                }else{
                    $scope.itemCategoryObj.expiryDate = 'N';
                }
                
                if(result.manufactureDetails=="true"){
                    $scope.itemCategoryObj.manufactureDetails = 'Y';
                }else{
                    $scope.itemCategoryObj.manufactureDetails = 'N';
                }
            
                
            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
        };
        
        $scope.addNewRow = function(){
            $scope.callDialog($scope, $http, ngDialog, logger,$injector, sharedProperties, toaster,$rootScope);
        };
        
        $scope.callDialog = function($scope, $http, ngDialog, logger,$injector, sharedProperties, toaster,$rootScope){
            ngDialog.open({
                scope: $scope,
                template: 'views/hospital/inventory/itemcategory/itemCategoryAddItem',
                controller: $controller('itemCategoryAddItemCtrl', {
                    $scope: $scope,
                    $http:$http,
                    ngDialog:ngDialog,
                    logger:logger,
                    $injector:$injector, 
                    sharedProperties:sharedProperties, 
                    toaster:toaster,
                    $rootScope:$rootScope
                }),
                className: 'ngdialog-theme-plain',
                showClose: false,
                closeByDocument: false,
                closeByEscape: false,
            });
        };
        
        $scope.getListValue = function(data){
            for(var i=0;i<data.length;i++){
                if(data[i].isSelected){
                    data[i].isSelected = false;               
                    $scope.rowCollectionItem.push(data[i]);
                }
            }
            
            ngDialog.close();
            
         };
         
         $scope.validate = function(itemCategoryAddForm,itemCategoryObj,itemDetail){
             if(new validationService().checkFormValidity($scope.itemCategoryAddForm)){
                 if($scope.isEdit){
                     $scope.update(itemCategoryAddForm,itemCategoryObj,itemDetail);
                 }
             }else{
                 toaster.pop('error', "Please fill the required fields", 
                         logger.getErrorHtmlNew($scope.itemCategoryAddForm.$validationSummary), 555000, 'trustedHtml');
             }
         };
         
         $scope.checkCatgeoryName = function(categoryName){
             
             $http.get('hospital/inventory/manageitemcategory/checkCategoryName?categoryName=' + categoryName).success(function(datas) {
                 
                 if(datas!=0){
                     logger.logError('Category Name Already Exist!');
                     $scope.itemCategoryObj.categoryName = '';
                 }
                 
             }).error(function(datas) {
             });
             
         }
         
         $scope.update = function(itemCategoryAddForm,itemCategoryObj) {
             
             var itemPropertiesDetail = $scope.rowCollectionItem;
             $scope.itemCategoryObj.propertyDetailList= itemPropertiesDetail;        
             
             if(itemPropertiesDetail.length>0){
                 
                 $http.post('hospital/inventory/manageitemcategory/update', itemCategoryObj).success(function(result) {
                     if (result==true) {
                         logger.logSuccess("Updated successfully!");
                         $state.go('app.hospital.inventory.manageitemcategory.list');
                     } else {
                         logger.logError("Not Updated!");
                     }
                 });
                 
             }else{
                 logger.logError("Please Add Atleast One Item Properties!");
             }
             
         };
         
         $scope.getGrnAttributeValues = function(parentCategoryId){
             
             if(parentCategoryId!=""){
                 
                 var myURL = 'hospital/inventory/manageitemcategory/getGrnAttributeList?parentCategoryId';
                 $http({
                     method : 'post',
                     url : myURL,
                     data : parentCategoryId,
                 }).success(function(result) {
                     
                     if(result.grnAttributeList[0].batchNo=="t"){
                         $scope.itemCategoryObj.batchNo = 'Y';
                     }else{
                         $scope.itemCategoryObj.batchNo = 'N';
                     }
                     
                     if(result.grnAttributeList[0].mrp=="t"){
                         $scope.itemCategoryObj.mrp = 'Y';
                     }else{
                         $scope.itemCategoryObj.mrp = 'N';
                     }
                     
                     if(result.grnAttributeList[0].expiryDate=="t"){
                         $scope.itemCategoryObj.expiryDate = 'Y';
                     }else{
                         $scope.itemCategoryObj.expiryDate = 'N';
                     }
                     
                     if(result.grnAttributeList[0].manufactureDetails=="t"){
                         $scope.itemCategoryObj.manufactureDetails = 'Y';
                     }else{
                         $scope.itemCategoryObj.manufactureDetails = 'N';
                     }
                     
                 });
                 
             }else{
                 $scope.itemCategoryObj.batchNo = 'N';
                 $scope.itemCategoryObj.manufactureDetails = 'N';
                 $scope.itemCategoryObj.expiryDate = 'N';
                 $scope.itemCategoryObj.mrp = 'N';
             }
         }
        
    });
    
});
