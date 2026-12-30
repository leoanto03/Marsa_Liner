/**
 * 
 */'use strict';
app.controller('drydockListCtrl', function($scope, $rootScope, $http, sharedProperties, $location, logger, $log, ngDialog, $state, $modal, utilsService) {
    $scope.showExcel = true;
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.add = function() {
        $state.go('app.finance.invoice.drydock.add');
    };

    $scope.getList = function() {

        var url = 'app/drydock/list'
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

    $scope.tenderCalendar = {
        tenderCalendarId : '',
        tenderContract : '',
        customer : '',
        startDate : '',
        endDate : '',
        revalidDate : '',
        contactPerson : '',
        emailAddress : '',
        remarks : '',
        isEdit : false

    }

  // remove to the real data holder
    $scope.deleteRow = function(code, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/drydock/delete';
            $http({
                url : myURL,
                data : code,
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

    $scope.EditRow = function(code, index) {
        $location.path('/invoice/drydock/drydockedit/' + code);
    };

    
    $scope.view = function(rowData) {
        $location.path('/pricing/databank/databankview/' + rowData.dbCode);
    };
    
    

});

