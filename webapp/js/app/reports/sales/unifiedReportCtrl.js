app.controller('unifiedReportCtrl', function($scope, $http, $stateParams, $timeout) {
    $scope.activeTab = 'PERFORMANCE';
    
    // HIGHLIGHT: Capture Vessel and Voyage from URL for Edit Mode
    $scope.vesselName = $stateParams.vesselName;
    $scope.voyage = $stateParams.voyage; 
    $scope.flag = $stateParams.flag || 'A';

    $http.post('app/dashboard/getUserObj').success(function(data) {
        $scope.userDetails = data;
        if ($scope.userDetails.agent) {
            $scope.activeTab = 'FORECAST';
        }
    });

    $scope.setTab = function(tab) {
        $scope.activeTab = tab;
        $timeout(function() {
            window.dispatchEvent(new Event('resize'));
        }, 100);
    };
});