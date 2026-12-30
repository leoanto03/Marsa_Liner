'use strict';
app.controller('AssetMasterAddCtrl', function($scope, $rootScope, $http,$injector, $location, logger, $log, ngDialog, $modal, utilsService,sharedProperties,validationService,toaster) {
    $scope.limit = 0;
    $scope.offsetCount = 100;
    $scope.locationList = [];
    $scope.supplierList = [];
    $scope.accountheadList = [];
    $scope.assetnameList = [];
    $scope.assetTypeHeadList = [];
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
        edit:false
    };
    
    //Cancel
    $scope.cancel = function() {
        $location.path("/controlscreen/asset");
    }; 
    
    //Save 
    $scope.save=function(AssetMasterForm){
        if (new validationService().checkFormValidity($scope.AssetMasterForm)) {
   var AssetMasterData = $scope.AssetMasterData;  
        if (AssetMasterData.edit == false) { 
            var addRowData = AssetMasterData;         
            $http.post('app/assetmaster/add', addRowData).success(function(result) {
                if (result) {
                    logger.logSuccess("Saved successfully!");
                    $location.path('/controlscreen/asset');
                } else {
                    logger.logError("Asset Code/Asset Name already Exist!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
        }  
        }else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.AssetMasterForm.$validationSummary), 5500, 'trustedHtml');
        }
    }; 
    
    //Reset on add mode
    $scope.reset = function() {
        $scope.AssetMasterData=[];
        $scope.AssetMasterData.location='';
        $scope.AssetMasterData.vendorcode='';
        $scope.AssetMasterData.acctheadcode='';
        if($scope.AssetMasterData.depreciationtype==null){
            document.getElementById('Percentage').style.display = 'none';
            document.getElementById('Value').style.display = 'none';
        }
     };  
     
    /* Fetching Drop Down */
    $scope.getDropdownvalue = function() {
        
        $http.get('app/assetmaster/getlocation').success(function(datas) {
            console.log("***********")
            console.log(datas)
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
        
        var url = 'app/assetmaster/list?limit=' + $scope.limit + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.assetTypeHeadList = data.lAssetMasterBean;
            }else{
                $scope.assetTypeHeadList = [];
            }
        }).error(function(data) {
            $scope.assetTypeHeadList = [];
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
            console.log(datas);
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
         
         $http.get('app/assetmaster/getassetname').success(function(datas) {
             $scope.assetnameList=datas;
          }).error(function(data) {
    
          });     
    }
    $scope.getDropdownvalue();
    
    /**
     * auto suggest text box for 'Asset Name' field
     */
    $scope.fetchSelectedAssetName = function($model,AssetMasterData){
        if($scope.assetTypeHeadList.length>0){
            angular.forEach($scope.assetTypeHeadList, function(key,index){
                if ($model === key.assetname){
                    AssetMasterData.assetname = key.assetname;    
                }else{
                    AssetMasterData.assetname=$model;
                }  
            })
              
            
        }else{
            AssetMasterData.assetname=$model;
        }
        return AssetMasterData.assetname;
    }
    
    $scope.fetchSelectedAssetCode = function($model,AssetMasterData){
        if($scope.assetTypeHeadList.length>0){
            angular.forEach($scope.assetTypeHeadList, function(key,index){
                if ($model === key.assetcode){
                    AssetMasterData.assetcode = key.assetcode;    
                }else{
                    AssetMasterData.assetcode=$model;
                }  
            })
              
            
        }else{
            AssetMasterData.assetcode=$model;
        }
        return AssetMasterData.assetcode;
    }
   
    $scope.viewDepreciationType=function()
    {       
        if (document.getElementById('percentage').checked) {
    
            document.getElementById('Percentage').style.display = 'block';
            document.getElementById('Value').style.display = 'none';
            $scope.AssetMasterData.value=null;
        }
        else 
            {
            document.getElementById('Value').style.display = 'none';
          
            }          
    }
    
    $scope.viewDepreciationType1=function()
    {
        if (document.getElementById('value').checked) {
     
            document.getElementById('Value').style.display = 'block';
            document.getElementById('Percentage').style.display = 'none';
            $scope.AssetMasterData.value=null;
        }
        else 
            {
            document.getElementById('Percentage').style.display = 'none';
            }                  
    }
    
    $scope.submit = function(AssetMasterForm) {        
        $validationProvider.validate(AssetMasterForm).success($scope.success).error($scope.error);      
    };   
    
    // Injector
    var $validationProvider = $injector.get('$validation');
    
    // Callback method
    $scope.success = function(message) { 
       $scope.save();
    };

    $scope.error = function(message) {
        logger.logErrorHtml(sharedProperties.getErrorObject());
    }; 
        
    $('.datetimepick').datetimepicker({      
    format: 'DD/MM/YYYY',     
    });
    
    $scope.purchasedate=function()
    {
        $scope.AssetMasterData.purchasedate= $('#purcdate').val();
    }
      
});