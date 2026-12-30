'use strict';
 
app.controller('bunkerRegionWiseBunkerReportCtrl', function($scope, $rootScope, $http, 
$location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties) {
    
    $scope.messageHeaderList = [];
    $scope.checked = [];
    $scope.rowCollection = [];
    $scope.messageHeaderList1 = [];
    
    
    $scope.bunkerreportData = {
             finYear:'' ,     	 port:'', bunkerType:'BT001'
   };
 
   
	$scope.bunkerTypeList = [{"id" : "BT001","text" : "Fuel Oil (HS)"},{"id" : "BT012","text" : "Fuel Oil (VLS)"},{"id" : "BT010","text" : "LS MGO"}
							,{"id" : "BT013","text" : "Credit Note"},{"id" : "BT004","text" : "Miscellaneous"},{"id" : "BT015","text" : "Barging Fee"}];
                          	
	
	
	const startYear = 2016;
	const currentYear = new Date().getFullYear();
	$scope.finYearList = [];

	for (let year = startYear; year <= currentYear; year++) {
		$scope.finYearList.push({ id: year.toString(), text: year.toString() });
	}
     
    
    $scope.viewReport = function(){
        
        
        if($scope.bunkerreportData.finYear =='' || $scope.bunkerreportData.finYear==null ){
            logger.logError("Please Select Year...!");
        } else if($scope.bunkerreportData.bunkerType =='' || $scope.bunkerreportData.bunkerType==null ){
            logger.logError("Please Select Bunker Type...!");
        } else{
	        var url = 'app/bunkerReport/getBunkerRegionReportValues?year=' + $scope.bunkerreportData.finYear + '&bunkerType=' + $scope.bunkerreportData.bunkerType;
            $http.post(url).success(function(data) {
            if (data.success == true ) {
                $scope.rowCollection  = data.bunkerList;
                $scope.rowCollection1  = data.bunkerRateList;
                console.log( $scope.rowCollection );
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }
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
    
    $scope.exportExcelForQty = function(){
        $http.post('app/bunkerReport/exportRegionWiseBunkerForQty?year=' + $scope.bunkerreportData.finYear+ '&bunkerType=' + $scope.bunkerreportData.bunkerType).success(function(data) {
            if(data){
                debugger;
                $("#forQty").bind('click', function() {
                });
                $('#forQty').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            }else{
                logger.logError("Failed to export");
            }
        });
    }
    
    $scope.exportExcelForUSD = function(){
        $http.post('app/bunkerReport/exportRegionWiseBunkerForUSD?year=' + $scope.bunkerreportData.finYear+ '&bunkerType=' + $scope.bunkerreportData.bunkerType).success(function(data) {
            if(data){
                debugger;
                $("#forAmt").bind('click', function() {
                });
                $('#forAmt').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            }else{
                logger.logError("Failed to export");
            }
        });
    }
    
});

