'use strict';
app.controller('documentInfoCtrl', function($scope, $rootScope,$stateParams, $http,$injector, $location, logger, utilsService,$state,$window) {    
    
    //Added for View List 
    $scope.viewList = {};
    $scope.doumentInfoData = { 
        documentTypeCode : '',
        documentTypeName : '',
        year : '',
        locationName : '',
        locationCode : '',
        min : '',
        max: '' 
    };
    
    $scope.reset = function(){
        $scope.doumentInfoData = { 
            documentTypeCode : '',
            documentTypeName : '',
            year : '',
            locationName : '',
            locationCode : '',
            min : '',
            max: ''
        };
    };
    
    $scope.documentTypeList = [
        {'documentTypeCode': 'SI', 'documentTypeName': 'SI'},
        {'documentTypeCode': 'GI', 'documentTypeName': 'GI'},
        {'documentTypeCode': 'PHC', 'documentTypeName': 'PHC'},
        {'documentTypeCode': 'CN', 'documentTypeName': 'CN'},
        {'documentTypeCode': 'DN', 'documentTypeName': 'DN'},
        {'documentTypeCode': 'BP', 'documentTypeName': 'BP'},
        {'documentTypeCode': 'BR', 'documentTypeName': 'BR'},
        {'documentTypeCode': 'CP', 'documentTypeName': 'CP'},
        {'documentTypeCode': 'CR', 'documentTypeName': 'CR'},
        {'documentTypeCode': 'JV', 'documentTypeName': 'JV'},
        {'documentTypeCode': 'LPO', 'documentTypeName': 'LPO'},
        {'documentTypeCode': 'PIN', 'documentTypeName': 'PIN'},
        {'documentTypeCode': 'POR', 'documentTypeName': 'POR'},
/*        {'documentTypeCode': 'AR', 'documentTypeName': 'AR'},*/
        

    ];
   
    $scope.locationList = [];
    
   $scope.locationList = [ 
                        
                        {               
                            id : 'C0003',
                            text : 'SINGAPORE',
                 
                        },
                     {
                            id : 'C0004',
                            text : 'DUBAI',
              
                     }
                        ]
 /*    $http.get('app/documentinfo/getLocationList').success(function(datas) {
    
        $scope.locationList =datas.locationList; 
        console.log("locatiom")
        console.log($scope.locationList)
    });*/
    
    $scope.search = function(doumentInfoData){
        var documentTypeCode = doumentInfoData.documentTypeCode;
        var year = doumentInfoData.year;
        var locationName = doumentInfoData.locationName;
        console.log("name" + locationName);
        $state.go('app.finance.controlscreen.documentinfo.view',{documentTypeCode:documentTypeCode,year:year,locationName:locationName});       
    }
   
});

app.controller('documentInfoViewCtrl', function($scope, $rootScope,$stateParams, $http,$injector, $location, logger, utilsService,$state,$window) {    
   
    var locationName = $stateParams.locationName;
    var year = $stateParams.year;
    var documentTypeCode = $stateParams.documentTypeCode;
    
    $scope.doumentInfoData = { 
        documentTypeCode : documentTypeCode,
        year : year,
        locationName : locationName
    };
    
    $scope.list = function(){
        $state.go('app.finance.controlscreen.documentinfo');
    };
    
    var searchRowData = $scope.doumentInfoData;
    $http.post('app/documentinfo/search', searchRowData).success(function(result) {
        console.log(result);
        if (result!=null) {
            $scope.doumentInfoData.documentTypeCode = result.documentTypeName;
            $scope.doumentInfoData.min = result.min;
            $scope.doumentInfoData.max = result.max;
        } else {
            $scope.doumentInfoData.documentTypeCode = result.documentTypeName;
            $scope.doumentInfoData.min = '';
            $scope.doumentInfoData.max = '';
        }
    }).error(function(result) {
        console.log("data" + result);
    });        
    
});