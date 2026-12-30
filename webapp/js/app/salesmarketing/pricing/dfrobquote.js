app.controller('dfrobquoteCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, sharedProperties, $state,$window,$controller,$stateParams) {
    
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.isUpload = true;

    $scope.numPages=0;

    $scope.add = function(){
        $state.go("app.salesmarketing.deadfreight.dfrobquoteAdd");
    };
    
    $scope.getList = function(){
        $http.get("app/dfrobquote/getdfrobList").success(function(response) {
            $scope.rowCollection = response.loanMasterList;
        });
    };
    
    $scope.getList();
    
    $scope.editRow = function(loanCode){
        $location.url('controlscreen/loanMaster/add?loanCode=' + loanCode);
    }
});
