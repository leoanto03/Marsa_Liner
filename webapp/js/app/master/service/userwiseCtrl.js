'use strict';
app.controller('userwiseCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$state) {

    $scope.employeeList = [];

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection4 = [];
    $scope.displayedCollection4 = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;

    
    
    $scope.userwise = {
        employee : '',
        empId : '',
        empName : '',
        sector : '',
        port : ''

    };
    
    $scope.add = function() {
        $state.go('app.master.service.userwisesector-Add');
    };
    
    $scope.editRow = function(empId){
        /*$location.url('/general/distanceEdit?empId='+empId);*/
        $state.go('app.master.service.userwisesector-Edit',{empId:empId});
    }
    
    
    
    
    $scope.getList = function() {
        var url = 'app/userwiseSector/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            console.log("Valuessssssss");
            console.log(data);
            if (data.success == true && !utilsService.isUndefinedOrNull(data.luserwiseBean)) {
                $scope.rowCollection4 = $scope.rowCollection4.concat(data.luserwiseBean);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
    
    
    //Validation


    /*  $scope.AddIdOf = function(userwiseForm, userwise) {
            $location.path("/service/userwisesector/add/" + userwise.employee);
        }

    $scope.ViewIdOf = function(userwiseForm, userwise) {
            $location.path("/service/userwisesector/view/" + userwise.employee);
    };
 $scope.EditIdOf = function(userwiseForm, userwise) {
            $location.path("/service/userwisesector/Edit/" + userwise.employee);
    };

    $scope.DeleteIdOf = function(userwiseForm, userwise) {
            $location.path("/service/userwisesector/Delete/" + userwise.employee);
    };*/

    $scope.getDropdownvalue = function() {
        $http.get('app/userwiseSector/getEmployee').success(function(datas) {
            $scope.employeeList = datas.employeeList;
    });
    }
    $scope.getDropdownvalue();
    
    
    // remove to the real data holder
    $scope.deleteRow = function(empId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/userwiseSector/delete';
            $http({
                method : 'post',
                url : myURL,
                data : empId,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection4.splice(index, 1);
                    logger.logSuccess("deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("You Can't Delete this Record, Related Data Exist!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };

});

