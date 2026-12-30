'use strict';
app.controller('bunkerQtyReportListCtrl', function($scope, $rootScope, $http, 
$location, logger, $log, ngDialog,$filter, $modal, utilsService, $window,$state,sharedProperties) {
    
    $scope.messageHeaderList = [];
    $scope.checked = [];
    $scope.rowCollection = [];
    $scope.messageHeaderList = [];
    
    
    $scope.bunkerreportData = {
             finYear:'' 
   };
 
	const startYear = 2016;
	const currentYear = new Date().getFullYear();
	$scope.finYearList = [];

	for (let year = startYear; year <= currentYear; year++) {
		$scope.finYearList.push({ id: year.toString(), text: year.toString() });
	}
     
	$scope.bunkerTypeList = [{"id" : "BT001","text" : "Fuel Oil (HS)"},{"id" : "BT012","text" : "Fuel Oil (VLS)"},{"id" : "BT010","text" : "LS MGO"}
							,{"id" : "BT013","text" : "Credit Note"},{"id" : "BT004","text" : "Miscellaneous"},{"id" : "BT015","text" : "Barging Fee"}];

    $scope.bunkerreportData.finYear = $scope.finYearList[$scope.finYearList.length - 1].id;
   

    $scope.getList = function() {
        var url = 'app/bunkerReport/getBunkerQtyHeaders';
        $http.get(url).success(function(data) {
            if (data.success == true ) {
                $scope.messageHeaderList = data.reportHeaderList;
                console.log($scope.messageHeaderList )
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getList();
    
    $scope.selectallGroup = true;
    $scope.selectAll = function(value){
        for(var index in $scope.messageHeaderList){
            console.log($scope.messageHeaderList[index])
            var colum = $scope.messageHeaderList[index];
            if(colum.isDefault == false){
                if(value == true){
                    colum.visible = true;
                }else{
                    colum.visible = false;
                }
            }
        }
            
    }
    
    $scope.viewReport = function(obj){
         
         var jsonObj={
                 finYear : obj.finYear,
                 reportHeaderList : $scope.messageHeaderList
         };
          
         if(obj.finYear =='' || obj.finYear==null){
             logger.logError("Please Select Financial Year...!");
         }else{
        var url = 'app/bunkerReport/getBunkerQtyValues';
        $http.post(url,jsonObj).success(function(data) {
            if (data.success == true ) {
                $scope.rowCollection  = data.bunkerList;
                $scope.messageHeaderList = angular.copy($scope.messageHeaderList);
                console.log( $scope.rowCollection );
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
         }
    }
    
    $scope.selectedVisibility = [];
    $scope.getSelectedColumn=function(index){
        
        var value = $scope.messageHeaderList.indexOf(index);
        var indexExsists = $scope.selectedVisibility.indexOf(index);
        if(indexExsists ==-1)
            {
                $scope.selectedVisibility.push(value);
            }
        console.log($scope.messageHeaderList )
    };
    
    $scope.onDropComplete = function (index, obj, evt) {
        var otherIndex = $scope.messageHeaderList.indexOf(obj);
        
        if(index !=undefined){
            $scope.messageHeaderList.splice(otherIndex, 1);
            $scope.messageHeaderList.splice(index, 0, obj);
        }

        else if(index = "undefined"){
            $scope.messageHeaderList.splice(otherIndex, 1);
            $scope.messageHeaderList.splice($scope.messageHeaderList.length, 0, obj);
        }
    };
    $scope.exportBunkerQtyData = function(obj){
        var groupHeaderSelectedList= $filter('filter')($scope.messageHeaderList, { visible: true}, true);
        var jsonObj={
                finYear : obj.finYear,
                reportHeaderList : groupHeaderSelectedList
        };
         
        if(obj.finYear =='' || obj.finYear==null){
            logger.logError("Please Select Financial Year...!");
        }else{
       var url = 'app/bunkerReport/exportBunkerQtyValues';
       $http.post(url,jsonObj).success(function(data) {
           if (data.success ) {
               $("#BQExport").bind('click', function() {
               });
               $('#BQExport').simulateClick('click');
               logger.logSuccess("Exported successfully!");
           }else{
               logger.logError("Error Please Try Again");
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
});
