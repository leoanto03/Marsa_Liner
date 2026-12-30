'use strict';

app.controller('vendorAgentMappingAddCtrl', function($scope, $stateParams, $controller ,$window, $rootScope, $location, $http, logger, $log, 
            ngDialog, $modal, utilsService, $state) {
    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.vendoragentmapping = {
        id:'',
        text:'',
        empId :'',
        empName :'',
        port : '',
     vendorCode: '',
     vendorName:'',
     vendorCountry: ''
        

        
    }

    $scope.empList = [];

    $scope.vendorList = [];

         
    
    

    debugger;
    $http.get('app/vendorAgentMapping/getEmpList').success(function(data) {
                 $scope.empList=data;
   });

 debugger;
    $http.get('app/vendorAgentMapping/getVendorList').success(function(data) {
       
        $scope.vendorList=data;
   });
    
    
    
    
    $scope.onSubmit = function() {
        debugger;
       
        console.log("INPUT VALUES BEFORE SAVE ::: "+$scope.vendoragentmapping)
        if($scope.vendoragentmapping.empId != ""){
            
            if($scope.vendoragentmapping.vendorCode != ""){
            
                  $scope.save($scope.vendoragentmapping);
                  
                } else
                    
                logger.logError("Please Select Vendor");
            
        }
        else
            logger.logError("Please Select Employee");
    };
    
    
    
    //  save functionality   //
    
  $scope.save = function(vendoragentmapping) {
           debugger;
          
            
               $http.post('app/vendorAgentMapping/add',vendoragentmapping).success(function(result) {
                   if (result.success==true) {
                       logger.logSuccess("Saved successfully!");
                      $state.go('app.finance.controlscreen.vendoragentmapping');
                   } else {
                     logger.logError("Employee Already Mapped to Vendor. Please Check List Page");
                       //logger.logError("Not saved");
                   }
               }).error(function(result) {
                   console.log("data" + result);
               });
           
         
       }


  
 /* $scope.getDropdownvalue();

  $scope.checkPartyInv= function(partyInvNo){
      $http.post('app/purchaseinvoice/checkPartyInv',partyInvNo).success(function(datas) {
          if(datas.success){
              logger.logError("Invoice already generated against this party invoice no:"+datas.purchaseInvoiceNo);
              $scope.purchaseInvoiceData.partyInvoiceNo='';
          }
      }).error(function(datas) {
      });  
  */
  
  
  
  
  
  
  
  
  
  
  
  
  
  
    $scope.cancel=function(){
        
        $state.go('app.finance.controlscreen.vendoragentmapping');
    };

    
    
    
    
});
