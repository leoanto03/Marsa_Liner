app.controller('claimapprovermappingCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $injector,
        $modal, utilsService, sharedProperties, $state,$window,$controller,$stateParams,toaster,validationService) {

    
    $scope.isAdd = false; 
    $scope.hideDownloadIcon= true;
    $scope.hideAddIcon=true;
    $scope.hideDownloadIcon = false;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;
    
 
    $scope.rowCollection = [];
    $scope.displayCollection = [];
    $scope.displayedCollection = [];
    
    $scope.departmentList = [];
    $scope.employeeList = [];
    $scope.level1ApproverList = [];
    $scope.level2ApproverList = [];
    $scope.approverLevelList = [{"id" : "L1","text" : "Level 1 Approver"}, {"id" : "L2","text" : "Level 2 Approver"}];
    
    
    
    $scope.claimApproverMapping={
            claimAppMapId : 0,
            departmentId : '',
            department : '',             
            employeeId : '',     
            employee : '',
            levelOneApprover : '',
            levelTwoApprover : '',
            success : false,
            approverLevelList : '',
            approverLevel : 'L1',
            approverEmailId : '',
            isActive : '',
            isApproved : ''
    }
    
    $http.get('app/claimapprovermapping/claimApproverMappingList').success(function(data) {
        if (data != null) {
            debugger;
            console.log(data);
            $scope.rowCollection = data.lclaimApproverMappingList;
            console.log($scope.rowCollection);
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
    $http.get('app/claimapprovermapping/userlist').success(function(datas) {
        
        $scope.employeeList = datas.lUserMasterBean;
        
    });
    
    
    $http.get('app/claimapprovermapping/departmentList').success(function(data) {
        if (data != null) {//app/agent/departmentList
            debugger;
            $scope.departmentList = data;
        }
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
    
    $http.get('app/claimapprovermapping/approverMailList').success(function(data) {
        if (data != null) {
            debugger;
            $scope.level1ApproverList = data;
            $scope.level2ApproverList = data;
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
    
    $scope.$watch('claimApproverMapping.employee', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {            

            var url = 'app/claimapprovermapping/getEmpDtl' + newValue;
            $http.post(url,newValue).then(function(result) {
                $scope.approverEmailId = result.data;
            });      
            
            $http.post('app/claimapprovermapping/getEmpDtl?' + 'empId='+newValue).success(function(data){
                
                $scope.claimApproverMapping.approverEmailId = data.lclaimApproverMappingList[0].approverEmailId;
                
 

            });
            
            
        }
    });
    
    
    $scope.$watch('agentCorrection.vesselCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var url = 'app/loadingSummary/voyageList?vesselCode=' + newValue;
            $http.get(url).then(function(result) {
                $scope.voyageList = result.data;
            });
        }
    });
    
    
    $scope.$watch('agentCorrection.vesselCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var url = 'app/loadingSummary/voyageList?vesselCode=' + newValue;
            $http.get(url).then(function(result) {
                $scope.voyageList = result.data;
            });
        }
    });

    
    $scope.fetchSelectedlevel1Approver = function($model,claimApproverMapping){
        if($scope.level1ApproverList.length>0){
            angular.forEach($scope.level1ApproverList, function(key,index){
                if ($model === key.id){
                    claimApproverMapping.levelOneApprover = key.id;    
                }else{
                    claimApproverMapping.levelOneApprover = $model;
                }  
            })
              
            
        }else{
            claimApproverMapping.levelOneApprover=$model;
        }
        return claimApproverMapping.levelOneApprover;
      }
    
    
    $scope.fetchSelectedlevel2Approver = function($model,claimApproverMapping){
        if($scope.level2ApproverList.length>0){
            angular.forEach($scope.level2ApproverList, function(key,index){
                if ($model === key.id){
                    claimApproverMapping.levelTwoApprover = key.id;    
                }else{
                    claimApproverMapping.levelTwoApprover=$model;
                }  
            })
              
            
        }else{
            claimApproverMapping.levelTwoApprover=$model;
        }
        return claimApproverMapping.levelTwoApprover;
      }

    
    $scope.reset = function(){
        $scope.claimApproverMapping={
                claimAppMapId : 0,
                departmentId : '',
                department : '',             
                employeeId : '',          
                employee : '',
                levelOneApprover : '',
                levelTwoApprover : '',
                success : false,
                approverLevelList : '',
                approverLevel : 'L1',
                approverEmailId : '',
                isActive : ''            
        }
    }
    
    
    $scope.save = function(claimApproverMapping){
        console.log($scope.claimApproverMapping);
        if(claimApproverMapping.department != "" && claimApproverMapping.department != null && claimApproverMapping.department != undefined){
            console.log('dep - val');
        }else{console.log('Select any department');logger.logError('Select any department');return false;}
        if(claimApproverMapping.employee != "" && claimApproverMapping.employee != null){
            console.log('1app - valid');    
            
        }else{
            //console.log(document.getElementById('txtLevelTwoApprover').value);
            console.log('Select Employee Name');logger.logError('Select Employee Name');return false;
        }
        if(claimApproverMapping.approverEmailId != "" && claimApproverMapping.approverEmailId != null){
            console.log('1app - valid');    
            
        }else{
            //console.log(document.getElementById('txtLevelTwoApprover').value);
            console.log('Enter valid E-Mail for Level 1 Approver');logger.logError('Enter valid E-Mail Id');return false;
        }
        /*if(claimApproverMapping.levelTwoApprover != "" && claimApproverMapping.levelTwoApprover != null && claimApproverMapping.levelTwoApprover != undefined){
        
            console.log('2app - valid');
            
        }else{
            //console.log(document.getElementById('txtLevelTwoApprover').value);
            console.log('Enter valid E-Mail for Level 2 Approver');logger.logError('Enter valid E-Mail Id for Level 2 Approver');return false;
        }*/
          
       /* $http.post('app/claimapprovermapping/chkDepartment', claimApproverMapping).success(function(result) {            
            if (result.success == true) {
                logger.logSuccess("Saved Sucessfully");
                $scope.claimApproverMapping={
                        claimAppMapId : 0,
                        departmentId : '',
                        department : '',                                       
                        levelOneApprover : '',
                        levelTwoApprover : '',
                        success : false 
                }
                $scope.rowCollection = result.lclaimApproverMappingList;
            } else {
                logger.logError("Unable to claim. Please try again");
            }
        }).error(function(data) {    
            logger.logError("Error Please Try Again");
        });*/
        
        $http.post('app/claimapprovermapping/save', claimApproverMapping).success(function(result) {            
            if (result.success == true) {
                logger.logSuccess("Saved Sucessfully");
                $scope.claimApproverMapping={
                        claimAppMapId : 0,
                        departmentId : '',
                        department : '',             
                        employeeId : '',       
                        employee : '',
                        levelOneApprover : '',
                        levelTwoApprover : '',
                        success : false,
                        approverLevelList : '',
                        approverLevel : 'L1',
                        approverEmailId : '',
                        isActive : '',
                        isApproved : ''
                }
                $scope.rowCollection = result.lclaimApproverMappingList;
            } else {
                logger.logError("Department already exists");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });  
    }
    
    
    $scope.delete = function(objItem){$scope.fetchSelectedlevel1Approver = function($model,claimApproverMapping){
        if($scope.level1ApproverList.length>0){
            angular.forEach($scope.level1ApproverList, function(key,index){
                if ($model === key.id){
                    claimApproverMapping.levelOneApprover = key.id;    
                }else{
                    claimApproverMapping.levelOneApprover = $model;
                }  
            })
              
            
        }else{
            claimApproverMapping.levelOneApprover=$model;
        }
        return claimApproverMapping.levelOneApprover;
      }
    
    
    $scope.fetchSelectedlevel2Approver = function($model,claimApproverMapping){
        if($scope.level2ApproverList.length>0){
            angular.forEach($scope.level2ApproverList, function(key,index){
                if ($model === key.id){
                    claimApproverMapping.levelTwoApprover = key.id;    
                }else{
                    claimApproverMapping.levelTwoApprover=$model;
                }  
            })
              
            
        }else{
            claimApproverMapping.levelTwoApprover=$model;
        }
        return claimApproverMapping.levelTwoApprover;
      }
        console.log(objItem.claimAppMapId);
        $http.post('app/claimapprovermapping/delete', objItem.claimAppMapId).success(function(result) {            
            if (result) {
                logger.logSuccess("Deleted Sucessfully");
                //$state.go('app.finance.controlscreen.claimapprovermapping'); 
                $scope.rowCollection = result.lclaimApproverMappingList;
            } else {
                logger.logError("Unable to claim. Please try again");
            }
        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });     
    }
    
    
    
    $scope.getList = [];
    $scope.edit = function(objItem){        
        $scope.claimApproverMapping.claimAppMapId = objItem.claimAppMapId;
        $scope.claimApproverMapping.departmentId = objItem.departmentId;
        $scope.claimApproverMapping.employeeId = objItem.employeeId;
        $scope.claimApproverMapping.department = objItem.department;
        $scope.claimApproverMapping.employee = objItem.employee;
        $scope.claimApproverMapping.levelOneApprover = objItem.levelOneApprover;
        $scope.claimApproverMapping.levelTwoApprover = objItem.levelTwoApprover;

        $scope.claimApproverMapping.approverLevel = objItem.approverLevel;
        $scope.claimApproverMapping.approverEmailId = objItem.approverEmailId;
        $scope.claimApproverMapping.isActive = objItem.isActive;
        $scope.claimApproverMapping.isApproved = objItem.isApproved;
        
        ngDialog.open({
            scope : $scope,
            template : 'views/finance/controlscreen/claimapprovermapping/claimapprovermappingEdit',
            controller : $controller('claimapprovermappingEditCtrl', {
                $stateParams :$stateParams,
                $scope : $scope, 
                $rootScope :$rootScope, 
                $http:$http, 
                $location:$location,
                logger:logger, 
                utilsService:utilsService, 
                $state:$state, 
                $window:$window
            }),
            showClose : false,
            closeByDocument : false,
            closeByEscape : false,
            preCloseCallback : $scope.getList
        });
        
        $scope.claimApproverMapping={
                claimAppMapId : 0,
                departmentId : '',
                department : '',             
                employeeId : '',          
                employee : '',
                levelOneApprover : '',
                levelTwoApprover : '',
                success : false,
                approverLevelList : '',
                approverLevel : '',
                approverEmailId : '',
                isActive : '',
                isApproved :''
        }    
    }
   
    
    
    
});


app.controller('claimapprovermappingEditCtrl', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    debugger;
    console.log($scope.departmentList + "department LIst");
    
    $scope.level1ApproverList = [];
    $scope.level2ApproverList = [];
    $scope.chkApr = false;
    $scope.statusList = [{"id" : "Y","text" : "Active"}, {"id" : "N","text" : "Inactive"}];
    
    $scope.claimApproverMappingEdit={
            claimAppMapId : 0,
            departmentId : '',
            department : '',             
            employeeId : '',
            employee : '',
            levelOneApprover : '',
            levelTwoApprover : '',
            success : false,
            approverLevelList : '',
            approverLevel : '',
            approverEmailId : '',
            isActive : 'Y',
            isApproved : ''
    }
    
    
    $scope.claimApproverMappingEdit = $scope.claimApproverMapping;
    $scope.claimApproverMappingEdit.department = $scope.claimApproverMapping.departmentId;
    $scope.claimApproverMappingEdit.employee = $scope.claimApproverMapping.employeeId;
    $scope.claimApproverMappingEdit.approverLevel = $scope.claimApproverMapping.approverLevel;
    $scope.claimApproverMappingEdit.isActive = $scope.claimApproverMapping.isActive;
    $scope.claimApproverMappingEdit.isApproved = $scope.claimApproverMapping.isApproved;
    
    if($scope.claimApproverMappingEdit.isApproved == 'Y'){
        $scope.chkApr = true;
    }
    
    console.log("department List"+$scope.claimApproverMapping.department);
    console.log("department List"+$stateParams);
    $scope.cancel = function() {
        ngDialog.close();    
    };
    
    
    $http.get('app/claimapprovermapping/approverMailList').success(function(data) {
        if (data != null) {
            debugger;
            $scope.level1ApproverList = data;
            $scope.level2ApproverList = data;
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
     
    
    $scope.update = function(claimApproverMapping){
        console.log(claimApproverMapping);
        if(claimApproverMapping.department != "" && claimApproverMapping.department != null && claimApproverMapping.department != undefined){
            console.log('dep - val');$scope 
        }else{console.log('Select any department');logger.successlogError('Select any department');return false;}
        if(claimApproverMapping.employee != "" && claimApproverMapping.employee != null){
            console.log('1app - valid');    
            
        }else{
            //console.log(document.getElementById('txtLevelTwoApprover').value);
            console.log('Select Employee Name');logger.logError('Select Employee Name');return false;
        }
        if(claimApproverMapping.approverEmailId != "" && claimApproverMapping.approverEmailId != null){
            console.log('1app - valid');
            
        }else{
            //console.log(document.getElementById('txtLevelTwoApprover').value);
            console.log('Enter valid E-Mail');logger.logError('Enter valid E-Mail');return false;
        }
        /*if(claimApproverMapping.levelTwoApprover != "" && claimApproverMapping.levelTwoApprover != null && claimApproverMapping.levelTwoApprover != undefined){
        
            console.log('2app - valid');
            
        }else{
            //console.log(document.getElementById('txtLevelTwoApprover').value);
            console.log('Enter valid E-Mail for Level 2 Approver');logger.logError('Enter valid E-Mail Id for Level 2 Approver');return false;
        }*/
        
        $http.post('app/claimapprovermapping/edit', claimApproverMapping).success(function(result) {            
            if (result.success == true) {
                logger.logSuccess("Updated Sucessfully");
                $scope.rowCollection = result.lclaimApproverMappingList;
                ngDialog.close(); 
            } else {
                logger.logError("Unable to claim. Please try again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    
    
    
});