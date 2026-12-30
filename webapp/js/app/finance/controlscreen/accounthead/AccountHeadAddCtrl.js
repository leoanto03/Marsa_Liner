'use strict';
app.controller('AccountHeadAddCtrl', function($scope, $rootScope, $http, $location, logger,
        utilsService,$state,sharedProperties,$window,validationService,toaster) {
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    
    $scope.accountHeadData = {
            accountHeadCode : '',
            subGroupAccountCode : '',
            accountHeadName : '',
            subGroupAccountName : '',
            currencyCode : '',
            serviceType : '',
            acctHeadStatus: false,
            acctHeadStatusView : '',
            edit : false,
            lAttributes :[],
            createdBy : '',
            createdDate: '',
              modifiedBy: '',
            modifiedDate: '',
            isMandatory : 'N',
            subGroupCode:'',
            gucoa:''

    };

    $scope.SubGroupValidateData = {
            edit : false,
            subGrpAcctCodeEdit : false
    };
    
    $scope.viewDisable=true;

    $scope.groupHeadList = [];
    $scope.subGroupHeadList =[];
    $scope.acctHeadList = [];
    $scope.currencyList = [];
    $scope.attributeList = [];
    $scope.subGroupList =[];

    $scope.getattributeList = function() {
        $scope.from = 0;
        $scope.to = 100;

        var url = 'app/accounthead/getAttributeList';
        $http.get(url).success(function(data) {
            $scope.attributeList = data.lAttributeList;
        });
    };
    $scope.getattributeList();
    /**
     * Drop Down Functionality
     */
    $scope.getDropdownvalue = function() {
              $http.get('app/accounthead/getSubGroup').success(function(data) {
              var grpList=[];
              for(var i=0;i<data.subGroupHeadList.length;i++){
                  grpList.push({
                      id:data.subGroupHeadList[i].subGroupAccountCode,
                      text:data.subGroupHeadList[i].subGroupAccountName
                  });
                  $scope.subGroupHeadList=grpList;
              }
         });
              
              $http.get('app/accounthead/getSubGroupname').success(function(data) {
                  var grpList=[];
                  for(var i=0;i<data.subGroupList.length;i++){
                      grpList.push({
                          id:data.subGroupList[i].subGroupAccountCode,
                          text:data.subGroupList[i].subGroupAccountName
                      });
                      $scope.subGroupList=grpList;
                  }
             });

          $http.get('app/exchangerate/getCurrencyList').success(function(datas) {
              $scope.currencyList =datas.currencyList;
              console.log("$scope.currencyList::::::::::::::::::::::::::::::");
              console.log($scope.currencyList);
          });
          
          
          $http.get('app/accounthead/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount).success(function(data) {
              if (data.success == true && !utilsService.isUndefinedOrNull(data.lAccountHeadMasterBeanBean)) {
                  $scope.acctHeadList = data.lAccountHeadMasterBeanBean;
              }
          }).error(function(data) {
              $scope.acctHeadList = [];
              logger.logError("Error Please Try Again");
          });
          
          $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
              debugger;
              $scope.tempCompanyList = datas;
              $scope.companyList = datas;
            
              }).error(function(datas) {
          });
      };

  $scope.getDropdownvalue();

  /**
   * auto suggest text box for 'Account Head Name' field
   */
  $scope.fetchSelectedAccountHeadName = function($model,accountHeadData){
      if($scope.acctHeadList.length>0){
          angular.forEach($scope.acctHeadList, function(key,index){
              if ($model === key.accountHeadName){
                  accountHeadData.accountHeadName = key.accountHeadName;    
              }else{
                  accountHeadData.accountHeadName=$model;
              }  
          })
            
          
      }else{
          accountHeadData.accountHeadName=$model;
      }
      return accountHeadData.accountHeadName;
    }
  
  
  /**
   * check Duplicate Name
   */
  
  
  
  
  
  
  
  
  
  
  $scope.checkUniqueName = function(accountHeadName){
      var screenName= 'accountHeadMaster', fieldName='accountHeadName', isExists=false;
      $.ajax({
          type : "GET",
          url : 'app/commonUtility/checkUniqueNameExists?codeAndName='+accountHeadName+'&formfield='+fieldName+'&screenName='+screenName,
          data : "",
          success : function(response) {
              if(response)
                  isExists=true;
              else
                  isExists=false;
          }           
      });       
      return isExists;
  }
  
  $scope.changeToUpperCase = function(accountHeadName){
      $scope.accountHeadData.accountHeadName=accountHeadName.toUpperCase();
  }

      $scope.cancel = function() {
        $location.path("/controlscreen/accounthead/AccountHeadList");
      };


      $scope.$watch('accountHeadData.subGroupAccountCode', function(newValue, oldValue) {
          if (newValue != '' && newValue != undefined) {
              $http.post('app/accounthead/getSubgroupAttributeMapping', newValue).success(function(datas) {
                  $scope.accountHeadData.lAttributes = datas;
              }).error(function(datas) {
                  logger.logError("Error Please Try Again");
              });
          }else{
              $scope.accountHeadData.lAttributes = [];
          }
     });
    /**
     * fetch data on Edit Row Click
     */
    $scope.edit=false;
    var accountHeadCode = $location.search().subGroupAcctCode;

    if(accountHeadCode == undefined){
        var accountHeadCode = $scope.accountHeadData.accountHeadCode;
        var accountHeadName = $scope.accountHeadData.accountHeadName;
        var subGroupAccountCode = $scope.accountHeadData.subGroupAccountCode;
        var description = $scope.accountHeadData.description;
        var type = $scope.accountHeadData.type;
        var subGroupAccountName=$scope.accountHeadData.subGroupAccountName;
        $scope.accountHeadData.edit=false;
    }else {
        $http.post('app/accounthead/edit',accountHeadCode).success(function(result) {

            if (result.edit == false) {
                logger.logError("Please Try Again");
            } else {
                console.log("Editing result :::::::::::::::::viewwwwwwwwwwww::::::::::::::::::::::::   ");
                console.log(result);
                $scope.accountHeadData.accountHeadCode=result.accountHeadCode;
                $scope.accountHeadData.accountHeadName=result.accountHeadName;
                $scope.accountHeadData.subGroupAccountCode = $scope.accountHeadData.subGroupAccountCode;
                $scope.accountHeadData.description=result.description;
                $scope.accountHeadData.type=result.type;
                $scope.accountHeadData.subGroupAccountName=result.subGroupAccountName;
                $scope.accountHeadData.currencyCode = result.currencyCode;
                $scope.accountHeadData.serviceType = result.serviceType;
                $scope.accountHeadData.acctHeadStatus = result.acctHeadStatus;
                $scope.accountHeadData.isMandatory= result.isMandatory;
                $scope.accountHeadData.subGroupCode= result.subGroupCode;
                $scope.accountHeadData.gucoa= result.gucoa;
                
                //add 4 column
                

                $scope.accountHeadData.createdBy= result.createdBy;
                $scope.accountHeadData.createdDate= result.createdDate;
                $scope.accountHeadData.modifiedBy= result.modifiedBy;
                $scope.accountHeadData.modifiedDate= result.modifiedDate;
                //add
                $scope.accountHeadData.lAttributes= result.lAttributes;
                if (result.acctHeadStatus === "true" || result.acctHeadStatus === true) {
                    $scope.accountHeadData.acctHeadStatus = true;
                } else {
                    $scope.accountHeadData.acctHeadStatus = false;
                }
                /*if(result.isMand=="true")
                    $("#mand").prop('checked',true);
                else if(result.isMand=="false"){
                    $("#mand").prop('checked',false);
                }*/
                $scope.accountHeadData.edit=true;
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }


    /*$scope.$validationOptions = {
        isolatedScope : $scope
    };*/

    $scope.submit = function(accountHeadData,SubGroupAccountForm) {
        if (new validationService().checkFormValidity($scope.SubGroupAccountForm)) {
            if (accountHeadData.edit == false) {
            	
            	var screenName = 'accountHeadMaster';
                var fieldName = 'accountHeadName';

                $http.get('app/commonUtility/checkUniqueNameExists', {
                    params: {
                        codeAndName: accountHeadData.accountHeadName,
                        formfield: fieldName,
                        screenName: screenName
                    }
                }).success(function(response) {
                	  if (response) {
                          logger.logError("Account Head Name Already Exists..!");
                          return;
                      }

                      $scope.save(accountHeadData);
                }).error(function(data) {
                    console.log("Error checking name", data);
                });
                
            	/*
                var acctHeadNameExists = $scope.checkUniqueName(accountHeadData.accountHeadName);
                if (acctHeadNameExists) {
                    toaster.pop('error', "Account Head Name Already Exists..!");  
                }
                else
                    $scope.save(accountHeadData);
            */}else{
                $scope.save(accountHeadData);
            }
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.SubGroupAccountForm.$validationSummary), 5500, 'trustedHtml');
        }
    };

    $scope.Duplicate = function (accountHeadData) {
        return $http.post('app/accounthead/checkAccHeadNameExist', accountHeadData);
    };
    
    /***
     * save and update functionality ******************************************************************************
     */
       $scope.save = function(accountHeadData) {
           debugger;
           if (accountHeadData.edit == false) {
               var addRowData = accountHeadData;
               $http.post('app/accounthead/add', addRowData).success(function(result) {
                   if (result) {
                       logger.logSuccess("Saved successfully!");
                       $state.go('app.finance.controlscreen.accounthead');
                   } else {
                       logger.logError("Not Saved!");
                   }
               }).error(function(result) {
                   console.log("data" + result);
               });
           }
           else{
                   var updateRowData = accountHeadData;
                   $http.post('app/accounthead/update', updateRowData).success(function(result) {
                       if (result) {
                           logger.logSuccess("Updated successfully!");
                           $state.go('app.finance.controlscreen.accounthead');
                       } else {
                           logger.logError("Not Updated!");
                       }
                   }).error(function(data) {
                       console.log("data" + data);
                   });
           }
       }

});
/**
 * typeahead suggest ***********************
 */
'use strict';
app.filter('concatAcctHeadName', function() {
    return function(input, viewValue) {       
        if (input && input.length) {            
            var obj = {};
            obj.accountHeadName = viewValue;
            if (input.indexOf(viewValue) === -1) {
                input.unshift(obj);                
            }
            return input;
        } else {
            return [];
        }
    };
});