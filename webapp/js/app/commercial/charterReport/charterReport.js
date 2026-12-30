'use strict';

app.filter('checkfunction', function () {
    return function (data, key) {
       
        var sum = parseFloat(data).toFixed(2);
         
        return sum;
    };
});
app.controller('charterCtrl',  function($scope, $rootScope, $http, $location, logger, utilsService,$state,sharedProperties,$window,ngDialog) {
    
  
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.currentvoyagesFlag='PE';
    $scope.redeliveredVoyagesFlag='PE';
      
    $scope.voyageClosed = {
            fromDate : '',
            toDate : '',
    }
    
    $scope.$watch('voyageClosed.fromDate', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVoyagesClosed();
        }
    });
    
    $scope.$watch('voyageClosed.toDate', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVoyagesClosed();
        }
    });
    
    $scope.getActiveVessel= function(type) {
        var url = 'commerical/chartering/reportBuilder/activeVessels?type='+type;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                 $scope.rowCollectionV2BClosed  = data.lReportBuilderBean;
                console.log(data);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    $scope.getActiveVessel($scope.currentvoyagesFlag);
    
    $scope.getOffhireVessel = function(type) {
        var url = 'commerical/chartering/reportBuilder/redeliveredVessels?type='+type;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollectionExpVoyages = data.lReportBuilderBean;
                console.log(data);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    $scope.getOffhireVessel($scope.redeliveredVoyagesFlag);
    
  //ExpectedVoyages List
    $scope.getExpectedVoyages = function() {
        var url = 'app/performance/expectedvaaoyages';
//        $http.get(url).success(function(data) {
//            if (data.success == true) {
//                for(var i=0;i<data.listBean.length;i++){
//                    var scheduledStartDate = new Date(data.listBean[i].scheduledStartDate);
//                    data.listBean[i].scheduledStartDate=scheduledStartDate;
//                }
//                 $scope.rowCollectionExpVoyages = data.listBean;
//                console.log(data);
//            }
//        }).error(function(data) {
//            logger.logError("Error Please Try Again");
//        });
//        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };
    
    $scope.getExpectedVoyages();
       
    $scope.excelReport = function() {

        $http.post('app/performance/generateExcel?voyagesClosedFlag=' + $scope.voyagesClosedFlag+'&fromDate='+$scope.voyageClosed.fromDate+'&toDate='+$scope.voyageClosed.toDate+'&currentvoyagesFlag='+$scope.currentvoyagesFlag).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Report Exported successfully!");
                $('#divLikId').append('<a id="perfExcelExport" stype="display:none" href="filePath/PerformanceReport.xls" download="PerformanceReport.xls"></a>');
                $("#perfExcelExport").bind('click', function() {
                });
                $('#perfExcelExport').simulateClick('click');
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    $.fn.simulateClick = function() {
        return this.each(function() {
            if ('createEvent' in document) {
                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                this.dispatchEvent(evt);
            } else {
                this.click(); // IE
            }
        });
    }
  });

$.fn.simulateClick = function() {
    return this.each(function() {
        if ('createEvent' in document) {
            var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
            evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
            this.dispatchEvent(evt);
        } else {
            this.click(); // IE
        }
    });
}