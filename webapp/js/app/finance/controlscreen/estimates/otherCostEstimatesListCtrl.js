/**
 * 
 */'use strict';

app.controller('otherCostestimateListCtrl', function($scope, $rootScope, $http, ngDialog, $location, logger, utilsService, $state, sharedProperties, $window) {
    $scope.hideBreadcrumb=true;
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.containerTypeList = [];

    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.itemsByPage = 150;

    $scope.emptyObject = {};

    $scope.add = function() {
        $state.go('app.finance.controlscreen.otherCostestimates-add');
    };

    $scope.showEmptyLabel = false;

    $scope.editRow = function(id, IndexVal) {
        $location.path('/controlscreen/otherCostestimatesEdit/' + id);
    };

    $scope.view = function(id) {
        $location.path('/controlscreen/otherCostestimatesView/' + id);
    };

    $scope.getRateControlListUtil = function(limit, offset) {
        var url = 'app/estimates/listOtherCost?limit=' + $scope.limitCount  + '&offset=' + $scope.offsetCount;
        $http.post(url).success(function(data) {
            console.log(data);
            if (data.success == true) {
                $scope.pushRateControlListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
           
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.pushRateControlListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.estimatesList)) {
            console.log("1");
            if ($scope.dataLoopCount == 0) {
                $scope.showEmptyLabel = true;
            }
        } else {
            console.log("2");
            $scope.rowCollection = $scope.rowCollection.concat(data.estimatesList);
            sharedProperties.setObject($scope.emptyObject);
            console.log($scope.rowCollection);
            $scope.filteredCollection = angular.copy($scope.rowCollection);
        }
    };

    $scope.getRateControlList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.getRateControlListUtil($scope.limitCount, $scope.offsetCount);
    };

    $scope.getRateControlList();
    
     /**
     * print journal voucher 
     */
    $scope.printJournalVoucherDiv = function(journalNo){
        var url = 'app/journalVoucher/print?journalNo=' + journalNo;
        
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
     
     // Variables for checkbox filters
    $scope.pendingFilter = false;
    $scope.approvalFilter = false;

    // Filtered list to display
    
    
    // Function to filter the list based on checkboxes
    $scope.filterList = function() {
        $scope.filteredCollection1 = $scope.filteredCollection.filter(function(row) {
            if ($scope.pendingFilter && $scope.approvalFilter) {
                return row.jvstatusOtherCost === 'Pending' || row.jvstatusOtherCost === 'Approved';
            } else if ($scope.pendingFilter) {
                return row.jvstatusOtherCost === 'Pending';
            } else if ($scope.approvalFilter) {
                return row.jvstatusOtherCost === 'Approved';
            } else {
                return true; // If no filter is selected, show all rows
            }
        });
        
        $scope.rowCollection =$scope.filteredCollection1;
    };

});

