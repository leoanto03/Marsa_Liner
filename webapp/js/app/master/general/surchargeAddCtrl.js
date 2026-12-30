'use strict';
app.controller('surchargeAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$injector,sharedProperties,toaster,validationService) {
    	
	
  
    
	//Cancel Functionality
    
    $scope.cancel = function() {
        $location.path("general/surcharge");
    };
    
    
    $scope.accountList = [];
    $scope.surchargeList =[];
    $scope.checked=false;
	$scope.viewDisable=true;
    
    $scope.surchargeData = {
            surchargeCode : '', surchargeName : '', shortName : '', accountHeadCode : '', accountHeadName : '', description : '',
            isActive : true, isDefault : 'Y', surDeclrn : 'Y', locChargeIdfn : 'Y',rowId : '',isEdit : false
        }
    
    // Validation for Row Id for allowing Only Numbers
       
       $scope.$watch('surchargeData.rowId', function(newValue, oldValue) {
           console.log(newValue);
           var index_dot, arr = String(newValue).split("");
           if (arr.length == undefined)
               return;
           else if (arr.length === 0)
               return;
           else if (arr.length === 1 && (arr[0] == '' || arr[0] === '.'))
               return;
           else if (arr.length === 2 && newValue === '.')
               return;
           else if ((newValue != undefined && newValue != '' && isNaN(newValue)) || ((index_dot = String(newValue).indexOf('.')) != -1 && String(newValue).length - index_dot > 0)) {
               $scope.surchargeData.rowId = oldValue;

           }
       });
    
    
    
    /* Fetching Drop Down */

	$scope.getDropdownvalue = function() {

		$http.get('app/surcharge/getAccountHead').success(function(datas) {

			$scope.accountList = datas.accountList;		

		}).error(function(data) {

		});
		
		 var limit =0, offset=0, url = 'app/surcharge/list?limit=' + limit + '&offset=' + offset;
		 $http.get(url).success(function(datas) {		     
		        if(datas.lSurChargeBean.length>0){
		            $scope.surchargeList = datas.lSurChargeBean;		            
		        }
		        else{
		            $scope.surchargeList = [];
		        }
		    }).error(function(data) {
		    });
	}
	$scope.getDropdownvalue();
	
  /**** Auto suggestion text box for Surcharge Name *****/
    
    $scope.fetchSelectedSurchargeName = function(model,surchargeData) {
        if($scope.surchargeList.length>0){
            for (var i=0; i< $scope.surchargeList.length; i++) {
              if (model === $scope.surchargeList[i].surchargeName){
                  surchargeData.surchargeName = $scope.surchargeList[i].surchargeName;    
              }else{
                  surchargeData.surchargeName=model;
              }
            }
        }else{
            surchargeData.surchargeName=model ;
        }
        return surchargeData.surchargeName;
      }
	
	
	$scope.reset=function(){
        $scope.surchargeData=[];
        $scope.getDropdownvalue();
    }
    
    
    
	
	
	//Save Functionality	
    $scope.save = function(surchargeMasterForm,surchargeData) {
        
        
        if (new validationService().checkFormValidity($scope.surchargeMasterForm)) {
        
            var isActive = $scope.surchargeData.isActive;
            if(isActive == true)
                $scope.surchargeData.isActive = 'T';
            else
                $scope.surchargeData.isActive = 'F';
            //isActive = true ? $scope.surchargeData.isActive = 'T' : $scope.surchargeData.isActive = 'F';
            var isDefault = $scope.surchargeData.isDefault;
            if(isDefault == true)
                $scope.surchargeData.isDefault = 'T';
            else
                $scope.surchargeData.isDefault = 'F';
            //isDefault = "true" ? $scope.surchargeData.isDefault = 'T' : $scope.surchargeData.isDefault = 'F';
            
                $http.post('app/surcharge/add', surchargeData).success(function(result) {
    
                    if (result == false) {
                        logger.logError("Surcharge Name already exists");
    
                    } else {
                        logger.logSuccess("SurCharge Master added successfully");
                        $location.path('general/surcharge');
                    }
                });
        }       
 
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.surchargeMasterForm.$validationSummary), 5000, 'trustedHtml');
                       }
        };
        
        
        
        
        $scope.update= function(surchargeMasterForm,surchargeData) {
            
            if (new validationService().checkFormValidity($scope.surchargeMasterForm)) {
            
                var isActive = $scope.surchargeData.isActive;
                if(isActive == true){
                    $scope.surchargeData.isActive = 'T';
                }
                else
                    $scope.surchargeData.isActive = 'F';
                //isActive = "true" ? $scope.surchargeData.isActive = 'T' : $scope.surchargeData.isActive = 'F';

                var isDefault = $scope.surchargeData.isDefault;
                if(isDefault == true)
                    $scope.surchargeData.isDefault = 'T';
                else
                    $scope.surchargeData.isDefault = 'F';
                //isDefault = "true" ? $scope.surchargeData.isDefault = 'T' : $scope.surchargeData.isDefault = 'F';
                
               
            
            $http.post('app/surcharge/update', surchargeData).success(function(result) {
    
                console.log("result" + result);
    
                if (result == false) {
                    logger.logError("Surcharge Name already exists");
    
                } else {
                    logger.logSuccess("SurCharge Master Updated successfully");
                    $location.path('general/surcharge');
                }
            });
            
                
                   
            } else{
                
                toaster.pop('error', "Please fill the required fields", 
                        logger.getErrorHtmlNew($scope.surchargeMasterForm.$validationSummary), 5000, 'trustedHtml');
                return false;
                
                
               
                           }
      
    };
 
    
    //edit Functionality
    
    
    
 // Edit functionality
    
    $scope.isEdit=false;
    
    
  var surchargeCode = $location.search().surchargeCode;
  if(surchargeCode == undefined){
      $scope.surchargeData.isEdit=false;
  }
  else{
      
      $http.post('app/surcharge/edit',surchargeCode).success(function(result) {
          
          if (result.isEdit == false) {
              logger.logError("Please Try Again");
          } else {
              console.log("result***************for viewwwwwwwwwwwwwwwwww*******");
              console.log(result);
             $scope.surchargeData.surchargeCode = result.surchargeCode;
             $scope.surchargeData.surchargeName = result.surchargeName;
             $scope.surchargeData.shortName = result.shortName;
             $scope.surchargeData.accountHeadCode = result.accountHeadCode;
             
             $scope.surchargeData.description = result.description;
             $scope.surchargeData.createdBy = result.createdBy;
             $scope.surchargeData.createdDate = result.createdDate;
             $scope.surchargeData.modifiedBy = result.modifiedBy;
             $scope.surchargeData.modifiedDate = result.modifiedDate;
             
             $scope.surchargeData.surDeclrn = result.surDeclrn;
             $scope.surchargeData.locChargeIdfn = result.locChargeIdfn;
             $scope.surchargeData.rowId = result.rowId;
             
            $scope.surchargeData.isEdit=result.isEdit;
            
            
            if (result.isActive == 'T')
                $scope.surchargeData.isActive = true;
            else
                $scope.surchargeData.isActive = false;
            if (result.isDefault == 'T')
                $scope.surchargeData.isDefault = true;
            else
                $scope.surchargeData.isDefault = false;
             
          }
            
         }).error(function(data) {

         });
  }
  
  $scope.reset1=function(){
      
      $http.post('app/surcharge/edit',surchargeCode).success(function(result) {
          if (result.isEdit == false) {
              logger.logError("Please Try Again");
          } else {
              console.log("result**********************");
              console.log(result);
             $scope.surchargeData.surchargeCode = result.surchargeCode;
             $scope.surchargeData.surchargeName = result.surchargeName;
             $scope.surchargeData.shortName = result.shortName;
             $scope.surchargeData.accountHeadCode = result.accountHeadCode;
             
             $scope.surchargeData.description = result.description;
           
             
             $scope.surchargeData.surDeclrn = result.surDeclrn;
             $scope.surchargeData.locChargeIdfn = result.locChargeIdfn;
             $scope.surchargeData.rowId = result.rowId;
             
            $scope.surchargeData.isEdit=result.isEdit;
            
            
            if (result.isActive = 'Y')
                $scope.surchargeData.isActive = true;
            else
                $scope.surchargeData.isActive = false;
            if (result.isDefault = 'Y')
                $scope.surchargeData.isDefault = true;
            else
                $scope.surchargeData.isDefault = false;
             
          }
            
         }).error(function(data) {

         });
  }


      
      
});