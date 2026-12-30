
'use strict';
app.controller('MloWiseQuotationSearchCtrl', function($scope,validationService,toaster, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService,sharedProperties) {
    $scope.mlowiseQuot={
            mlo:'',
            pol:'',
            pod:'',
            validTo:'',
            mloName:''
    }
    $scope.value=[];
    $scope.mlomaster=[];
    $scope.port=[];
    $scope.getDropdownvalue = function() {
        var templist=[];
        $http.get('app/commonUtility/mlomaster').success(function(datas) {
            
            $scope.defaultdata = datas.commonUtilityBean;            
            console.log($scope.defaultdata );
            angular.forEach($scope.defaultdata, function(list, index) {
                var text = list.text;
                var id = list.id;
                list.id = text;
                list.text = list.text+'-'+id;
                templist.push(list);
            });
            $scope.mlomaster = templist;
        }).error(function(data) {

        });

        $http.get('app/TransQuot/getPort').success(function(datas) {
            $scope.port = datas;
        }).error(function(data) {

        });
    }
    $scope.getDropdownvalue();
    $scope.$watch('mlowiseQuot.mlo', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {   
            var mloList = $filter('filter')($scope.mlomaster, {
                id : newValue
            });
            
            $scope.mlowiseQuot.mloName = mloList[0].text;

        } else {          
        }
    });
    
    $scope.$watch('mlowiseQuot.pol', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {       
            $scope.mlowiseQuot.pol = newValue;

        } else {          
        }
    });


    $scope.$watch('mlowiseQuot.pol', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {       
            $scope.mlowiseQuot.pol = newValue;

        } else {          
        }
    });


    $scope.$watch('mlowiseQuot.pod', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {       
            $scope.mlowiseQuot.pod = newValue;

        } else {          
        }
    });


    $scope.doMloShortName = function(mloName) {
        $scope.mlowiseQuot.mlo = mloName;
    };

    $scope.doMloName = function(mloName) {
        $scope.mlowiseQuot.mloshtname = mloName;

    };
    
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY'
    })
    
     $scope.onSearch = function() {
    
        if (new validationService().checkFormValidity($scope.mlowiseForm)) {
            console.log($scope.mlowiseQuot);
            sharedProperties.setObject($scope.mlowiseQuot);
            
            $location.path('/mlowisequotation/view');
        } else {
            
                   
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.mlowiseForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
    
    $scope.onTransSearch = function() {
        
        if (new validationService().checkFormValidity($scope.mlowiseForm)) {
            console.log($scope.mlowiseQuot);
            sharedProperties.setObject($scope.mlowiseQuot);
            
            $location.path('/mlowiseTransquot/view');
        } else {
            
                   
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.mlowiseForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
    
  /*  $scope.onSearch=function(mlowiseQuot){
        if(mlowiseQuot==undefined || mlowiseQuot == null){
            logger.logError("Please select Mlo");
            return false;
        }else{
            $scope.searchObject = {           
                    mlo : '',
                    validTo : '',
                    pol : '',
                    pod : '',
                    mloName:''
               
            };
            mlowiseQuot.validTo=$('#validTo').val();
            if (mlowiseQuot.mlo == undefined || mlowiseQuot.mlo == null || mlowiseQuot.mlo == ''){
                logger.logError("Please select Mlo");
                return false;
            }
            if (mlowiseQuot.mlo != undefined && mlowiseQuot.mlo != '' && mlowiseQuot.mlo != null){
                $scope.searchObject.mlo = mlowiseQuot.mlo.text;
                $scope.searchObject.mloName = mlowiseQuot.mlo.mloName;
            }
                
         
            if (mlowiseQuot.pol != undefined && mlowiseQuot.pol != '' && mlowiseQuot.pol != null)
                $scope.searchObject.pol = mlowiseQuot.pol.portCode;
            
            if (mlowiseQuot.pod != undefined && mlowiseQuot.pod != '' && mlowiseQuot.pod != null)
                $scope.searchObject.pod = mlowiseQuot.pod.portCode;

            if (mlowiseQuot.validTo != undefined && mlowiseQuot.validTo != '' && mlowiseQuot.validTo != null)
                $scope.searchObject.validTo = $filter('date')(mlowiseQuot.validTo, 'dd/MM/yyyy');
           
            sharedProperties.setObject(mlowiseQuot);
        
            $location.path('/mlowisequotation/view');
            
        }
        
    }*/
});

app.controller('MloWiseQuotationViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService,sharedProperties,getProperties) {
   $scope.cancel=function(){
       $location.path('/mlowisequotation/search');
   }
   $scope.mloname=sharedProperties.getObject().mloName;
   $scope.totalrecords=0;
   if( $scope.mloname!=undefined &&  $scope.mloname!=null){
       $http.post('app/mLOWiseQuotation/getMloQuotation', sharedProperties.getObject()).success(function(datas) {
           if(datas.success==true){
               $scope.data=datas;
             var data=  datas.lMLOWiseQuotationBean;
               $scope.totalrecords=datas.lMLOWiseQuotationBean.length
           }
     
       }).error(function(data) {

       });
   }
   
});

app.controller('MloWiseTransQuotViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService,sharedProperties,getProperties) {
    $scope.cancel=function(){
        $location.path('/mlowisequotation/search');
    }
    $scope.mloname=sharedProperties.getObject().mloName;
    $scope.totalrecords=0;
    if( $scope.mloname!=undefined &&  $scope.mloname!=null){
        $http.post('app/mLOWiseQuotation/getMloTransQuot', sharedProperties.getObject()).success(function(datas) {
            if(datas.success==true){
                $scope.data=datas;
              var data=  datas.lMLOWiseQuotationBean;
                $scope.totalrecords=datas.lMLOWiseQuotationBean.length
            }
      
        }).error(function(data) {

        });
    }
    
 });


    
  