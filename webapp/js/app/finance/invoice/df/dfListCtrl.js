'use strict';
app.controller('dfListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$controller) 
        {
    

    //$scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {}; 
    $scope.isAdd = true; 
    $scope.tfData = {
            voyage_id :'',
            sector_id :'',
            startport :'',
            mlo :'',
            slot :'',
            subslot :'',
            dueDate :'',
            saildate :'',
            quotation_no:'',
                remarks:'',
                invoice_no:''
           
         };
   
    $scope.getPurchaseInvoiceList = function() {
       debugger;
        $http.get('app/dfexclusion/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val()).success(function(data) {
           if (data.success == true && !utilsService.isUndefinedOrNull(data.tfList)) {
               console.log(data.tfList);
                $scope.rowCollection = $scope.rowCollection.concat(data.tfList);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getPurchaseInvoiceList();
    
    $scope.getinvoiceNo = function() {
        $http.get('app/dfexclusion/invoicenolist').success(function(data) {
            $scope.generalList=data;
            
            //console.log("reverse list")
            console.log($scope.generalList)
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    $scope.getinvoiceNo();   
    
   
    
    
    $scope.save = function(tfData,index){
        console.log("on save")
        console.log(tfData);
        if(tfData.remarks!=''&&tfData.remarks!=null){
                $http.post('app/dfexclusion/save', tfData).success(function(result) {
                if (result.success) {
                    
                    logger.logSuccess("DF Exclusion added successfully");
                    $scope.rowCollection.splice(index, 1);
                   
                } else {
                        if(result.message != null && result.message != ''){
                            logger.logError(result.message);
                        }else{
                        logger.logError("DF Exclusion not added");
                        }

                }
            }).error(function(result) {
               
            });
    }else{
        logger.logError("Remarks is required")
        
    }
            }
    
    
    
   

    });

