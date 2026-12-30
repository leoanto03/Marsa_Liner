'use strict';
app.controller('BunkerRequestReportCntrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, $window,$state,sharedProperties,$timeout) {

    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $scope.emptyObject={};
    

    $scope.bunkerRequestData={
            fromDate :'',
            toDate :''    
    }
   
    
    
    $scope.resetData = function(){
		document.getElementById('fromDate').value= '';
		document.getElementById('toDate').value= '';
    }

        $scope.exportExcel = function(bunkerRequestData) {
        	$scope.bunkerRequestData.fromDate = $('#fromDate').val();
        	$scope.bunkerRequestData.toDate = $('#toDate').val();
			if ($scope.bunkerRequestData.fromDate != null && $scope.bunkerRequestData.fromDate != '' && $scope.bunkerRequestData.fromDate != undefined
				&& $scope.bunkerRequestData.toDate != null && $scope.bunkerRequestData.toDate != '' && $scope.bunkerRequestData.toDate != undefined) {

				var fromdayString = $scope.bunkerRequestData.fromDate;
				var fromdateParts= fromdayString.split("/");
				var fromdateday = fromdateParts[0];
				var fromdatemonth = fromdateParts[1] - 1;
				var fromdateyear = fromdateParts[2];
				fromdayString = new Date(fromdateyear, fromdatemonth, fromdateday);
				
				var todayString = $scope.bunkerRequestData.toDate;
				var todateParts= todayString.split("/");
				var todateday = todateParts[0];
				var todatemonth = todateParts[1] - 1;
				var todateyear = todateParts[2];
				todayString = new Date(todateyear, todatemonth, todateday);
				
    			if (fromdayString > todayString) {
                	logger.logError("To date should be grater than from date!");
     			} else {
 				$http.post('bunkerReqDetailedReport/generateExcelReport', $scope.bunkerRequestData).success(function(data) {
                console.log(data);
                if (data.success == true) {
                    logger.logSuccess("Report Exported successfully!");
                    $scope.bunkerRequestData.filePath="filePath/"+data.fileName;
                    $scope.bunkerRequestData.fileName=data.fileName;
                    $timeout(function(){ $('#excelExportBunkerReqReprt').simulateClick('click')},100);                    
                }
           }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
			}
			} else {
                logger.logError("Please select from date & to date");
			}
       // }
       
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


