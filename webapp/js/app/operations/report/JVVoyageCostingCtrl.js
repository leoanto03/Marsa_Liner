'use strict';
app.controller('JVVoyageCostingCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $state) {
    $scope.hideAddIcon=true;
    $scope.hideUploadIcon=true;
    $scope.hideEditIcon=true;
    $scope.hideBreadcrumb=true;
    $scope.pageCounters = [10, 25, 50, 100, 500, 1000 ];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;   
    $scope.rowCollection = [];

    $scope.JVVoyageCosting = {
        vesselId : '',
        vesselName : '',
        voyageNo : '',
        isEdit : false
    };

    $scope.vesselList = [];

    $scope.getDropdownvalue = function() {
            // Get Vessel dropDown
            $http.get('voyageCosting/vessel').success(function(data) {
                $scope.vesselList = data.vesselList;
            });

        };
       

        $scope.$watch('JVVoyageCosting.vesselId', function(newValue, oldValue) {
            $scope.JVVoyageCosting.voyageNo = ''
            $scope.voyageList = [];
            if(newValue != ''){
                $scope.onChangeVessel($scope.JVVoyageCosting.vesselId);
            }
        });
        
      //Get Voyage dropDown
        $scope.onChangeVessel = function(vesselId) {
            $http.get('app/commonUtility/voyageList?vesselCode='+vesselId).success(function(data) {
                $scope.voyageList = data;
                console.log( $scope.voyageList);
                $('#voyageNo').on('selectivity-selected',function(obj){
                    $scope.JVVoyageCosting.voyageNo = obj.item.id;
                });
            });
        };  
        
        
        $scope.getDropdownvalue();
        
})


    


