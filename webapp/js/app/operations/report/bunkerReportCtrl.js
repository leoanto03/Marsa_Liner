'use strict';
app.controller('bunkerReportCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$state,$window) {
    
    $scope.bunkerReport = {
        vesselId : '',
        vesselName : '',
        voyageNo : '',
        fileName :'',
        isEdit : false
    };
    
    $scope.getDropdownvalue = function() {

        
        //Get Vessel dropDown
        var formCode = $('#form_code_id').val();
        var url = 'bunkerReport/vessel?formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
       // $http.post('voyageCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
        });

    };
    
    $scope.$watch('bunkerReport.vesselId', function(newValue, oldValue) {
        angular.forEach($scope.vesselList, function(row, value) {

            if(row.id == newValue)
                $scope.bunkerReport.vesselName = row.text;
        });
        $scope.bunkerReport.voyageNo = ''
        $scope.voyageList = [];
        if(newValue != ''){
            $scope.onChangeVesselNew($scope.bunkerReport.vesselId);
        }
    });
    
    //Get Voyage dropDown
    $scope.onChangeVesselNew = function(vesselId) {
        $http.post('bunkerReport/voyageListNew', vesselId).success(function(data) {
            $scope.voyageList = data.voyageList;
            console.log( $scope.voyageList);
            $('#voyageNo').on('selectivity-selected',function(obj){
                $scope.bunkerReport.voyageNo = obj.item.voyageNo;
            });
        });
    };  
    
  //Get Voyage dropDown
    $scope.onChangeVessel = function(vesselId) {
        $http.post('bunkerReport/voyage', vesselId).success(function(data) {
            $scope.voyageList = data.voyageList;
            console.log( $scope.voyageList);
            $('#voyageNo').on('selectivity-selected',function(obj){
                $scope.bunkerReport.voyageNo = obj.item.voyageNo;
            });
        });
    };  
    
    $scope.getDropdownvalue();    
    
    $scope.resetAll = function(){
        $('#vesselId').find('.fa-remove').click();
        $('#voyageNo').find('.fa-remove').click();
    }
    
   
    $scope.exportData = function() {
        
        
        $scope.bunkerReport.filePath="filePath/BunkerReportCosting.xlsx";
        $scope.bunkerReport.fileName="BunkerReportCosting.xlsx";
        
         var url = 'bunkerReport/exportExcel?vessel=' + $scope.bunkerReport.vesselId +'&revenueParam=FALSE&vesselName='+ $scope.bunkerReport.vesselName ;
        $http.get(url).success(function(data) {
            console.log(data);
            console.log(data.fileName);
            if (data.success == true) {
                logger.logSuccess("Report Exported successfully!");
                $("#voyCostXLExport").bind('click', function() {
                });
                $('#voyCostXLExport').simulateClick('click');
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
       
      
    }
    
    
 $scope.clearData=function(obj){
        if(obj=='VESSEL'){
            $scope.bunkerReport.vesselId='';
            $('#vesselId .selectivityId').click();
        }
        else if(obj=='VOYAGE'){
            $scope.bunkerReport.voyageNo='';
            $('#voyageNo .selectivityId').click();
        }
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


   // $scope.exportData();
    
