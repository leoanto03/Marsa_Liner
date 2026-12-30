'use strict';

app.filter('checkfunction', function () {
    return function (data, key) {
       
        var sum = parseFloat(data).toFixed(2);
         
        return sum;
    };
});
app.controller('performanceCtrl',  function($scope, $rootScope, $http, $location, logger, utilsService,$state,sharedProperties,$window,ngDialog) {
    
  
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.voyagesClosedFlag='A';
    $scope.currentvoyagesFlag='A';
      
    $scope.voyageClosed = {
            fromDate : '',
            toDate : '',
    }
  //Voyageclosed List
    $scope.getVoyagesClosed = function() {
        $http.get('app/performance/voyagesclosed?voyagesClosedFlag=' + $scope.voyagesClosedFlag+'&fromDate='+$scope.voyageClosed.fromDate+'&toDate='+$scope.voyageClosed.toDate).success(function(data) {
            if (data.success == true) {
//              for(var i=0;i<data.listBean.length;i++){
//                  var startDate = new Date(data.listBean[i].startDate);
//                  data.listBean[i].startDate=startDate;
//                  var closeDate = new Date(data.listBean[i].closeDate);
//                  data.listBean[i].closeDate=closeDate;
//              }
                 $scope.rowCollectionVoyclosed  = data.listBean;
                console.log(data);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };
    
    $scope.getVoyagesClosed();
    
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
    
  //Voyagetobeclosed List
    $scope.getVoyagesToBeClosed = function() {
        var url = 'app/performance/voyagestobeclosed';
        $http.get(url).success(function(data) {
            if (data.success == true) {
//                for(var i=0;i<data.listBean.length;i++){
//                    var startDate = new Date(data.listBean[i].startDate);
//                    data.listBean[i].startDate=startDate;
//                    var estimatedCloseDate = new Date(data.listBean[i].estimatedCloseDate);
//                    data.listBean[i].estimatedCloseDate=estimatedCloseDate;
//                }
                 $scope.rowCollectionV2BClosed  = data.listBean;
                console.log(data);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };
    
    $scope.getVoyagesToBeClosed();
    
  //CurrentVoyages List
    $scope.getCurrentVoyages = function() {
        $http.get('app/performance/currentvoyages?currentvoyagesFlag='+$scope.currentvoyagesFlag).success(function(data) {
            if (data.success == true) {
//                for(var i=0;i<data.listBean.length;i++){
//                    var voyageStartDate = new Date(data.listBean[i].voyageStartDate);
//                    data.listBean[i].voyageStartDate=voyageStartDate;
//                    var estimatedCloseDate = new Date(data.listBean[i].estimatedCloseDate);
//                    data.listBean[i].estimatedCloseDate=estimatedCloseDate;
//                }
                 $scope.rowCollectionClsVoyages  = data.listBean;
                console.log(data);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };
    
    $scope.getCurrentVoyages();
    
  //ExpectedVoyages List
    $scope.getExpectedVoyages = function() {
        var url = 'app/performance/expectedvoyages';
        $http.get(url).success(function(data) {
            if (data.success == true) {
//                for(var i=0;i<data.listBean.length;i++){
//                    var scheduledStartDate = new Date(data.listBean[i].scheduledStartDate);
//                    data.listBean[i].scheduledStartDate=scheduledStartDate;
//                }
                 $scope.rowCollectionExpVoyages = data.listBean;
                console.log(data);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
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