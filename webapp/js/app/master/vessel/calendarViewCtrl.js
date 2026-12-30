'use strict';
app.controller('holidayCalendarViewCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties) {

    $scope.displayCollection=[];
    $scope.rowCollection=[];
    $scope.showEmptyLabel=false;
    $scope.selection = [];
    
    $scope.evtList = {
            start : '',
            end : '',
            title : '',
            url : '',
            id : ''

        }
    
    $scope.backCalendar = function(){
        $location.url('/operations/holidaycalendarList');
     }
    
    $scope.refresh = function(){
        location.reload();
    }
    
    
    $http.post('holidayCalender/holidayValues').success(function(datas){
        if (datas.success = true) {
            $scope.evtList = datas.holidayList;
            console.log(typeof $);  
            console.log(typeof $.fn.fullCalendar); // 
            $scope.displayTime = false;
            $scope.loadDrvTruckCalValues(); 
        }
        
    });
    $scope.loadDrvTruckCalValues = function() {
        $('#allDrvTruckCalendar').fullCalendar('destroy');
        $('#allDrvTruckCalendar').fullCalendar({
            schedulerLicenseKey: 'GPL-My-Project-Is-Open-Source',
            header: {
                left: 'prev,next today',
                center: 'title',
                right: 'month,listWeek'
            },
            defaultDate: new Date(), // Set the initial date to the current date
            navLinks: true,
            editable: false,
            eventLimit: true,
            events: $scope.evtList,
            displayEventTime: false, 
            eventClick: function(calEvent, jsEvent, view) {
                $scope.planTripId = calEvent.tripId;
                $scope.truckId = calEvent.truckId;
                $scope.category = 'Truck';
                $scope.viewDriverEvents($scope, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope);
            },
            contentHeight: 400, // Set your desired content height in pixels
            aspectRatio: 1.0 // Adjust the aspect ratio as needed
        });
       
    };


    
    
     $scope.viewDriverEvents = function($scope, $http, ngDialog,
            logger, $injector, sharedProperties, toaster,
            $rootScope) {
        ngDialog.open({
            template : 'driverScheduleAlert',
            scope : $scope,
            controller : $controller('driverScheduleCtrl', {
                $scope : $scope,
                data : $scope.tripList,
                $http : $http,
                ngDialog : ngDialog,
                logger : logger,
                $injector : $injector,
                sharedProperties : sharedProperties,
                toaster : toaster,
                $rootScope : $rootScope
            }),
            closeByEscape : false,
        })
    }
     $scope.driverTruckView = [];
    $scope.drView = {
        isTruck : false,
        id : '',
        truck : '',
        start : '',
        end : '',
        fromLoc : '',
        toLoc : '',
        driverName : ''
    } 
    
   
   
 
     
});

app.controller('driverScheduleCtrl',function($scope, $timeout, $stateParams,$filter, $rootScope, $http,$location, logger, $state, ngDialog) {
    if ($scope.truckViewId != '') { 
        $http.post($stateParams.tenantid+ '/driverSchedule/viewByTruck',$scope.truckId).success(function(data) {
                if (data.success = true) {
                    $scope.driverTruckView = data.driverSchedule;
                    $scope.drView.driverName = $scope.driverTruckView[0].driverName;
                    $scope.drView.start = $scope.driverTruckView[0].etd;
                    $scope.drView.end = $scope.driverTruckView[0].eta;
                    $scope.drView.truck = $scope.driverTruckView[0].truckName;
                    $scope.drView.isTruck = false;

                }
            });  
}
});