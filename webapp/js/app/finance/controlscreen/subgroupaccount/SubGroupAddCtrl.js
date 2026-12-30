'use strict';
app.factory('SUBGRP', function($http, $q, logger) {
    var SUBGRP = new Object();
    SUBGRP.getGrpHeadList = function(i) {
        var grpHeadData = $q.defer();
        var grpHeadList;
        $http.post('app/subgroupacct/getGrpHdDrpDwn').success(function(datas) {
            grpHeadList = datas.objGrpHeadBeanBean;
            if(datas.message == "success"){
                grpHeadData.resolve(grpHeadList);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        console.log(grpHeadData.promise);
        return grpHeadData.promise
    }
    return SUBGRP;
});

app.controller('SubGroupAddCtrl', function($scope, $rootScope,sharedProperties,SUBGRP,$injector,
        logger,$http, $location,utilsService,validationService,toaster) {
    sharedProperties.getObject();
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.accountType = [];
    $scope.viewDisable=true;

    $scope.submit = function(subGroupAcctForm,subGroupData) {
        if (new validationService().checkFormValidity($scope.subGroupAcctForm)) {
            if(!subGroupData.edit){
                var isSGExists = $scope.checkUniqueName(subGroupData.subGroupName);
                if(!isSGExists){
                    $scope.save();    
                }else{
                    toaster.pop('error', "Group Name Already Exists");    
                }    
            }else{
                $scope.save();
            }            
            
        } else {
            toaster.pop('error', "Please fill the required fields",
                    logger.getErrorHtmlNew($scope.subGroupAcctForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
        
    $scope.subGroupData = {
        subGroupCode : '',  subGroupName : '',  grpHeadCode : '', subGroupDesc : '', sgType :'G', edit : false, lAttributes:[]
    };
        
    $scope.attributeList = [];
    $scope.subGroupAcctList = [];
    
    $scope.getattributeList = function() {
        $scope.from = 0;
        $scope.to = 100;

        var url = 'app/accounthead/getAttributeList';
        $http.get(url).success(function(data) {
            $scope.attributeList = data.lAttributeList;
        });
    };
    $scope.getattributeList();
    
    $scope.getAutoSuggestList = function() {
        var url = 'app/subgroupacct/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.objSubGroupAccountBeanBean)) {
                $scope.subGroupAcctList = data.objSubGroupAccountBeanBean;
            }
        }).error(function(data) {
            $scope.subGroupAcctList = [];
        });
    }
    $scope.getAutoSuggestList();
    
    /**
     * check Duplicate Name
     */
    $scope.checkUniqueName = function(subGroupName){
        var screenName= 'subGroupAcctMaster', fieldName='subGroupName', isExists=false;
        $.ajax({
            type : "GET",
            url : 'app/commonUtility/checkUniqueNameExists?codeAndName='+subGroupName+'&formfield='+fieldName+'&screenName='+screenName,
            data : "",
            async: false,
            contentType: false,
            processData: false,
            success : function(response) {
                if(response)
                    isExists=true;
                else
                    isExists=false;
            }           
        });       
        return isExists;
    }
    
    /**
     * auto suggest text box for 'Sub Group Name' field
     */
    $scope.fetchSelectedSubGrpAccountName = function($model,subGroupData){
        if($scope.subGroupAcctList.length>0){
            angular.forEach($scope.subGroupAcctList, function(key,index){
                debugger;
                if ($model === key.subGroupName){
                    subGroupData.subGroupName = key.subGroupName;    
                }else{
                    subGroupData.subGroupName=$model;
                }  
            })
              
            
        }else{
            subGroupData.subGroupName=$model;
        }
        return subGroupData.subGroupName;
      }
    
    
    $scope.grpHeadTypeList=[];
    $scope.tempList = SUBGRP.getGrpHeadList();
    console.log($scope.tempList);
    $scope.tempList.then(function(data){
        $scope.grpHeadTypeList = data;
    });
    
    $scope.$watch('subGroupData.grpHeadCode', function(newValue, oldValue) {
        if(newValue != ""){
            $scope.subGroupData.grpHeadCode = newValue;
        }
    });
    
    $scope.changeToUpperCase = function(subGroupName){
        $scope.subGroupData.subGroupName=subGroupName.toUpperCase();
    }
        
    /*************** Fedch Data on Edit Row from list page *********************/
    var subGroupCode = $location.search().subGroupCode;
    if(subGroupCode==undefined){
        console.log("data undefined");
    }else{
        var myURL = 'app/subgroupacct/edit';
        $http({
            method : 'post',
            url : myURL,
            data : subGroupCode,
        }).success(function(data) {
            $scope.subGroupData.subGroupCode = data.objSubGroupAccountBeanBean[0].subGroupCode;
            $scope.subGroupData.subGroupName = data.objSubGroupAccountBeanBean[0].subGroupName;
            $scope.subGroupData.grpHeadCode = data.objSubGroupAccountBeanBean[0].grpHeadCode;
            $scope.subGroupData.grpHeadName = data.objSubGroupAccountBeanBean[0].grpHeadName;
            $scope.subGroupData.subGroupDesc = data.objSubGroupAccountBeanBean[0].subGroupDesc;
            $scope.subGroupData.lAttributes = data.objSubGroupAccountBeanBean[0].lAttributes;
            if(data.objSubGroupAccountBeanBean[0].sgType!=null){
                $scope.subGroupData.sgType = data.objSubGroupAccountBeanBean[0].sgType;}
            else{
                $scope.subGroupData.sgType = 'select';}
            
            $scope.subGroupData.edit = true;
        }).error(function(data) {
            logger.logError("Error in Delete Subgroup Account Master!");
        });
    }
        
    // Save Method
    $scope.save = function() {
         var subGroupData = $scope.subGroupData;           
         if (subGroupData.edit) {
             $http.post('app/subgroupacct/update', subGroupData).success(function(result) {
                 if (result == false) {
                     logger.logError("Subgroup Account Code  Already Exist");
                 } else {
                     logger.logSuccess("Subgroup Account Code updated successfully");
                     $location.path("/controlscreen/subgroupaccount/SubGroupList");
                 }
             }).error(function(data) {
                 console.log(data);
             });
         } 
        else {
            
            $scope.validated = true;
            var errors = [];
            $http.post('app/subgroupacct/add', subGroupData).success(function(result) {
                if (result == false) {
                    logger.logError("Subgroup Account Name Already Exist");
                } else {
                    logger.logSuccess("Subgroup Account Code added successfully");
                    $location.path("/controlscreen/subgroupaccount/SubGroupList");
                }
            }).error(function(data) {
                console.log(data);
            });
        }
   };
           
    // cancel Functionality
    $scope.cancel = function() {
          $location.path("/controlscreen/subgroupaccount/SubGroupList");
    };

});

/**
 * typeahead suggest ***********************
 */
'use strict';
app.filter('concatSubGrpName', function() {
    return function(input, viewValue) {       
        if (input && input.length) {            
            var obj = {};
            obj.subGroupName = viewValue;
            if (input.indexOf(viewValue) === -1) {
                input.unshift(obj);                
            }
            return input;
        } else {
            return [];
        }
    };
});