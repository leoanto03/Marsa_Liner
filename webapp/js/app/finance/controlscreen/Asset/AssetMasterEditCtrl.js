'use strict';
app.controller('AssetMasterEditCtrl', function($scope, $rootScope, $http, $location,$injector, logger, $log, ngDialog, $modal, utilsService,sharedProperties) {
  
    $scope.locationList = [];
    $scope.supplierList = [];
    $scope.accountheadList = [];
    
    //Cancel
    $scope.cancel = function() {
        $location.path("/controlscreen/asset");
    };
    
    $scope.AssetMasterData = {
            
                    location : '',
                    companycode : '',
                    vendorcode:'',
                    vendorname:'',
                    acctheadcode:'',
                    acctheadname:'',
                    description:'',
                    depreciation:'',
                    assetcode:'',
                    assetname:'',
                    purchasedate:'',
                    suppliername:'',
                    depreciationtype:'',
                    edit:true         
   };
       
   // $scope.AssetMasterData=sharedProperties.getObject();
           
    $scope.submit = function(AssetMasterForm) {
        $validationProvider.validate(AssetMasterForm).success($scope.success).error($scope.error);
    };
        
    // Injector
    var $validationProvider = $injector.get('$validation');
    
    // Callback method
    $scope.success = function(message) {
       $scope.update();
    };

    $scope.error = function(message) {
        logger.logErrorHtml(sharedProperties.getErrorObject());
    };

    var assetcode=$location.search().assetcode;
        var myURL = 'app/assetmaster/edit';
         $http({
            url : myURL,
             data : assetcode,
             method : 'post',
             dataType : 'json',
             headers : {
                 'Accept' : 'application/json',
                 'Content-Type' : 'application/json'
             }
        }).success(function(result) {
            $scope.AssetMasterData.assetcode = result.assetcode;
            $scope.AssetMasterData.assetname = result.assetname;
            $scope.AssetMasterData.description=result.description;
            $scope.AssetMasterData.location=result.location;
            $scope.AssetMasterData.depreciationtype=result.depreciationtype;
            $scope.AssetMasterData.purchasedate=result.purchasedate;
            $scope.AssetMasterData.purchasevalue=result.purchasevalue;
            $scope.AssetMasterData.acctheadcode=result.acctheadcode;
            $scope.AssetMasterData.vendorcode=result.vendorcode;
            $scope.AssetMasterData.value=result.value;
            $scope.AssetMasterData.edit = result.edit;
        }).error(function(data) {            
        });
                
      //Update      
      $scope.update=function()
      {
          $scope.AssetMasterData.purchasedate= $('#purcdate').val();
          var AssetMasterData = $scope.AssetMasterData;
           if (AssetMasterData.edit == true) {             
               var updateRowData = AssetMasterData;
               $http.post('app/assetmaster/update', updateRowData).success(function(result) {
                   if (result) {
                       logger.logSuccess("Updated successfully!");
                       $location.path("/controlscreen/asset");
                   } else {
                       logger.logError("Asset Code Already Exist!");
                   }
               }).error(function(data) {
                   console.log("data" + data);
               });            
           }         
      };
      
      /* Fetching Drop Down */
      
      $scope.getDropdownvalue = function() {

          $http.get('app/assetmaster/getlocation').success(function(datas) {                 
          var tempList = [];
          for (var i = 0; i < datas.length; i++) {         
              tempList.push({
                 id: datas[i].location, 
                 text:  datas[i].locationname
             });
          }
          $scope.locationList=tempList;
      
          }).error(function(data) {

           });
                  
      $http.get('app/assetmaster/getsupplier').success(function(datas) {
             var tempList1 = [];
             for (var i = 0; i < datas.length; i++) {         
                 tempList1.push({
                    id: datas[i].vendorcode, 
                    text:  datas[i].vendorname
                });
             }
             $scope.supplierList=tempList1;
          }).error(function(data) {

          }); 
      
      $http.get('app/assetmaster/getaccounthead').success(function(datas) {
          var tempList2 = [];
          for (var i = 0; i < datas.length; i++) {         
              tempList2.push({
                 id: datas[i].acctheadcode, 
                 text:  datas[i].acctheadname
             });
          }
          $scope.accountheadList=tempList2;
       }).error(function(data) {
       });
            }
      
      $scope.getDropdownvalue();
            
     $scope.viewDepreciationType=function()
      {       
          $scope.AssetMasterData.value=null;          
      }
      
      $scope.viewDepreciationType1=function()
      {
          $scope.AssetMasterData.value=null;
          
      } 
      
      $('.datetimepick').datetimepicker({
          format: 'DD/MM/YYYY',    
          });
      
      $scope.purchasedate=function()
      {
          $scope.AssetMasterData.purchasedate= $('#purcdate').val();
      }
         
});