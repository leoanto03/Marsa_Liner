
'use strict';
app.controller('consigneeAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal,$state, utilsService,$injector,sharedProperties,toaster,validationService) {

    $scope.cancel = function() {
        $location.path("/general/consignee");
    };
    $scope.consigneeTypeHeadList = [];
    
    
    $scope.consigneeData = {
            conId :'',
            conName : '',
            consigneedetail :'',
            isActive : ''
      };
    
    
    
    
    $scope.checked=false;
    $scope.consigneeDataClear = {};
    $scope.consigneeValidateData = {
            isEdit : false,
            conIdEdit : false
        };
    $scope.consigneeDataClear = angular.copy($scope.consigneeData);

    
    
    $scope.getAutoSuggestDropdownList = function(limit, offset) {
        limit =1,offset=100;
        var url = 'app/consignee/list?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.consigneeTypeHeadList = data.lConsigneeBean;
            } else {
                $scope.consigneeTypeHeadList = [];
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    $scope.getAutoSuggestDropdownList();
    
    /**
     * auto suggest text box for 'Account Head Name' field
     */
    $scope.fetchSelectedConsigneeName = function($model,consigneeData){
        if($scope.consigneeTypeHeadList.length>0){
            angular.forEach($scope.consigneeTypeHeadList, function(key,index){
                if ($model === key.conName){
                    consigneeData.conName = key.conName;    
                }else{
                    consigneeData.conName=$model;
                }  
            })            
            
        }else{
            consigneeData.conName=$model;
        }
        return consigneeData.conName;
      }
    
    /**
     * check Duplicate Name
     */
    $scope.checkUniqueName = function(conName){
        var screenName= 'consigneeMaster', fieldName='consigneeName', isExists=false;
        $.ajax({
            type : "GET",
            url : 'app/commonUtility/checkUniqueNameExists?codeAndName='+conName+'&formfield='+fieldName+'&screenName='+screenName,
            data : "",
            async: false,
            contentType: false,
            processData: false,
            success : function(response) {
                debugger;
                if(response)
                    isExists=true;
                else
                    isExists=false;
            }           
        });       
        return isExists;
    }
    
    
    $scope.cancelConsignee = function() {
        $scope.consigneeData = angular.copy($scope.consigneeDataClear);
        $state.go('app.master.general.consignee');

    }
    
    
    
    
    $scope.reset=function(){
        $scope.consigneeData=[];
        $scope.consigneeValidateData=[];
     
        $scope.FetchingValues(sharedProperties.getObject());
    }
    
    $scope.save = function(consigneeAddForm, consigneeData, consigneeValidateData) {
           $scope.submitted=true;
           
           console.log("send daa")
           console.log(consigneeData)
           if (new validationService().checkFormValidity($scope.consigneeAddForm)) {
               debugger;
               var conNameExists = $scope.checkUniqueName(consigneeValidateData.conName);
               if(conNameExists){
                   toaster.pop('error', "Consignee Name Already Exists..!");
               }else{
                 $http.post('app/consignee/add', consigneeData).success(function(result) {
                       console.log("result" + result);
                       if (result) {
                           logger.logSuccess("Saved successfully!");
                           $state.go('app.master.general.consignee');
                       } else {
                           logger.logError("Error Not Saved!");
                       }
                   }).error(function(result) {
                       console.log("data" + result);
                   });
               }                
           }       
           else{
               toaster.pop('error', "Please fill the required fields", 
                       logger.getErrorHtmlNew($scope.consigneeAddForm.$validationSummary), 5000, 'trustedHtml');
           }     
    };
        
        
        
        $scope.update = function(consigneeAddForm, consigneeData, consigneeValidateData) {
            if (new validationService().checkFormValidity($scope.consigneeAddForm)) {
            $http.post('app/consignee/update', consigneeData).success(function(result) {
                if (result) {
                    logger.logSuccess("Updated successfully!");
                    $state.go('app.master.general.consignee');
                } else {
                    logger.logError("Not Updated!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });

        }
            else{
                toaster.pop('error', "Please fill the required fields", 
                        logger.getErrorHtmlNew($scope.consigneeAddForm.$validationSummary), 5000, 'trustedHtml');
            }
    }

    
    
    
    

  //Fetch Values

  $scope.FetchingValues = function(data) {
      if (data.$$hashKey == undefined) {
          $scope.consigneeData = angular.copy($scope.consigneeDataClear);
          $scope.consigneeValidateData.isEdit = false;
          $scope.consigneeValidateData.conIdEdit = false;

          
      } else {
          $scope.consigneeData.conId = data.conId;
          $scope.consigneeData.conName = data.conName;
          $scope.consigneeData.consigneedetail = data.consigneedetail;
          $scope.consigneeData.isActive = data.isActive;
          $scope.consigneeValidateData.isEdit = true;
          $scope.consigneeValidateData.conIdEdit = true;
      }
  }
  $scope.FetchingValues(sharedProperties.getObject());


    
    
    
    
    



});