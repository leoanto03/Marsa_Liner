'use strict';
app.controller('danaosctrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
   // $scope.itemsByPage = 150;
    
    $scope.rowCollection = [];
    $scope.rowCollection1=[];
    $scope.danaosMappingData = {
            iwsAccountHead:'' ,
            iwsAccountHeadName:'',
            danaosAccountHead:'',
            danaosAccountHeadName:'',
            iwsSupplier:'',
            danaosSupplier:'',
            iwsSupplierName:'',
            danaosSupplierName:''
    };
    
    $scope.hideUploadIcon=true;
   // $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    
    $scope.add = function() {
        $state.go('app.danaos.simadanaosmapping.add');
    };
    $scope.danaosAccMappingList = function() {
        var url = 'app/danaos/listAccMapping?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lIwsAcHeadList);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };
    
    $scope.danaosSupplierMappingList = function() {
        var url = 'app/danaos/listSupplierMapping?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection1 = $scope.rowCollection1.concat(data.lIwsAcHeadList);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };
    $scope.danaosAccMappingList();
    $scope.danaosSupplierMappingList();
});

app.controller('danaosaddctrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    $scope.danaosMappingData = {
            iwsAccountHead:'' ,
            iwsAccountHeadName:'',
            danaosAccountHead:'',
            danaosAccountHeadName:'',
            iwsSupplier:'',
            danaosSupplier:'',
            iwsSupplierName:'',
            danaosSupplierName:''
    };
    $scope.simaAccObj={};
    $scope.danaosAccObj={};
    $scope.simaSupplierObj={};
    $scope.danaosSupplierObj={};
    $scope.submitAC = function(danaosMappingForm) {
        $scope.saveAccountMap();
    };
    $scope.submitSup = function(danaosMappingForm) {
        $scope.saveSupplierMap();
    };
    $scope.saveSupplierMap = function() {
        var danaosMappingData= $scope.danaosMappingData;
        danaosMappingData.iwsSupplierName=$scope.simaSupplierObj.text;
        danaosMappingData.danaosSupplierName=$scope.danaosSupplierObj.text;
        console.log(danaosMappingData.iwsSupplierName);
        $http.post('app/danaos/addSupplierMapping',danaosMappingData).success(function(result) {
            if (result) {
                $state.go('app.danaos.simadanaosmapping.list');
            } else {
                logger.logError("Not Saved!");
            }
        }).error(function(result) {
            console.log("data" + result);
        });  
    }
    $scope.saveAccountMap = function() {
        var danaosMappingData= $scope.danaosMappingData;
        danaosMappingData.iwsAccountHeadName=$scope.simaAccObj.text;
        danaosMappingData.danaosAccountHeadName=$scope.danaosAccObj.text;
        console.log(danaosMappingData.iwsAccountHeadName);
        $http.post('app/danaos/addAccMapping',danaosMappingData).success(function(result) {
            if (result) {
                $state.go('app.danaos.simadanaosmapping.list');
            } else {
                logger.logError("Not Saved!");
            }
        }).error(function(result) {
            console.log("data" + result);
        });  
    }
//  $scope.iwsAcHeadList = [];
    $scope.getIWSAcHead = function() {
        $http.get('app/danaos/IWSAcHead').success(function(datas) {
            console.log("vessel");
            console.log(datas);
            $scope.iwsAcHeadList = datas.iwsAcHeadList;
           // console.log($scope.iwsAcHeadList);
        }).error(function(data) {
        });
    };
     $scope.getDanoasAcHead = function() {
        $http.get('app/danaos/DanoasAcHead').success(function(datas) {
            console.log("DanoasAcHead");
            console.log(datas);
            $scope.danoasAcHeadList = datas.danoasAcHeadList;
           // console.log($scope.danoasAcHeadList);
        }).error(function(data) {
        });
    };
    $scope.getIWSSupplier=function(){
        $http.get('app/danaos/IWSSupplier').success(function(datas) {
            console.log("IWSSupplier");
            console.log(datas);
            $scope.iwsSupplierList = datas.iwsSupplierList;
            //console.log($scope.iwsSupplierList);
        }).error(function(data) {
        });
    };
    $scope.getDanaosSupplier=function(){
        $http.get('app/danaos/DanaosSupplier').success(function(datas) {
            console.log("DanaosSupplier");
            console.log(datas);
            $scope.danaosSupplierList = datas.danaosSupplierList;
           // console.log($scope.danaosSupplierList);
        }).error(function(data) {
        });
    };
    $scope.getIWSAcHead();
    $scope.getDanoasAcHead();
    $scope.getIWSSupplier();
    $scope.getDanaosSupplier();
    
    
    $scope.cancel = function() {
        $location.path("/Danaos/danaosMapping");
    };
});

