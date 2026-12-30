'use strict';
app.controller('tenderListCtrl', function($scope, $rootScope, $http, sharedProperties, $location, logger, $log, ngDialog, $state, $modal, utilsService) {
    $scope.showExcel = true;
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.add = function() {
        $state.go('app.salesmarketing.pricing.tendercalendar.tendercalendarAdd');
    };

    $scope.getList = function() {

        var url = 'app/tenderCalendar/list?from=' + $scope.from + '&to=' + $scope.to;
        $http.get(url).success(function(data) {
            console.log("data.objPortMaster");
            console.log(data.objPortMaster);
            if (data.success == true) {
                console.log(data);
                $scope.rowCollection = data.tenderCalendarList;
                 //forloop...time to ms
                      for(var i =0;i<data.tenderCalendarList.length;i++){
                          var dateSplitted = data.tenderCalendarList[i].startDate.split("/").reverse().join("/");
                          var  ms = Date.parse(dateSplitted);
                          console.log(dateSplitted +" : " +ms)
                          data.tenderCalendarList[i].startDate1=ms;
                      }
                      //forloop...time to ms
                      for(var i =0;i<data.tenderCalendarList.length;i++){
                          var dateSplitted = data.tenderCalendarList[i].endDate.split("/").reverse().join("/");
                          var  ms = Date.parse(dateSplitted);
                          console.log(dateSplitted +" : " +ms)
                          data.tenderCalendarList[i].endDate1=ms;
                      }
                      for(var i =0;i<data.tenderCalendarList.length;i++){
                          var dateSplitted = data.tenderCalendarList[i].revalidDate.split("/").reverse().join("/");
                          var  ms = Date.parse(dateSplitted);
                          console.log(dateSplitted +" : " +ms)
                          data.tenderCalendarList[i].revalidDate1=ms;
                      }
               
               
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
    $scope.deleteRow = function(tenderCalendarId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/tenderCalendar/delete';
            $http({
                url : myURL,
                data : tenderCalendarId,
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

    $scope.EditRow = function(tenderCalendarId, index) {
        $location.path('/pricing/tendercalendar/tendercalendarEdit/' + tenderCalendarId);
    };

    
    $scope.view = function(rowData) {
        $location.path('/pricing/tendercalendar/tendercalendarView/' + rowData.tenderCalendarId);
    };
    
    

});

