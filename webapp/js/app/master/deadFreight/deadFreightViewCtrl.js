'use strict';
app.controller('deadFreightViewCtrl', function($scope, $stateParams, $http, $state, $filter) {
    
    $scope.freight = { files: [], freightdtlList: [] };
    var basePath = 'app/deadFreightModule/';

    if ($stateParams.code) {
        $http.post(basePath + 'edit?code=' + $stateParams.code).success(function(data) {
            $scope.freight = data;
            $scope.freight.validFrom = $filter('date')(new Date(data.validFrom), 'dd/MM/yyyy');
            $scope.freight.validTill = $filter('date')(new Date(data.validTill), 'dd/MM/yyyy');
        });
    }

    $scope.cancel = () => $state.go('app.master.deadFreight.list');
});