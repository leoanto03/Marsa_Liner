'use strict';
app.controller('provbookinglistCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $controller) {
    $scope.hideUploadIcon=false;
    $scope.offsetCount = 0;
    $scope.limitCount = 100;
    $scope.rowCollection = [];
    $scope.itemsByPage = 150;

    // Get Booking Request List
    $scope.getList = function() {
        var url = ' prov/booking/request/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lBookingRequest)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lBookingRequest);
            }
            $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.limitCount + $scope.offsetCount;
    };

    $scope.getList();

    // Delete Booking Request
    $scope.deleteRow = function(bookingReqNo,bookingDetailId, index) {
        var BookingRequestResultBean = {
                "bookingDetailId" :bookingDetailId,
                "bookingReqId" :    bookingReqNo
        }
        ngDialog.openConfirm().then(function() {
            var myURL = '/prov/booking/request/deleteBookingRequest';
            $http({
                url : myURL,
                data : BookingRequestResultBean,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("BookingRequest Deleted Successfully");
                } else
                    logger.logError("Error in Delete BookingRequest!");
            }).error(function(data) {
                logger.logError("Error in Delete BookingRequest!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    // navigate to add page
    $scope.add = function() {
       $location.path('/provbooking/provbookingrequest/add');
    };

    // navigate to edit page
    $scope.editbookingRequest = function(bookingReqId) {
        $location.url('/provbooking/provbookingrequest/add?provBookingId=' + bookingReqId);

    };

    // navigate to view page
    $scope.viewBookingRequest = function(bookingReqId) {
        $location.path('booking/bookingrequest/view/' + bookingReqId);

    }

    $scope.helpVideo = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'provBookingRequestHelpModal',
            scope : $scope,
            controller : $controller('provBookingRequestHelpCtrl', {
                $scope : $scope
            })
        });
    };
});

app.controller('provBookingRequestHelpCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});
