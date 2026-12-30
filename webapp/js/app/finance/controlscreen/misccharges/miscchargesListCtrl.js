
app.controller('miscchargesListCtrl', function($scope, $rootScope,$state, $http, logger, $log, ngDialog, $modal, $location, $timeout, $filter, utilsService,validationService,toaster) {
   
    $scope.showExcel = true;
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.add = function() {
        $state.go('app.finance.controlscreen.monitorinftariffAdd');
    };

    $scope.getList = function() {

        var url = 'app/misccharges/list'
        $http.get(url).success(function(data) {
            console.log("data.objPortMaster");
            console.log(data.objPortMaster);
            if (data.success == true) {
                console.log(data);
                $scope.rowCollection = data.dataList;
               
               
            }
        });
    };

    $scope.getList();
    /** ********Add,Edit and Delete******** */

  // remove to the real data holder
    $scope.deleteRow = function(id, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/misccharges/delete';
            $http({
                url : myURL,
                data : id,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    
                    logger.logSuccess(" Deleted Successfully");
                    $scope.getList();
                } else
                    logger.logError("You Can't Delete this Record, Related Data Exist");
            }).error(function(data) {
                logger.logSuccess("Error in Delete Port Master!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };   

    // Redirecting Page

    $scope.EditRow = function(id, index) {
        
        $location.path('/controlscreen/misccharges/edit/' + id);
    };
   
    
    $scope.view = function(id, index) {
        
        $location.path('/controlscreen/misccharges/view/' + id);
    };
});
