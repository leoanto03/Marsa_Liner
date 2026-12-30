'use strict';

app.controller('banPrefixesAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $injector, validationService,toaster, $filter, $timeout) {

   $scope.banPrefixesList =[]; 
   $scope.vesselList=[];
   isEdit : false;
   
   $scope.cancel = function() {
       $state.go('app.operations.loading.bannedPrefixes');
   };
   
   $scope.banPrefixes = {
           bpId : '',
           fromDate : '',
           toDate : '',
           vesselCode : '',
           prefixes : ''
       };   
    

 /*  $("#requiredDatePick").datetimepicker({
       format : 'DD/MM/YYYY',
       pickTime: true,
   }); 
   
   $("#requiredDateToPick").datetimepicker({
       format : 'DD/MM/YYYY',
       pickTime: true,
   }); */
   
   
           
  /**
   * Dropdown functionality
   */
   function containsSpecialChars(values) {
       const specialChars = /[`!@#$%^&*()_+\-=\[\]{};':"\\|.<>\/?~]/;
       return specialChars.test(values);
     }

   $scope.getDropdownData=function(){
       //Get Vessel dropDown
       $http.get('bunkerRequest/vessel?formCode='+$('#form_code_id').val()).success(function(data) {
           $scope.vesselList = data.vesselList;
       });
   }
   $scope.getDropdownData();
   
   
    $scope.save = function(bpAddForm, banPrefixes) {
        $scope.validationSymbol = false;
        const comma =',';
        if (new validationService().checkFormValidity(bpAddForm)) {
            if (banPrefixes.prefixes != null && banPrefixes.prefixes != '' && banPrefixes.prefixes!=undefined) {
                if (containsSpecialChars(banPrefixes.prefixes)) {
                } else {
                    $scope.validationSymbol = true;
                }
                if ($scope.validationSymbol) {
                $http.post('app/banPrefixes/add', banPrefixes).success(function(result) {
                    if (result.success) {
                        logger.logSuccess("Saved successfully!");
                        $state.go('app.operations.loading.bannedPrefixes');
                    } else {
                        logger.logError(result.message);
                    }
                }).error(function(result) {
                    console.log("result" + result);
                });
                } else {
                    logger.logError("Please use only comma in Banned Prefixes");
                }
            } else {
                logger.logError("Please enter value in Banned Prefixes");
            }
            }

        /*else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.dgMasterAddForm.$validationSummary), 555000, 'trustedHtml');
        }*/
    };    

});
    
app.controller('banPrefixesEditCtrl', function($scope,$state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,toaster,validationService, sharedProperties) {
   
    
    $scope.banPrefixesList =[]; 
    
    $scope.isEdit = true;

    $scope.bpId = sharedProperties.getObject();
    
    $scope.banPrefixes = {
            bpId : '',
            fromDate : '',
            toDate : '',
            vesselCode : '',
            prefixes : '',
            bPrefixes : []
                
        };   
    
   /* $("#requiredDatePick").datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: true,
    }); 
    
    $("#requiredDateToPick").datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: true,
    }); */

    function containsSpecialChars(values) {
        const specialChars = /[`!@#$%^&*()_+\-=\[\]{};':"\\|.<>\/?~]/;
        return specialChars.test(values);
      }
            
   /**
    * Dropdown functionality
    */

    $scope.getDropdownData=function(){
        //Get Vessel dropDown
        $http.get('bunkerRequest/vessel?formCode='+$('#form_code_id').val()).success(function(data) {
            $scope.vesselList = data.vesselList;
        });
    }
    $scope.getDropdownData();
    
    
   

    
    if ($scope.bpId == undefined) {
        var fromDate = $scope.banPrefixes.fromDate;
        var toDate = $scope.banPrefixes.toDate;
        var vesselCode = $scope.banPrefixes.vesselCode;
        var prefixes = $scope.banPrefixes.prefixes;
        $scope.banPrefixes.isEdit = false;
    } else {
        $http.post('app/banPrefixes/edit', $scope.bpId).success(function(result) {

            if (result.isEdit == false) {
                logger.logError("Please Try Again");
            } else {
                //console.log("result");
                console.log(result);
                $scope.banPrefixes.bpId = result.bpId;
                $scope.banPrefixes.fromDate = result.fromDate;
                $scope.banPrefixes.toDate = result.toDate;
                $scope.banPrefixes.vesselCode = result.vesselCode;
                $scope.banPrefixes.prefixes = result.prefixes;
                $scope.banPrefixes.isEdit = true;
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }
    
    $scope.update = function(bpAddForm, banPrefixes) {
        if (new validationService().checkFormValidity($scope.bpAddForm)) {

            if (banPrefixes.prefixes != null && banPrefixes.prefixes != '' && banPrefixes.prefixes!=undefined) {
                if (containsSpecialChars(banPrefixes.prefixes)) {
                } else {
                    $scope.validationSymbol = true;
                }
                if ($scope.validationSymbol) {
                    $scope.banPrefixes.bpId = $scope.bpId;
                    $http.post('app/banPrefixes/update', $scope.banPrefixes).success(function(result) {
                        if (result) {                                  
                                          
                            logger.logSuccess("Updated successfully!");
                            $state.go('app.operations.loading.bannedPrefixes');
                        } else {
                            logger.logError(" Already Exists!");
                        }
                    }).error(function(data) {
                        console.log("data" + data);
                    });
                } else {
                    logger.logError("Please use only comma in Banned Prefixes");
                }
            } else {
                logger.logError("Please enter value in Banned Prefixes");
            }
            
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.bpAddForm.$validationSummary), 555000, 'trustedHtml');
        }
    }
    
    $scope.cancel = function() {
        $scope.banPrefixes = angular.copy($scope.banPrefixesClear);
        $state.go('app.operations.loading.bannedPrefixes');
    }
    
    
    
});