'use strict';
    app.controller('creditgroupAddCtrl', function($scope, $rootScope, $http, $location,$state, logger, $log, ngDialog, utilsService, sharedProperties,validationService, toaster) {
        $scope.limit = 0;
        $scope.offsetCount = 100;
        $scope.creditGroupObj={
                groupName:'',
                creditLmtDays:'',
                creditLmtAmt:'',
            credittables:[]
        }
        $scope.groupNameList=[];
        $scope.customerList=[];
        $scope.getCustomer=function(){
            $http.get('finance/creditgrp/getCustomer').success(function(datas) {
                $scope.customerList = datas.customerList;
            }).error(function(data) {
    
            });
        }
            
        $scope.isEdit=false;
        $scope.getCustomer();  
        $scope.groupNameList = function(){
            var url = 'finance/creditgrp/list?limit=' + $scope.limit + '&offset=' + $scope.offsetCount;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    $scope.groupNameList = data.listBean;
                }else{
                    $scope.groupNameList=[];
                }
            });
        }
        $scope.groupNameList();
        
        /**
         * auto suggest text box for 'Group Name' field
         */
        $scope.fetchSelectedGroupName = function($model,creditGroupObj){
            if($scope.groupNameList.length>0){
                angular.forEach($scope.groupNameList, function(key,index){
                    debugger;
                    if ($model === key.groupName){
                        creditGroupObj.groupName = key.groupName;    
                    }else{
                        creditGroupObj.groupName=$model;
                    }  
                })
                  
                
            }else{
                creditGroupObj.groupName=$model;
            }
            return creditGroupObj.groupName;
          }
        
        $scope.loadData=function(){
             
           console.log("table")
            console.log($scope.creditGroupObj.credittables)
            angular.forEach($scope.creditGroupObj.credittables , function(value, index) {
                              
                $scope.$watch('creditGroupObj.credittables['+index+'].mloName', function(newValue, oldValue) {
                  //  $scope.getCustomer();  
                   console.log("watch");
                    //debugger
                   // console.log($scope.customerList);
                    if(newValue!='' && newValue!=undefined){
                    angular.forEach($scope.customerList, function(item, key) {
                       // debugger
                        
                        if($scope.customerList[key].id==newValue){
                        console.log($scope.customerList[key].mloShortName)
                         console.log($scope.customerList[key].id)
                         $scope.creditGroupObj.credittables[index].mloId=$scope.customerList[key].id;
                        $scope.creditGroupObj.credittables[index].mloShortName=$scope.customerList[key].mloShortName;
                        }
                      
                      });
                 }
                    
                });
            });       
        }
        $scope.loadCbpTable = function() {
        var crtable =  {
                select : '',
                
                mloId : '',
                mloName : '',
                mloShortName : '',
             
            };  
        $scope.creditGroupObj.credittables.push(crtable); 
        $scope.loadData();
        }
        $scope.addCredRow = function(tables) {
           
          
            var table = {
                select : '',
                mloId : '',
                mloName : '',
                mloShortName : '',
                
            };
        
            $scope.creditGroupObj.credittables.push(table);
            $scope.loadData();
            }  
         
          
          $scope.removeRow = function(tables) {
              $scope.tablerow = [];
              angular.forEach(tables, function(row, index) {
                  var check = row.select;// $('#section' + index + ':checked').val();
                 console.log(check);
                  if (check == undefined || check == "") {
                      console.log("if");
                      $scope.tablerow.push(row);
                  } else {

                  }
              });
              $scope.creditGroupObj.credittables=$scope.tablerow;
              $scope.loadData()
          };
        
          $scope.loadCbpTable();
          $scope.cancel=function(){
              
              $state.go('app.finance.controlscreen.creditgroup.list')
          }
          $scope.save = function(creditGroupObj,creditGroupAddForm) {              
              if (new validationService().checkFormValidity(creditGroupAddForm)) {
              console.log($scope.creditGroupObj)
              $http.post('finance/creditgrp/save', $scope.creditGroupObj).success(function(result) {
                  
                  console.log(result);
                  if(result) {
                      logger.logSuccess("Saved successfully!");
                     $state.go('app.finance.controlscreen.creditgroup.list');
                  } else {
                      logger.logError("Error in vessel infor");
                  }
              });
              }else {
                  toaster.pop('error', "Please fill the required fields",logger.getErrorHtmlNew(creditGroupAddForm.$validationSummary), 5500, 'trustedHtml');
              }
          }
         
       $scope.nameCheck=function(name){          
           $http.post('finance/creditgrp/namecheck',name).success(function(result) {               
               if(result) {
                   logger.logError("Group Name Already Exist");                 
               }               
           });            
       } 
          
    });
    
   
    app.controller('creditgroupEditCtrl',function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$filter, $window,$stateParams,$state,sharedProperties){
        var path = $location.path();
       
        var splitPath = path.split("/");
        var id= splitPath[splitPath.length - 1];  
        $scope.isEdit=true;
     // alert(id);
        
        
        $scope.creditGroupObj={
                groupName:'',
                creditLmtDays:'',
                creditLmtAmt:'',
                groupId:'',
            credittables:[],
            
        }
       
        $scope.customerList=[];
        $scope.getCustomer=function(){
            
            
            
            $http.get('finance/creditgrp/getCustomer').success(function(datas) {
                $scope.customerList = datas.customerList;
        
            }).error(function(data) {

            });
            }
            
            
            $scope.getCustomer();
            $scope.loadData=function(){
                
               // console.log("table")
                
                 angular.forEach($scope.creditGroupObj.credittables , function(value, index) {
                     console.log($scope.creditGroupObj.credittables)
                   //  debugger        
                     $scope.$watch('creditGroupObj.credittables['+index+'].mloName', function(newValue, oldValue) {
                        
                         //console.log("editwathc");
                  // console.log(newValue) ;
                   //console.log("one");
                   console.log($scope.customerList) ;
                         if(newValue!='' && newValue!=undefined){
                         angular.forEach($scope.customerList, function(item, key) {
                          
                          // console.log("loop");
                           //console.log(newValue) ;
                             if($scope.customerList[key].id==newValue){
                             console.log($scope.customerList[key].mloShortName)
                              console.log($scope.customerList[key].id)
                              $scope.creditGroupObj.credittables[index].mloId=$scope.customerList[key].id;
                             $scope.creditGroupObj.credittables[index].mloShortName=$scope.customerList[key].mloShortName;
                             }
                           
                           });
                      }
                         
                     });
                 });       
            // 
            }
             $scope.loadCbpTable = function() {
             var crtable =  {
                     select : '',
                     
                     mloId : '',
                     mloName : '',
                     mloShortName : '',
                  
                 };  
             $scope.creditGroupObj.credittables.push(crtable); 
             $scope.loadData();
             }
             $scope.addCredRow = function(tables) {
                
               
                 var table = {
                     select : '',
                     mloId: '',
                     mloName : '',
                     mloShortName : '',
                     
                 };
             
                 $scope.creditGroupObj.credittables.push(table);
                 $scope.loadData();
                 }  
              
               
               $scope.removeRow = function(tables) {
                   $scope.tablerow = [];
                   angular.forEach(tables, function(row, index) {
                       var check = row.select;// $('#section' + index + ':checked').val();
                      console.log(check);
                       if (check == undefined || check == "") {
                           console.log("if");
                           $scope.tablerow.push(row);
                       } else {

                       }
                   });
                   $scope.creditGroupObj.credittables=$scope.tablerow;
                   $scope.loadData()
               };
             
               $scope.loadCbpTable();
               $scope.cancel=function(){
                   
                   $state.go('app.finance.controlscreen.creditgroup.list')
               }
               
               //Edit Function 
               $http.post('finance/creditgrp/edit',id).success(function(result) {
                   console.log("edit");
                  
                   console.log(result)
                    $scope.customerList = result.customerList;
                   $scope.creditGroupObj.groupName=result.groupName ;
                   /*$scope.creditGroupObj.creditLmtDays=result.creditLmtDays ;
                   $scope.creditGroupObj.creditLmtAmt=result.creditLmtAmt ;
                   $scope.creditGroupObj.groupId=result.groupId
                   $scope.creditGroupObj.credittables=result.credittables*/
                   $scope.creditGroupObj=result
                  
                   $scope.loadData();
                 
                   $scope.update=function(creditGroupObj){
                       console.log("updatee");
                       console.log($scope.creditGroupObj);
                       
                       $http.post('finance/creditgrp/update', $scope.creditGroupObj).success(function(result) {
                           console.log("updateresultttt");
                           console.log(result);
                           if (result==true) {
                               logger.logSuccess("Updated successfully!");
                               $state.go('app.finance.controlscreen.creditgroup.list');
                           } else {
                               logger.logError("Not Updated!");
                           }
                       })
                   }
                 
                  
               });
});  
'use strict';
app.filter('concatGroupName', function() {
    return function(input, viewValue) {       
        if (input && input.length) {            
            var obj = {};
            obj.groupName = viewValue;
            if (input.indexOf(viewValue) === -1) {
                input.unshift(obj);                
            }
            return input;
        } else {
            return [];
        }
    };
});   