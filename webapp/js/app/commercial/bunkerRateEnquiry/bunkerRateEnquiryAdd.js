app.controller('bunkerRateEnquiryAdd',function ($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties){
    $scope.supplierList = [];
    $scope.bunkerList = [];
    $scope.quotationList = [];
   $scope.BunkerEnquiry={
            supplierName    :'', bunkerQuotationNo:'', bunkerRequestNo :'', 
            qdate           :'', fueloil         :'',
            gasoil          :'', miscellaneous   :'', remarks         :'', vendorCode      :'',
            vendorCurrCode  :'', vendorExgRate   :''
           }

    /**
     * dropdown functionality
     */
   
   $http.get('bunkerEnquiry/getBunkerRequestDetails').success (function(data){
       $scope.bunkerList=data.bunkerRequest;
       console.log(data.bunkerRequest);      
       }); 
   
   
    $http.get('bunkerEnquiry/getSupplierName').success (function(data){
        $scope.supplierList=data.supplierName;
        console.log(data);
       });
    

   
  /* $scope.$watch("BunkerEnquiry.bunkerRequestNo", function(bunkerRequestNo) {
       if(bunkerRequestNo!=''){
          $http.get('bunkerEnquiry/getBunkerReqDetails?bunkerRequestNo='+bunkerRequestNo).success(function(result){
              console.log(result.lBunkerEnquiry);
               if(result){
                  // $scope.BunkerEnquiry.bunkerRequestNo = result.lBunkerEnquiry[0].bunkerRequestNo;
                   $scope.BunkerEnquiry.fueloil = result.lBunkerEnquiry[0].fueloil;
                   $scope.BunkerEnquiry.gasoil = result.lBunkerEnquiry[0].gasoil;
                 //  $scope.BunkerEnquiry.miscellaneous = result.lBunkerEnquiry[2].bunkerTypeRate;
               }
               else{
                   logger.logError("Details not added");
               }
           }).error(function(result){});
       }
   });*/
    
  
    
    $scope.cancelb=function(){
        $state.go("app.commercial.bunkerEnquiry.list");
    }
    /**
     * save functionality
     */
    $scope.save=function(BunkerEnquiryDataForm,BunkerEnquiry,BunkerEnquiryDataValidateData){
         var addData= BunkerEnquiry;
         $http.post('bunkerEnquiry/add',addData).success(function(result){
                if(result.success==true){
                    logger.logSuccess("Details Saved Sucessfully");
                    $scope.cancelb();
                }
                else{
                    logger.logError("Error while Saving");
                }
             }).error(function(result){});           
    }
    
    /**
     * email functionality
     */
      
    $scope.email=function(BunkerEnquiry){
        
        $http.post('bunkerEnquiry/email',BunkerEnquiry).success(function(result){
            console.log(result);
            if(result.success==true){
                logger.logSuccess("Email Sent Sucessfully");
            }
            else{
                logger.logError("Error while Saving");
            }
         }).error(function(result){});
        
    }
   
    
    /*$http.get('bunkerEnquiry/getSupplierName').success (function(data){
        $scope.supplierList=data.supplierName;  
        $scope.bunkerList=data.bunkerRequest[0].bunkerRequestNo;
        console.log(data.bunkerRequest[0].bunkerRequestNo);     
    });*/
    
/*    $scope.$watch('BunkerEnquiry.supplierName', function(supplierName) {
        if(supplierName!=''){
            $http.get('bunkerEnquiry/onChangeSuppName?supplierName='+supplierName).success(function(result){
                console.log(result);
                if(result){                   
                    $scope.BunkerEnquiry.vendorCode = result.vendorCode;
                    $scope.BunkerEnquiry.vendorCurrCode = result.vendorCurrCode;
                    $scope.BunkerEnquiry.vendorExgRate = result.vendorExgRate;
                    console.log(result.quotationList);
                  //  $scope.quotationList = result.quotationList;
                }
                else{
                    $scope.BunkerEnquiry.vendorCode = '';
                    $scope.BunkerEnquiry.vendorCurrCode = '';
                    $scope.BunkerEnquiry.vendorExgRate = '';
                    $scope.quotationList = [];
                    logger.logError("Details not added");
                }
            }).error(function(result){});
        }
    });*/
    
  
  
    
    
    
 /*   $scope.$watch("BunkerEnquiry.bunkerQuotationNo", function(bunkerQuotationNo) {
        if(bunkerQuotationNo!=''){
           $http.get('bunkerEnquiry/getBunkerReqDetails?bunkerQuotationNo='+bunkerQuotationNo).success(function(result){
               console.log(result.lBunkerEnquiry);
                if(result){
                    $scope.BunkerEnquiry.bunkerRequestNo = result.lBunkerEnquiry[0].bunkerRequestNo;
                    $scope.BunkerEnquiry.fueloil = result.lBunkerEnquiry[0].bunkerTypeRate;
                    $scope.BunkerEnquiry.gasoil = result.lBunkerEnquiry[1].bunkerTypeRate;
                    $scope.BunkerEnquiry.miscellaneous = result.lBunkerEnquiry[2].bunkerTypeRate;
                }
                else{
                    logger.logError("Details not added");
                }
            }).error(function(result){});
        }
    });*/
    
    
  });



app.controller('BunkerEnquiryCntrlEdit', function($scope, $rootScope, $http,$location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties,validationService,toaster) {
    
    
    $scope.quotationList = [];
    $scope.BunkerEnquiry={
            supplierName    :'',
            bunkerQuotationNo:'', 
            bunkerRequestNo :'',
            qdate            :'',
            fueloil         :'',
            gasoil          :'',
            miscellaneous   :'',
            remarks         :'',
            vendorCode      :'',
            vendorCurrCode  :'',
            vendorExgRate   :'',
            attachment : ''
    }
    
    $scope.isEdit=true;
    $scope.viewDisable=true;
    var path = $location.url();
    var splitPath = path.split("=");
    var selectedBunkerQuotation = splitPath[splitPath.length - 1];  
    
/*    $scope.$watch('BunkerEnquiry.supplierName', function(supplierName) {
        if(supplierName!=''){
            $http.get('bunkerEnquiry/onChangeSuppName?supplierName='+supplierName).success(function(result){
                console.log(result);
                if(result){                   
                    $scope.BunkerEnquiry.vendorCode = result.vendorCode;
                    $scope.BunkerEnquiry.vendorCurrCode = result.vendorCurrCode;
                    $scope.BunkerEnquiry.vendorExgRate = result.vendorExgRate;
                    console.log(result.quotationList);
                  //  $scope.quotationList = result.quotationList;
                }
                else{
                    $scope.BunkerEnquiry.vendorCode = '';
                    $scope.BunkerEnquiry.vendorCurrCode = '';
                    $scope.BunkerEnquiry.vendorExgRate = '';
                    $scope.quotationList = [];
                    logger.logError("Details not added");
                }
            }).error(function(result){});
        }
    });*/
    
  
    
/*    $scope.$watch("BunkerEnquiry.bunkerQuotationNo", function(bunkerQuotationNo) {
        if(bunkerQuotationNo!="" && bunkerQuotationNo!=null){
           $http.get('bunkerEnquiry/getBunkerReqDetails?bunkerQuotationNo='+bunkerQuotationNo).success(function(result){
               console.log(result.lBunkerEnquiry);
                if(result){
                    $scope.BunkerEnquiry.bunkerRequestNo = result.lBunkerEnquiry[0].bunkerRequestNo;
                    $scope.BunkerEnquiry.fueloil = result.lBunkerEnquiry[0].bunkerTypeRate;
                    $scope.BunkerEnquiry.gasoil = result.lBunkerEnquiry[1].bunkerTypeRate;
                    $scope.BunkerEnquiry.miscellaneous = result.lBunkerEnquiry[2].bunkerTypeRate;
                }
                else{
                    logger.logError("Details not added");
                }
            }).error(function(result){});
        }
    });*/
    
    $http.get('bunkerEnquiry/getSupplierName').success (function(data){
        $scope.supplierList=data.supplierName;
       
       });
    
/*    $http.get('bunkerEnquiry/getBunkerList').success (function(data){
        $scope.bunkerList=data.bunkerRequest;
            
        });*/
    
    $http.get('bunkerEnquiry/getBunkerRequestDetails').success (function(data){
        $scope.bunkerList=data.bunkerRequest[0].bunkerRequestNo;
        console.log(data.bunkerRequest[0].bunkerRequestNo);      
        }); 
    
    
    //edit
    var url = 'bunkerEnquiry/edit?quotationId=' + selectedBunkerQuotation;

    $http.get(url).success(function(result) {
        console.log("result");
        console.log(result);
        if(result.bunkerQuotationNo == null)
            {
            result.bunkerQuotationNo = '';
            }
        $scope.BunkerEnquiry=result;
    }).error(function(result) {
        logger.logError("Error Please Try Again");
    });
    
    
    $scope.save=function(BunkerEnquiryForm,BunkerEnquiry,BunkerEnquiryDataValidateData){
        console.log("BunkerRateDataForm");
        console.log(BunkerEnquiry);
        $scope.BunkerEnquiry.quotationId=selectedBunkerQuotation;
            var updateData= $scope.BunkerEnquiry;
            console.log("updateData");
            console.log(updateData);
            
            $http.post('bunkerEnquiry/update',updateData).success(function(result){
                console.log(result);
                console.log('result');
                if(result.success==true){
                    logger.logSuccess("Updated Sucessfully");
                    $state.go("app.commercial.bunkerEnquiry.list");
                }
                else{
                    logger.logError("Error while updating");
                }
             }).error(function(result){});
       
        }
    
    
    $scope.cancelb=function(){
        $state.go("app.commercial.bunkerEnquiry.list");
    }
    
    
    
    
    
});
    
 
