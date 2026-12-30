'use strict';
app.controller('portCostingCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$state) {
    
    $scope.portCosting = {
        vesselId : '',
        vesselName : '',
        voyageNo : '',
        port :'',
        grt : '',
        nrt :'',
        isEdit : false
    };
    
    $scope.getDropdownvalue = function() {

        
        //Get Vessel dropDown
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
        });

    };
    
    $scope.$watch('portCosting.vesselId', function(newValue, oldValue) {
        $scope.portCosting.voyageNo = ''
        $scope.voyageList = [];
        if(newValue != ''){
            $scope.onChangeVessel($scope.portCosting.vesselId);
        }
    });
    
  //Get Voyage dropDown
    $scope.onChangeVessel = function(vesselId) {
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselId).success(function(data) {
            $scope.voyageList = data;
            
            $('#voyageNo').on('selectivity-selected',function(obj){
                $scope.portCosting.voyageNo = obj.item.id;
            });
        });
    };  
    
    $scope.portList = [];
    $scope.$watch('portCosting.voyageNo', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/agencyTariffDetails/port', newValue).success(function(datas) {
                $scope.portList = datas.lAgencyTariffDetailBean;
            }).error(function(data) {

            });
  //          $scope.vessel = newValue.vessel;
            $scope.portCosting.port = '';

        } 
    });
    
    $scope.getDropdownvalue();    
    
    $scope.resetAll = function(){
        $('#vesselId').find('.fa-remove').click();
        $('#voyageNo').find('.fa-remove').click();
    }
    
    
    $scope.exportData = function() {
        var url = 'portCosting/exportExcel?voyage=' + $scope.portCosting.voyageNo ;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Report Export successfully!");
                $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortCosting.xlsx" download="PortCosting.xlsx"></a>');
                $("#tbExcelExport").bind('click', function() {
                 });
                 $('#tbExcelExport').simulateClick('click');
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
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

   // $scope.exportData();
    
